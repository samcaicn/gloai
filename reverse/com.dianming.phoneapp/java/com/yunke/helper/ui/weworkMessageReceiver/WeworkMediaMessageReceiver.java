package com.yunke.helper.ui.weworkMessageReceiver;
public final class WeworkMediaMessageReceiver extends android.content.BroadcastReceiver {
    public static final com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageReceiver$Companion a = None;
    public static final int b = 0;
    private static final String c = "WeworkMediaMessageReceiver";
    private static final String d = "com.android.link.wework.mediaMessage";
    private static final int e = 0;
    private static final int f = 1;
    private static final int g = 255;
    private static final kotlinx.coroutines.CoroutineScope h;

    static WeworkMediaMessageReceiver()
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageReceiver.a = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageReceiver$Companion(0);
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageReceiver.h = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO().plus(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0)));
        return;
    }

    public WeworkMediaMessageReceiver()
    {
        return;
    }

    private final void a(android.content.Intent p8)
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo v8_1 = this.e(p8);
        this.c(v8_1);
        if (this.d(v8_1)) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageReceiver.h, 0, 0, new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageReceiver$analyzeMediaMessage$1(v8_1, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    private final String b(long p4)
    {
        try {
            String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date(p4));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "{\n            val sdf = …ate(timestamp))\n        }");
            return v0_2;
        } catch (Exception) {
            return String.valueOf(p4);
        }
    }

    private final void c(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p41)
    {
        String v1_22 = p41.k0();
        long v2_22 = p41.m0();
        String v3_1 = this.b(p41.l0());
        String v4 = p41.Z();
        String v5 = p41.b0();
        int v6 = p41.d0();
        String v7 = p41.e0();
        boolean v8 = p41.O();
        String v9 = p41.a0();
        String v10 = p41.K();
        String v11 = p41.L();
        int v12 = p41.M();
        String v13 = p41.h0();
        boolean v16 = p41.o0();
        String v17 = p41.X();
        String v18 = p41.Y();
        String v19 = p41.S();
        String v20 = p41.g0();
        long v21 = p41.c0();
        long v23 = p41.i0();
        long v25 = p41.j0();
        StringBuilder v14_5 = this.b(p41.j0());
        String v15_4 = p41.N();
        String v27 = p41.f0();
        String v28 = p41.n0();
        boolean v29 = p41.r0();
        String v31 = p41.U();
        int v30_1 = p41.T().length();
        String v32 = p41.W();
        int v33 = p41.V();
        boolean v34 = p41.p0();
        String v35 = p41.R();
        String v0_15 = p41.Q();
        String v36 = v14_5;
        String v37 = v15_4;
        long v38 = p41.P();
        StringBuilder v14_8 = new StringBuilder();
        v14_8.append("\n        ===== 企业微信媒体消息 =====\n        source=");
        v14_8.append(v1_22);
        v14_8.append(", userIndex=");
        v14_8.append(v2_22);
        v14_8.append(", 广播时刻=");
        v14_8.append(v3_1);
        v14_8.append("\n        mediaCategory=");
        v14_8.append(v4);
        v14_8.append(", messageCategory=");
        v14_8.append(v5);
        v14_8.append(", messageType=");
        v14_8.append(v6);
        v14_8.append("(");
        v14_8.append(v7);
        v14_8.append(")\n        downloadSuccess=");
        v14_8.append(v8);
        v14_8.append(", mediaFailReason=");
        v14_8.append(v9);
        v14_8.append("\n        conversationId=");
        v14_8.append(v10);
        v14_8.append(", conversationName=");
        v14_8.append(v11);
        v14_8.append(", conversationType=");
        v14_8.append(v12);
        v14_8.append("\n        senderId=");
        v14_8.append(v13);
        v14_8.append(", groupSenderName=");
        v14_8.append(v19);
        v14_8.append(", isAtMe=");
        v14_8.append(v16);
        v14_8.append(", istoSend=");
        v14_8.append(v17);
        v14_8.append("\n        localId=");
        v14_8.append(v18);
        v14_8.append(", remoteId=");
        v14_8.append(v20);
        v14_8.append("\n        messageTime=");
        v14_8.append(v21);
        v14_8.append(", sequence=");
        v14_8.append(v23);
        v14_8.append(" → sortKey=");
        v14_8.append(v25);
        v14_8.append("(");
        v14_8.append(v36);
        v14_8.append("), dedupKey=");
        v14_8.append(v37);
        v14_8.append("\n        pureMessageContent=");
        v14_8.append(v27);
        v14_8.append("\n        voiceText=");
        v14_8.append(v28);
        v14_8.append("\n        image: isHdImage=");
        v14_8.append(v29);
        v14_8.append(", imagePath=");
        v14_8.append(v31);
        v14_8.append(", imageDataLen=");
        v14_8.append(v30_1);
        v14_8.append(", imageType=");
        v14_8.append(v32);
        v14_8.append(", imageSize=");
        v14_8.append(v33);
        v14_8.append("\n        file: isFileDownloaded=");
        v14_8.append(v34);
        v14_8.append(", filePath=");
        v14_8.append(v35);
        v14_8.append(", fileName=");
        v14_8.append(v0_15);
        v14_8.append(", fileLocalSize=");
        v14_8.append(v38);
        v14_8.append("\n        ");
        com.yunke.util.j.c("WeworkMediaMessageReceiver", kotlin.text.StringsKt.trimIndent(v14_8.toString()));
        return;
    }

    private final boolean d(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p8)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(p8.k0(), "media")) {
            if (p8.m0() == 0) {
                if (p8.M() != -1) {
                    if ((p8.q0()) || ((p8.K().length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(p8.K(), p8.h0())))) {
                        if (p8.O()) {
                            return 1;
                        } else {
                            String v0_9 = p8.a0();
                            String v8_4 = p8.N();
                            String v4_5 = new StringBuilder();
                            v4_5.append("过滤丢弃: 下载/转写失败(reason=");
                            v4_5.append(v0_9);
                            v4_5.append("), dedupKey=");
                            v4_5.append(v8_4);
                            com.yunke.util.j.c("WeworkMediaMessageReceiver", v4_5.toString());
                            return 0;
                        }
                    } else {
                        String v0_11 = p8.K();
                        String v4_6 = p8.h0();
                        String v8_6 = p8.N();
                        StringBuilder v5_3 = new StringBuilder();
                        v5_3.append("过滤丢弃: 单聊自发/异常(conversationId=");
                        v5_3.append(v0_11);
                        v5_3.append(" != senderId=");
                        v5_3.append(v4_6);
                        v5_3.append("), dedupKey=");
                        v5_3.append(v8_6);
                        com.yunke.util.j.c("WeworkMediaMessageReceiver", v5_3.toString());
                        return 0;
                    }
                } else {
                    String v8_8 = p8.N();
                    String v0_14 = new StringBuilder();
                    v0_14.append("过滤丢弃: 未知会话类型(conversationType=-1), dedupKey=");
                    v0_14.append(v8_8);
                    com.yunke.util.j.c("WeworkMediaMessageReceiver", v0_14.toString());
                    return 0;
                }
            } else {
                String v0_15 = p8.m0();
                String v8_10 = p8.N();
                String v1_4 = new StringBuilder();
                v1_4.append("过滤丢弃: 非主账号 userIndex=");
                v1_4.append(v0_15);
                v1_4.append(", dedupKey=");
                v1_4.append(v8_10);
                com.yunke.util.j.c("WeworkMediaMessageReceiver", v1_4.toString());
                return 0;
            }
        } else {
            String v0_17 = p8.k0();
            String v8_1 = p8.N();
            String v4_1 = new StringBuilder();
            v4_1.append("过滤丢弃: source!=media(");
            v4_1.append(v0_17);
            v4_1.append("), dedupKey=");
            v4_1.append(v8_1);
            com.yunke.util.j.c("WeworkMediaMessageReceiver", v4_1.toString());
            return 0;
        }
    }

    private final com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo e(android.content.Intent p49)
    {
        String v4;
        String v1_15 = p49.getStringExtra("source");
        if (v1_15 != null) {
            v4 = v1_15;
        } else {
            v4 = "";
        }
        int v7_0 = p49.getLongExtra("timestamp", 0);
        String v1_13 = p49.getIntExtra("userIndex", 0);
        String v9_1 = p49.getBooleanExtra("downloadSuccess", 0);
        String v10_2 = p49.getStringExtra("mediaCategory");
        if (v10_2 == null) {
            v10_2 = "";
        }
        int v11_2 = p49.getStringExtra("messageCategory");
        if (v11_2 == 0) {
            v11_2 = "";
        }
        String v12_2 = p49.getIntExtra("messageType", -1);
        String v14_2 = p49.getStringExtra("messageTypeDesc");
        if (v14_2 == null) {
            v14_2 = "";
        }
        int v15_2 = p49.getStringExtra("conversationId");
        if (v15_2 == 0) {
            v15_2 = "";
        }
        long v5_2 = p49.getStringExtra("conversationName");
        if (v5_2 == 0) {
            v5_2 = "";
        }
        int v6_1 = p49.getIntExtra("conversationType", -1);
        String v13_3 = p49.getStringExtra("senderId");
        if (v13_3 == null) {
            v13_3 = "";
        }
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo v3_8 = p49.getStringExtra("groupSenderName");
        if (v3_8 == null) {
            v3_8 = "";
        }
        String v19_1 = v1_13;
        String v1_17 = p49.getBooleanExtra("isAtMe", 0);
        long v2_13 = p49.getStringExtra("localId");
        if (v2_13 == 0) {
            v2_13 = "";
        }
        String v22;
        long v21_1 = v1_17;
        String v1_19 = p49.getStringExtra("remoteId");
        if (v1_19 != null) {
            v22 = v1_19;
        } else {
            v22 = "";
        }
        String v24 = v2_13;
        long v23_1 = v3_8;
        String v25_1 = p49.getLongExtra("messageTime", 0);
        String v27_1 = p49.getLongExtra("sequence", 0);
        String v1_24 = p49.getStringExtra("pureMessageContent");
        if (v1_24 == null) {
            v1_24 = "";
        }
        long v2_16 = p49.getStringExtra("mediaFailReason");
        if (v2_16 == 0) {
            v2_16 = "";
        }
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo v3_0 = p49.getStringExtra("imagePath");
        if (v3_0 == null) {
            v3_0 = "";
        }
        String v30_0;
        boolean v29_0 = v1_24;
        String v1_2 = p49.getStringExtra("imageData");
        if (v1_2 != null) {
            v30_0 = v1_2;
        } else {
            v30_0 = "";
        }
        int v31_0 = v2_16;
        String v1_4 = p49.getBooleanExtra("isHdImage", 0);
        long v2_2 = p49.getStringExtra("imageType");
        if (v2_2 == 0) {
            v2_2 = "";
        }
        String v32_0 = v1_4;
        String v33_0 = v2_2;
        String v1_7 = p49.getIntExtra("imageSize", 0);
        long v2_5 = p49.getStringExtra("filePath");
        if (v2_5 == 0) {
            v2_5 = "";
        }
        String v35;
        long v34_0 = v1_7;
        String v1_9 = p49.getStringExtra("fileName");
        if (v1_9 != null) {
            v35 = v1_9;
        } else {
            v35 = "";
        }
        String v37_0 = v2_5;
        String v36_0 = v3_0;
        String v16_0 = p49.getLongExtra("fileLocalSize", 0);
        String v1_12 = p49.getBooleanExtra("isFileDownloaded", 0);
        String v0_1 = p49.getStringExtra("voiceText");
        if (v0_1 == null) {
            v0_1 = "";
        }
        long v2_8;
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo v3_3 = v25_1 cmp 0;
        if ((v3_3 <= null) || (v25_1 >= 1000000000000)) {
            if (v3_3 <= null) {
                v2_8 = v7_0;
            } else {
                v2_8 = v25_1;
            }
        } else {
            v2_8 = (((long) 1000) * v25_1);
        }
        String v20_1;
        String v40;
        String v49_1 = v0_1;
        if (v22.length() != 0) {
            v20_1 = v1_12;
            v40 = v22;
        } else {
            String v0_3 = new StringBuilder();
            v0_3.append(v2_8);
            v20_1 = v1_12;
            v0_3.append("_");
            v0_3.append(v15_2);
            v40 = v0_3.toString();
        }
        int v41;
        if (v6_1 != 1) {
            v41 = 0;
        } else {
            v41 = 1;
        }
        String v0_6;
        if (v21_1 == 0) {
            v0_6 = "0";
        } else {
            v0_6 = "1";
        }
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo(v4, v7_0, v19_1, v9_1, v10_2, v11_2, v12_2, v14_2, v15_2, v5_2, v6_1, v13_3, v23_1, v21_1, v24, v22, v25_1, v27_1, v29_0, v31_0, v36_0, v30_0, v32_0, v33_0, v34_0, v37_0, v35, v16_0, v20_1, v49_1, v2_8, v40, v41, v0_6);
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        if (p4 != null) {
            boolean v0_4 = p4.getAction();
            if (v0_4) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "com.android.link.wework.mediaMessage")) {
                    com.yunke.util.j.c("WeworkMediaMessageReceiver", "----onReceive----WeworkMediaMessageReceiver 收到媒体消息广播");
                    if (com.yunke.helper.autoTask.AiGetAppSettingUtil.a.B()) {
                        this.a(p4);
                        return;
                    } else {
                        com.yunke.util.j.c("WeworkMediaMessageReceiver", "---当前没有开启托管或快速收发，不去处理---");
                        return;
                    }
                } else {
                }
            } else {
            }
        }
        return;
    }
}
