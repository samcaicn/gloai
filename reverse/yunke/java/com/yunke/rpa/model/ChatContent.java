package com.yunke.rpa.model;
public final class ChatContent {
    private final com.yunke.rpa.model.ImageContent image_url;
    private final String text;
    private final String type;

    public ChatContent(String p2, String p3, com.yunke.rpa.model.ImageContent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        this.type = p2;
        this.text = p3;
        this.image_url = p4;
        return;
    }

    public final com.yunke.rpa.model.ImageContent getImage_url()
    {
        return this.image_url;
    }

    public final String getText()
    {
        return this.text;
    }

    public final String getType()
    {
        return this.type;
    }
}
