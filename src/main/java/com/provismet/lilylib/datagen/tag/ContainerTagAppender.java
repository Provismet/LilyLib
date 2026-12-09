/*
 * Copyright (C) 2026 Provismet
 *
 * See https://github.com/Provismet/LilyLib/blob/26.4/LICENSE for the full license.
 */

package com.provismet.lilylib.datagen.tag;

import com.provismet.lilylib.container.AbstractContainer;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import org.jetbrains.annotations.NotNull;

public class ContainerTagAppender<T> implements TagAppender<T> {
    private final TagBuilder builder;

    public ContainerTagAppender (TagBuilder builder) {
        this.builder = builder;
    }

    @Override
    @NotNull
    public ContainerTagAppender<T> add (final ResourceKey<T> element) {
        this.builder.addElement(element.identifier());
        return this;
    }

    @Override
    @NotNull
    public ContainerTagAppender<T> addOptional (final ResourceKey<T> element) {
        this.builder.addOptionalElement(element.identifier());
        return this;
    }

    @NotNull
    public ContainerTagAppender<T> add (final AbstractContainer<T> element) {
        this.builder.addElement(element.getIdentifier());
        return this;
    }

    @NotNull
    public ContainerTagAppender<T> addOptional (final AbstractContainer<T> element) {
        this.builder.addOptionalElement(element.getIdentifier());
        return this;
    }

    @Override
    @NotNull
    public ContainerTagAppender<T> addTag (final TagKey<T> tag) {
        this.builder.addTag(tag.location());
        return this;
    }

    @Override
    @NotNull
    public ContainerTagAppender<T> addOptionalTag (final TagKey<T> tag) {
        this.builder.addOptionalTag(tag.location());
        return this;
    }
}

