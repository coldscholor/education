import { defineStore } from 'pinia'
import { login as loginApi, getUserInfo as getUserInfoApi } from '@/api/auth'

export const useUserStore = defineStore('user', {
  state: () => ({
    token: localStorage.getItem('token') || '',
    userInfo: JSON.parse(localStorage.getItem('userInfo') || '{}')
  }),

  getters: {
    isLoggedIn: (state) => !!state.token,
    isStudent: (state) => state.userInfo.role === 'STUDENT',
    isTeacher: (state) => state.userInfo.role === 'TEACHER',
    isAdmin: (state) => state.userInfo.role === 'ADMIN'
  },

  actions: {
    // 登录
    async login(loginForm) {
      const data = await loginApi(loginForm)
      this.token = data.token
      this.userInfo = {
        username: data.username,
        role: data.role,
        nickname: data.nickname
      }
      localStorage.setItem('token', data.token)
      localStorage.setItem('userInfo', JSON.stringify(this.userInfo))
    },

    // 获取用户信息
    async getUserInfo() {
      const data = await getUserInfoApi()
      this.userInfo = data
      localStorage.setItem('userInfo', JSON.stringify(data))
    },

    // 登出
    logout() {
      this.token = ''
      this.userInfo = {}
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
    }
  }
})
