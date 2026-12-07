package com.yunke.helper.ui.weworkMessageReceiver;
public final class WeWorkNewMessageReceiver extends android.content.BroadcastReceiver {
    public static final com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$Companion b = None;
    public static final int c = 0;
    private static final int d = 0;
    private static final int e = 2;
    private static final String f = "单聊";
    private static final String g = "群聊";
    private static final int h = 0;
    private static final int i = 1;
    private static final int j = 255;
    private static final int k = 254;
    private final String a;

    static WeWorkNewMessageReceiver()
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver.b = new com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$Companion(0);
        return;
    }

    public WeWorkNewMessageReceiver()
    {
        this.a = "WeWorkNewMessageReceiver";
        return;
    }

    private final void a(android.os.Bundle p5, int p6)
    {
        String v1 = this.a;
        String v0_2 = com.yunke.helper.ui.wxMessageReceiver.NewMessageReceiver.a(p5).size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("企业微信消息 - ContentValues条目数: ");
        v2_1.append(v0_2);
        com.yunke.util.j.c(v1, v2_1.toString());
        com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo v5_1 = this.e(p5, p6);
        if (v5_1 != null) {
            this.c(v5_1);
            this.d(v5_1);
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

    private final void c(com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo p17)
    {
        String v1 = this.a;
        String v2 = p17.v();
        String v3 = p17.G();
        int v4 = p17.C();
        String v5 = p17.u();
        String v6_1 = this.b(p17.I());
        String v7 = p17.x();
        int v8 = p17.y();
        String v9 = p17.D();
        boolean v10 = p17.K();
        String v11 = p17.A();
        String v12 = p17.B();
        String v13 = p17.F();
        String v14 = p17.w();
        StringBuilder v15_1 = new StringBuilder();
        v15_1.append("\n        企业微信消息详情:\n        会话ID: ");
        v15_1.append(v2);
        v15_1.append("\n        发送者: ");
        v15_1.append(v3);
        v15_1.append("  \n        消息类型: ");
        v15_1.append(v4);
        v15_1.append("\n        内容: ");
        v15_1.append(v5);
        v15_1.append("\n        时间: ");
        v15_1.append(v6_1);
        v15_1.append("\n        会话类型: ");
        v15_1.append(v7);
        v15_1.append("\n        顶层conversationType: ");
        v15_1.append(v8);
        v15_1.append("\n        消息描述: ");
        v15_1.append(v9);
        v15_1.append("\n        是否被@: ");
        v15_1.append(v10);
        v15_1.append("\n        detail2: ");
        v15_1.append(v11);
        v15_1.append("\n        群聊发送人名称: ");
        v15_1.append(v12);
        v15_1.append("\n        群聊纯正文: ");
        v15_1.append(v13);
        v15_1.append("\n        会话名: ");
        v15_1.append(v14);
        v15_1.append("\n    ");
        com.yunke.util.j.c(v1, kotlin.text.StringsKt.trimIndent(v15_1.toString()));
        return;
    }

    private final void d(com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo p6)
    {
        String v0 = this.a;
        String v1_2 = p6.x();
        String v2 = p6.E();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("消息需处理: ");
        v3_1.append(v1_2);
        v3_1.append(", 内容: ");
        v3_1.append(v2);
        com.yunke.util.j.c(v0, v3_1.toString());
        this.g(p6);
        return;
    }

    private final com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo e(android.os.Bundle p30, int p31)
    {
        String v2_11 = p30.getString("conversationId");
        if (v2_11 == null) {
            v2_11 = "";
        }
        String v4_0 = p30.getString("senderId");
        if (v4_0 == null) {
            v4_0 = "";
        }
        int v5_1 = p30.getString("content");
        if (v5_1 == 0) {
            v5_1 = "";
        }
        long v6_6 = p30.getInt("messageType", -1);
        if ((v2_11.length() != 0) && ((v4_0.length() != 0) && (v5_1.length() != 0))) {
            long v12_1 = p30.getLong("timestamp", 0);
            String v7_6 = p30.getString("conversationTypeDesc");
            if (v7_6 == null) {
                v7_6 = "";
            }
            String v14_2 = p30.getString("messageTypeDesc");
            if (v14_2 == null) {
                v14_2 = "";
            }
            boolean v11 = p30.getBoolean("isAtMe", 0);
            String v15_2 = p30.getString("detail2");
            if (v15_2 == null) {
                v15_2 = "";
            }
            String v8_8 = p30.getString("groupSenderName");
            if (v8_8 == null) {
                v8_8 = "";
            }
            String v20;
            String v10_4 = p30.getString("pureMessageContent");
            if (v10_4 != null) {
                v20 = "";
            } else {
                v10_4 = "";
                v20 = "";
            }
            String v3_10 = p30.getString("conversationName");
            if (v3_10 != null) {
                v20 = v3_10;
            }
            if ((v6_6 < 0) || (v6_6 >= 3)) {
                int v22 = 0;
            } else {
                v22 = 1;
            }
            long v24_1;
            int v17_0;
            String v8_0;
            int v16;
            int v9_0;
            int v23 = v6_6;
            if (p31 == -2) {
                v24_1 = v8_8;
                v8_0 = 0;
                v9_0 = 0;
                v16 = kotlin.text.StringsKt.contains$default(v7_6, "群聊", 0, 2, 0);
                v17_0 = kotlin.text.StringsKt.contains$default(v7_6, "单聊", 0, 2, 0);
            } else {
                String v21_2;
                if (p31 != 0) {
                    v21_2 = 0;
                } else {
                    v21_2 = 1;
                }
                long v24_0;
                if (p31 != 1) {
                    v24_0 = 0;
                } else {
                    v24_0 = 1;
                }
                v17_0 = v21_2;
                v16 = v24_0;
                v9_0 = 0;
                v24_1 = v8_8;
                v8_0 = 0;
            }
            if ((!kotlin.text.StringsKt.contains$default(v5_1, "@所有人", v9_0, 2, v8_0)) && (!kotlin.text.StringsKt.contains$default(v15_2, "@所有人", v9_0, 2, v8_0))) {
                String v21_0 = v9_0;
            } else {
                v21_0 = 1;
            }
            String v8_3;
            String v3_2 = kotlin.jvm.internal.Intrinsics.areEqual(v2_11, v4_0);
            long v25_1 = p30.getLong("messageTime", 0);
            com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo v1_1 = v25_1 cmp 0;
            if ((v1_1 <= null) || (v25_1 >= 1000000000000)) {
                if (v1_1 <= null) {
                    v8_3 = v12_1;
                } else {
                    v8_3 = v25_1;
                }
            } else {
                v25_1 *= ((long) 1000);
            }
            com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo v1_4 = new StringBuilder();
            v1_4.append(v8_3);
            v1_4.append("_");
            v1_4.append(v2_11);
            com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo v1_5 = v1_4.toString();
            if (v22 != 0) {
                if ((v17_0 == 0) || (v3_2 != null)) {
                    if ((v17_0 != 0) || (v16 != 0)) {
                        if ((v16 == 0) || (v10_4.length() <= 0)) {
                            String v18_1 = v5_1;
                        } else {
                            v18_1 = v10_4;
                        }
                        return new com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo(v2_11, v4_0, v5_1, v23, v12_1, v7_6, p31, v14_2, v11, v24_1, v10_4, v20, v15_2, v16, v21_0, v18_1, v8_3, v1_5);
                    } else {
                        com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo v1_8 = this.a;
                        String v2_1 = new StringBuilder();
                        v2_1.append("消息跳过: 未知会话类型: ");
                        v2_1.append(v7_6);
                        com.yunke.util.j.c(v1_8, v2_1.toString());
                    }
                } else {
                    com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo v1_9 = this.a;
                    String v2_4 = new StringBuilder();
                    v2_4.append("消息跳过: ");
                    v2_4.append(v7_6);
                    v2_4.append(", 原因: 消息发送者与会话ID不匹配");
                    com.yunke.util.j.c(v1_9, v2_4.toString());
                }
            } else {
                com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo v1_10 = this.a;
                String v2_7 = new StringBuilder();
                v2_7.append("消息跳过: ");
                v2_7.append(v7_6);
                v2_7.append(", 原因: 非文本消息，类型: ");
                v2_7.append(v14_2);
                com.yunke.util.j.c(v1_10, v2_7.toString());
            }
            return 0;
        } else {
            com.yunke.util.j.c(this.a, "消息字段不完整，跳过处理");
            return 0;
        }
    }

    private final void f(com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo p21)
    {
        if ((!kotlin.text.StringsKt.contains$default(p21.u(), "图片", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p21.u(), "视频", 0, 2, 0))) {
            return;
        } else {
            String v0_5;
            String v0_4 = kotlin.text.StringsKt.contains$default(p21.u(), "图片", 0, 2, 0);
            com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager v1_2 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
            v1_2.setType("1");
            if (v0_4 == null) {
                v0_5 = "快速获取:用户发送了一段视频";
            } else {
                v0_5 = "快速获取:用户发送了一张图";
            }
            v1_2.setContent(v0_5);
            String v0_6 = com.yunke.common.utils.e.L(p21.I());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "timestrap3Day(info.timestamp)");
            v1_2.setTime(v0_6);
            String v2_5 = p21.I();
            String v0_7 = p21.v();
            boolean v4_3 = new StringBuilder();
            v4_3.append(v2_5);
            v4_3.append("_");
            v4_3.append(v0_7);
            v1_2.setMessageId(v4_3.toString());
            v1_2.setRole("user");
            com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.h(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.a, p21.v(), v1_2, p21.L(), 0, 0, 24, 0);
            return;
        }
    }

    private final void g(com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo p20)
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager v0_1 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        String v1_0 = "1";
        v0_1.setType("1");
        v0_1.setContent(p20.E());
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v2_2 = com.yunke.common.utils.e.L(p20.H());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "timestrap3Day(info.sortKey)");
        v0_1.setTime(v2_2);
        v0_1.setMsgCreateTime(String.valueOf(p20.H()));
        if ((!p20.K()) || (p20.J())) {
            v1_0 = "0";
        }
        String v1_3;
        v0_1.setIstoSend(v1_0);
        if (!p20.L()) {
            v1_3 = "";
        } else {
            v1_3 = p20.G();
        }
        v0_1.setGroupMemberId(v1_3);
        v0_1.setGroupMemberNickName(p20.B());
        v0_1.setMessageId(p20.z());
        v0_1.setRole("user");
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.a.g(p20.v(), v0_1, p20.L(), p20.w(), p20.z());
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        com.yunke.util.j.c(this.a, "----onReceive----WeWorkNewMessageReceiver");
        if (p5 != null) {
            String v4_6 = p5.getBundleExtra("completeMessage");
            boolean v0_1 = p5.getIntExtra("userIndex", 0);
            String v5_1 = p5.getIntExtra("conversationType", -2);
            if (!v0_1) {
                String v4_1;
                if (v4_6 == null) {
                    v4_1 = 0;
                } else {
                    com.yunke.util.j.c(this.a, "企业微信消息 - completeMessage Bundle内容:");
                    if (com.yunke.helper.autoTask.AiGetAppSettingUtil.a.B()) {
                        this.a(v4_6, v5_1);
                        v4_1 = kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.util.j.c(this.a, "---当前没有开启托管或快速收发，不去处理---");
                        return;
                    }
                }
                if (v4_1 == null) {
                    com.yunke.util.j.c(this.a, "---消息对象为空---");
                }
            } else {
                String v4_4 = this.a;
                String v5_5 = new StringBuilder();
                v5_5.append("不是主企业微信账号(userIndex=");
                v5_5.append(v0_1);
                v5_5.append(")，丢弃消息");
                com.yunke.util.j.c(v4_4, v5_5.toString());
                return;
            }
        }
        return;
    }
}
