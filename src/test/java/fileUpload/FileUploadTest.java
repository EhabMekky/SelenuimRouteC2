package fileUpload;

import base.BaseTests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FileUploadPage;

import static org.testng.Assert.assertEquals;

public class FileUploadTest extends BaseTests {
    private FileUploadPage fileUploadPage;
    String fileName;
    String filePath;

    @BeforeMethod
    public void setFileUploadPage() {
        fileUploadPage = new FileUploadPage(driver);
    }

    @Test
    public void testFileUpload()
    {
       fileName ="7mda_yl3b.txt";
       filePath = System.getProperty("user.dir") + "\\resources\\7mda_yl3b.txt";

       homePage.clickFileUpload();

       fileUploadPage.uploadFile(filePath)
               .clickUploadButton();

       assertEquals(fileUploadPage.getUploadedFileName(), fileName,
               "The file name is incorrect");
    }
}
