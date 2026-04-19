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

WebUI.navigateToUrl(GlobalVariable.baseUrl)

WebUI.click(findTestObject('Page_Automation Practice Site/a_My Account (1)'))

String currentUrl = WebUI.getUrl()

// If-Else logic requirement
if (currentUrl.contains('my-account')) {
    WebUI.comment('Successfully reached My Account page')
} else {
    WebUI.comment('Redirected or unexpected page: ' + currentUrl)
    WebUI.navigateToUrl(GlobalVariable.baseUrl + 'my-account/')
}

WebUI.setText(findTestObject('Page_My Account  Automation Practice Site/input_Username or email address _'), username)

WebUI.setEncryptedText(findTestObject('Page_My Account  Automation Practice Site/input_Password _ (1)'), 'DwTTIjmC6TLhMuZHNFuT/w==')

WebUI.click(findTestObject('Page_My Account  Automation Practice Site/input_login'))

WebUI.closeBrowser()
