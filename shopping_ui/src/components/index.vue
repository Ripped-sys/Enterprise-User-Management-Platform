<template>
  <div class="admin-layout">
    <aside class="admin-sidebar">
      <div class="brand-box">
        <div class="brand-mark">RI</div>
        <div class="brand-text">
          <strong>Ripped Admin</strong>
          <span>管理控制台</span>
        </div>
      </div>

      <el-menu router :default-active="$route.path" class="side-menu" background-color="#ffffff" text-color="#64748b" active-text-color="#2563eb">
        <el-menu-item index="/welcome">
          <i class="el-icon-s-home"></i>
          <span slot="title">工作台</span>
        </el-menu-item>
        <el-menu-item index="/userList">
          <i class="el-icon-user-solid"></i>
          <span slot="title">用户管理</span>
        </el-menu-item>
        <el-menu-item index="/prodList">
          <i class="el-icon-goods"></i>
          <span slot="title">商品管理</span>
        </el-menu-item>
      </el-menu>
    </aside>

    <section class="admin-content">
      <header class="admin-header">
        <div class="page-heading">
          <h1>{{ pageTitle }}</h1>
          <p>轻量企业后台，聚焦基础数据维护</p>
        </div>
        <div class="header-actions">
          <span class="user-chip"><i class="el-icon-s-custom"></i>{{ loginUser }}</span>
          <el-button size="small" icon="el-icon-switch-button" @click="loginOut">退出</el-button>
        </div>
      </header>

      <main class="admin-main">
        <router-view/>
      </main>
    </section>
  </div>
</template>

<script>
export default {
  name: 'index',
  computed: {
    loginUser () {
      return window.localStorage.getItem('loginUser') || 'admin'
    },
    pageTitle () {
      const map = {
        '/welcome': '工作台',
        '/userList': '用户管理',
        '/prodList': '商品管理'
      }
      return map[this.$route.path] || '管理控制台'
    }
  },
  methods: {
    loginOut () {
      window.localStorage.removeItem('loginUser')
      this.$router.replace('/')
    }
  }
}
</script>

<style scoped>
.admin-layout {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 240px minmax(0, 1fr);
  background: #f4f7fb;
}

.admin-sidebar {
  min-height: 100vh;
  background: #fff;
  border-right: 1px solid #e5e7eb;
  box-shadow: 8px 0 24px rgba(15, 23, 42, 0.04);
}

.brand-box {
  height: 76px;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 0 20px;
  border-bottom: 1px solid #e5e7eb;
}

.brand-mark {
  width: 42px;
  height: 42px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex: 0 0 42px;
  border-radius: 8px;
  background: #2563eb;
  color: #fff;
  font-size: 16px;
  font-weight: 700;
}

.brand-text strong,
.brand-text span {
  display: block;
  white-space: nowrap;
}

.brand-text strong {
  color: #111827;
  font-size: 16px;
  line-height: 22px;
}

.brand-text span {
  color: #94a3b8;
  font-size: 12px;
  line-height: 18px;
}

.side-menu {
  border-right: 0;
  padding: 14px 10px;
}

.side-menu .el-menu-item {
  height: 46px;
  line-height: 46px;
  margin-bottom: 8px;
  border-radius: 6px;
}

.side-menu .el-menu-item.is-active {
  background: #eff6ff !important;
}

.admin-content {
  min-width: 0;
  display: flex;
  flex-direction: column;
}

.admin-header {
  min-height: 76px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 20px;
  padding: 14px 28px;
  background: #fff;
  border-bottom: 1px solid #e5e7eb;
}

.page-heading h1 {
  margin: 0;
  color: #111827;
  font-size: 22px;
  line-height: 30px;
  font-weight: 700;
  letter-spacing: 0;
}

.page-heading p {
  margin: 4px 0 0;
  color: #64748b;
  font-size: 13px;
  line-height: 20px;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 12px;
  flex: 0 0 auto;
}

.user-chip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  height: 32px;
  padding: 0 12px;
  border: 1px solid #e5e7eb;
  border-radius: 999px;
  background: #f8fafc;
  color: #334155;
  font-size: 13px;
}

.admin-main {
  min-width: 0;
  flex: 1;
  padding: 24px 28px 32px;
}

@media (max-width: 900px) {
  .admin-layout {
    grid-template-columns: 76px minmax(0, 1fr);
  }

  .brand-box {
    justify-content: center;
    padding: 0;
  }

  .brand-text,
  .side-menu span {
    display: none;
  }

  .admin-header {
    align-items: flex-start;
    flex-direction: column;
  }
}
</style>
