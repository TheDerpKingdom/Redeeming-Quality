package ghostCrow.redeeming_quality.datagen;

import com.mojang.logging.LogUtils;
import ghostCrow.redeeming_quality.Redeeming_quality;
import jdk.dynalink.StandardOperation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.loading.FMLPaths;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class GenerateModifiers {
    public static ResourceLocation createNewModifier(String Type, int Count)
    {
        writeNewModifer(Type + "_" + Count, Count, Type);
       return ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, Type + "_"+ Count);
    }


    public static void writeNewModifer(String FileName, int Count, String Type)
    {

        Path modifierPath = FMLPaths.MODSDIR.get().resolve("attribute_modifiers");
        Path modifierFile = modifierPath.resolve(FileName);
        String writtenFile =
                "{\"id\":" + "redeeming_quality:" + Type + "_"+  Count + ","+
                "\"type\":" + "redeeming_quality:" + Type + "_"+ Count + "," +
                        "\"amount\": 1.0"+
                "\"operation\": \"add_multiply_base\""+
                        "\"slot\":\"mainhand\"}";

        if(Files.isRegularFile(modifierPath.resolve(FileName)))
        {
            try {
                Files.createDirectories(modifierPath);
                Files.writeString(
                        modifierFile,
                        writtenFile,
                        StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING
                );
            }
            catch (IOException error)
            {
                error.printStackTrace();
            }
        }

    }

}

//-=-=-=- Example Modifier -=-=-=-//
//{
//   "id": "redeeming_quality:quality_modifier",
//   "type": "redeeming_quality:item_quality_modifier",
//   "amount": 1.0,
//   "operation": "add_multiply_base",
//   "slot": "mainhand"
//}