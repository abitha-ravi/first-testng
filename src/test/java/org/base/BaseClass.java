package org.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;





public class BaseClass {
	
	    public static WebDriver driver;
	    public static Actions a;
	    public static Robot r;
	    public static File des;

	    // ================= BROWSER SETUP =================

	    public static void launchbrowser() {
			driver = new ChromeDriver();
		
		}
   
	    // ================= URL & WINDOW =======================

	    public static void openUrl(String url) {
	        driver.get(url);
	    }

	    public static void maximizeWindow() {
	        driver.manage().window().maximize();
	    }

	    public static void minimizeWindow() {
	        driver.manage().window().minimize();
	    }

	    public static void quitBrowser() {
	        driver.quit();
	    }
	    
	    // ================= GET METHODS =================

	    public static String getTitle() {
	        return driver.getTitle();
	    }

	    public static String getCurrentUrl() {
	        return driver.getCurrentUrl();
	    }

	    // ================= WEBELEMENT ACTIONS =================

	    public static void sendInput(WebElement element, String input) {
	        element.sendKeys(input);
	    }

	    public static WebElement findById(String id) {
	        return driver.findElement(By.id(id));
	    }

	    public static WebElement findByXpath(String xpath) {
	        return driver.findElement(By.xpath(xpath));
	    }

	    public static WebElement findByName(String name) {
	        return driver.findElement(By.name(name));
	    }
	    public static void click(WebElement element) {
	        element.click();
	    }

	    public static String getText(WebElement element) {
	        return element.getText();
	    }

	    public static String getAttribute(WebElement element, String value) {
	        return element.getAttribute(value);
	    }

	    public static void clear(WebElement element) {
	        element.clear();
	    }

	    public static boolean isDisplayed(WebElement element) {
	        return element.isDisplayed();
	    }

	    public static boolean isEnabled(WebElement element) {
	        return element.isEnabled();
	    }

	    public static boolean isSelected(WebElement element) {
	        return element.isSelected();
	    }
	    
	 // ================= NAVIGATION =================

	    public static void navigateTo(String url) {
	        driver.navigate().to(url);
	    }

	    public static void navigateBack() {
	        driver.navigate().back();
	    }

	    public static void navigateForward() {
	        driver.navigate().forward();
	    }

	    public static void refreshPage() {
	        driver.navigate().refresh();
	    }
	    
	 // ================= Actions class=================

	    public static void performactions() {
	     a = new Actions(driver);
			
	    }
	    
	    public static void mousehover(WebElement element) {
			a.moveToElement(element).perform();

		}
	    
	    public static void track(WebElement source, WebElement target) {
		    a.dragAndDrop(source, target).perform();

		}
	    public static void rightclick(WebElement element) {
			a.contextClick(element).perform();

		}
	    
	    public static void doubleclick(WebElement element) {
			a.doubleClick(element).perform();

		}
	    public static void clickhold(WebElement element) {
			a.clickAndHold(element).perform();

		}
	    
	    public static void release(WebElement element) {
            a.release(element).perform();
		}
	    
	    // ================= Robot HANDLING =================
	    public static void toclickenter() throws AWTException {
            	r = new Robot();
            	
            	r.keyPress(KeyEvent.VK_ENTER);
            	r.keyRelease(KeyEvent.VK_ENTER);
			}
	    public static  void toclktab() throws AWTException {
	    	
	    	r.keyPress(KeyEvent.VK_TAB);
	    	r.keyRelease(KeyEvent.VK_TAB);
	    }
	      
	    public static void toclkshift() throws AWTException {
	    	
	    	r.keyPress(KeyEvent.VK_SHIFT);
	    	r.keyRelease(KeyEvent.VK_SHIFT);
	    }

	    public static void toclkescape() throws AWTException {
	    
	    	r.keyPress(KeyEvent.VK_ESCAPE);
	    	r.keyRelease(KeyEvent.VK_ESCAPE);
	    }

	    public static void toclkcaps() throws AWTException {
	    	
	    	r.keyPress(KeyEvent.VK_CAPS_LOCK);
	    	r.keyRelease(KeyEvent.VK_CAPS_LOCK);
	    }

	    public static void toup() throws AWTException {
	
	    	r.keyPress(KeyEvent.VK_UP);
	    	r.keyRelease(KeyEvent.VK_UP);
	    }
	    public static void torefresh() {
	      driver.navigate().refresh();
	    }
	    			     
	    // ================= ALERT HANDLING =================

	    public static void acceptAlert() {
	        driver.switchTo().alert().accept();
	    }

	    public static void dismissAlert() {
	        driver.switchTo().alert().dismiss();
	    }

	    public static String getAlertText() {
	        return driver.switchTo().alert().getText();
	    }

	 // ================= Screenshot =================
            
	    public static void Screenshot(String element) throws IOException {
		
	    	TakesScreenshot t = (TakesScreenshot)driver;
	    	File fileas = t.getScreenshotAs(OutputType.FILE);
	    	 des = new File(element);
	    	FileUtils.copyFile(fileas, des);
		
		}
	 
   // ================== Read Excel Data ================
	
	    public static String toreadexcel(int r, int c) throws IOException {
	   	 File fi = new File("C:\\Users\\ABITHA RAVI\\eclipse-workspace\\My_Maven_Project\\"
	   	 		+ "Test_Data\\Automation_Test_Cases_120.xlsx");
	   	 FileInputStream fin = new FileInputStream(fi);
	   	 Workbook wr = new XSSFWorkbook(fin);
	   	 Sheet sl = wr.getSheet("Automation_Test_Cases");
	   	 Row rl = sl.getRow(r);
	   	 Cell cl = rl.getCell(c);
	   	 int cell = cl.getCellType();
	   	 
	   	 String value = null;
	   	 if (cell ==1) {
	   		 value = cl.getStringCellValue();
	   		 
	   	}
	   	 
	   	 else if (DateUtil.isCellDateFormatted(cl)) {
	   		 Date d = cl.getDateCellValue();
	   		 SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
	   		 sim.format(d);
	   		
	   	}

	   	 else {
	   		double num = cl.getNumericCellValue();
	   		
	   		long l = (long)num;
	   		 value = String.valueOf(l);
	   		 
	   	}
	   	 
	   	 return value;
	   	 
	   	}

	
	    public static void Toassertvalidation(boolean element) {
			
	    	 Assert.assertTrue(element);
	
	
	
	
	
	
	
	
	
	    }
	
	
	
	
	
}
