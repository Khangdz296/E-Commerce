package filter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import org.apache.commons.text.StringEscapeUtils;

public class XSSRequestWrapper extends HttpServletRequestWrapper {

    public XSSRequestWrapper(HttpServletRequest request) {
        super(request);
    }

    // Xử lý cho trường hợp lấy 1 tham số (vd: request.getParameter("name"))
    @Override
    public String getParameter(String name) {
        String value = super.getParameter(name);
        return encodeHTML(value);
    }

    // Xử lý cho trường hợp lấy nhiều giá trị (vd: checkbox, mảng)
    @Override
    public String[] getParameterValues(String name) {
        String[] values = super.getParameterValues(name);
        if (values == null)
            return null;

        String[] encodedValues = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            encodedValues[i] = encodeHTML(values[i]);
        }
        return encodedValues;
    }

    // Hàm thực hiện mã hóa
    private String encodeHTML(String value) {
        if (value == null)
            return null;
        // Chuyển <script> thành &lt;script&gt;
        return StringEscapeUtils.escapeHtml4(value);
    }
}