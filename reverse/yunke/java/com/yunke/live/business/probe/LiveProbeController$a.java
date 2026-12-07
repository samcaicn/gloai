package com.yunke.live.business.probe;
public abstract synthetic class LiveProbeController$a {
    public static final synthetic int[] a;

    static LiveProbeController$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.FrameDataFormatType.values().length];
        com.yunke.api.live.model.FrameDataFormatType.NV12.ordinal()[int v1_2] = 1;
        try {
            com.yunke.api.live.model.FrameDataFormatType.NV21.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.business.probe.LiveProbeController$a.a = v0_2;
        return;
    }
}
