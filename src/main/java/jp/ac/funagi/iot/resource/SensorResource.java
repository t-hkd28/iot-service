package jp.ac.funagi.iot.resource;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.resource.error.ErrorResponse;
import jp.ac.funagi.iot.service.SensorDataService;

/** センサーデータをREST APIとして公開するResource。 */
@Path("/api/sensors")
@Produces(MediaType.APPLICATION_JSON)
public class SensorResource {

	/** 処理を委譲するサービス。 */
	private final SensorDataService service;

	/** センサーデータサービスを注入する。 */
	@Inject
	public SensorResource(SensorDataService service) {
		this.service = service;
	}

	/** 検索条件がなければ従来と同じ件数指定による一覧を返す。 */
	@GET
	public List<SensorData> getSensors(
			@QueryParam("limit") @DefaultValue("100") int limit,
			@QueryParam("sensorType") String sensorType,
			@QueryParam("from") String from,
			@QueryParam("to") String to,
			@QueryParam("locationId") Long locationId) {
		if (limit < 1 || limit > 1000) {
			throw badRequest("limitは1から1000の範囲で指定してください");
		}
		// 既存機能だけ実装済み。新しい検索条件への対応はサブIssueで実装する。
		return service.findAll(limit);
	}

	/** 日時は秒まで指定する。省略・空欄は条件なし。 */
	private LocalDateTime parseDateTime(String text) {
		if (text == null || text.isBlank()) {
			return null;
		}
		if (!text.matches("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}")) {
			throw new IllegalArgumentException("日時はyyyy-MM-ddTHH:mm:ss形式で指定してください");
		}
		try {
			return LocalDateTime.parse(text);
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("日時の値が不正です", e);
		}
	}

	/** 入力エラーをHTTP 400の例外に変換する。 */
	private ClientErrorException badRequest(String message) {
		return new ClientErrorException(Response.status(Response.Status.BAD_REQUEST)
				.type(MediaType.APPLICATION_JSON)
				.entity(new ErrorResponse(message))
				.build());
	}
}
