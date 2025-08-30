package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="/src/test/resource/feature",glue="stepdefinition")
public class Runner extends AbstractTestNGCucumberTests{

}
