package jp.ac.funagi.iot.resource;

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

/** 【訓練生実装】GET /api/sensors?limit=100 を提供するRESTリソース。 */

@Path("/api")
@Produces(MediaType.APPLICATION_JSON)
public class SensorResource {

	private final SensorDataService service;

	@Inject
	public SensorResource(SensorDataService service) {
		this.service = service;
	}

	@GET
	@Path("/sensors")
	
	public List<SensorData> getSensors(@QueryParam("limit")
									   @DefaultValue("100")
									   int limit) {

		if (limit < 1 || limit > 1000) {
			ErrorResponse response = new ErrorResponse("1~1000までの数値を半角で入力して下さい");

			Response res = Response
					.status(Response.Status.BAD_REQUEST)
					.entity(response)
					.type(MediaType.APPLICATION_JSON)
					.build();
			throw new ClientErrorException(res);
		}

		return service.findAll(limit);
	}
}
