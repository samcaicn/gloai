package com.yunke.helper.ui;
public final class MessageReplyTestActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding a;
    private final java.util.List b;
    private com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter c;
    private final java.util.List d;

    static MessageReplyTestActivity()
    {
        return;
    }

    public MessageReplyTestActivity()
    {
        this.b = new java.util.ArrayList();
        this.d = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.MessageReplyTestActivity$MessageType[] {new com.yunke.helper.ui.MessageReplyTestActivity$MessageType("1", "文本消息"), new com.yunke.helper.ui.MessageReplyTestActivity$MessageType("3", "图片"), new com.yunke.helper.ui.MessageReplyTestActivity$MessageType("43", "视频"), new com.yunke.helper.ui.MessageReplyTestActivity$MessageType("49", "文件"), new com.yunke.helper.ui.MessageReplyTestActivity$MessageType("34", "语音")}));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.MessageReplyTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.MessageReplyTestActivity.a0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.MessageReplyTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.MessageReplyTestActivity.Z(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.MessageReplyTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.MessageReplyTestActivity.Y(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter M(com.yunke.helper.ui.MessageReplyTestActivity p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.List N(com.yunke.helper.ui.MessageReplyTestActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void O(com.yunke.helper.ui.MessageReplyTestActivity p0, int p1)
    {
        p0.b0(p1);
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.MessageReplyTestActivity p0)
    {
        p0.c0();
        return;
    }

    private final void Q()
    {
        android.widget.Toast v0_0 = this.a;
        String v2_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.Toast v0_8 = kotlin.text.StringsKt.trim(v0_0.etMsgContent.getText().toString()).toString();
        int v3_0 = this.a;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        int v3_5 = kotlin.text.StringsKt.trim(v3_0.etDelaySeconds.getText().toString()).toString();
        com.yunke.helper.ui.MessageReplyTestActivity$MessageType v4_0 = this.a;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        com.yunke.helper.ui.MessageReplyTestActivity$MessageType v4_2 = v4_0.spinnerMsgType.getSelectedItemPosition();
        if (v0_8.length() != 0) {
            if (v3_5.length() != 0) {
                int v3_7;
                com.yunke.helper.ui.MessageReplyTestActivity$MessageType v4_4 = ((com.yunke.helper.ui.MessageReplyTestActivity$MessageType) this.d.get(v4_2));
                String v7 = v4_4.f();
                String v8 = v4_4.e();
                int v3_6 = kotlin.text.StringsKt.toIntOrNull(v3_5);
                if (v3_6 == 0) {
                    v3_7 = 1;
                } else {
                    v3_7 = v3_6.intValue();
                }
                this.b.add(new com.yunke.helper.ui.MessageReplyTestActivity$MessageItem(v7, v8, v0_8, v3_7));
                android.widget.Toast v0_11 = this.c;
                if (v0_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("messageAdapter");
                    v0_11 = 0;
                }
                v0_11.notifyItemInserted((this.b.size() - 1));
                android.widget.Toast v0_13 = this.a;
                if (v0_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_13 = 0;
                }
                v0_13.rvMessages.scrollToPosition((this.b.size() - 1));
                android.widget.Toast v0_16 = this.a;
                if (v0_16 != null) {
                    v2_0 = v0_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_0.etMsgContent.getText().clear();
                this.c0();
                android.widget.Toast v0_19 = v4_4.e();
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("已添加");
                v1_2.append(v0_19);
                android.widget.Toast.makeText(this, v1_2.toString(), 0).show();
                return;
            } else {
                android.widget.Toast.makeText(this, "请输入延迟时间", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(this, "请输入消息内容", 0).show();
            return;
        }
    }

    private final java.util.Map R()
    {
        java.util.Map v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        java.util.Map v1_10 = kotlin.text.StringsKt.trim(v1_0.etThirdUserId.getText().toString()).toString();
        String v4_0 = this.a;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        String v4_5 = kotlin.text.StringsKt.trim(v4_0.etThirdUserNickname.getText().toString()).toString();
        String v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        String v5_5 = kotlin.text.StringsKt.trim(v5_0.etThirdFriendId.getText().toString()).toString();
        String v6_0 = this.a;
        if (v6_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        String v2_5 = kotlin.text.StringsKt.trim(v6_0.etThirdFriendNickname.getText().toString()).toString();
        String v6_1 = this.T();
        long v7_1 = kotlin.random.Random.Default.nextLong(1000000, 9999999);
        String v9_0 = this.b;
        String v10_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_0, 10));
        String v9_1 = v9_0.iterator();
        while (v9_1.hasNext()) {
            kotlin.Pair v11_1 = ((com.yunke.helper.ui.MessageReplyTestActivity$MessageItem) v9_1.next());
            v10_2.add(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("answer_type", Integer.valueOf(Integer.parseInt(v11_1.i()))), kotlin.TuplesKt.to("answer", v11_1.g()), kotlin.TuplesKt.to("delay_seconds", Integer.valueOf(v11_1.h()))})));
        }
        String v9_4 = new com.google.gson.Gson().toJson(v10_2);
        kotlin.Pair v11_10 = kotlin.TuplesKt.to("thirdUserId", v1_10);
        kotlin.TuplesKt.to("PushType", "message_reply_wechat");
        kotlin.TuplesKt.to("thirdFriendNickName", v2_5);
        kotlin.TuplesKt.to("msgId", v6_1);
        kotlin.TuplesKt.to("thirdUserNickName", v4_5);
        kotlin.TuplesKt.to("logId", Long.valueOf(v7_1));
        kotlin.TuplesKt.to("replyer", "YXZ");
        kotlin.TuplesKt.to("id", 0);
        kotlin.TuplesKt.to("text", v9_4);
        kotlin.TuplesKt.to("batchId", 0);
        kotlin.TuplesKt.to("status", 0);
        return kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v11_10, kotlin.TuplesKt.to("thirdFriendId", v5_5)}));
    }

    private final String S(String p3)
    {
        try {
            String v0_1 = new com.google.gson.Gson();
            String v0_3 = v0_1.newBuilder().setPrettyPrinting().create().toJson(v0_1.fromJson(p3, Object));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "{\n            val gson =…son(jsonObject)\n        }");
            return v0_3;
        } catch (Exception) {
            return p3;
        }
    }

    private final String T()
    {
        String v0_1 = new StringBuilder();
        String v1_0 = 0;
        while (v1_0 < 40) {
            v0_1.append(kotlin.text.StringsKt.random("0123456789ABCDEF", kotlin.random.Random.Default));
            v1_0++;
        }
        String v0_2 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "StringBuilder().apply(builderAction).toString()");
        return v0_2;
    }

    private final void U()
    {
        this.c = new com.yunke.helper.ui.MessageReplyTestActivity$MessageAdapter(this, this.b, new com.yunke.helper.ui.MessageReplyTestActivity$initRecyclerView$1(this));
        androidx.recyclerview.widget.RecyclerView v0_1 = this.a;
        String v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.rvMessages;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        String v2_2 = this.c;
        if (v2_2 != null) {
            v1_1 = v2_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("messageAdapter");
        }
        v0_2.setAdapter(v1_1);
        return;
    }

    private final void V()
    {
        android.widget.Spinner v0_0 = this.d;
        com.yunke.helper.ui.MessageReplyTestActivity$initSpinner$1 v1_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_0, 10));
        android.widget.Spinner v0_5 = v0_0.iterator();
        while (v0_5.hasNext()) {
            v1_6.add(((com.yunke.helper.ui.MessageReplyTestActivity$MessageType) v0_5.next()).e());
        }
        android.widget.Spinner v0_2 = new android.widget.ArrayAdapter(this, 17367048, v1_6);
        v0_2.setDropDownViewResource(17367049);
        com.yunke.helper.ui.MessageReplyTestActivity$initSpinner$1 v1_2 = this.a;
        com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding v2_1 = 0;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v1_2.spinnerMsgType.setAdapter(v0_2);
        android.widget.Spinner v0_3 = this.a;
        if (v0_3 != null) {
            v2_1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_1.spinnerMsgType.setOnItemSelectedListener(new com.yunke.helper.ui.MessageReplyTestActivity$initSpinner$1(this));
        return;
    }

    private final void W()
    {
        android.widget.Toast v0_0 = this.a;
        String v2_3 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.Toast v0_11 = kotlin.text.StringsKt.trim(v0_0.etThirdUserId.getText().toString()).toString();
        String v4_1 = this.a;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        String v4_6 = kotlin.text.StringsKt.trim(v4_1.etThirdUserNickname.getText().toString()).toString();
        android.app.Application v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        android.app.Application v5_5 = kotlin.text.StringsKt.trim(v5_0.etThirdFriendId.getText().toString()).toString();
        String v6_0 = this.a;
        if (v6_0 != null) {
            v2_3 = v6_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String vtmp16 = kotlin.text.StringsKt.trim(v2_3.etThirdFriendNickname.getText().toString()).toString();
        if ((v0_11.length() != 0) && ((v4_6.length() != 0) && ((v5_5.length() != 0) && (vtmp16.length() != 0)))) {
            if (!this.b.isEmpty()) {
                try {
                    String v6_1 = new com.google.gson.Gson().toJson(this.R());
                    android.widget.Toast v0_21 = new StringBuilder();
                    v0_21.append("发送消息JSON: ");
                    v0_21.append(v6_1);
                    com.yunke.util.j.a("MessageReplyTest", v0_21.toString());
                    android.app.Application v5_6 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "mContext");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "jsonString");
                    com.yunke.helper.autoTask.MessageReplyUtil.h(com.yunke.helper.autoTask.MessageReplyUtil.a, v5_6, v6_1, "message_reply_wechat", 0, 8, 0);
                    android.widget.Toast.makeText(this, "消息已发送!", 0).show();
                    return;
                } catch (android.widget.Toast v0_1) {
                    String v2_0 = v0_1.getMessage();
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("发送消息失败: ");
                    v3_1.append(v2_0);
                    com.yunke.util.j.c("MessageReplyTest", v3_1.toString());
                    android.widget.Toast v0_3 = v0_1.getMessage();
                    int v1_2 = new StringBuilder();
                    v1_2.append("发送失败: ");
                    v1_2.append(v0_3);
                    android.widget.Toast.makeText(this, v1_2.toString(), 1).show();
                    return;
                }
            } else {
                android.widget.Toast.makeText(this, "请至少添加一条消息", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(this, "请填写完整的基础信息", 0).show();
            return;
        }
    }

    private final void X()
    {
        android.widget.Button v0_0 = this.a;
        com.yunke.helper.ui.f5 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.btnAddMessage.setOnClickListener(new com.yunke.helper.ui.d5(this));
        android.widget.Button v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.btnClearMessages.setOnClickListener(new com.yunke.helper.ui.e5(this));
        android.widget.Button v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btnSend.setOnClickListener(new com.yunke.helper.ui.f5(this));
        return;
    }

    private static final void Y(com.yunke.helper.ui.MessageReplyTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.Q();
        return;
    }

    private static final void Z(com.yunke.helper.ui.MessageReplyTestActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.b.clear();
        String v2_3 = p1.c;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("messageAdapter");
            v2_3 = 0;
        }
        v2_3.notifyDataSetChanged();
        android.widget.Toast.makeText(p1.c0(), "已清空消息列表", 0).show();
        return;
    }

    private static final void a0(com.yunke.helper.ui.MessageReplyTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.W();
        return;
    }

    private final void b0(int p3)
    {
        String v3_2;
        String v3_9 = ((com.yunke.helper.ui.MessageReplyTestActivity$MessageType) this.d.get(p3)).f();
        String v0_9 = v3_9.hashCode();
        if (v0_9 == 49) {
            if (v3_9.equals("1")) {
                v3_2 = "请输入文本消息内容";
            } else {
                v3_2 = "请输入内容";
            }
        } else {
            if (v0_9 == 51) {
                if (v3_9.equals("3")) {
                    v3_2 = "请输入图片链接地址\n例如: http://example.com/image.png";
                }
            } else {
                if (v0_9 == 1633) {
                    if (v3_9.equals("34")) {
                        v3_2 = "请输入语音链接地址\n例如: http://test-image.gongzuolaile.com/M0yLtHeTMz/20260127/ml5fge11-voice_1769478055317.mp3";
                    }
                } else {
                    if (v0_9 == 1663) {
                        if (v3_9.equals("43")) {
                            v3_2 = "请输入视频链接地址\n例如: http://example.com/video.mp4";
                        }
                    } else {
                        if ((v0_9 == 1669) && (v3_9.equals("49"))) {
                            v3_2 = "请输入文件链接地址\n例如: http://example.com/file.pdf";
                        }
                    }
                }
            }
        }
        String v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.etMsgContent.setHint(v3_2);
        return;
    }

    private final void c0()
    {
        android.widget.TextView v1_0 = 0;
        if (!this.b.isEmpty()) {
            String v0_1 = new com.google.gson.Gson().toJson(this.R());
            com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding v3_0 = this.a;
            if (v3_0 != null) {
                v1_0 = v3_0;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.TextView v1_1 = v1_0.tvJsonPreview;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "jsonString");
            v1_1.setText(this.S(v0_1));
            return;
        } else {
            String v0_4 = this.a;
            if (v0_4 != null) {
                v1_0 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.tvJsonPreview.setText("暂无数据");
            return;
        }
    }

    protected void initView()
    {
        this.setTitle("消息回复测试");
        this.V();
        this.U();
        this.X();
        this.c0();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityMessageReplyTestBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
