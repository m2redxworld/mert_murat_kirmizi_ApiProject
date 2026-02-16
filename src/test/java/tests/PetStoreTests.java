package tests;

import io.restassured.http.ContentType;
import models.Pet;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PetStoreTests extends BaseApiTest {

    // Testlerde ortak kullanılacak ID
    long petId = System.currentTimeMillis();

    @Test(priority = 1, description = "Yeni bir evcil hayvan ekler.")
    public void createPet_Positive() {
        test = extent.createTest("POST - Create Pet", "Yeni bir pet ekleme ve doğrulama testi");

        Pet myPet = new Pet(petId, "Dobby", "available");
        test.info("Gönderilen Pet ID: " + petId);

        given()
                .contentType(ContentType.JSON)
                .body(myPet)
                .log().all()
                .when()
                .post("/pet")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("Dobby"));

        test.pass("Yeni pet başarıyla oluşturuldu ve HTTP 200 alındı.");
    }

    @Test(priority = 2, description = "ID ile pet sorgular.")
    public void getPet_Positive() {
        test = extent.createTest("GET - Read Pet", "Oluşturulan pet'in detaylarını sorgulama");

        given()
                .pathParam("petId", petId)
                .log().all()
                .when()
                .get("/pet/{petId}")
                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(petId))
                .body("name", equalTo("Dobby"));

        test.pass("Pet detayları başarıyla doğrulandı.");
    }

    @Test(priority = 3, description = "Pet bilgilerini günceller.")
    public void updatePet_Positive() {
        test = extent.createTest("PUT - Update Pet", "Pet ismini ve durumunu güncelleme");

        Pet updatedPet = new Pet(petId, "Dobby_Updated", "sold");

        given()
                .contentType(ContentType.JSON)
                .body(updatedPet)
                .log().all()
                .when()
                .put("/pet")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("Dobby_Updated"))
                .body("status", equalTo("sold"));

        test.pass("Pet bilgileri başarıyla güncellendi.");
    }

    @Test(priority = 4, description = "Pet'i siler.")
    public void deletePet_Positive() {
        test = extent.createTest("DELETE - Remove Pet", "Pet'i sistemden silme testi");

        given()
                .pathParam("petId", petId)
                .log().all()
                .when()
                .delete("/pet/{petId}")
                .then()
                .log().all()
                .statusCode(200);

        test.pass("Pet sistemden başarıyla silindi.");
    }

    @Test(priority = 5, description = "Olmayan pet sorgusu (Negatif).")
    public void getPet_Negative_NotFound() {
        test = extent.createTest("GET - Negative Scenario", "Silinen veya olmayan ID sorgulama");

        given()
                .pathParam("petId", petId)
                .log().all()
                .when()
                .get("/pet/{petId}")
                .then()
                .log().all()
                .statusCode(404)
                .body("message", equalTo("Pet not found"));

        test.pass("Beklenen 'Not Found' hatası başarıyla alındı.");
    }
}