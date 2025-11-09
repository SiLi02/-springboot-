import { defineConfig } from "vite";
import vue from "@vitejs/plugin-vue";

export default defineConfig({
  base: process.env.NODE_ENV === 'production' ? '/springbootS6YiS6/client/dist/' : '/',
  plugins: [vue()],
  resolve: {
    alias: {
      "@": "/src",
    },
  },
  server: {
    proxy: {
      '/springbootS6YiS6': {
        target: 'http://127.0.0.1:9999/springbootS6YiS6',
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/springbootS6YiS6/, '')
      }
    }
  },
});
