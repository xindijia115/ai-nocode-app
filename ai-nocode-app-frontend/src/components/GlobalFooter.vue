<template>
  <a-layout-footer class="global-footer">
    <div class="footer-content">
      <span>DJ毕设</span>
    </div>
  </a-layout-footer>
</template>

<script setup lang="ts">
// Footer 组件无需额外逻辑
</script>

<style scoped lang="css">
.global-footer {
  text-align: center;
  background: #f0f2f5;
  padding: 16px 0;
  position: relative;
  margin-top: auto;
}

.footer-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
  color: rgba(0, 0, 0, 0.65);
  font-size: 14px;
}

@media (max-width: 768px) {
  .footer-content {
    padding: 0 16px;
    font-size: 12px;
  }
}
</style>

