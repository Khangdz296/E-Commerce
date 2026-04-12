package filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter({ "/admin", "/admin/*" })
public class AdminFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        // Kiểm tra quyền Admin
        boolean isLoggedInAsAdmin = (session != null && Boolean.TRUE.equals(session.getAttribute("isAdmin")));

        if (isLoggedInAsAdmin) {
            // Hợp lệ -> Cho request đi tiếp tới đích đến
            chain.doFilter(request, response);
        } else {
            // Không hợp lệ -> Đẩy về trang đăng nhập
            res.sendRedirect(req.getContextPath() + "/client/login");
        }
    }

    @Override
    public void destroy() {
    }
}
