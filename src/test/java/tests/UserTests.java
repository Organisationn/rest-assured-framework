package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import io.restassured.response.Response;
import pojo.User;
import utils.TestDataBuilder;
import static io.restassured.RestAssured.*;

public class UserTests extends BaseTest {
	String userId;
	
	@Test(priority=1)
	public void createUser() {
		User user=TestDataBuilder.createUser();
		
		Response resp= given()
						.header("Content-Type","application/json")
						.header("x-api-key","pro_44d181720e77121d7332f9516be3291ac90d9339612e91293e6660d6868cac05")
						.body(user)
					   .when()
						.post("/users");
		Assert.assertEquals(resp.getStatusCode(), 201);
		userId = resp.jsonPath().getString("id");
	}
	
	@Test(priority=2)
	public  void updateUser() {
		User user = TestDataBuilder.updateUser();
		Response resp = given()
						 .header("Content-Type","application/json")
						 .header("x-api-key","pro_44d181720e77121d7332f9516be3291ac90d9339612e91293e6660d6868cac05")
						 .body(user)
						.when()
							.put("/users/"+ userId);
		Assert.assertEquals(resp.getStatusCode(), 200);
		Assert.assertEquals(resp.jsonPath().getString("job"), "Senior QA Engineer");
	}
	
	@Test(priority=3)
	public void deleteUser() {
		Response resp = given()
				         .header("x-api-key","pro_44d181720e77121d7332f9516be3291ac90d9339612e91293e6660d6868cac05")
				        .when()
				         .delete("/users/"+userId);
		Assert.assertEquals(resp.getStatusCode(), 204);
	}
	

}
