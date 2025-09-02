/**
 * @function
 * @author zd
 * @date [2025/6/24]
 * @version 1.0
 */
package org.javaboy.vhr.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

public class Jwt {

    /**
     * 创建 JWT 工具类
     */

//    import io.jsonwebtoken.*;
//import java.util.Date;
//import java.util.Map;
//
//    public class JwtUtil {
//        private String secretKey = "mySecretKey"; // 你可以把这个密钥放在配置文件中
//
//        // 生成 JWT
//        public String generateToken(String username) {
//            return Jwts.builder()
//                    .setSubject(username)
//                    .setIssuedAt(new Date())
//                    .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1小时过期
//                    .signWith(SignatureAlgorithm.HS256, secretKey)
//                    .compact();
//        }
//
//        // 从 JWT 中提取用户名
//        public String extractUsername(String token) {
//            return Jwts.parser()
//                    .setSigningKey(secretKey)
//                    .parseClaimsJws(token)
//                    .getBody()
//                    .getSubject();
//        }
//
//        // 验证 JWT 是否有效
//        public boolean validateToken(String token, String username) {
//            return username.equals(extractUsername(token)) && !isTokenExpired(token);
//        }
//
//        // 检查 JWT 是否已过期
//        private boolean isTokenExpired(String token) {
//            Date expiration = Jwts.parser()
//                    .setSigningKey(secretKey)
//                    .parseClaimsJws(token)
//                    .getBody()
//                    .getExpiration();
//            return expiration.before(new Date());
//        }
//    }


    /**
     * SecurityConfig 类
      */
//    @Configuration
//    @EnableWebSecurity
//    public class SecurityConfig {
//
//        private final JwtUtil jwtUtil;
//        private final UserDetailsService userDetailsService; // Usually injected as well
//
//        public SecurityConfig(JwtUtil jwtUtil, UserDetailsService userDetailsService) {
//            this.jwtUtil = jwtUtil;
//            this.userDetailsService = userDetailsService;
//        }
//
//        @Bean
//        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//            http.csrf(csrf -> csrf.disable())
//                    .authorizeHttpRequests(auth -> auth
//                            .requestMatchers("/authenticate").permitAll()
//                            .anyRequest().authenticated()
//                    )
//                    // Here you would also configure session management to be stateless
//                    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                    // Add your custom filter before the standard username/password filter
//                    .addFilterBefore(new JwtAuthenticationFilter(jwtUtil, userDetailsService), UsernamePasswordAuthenticationFilter.class);
//
//            return http.build();
//        }
//
//        @Bean
//        public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
//            return authenticationConfiguration.getAuthenticationManager();
//        }
//
//        @Bean
//        public PasswordEncoder passwordEncoder() {
//            return new BCryptPasswordEncoder();
//        }
//    }

/**
 * pring Security 过滤器链的一部分，对每个传入的请求执行操作
 * 检查请求的 Authorization 请求头中是否包含 JWT。
 * 如果存在 Token，则使用 JwtUtil 对其进行验证。
 * 如果 Token 有效，则提取用户的身份信息并创建一个 Authentication 对象。
 * 将这个 Authentication 对象放入 SecurityContextHolder 中，从而在当前请求的生命周期内有效地认证用户。
 * 无论是否找到了 Token，都让请求继续在过滤器链中传递下去。
 *
 */
//    public class JwtAuthenticationFilter extends OncePerRequestFilter {
//
//        private AuthenticationManager authenticationManager;
//        private JwtUtil jwtUtil;
//
//        public JwtAuthenticationFilter(AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
//            this.authenticationManager = authenticationManager;     认证凭证（如用户名/密码）
//            this.jwtUtil = jwtUtil;
//        }
//
//        @Override
//        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//                throws ServletException, IOException {
//
//            String jwt = getJwtFromRequest(request);
//            if (jwt != null && jwtUtil.validateToken(jwt, jwtUtil.extractUsername(jwt))) {
//                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
//                        jwtUtil.extractUsername(jwt), null, null);
//                SecurityContextHolder.getContext().setAuthentication(authentication);
//            }
//            filterChain.doFilter(request, response);    请求和响应对象传递给链中的下一个过滤器
//        }
//

//        private String getJwtFromRequest(HttpServletRequest request) {
//            String bearerToken = request.getHeader("Authorization");
//            if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
//                return bearerToken.substring(7);
//            }
//            return null;
//        }
//    }



/**
 * 认证端点
 */
//    @RestController
//    public class AuthenticationController {
//
//        private JwtUtil jwtUtil;
//
//        public AuthenticationController(JwtUtil jwtUtil) {
//            this.jwtUtil = jwtUtil;
//        }
//
//        @PostMapping("/authenticate")
//        public String authenticate(@RequestBody UserLoginRequest userLoginRequest) {
//            // 这里可以验证用户的用户名和密码
//            // 如果验证通过，生成 JWT
//            return jwtUtil.generateToken(userLoginRequest.getUsername());
//        }
//    }








}
