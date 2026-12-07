package com.yunke.module_auxiliary.speech;
 class VolcanoEngineAsrRealtimeUsage$2 extends okhttp3.WebSocketListener {
    final synthetic com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage this$0;

    public VolcanoEngineAsrRealtimeUsage$2(com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onClosed(okhttp3.WebSocket p1, int p2, String p3)
    {
        com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.a(this.this$0).set(0);
        com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.b(this.this$0).set(0);
        return;
    }

    public void onFailure(okhttp3.WebSocket p2, Throwable p3, okhttp3.Response p4)
    {
        com.yunke.module_auxiliary.speech.SpeechTranscriberListener v2_4 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.b(this.this$0).get();
        com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.a(this.this$0).set(0);
        com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.b(this.this$0).set(0);
        if (v2_4 != null) {
            com.yunke.module_auxiliary.speech.SpeechTranscriberListener v2_2 = com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.c(this.this$0);
            if (v2_2 != null) {
                int v3_1;
                if (p3 == 0) {
                    v3_1 = 0;
                } else {
                    v3_1 = p3.getMessage();
                }
                v2_2.onErrorResult(com.yunke.module_auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, v3_1);
            }
            return;
        } else {
            return;
        }
    }

    public void onMessage(okhttp3.WebSocket p1, okio.ByteString p2)
    {
        com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.e(this.this$0, p2.toByteArray());
        return;
    }

    public void onOpen(okhttp3.WebSocket p3, okhttp3.Response p4)
    {
        com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.a(this.this$0).set(1);
        String v0_4 = new StringBuilder("Connected. X-Tt-Logid=");
        v0_4.append(p4.header("X-Tt-Logid"));
        com.elvishew.xlog.XLog$Log.i("VolcanoEngineAsrRealtimeUsage", v0_4.toString());
        com.yunke.module_auxiliary.speech.VolcanoEngineAsrRealtimeUsage.g(this.this$0, p3);
        return;
    }
}
