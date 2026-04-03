package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTests {

	Faker faker;
	User userPayload;
	
//	@BeforeClass
//	public void presetup()
//	{
//		faker=new Faker();
//		userPayload=new User();
//		
//		userPayload.setId(faker.idNumber().hashCode());
//		userPayload.setUsername(faker.name().username());
//		userPayload.setFirstName(faker.name().firstName());
//		userPayload.setLastName(faker.name().lastName());
//		userPayload.setEmail(faker.internet().safeEmailAddress());
//		userPayload.setPassword(faker.internet().password());
//		userPayload.setPhone(faker.phoneNumber().cellPhone());
//		userPayload.setUserStatus(0);
		
//	}
	
	 @Test(priority = 1,dataProvider = "Data",dataProviderClass = DataProviders.class)
	 public void testPostUser(String id,String username,String fn,String ln,String email,String password,String ph)
	 {
		 userPayload=new User();
		 userPayload.setId(Integer.parseInt(id));
		 userPayload.setUsername(username);
		 userPayload.setFirstName(fn);
		 userPayload.setLastName(ln);
		 userPayload.setEmail(email);
		 userPayload.setPassword(password);
		 userPayload.setPhone(ph);
		 
		 Response response = UserEndPoints.createUser(userPayload);
		 
		 Assert.assertEquals(response.getStatusCode(),200);
		 response.then().log().all();
	 }
	 
	 @Test(priority = 2,dataProvider = "UserNames",dataProviderClass = DataProviders.class)
	 public void testDeleteUser(String userName) throws InterruptedException
	 {
		 
		 Response response = UserEndPoints.deleteUser(userName);
		 response.then().log().all();
		 Assert.assertEquals(response.getStatusCode(),200);
	 }
}
