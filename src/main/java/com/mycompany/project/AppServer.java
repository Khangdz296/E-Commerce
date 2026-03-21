package com.mycompany.project;

import org.apache.catalina.Context;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.JarResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;
import java.net.URL;

public class AppServer {
    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector(); 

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

        System.out.println("Running Application at: http://localhost:8080/home");
        tomcat.start();
        tomcat.getServer().await();
    }
}