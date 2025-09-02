[![mark一下江南一点雨的微人事开源项目-CSDN博客](https://tse4.mm.bing.net/th/id/OIP.ZqJViI7kQ52qhxvFMRxjvQHaFz?r=0\&pid=Api)](https://blog.csdn.net/tangthh123/article/details/104455402)

《微人事（VHR）》是江南一点雨（松哥）开发并开源的人力资源管理系统，采用 Spring Boot + Vue 技术栈，前后端分离，适用于企业级应用开发学习。([CSDN Blog][1])

---

## 🔧 项目概览

* **项目地址**：[GitHub - lenve/vhr](https://github.com/lenve/vhr) / [Gitee - lenve/vhr](https://gitee.com/lenve/vhr)
* **技术栈**：

    * 后端：Spring Boot、Spring Security、MyBatis、MySQL、Redis、RabbitMQ、WebSocket
    * 前端：Vue 2.x、Element UI、Vue Router、Vuex、Axios
* **功能模块**：

    * 登录与权限管理
    * 部门、职位、职称管理
    * 员工信息管理
    * 工资账套
    * 在线聊天
    * 权限控制与动态菜单
    * 文件上传与 FastDFS 集成
    * 邮件发送（可选）([江南一点雨][2], [Cnblogs][3], [CSDN Blog][4], [GitHub][5], [Gitee][6])

---

## 🛠️ 部署与开发指南

### 1. 环境准备

* **数据库**：MySQL 5.7，创建 `vhr` 数据库并导入 `vhr.sql` 脚本。
* **缓存与消息队列**：

    * Redis：用于缓存管理。
    * RabbitMQ：用于消息队列。
* **开发工具**：

    * 后端：IntelliJ IDEA
    * 前端：Visual Studio Code 或 WebStorm([CSDN Blog][7], [江南一点雨][2])

### 2. 后端配置

* **数据库连接**：在 `vhr-web/src/main/resources/application.yml` 中配置数据库、Redis 和 RabbitMQ 信息。
* **启动方式**：在 IDEA 中运行 `VhrApplication` 类。
* **访问地址**：启动成功后，访问 `http://localhost:8087/index.html`。([江南一点雨][2], [CSDN Blog][1])

### 3. 前端配置

* **依赖安装**：

    * 安装 Node.js 和 npm。
    * 在前端项目根目录下执行 `npm install` 安装依赖。
* **启动项目**：

    * 执行 `npm run serve` 启动前端项目。
* **访问地址**：前端启动成功后，访问 `http://localhost:8080/#/`。([江南一点雨][2], [CSDN Blog][1])

### 4. 二次开发与部署

* **前端打包**：开发完成后，执行 `npm run build` 打包前端文件。
* **文件部署**：将打包后的文件放入后端项目的 `static` 目录下。
* **上线部署**：可使用 Nginx 进行反向代理，解决跨域问题。([江南一点雨][2], [VHR][8])

---

## 📚 学习资源与教程

* **官方文档**：[VHR 项目开发文档](https://vhr.javaboy.org/about)
* **部署视频教程**：[前后端分离项目（微人事）常见部署问题汇总](https://mp.weixin.qq.com/s/dcJv6BIVFPnokI8nBf4IrQ)
* **视频教程合集**：[微人事项目视频教程](https://www.javaboy.org/2019/1014/vhr-video.html)([VHR][8], [Gitee][6], [江南一点雨][9])

---

## 🧠 学习建议

* **前端学习**：掌握 Vue、Element UI、Vue Router、Vuex 等前端技术。
* **后端学习**：深入理解 Spring Boot、Spring Security、MyBatis、Redis、RabbitMQ 等后端技术。
* **项目实践**：通过跟随教程进行项目开发，提升全栈开发能力。([CSDN Blog][4], [CSDN Blog][10], [CSDN Blog][7])

---

如果你对某个模块（如权限管理、在线聊天、文件上传等）感兴趣，欢迎提出，我可以为你提供更详细的讲解和示例代码。

[1]: https://blog.csdn.net/tangthh123/article/details/104455402?utm_source=chatgpt.com "mark一下江南一点雨的微人事开源项目 - CSDN博客"
[2]: https://www.javaboy.org/2020/0302/vhr.html?utm_source=chatgpt.com "前后端分离项目 (微人事)常见部署问题汇总 - 江南一点雨"
[3]: https://www.cnblogs.com/keephub/p/15499246.html?utm_source=chatgpt.com "[项目]vhr 微人事系统 - 西门长海 - 博客园"
[4]: https://blog.csdn.net/qq_35644307/article/details/112515421?utm_source=chatgpt.com "微人事-总结-CSDN博客"
[5]: https://github.com/qiuyunduo/vhr?utm_source=chatgpt.com "GitHub - qiuyunduo/vhr:一个微人事项目（跟着江南一点雨学习的）"
[6]: https://gitee.com/lenve/vhr/blob/master/README_zh.md?utm_source=chatgpt.com "README_zh.md · 江南一点雨/vhr - Gitee"
[7]: https://blog.csdn.net/cenrc/article/details/119849471?utm_source=chatgpt.com "微人事项目学习笔记 - CSDN博客"
[8]: https://vhr.javaboy.org/about?utm_source=chatgpt.com "关于我 - 微人事项目开发文档 - vhr.javaboy.org"
[9]: https://www.javaboy.org/2019/1014/vhr-video.html?utm_source=chatgpt.com "微人事项目视频教程已经开始更新，国庆节有事情做啦！ - 江南一点雨"
[10]: https://blog.csdn.net/weixin_45853881/article/details/115980868?utm_source=chatgpt.com "微人事（vhr）开源项目部署 - CSDN博客"
