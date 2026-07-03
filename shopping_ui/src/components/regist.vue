<template>
  <div class="auth-shell register-shell">
    <section class="auth-panel register-panel">
      <div class="panel-header">
        <span>创建账号</span>
        <h2>用户注册</h2>
        <p>创建后可返回登录页进入管理控制台</p>
      </div>

      <el-form ref="registerForm" :model="userInfo" :rules="rules" label-position="top" class="auth-form" @keyup.enter.native="regist">
        <el-form-item label="用户名" prop="username">
          <el-input v-model.trim="userInfo.username" clearable placeholder="请输入用户名" prefix-icon="el-icon-user"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="userInfo.password" show-password placeholder="请输入密码" prefix-icon="el-icon-lock"></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input v-model="userInfo.confirmPassword" show-password placeholder="请再次输入密码" prefix-icon="el-icon-lock"></el-input>
        </el-form-item>
        <div class="form-actions">
          <el-button @click="resetForm">重置</el-button>
          <el-button type="primary" :loading="loading" @click="regist">注册</el-button>
        </div>
      </el-form>

      <div class="auth-footer">
        <span>已有账号？</span>
        <el-button type="text" @click="$router.replace('/')">返回登录</el-button>
      </div>
    </section>
  </div>
</template>

<script>
import axios from 'axios'
import Qs from 'qs'

const BASE_URL = 'http://localhost:1314'

export default {
  name: 'regist',
  data () {
    const samePassword = (rule, value, callback) => {
      if (value !== this.userInfo.password) {
        callback(new Error('两次输入的密码不一致'))
      } else {
        callback()
      }
    }
    return {
      loading: false,
      userInfo: {
        username: '',
        password: '',
        confirmPassword: ''
      },
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 3, max: 20, message: '用户名长度为 3-20 位', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 3, max: 20, message: '密码长度为 3-20 位', trigger: 'blur' }
        ],
        confirmPassword: [
          { required: true, message: '请确认密码', trigger: 'blur' },
          { validator: samePassword, trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    resetForm () {
      this.$refs.registerForm.resetFields()
    },
    regist () {
      this.$refs.registerForm.validate(valid => {
        if (!valid) return
        this.loading = true
        const payload = {
          username: this.userInfo.username,
          password: this.userInfo.password
        }
        axios({
          headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
          method: 'post',
          url: BASE_URL + '/register',
          data: Qs.stringify(payload)
        }).then(res => {
          if (res.data.code === 200) {
            this.$message.success(res.data.msg || '注册成功')
            this.$router.replace('/')
          } else {
            this.$message.error(res.data.msg || '注册失败')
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
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 32px 20px;
  background:
    radial-gradient(circle at top left, rgba(37, 99, 235, 0.13), transparent 34%),
    linear-gradient(135deg, #f8fafc 0%, #eef4fb 100%);
}

.auth-panel {
  width: 100%;
  max-width: 470px;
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

.form-actions {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 8px;
}

.form-actions .el-button {
  min-width: 96px;
  height: 40px;
}

.auth-footer {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
  margin-top: 22px;
  color: #64748b;
}
</style>
