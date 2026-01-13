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

WebUI.navigateToUrl('https://demo.jmix.io/petclinic/login')

WebUI.click(findTestObject('Object Repository/Page_Login - Jmix Petclinic/vaadin-vertical-layout_vaadin-login-form-wr_370b8d'))

WebUI.setText(findTestObject('Object Repository/Page_Login - Jmix Petclinic/input_Username_input-vaadin-text-field-14'), 
    'joy')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Login - Jmix Petclinic/input_Username_input-vaadin-password-field-15'), 
    'lIcK9WyHCA0=')

WebUI.click(findTestObject('Object Repository/Page_Login - Jmix Petclinic/div_vaadin-button-container-nic-47e-9d8'))

WebUI.click(findTestObject('Object Repository/Page_Jmix Petclinic/a_Owners'))

WebUI.click(findTestObject('Object Repository/Page_Owners/vaadin-button_Create'))

WebUI.setText(findTestObject('Object Repository/Page_Owner/input_The field is required_input-vaadin-te_d5307b'), 'Danang')

WebUI.setText(findTestObject('Object Repository/Page_Owner/input_Last name_input-vaadin-text-field-58'), 'Aji')

WebUI.setText(findTestObject('Object Repository/Page_Owner/input_The field is required_input-vaadin-te_fd3cb3'), 'Jakarta')

WebUI.setText(findTestObject('Object Repository/Page_Owner/input_The field is required_input-vaadin-te_00d370'), 'Jakarta')

WebUI.setText(findTestObject('Object Repository/Page_Owner/input_Telephone_input-vaadin-text-field-62'), '081726263322')

WebUI.click(findTestObject('Object Repository/Page_Owner/vaadin-button_OK'))

WebUI.click(findTestObject('Object Repository/Page_Owners/a_Pets'))

WebUI.click(findTestObject('Object Repository/Page_Pets/vaadin-button_Create'))

WebUI.setText(findTestObject('Object Repository/Page_Pet/input_Name_input-vaadin-text-field-137'), 'Turtle')

WebUI.setText(findTestObject('Object Repository/Page_Pet/input_The field is required_input-vaadin-te_77d620'), '12345')

WebUI.setText(findTestObject('Object Repository/Page_Pet/input_Type_input-jmix-combo-box-picker-141'), '')

WebUI.click(findTestObject('Object Repository/Page_Pet/input_Type_input-jmix-combo-box-picker-141'))

WebUI.click(findTestObject('Object Repository/Page_Pet/div-Pet-3de-fbc'))

WebUI.click(findTestObject('Object Repository/Page_Pet/input_Owner_input-jmix-value-picker-142'))

WebUI.click(findTestObject('Object Repository/Page_Pet/input_Owner_input-jmix-value-picker-142'))

WebUI.click(findTestObject('Object Repository/Page_Pet/div_value-picker-button-container-Pet-0de-4e7'))

WebUI.click(findTestObject('Object Repository/Page_Pet/vaadin-grid-cell-content_Danang'))

WebUI.click(findTestObject('Object Repository/Page_Pet/vaadin-icon'))

WebUI.click(findTestObject('Object Repository/Page_Pet/input_Birthdate_search-input-vaadin-date-pi_efb86a'))

WebUI.click(findTestObject('Object Repository/Page_Pet/td_13-Pet-6b4-311'))

WebUI.click(findTestObject('Object Repository/Page_Pet/div_vaadin-button-container-Pet-339-e65'))

WebUI.click(findTestObject('Object Repository/Page_Pets/vaadin-button_Nurse Joy joy_logoutButton'))

