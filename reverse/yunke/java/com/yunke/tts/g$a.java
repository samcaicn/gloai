package com.yunke.tts;
public abstract synthetic class g$a {
    public static final synthetic int[] a;

    static g$a()
    {
        int[] v0_2 = new int[com.yunke.tts.ITTSClient$TransportType.values().length];
        com.yunke.tts.ITTSClient$TransportType.HTTP.ordinal()[int v1_2] = 1;
        try {
            com.yunke.tts.ITTSClient$TransportType.WEBSOCKET.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.g$a.a = v0_2;
        return;
    }
}
