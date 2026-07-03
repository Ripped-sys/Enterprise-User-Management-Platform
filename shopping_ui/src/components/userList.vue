<template>
  <div class="page-card">
    <div class="page-toolbar">
      <div>
        <el-breadcrumb separator-class="el-icon-arrow-right">
          <el-breadcrumb-item :to="{ path: '/welcome' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item>系统管理</el-breadcrumb-item>
          <el-breadcrumb-item>用户管理</el-breadcrumb-item>
        </el-breadcrumb>
        <h3>用户管理</h3>
      </div>
      <el-button type="primary" icon="el-icon-plus" @click="openAddDialog">新增用户</el-button>
    </div>

    <div class="filter-bar">
      <el-input v-model.trim="search" clearable placeholder="按用户 ID、用户名或密码搜索" prefix-icon="el-icon-search" @clear="handleSearch" @keyup.enter.native="handleSearch"></el-input>
      <el-button icon="el-icon-search" @click="handleSearch">搜索</el-button>
      <el-button @click="resetSearch">重置</el-button>
    </div>

    <el-table v-loading="loading" :data="pagedUsers" border stripe empty-text="暂无用户数据">
      <el-table-column prop="userId" label="用户 ID" width="120"></el-table-column>
      <el-table-column prop="username" label="用户名" min-width="180"></el-table-column>
      <el-table-column prop="password" label="密码" min-width="180" show-overflow-tooltip></el-table-column>
      <el-table-column label="操作" width="190" fixed="right">
        <template slot-scope="scope">
          <el-button type="primary" icon="el-icon-edit" plain size="mini" @click="openUpdate(scope.row)">编辑</el-button>
          <el-button type="danger" icon="el-icon-delete" plain size="mini" @click="deleteUser(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination-row">
      <span>共 {{ filteredUsers.length }} 条</span>
      <el-pagination
        background
        layout="sizes, prev, pager, next, jumper"
        :total="filteredUsers.length"
        :page-sizes="[5, 10, 20, 50]"
        :page-size="pageSize"
        :current-page.sync="curPage"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange">
      </el-pagination>
    </div>

    <el-dialog title="新增用户" :visible.sync="addUserDialog" width="460px" @close="clearAddForm">
      <el-form :model="addUserForm" :rules="userRules" ref="addForm" label-width="84px">
        <el-form-item prop="username" label="用户名">
          <el-input v-model.trim="addUserForm.username" autocomplete="off" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item prop="password" label="密码">
          <el-input v-model="addUserForm.password" show-password autocomplete="off" placeholder="请输入密码"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="addUserDialog = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="addUser">确定</el-button>
      </div>
    </el-dialog>

    <el-dialog title="编辑用户" :visible.sync="updateUserDialog" width="460px" @close="clearUpdateForm">
      <el-form :model="updateUserForm" :rules="userRules" ref="updateForm" label-width="84px">
        <el-form-item label="用户 ID">
          <el-input v-model="updateUserForm.userId" disabled></el-input>
        </el-form-item>
        <el-form-item prop="username" label="用户名">
          <el-input v-model.trim="updateUserForm.username" autocomplete="off" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item prop="password" label="密码">
          <el-input v-model="updateUserForm.password" show-password autocomplete="off" placeholder="请输入密码"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="updateUserDialog = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="updateUser">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import axios from 'axios'
import Qs from 'qs'

const BASE_URL = 'http://localhost:1314'

