package day42TestNG;

public class aaaTestNGnotes {
	
	/*
Annotations
Assertions
dependent methods
grouping concept
parameterization & parallel testing
Listener class (2 ways we can link )
Page object class (2 ways we can create )


* Test method will give the status of test not the validation inside that method (if you want the validation also to be checked you should go for assertions) 
* Only test method will involve in report but other annotation life before class etc will not include in the report
* Assertions
@Test -> Contains the

@BeforeMethod 
@AfterMethod

@BeforeClass 
@AfterClass

@BeforeTest 
@AfterTest

@BeforeSuite 
@AfterSuite

	 */
	
	
	
	/*

	 Syllabus :
	 


==> 1) dependsOnMethods :
	syntax :
	dependsOnMethods= {"method name1", "method name2"}// can keep multiple methods in string with comma(,) separated
	
==> 2) Grouping :
	
	* group name can be anything
	* only through XML file grouping is possible
	* Using grouping we can run multiple classes at a time by keeping common annotation for all the scenarios
	* we can include and exclude the required annotation to run or not
	* Declaration of group for each methods
	* Syntax : groups= {"sanity"}
	* Ex 2 : groups= {"sanity","regression","functional"})//functional is the common name for both group
	* 

	
	syntax (in the xml is):
<groups>
    <run>
    	<include name="sanity"></include> // this will tell which group to execute(sanity) (if include tag is missing then it will execute all methods)
    	<exclude name="regression"></exclude> // this will exclude the group mentioned(regression)
    </run>
</groups>
	

==> Data Provider : parameterization & parallel testing





 */
	

}
