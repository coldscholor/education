# 前端环境搭建指南

## 📋 需要安装的软件

### 1. Node.js（必需）

Node.js 是 JavaScript 运行环境，包含了 npm 包管理器。

**推荐版本：Node.js 18.x 或 20.x LTS（长期支持版本）**

#### 下载地址：
- 官网：https://nodejs.org/
- 中文网：https://nodejs.org/zh-cn/

#### 安装步骤：
1. 访问官网，下载 **LTS 版本**（推荐 20.x）
2. 下载 Windows 安装包（.msi 文件）
3. 双击安装包，按照向导安装
4. 安装时勾选 "Automatically install the necessary tools"（自动安装必要工具）
5. 安装完成后，重启命令行窗口

#### 验证安装：
```bash
node -v
# 应该显示：v20.x.x

npm -v
# 应该显示：10.x.x
```

---

## 🚀 安装完成后的配置

### 1. 配置 npm 镜像源（可选但强烈推荐）

由于国内网络原因，建议使用淘宝镜像加速：

```bash
# 设置淘宝镜像
npm config set registry https://registry.npmmirror.com

# 验证配置
npm config get registry
# 应该显示：https://registry.npmmirror.com/
```

### 2. 安装前端依赖

进入前端项目目录并安装依赖：

```bash
# 进入前端目录
cd frontend

# 安装依赖（首次运行需要几分钟）
npm install

# 如果安装失败，尝试清理缓存后重新安装
npm cache clean --force
npm install
```

---

## 🎯 启动前端开发服务器

安装完成后，就可以启动前端了：

```bash
# 在 frontend 目录下运行
npm run dev
```

启动成功后，会显示：
```
VITE v4.4.9  ready in XXX ms
➜  Local:   http://localhost:3000/
```

然后在浏览器访问：http://localhost:3000

---

## 🛠️ 可选工具（推荐安装）

### 1. Visual Studio Code（代码编辑器）
- 下载：https://code.visualstudio.com/
- 推荐插件：
  - Vue Language Features (Volar)
  - ESLint
  - Prettier

### 2. Git（版本控制）
- 下载：https://git-scm.com/
- 用于代码版本管理

---

## 📝 快速启动步骤总结

1. **安装 Node.js**
   - 下载：https://nodejs.org/
   - 选择 LTS 版本（20.x）
   - 安装后重启命令行

2. **验证安装**
   ```bash
   node -v
   npm -v
   ```

3. **配置镜像（可选）**
   ```bash
   npm config set registry https://registry.npmmirror.com
   ```

4. **安装前端依赖**
   ```bash
   cd frontend
   npm install
   ```

5. **启动前端服务**
   ```bash
   npm run dev
   ```

6. **访问应用**
   - 打开浏览器访问：http://localhost:3000

---

## ❓ 常见问题

### Q1: npm install 很慢或失败？
**A:** 使用淘宝镜像：
```bash
npm config set registry https://registry.npmmirror.com
npm install
```

### Q2: 端口 3000 被占用？
**A:** 修改 `frontend/vite.config.js` 中的端口：
```javascript
export default defineConfig({
  server: {
    port: 3001  // 改成其他端口
  }
})
```

### Q3: 启动时报错 "command not found"？
**A:** 
1. 确认 Node.js 已正确安装
2. 重启命令行窗口
3. 检查环境变量是否配置正确

### Q4: 需要安装 Python 吗？
**A:** 不需要。Node.js 安装时会自动处理编译工具。

---

## 🎉 安装完成检查清单

- [ ] Node.js 已安装（node -v 显示版本号）
- [ ] npm 已安装（npm -v 显示版本号）
- [ ] npm 镜像已配置（可选）
- [ ] 前端依赖已安装（frontend/node_modules 目录存在）
- [ ] 前端服务可以启动（npm run dev 成功）
- [ ] 浏览器可以访问 http://localhost:3000

---

## 📞 需要帮助？

如果遇到问题，请提供以下信息：
1. 操作系统版本
2. Node.js 版本（node -v）
3. 具体的错误信息
4. 执行的命令

祝你安装顺利！🎊
