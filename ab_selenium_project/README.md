# About this project - Notes

## Setup 
- Created maven Project 
- Added dependencies of selenium , testng , Webdriver in POM XMl File 
- Created packages of base , factory , pages , tests , utils , dataproviders 
- in src/test/resources -> we created Config properties file 
- Created testNG Xml file 


#Tech Stack 
-Java 
-Selenium 
-TestNG 
-Maven 
-WebDriverManager 

##Framework Versions 

### Version 1 
- Browser launch using Switch 

### Version 2
- Config reader 

### Version 3 
- Browser Options , Headless , Incognito 

### Version 4 
- Basetest implementation 
- BeforeMethod and AfterMethod Annotations used 

### Version 5
- DriverFactory implementation 

### Version 6 
- ThreadLocal WebDriver Implementation 

### Version 7 
- Parallel Execution using TestNG
- Cross browser execution 

### Version 8 
- Wait utility 

### Version 9 
- LoginPage implementation using POM 

### Version 10
- DataProvider based Login Testing 

## Run commands
- To run maven -> mvn test
- To run testng xml -> Right Click testng file and run as testng suite 

### Java Concepts 
Static method -> no need to create object for those block 
ThreadLocal -> Each test uses its own isolated driver 
Integer.parseInt -> Converting one data type to int -> Same way we have all data type
Object[][] -> we are storing username password in data providers as object 


### Selenium Concepts 
BrowserOptions -> ChromeOptions , EdgeOptions , FirefoxOptions -> used for headless and incognito settings 


### TestNg Concepts 
- Parallel="tests" -> it will run all tests what we mentioned in test name which is multiple browsers -> it will run in chrome , edge and so on 
- Parallel="methods" -> in one class we have multiple method to run those parallelly we will use this 
- Parallel="classess" -> in one regression suite we need to run multiple classes so that time we can use this 
- Parallel="suites" -> We can run suites also in parallel 

-@Optional("chrome") adding in setup -> baseTest -> will be used when we want to run particular test class by right click -> TestNG . Otherwise it will be failed as we added parameter in testNG XML . if we dont want to use optional then we need to run testNG.XML file by right click then all tests will run 



###Pending topics 
Custom Dropdown 
Drag and Drop 





