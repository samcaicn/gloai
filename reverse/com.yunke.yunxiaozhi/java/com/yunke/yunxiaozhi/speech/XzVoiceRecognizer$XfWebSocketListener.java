package com.yunke.yunxiaozhi.speech;
 class XzVoiceRecognizer$XfWebSocketListener extends okhttp3.WebSocketListener {
    final synthetic com.yunke.yunxiaozhi.speech.XzVoiceRecognizer this$0;

    private XzVoiceRecognizer$XfWebSocketListener(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic XzVoiceRecognizer$XfWebSocketListener(com.yunke.yunxiaozhi.speech.XzVoiceRecognizer p1, com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$1 p2)
    {
        this(p1);
        return;
    }

    public void onClosed(okhttp3.WebSocket p1, int p2, String p3)
    {
        com.yunke.yunxiaozhi.common.XzLog.i("讯飞语音", new StringBuilder("讯飞 WebSocket 关闭 code=").append(p2).toString());
        return;
    }

    public void onFailure(okhttp3.WebSocket p1, Throwable p2, okhttp3.Response p3)
    {
        com.yunke.yunxiaozhi.common.XzLog.e("讯飞语音", "讯飞 WebSocket 连接失败", p2);
        if (!com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$100(this.this$0)) {
            com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$300(this.this$0, "网络连接失败", "network");
        }
        return;
    }

    public void onMessage(okhttp3.WebSocket p12, String p13)
    {
        if (!com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$100(this.this$0)) {
            try {
                int v2_12 = new org.json.JSONObject(p13);
                int v3_0 = v2_12.optInt("code", -1);
            } catch (String v12_3) {
                com.yunke.yunxiaozhi.common.XzLog.e("讯飞语音", new StringBuilder("解析讯飞响应异常: ").append(p13).toString(), v12_3);
                return;
            }
            if (v3_0 == 0) {
                String v1_9 = v2_12.optJSONObject("data");
                if (v1_9 != null) {
                    if (!com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$100(this.this$0)) {
                        int v3_1 = 0;
                        int v2_9 = v1_9.optInt("status", 0);
                        String v1_10 = v1_9.optJSONObject("result");
                        if (v1_10 != null) {
                            com.yunke.yunxiaozhi.speech.XzVoiceRecognizer v6_1 = v1_10.optInt("sn", 0);
                            int v7_2 = v1_10.optString("pgs", "");
                            int v8_2 = v1_10.optJSONArray("rg");
                            if (("rpl".equals(v7_2)) && ((v8_2 != 0) && (v8_2.length() == 2))) {
                                int v7_0 = v8_2.optInt(0);
                                int v8_3 = v8_2.optInt(1);
                                while (v7_0 <= v8_3) {
                                    com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$400(this.this$0).remove(Integer.valueOf(v7_0));
                                    v7_0++;
                                }
                            }
                            com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$400(this.this$0).put(Integer.valueOf(v6_1), com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$500(this.this$0, v1_10.optJSONArray("ws")));
                            String v1_14 = com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$600(this.this$0);
                            if (v2_9 == 2) {
                                v3_1 = 1;
                            }
                            com.yunke.yunxiaozhi.common.XzLog.i("讯飞语音", new StringBuilder().append("收到听写文本: \"").append(v1_14).append("\" (isFinal=").append(v3_1).append(")").toString());
                            com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$700(this.this$0, v1_14, v3_1);
                        }
                        if (v2_9 != 2) {
                            return;
                        } else {
                            com.yunke.yunxiaozhi.common.XzLog.i("讯飞语音", "讯飞语音识别会话结束");
                            com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$102(this.this$0, 1);
                            com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$800(this.this$0);
                            p12.close(1000, "done");
                            return;
                        }
                    } else {
                    }
                }
                return;
            } else {
                String v12_2 = v2_12.optString("message", "识别出错");
                com.yunke.yunxiaozhi.common.XzLog.e("讯飞语音", new StringBuilder("讯飞返回错误 code=").append(v3_0).append(", msg=").append(v12_2).toString());
                com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$300(this.this$0, v12_2, "network");
                return;
            }
        } else {
            return;
        }
    }

    public void onOpen(okhttp3.WebSocket p2, okhttp3.Response p3)
    {
        if (!com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$100(this.this$0)) {
            com.yunke.yunxiaozhi.common.XzLog.i("讯飞语音", "讯飞 WebSocket 握手成功，开始录音采音");
            com.yunke.yunxiaozhi.speech.XzVoiceRecognizer.access$200(this.this$0);
            return;
        } else {
            p2.close(1000, "cancel");
            return;
        }
    }
}
