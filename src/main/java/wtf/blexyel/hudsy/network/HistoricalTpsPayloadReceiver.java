package wtf.blexyel.hudsy.network;

import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class HistoricalTpsPayloadReceiver {
  public static List<Float> tps = List.of();

  public static void register() {
    ClientPlayNetworking.registerGlobalReceiver(
        HistoricalTpsPayload.TYPE,
        (payload, context) -> {
          tps = payload.tps();
        });
  }

  public static List<Float> getHistoricalTps() {
    return tps;
  }
}
