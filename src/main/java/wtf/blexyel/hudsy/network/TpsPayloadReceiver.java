package wtf.blexyel.hudsy.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class TpsPayloadReceiver {
  public static double tps = 0;

  public static void register() {
    ClientPlayNetworking.registerGlobalReceiver(
        TpsPayload.TYPE,
        (payload, context) -> {
          tps = payload.tps();
        });
  }

  public static double getTps() {
    return tps;
  }
}
