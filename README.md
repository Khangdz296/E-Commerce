# E-Commerce Web Application

Một dự án website thương mại điện tử được xây dựng trên nền tảng **Java Servlet** và **Jakarta EE**, sử dụng **Hibernate ORM** để tương tác với cơ sở dữ liệu. Dự án cung cấp đầy đủ các tính năng cơ bản của một trang web bán hàng trực tuyến.

## Công nghệ sử dụng (Tech Stack)

* **Ngôn ngữ:** Java 
* **Web Framework:** Java Servlet, JSP, JSTL 
* **ORM / Database Access:** Hibernate ORM 6.4.4
* **Cơ sở dữ liệu:** MySQL 
* **Quản lý thư viện & Build:** Apache Maven
* **Web Server:** Apache Tomcat 11

## Hướng dẫn cài đặt và chạy dự án (Local Development)

Để chạy dự án này trên máy cá nhân, bạn cần cài đặt sẵn JDK, MySQL (XAMPP/Workbench), Apache Tomcat và Maven.

### Bước 1: Clone mã nguồn
```bash
git clone https://github.com/Khangdz296/E-Commerce.git
```
### Bước 2: Cấu hình database
### Bước 3: Build dự án bằng Maven
Mở Terminal tại thư mục gốc của dự án và chạy lệnh sau để tải thư viện và đóng gói thành file .war:
```bash
mvn clean package
```
### Bước 4: Triển khai lên Tomcat (Deploy)
1. Thêm Apache Tomcat vào IDE của bạn.
2. Deploy file .war vừa tạo lên server Tomcat.
3. Start server và truy cập vào ứng dụng tại:
```bash
http://localhost:8080/project-web-1.0-SNAPSHOT/
```
