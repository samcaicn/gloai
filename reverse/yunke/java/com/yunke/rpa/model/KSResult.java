package com.yunke.rpa.model;
public final class KSResult {
    private final com.yunke.rpa.model.KSWebSocketInfo data;

    public KSResult(com.yunke.rpa.model.KSWebSocketInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        this.data = p2;
        return;
    }

    public final com.yunke.rpa.model.KSWebSocketInfo getData()
    {
        return this.data;
    }
}
