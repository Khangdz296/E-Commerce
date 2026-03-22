# E-Commerce Web Application

Một dự án website thương mại điện tử được xây dựng trên nền tảng **Java Servlet** và **Jakarta EE**, sử dụng **Hibernate ORM** để tương tác với cơ sở dữ liệu. Dự án cung cấp đầy đủ các tính năng cơ bản của một trang web bán hàng trực tuyến.

## Công nghệ sử dụng (Tech Stack)

* **Ngôn ngữ:** Java (JDK 17/21) ![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
* **Backend:** Java Servlet, JSP, JSTL ![Jakarta EE](https://img.shields.io/badge/Jakarta_EE-10-00529B?style=flat-square&logo=eclipse-foundation&logoColor=white)
* **ORM / Database Access:** Hibernate ORM 6.4.4 ![Hibernate](https://img.shields.io/badge/Hibernate-6.4.4-59666C?style=flat-square&logo=hibernate&logoColor=white)
* **Cơ sở dữ liệu:** MySQL 8.x ![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?style=flat-square&logo=mysql&logoColor=white)
* **Quản lý thư viện & Build:** Apache Maven ![Apache Maven](https://img.shields.io/badge/Apache_Maven-C71A22?style=flat-square&logo=apachemaven&logoColor=white)
* **Web Server:** Apache Tomcat 10 ![Tomcat](https://img.shields.io/badge/Tomcat-10.1-brightgreen?logo=apache-tomcat&logoColor=white)

## Hướng dẫn cài đặt và chạy dự án (Local Development)
### Cách 1: Chạy nhanh (Dành cho người dùng)
Nếu bạn không muốn tự build mã nguồn, bạn có thể tải bản chạy sẵn tại đây:
1. Vào mục [**Releases**](https://github.com/Khangdz296/E-Commerce/releases/latest).
2. Tải file `project-web-1.0-SNAPSHOT.jar` về máy.
3. Cài đặt Database theo **Bước 2** bên dưới.
4. Chạy lệnh: `java -jar project-web-1.0-SNAPSHOT.jar`
### Cách 2: Chạy trên môi trường Dev (Dành cho lập trình viên)
Để tùy chỉnh hoặc phát triển thêm, máy của bạn cần có:

JDK 17+ | MySQL 8.x | Maven 3.8+

### Bước 1: Clone mã nguồn
```bash
git clone https://github.com/Khangdz296/E-Commerce.git
```
### Bước 2: Cấu hình Database
1. **Tạo Schema:** Mở MySQL Workbench, tạo một database mới bằng lệnh SQL sau (tên phải chính xác là `ecommerce` để khớp với cấu hình dự án):
   
   ```sql
   CREATE DATABASE ecommerce;
   ```
2. Import dữ liệu:
   * Vào menu Server -> Data Import.
   * Chọn Import from Self-Contained File và dẫn đến file Dump20260315.sql trong thư mục dự án.
   * Tại mục Default Target Schema, chọn ecommerce.
   * Nhấn nút Start Import để khởi tạo toàn bộ bảng và dữ liệu mẫu.
3. Cấu hình kết nối:
   Mở file src/main/resources/META-INF/persistence.xml và cập nhật username/password MySQL của bạn:
   
   ```xml
   <property name="jakarta.persistence.jdbc.user" value="your_username"/>
   <property name="jakarta.persistence.jdbc.password" value="your_password"/>
   ```
### Bước 3: Build và Chạy ứng dụng
Bạn không cần cài đặt Web Server rời (như Tomcat ngoài), ứng dụng đã tích hợp sẵn **Embedded Tomcat**.

1. **Build dự án:** (Chạy lệnh này khi mới tải code hoặc sau khi sửa code Java)
   
   ```bash
   mvn clean package
   ```
2. Chạy ứng dụng: (Sau khi build thành công, file JAR sẽ nằm trong thư mục target)
   
   ```bash
   java -jar target/project-web-1.0-SNAPSHOT.jar
   ```
### Bước 4: Truy cập ứng dụng
Sau khi Terminal hiển thị dòng chữ Running Application at: http://localhost:8080/home, hãy mở trình duyệt và truy cập vào đường dẫn sau:
```bash
http://localhost:8080/home
```
## Các chức năng chính

| Vai trò | Chức năng nổi bật |
| :--- | :--- |
| **Người dùng** | Xem sản phẩm, Giỏ hàng, Đặt hàng (Buy Now), Theo dõi đơn hàng, Tìm kiếm. |
| **Admin** | Quản lý sản phẩm, Danh mục, Đơn hàng, Thống kê doanh thu, Quản lý User. |
| **Hệ thống** | Bảo mật phân quyền, Gửi Mail thông báo, Tự động tính toán Coupon. |

### Dành cho Khách hàng (User)
* **Tài khoản:**
  * Đăng ký tài khoản mới và Đăng nhập hệ thống.
  * Quản lý thông tin hồ sơ cá nhân và địa chỉ giao hàng.
* **Mua sắm & Khám phá:**
  * Hiển thị danh sách sản phẩm.
  * Xem thông tin chi tiết của từng sản phẩm (hình ảnh, giá cả, mô tả).
  * Filter sản phẩm theo danh mục, thương hiệu, giá tiền
  * Tìm kiếm sản phẩm.
* **Giỏ hàng & Đơn hàng (Cart & Checkout):**
  * Thêm sản phẩm vào giỏ hàng, cập nhật số lượng hoặc xóa sản phẩm.
  * Tiến hành thanh toán và xác nhận thông tin đặt hàng.
  * Theo dõi trạng thái đơn hàng và lịch sử các đơn hàng đã mua.
  * Mã giảm giá.

### Dành cho Quản trị viên (Admin Panel)
* **Quản lý Sản phẩm & Danh mục (Catalog Management):**
  * Thêm mới, chỉnh sửa, xóa và cập nhật trạng thái của từng sản phẩm và danh mục phân loại.
* **Quản lý Đơn hàng (Order Management):**
  * Theo dõi toàn bộ lịch sử đặt hàng, xử lý và cập nhật trạng thái giao dịch (Chờ duyệt, Đang giao, Đã hoàn thành, v.v.).
* **Quản lý Khách hàng (Customer Management):**
  * Xem và quản lý danh sách tài khoản người dùng.
* **Quản lý Bình luận (Review Moderation):**
  * Kiểm duyệt, theo dõi và quản lý các đánh giá, phản hồi từ người dùng đối với sản phẩm.
* **Quản lý Mã giảm giá (Coupon & Promotion Management):**
  * Tạo lập, cấu hình điều kiện và quản lý các chiến dịch khuyến mãi, mã giảm giá áp dụng khi thanh toán.
* **Hệ thống Thông báo (Notification System):**
  * Cấu hình và quản lý các thông báo đẩy/cập nhật hệ thống đến người dùng.
* **Thống kê:**
  * Hiển thị biểu đồ, thống kê dữ liệu bán hàng và theo dõi tình hình kinh doanh tổng quan.

## Giao diện
### 1. Giao diện Khách hàng (Client Side)

**Trang chủ (Home Page):** Nơi hiển thị banner, danh mục nổi bật và các sản phẩm mới nhất.

<img width="981" height="483" alt="image" src="https://github.com/user-attachments/assets/4c04df0b-49b5-46c0-bb19-151b3bf81ece" />


### 2. Giao diện Quản trị viên (Admin Dashboard)

**Quản lý Sản phẩm:** Giao diện dạng bảng (Table) giúp Admin dễ dàng thêm, sửa, xóa sản phẩm.

 <img width="981" height="488" alt="image" src="https://github.com/user-attachments/assets/970ea44c-b99e-46fb-bf3c-d3fd3d099bdf" />

**Bảng điều khiển (Dashboard & Thống kê):** Tổng quan về doanh thu, số lượng đơn hàng và biểu đồ bán hàng.

 <img width="981" height="485" alt="image" src="https://github.com/user-attachments/assets/0dfeb202-b331-4c24-bca9-9981d30b7e44" />

## Author
* **Dương Đình Ngọc Khang - 23162036**
* **Đỗ Đoàn Duy Hoàng - 23162025**
* **Cao Đăng Huy - 23162028**
* **Trần Nguyễn Nhật Huy - 23162031**



