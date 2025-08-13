# 构建阶段
FROM node:20-alpine AS build
WORKDIR /app

# 复制依赖配置，安装依赖
COPY package*.json ./
RUN npm install --registry=https://registry.npmmirror.com

# 复制项目代码，执行构建
COPY . .
RUN npm run build

# 运行阶段：用 nginx 提供静态文件服务
FROM nginx:1.27-alpine
# 清空默认网页目录
RUN rm -rf /usr/share/nginx/html/*

# 复制构建产物到 nginx 默认目录
COPY --from=build /app/dist /usr/share/nginx/html

# 复制自定义 nginx 配置（可选，针对 SPA 路由）
COPY nginx.conf /etc/nginx/conf.d/default.conf

# 暴露 80 端口
EXPOSE 80

# 启动 nginx
CMD ["nginx", "-g", "daemon off;"]
