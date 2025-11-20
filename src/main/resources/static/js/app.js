/**
 * Vue 3 Application - TaskManager Pro
 * 
 * Aplicación frontend con Vue.js 3 (Options API)
 * Gestión de tareas en tiempo real con autenticación JWT
 */

const { createApp } = Vue;

createApp({
    el: '#app',
    data() {
        return {
            // Estado de autenticación
            isAuthenticated: false,
            currentUser: null,
            isLoading: false,

            // Formularios
            showLoginForm: true,
            showRegisterForm: false,
            showCreateTaskForm: false,

            // Datos de formularios
            loginForm: {
                username: '',
                password: ''
            },
            registerForm: {
                username: '',
                email: '',
                fullName: '',
                password: ''
            },
            newTask: {
                title: '',
                description: '',
                dueDate: ''
            },

            // Tareas
            tasks: [],
            currentFilter: 'all',

            // Mensajes
            successMessage: '',
            errorMessage: ''
        };
    },

    computed: {
        /**
         * Tareas completadas
         */
        completedTasks() {
            return this.tasks.filter(task => task.completed === true);
        },

        /**
         * Tareas pendientes
         */
        pendingTasks() {
            return this.tasks.filter(task => task.completed === false);
        },

        /**
         * Tareas filtradas según el filtro activo
         */
        filteredTasks() {
            switch (this.currentFilter) {
                case 'completed':
                    return this.completedTasks;
                case 'pending':
                    return this.pendingTasks;
                default:
                    return this.tasks;
            }
        }
    },

    methods: {
        /**
         * Verifica si hay sesión guardada al cargar la app
         */
        checkAuthStatus() {
            const token = localStorage.getItem('authToken');
            const user = localStorage.getItem('currentUser');

            if (token && user) {
                this.isAuthenticated = true;
                this.currentUser = JSON.parse(user);
                this.loadTasks();
                this.showLoginForm = false;
                this.showRegisterForm = false;
            } else {
                this.showLoginForm = true;
            }
        },

        /**
         * Registra un nuevo usuario
         */
        async register() {
            if (!this.validateRegisterForm()) return;

            this.isLoading = true;
            try {
                const response = await AuthAPI.register(this.registerForm);
                const { token, username, email, fullName } = response.data;

                // Guardar token y usuario
                localStorage.setItem('authToken', token);
                localStorage.setItem('currentUser', JSON.stringify({
                    username,
                    email,
                    fullName
                }));

                this.isAuthenticated = true;
                this.currentUser = { username, email, fullName };
                this.successMessage = `¡Bienvenido ${username}!`;
                this.showRegisterForm = false;
                this.showLoginForm = false;

                this.loadTasks();
                this.resetRegisterForm();
            } catch (error) {
                this.handleError(error, 'Error en el registro');
            } finally {
                this.isLoading = false;
            }
        },

        /**
         * Autentica un usuario
         */
        async login() {
            if (!this.validateLoginForm()) return;

            this.isLoading = true;
            try {
                const response = await AuthAPI.login(this.loginForm);
                const { token, username, email, fullName } = response.data;

                // Guardar token y usuario
                localStorage.setItem('authToken', token);
                localStorage.setItem('currentUser', JSON.stringify({
                    username,
                    email,
                    fullName
                }));

                this.isAuthenticated = true;
                this.currentUser = { username, email, fullName };
                this.successMessage = `¡Bienvenido de vuelta ${username}!`;
                this.showLoginForm = false;

                this.loadTasks();
                this.resetLoginForm();
            } catch (error) {
                this.handleError(error, 'Error en el login');
            } finally {
                this.isLoading = false;
            }
        },

        /**
         * Cierra sesión
         */
        logout() {
            localStorage.removeItem('authToken');
            localStorage.removeItem('currentUser');
            this.isAuthenticated = false;
            this.currentUser = null;
            this.tasks = [];
            this.showLoginForm = true;
            this.successMessage = 'Sesión cerrada exitosamente';
        },

        /**
         * Carga todas las tareas del usuario
         */
        async loadTasks() {
            try {
                const response = await TaskAPI.getAllTasks();
                this.tasks = response.data;
            } catch (error) {
                this.handleError(error, 'Error al cargar tareas');
            }
        },

        /**
         * Crea una nueva tarea
         */
        async createTask() {
            if (!this.validateTaskForm()) return;

            this.isLoading = true;
            try {
                const taskData = {
                    title: this.newTask.title,
                    description: this.newTask.description,
                    dueDate: this.newTask.dueDate || null,
                    completed: false
                };

                const response = await TaskAPI.createTask(taskData);
                this.tasks.push(response.data);
                this.successMessage = 'Tarea creada exitosamente';
                this.showCreateTaskForm = false;
                this.resetTaskForm();
            } catch (error) {
                this.handleError(error, 'Error al crear tarea');
            } finally {
                this.isLoading = false;
            }
        },

        /**
         * Elimina una tarea
         */
        async deleteTask(taskId) {
            if (!confirm('¿Estás seguro de que deseas eliminar esta tarea?')) return;

            try {
                await TaskAPI.deleteTask(taskId);
                this.tasks = this.tasks.filter(task => task.id !== taskId);
                this.successMessage = 'Tarea eliminada exitosamente';
            } catch (error) {
                this.handleError(error, 'Error al eliminar tarea');
            }
        },

        /**
         * Marca una tarea como completada
         */
        async completeTask(taskId) {
            try {
                const response = await TaskAPI.markTaskAsCompleted(taskId);
                const index = this.tasks.findIndex(task => task.id === taskId);
                if (index !== -1) {
                    this.tasks[index] = response.data;
                }
                this.successMessage = 'Tarea marcada como completada';
            } catch (error) {
                this.handleError(error, 'Error al completar tarea');
            }
        },

        /**
         * Establece el filtro de tareas
         */
        setFilter(filter) {
            this.currentFilter = filter;
        },

        /**
         * Formatea una fecha
         */
        formatDate(dateString) {
            if (!dateString) return '';
            const date = new Date(dateString);
            return date.toLocaleString('es-ES', {
                year: 'numeric',
                month: '2-digit',
                day: '2-digit',
                hour: '2-digit',
                minute: '2-digit'
            });
        },

        /**
         * Valida el formulario de login
         */
        validateLoginForm() {
            if (!this.loginForm.username || !this.loginForm.password) {
                this.errorMessage = 'Por favor completa todos los campos';
                return false;
            }
            return true;
        },

        /**
         * Valida el formulario de registro
         */
        validateRegisterForm() {
            if (!this.registerForm.username || !this.registerForm.email || 
                !this.registerForm.fullName || !this.registerForm.password) {
                this.errorMessage = 'Por favor completa todos los campos';
                return false;
            }
            if (this.registerForm.password.length < 6) {
                this.errorMessage = 'La contraseña debe tener al menos 6 caracteres';
                return false;
            }
            return true;
        },

        /**
         * Valida el formulario de tarea
         */
        validateTaskForm() {
            if (!this.newTask.title.trim()) {
                this.errorMessage = 'El título de la tarea es requerido';
                return false;
            }
            return true;
        },

        /**
         * Maneja errores de API
         */
        handleError(error, defaultMessage) {
            if (error.response?.data?.message) {
                this.errorMessage = error.response.data.message;
            } else if (error.message) {
                this.errorMessage = error.message;
            } else {
                this.errorMessage = defaultMessage;
            }
            console.error('Error:', error);
        },

        /**
         * Reinicia el formulario de login
         */
        resetLoginForm() {
            this.loginForm = { username: '', password: '' };
        },

        /**
         * Reinicia el formulario de registro
         */
        resetRegisterForm() {
            this.registerForm = { username: '', email: '', fullName: '', password: '' };
        },

        /**
         * Reinicia el formulario de tarea
         */
        resetTaskForm() {
            this.newTask = { title: '', description: '', dueDate: '' };
        }
    },

    mounted() {
        this.checkAuthStatus();
    }
}).mount('#app');
