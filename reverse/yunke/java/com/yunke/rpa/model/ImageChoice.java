package com.yunke.rpa.model;
public final class ImageChoice {
    private final String finish_reason;
    private final int index;
    private final com.yunke.rpa.model.ImageMessage message;

    public ImageChoice(int p2, com.yunke.rpa.model.ImageMessage p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "finish_reason");
        this.index = p2;
        this.message = p3;
        this.finish_reason = p4;
        return;
    }

    public final String getFinish_reason()
    {
        return this.finish_reason;
    }

    public final int getIndex()
    {
        return this.index;
    }

    public final com.yunke.rpa.model.ImageMessage getMessage()
    {
        return this.message;
    }
}
