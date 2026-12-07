package com.yunke.auxiliary.speech;
 class Qwen3AsrRealtimeUsage2$1 extends com.alibaba.dashscope.audio.omni.OmniRealtimeCallback {
    final synthetic com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2 this$0;

    Qwen3AsrRealtimeUsage2$1(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2 p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onClose(int p4, String p5)
    {
        System.out.println(new StringBuilder("connection closed code: ").append(p4).append(", reason: ").append(p5).toString());
        return;
    }

    public void onEvent(com.google.gson.JsonObject p6)
    {
        StringBuilder v0_6 = p6.get("type").getAsString();
        com.yunke.auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", new StringBuilder("onEvent: ").append(v0_6).toString());
        v0_6.hashCode();
        int v4 = -1;
        switch (v0_6.hashCode()) {
            case 194337921:
                if (v0_6.equals("conversation.item.input_audio_transcription.completed")) {
                    v4 = 0;
                } else {
                }
                break;
            case 424608500:
                if (v0_6.equals("input_audio_buffer.speech_started")) {
                    v4 = 1;
                } else {
                }
                break;
            case 1631045903:
                if (v0_6.equals("response.done")) {
                    v4 = 2;
                } else {
                }
                break;
            case 1665432931:
                if (v0_6.equals("session.updated")) {
                    v4 = 3;
                } else {
                }
                break;
            default:
        }
        switch (v4) {
            case 0:
                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2.-$$Nest$fgetmTranscriberListener(this.this$0).onTranscriberResult(p6.get("transcript").getAsString(), 1);
                com.yunke.auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", new StringBuilder("识别结果: ").append(p6).toString());
                return;
            case 1:
                com.yunke.auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", "======VAD Speech Start======");
                return;
            case 2:
                com.yunke.auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", "======RESPONSE DONE======");
                return;
            case 3:
                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage2.-$$Nest$sfgetisRunning().set(1);
                return;
            default:
                return;
        }
    }

    public void onOpen()
    {
        System.out.println("connection opened");
        return;
    }
}
