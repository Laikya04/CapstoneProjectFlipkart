package hooks;

import base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    // Default browser is Chrome
    private static final String BROWSER = "chrome";

    @Before
    public void setUp() {
        DriverFactory.initDriver(BROWSER);
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}