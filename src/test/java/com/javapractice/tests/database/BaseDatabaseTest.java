package com.javapractice.tests.database;

import com.javapractice.framework.utils.DatabaseUtils;
import static org.testng.Assert.assertNotNull;
import org.testng.annotations.*;

public class BaseDatabaseTest {
    @BeforeClass
    public void setupDatabase() {
        Object result = DatabaseUtils.getSingleValue("SELECT 1");
        assertNotNull(result, "Database connection check failed");
    }

    @AfterClass
    public void tearDownBase() {
        
    }
}
