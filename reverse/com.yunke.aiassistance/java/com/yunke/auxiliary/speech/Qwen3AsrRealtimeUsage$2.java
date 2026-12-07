package com.yunke.auxiliary.speech;
 class Qwen3AsrRealtimeUsage$2 extends org.java_websocket.client.WebSocketClient {
    final synthetic com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage this$0;

    Qwen3AsrRealtimeUsage$2(com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage p1, java.net.URI p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onClose(int p2, String p3, boolean p4)
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", new StringBuilder("Connection closed: ").append(p2).append(" - ").append(p3).toString());
        return;
    }

    public void onError(Exception p3)
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", new StringBuilder("Error: ").append(p3.getMessage()).toString());
        return;
    }

    public void onMessage(String p12)
    {
        try {
            int v4_1;
            StringBuilder v3_1 = new org.json.JSONObject(p12);
            int v4_10 = v3_1.optString("type");
            com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", new StringBuilder("Received event: ").append(v3_1.toString(2)).toString());
            switch (v4_10.hashCode()) {
                case -2023992009:
                    if (!v4_10.equals("conversation.item.input_audio_transcription.text")) {
                        v4_1 = -1;
                        if (v4_1 == 1) {
                            com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.-$$Nest$sfgetisRunning().set(1);
                            return;
                        } else {
                            if (v4_1 == 2) {
                                com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.-$$Nest$fgetmTranscriberListener(this.this$0).onTranscriberResult(v3_1.optString("stash"), 0);
                                return;
                            } else {
                                if (v4_1 == 3) {
                                    String v2_6 = v3_1.optString("transcript");
                                    com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.-$$Nest$fgetmTranscriberListener(this.this$0).onTranscriberResult(v2_6, 1);
                                    com.yunke.auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", new StringBuilder("识别结果: ").append(v2_6).toString());
                                    return;
                                } else {
                                    if (v4_1 == 6) {
                                        com.yunke.auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", "======VAD Speech Start======");
                                        return;
                                    } else {
                                        if (v4_1 == 7) {
                                            com.yunke.auxiliary.util.LogUtil.w("CallingService:QwenASRRealtimeClient", "======RESPONSE DONE======");
                                            return;
                                        } else {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        v4_1 = 2;
                    }
                case -1375213290:
                    if (!v4_10.equals("response.audio_transcript.delta")) {
                    } else {
                        v4_1 = 4;
                    }
                    break;
                case -1366549616:
                    if (!v4_10.equals("session.created")) {
                    } else {
                        v4_1 = 0;
                    }
                    break;
                case 194337921:
                    if (!v4_10.equals("conversation.item.input_audio_transcription.completed")) {
                    } else {
                        v4_1 = 3;
                    }
                    break;
                case 423361907:
                    if (!v4_10.equals("response.audio.delta")) {
                    } else {
                        v4_1 = 5;
                    }
                    break;
                case 424608500:
                    if (!v4_10.equals("input_audio_buffer.speech_started")) {
                    } else {
                        v4_1 = 6;
                    }
                    break;
                case 1631045903:
                    if (!v4_10.equals("response.done")) {
                    } else {
                        v4_1 = 7;
                    }
                    break;
                case 1665432931:
                    if (!v4_10.equals("session.updated")) {
                    } else {
                        v4_1 = 1;
                    }
                    break;
                default:
            }
        } catch (Exception) {
            com.elvishew.xlog.XLog$Log.e("CallingService:QwenASRRealtimeClient", new StringBuilder("Failed to parse message: ").append(p12).toString());
        }
        return;
    }

    public void onOpen(org.java_websocket.handshake.ServerHandshake p2)
    {
        com.elvishew.xlog.XLog$Log.d("CallingService:QwenASRRealtimeClient", "Connected to server onOpen.");
        com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage.-$$Nest$fgetsSerialExecutor(this.this$0).execute(new com.yunke.auxiliary.speech.Qwen3AsrRealtimeUsage$2$1(this));
        return;
    }
}