export default {
  name: 'userList',
  data () {
    return {
      loading: false,
      saving: false,
      users: [],
      search: '',
      appliedSearch: '',
      curPage: 1,
      pageSize: 5,
      addUserDialog: false,
      updateUserDialog: false,
      addUserForm: {
        username: '',
        password: ''
      },
      updateUserForm: {
        userId: '',
        username: '',
        password: ''
      },
      userRules: {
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
  computed: {
    filteredUsers () {
      const keyword = this.appliedSearch.toLowerCase()
      if (!keyword) return this.users
      return this.users.filter(item => {
        return [item.userId, item.username, item.password].some(value => String(value || '').toLowerCase().indexOf(keyword) > -1)
      })
    },
    pagedUsers () {
      const start = (this.curPage - 1) * this.pageSize
      return this.filteredUsers.slice(start, start + this.pageSize)
    }
  },
  mounted () {
    this.getUserList()
  },
  methods: {
    getUserList () {
      this.loading = true
      axios.get(BASE_URL + '/userList').then(res => {
        if (res.data.code === 200) {
          this.users = Array.isArray(res.data.date) ? res.data.date : []
          this.keepPageInRange()
        } else {
          this.$message.error(res.data.msg || '用户列表加载失败')
        }
      }).catch(() => {
        this.$message.error('无法连接后端服务，请确认 localhost:1314 已启动')
      }).finally(() => {
        this.loading = false
      })
    },
    handleSearch () {
      this.appliedSearch = this.search
      this.curPage = 1
    },
    resetSearch () {
      this.search = ''
      this.appliedSearch = ''
      this.curPage = 1
    },
    handleSizeChange (size) {
      this.pageSize = size
      this.curPage = 1
    },
    handleCurrentChange (page) {
      this.curPage = page
    },
    keepPageInRange () {
      const maxPage = Math.max(1, Math.ceil(this.filteredUsers.length / this.pageSize))
      if (this.curPage > maxPage) this.curPage = maxPage
    },
    openAddDialog () {
      this.addUserDialog = true
    },
    addUser () {
      this.$refs.addForm.validate(valid => {
        if (!valid) return
        this.saving = true
        axios({
          headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
          method: 'post',
          url: BASE_URL + '/register',
          data: Qs.stringify(this.addUserForm)
        }).then(res => {
          if (res.data.code === 200) {
            this.$message.success(res.data.msg || '新增成功')
            this.addUserDialog = false
            this.getUserList()
          } else {
            this.$message.error(res.data.msg || '新增失败')
          }
        }).catch(() => {
          this.$message.error('新增失败，请确认后端服务已启动')
        }).finally(() => {
          this.saving = false
        })
      })
    },
    clearAddForm () {
      if (this.$refs.addForm) this.$refs.addForm.resetFields()
    },
    openUpdate (row) {
      this.updateUserForm = Object.assign({}, row)
      this.updateUserDialog = true
    },
    updateUser () {
      this.$refs.updateForm.validate(valid => {
        if (!valid) return
        this.saving = true
        axios({
          headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
          method: 'post',
          url: BASE_URL + '/updUser',
          data: Qs.stringify(this.updateUserForm)
        }).then(res => {
          if (res.data.code === 200) {
            this.$message.success(res.data.msg || '修改成功')
            this.updateUserDialog = false
            this.getUserList()
          } else {
            this.$message.error(res.data.msg || '修改失败')
          }
        }).catch(() => {
          this.$message.error('修改失败，请确认后端服务已启动')
        }).finally(() => {
          this.saving = false
        })
      })
    },
    clearUpdateForm () {
      if (this.$refs.updateForm) this.$refs.updateForm.resetFields()
    },
    deleteUser (row) {
      this.$confirm('确认删除用户 ' + row.username + ' 吗？', '删除确认', {
        confirmButtonText: '删除',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        axios({
          headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
          method: 'post',
          url: BASE_URL + '/delUser',
          data: Qs.stringify({ userId: row.userId })
        }).then(res => {
          if (res.data.code === 200) {
            this.$message.success(res.data.msg || '删除成功')
            this.getUserList()
          } else {
            this.$message.error(res.data.msg || '删除失败')
          }
        }).catch(() => {
          this.$message.error('删除失败，请确认后端删除接口可用')
        })
      }).catch(() => {})
    }
  }
}
</script>

<style scoped>
.page-card {
  padding: 22px;
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  box-shadow: 0 16px 40px rgba(15, 23, 42, 0.06);
}

.page-toolbar,
.pagination-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
}

.page-toolbar h3 {
  margin: 12px 0 0;
  color: #111827;
  font-size: 20px;
  letter-spacing: 0;
}

.filter-bar {
  display: grid;
  grid-template-columns: minmax(260px, 420px) auto auto 1fr;
  gap: 10px;
  margin: 22px 0;
}

.pagination-row {
  margin-top: 18px;
  color: #64748b;
}

@media (max-width: 900px) {
  .page-toolbar,
  .pagination-row {
    align-items: flex-start;
    flex-direction: column;
  }

  .filter-bar {
    grid-template-columns: 1fr;
  }
}
</style>
