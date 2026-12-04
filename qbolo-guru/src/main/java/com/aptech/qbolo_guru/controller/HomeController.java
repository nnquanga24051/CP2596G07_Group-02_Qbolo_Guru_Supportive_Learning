package com.aptech.qbolo_guru.controller;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller trang chủ dùng để kiểm tra nhanh ứng dụng, Thymeleaf và kết nối CSDL khi chạy thử.
 */
@Controller
public class HomeController {

    private final DataSource dataSource;
    private final String applicationName;
    private final String serverPort;
    private final String uploadDir;

    public HomeController(
            DataSource dataSource,
            @Value("${spring.application.name:qbolo-guru}") String applicationName,
            @Value("${server.port:8080}") String serverPort,
            @Value("${app.upload.dir:upload}") String uploadDir) {
        this.dataSource = dataSource;
        this.applicationName = applicationName;
        this.serverPort = serverPort;
        this.uploadDir = uploadDir;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("applicationName", applicationName);
        model.addAttribute("serverPort", serverPort);
        model.addAttribute("uploadDir", uploadDir);
        populateDatabaseStatus(model);
        return "index";
    }

    private void populateDatabaseStatus(Model model) {
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            model.addAttribute("dbConnected", true);
            model.addAttribute("dbCatalog", connection.getCatalog());
            model.addAttribute("dbProduct", metaData.getDatabaseProductName() + " " + metaData.getDatabaseProductVersion());
        } catch (SQLException ex) {
            model.addAttribute("dbConnected", false);
            model.addAttribute("dbCatalog", "Không xác định");
            model.addAttribute("dbProduct", ex.getMessage());
        }
    }
}
