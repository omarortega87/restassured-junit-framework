package omar.testing.app;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class BasicTest {

  @Test
  public void firstTest() {
    given().log().all()
        .when().get("http://localhost:8080/employees")
        .then().log().all();
  }

}
