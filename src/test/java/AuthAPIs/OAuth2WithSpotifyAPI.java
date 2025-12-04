package AuthAPIs;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class OAuth2WithSpotifyAPI {
	
	private String accessToken;
	
	@BeforeMethod
	public void getAccessToken() {
		
		RestAssured.baseURI = "https://accounts.spotify.com";
		
		Response respone = RestAssured.given()
						.contentType(ContentType.URLENC)
						.formParam("grant_type", "client_credentials")
						.formParam("client_id", "15f41452e31545b08a13219a33654c98")
						.formParam("client_secret", "6615adb6b4bf4c4cab10bfc4f741a5cf")
					.when()
						.post("/api/token");
		
		Assert.assertEquals(respone.getStatusCode(), 200);
		respone.prettyPrint();
		accessToken = respone.jsonPath().getString("access_token");
		System.out.println("Access Token : "+ accessToken);
		
	}
	
	
	@Test
	public void getAlbumTest() {
		
		RestAssured.baseURI = "https://api.spotify.com";
		
		RestAssured.given().log().all()
						.header("Authorization", "Bearer "+ accessToken)
		
					.when()
						.get("/v1/albums/4aawyAB9vmqN3uQ7FjRGTy")
					.then().log().all()
						.assertThat()
							.statusCode(200);		
	}
	
	//if we use oauth2() directly, no need to append it with Bearer + no need to use header
	@Test
	public void getAlbumWithAuthTest() {
		
		RestAssured.baseURI = "https://api.spotify.com";
		
		RestAssured.given().log().all()
						.auth().oauth2(accessToken)
					.when()
						.get("/v1/albums/4aawyAB9vmqN3uQ7FjRGTy")
					.then().log().all()
						.assertThat()
							.statusCode(200);		
	}
	
	
	
	
	
	

}
