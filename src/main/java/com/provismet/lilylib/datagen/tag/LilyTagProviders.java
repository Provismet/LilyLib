/*
 * Copyright (C) 2024-2026 Provismet
 *
 * See https://github.com/Provismet/LilyLib/blob/1.21.10/LICENSE for the full license.
 */

package com.provismet.lilylib.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public abstract class LilyTagProviders {
    public static abstract class LilyDamageTypeTagProvider extends FabricTagsProvider<DamageType> {
        public LilyDamageTypeTagProvider (FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, Registries.DAMAGE_TYPE, registriesFuture);
        }

        @Override
        @NotNull
        protected ContainerTagAppender<DamageType> builder (TagKey<DamageType> tag) {
            TagBuilder tagBuilder = this.getOrCreateRawBuilder(tag);
            return new ContainerTagAppender<>(tagBuilder);
        }
    }

    public static abstract class LilyEnchantmentTagProvider extends FabricTagsProvider<Enchantment> {
        public LilyEnchantmentTagProvider (FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, Registries.ENCHANTMENT, registriesFuture);
        }

        @Override
        @NotNull
        protected ContainerTagAppender<Enchantment> builder (TagKey<Enchantment> tag) {
            TagBuilder tagBuilder = this.getOrCreateRawBuilder(tag);
            return new ContainerTagAppender<>(tagBuilder);
        }
    }
}
