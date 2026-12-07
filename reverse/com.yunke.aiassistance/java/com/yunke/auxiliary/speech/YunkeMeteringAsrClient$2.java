package com.yunke.auxiliary.speech;
 class YunkeMeteringAsrClient$2 extends okhttp3.WebSocketListener {
    final synthetic com.yunke.auxiliary.speech.YunkeMeteringAsrClient this$0;

    YunkeMeteringAsrClient$2(com.yunke.auxiliary.speech.YunkeMeteringAsrClient p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onClosed(okhttp3.WebSocket p2, int p3, String p4)
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:YunkeMeteringAsrClient", new StringBuilder("WebSocket closed: code=").append(p3).append(", reason=").append(p4).toString());
        com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$fgetisConnected(this.this$0).set(0);
        com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$fgetisRunning(this.this$0).set(0);
        return;
    }

    public void onFailure(okhttp3.WebSocket p2, Throwable p3, okhttp3.Response p4)
    {
        String v0_1;
        com.yunke.auxiliary.speech.SpeechTranscriberListener v2_4 = com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$fgetisRunning(this.this$0).get();
        com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$fgetisConnected(this.this$0).set(0);
        com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$fgetisRunning(this.this$0).set(0);
        com.yunke.auxiliary.bean.CodeEnum v4_3 = new StringBuilder("WebSocket onFailure: ");
        if (p3 == null) {
            v0_1 = "unknown";
        } else {
            v0_1 = p3.getMessage();
        }
        com.elvishew.xlog.XLog$Log.e("CallingService:YunkeMeteringAsrClient", v4_3.append(v0_1).toString());
        if (v2_4 != null) {
            com.yunke.auxiliary.speech.SpeechTranscriberListener v2_3 = com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$fgetmTranscriberListener(this.this$0);
            if (v2_3 != null) {
                String v3_1;
                if (p3 == null) {
                    v3_1 = "WebSocket connection failed";
                } else {
                    v3_1 = p3.getMessage();
                }
                v2_3.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, v3_1);
            }
        }
        return;
    }

    public void onMessage(okhttp3.WebSocket p1, String p2)
    {
        com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$mhandleMessage(this.this$0, p2);
        return;
    }

    public void onOpen(okhttp3.WebSocket p2, okhttp3.Response p3)
    {
        com.elvishew.xlog.XLog$Log.i("CallingService:YunkeMeteringAsrClient", "WebSocket connected");
        com.yunke.auxiliary.speech.YunkeMeteringAsrClient.-$$Nest$msendStartMessage(this.this$0, p2);
        return;
    }
}
