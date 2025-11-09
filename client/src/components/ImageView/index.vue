<template>
  <el-image
      :class="customClass"
      :style="{ width: imageWidth, height: imageHeight }"
      :src="pictureUrl"
      :fit="fit"
  />
</template>

<script setup>
import { onMounted, ref, watch, computed } from "vue";
import config from "@/config/config.js";

const pictureUrl = ref("");

/**
 * 数据传递
 */
const props = defineProps({
  // 图片 URL
  src: {
    type: String,
    default: null,
  },
  width: {
    type: [String, Number], // 允许字符串或数字类型
    default: "100%", // 默认值为 "100%"
  },
  height: {
    type: [String, Number], // 允许字符串或数字类型
    default: "100%", // 默认值为 "100%"
  },
  fit: {
    type: String,
    default: "contain", // 确保 fit 是字符串类型，默认值为 "contain"
  },
  customClass: {
    type: String,
    default: "", // 允许外部传入自定义类名
  },
});

/**
 * 动态计算宽度和高度
 */
const imageWidth = computed(() => {
  return typeof props.width === "number" ? `${props.width}px` : props.width;
});

const imageHeight = computed(() => {
  return typeof props.height === "number" ? `${props.height}px` : props.height;
});

/**
 * 初始化图片 URL
 */
const init = () => {
  if (props.src) {
    let url = props.src;
    if (url.includes("http")) {
      pictureUrl.value = url;
    } else {
      pictureUrl.value = config.baseUrl + url;
    }
  } else {
    pictureUrl.value = ""; // 如果没有提供 src，清空图片 URL
  }
};

// 监听 props.src 的变化
watch(
    () => props.src,
    () => {
      init();
    },
    {
      immediate: true, // 立即执行一次
    }
);

// 组件挂载时初始化
onMounted(() => {
  init();
});
</script>

<style scoped lang="scss">
/* 添加样式（如果有需要） */
</style>