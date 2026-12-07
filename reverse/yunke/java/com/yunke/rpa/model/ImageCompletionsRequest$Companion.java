package com.yunke.rpa.model;
public final class ImageCompletionsRequest$Companion {

    private ImageCompletionsRequest$Companion()
    {
        return;
    }

    public synthetic ImageCompletionsRequest$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.rpa.model.ImageCompletionsRequest buildImageRequest(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imageUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "prompt");
        java.util.List v2_5 = new com.yunke.rpa.model.ChatContent;
        v2_5("text", p4, 0);
        return new com.yunke.rpa.model.ImageCompletionsRequest(0, kotlin.collections.n.e(new com.yunke.rpa.model.ChatMessage(0, kotlin.collections.o.m(new com.yunke.rpa.model.ChatContent[] {v2_5, new com.yunke.rpa.model.ChatContent("image_url", 0, new com.yunke.rpa.model.ImageContent(p3))})), 1, 0)), 1, 0);
    }
}
