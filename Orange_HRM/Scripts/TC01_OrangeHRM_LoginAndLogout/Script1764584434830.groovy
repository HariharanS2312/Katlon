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
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://hariharan99-trials719.orangehrmlive.com/auth/seamlessLogin')

WebUI.setText(findTestObject('Object Repository/Login/Page_OrangeHRM/input_Login_txtUsername'), 'admin')

WebUI.setEncryptedText(findTestObject('Object Repository/Login/Page_OrangeHRM/input_Login_txtPassword'), '1ss9iNx/mUhym87Zj4Gr7A==')

WebUI.click(findTestObject('Object Repository/Login/Page_OrangeHRM/input_Keep me logged in for 30 days_rememberMe'))

WebUI.click(findTestObject('Object Repository/Login/Page_OrangeHRM/button_Login'))

WebUI.verifyElementText(findTestObject('Object Repository/Login/Page_Employee Management/a_Dashboard'), 'Dashboard')

WebUI.verifyElementVisible(findTestObject('Object Repository/Login/Page_Employee Management/a_Dashboard'))

WebUI.click(findTestObject('Object Repository/Login/Page_Employee Management/span_Log Out'))

WebUI.closeBrowser()

