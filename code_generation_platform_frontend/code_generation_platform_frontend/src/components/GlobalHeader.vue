<template>
  <a-layout-header class="header">
    <a-row :wrap="false">
      <!-- 左侧：Logo和标题 -->
      <a-col :span="6" class="header-col">
        <RouterLink to="/">
          <div class="header-left">
            <img class="logo" src="@/assets/logo.png" alt="Logo" />
            <h1 class="site-title">ZERO Code</h1>
          </div>
        </RouterLink>
      </a-col>
      <!-- 中间：导航菜单 -->
      <a-col :span="12" class="header-col">
        <div class="menu-container">
          <a-menu
            v-model:selectedKeys="selectedKeys"
            mode="horizontal"
            :items="menuItems"
            @click="handleMenuClick"
            style="background: transparent; border: none"
          />
        </div>
      </a-col>
      <!-- 右侧：用户操作区域 -->
      <a-col :span="6" class="header-col">
        <div class="user-login-status">
          <a-button type="primary" @click="handleLogin">登录</a-button>
        </div>
      </a-col>
    </a-row>
  </a-layout-header>
</template>

<script setup lang="ts">
import { h, ref } from 'vue'
import { useRouter } from 'vue-router'
import type { MenuProps } from 'ant-design-vue'

const router = useRouter()
// 当前选中菜单 - 当前选中菜单值
const selectedKeys = ref<string[]>(['/'])
// 监听路由变化，更新当前选中菜单
router.afterEach((to, from, next) => {
  selectedKeys.value = [to.path]
})

// 菜单配置项
const menuItems = ref([
  {
    key: '/',
    label: '首页',
    title: '首页',
  },
  {
    key: '/user-management',
    label: '用户管理',
    title: '用户管理',
  },
  {
    key: '/app-management',
    label: '应用管理',
    title: '应用管理',
  },
])

// 处理菜单点击
const handleMenuClick: MenuProps['onClick'] = (e) => {
  const key = e.key as string
  selectedKeys.value = [key]
  // 跳转到对应页面
  if (key.startsWith('/')) {
    // 是路径然后跳转到对应页面
    router.push(key)
  }
}

// 处理登录按钮点击
const handleLogin = () => {
  // 这里可以添加登录逻辑，比如跳转到登录页面
  console.log('跳转到登录页面')
  // router.push('/login')
}
</script>

<style scoped>
.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 0 24px;
  width: 100%;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  min-height: 64px;
  position: relative;
  z-index: 1000;
}

.header-col {
  display: flex;
  align-items: center;
  height: 64px;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 12px;
  white-space: nowrap;
}

.menu-container {
  display: flex;
  justify-content: center;
  width: 100%;
}

.user-login-status {
  display: flex;
  justify-content: flex-end;
  width: 100%;
}

.logo {
  height: 48px;
  width: 48px;
}

.site-title {
  margin: 0;
  font-size: 18px;
  color: #ffffff;
  font-weight: 600;
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.1);
}

:deep(.ant-menu-horizontal) {
  border-bottom: none !important;
  background: transparent !important;
  line-height: 64px !important;
}

:deep(.ant-menu-horizontal .ant-menu-item) {
  color: rgba(255, 255, 255, 0.8) !important;
  border-bottom: 2px solid transparent !important;
  margin: 0 8px !important;
}

:deep(.ant-menu-horizontal .ant-menu-item:hover) {
  color: #ffffff !important;
  background: rgba(255, 255, 255, 0.1) !important;
}

:deep(.ant-menu-horizontal .ant-menu-item-selected) {
  color: #ffffff !important;
  border-bottom-color: #ffffff !important;
  background: rgba(255, 255, 255, 0.1) !important;
}

:deep(.user-login-status .ant-btn-primary) {
  background: rgba(255, 255, 255, 0.2) !important;
  border-color: rgba(255, 255, 255, 0.3) !important;
  color: #ffffff !important;
  font-weight: 500;
}

:deep(.user-login-status .ant-btn-primary:hover) {
  background: rgba(255, 255, 255, 0.3) !important;
  border-color: rgba(255, 255, 255, 0.5) !important;
  color: #ffffff !important;
}
</style>
