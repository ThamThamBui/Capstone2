package admin;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.CsvDataReader;
import utils.JsonDataReader;
import utils.TestDataGenerator;

import java.util.List;
import java.util.Map;

public class DataReaderSmokeTest {

    @DataProvider(name = "csvUsers")
    public Object[][] csvUsers() {
        return CsvDataReader.readAsDataProvider("data/admin_users.csv");
    }

    @Test(dataProvider = "csvUsers", description = "Verify CSV DataProvider loads rows cleanly")
    public void testCsvDataProvider(Map<String, String> row) {
        Assert.assertNotNull(row.get("caseName"), "caseName column should exist");
        Assert.assertFalse(row.get("caseName").isEmpty(), "caseName should not be empty");
    }

    @Test(description = "Verify JSON reader and TestDataGenerator produce valid unique values")
    public void testJsonAndDataGenerator() {
        List<Map> loginCases = JsonDataReader.readList("data/login.json", Map.class);
        Assert.assertFalse(loginCases.isEmpty(), "login.json should have at least one sample entry");

        String u1 = TestDataGenerator.uniqueTaiKhoan("b");
        String u2 = TestDataGenerator.uniqueTaiKhoan("b");
        Assert.assertNotEquals(u1, u2, "Generated usernames should be unique");
        Assert.assertTrue(TestDataGenerator.uniquePhone().matches("09\\d{8}"), "Phone should match 10-digit 09 format");
    }
}
