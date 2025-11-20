/**
 * API Client
 * 
 * Cliente HTTP con Axios para comunicarse con la API REST.
 * Incluye interceptores para manejar tokens JWT automáticamente.
 */

const API_BASE_URL = 'http://localhost:8080';

// Crear instancia de Axios
const apiClient = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        'Content-Type': 'application/json'
    }
});

// Interceptor de solicitud - Agregar token JWT
apiClient.interceptors.request.use(
    config => {
        const token = localStorage.getItem('authToken');
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    },
    error => Promise.reject(error)
);

// Interceptor de respuesta - Manejar errores
apiClient.interceptors.response.use(
    response => response,
    error => {
        if (error.response?.status === 401) {
            // Token expirado o inválido
            localStorage.removeItem('authToken');
            localStorage.removeItem('currentUser');
            window.location.href = '/';
        }
        return Promise.reject(error);
    }
);

/**
 * Servicio de Autenticación
 */
const AuthAPI = {
    /**
     * Registra un nuevo usuario
     * @param {Object} data - {username, email, fullName, password}
     * @returns {Promise}
     */
    register(data) {
        return apiClient.post('/auth/register', data);
    },

    /**
     * Autentica un usuario
     * @param {Object} data - {username, password}
     * @returns {Promise}
     */
    login(data) {
        return apiClient.post('/auth/login', data);
    }
};

/**
 * Servicio de Tareas
 */
const TaskAPI = {
    /**
     * Obtiene todas las tareas del usuario
     * @returns {Promise}
     */
    getAllTasks() {
        return apiClient.get('/api/tasks');
    },

    /**
     * Obtiene una tarea específica
     * @param {Number} id - ID de la tarea
     * @returns {Promise}
     */
    getTaskById(id) {
        return apiClient.get(`/api/tasks/${id}`);
    },

    /**
     * Crea una nueva tarea
     * @param {Object} data - {title, description, dueDate, completed}
     * @returns {Promise}
     */
    createTask(data) {
        return apiClient.post('/api/tasks', data);
    },

    /**
     * Actualiza una tarea
     * @param {Number} id - ID de la tarea
     * @param {Object} data - datos actualizados
     * @returns {Promise}
     */
    updateTask(id, data) {
        return apiClient.put(`/api/tasks/${id}`, data);
    },

    /**
     * Elimina una tarea
     * @param {Number} id - ID de la tarea
     * @returns {Promise}
     */
    deleteTask(id) {
        return apiClient.delete(`/api/tasks/${id}`);
    },

    /**
     * Obtiene tareas completadas
     * @returns {Promise}
     */
    getCompletedTasks() {
        return apiClient.get('/api/tasks/completed');
    },

    /**
     * Obtiene tareas pendientes
     * @returns {Promise}
     */
    getPendingTasks() {
        return apiClient.get('/api/tasks/pending');
    },

    /**
     * Marca una tarea como completada
     * @param {Number} id - ID de la tarea
     * @returns {Promise}
     */
    markTaskAsCompleted(id) {
        return apiClient.put(`/api/tasks/${id}/complete`);
    }
};
