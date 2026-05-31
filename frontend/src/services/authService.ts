import { useQuery, useMutation } from '@tanstack/react-query'
import apiClient from '@services/api'
import { ApiResponse, LoginRequest, LoginResponse, RegisterRequest, User } from '@types/index'

const authService = {
  login: async (credentials: LoginRequest): Promise<LoginResponse> => {
    const { data } = await apiClient.post<ApiResponse<LoginResponse>>('/auth/login', credentials)
    if (data.data) {
      localStorage.setItem('token', data.data.accessToken)
      localStorage.setItem('user', JSON.stringify(data.data.user))
    }
    return data.data!
  },

  register: async (userData: RegisterRequest): Promise<User> => {
    const { data } = await apiClient.post<ApiResponse<User>>('/auth/register', userData)
    return data.data!
  },

  getCurrentUser: async (): Promise<User> => {
    const { data } = await apiClient.get<ApiResponse<User>>('/auth/me')
    return data.data!
  },

  logout: () => {
    localStorage.removeItem('token')
    localStorage.removeItem('user')
  },
}

export const useLogin = () => {
  return useMutation({
    mutationFn: (credentials: LoginRequest) => authService.login(credentials),
  })
}

export const useRegister = () => {
  return useMutation({
    mutationFn: (userData: RegisterRequest) => authService.register(userData),
  })
}

export const useCurrentUser = () => {
  return useQuery({
    queryKey: ['currentUser'],
    queryFn: () => authService.getCurrentUser(),
    enabled: !!localStorage.getItem('token'),
  })
}

export default authService
