package com.javapractice.tests.database;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import static org.testng.Assert.*;
import com.javapractice.framework.utils.DatabaseUtils;

public class ActorQueryTest extends BaseDatabaseTest {
    
    @Test(description = "Query actor first and last names from Sakila")
    public void testGetActorNames() {
        String sql = "SELECT first_name, last_name FROM actor ORDER BY actor_id";

        List<Map<String, Object>> rows = DatabaseUtils.executeQuery(sql);

        assertNotNull(rows, "Query result should not be null");
        assertFalse(rows.isEmpty(), "Actor table should not be empty");

        SoftAssert soft = new SoftAssert();
        for (int i = 0; i < rows.size(); i++) {
            Map<String, Object> row = rows.get(i);
            assertTrue(row.containsKey("first_name"), "Missing first_name at row" + i);
            assertTrue(row.containsKey("last_name"), "Missing first_name at row" + i);
            soft.assertNotNull(row.get("first_name"), "first_name not null at row" + i);
            soft.assertNotNull(row.get("first_name"), "last_name not null at row" + i);
            //System.out.println(row);
        }
        soft.assertAll();
    }
}
