package org.javaboy.vhr.config;

import javax.imageio.ImageIO;   // 用于图像的读写操作
import java.awt.*;              // 提供绘图、字体、颜色等类
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Random;

/**
 * @作者 江南一点雨
 * @公众号 江南一点雨
 * @微信号 a_java_boy
 * @GitHub https://github.com/lenve
 * @博客 http://wangsong.blog.csdn.net
 * @网站 http://www.javaboy.org
 * @时间 2019-09-29 7:37
 *
 * 功能：
 *   生成验证码图片的工具类（区分人机）。
 *   - 自动生成随机字符验证码
 *   - 使用随机字体、随机颜色绘制验证码
 *   - 绘制干扰线，增加识别难度
 *   - 提供输出方法将图片写到输出流
 */
public class VerificationCode {

	// 验证码图片的宽度
	private int width = 100;
	// 验证码图片的高度
	private int height = 30;
	// 可选字体数组
	private String[] fontNames = { "宋体", "楷体", "隶书", "微软雅黑" };
	// 背景颜色（白色）
	private Color bgColor = new Color(255, 255, 255);
	// 随机数生成器
	private Random random = new Random();
	// 验证码可能包含的字符（数字 + 大小写字母）
	private String codes = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
	// 最终生成的验证码字符串
	private String text;

	/**
	 * 生成一个随机颜色
	 * - 范围限制在 0~150，避免颜色过亮与背景冲突
	 */
	private Color randomColor() {
		int red = random.nextInt(150);
		int green = random.nextInt(150);
		int blue = random.nextInt(150);
		return new Color(red, green, blue);
	}

	/**
	 * 随机生成一个字体
	 * - 从预设字体中随机选择
	 * - 字体样式：常规、粗体、斜体、粗斜体
	 * - 字号在 24~28 之间
	 */
	private Font randomFont() {
		String name = fontNames[random.nextInt(fontNames.length)];
		int style = random.nextInt(4);
		int size = random.nextInt(5) + 24;
		return new Font(name, style, size);
	}

	/**
	 * 随机生成一个字符
	 * - 从 codes 字符集中随机抽取一个
	 */
	private char randomChar() {
		return codes.charAt(random.nextInt(codes.length()));
	}

	/**
	 * 创建空白的验证码图片
	 * - 创建指定宽高的 BufferedImage
	 * - 背景填充为白色
	 */
	private BufferedImage createImage() {
		// TYPE_INT_RGB 表示 RGB 三原色图像
		BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		Graphics2D g2 = (Graphics2D) image.getGraphics();
		g2.setColor(bgColor); // 设置背景颜色
		g2.fillRect(0, 0, width, height); // 填充矩形区域
		return image;
	}

	/**
	 * 生成验证码图片
	 * - 随机绘制 4 个字符
	 * - 为每个字符设置随机字体和颜色
	 * - 绘制干扰线
	 * - 保存最终验证码字符串
	 */
	public BufferedImage getImage() {
		BufferedImage image = createImage();
		Graphics2D g2 = (Graphics2D) image.getGraphics();
		StringBuffer sb = new StringBuffer();

		// 绘制 4 个随机字符
		for (int i = 0; i < 4; i++) {
			String s = randomChar() + "";
			sb.append(s); // 拼接验证码字符
			g2.setColor(randomColor()); // 随机颜色
			g2.setFont(randomFont());   // 随机字体
			float x = i * width * 1.0f / 4; // 每个字符的横坐标
			g2.drawString(s, x, height - 8); // 绘制字符
		}

		this.text = sb.toString(); // 保存验证码文本
		drawLine(image); // 添加干扰线
		return image;
	}

	/**
	 * 绘制干扰线
	 * - 增加机器识别的难度
	 */
	private void drawLine(BufferedImage image) {
		Graphics2D g2 = (Graphics2D) image.getGraphics();
		int num = 5; // 绘制 5 条干扰线
		for (int i = 0; i < num; i++) {
			int x1 = random.nextInt(width);
			int y1 = random.nextInt(height);
			int x2 = random.nextInt(width);
			int y2 = random.nextInt(height);
			g2.setColor(randomColor());           // 随机颜色
			g2.setStroke(new BasicStroke(1.5f)); // 设置线条粗细
			g2.drawLine(x1, y1, x2, y2);         // 绘制干扰线
		}
	}

	/**
	 * 获取生成的验证码字符串
	 */
	public String getText() {
		return text;
	}

	/**
	 * 将验证码图片写入输出流（通常是 HTTP 响应输出流）
	 *
	 * @param image 验证码图片
	 * @param out   输出流（如 response.getOutputStream()）
	 */
	public static void output(BufferedImage image, OutputStream out) throws IOException {
		ImageIO.write(image, "JPEG", out);
	}
}
