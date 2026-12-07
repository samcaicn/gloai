package com.yunke.module_auxiliary.speech;
 class Qwen3AsrRealtimeUsage2$1 extends com.alibaba.dashscope.audio.omni.OmniRealtimeCallback {
    final synthetic com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage2 this$0;

    public Qwen3AsrRealtimeUsage2$1(com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage2 p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onClose(int p1, String p2)
    {
        System.out.getClass();
        return;
    }

    public void onEvent(com.google.gson.JsonObject p6)
    {
        StringBuilder v0_6 = p6.get("type").getAsString();
        String v1_10 = new StringBuilder("onEvent: ");
        v1_10.append(v0_6);
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", v1_10.toString());
        v0_6.getClass();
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
                com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage2.b(this.this$0).onTranscriberResult(p6.get("transcript").getAsString(), 1);
                StringBuilder v0_11 = new StringBuilder("识别结果: ");
                v0_11.append(p6);
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", v0_11.toString());
                break;
            case 1:
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", "======VAD Speech Start======");
                break;
            case 2:
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", "======RESPONSE DONE======");
                break;
            case 3:
                com.yunke.module_auxiliary.speech.Qwen3AsrRealtimeUsage2.c().set(1);
                break;
            default:
        }
        return;
    }

    public void onOpen()
    {
        System.out.getClass();
        return;
    }
}
