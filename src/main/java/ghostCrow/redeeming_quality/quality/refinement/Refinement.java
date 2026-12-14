package ghostCrow.redeeming_quality.quality.refinement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public record Refinement(String Title, ItemStack SourceItem,
                         List<Holder<Attribute>> Attributes,
                         List<Float> Values,
                         String Type) {
    public static final Codec<Refinement> CODEC = RecordCodecBuilder.create(
            refinement -> refinement.group(
                    Codec.STRING.fieldOf("Title").forGetter(Refinement::Title),
                    ItemStack.CODEC.fieldOf("SourceItem").forGetter(Refinement::SourceItem),
                    Attribute.CODEC.listOf().fieldOf("Attributes").forGetter(Refinement::Attributes),
                    Codec.FLOAT.listOf().fieldOf("Values").forGetter(Refinement::Values),
                    Codec.STRING.fieldOf("Title").forGetter(Refinement::Type)
            ).apply(refinement, Refinement::new) //Organize as Written in record's ()
    );

    public  static final StreamCodec<RegistryFriendlyByteBuf,List<Holder<Attribute>>> ATTRIBUTE_LIST =
            Attribute.STREAM_CODEC.apply(ByteBufCodecs.list());
    public  static final StreamCodec<ByteBuf,List<Float>> VALUES_LIST =
            ByteBufCodecs.FLOAT.apply(ByteBufCodecs.list());

    public static final StreamCodec<RegistryFriendlyByteBuf, Refinement> STREAM_CODEC = StreamCodec.of(
            (buf, refinement) ->
            {
                ByteBufCodecs.STRING_UTF8.encode(buf, refinement.Title());
                ItemStack.STREAM_CODEC.encode(buf, refinement.SourceItem);
                ATTRIBUTE_LIST.encode(buf, refinement.Attributes());
                VALUES_LIST.encode(buf, refinement.Values());
                ByteBufCodecs.STRING_UTF8.encode(buf, refinement.Type);
            },
            buf-> new Refinement(
                    ByteBufCodecs.STRING_UTF8.decode(buf),
                    ItemStack.STREAM_CODEC.decode(buf),
                    ATTRIBUTE_LIST.decode(buf),
                    VALUES_LIST.decode(buf),
                    ByteBufCodecs.STRING_UTF8.decode(buf)
                    )
    );


    public static final StreamCodec<RegistryFriendlyByteBuf, List<Refinement>> LIST_STREAM_CODEC = STREAM_CODEC.apply(ByteBufCodecs.list());


}
