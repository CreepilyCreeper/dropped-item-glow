package com.civmc.droppeditemglow;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.text.Text;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Text.translatable("title.dropped-item-glow.config"));
            
            ConfigEntryBuilder entryBuilder = builder.entryBuilder();
            ConfigCategory general = builder.getOrCreateCategory(Text.translatable("category.dropped-item-glow.general"));
            
            DroppedItemGlowConfig config = DroppedItemGlowConfig.get();
            
            general.addEntry(entryBuilder.startBooleanToggle(
                            Text.translatable("option.dropped-item-glow.enabled"),
                            config.enabled)
                    .setDefaultValue(true)
                    .setTooltip(Text.translatable("tooltip.dropped-item-glow.enabled"))
                    .setSaveConsumer(newValue -> config.enabled = newValue)
                    .build());
            
            general.addEntry(entryBuilder.startBooleanToggle(
                            Text.translatable("option.dropped-item-glow.render_through_blocks"),
                            config.renderThroughBlocks)
                    .setDefaultValue(false)
                    .setTooltip(Text.translatable("tooltip.dropped-item-glow.render_through_blocks"))
                    .setSaveConsumer(newValue -> config.renderThroughBlocks = newValue)
                    .build());
            
            builder.setSavingRunnable(DroppedItemGlowConfig::save);
            
            return builder.build();
        };
    }
}
