<template>
  <div class="dashboard-page">
    <div class="metric-grid">
      <section class="metric-card status-card">
        <div class="metric-icon"><i class="el-icon-connection"></i></div>
        <span>系统状态</span>
        <strong>运行中</strong>
        <p>前端已接入 localhost:1314</p>
      </section>
      <section class="metric-card">
        <div class="metric-icon"><i class="el-icon-user"></i></div>
        <span>用户模块</span>
        <strong>CRUD</strong>
        <p>新增、删除、修改、分页、搜索</p>
      </section>
      <section class="metric-card">
        <div class="metric-icon"><i class="el-icon-brush"></i></div>
        <span>界面风格</span>
        <strong>Light</strong>
        <p>浅色企业后台布局</p>
      </section>
    </div>

    <section class="overview-panel">
      <div class="overview-copy">
        <span class="eyebrow">Overview</span>
        <h2>工作台概览</h2>
        <p>当前项目已按现有后端接口整理用户管理流程。请从左侧进入“用户管理”维护 user 表数据。</p>
      </div>
      <div class="overview-list">
        <div><strong>01</strong><span>接口文档已整理到 doc 目录</span></div>
        <div><strong>02</strong><span>用户列表支持前端分页与模糊搜索</span></div>
        <div><strong>03</strong><span>页面风格统一为浅色企业后台</span></div>
      </div>
    </section>
  </div>
</template>

<script>
export default {
  name: 'welcome'
}
</script>

<style scoped>
.dashboard-page {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.metric-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 16px;
}

.metric-card,
.overview-panel {
  background: #fff;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  box-shadow: 0 16px 40px rgba(15, 23, 42, 0.06);
}

.metric-card {
  min-height: 160px;
  padding: 22px;
  position: relative;
  overflow: hidden;
}

.metric-icon {
  width: 38px;
  height: 38px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 16px;
  border-radius: 8px;
  background: #eff6ff;
  color: #2563eb;
  font-size: 20px;
}

.metric-card span {
  color: #64748b;
  font-size: 13px;
}

.metric-card strong {
  display: block;
  margin: 8px 0 6px;
  color: #111827;
  font-size: 30px;
  line-height: 38px;
  letter-spacing: 0;
}

.metric-card p,
.overview-copy p,
.overview-list span {
  margin: 0;
  color: #64748b;
  line-height: 24px;
}

.overview-panel {
  min-height: 300px;
  display: grid;
  grid-template-columns: minmax(0, 1.2fr) minmax(280px, 0.8fr);
  gap: 24px;
  padding: 28px;
}

.eyebrow {
  color: #2563eb;
  font-size: 13px;
  font-weight: 700;
}

.overview-copy h2 {
  margin: 10px 0 12px;
  color: #111827;
  font-size: 24px;
  line-height: 32px;
}

.overview-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.overview-list div {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 14px;
  background: #f8fafc;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
}

.overview-list strong {
  color: #2563eb;
}

@media (max-width: 1100px) {
  .metric-grid,
  .overview-panel {
    grid-template-columns: 1fr;
  }
}
</style>
