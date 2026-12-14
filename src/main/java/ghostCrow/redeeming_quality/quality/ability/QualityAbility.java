package ghostCrow.redeeming_quality.quality.ability;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record QualityAbility(String Title, String Event) {
    public static final Codec<QualityAbility> CODEC = RecordCodecBuilder.create(
            ability -> ability.group(
                    Codec.STRING.fieldOf("Title").forGetter(QualityAbility::Title),
                    Codec.STRING.fieldOf("Event").forGetter(QualityAbility::Event)
            ).apply(ability, QualityAbility::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, QualityAbility> STREAM_CODEC = StreamCodec.of(
            (buf, ability) -> {
                ByteBufCodecs.STRING_UTF8.encode(buf, ability.Title());
                ByteBufCodecs.STRING_UTF8.encode(buf, ability.Event());
            }, buf -> new QualityAbility(
                    ByteBufCodecs.STRING_UTF8.decode(buf),
                    ByteBufCodecs.STRING_UTF8.decode(buf)
            )
    );
}
