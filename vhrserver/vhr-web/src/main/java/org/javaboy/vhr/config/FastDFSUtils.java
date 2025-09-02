package org.javaboy.vhr.config;

import org.csource.common.MyException;
import org.csource.fastdfs.ClientGlobal;
import org.csource.fastdfs.StorageClient1;
import org.csource.fastdfs.TrackerClient;
import org.csource.fastdfs.TrackerServer;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2020-03-02 23:26
 */

/**
 * FastDFS工具类
 * FastDFS 是一个开源的分布式文件系统，主要包含两个核心角色：
 * - Tracker Server（调度服务器，负责调度、负载均衡）
 * - Storage Server（存储服务器，负责实际文件存储）
 *
 * 工作流程：
 * 客户端 → Tracker → Storage → 存储文件 → 返回文件路径
 *
 * 本工具类主要实现文件上传功能
 */
public class FastDFSUtils {
    // 定义一个静态 StorageClient1 对象，用于和 FastDFS 的存储服务器交互
    private static StorageClient1 client1;

    // 静态代码块：类加载时就会执行，用于初始化 FastDFS 配置
    static {
        try {
            // 加载 FastDFS 客户端配置（通过 fastdfs-client.properties 配置文件）
            ClientGlobal.initByProperties("fastdfs-client.properties");

            // 创建 Tracker 客户端对象（用于连接 Tracker Server）
            TrackerClient trackerClient = new TrackerClient();

            // 通过 TrackerClient 获取一个 TrackerServer 连接（相当于拿到调度服务器的连接）
            TrackerServer trackerServer = trackerClient.getConnection();

            // 通过 TrackerServer 创建一个 StorageClient1（操作文件的核心客户端）
            // 第二个参数是 StorageServer，这里传 null，由 Tracker 动态分配存储服务器
            client1 = new StorageClient1(trackerServer, null);

        } catch (IOException e) {
            // 配置文件加载失败或网络异常
            e.printStackTrace();
        } catch (MyException e) {
            // FastDFS 内部异常
            e.printStackTrace();
        }
    }

    /**
     * 上传文件方法
     * @param file Spring 提供的 MultipartFile（前端上传的文件）
     * @return 返回上传后在 FastDFS 中的文件路径（group + 文件名），失败返回 null
     */
    public static String upload(MultipartFile file) {
        // 获取原始文件名，例如 "test.png"
        String oldName = file.getOriginalFilename();
        try {
            // 调用 FastDFS 提供的上传方法
            // 参数：
            // 1. 文件字节数组
            // 2. 文件后缀（通过文件名截取，例如 "png"）
            // 3. 文件扩展信息（可选，通常传 null）
            return client1.upload_file1(
                    file.getBytes(),
                    oldName.substring(oldName.lastIndexOf(".") + 1),
                    null
            );
        } catch (IOException e) {
            e.printStackTrace();
        } catch (MyException e) {
            e.printStackTrace();
        }
        return null; // 出现异常则返回 null
    }

}
