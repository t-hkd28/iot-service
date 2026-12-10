package jp.ac.funagi.iot.resource;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jp.ac.funagi.iot.repository.RepositoryException;
import jp.ac.funagi.iot.resource.error.ErrorResponse;
import jp.ac.funagi.iot.resource.error.GlobalExceptionMappers;

/** 共通エラーマッピングの検証。HTTP通信は使用しない。 */
class GlobalExceptionMappersTest {
	@Tag("extension")
	@Tag("I11")
	@Test
	void ERR_01_保存先障害は500() {
		Response response = new GlobalExceptionMappers.RepositoryExceptionMapper().toResponse(
				new RepositoryException("故障", new IllegalStateException()));
		assertEquals(500, response.getStatus());
		assertInstanceOf(ErrorResponse.class, response.getEntity());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void ERR_02_既知のHTTP応答は維持する() {
		Response original = Response.status(404).build();
		Response actual = new GlobalExceptionMappers.FallbackExceptionMapper().toResponse(
				new WebApplicationException(original));
		assertSame(original, actual);
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void ERR_03_未知の例外は500() {
		Response response = new GlobalExceptionMappers.FallbackExceptionMapper().toResponse(
				new IllegalStateException("想定外"));
		assertEquals(500, response.getStatus());
		assertInstanceOf(ErrorResponse.class, response.getEntity());
	}
}
