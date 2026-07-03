<template>
  <div class="auth-shell">
    <section class="auth-hero">
      <div class="hero-topline">
        <span class="hero-logo">RI</span>
        <span>Ripped Admin</span>
      </div>
      <div class="hero-copy">
        <span class="eyebrow">Enterprise Console</span>
        <h1>企业级用户管理平台</h1>
        <p>浅色、稳定、清晰的后台登录入口，面向基础数据维护与用户管理场景。</p>
      </div>
      <div class="hero-features">
        <div>
          <i class="el-icon-monitor"></i>
          <strong>Light UI</strong>
          <span>浅色工作台</span>
        </div>
        <div>
          <i class="el-icon-connection"></i>
          <strong>Stable API</strong>
          <span>接口稳定接入</span>
        </div>
      </div>
    </section>

    <section class="auth-panel">
      <div class="panel-header">
        <span>欢迎回来</span>
        <h2>账号登录</h2>
        <p>请输入账号信息进入管理控制台</p>
      </div>

      <el-form ref="loginForm" :model="userInfo" :rules="rules" label-position="top" class="auth-form" @keyup.enter.native="login">
        <el-form-item label="用户名" prop="username">
          <el-input v-model.trim="userInfo.username" clearable placeholder="请输入用户名" prefix-icon="el-icon-user"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="userInfo.password" show-password placeholder="请输入密码" prefix-icon="el-icon-lock"></el-input>
        </el-form-item>
        <el-button class="auth-submit" type="primary" :loading="loading" @click="login">登录</el-button>
      </el-form>

      <div class="auth-footer">
        <span>还没有账号？</span>
        <el-button type="text" @click="goRegister">立即注册</el-button>
      </div>
    </section>
  </div>
</template>

<script>
import axios from 'axios'
import Qs from 'qs'

const BASE_URL = 'http://localhost:1314'

export default {
  name: 'login',
  data () {
    return {
      loading: false,
      userInfo: {
        username: '',
        password: ''
      },
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 3, max: 20, message: '用户名长度为 3-20 位', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 3, max: 20, message: '密码长度为 3-20 位', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    goRegister () {
      this.$router.replace('/regist')
    },
    login () {
      this.$refs.loginForm.validate(valid => {
        if (!valid) return
        this.loading = true
        axios({
          headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
          method: 'post',
          url: BASE_URL + '/login',
          data: Qs.stringify(this.userInfo)
        }).then(res => {
          if (res.data.code === 200) {
            window.localStorage.setItem('loginUser', this.userInfo.username)
            this.$message.success(res.data.msg || '登录成功')
            this.$router.replace('/index')
          } else {
            this.$message.error(res.data.msg || '用户名或密码错误')
          }
        }).catch(() => {
          this.$message.error('无法连接后端服务，请确认 localhost:1314 已启动')
        }).finally(() => {
          this.loading = false
        })
      })
    }
  }
}
</script>

<style scoped>
.auth-shell {
  min-height: 100vh;
  display: grid;
  grid-template-columns: minmax(420px, 0.95fr) minmax(380px, 520px);
  align-items: center;
  gap: 56px;
  padding: 56px 8vw;
  background:
    radial-gradient(circle at top left, rgba(37, 99, 235, 0.13), transparent 34%),
    linear-gradient(135deg, #f8fafc 0%, #eef4fb 100%);
}

.auth-hero,
.auth-panel {
  min-width: 0;
}

.hero-topline {
  display: inline-flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 72px;
  color: #111827;
  font-size: 18px;
  font-weight: 700;
}

.hero-logo {
  width: 44px;
  height: 44px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  background: #2563eb;
  color: #fff;
  box-shadow: 0 14px 30px rgba(37, 99, 235, 0.22);
}

.eyebrow {
  color: #2563eb;
  font-size: 13px;
  font-weight: 700;
}

.hero-copy h1 {
  max-width: 560px;
  margin: 14px 0 18px;
  color: #111827;
  font-size: 46px;
  line-height: 58px;
  letter-spacing: 0;
}

.hero-copy p {
  max-width: 520px;
  margin: 0;
  color: #64748b;
  font-size: 17px;
  line-height: 30px;
}

.hero-features {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 180px));
  gap: 16px;
  margin-top: 42px;
}

.hero-features div {
  padding: 18px;
  background: rgba(255, 255, 255, 0.72);
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  box-shadow: 0 12px 30px rgba(15, 23, 42, 0.05);
}

.hero-features i {
  color: #2563eb;
  font-size: 22px;
}

.hero-features strong,
.hero-features span {
  display: block;
}

.hero-features strong {
  margin: 12px 0 4px;
  color: #111827;
}

.hero-features span {
  color: #64748b;
  font-size: 13px;
}

.auth-panel {
  width: 100%;
  padding: 38px;
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  box-shadow: 0 24px 70px rgba(15, 23, 42, 0.14);
}

.panel-header span {
  color: #2563eb;
  font-size: 13px;
  font-weight: 700;
}

.panel-header h2 {
  margin: 10px 0 8px;
  color: #111827;
  font-size: 28px;
  line-height: 36px;
  letter-spacing: 0;
}

.panel-header p {
  margin: 0 0 28px;
  color: #64748b;
  line-height: 24px;
}

.auth-form /deep/ .el-form-item__label {
  padding-bottom: 8px;
  color: #334155;
  font-weight: 600;
}

.auth-form /deep/ .el-input__inner {
  height: 44px;
  line-height: 44px;
  background: #f8fafc;
}

.auth-submit {
  width: 100%;
  height: 44px;
  margin-top: 8px;
  font-size: 15px;
}

.auth-footer {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
  margin-top: 22px;
  color: #64748b;
}

@media (max-width: 980px) {
  .auth-shell {
    grid-template-columns: 1fr;
    gap: 28px;
    padding: 32px 20px;
  }

  .hero-topline {
    margin-bottom: 34px;
  }

  .hero-copy h1 {
    font-size: 34px;
    line-height: 44px;
  }

  .auth-panel {
    max-width: 520px;
  }
}
</style>
