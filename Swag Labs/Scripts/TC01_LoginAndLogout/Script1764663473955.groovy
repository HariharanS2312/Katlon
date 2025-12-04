import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import customKeywords.CaptureScreenShot as CaptureScreenShot
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.waitForPageLoad(10)

WebUI.click(findTestObject('LoginPage/Page_OrangeHRM/LoginButton'))

WebUI.verifyElementVisible(findTestObject('Object Repository/OrangeHRMS_Flows/Page_OrangeHRM/span_Required'))

WebUI.verifyElementVisible(findTestObject('Object Repository/OrangeHRMS_Flows/Page_OrangeHRM/span_Required_1'))

String randomUser = CustomKeywords.'customKeywords.Utilities.randomName'()

println('Generated Name: ' + randomUser)

WebUI.setText(findTestObject('LoginPage/Page_OrangeHRM/UsernameInput'), randomUser)

WebUI.setEncryptedText(findTestObject('LoginPage/Page_OrangeHRM/PasswordInput'), 'tzH6RvlfSTg=')

CustomKeywords.'customKeywords.Utilities.captureScreenshot'()

WebUI.click(findTestObject('LoginPage/Page_OrangeHRM/LoginButton'))

WebUI.verifyElementVisible(findTestObject('Object Repository/OrangeHRMS_Flows/Page_OrangeHRM/div_Invalid credentials'))

WebUI.verifyElementText(findTestObject('Object Repository/OrangeHRMS_Flows/Page_OrangeHRM/p_Invalid credentials'), 'Invalid credentials')

WebUI.setText(findTestObject('OrangeHRMS_Flows/Page_OrangeHRM/input_Username_username'), username)

WebUI.setText(findTestObject('OrangeHRMS_Flows/Page_OrangeHRM/input_Password_password'), password)

WebUI.click(findTestObject('OrangeHRMS_Flows/Page_OrangeHRM/button_Login'))

WebUI.waitForElementPresent(findTestObject('OrangeHRMS_Flows/Page_OrangeHRM/input_Employee Id_oxd-input oxd-input--focus'), 
    5)

WebUI.verifyElementVisible(findTestObject('HomePage/Page_OrangeHRM/UserMenuDropDown'))

WebUI.click(findTestObject('HomePage/Page_OrangeHRM/UserMenuDropDown'))

WebUI.click(findTestObject('HomePage/Page_OrangeHRM/LogoutOption'))

WebUI.closeBrowser()

