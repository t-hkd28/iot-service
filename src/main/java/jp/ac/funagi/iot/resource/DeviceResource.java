package jp.ac.funagi.iot.resource;

import java.util.List;
import java.util.NoSuchElementException;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorAssignmentInput;
import jp.ac.funagi.iot.model.SensorDevice;
import jp.ac.funagi.iot.model.SensorLocation;
import jp.ac.funagi.iot.resource.error.ErrorResponse;
import jp.ac.funagi.iot.service.DeviceService;

/** デバイス管理・設置場所・センサー割当のREST API。 */
@Path("/api")
@Produces(MediaType.APPLICATION_JSON)
public class DeviceResource {

	/** 処理を委譲するサービス。 */
	private final DeviceService service;

	/** デバイス管理サービスを注入する。 */
	@Inject
	public DeviceResource(DeviceService service) {
		this.service = service;
	}

	/** 設置場所の一覧を取得する。 */
	@GET
	@Path("/locations")
	public List<SensorLocation> getLocations() {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** デバイスの一覧を取得する。 */
	@GET
	@Path("/devices")
	public List<SensorDevice> getDevices() {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** デバイスを登録する。 */
	@POST
	@Path("/devices")
	@Consumes(MediaType.APPLICATION_JSON)
	public Response registerDevice(DeviceInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** デバイスを1件取得する。 */
	@GET
	@Path("/devices/{deviceId}")
	public SensorDevice getDevice(@PathParam("deviceId") String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** デバイス情報を更新する。 */
	@PUT
	@Path("/devices/{deviceId}")
	@Consumes(MediaType.APPLICATION_JSON)
	public Response updateDevice(@PathParam("deviceId") String deviceId, DeviceInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** デバイスを削除する。 */
	@DELETE
	@Path("/devices/{deviceId}")
	public Response deleteDevice(@PathParam("deviceId") String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** 割当済みのセンサーIDを取得する。 */
	@GET
	@Path("/devices/{deviceId}/sensors")
	public List<String> getSensorIds(@PathParam("deviceId") String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** センサーをデバイスに割り当てる。 */
	@POST
	@Path("/devices/{deviceId}/sensors")
	@Consumes(MediaType.APPLICATION_JSON)
	public Response assignSensor(@PathParam("deviceId") String deviceId, SensorAssignmentInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** センサーの割当を解除する。 */
	@DELETE
	@Path("/devices/{deviceId}/sensors/{sensorId}")
	public Response unassignSensor(@PathParam("deviceId") String deviceId,
			@PathParam("sensorId") String sensorId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** 利用者の入力・存在・重複エラーだけHTTPステータスに変換する。 */
	private RuntimeException convertException(RuntimeException e) {
		int status;
		if (e instanceof IllegalArgumentException) {
			status = 400;
		} else if (e instanceof NoSuchElementException) {
			status = 404;
		} else if (e instanceof IllegalStateException) {
			status = 409;
		} else {
			return e; // DB障害などは共通のExceptionMapperに渡す。
		}
		return new WebApplicationException(Response.status(status)
				.type(MediaType.APPLICATION_JSON)
				.entity(new ErrorResponse(e.getMessage()))
				.build());
	}
}
