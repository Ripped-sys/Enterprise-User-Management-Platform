<template>
  <div class="page-card product-page">
    <div class="page-toolbar">
      <div>
        <el-breadcrumb separator-class="el-icon-arrow-right">
          <el-breadcrumb-item :to="{ path: '/welcome' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item>业务管理</el-breadcrumb-item>
          <el-breadcrumb-item>商品管理</el-breadcrumb-item>
        </el-breadcrumb>
        <h3>商品管理</h3>
      </div>
      <el-button type="primary" icon="el-icon-plus" disabled>新增商品</el-button>
    </div>

    <div class="empty-panel">
      <el-empty description="当前后端未提供商品管理接口，页面已保留企业后台风格占位。">
        <el-button type="primary" plain disabled>等待接口接入</el-button>
      </el-empty>
    </div>
  </div>
</template>

<script>
export default {
  name: 'prodList'
}
</script>

<style scoped>
.page-card {
  min-height: 520px;
  padding: 22px;
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  box-shadow: 0 16px 40px rgba(15, 23, 42, 0.06);
}

.page-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 24px;
}

.page-toolbar h3 {
  margin: 12px 0 0;
  color: #111827;
  font-size: 20px;
  line-height: 28px;
  letter-spacing: 0;
}

.empty-panel {
  min-height: 360px;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px dashed #d7dee8;
  border-radius: 8px;
  background: #f8fafc;
}

@media (max-width: 900px) {
  .page-toolbar {
    align-items: flex-start;
    flex-direction: column;
  }
}
</style>
