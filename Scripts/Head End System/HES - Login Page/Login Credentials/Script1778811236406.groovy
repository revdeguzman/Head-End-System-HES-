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

// Step 1: Click dropdown trigger
WebUI.click(findTestObject('Head End System/HES - Login Page/Dropdown'))

// Step 2: Wait for dropdown option
WebUI.waitForElementVisible(findTestObject('Head End System/HES - Login Page/Dropdown - Value', [('SelectedOptionValue') : SelectedOptionValue]), 
    10)

// Step 3: Click the option
WebUI.click(findTestObject('Head End System/HES - Login Page/Dropdown - Value', [('SelectedOptionValue') : SelectedOptionValue]))

// Step 4: Login (If System Account is selected)
if (SelectedOptionValue == 'System Account') {
    WebUI.setText(findTestObject('Head End System/HES - Login Page/Username'), Username)

    WebUI.setMaskedText(findTestObject('Head End System/HES - Login Page/Password'), Password)

    println('Selected Option Value is ' + SelectedOptionValue)

    WebUI.delay(3)
} else {
    println('Selected Option Value is ' + SelectedOptionValue)

    WebUI.delay(3)
}

WebUI.click(findTestObject('Head End System/HES - Login Page/Sign In button'))

WebUI.delay(3)

