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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

WebUI.openBrowser('')

WebUI.navigateToUrl('https://demoqa.com/automation-practice-form')

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/TakeHomeTest/input_Name_firstName'), FirstName)

WebUI.setText(findTestObject('Object Repository/TakeHomeTest/input_Name_lastName'), LastName)

WebUI.setText(findTestObject('Object Repository/TakeHomeTest/input_Email_userEmail'), Email)

WebUI.click(findTestObject('Object Repository/TakeHomeTest/label_Male'))

WebUI.setText(findTestObject('Object Repository/TakeHomeTest/input_(10 Digits)_userNumber'), Phone)

WebUI.click(findTestObject('Object Repository/TakeHomeTest/input_Date of Birth_dateOfBirthInput'))

WebUI.selectOptionByValue(findTestObject('Object Repository/TakeHomeTest/select_190019011902190319041905190619071908_246ee1'), 
    '1995', true)

WebUI.click(findTestObject('Object Repository/TakeHomeTest/div_24'))

WebUI.click(findTestObject('Object Repository/TakeHomeTest/div_Subjects_subjects-auto-complete__value-_d244cf'))

WebUI.setText(findTestObject('Object Repository/TakeHomeTest/input_Subjects_subjectsInput'), Subject)

WebUI.click(findTestObject('Object Repository/TakeHomeTest/div_English'))

WebUI.click(findTestObject('Object Repository/TakeHomeTest/label_Sports'))

WebUI.click(findTestObject('Object Repository/TakeHomeTest/label_Reading'))

WebUI.setText(findTestObject('Object Repository/TakeHomeTest/textarea_Current Address_currentAddress'), Address)

WebUI.click(findTestObject('Object Repository/TakeHomeTest/div_Select State'))

WebUI.click(findTestObject('Object Repository/TakeHomeTest/div_NCR'))

WebUI.click(findTestObject('Object Repository/TakeHomeTest/div_Select City'))

WebUI.click(findTestObject('Object Repository/TakeHomeTest/div_Delhi'))

WebUI.click(findTestObject('Object Repository/TakeHomeTest/button_Submit'))

WebUI.takeFullPageScreenshot()

// Cek modal muncul atau tidak
boolean isModalPresent = WebUI.verifyElementPresent(findTestObject('TakeHomeTest/div_Thanks for submitting the form'), 5, 
    FailureHandling.OPTIONAL)

if (isModalPresent) {
    KeywordUtil.logInfo('🎉 SUCCESS: Modal \'Thanks for submitting the form\' muncul. Form berhasil disubmit.')
} else {
    KeywordUtil.logInfo('❌ ERROR: Modal \'Thanks for submitting the form\' TIDAK muncul. Form gagal disubmit.')
}

