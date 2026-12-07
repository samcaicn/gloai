package com.yunke.yunxiaozhi.bridge;
 class NativeWebSocketBridge$1 extends okhttp3.WebSocketListener {
    final synthetic com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge this$0;
    final synthetic int val$id;
    final synthetic String val$safeUrl;

    NativeWebSocketBridge$1(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge p1, int p2, String p3)
    {
        this.this$0 = p1;
        this.val$id = p2;
        this.val$safeUrl = p3;
        return;
    }

    synthetic void lambda$onMessage$0$com-yunke-yunxiaozhi-bridge-NativeWebSocketBridge$1(int p2)
    {
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1300(this.this$0, p2);
        return;
    }

    public void onClosed(okhttp3.WebSocket p3, int p4, String p5)
    {
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$000(this.this$0);
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$400(this.this$0).remove(Integer.valueOf(this.val$id));
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$100(this.this$0).remove(Integer.valueOf(this.val$id));
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$500(this.this$0).remove(Integer.valueOf(this.val$id));
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$300(this.this$0).add(Integer.valueOf(this.val$id));
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1300(this.this$0, this.val$id);
        com.yunke.yunxiaozhi.common.XzLog.i("TTS桥", new StringBuilder("WebSocket 已关闭 id=").append(this.val$id).append(" code=").append(p4).toString());
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1400(this.this$0, this.val$id, p4, p5);
        return;
    }

    public void onClosing(okhttp3.WebSocket p2, int p3, String p4)
    {
        if (!com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1200(p3)) {
            p3 = 1000;
        }
        p2.close(p3, p4);
        return;
    }

    public void onFailure(okhttp3.WebSocket p3, Throwable p4, okhttp3.Response p5)
    {
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$000(this.this$0);
        int v0_8;
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$400(this.this$0).remove(Integer.valueOf(this.val$id));
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$100(this.this$0).remove(Integer.valueOf(this.val$id));
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$500(this.this$0).remove(Integer.valueOf(this.val$id));
        if (com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$300(this.this$0).add(Integer.valueOf(this.val$id))) {
            v0_8 = 0;
        } else {
            v0_8 = 1;
        }
        if (v0_8 == 0) {
            String v3_2;
            com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1300(this.this$0, this.val$id);
            if (p4 == 0) {
                if (p5 == 0) {
                    v3_2 = "unknown error";
                } else {
                    v3_2 = new StringBuilder("HTTP ").append(p5.code()).toString();
                }
            } else {
                v3_2 = String.valueOf(p4);
            }
            com.yunke.yunxiaozhi.common.XzLog.e("TTS桥", new StringBuilder("WebSocket 连接失败 id=").append(this.val$id).append(" url=").append(this.val$safeUrl).append(" detail=").append(v3_2).toString());
            com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1400(this.this$0, this.val$id, 4401, new StringBuilder("connect failed: ").append(v3_2).toString());
            return;
        } else {
            com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1500(this.this$0, this.val$id);
            return;
        }
    }

    public void onMessage(okhttp3.WebSocket p9, String p10)
    {
        if (!com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$200(this.this$0)) {
            com.yunke.yunxiaozhi.common.XzLog.i("TTS桥", new StringBuilder("WebSocket 收到文本帧 id=").append(this.val$id).append(" ").append(com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$700(p10)).toString());
            com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$600(this.this$0, this.val$id, "message", p10, 0, 0, 0);
            return;
        } else {
            return;
        }
    }

    public void onMessage(okhttp3.WebSocket p4, okio.ByteString p5)
    {
        if ((!com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$200(this.this$0)) && ((p5 != 0) && (p5.size() != 0))) {
            com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$800(this.this$0);
            if (!com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$200(this.this$0)) {
                com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge$1$$ExternalSyntheticLambda0 v0_5 = ((java.io.ByteArrayOutputStream) com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$900(this.this$0).get(Integer.valueOf(this.val$id)));
                if (v0_5 == null) {
                    v0_5 = new java.io.ByteArrayOutputStream();
                    com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$900(this.this$0).put(Integer.valueOf(this.val$id), v0_5);
                }
                int v5_1 = p5.toByteArray();
                v0_5.write(v5_1, 0, v5_1.length);
                if (com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1000(this.this$0).add(Integer.valueOf(this.val$id))) {
                    com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$1100(this.this$0).postDelayed(new com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge$1$$ExternalSyntheticLambda0(this, this.val$id), 100);
                }
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public void onOpen(okhttp3.WebSocket p10, okhttp3.Response p11)
    {
        com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$000(this.this$0);
        try {
            com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$100(this.this$0).remove(Integer.valueOf(this.val$id));
        } catch (String v10_2) {
            throw v10_2;
        }
        if (!com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$200(this.this$0)) {
            if (!com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$300(this.this$0).contains(Integer.valueOf(this.val$id))) {
                int v1_6;
                com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$400(this.this$0).put(Integer.valueOf(this.val$id), p10);
                String v0_11 = ((java.util.List) com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$500(this.this$0).remove(Integer.valueOf(this.val$id)));
                if (v0_11 != null) {
                    v1_6 = v0_11.size();
                } else {
                    v1_6 = 0;
                }
                com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge.access$600(this.this$0, this.val$id, "open", 0, 0, 0, 0);
                if (v0_11 != null) {
                    String v0_13 = v0_11.iterator();
                    while (v0_13.hasNext()) {
                        p10.send(((String) v0_13.next()));
                    }
                }
                com.yunke.yunxiaozhi.common.XzLog.i("TTS桥", new StringBuilder("WebSocket 已连接 id=").append(this.val$id).append(" url=").append(this.val$safeUrl).append(" 补发帧数=").append(v1_6).toString());
                return;
            } else {
            }
        }
        p10.close(1000, "client closed");
        return;
    }
}
