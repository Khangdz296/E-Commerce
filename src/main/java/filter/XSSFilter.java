package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

// Chú thích này giúp Filter tự động chạy mà không cần cấu hình web.xml
@WebFilter(filterName = "XSSFilter", urlPatterns = {"/*"})
public class XSSFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Khởi tạo nếu cần
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        
        // Bọc request gốc vào XSSRequestWrapper
        XSSRequestWrapper wrappedRequest = new XSSRequestWrapper(req);
        
        // Chuyển tiếp request đã được bọc đi tiếp các Servlet/JSP phía sau
        chain.doFilter(wrappedRequest, response);
    }

    @Override
    public void destroy() {
        // Dọn dẹp tài nguyên
    }
}