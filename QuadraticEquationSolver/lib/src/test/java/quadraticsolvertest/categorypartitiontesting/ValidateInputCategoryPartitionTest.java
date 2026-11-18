package quadraticsolvertest.categorypartitiontesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import quadraticsolver.Quadratic;

public class ValidateInputCategoryPartitionTest{

    @ParameterizedTest(name ="{0}")
    @CsvFileSource(files = "src/test/resources/CategoryPartitionTest_VALID_ValidateInput.csv", delimiter=',', numLinesToSkip= 1)
    void ValidCaseTesting(String testName, String input, Double expectedValue) {
        Double output =  Quadratic.validateInput(input);
        assertEquals(output,expectedValue);
    }

    @ParameterizedTest(name ="{0}")
    @CsvSource({
        //TestFrameId, Input
        "VI_TF-EmptySting,''",
        "VI_TF-Alphabetic,abcd",
        "VI_TF-Alphanumeric,1234abcd",
        "VI_TF-SpecialSymbol,1234abcd!@#"
    })
    void ErrorCaseTesting(String testName, String input){
        assertThrows(NumberFormatException.class , ()->Quadratic.validateInput(input));
    }

}
