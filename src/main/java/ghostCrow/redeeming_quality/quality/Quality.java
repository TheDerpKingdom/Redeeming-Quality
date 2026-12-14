package ghostCrow.redeeming_quality.quality;


import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.Holder;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import net.minecraft.resources.ResourceLocation;

import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.Item;
import org.w3c.dom.Attr;


import java.util.List;

public record Quality(String Title, int minPoints, int maxPoints,
                      List<Holder<Attribute>> AttackAttributes,
                      float AttackValue,
                      List<Holder<Attribute>> ToolAttributes,
                      float ToolValue,
                      List<Holder<Attribute>> ArmorAttributes,
                      float ArmorValue,
                      List<Holder<Attribute>> OtherAttributes,
                      float OtherValue,
                      String Ability)
{
    public static final Codec<Quality> CODEC = RecordCodecBuilder.create(
            quality -> quality.group(
                    Codec.STRING.fieldOf("Title").forGetter(Quality::Title),
                    Codec.INT.fieldOf("minPoints").forGetter(Quality::minPoints),
                    Codec.INT.fieldOf("maxPoints").forGetter(Quality::maxPoints),
                    Attribute.CODEC.listOf().fieldOf("AttackAttributes").forGetter(Quality::AttackAttributes),
                    Codec.FLOAT.fieldOf("AttackValue").forGetter(Quality::AttackValue),
                    Attribute.CODEC.listOf().fieldOf("ToolAttribute").forGetter(Quality::ToolAttributes),
                    Codec.FLOAT.fieldOf("ToolValue").forGetter(Quality::ToolValue),
                    Attribute.CODEC.listOf().fieldOf("ArmorAttribute").forGetter(Quality::ArmorAttributes),
                    Codec.FLOAT.fieldOf("ArmorValue").forGetter(Quality::ArmorValue),
                    Attribute.CODEC.listOf().fieldOf("OtherAttribute").forGetter(Quality::OtherAttributes),
                    Codec.FLOAT.fieldOf("OtherValue").forGetter(Quality::OtherValue),
                    Codec.STRING.fieldOf("Ability").forGetter(Quality::Ability)
                    ).apply(quality, Quality::new) //Organize as Written in record's ()
    );

    public static final StreamCodec<FriendlyByteBuf, TagKey<Item>> TYPE_STREAM_CODEC =
            StreamCodec.composite(
              ResourceLocation.STREAM_CODEC,
                    TagKey::location,
                    location -> TagKey.create(Registries.ITEM, location)
            );


    public  static final StreamCodec<RegistryFriendlyByteBuf,List<Holder<Attribute>>> ATTRIBUTE_LIST =
            Attribute.STREAM_CODEC.apply(ByteBufCodecs.list());





    public static final StreamCodec<RegistryFriendlyByteBuf, Quality> STREAM_CODEC = StreamCodec.of(
            (buf, quality) ->
            {
                ByteBufCodecs.STRING_UTF8.encode(buf, quality.Title());
                ByteBufCodecs.INT.encode(buf, quality.minPoints());
                ByteBufCodecs.INT.encode(buf, quality.maxPoints());
                ATTRIBUTE_LIST.encode(buf, quality.AttackAttributes());
                ByteBufCodecs.FLOAT.encode(buf, quality.AttackValue());
                ATTRIBUTE_LIST.encode(buf, quality.ToolAttributes());
                ByteBufCodecs.FLOAT.encode(buf, quality.ToolValue());
                ATTRIBUTE_LIST.encode(buf, quality.ArmorAttributes());
                ByteBufCodecs.FLOAT.encode(buf, quality.ArmorValue());
                ATTRIBUTE_LIST.encode(buf, quality.OtherAttributes());
                ByteBufCodecs.FLOAT.encode(buf, quality.OtherValue());
                ByteBufCodecs.STRING_UTF8.encode(buf, quality.Ability);
                },
    buf-> new Quality(
            ByteBufCodecs.STRING_UTF8.decode(buf),
            ByteBufCodecs.INT.decode(buf),
            ByteBufCodecs.INT.decode(buf),
            ATTRIBUTE_LIST.decode(buf),
            ByteBufCodecs.FLOAT.decode(buf),
            ATTRIBUTE_LIST.decode(buf),
            ByteBufCodecs.FLOAT.decode(buf),
            ATTRIBUTE_LIST.decode(buf),
            ByteBufCodecs.FLOAT.decode(buf),
            ATTRIBUTE_LIST.decode(buf),
            ByteBufCodecs.FLOAT.decode(buf),
            ByteBufCodecs.STRING_UTF8.decode(buf)
            )
    );


    public static final StreamCodec<RegistryFriendlyByteBuf, List<Quality>> LIST_STREAM_CODEC = STREAM_CODEC.apply(ByteBufCodecs.list());
}

