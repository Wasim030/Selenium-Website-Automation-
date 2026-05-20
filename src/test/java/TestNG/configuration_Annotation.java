package TestNG;

public class configuration_Annotation {

}
/*                      Configuration_Annotation
 * ----------------------------------------------------------------
 *  Configuration annotation are used to arrange the part of the script an a particular 
 *  All the configuration annotation we have to bind with public non static method whose retrun type should be boolean 
 *  There are total 8 configration annotation present in TestNG   
 *  
 *       1.@Before Suit
 *       2.@AfterSuit
 *       3.@BeforeTest
 *       4.@AfterTest
 *       5.@BeforeCLass
 *       6.@AfterClass
 *       7.@BEforeMethod
 *       8.@AfterMethod
 * 
 *  
 *                       @Before Suit  and  @AfterSuit
 *                       -----------------------------
 *       This two annotation are used to configure the report 
 *       In @BeforeSuit we can start the report and In @AfterSuit we can stop or close the report 
 *       
 *                        @BeforeTest and @AfterTest
 *                       ---------------------------
 *       This two annotation are used to configure the database for data driven testing 
 *       In @BEforeTest we can establish the connection with database and IN AfterTest we can close the connection with databse
 *       
 *                         @BeforeCLass and  @AfterClass
 *                         ------------------------------
 *      This two annotation are used to configure the launch and close the browser 
 *      IN @BeforeClass we can launch the browser and IN @AfterClass we can close the browser 
 *      
 *                          @BEforeMethod and @AfterMethod
 *                          ------------------------------
 *                          
 *      This two annotation are used to configure the application 
 *      In BeforeMethod we will login to the appliction and  In @AfterMethod we will logout from the application 
 *      
 *                        Order of Execution of configuration annotation 
 *                        --------------------------------------------------
 *                         @BeforeSuit 
 *                        @BeforeTest
 *                        @BeforeCLass
 *                        @BeforeMethod
 *                         @AfterSuit
 *                         @AfterTest
 *                         @AfterClass
 *                         @AfterMethod
 *                         
 *              
 *                       
 *       
 */
