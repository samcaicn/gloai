package com.yunke.rpa.model;
public final class ImageCompletionsResponse {
    private final java.util.List choices;
    private final String id;

    public ImageCompletionsResponse(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "choices");
        this.id = p2;
        this.choices = p3;
        return;
    }

    public final java.util.List getChoices()
    {
        return this.choices;
    }

    public final String getId()
    {
        return this.id;
    }
}
