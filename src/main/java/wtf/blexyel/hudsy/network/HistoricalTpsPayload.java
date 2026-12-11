package wtf.blexyel.hudsy.network;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record HistoricalTpsPayload(List<Float> tps) implements CustomPacketPayload {
  public static final Identifier HIST_TPS_PAYLOAD_ID =
      Identifier.fromNamespaceAndPath("ssu", "historical_tps_payload");
  public static final Type<HistoricalTpsPayload> TYPE = new Type<>(HIST_TPS_PAYLOAD_ID);
  public static final StreamCodec<RegistryFriendlyByteBuf, HistoricalTpsPayload> CODEC =
      StreamCodec.composite(
          ByteBufCodecs.collection(ArrayList::new, ByteBufCodecs.FLOAT),
          HistoricalTpsPayload::tps,
          HistoricalTpsPayload::new);

  @Override
  public Type<? extends CustomPacketPayload> type() {
    return TYPE;
  }
}
