package com.yunke.auxiliary.speech;
 class VolcanoEngineAsrRealtimeUsage$2 extends okhttp3.WebSocketListener {
    final synthetic com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage this$0;

    VolcanoEngineAsrRealtimeUsage$2(com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onClosed(okhttp3.WebSocket p1, int p2, String p3)
    {
        com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$fgetisConnected(this.this$0).set(0);
        com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$fgetisRunning(this.this$0).set(0);
        return;
    }

    public void onFailure(okhttp3.WebSocket p2, Throwable p3, okhttp3.Response p4)
    {
        com.yunke.auxiliary.speech.SpeechTranscriberListener v2_4 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$fgetisRunning(this.this$0).get();
        com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$fgetisConnected(this.this$0).set(0);
        com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$fgetisRunning(this.this$0).set(0);
        if (v2_4 != null) {
            com.yunke.auxiliary.speech.SpeechTranscriberListener v2_2 = com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$fgetmTranscriberListener(this.this$0);
            if (v2_2 != null) {
                int v3_1;
                if (p3 == 0) {
                    v3_1 = 0;
                } else {
                    v3_1 = p3.getMessage();
                }
                v2_2.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, v3_1);
            }
        }
        return;
    }

    public void onMessage(okhttp3.WebSocket p1, okio.ByteString p2)
    {
        com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$mhandleBinary(this.this$0, p2.toByteArray());
        return;
    }

    public void onOpen(okhttp3.WebSocket p3, okhttp3.Response p4)
    {
        com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$fgetisConnected(this.this$0).set(1);
        com.elvishew.xlog.XLog$Log.i("VolcanoEngineAsrRealtimeUsage", new StringBuilder("Connected. X-Tt-Logid=").append(p4.header("X-Tt-Logid")).toString());
        com.yunke.auxiliary.speech.VolcanoEngineAsrRealtimeUsage.-$$Nest$msendFullRequest(this.this$0, p3);
        return;
    }
}
