package com.fpoly.testcases;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ⚙️ TEST QUẢN TRỊ CRUD SẢN PHẨM (6 CASE)
 */
public class AdminCRUDTest extends BaseTest {

    // ✅ TC01: Đăng nhập admin thành công
    @Test
    public void TC01_AdminLogin_Success() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getCurrentUrl().contains("admin/dashboard"));
    }

    // ✅ TC02: Thêm sản phẩm mới
    @Test
    public void TC02_AddProduct_Success() {
        driver.findElement(By.id("addProductBtn")).click();
        driver.findElement(By.id("name")).sendKeys("iPhone 20 Pro Max");
        driver.findElement(By.id("price")).sendKeys("49990000");
        driver.findElement(By.id("stock")).sendKeys("50");
        driver.findElement(By.id("saveBtn")).click();
        assertTrue(driver.getPageSource().contains("Thêm sản phẩm thành công"));
    }

    // 📝 TC03: Sửa thông tin sản phẩm
    @Test
    public void TC03_EditProduct_Success() {
        driver.findElement(By.cssSelector(".edit-product-btn")).click();
        driver.findElement(By.id("price")).clear();
        driver.findElement(By.id("price")).sendKeys("45990000");
        driver.findElement(By.id("saveBtn")).click();
        assertTrue(driver.getPageSource().contains("Cập nhật thành công"));
    }

    // 🗑️ TC04: Xóa sản phẩm
    @Test
    public void TC04_DeleteProduct_Success() {
        driver.findElement(By.cssSelector(".delete-product-btn")).click();
        driver.switchTo().alert().accept();
        assertTrue(driver.getPageSource().contains("Xóa sản phẩm thành công"));
    }

    // 🔍 TC05: Tìm kiếm sản phẩm
    @Test
    public void TC05_SearchProduct() {
        driver.findElement(By.id("searchAdmin")).sendKeys("Samsung");
        driver.findElement(By.id("searchBtn")).click();
        assertTrue(driver.getPageSource().contains("Samsung"));
    }

    // ⚠️ TC06: Thêm sản phẩm trùng tên
    @Test
    public void TC06_AddDuplicateProduct() {
        driver.findElement(By.id("addProductBtn")).click();
        driver.findElement(By.id("name")).sendKeys("iPhone 20 Pro Max");
        driver.findElement(By.id("price")).sendKeys("49990000");
        driver.findElement(By.id("saveBtn")).click();
        assertTrue(driver.getPageSource().contains("Tên sản phẩm đã tồn tại"));
    }
}
