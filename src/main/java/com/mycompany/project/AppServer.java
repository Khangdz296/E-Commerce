package com.mycompany.project;

import org.apache.catalina.Context;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.JarResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;
import java.net.URL;

public class AppServer {
    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();

        Connector httpConnector = tomcat.getConnector(); 
        httpConnector.setPort(8080);
        httpConnector.setRedirectPort(8443);

        Connector httpsConnector = new Connector("org.apache.coyote.http11.Http11NioProtocol");
        httpsConnector.setPort(8443);
        httpsConnector.setSecure(true);
        httpsConnector.setScheme("https");
        httpsConnector.setProperty("SSLEnabled", "true");

        org.apache.tomcat.util.net.SSLHostConfig sslHostConfig = new org.apache.tomcat.util.net.SSLHostConfig();
        org.apache.tomcat.util.net.SSLHostConfigCertificate cert = 
            new org.apache.tomcat.util.net.SSLHostConfigCertificate(sslHostConfig, org.apache.tomcat.util.net.SSLHostConfigCertificate.Type.UNDEFINED);

        File keystoreFile = new File("src/main/resources/mycertificate.cert");
        cert.setCertificateKeystoreFile(keystoreFile.getAbsolutePath());
        cert.setCertificateKeystorePassword("12345678"); 
        cert.setCertificateKeystoreType("PKCS12");

        sslHostConfig.addCertificate(cert);
        httpsConnector.addSslHostConfig(sslHostConfig);

        tomcat.getService().addConnector(httpsConnector);

        String webappDirLocation = "src/main/webapp/";
        Context ctx = tomcat.addWebapp("/", new File(webappDirLocation).getAbsolutePath());

        WebResourceRoot resources = new StandardRoot(ctx);
        URL location = AppServer.class.getProtectionDomain().getCodeSource().getLocation();
        File f = new File(location.getPath().replaceAll("%20", " "));

        if (f.isDirectory()) {
            resources.addPreResources(new DirResourceSet(resources, "/WEB-INF/classes", f.getAbsolutePath(), "/"));
        } else {
            resources.addPreResources(new JarResourceSet(resources, "/WEB-INF/classes", f.getAbsolutePath(), "/"));
        }
        ctx.setResources(resources);

        // 5. Khởi chạy Server
        System.out.println("HTTP Server running at: http://localhost:8080/ (Sẽ bị ép redirect)");
        System.out.println("HTTPS Server running at: https://localhost:8443/");
        
        tomcat.start();
        tomcat.getServer().await();
    }
}