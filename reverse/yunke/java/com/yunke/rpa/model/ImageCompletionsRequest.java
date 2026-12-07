package com.yunke.rpa.model;
public final class ImageCompletionsRequest {
    public static final com.yunke.rpa.model.ImageCompletionsRequest$Companion Companion;
    private final java.util.List messages;
    private final String model;

    static ImageCompletionsRequest()
    {
        com.yunke.rpa.model.ImageCompletionsRequest.Companion = new com.yunke.rpa.model.ImageCompletionsRequest$Companion(0);
        return;
    }

    public ImageCompletionsRequest(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        this.model = p2;
        this.messages = p3;
        return;
    }

    public synthetic ImageCompletionsRequest(String p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "qwen2.5-vl-instruct";
        }
        this(p1, p2);
        return;
    }

    public final java.util.List getMessages()
    {
        return this.messages;
    }

    public final String getModel()
    {
        return this.model;
    }
}
