package wtf.blexyel.hudsy.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class SSUPayloadReceiver {
  public static boolean supported = false;

  public static void register() {
    ClientPlayNetworking.registerGlobalReceiver(
        SSUPayload.TYPE,
        (payload, context) -> {
          supported = payload.supported();
        });
  }

  public static boolean isSupported() {
    return supported;
  }
}
