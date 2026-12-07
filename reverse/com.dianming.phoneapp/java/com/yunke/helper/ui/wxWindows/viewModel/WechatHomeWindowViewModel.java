package com.yunke.helper.ui.wxWindows.viewModel;
public final class WechatHomeWindowViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private boolean c;

    static WechatHomeWindowViewModel()
    {
        return;
    }

    public WechatHomeWindowViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    private final com.yunke.common.net.entity.WindowFunctionAllEntity A(com.yunke.common.net.entity.WindowFunctionEntity p16)
    {
        String v5;
        String v4 = p16.getName();
        com.yunke.common.net.entity.WindowFunctionAllEntity v0_2 = p16.getIcon();
        if (v0_2 != null) {
            v5 = v0_2;
        } else {
            v5 = "";
        }
        String v6;
        com.yunke.common.net.entity.WindowFunctionAllEntity v0_4 = p16.getJumpUrl();
        if (v0_4 != null) {
            v6 = v0_4;
        } else {
            v6 = "";
        }
        int v11 = p16.getDrawableId();
        Boolean v12 = p16.getNewIcon();
        int v10 = p16.getValue();
        int v1_0 = 1;
        if (p16.getValue() != 1) {
            v1_0 = 0;
        }
        int v7 = v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "name");
        return new com.yunke.common.net.entity.WindowFunctionAllEntity(0, 0, 0, v4, v5, v6, v7, 0, 0, v10, v11, v12, 391, 0);
    }

    private final String a(int p2)
    {
        if (p2 == 1) {
            return "key_new_window_chat_menu_douyin";
        } else {
            if (p2 == 2) {
                return "key_new_window_chat_menu_xhs";
            } else {
                if (p2 == 3) {
                    return "key_new_window_chat_menu_qiwei";
                } else {
                    return "key_new_window_chat_menu";
                }
            }
        }
    }

    private final com.yunke.common.net.entity.WindowFunctionAllEntity d(String p16, int p17, String p18)
    {
        com.yunke.common.net.entity.WindowFunctionAllEntity v1_0 = new com.yunke.common.net.entity.WindowFunctionAllEntity(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setName(p16);
        v1_0.setJumpUrl("");
        if (!android.text.TextUtils.isEmpty(p18)) {
            v1_0.setIcon(p18);
        } else {
            v1_0.setIcon("");
        }
        v1_0.setDrawableId(p17);
        v1_0.setNewIcon(Boolean.FALSE);
        v1_0.setStatus(1);
        return v1_0;
    }

    static synthetic com.yunke.common.net.entity.WindowFunctionAllEntity e(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        return p0.d(p1, p2, p3);
    }

    public static synthetic void g(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.f(p1, p2);
        return;
    }

    private final String j(int p2)
    {
        if (p2 != 3) {
            return "key_new_window_group_chat_menu";
        } else {
            return "key_new_window_group_chat_menu_qiwei";
        }
    }

    private final java.util.ArrayList q()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (!com.yunke.login.l0.A().x()) {
            if ((!com.yunke.common.utils.b0.m()) || (!com.yunke.common.utils.b0.b("toggle_words_art_library", 1))) {
                return v0_1;
            } else {
                v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "话术库", 2131231972, 0, 4, 0));
                return v0_1;
            }
            if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
                com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel v2_2 = this;
                com.yunke.common.net.entity.WindowFunctionAllEntity v1_11 = this.b("key_windown_chat_menu").iterator();
                while (v1_11.hasNext()) {
                    com.yunke.common.net.entity.WindowFunctionAllEntity v3_11 = ((com.yunke.common.net.entity.WindowFunctionEntity) v1_11.next());
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("群内好友", v3_11.getName())) {
                        int v4_6 = v3_11.getName();
                        if (v4_6 != 0) {
                            switch (v4_6.hashCode()) {
                                case 35251681:
                                    if (v4_6.equals("话术库")) {
                                        v2_2 = this;
                                        v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "话术库", 2131231972, 0, 4, 0));
                                    } else {
                                    }
                                case 724146794:
                                    if (v4_6.equals("客户资料")) {
                                        v2_2 = this;
                                        v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "客户资料", 2131231986, 0, 4, 0));
                                    } else {
                                    }
                                    break;
                                case 813947725:
                                    if (v4_6.equals("智能分析")) {
                                        if (android.text.TextUtils.isEmpty(this.c())) {
                                            v2_2 = this;
                                        } else {
                                            v2_2 = this;
                                            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "智能分析", 2131231465, 0, 4, 0));
                                        }
                                    } else {
                                    }
                                    break;
                                case 1115599027:
                                    if (v4_6.equals("辅助回复")) {
                                        if ((android.text.TextUtils.isEmpty(this.c())) || (!com.yunke.helper.assistreply.AssistReplyEnableChecker.a.d())) {
                                        } else {
                                            v2_2 = this;
                                            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "辅助回复", 2131232576, 0, 4, 0));
                                        }
                                    } else {
                                    }
                                    break;
                                case 1305063382:
                                    if (!v4_6.equals("自动打招呼")) {
                                    } else {
                                        if (!com.yunke.common.net.PrivateDomainAddress.a.q()) {
                                        } else {
                                            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(v2_2, "自动打招呼", 2131231973, 0, 4, 0));
                                        }
                                    }
                                    break;
                                default:
                            }
                            v2_2 = this;
                        }
                        v0_1.add(this.A(v3_11));
                    }
                }
            } else {
                v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "客户资料", 2131231986, 0, 4, 0));
                return v0_1;
            }
        } else {
            if (this.u()) {
                com.yunke.common.net.entity.WindowFunctionAllEntity v1_0 = com.yunke.common.net.PrivateDomainAddress.a;
                if ((!v1_0.b()) && (!v1_0.p())) {
                }
            }
        }
        return v0_1;
    }

    private final java.util.ArrayList r()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (!com.yunke.login.l0.A().x()) {
            if (com.yunke.common.utils.b0.b("toggle_group_add_friend", 1)) {
                v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "群内好友", 2131231978, 0, 4, 0));
            }
            if ((com.yunke.common.utils.b0.m()) && (com.yunke.common.utils.b0.b("toggle_words_art_library", 1))) {
                v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "话术库", 2131231972, 0, 4, 0));
            }
        } else {
            if (this.u()) {
                com.yunke.common.net.entity.WindowFunctionAllEntity v1_0 = com.yunke.common.net.PrivateDomainAddress.a;
                if ((!v1_0.p()) && (!v1_0.p())) {
                }
            }
            com.yunke.common.net.entity.WindowFunctionAllEntity v1_3 = new com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel$initGroupChattingData$addEntity$1(this, v0_1);
            v1_3.invoke("话术库", Integer.valueOf(2131231972));
            if (!com.yunke.common.net.PrivateDomainAddress.a.p()) {
                v1_3.invoke("群内好友", Integer.valueOf(2131231978));
            }
            if (!android.text.TextUtils.isEmpty(this.c())) {
                v1_3.invoke("智能分析", Integer.valueOf(2131231465));
            }
        }
        if (com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.a.f()) {
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "群@消息", 2131231971, 0, 4, 0));
        }
        return v0_1;
    }

    private final java.util.List s()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if ((com.yunke.login.l0.A().x()) && ((!this.u()) || (com.yunke.common.net.PrivateDomainAddress.a.p()))) {
            com.yunke.common.net.entity.WindowFunctionAllEntity v1_4 = this.b("key_windown_main_menu").iterator();
            while (v1_4.hasNext()) {
                com.yunke.common.net.entity.WindowFunctionAllEntity v2_3 = this.k(((com.yunke.common.net.entity.WindowFunctionEntity) v1_4.next()));
                if (v2_3 != null) {
                    v0_1.add(this.A(v2_3));
                }
            }
        } else {
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "清理未读消息", 2131231983, 0, 4, 0));
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "发图文到好友", 2131231979, 0, 4, 0));
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "发图文到群", 2131231980, 0, 4, 0));
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "转发视频号", 2131231976, 0, 4, 0));
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "群发助手", 2131231977, 0, 4, 0));
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "发小程序到好友", 2131231981, 0, 4, 0));
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "发小程序到群", 2131231982, 0, 4, 0));
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "自动打招呼", 2131231985, 0, 4, 0));
        }
        v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "更多功能", 2131231971, 0, 4, 0));
        if (com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.a.f()) {
            v0_1.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this, "群@消息", 2131231971, 0, 4, 0));
        }
        return v0_1;
    }

    private final boolean t(com.yunke.common.net.entity.WindowFunctionAllEntity p3)
    {
        if ((p3.getFuncSource() != 2) || ((p3.getJumpUrl().length() <= 0) || (p3.getVariables().length() <= 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean u()
    {
        if ((com.yunke.common.net.PrivateDomainAddress.a.a()) || (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_windown_chat_menu", "")))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean v(com.yunke.common.net.entity.WindowFunctionAllEntity p3)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p3.getName(), "话术库")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getFuncId(), "191"))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean w(com.yunke.common.net.entity.WindowFunctionAllEntity p3)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p3.getName(), "辅助回复")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getFuncId(), "190"))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final java.util.List x(String p5, String p6)
    {
        if (this.c) {
            if ((p5 != null) && (p5.length() != 0)) {
                java.util.List v5_7 = this.m(p5);
                java.util.HashSet v0_7 = new java.util.ArrayList();
                java.util.List v5_4 = v5_7.iterator();
                while (v5_4.hasNext()) {
                    com.yunke.common.net.entity.WindowFunctionAllEntity v1_1 = v5_4.next();
                    kotlin.Pair v2_1 = ((com.yunke.common.net.entity.WindowFunctionAllEntity) v1_1);
                    if ((this.v(v2_1)) || ((this.w(v2_1)) || (this.t(v2_1)))) {
                        v0_7.add(v1_1);
                    }
                }
                java.util.List v5_5 = kotlin.collections.CollectionsKt.toMutableList(v0_7);
            } else {
                v5_5 = new java.util.ArrayList();
            }
            if ((p6 != null) && (p6.length() != 0)) {
                java.util.HashSet v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_5, 10));
                com.yunke.common.net.entity.WindowFunctionAllEntity v1_4 = v5_5.iterator();
                while (v1_4.hasNext()) {
                    kotlin.Pair v2_9 = ((com.yunke.common.net.entity.WindowFunctionAllEntity) v1_4.next());
                    v0_4.add(kotlin.TuplesKt.to(v2_9.getName(), v2_9.getJumpUrl()));
                }
                java.util.HashSet v0_5 = kotlin.collections.CollectionsKt.toHashSet(v0_4);
                java.util.Iterator v6_1 = this.m(p6);
                com.yunke.common.net.entity.WindowFunctionAllEntity v1_6 = new java.util.ArrayList();
                java.util.Iterator v6_2 = v6_1.iterator();
                while (v6_2.hasNext()) {
                    kotlin.Pair v2_7 = v6_2.next();
                    if (this.t(((com.yunke.common.net.entity.WindowFunctionAllEntity) v2_7))) {
                        v1_6.add(v2_7);
                    }
                }
                java.util.Iterator v6_3 = v1_6.iterator();
                while (v6_3.hasNext()) {
                    com.yunke.common.net.entity.WindowFunctionAllEntity v1_9 = ((com.yunke.common.net.entity.WindowFunctionAllEntity) v6_3.next());
                    kotlin.Pair v2_6 = kotlin.TuplesKt.to(v1_9.getName(), v1_9.getJumpUrl());
                    if (!v0_5.contains(v2_6)) {
                        v5_5.add(v1_9);
                        v0_5.add(v2_6);
                    }
                }
            }
            return v5_5;
        } else {
            if ((p5 != null) && (p5.length() != 0)) {
                return this.m(p5);
            } else {
                return new java.util.ArrayList();
            }
        }
    }

    private final java.util.List y()
    {
        java.util.List v0_1 = this.n("key_new_window_main_menu");
        if (v0_1 != null) {
            java.util.List v0_2 = this.m(v0_1);
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return this.s();
    }

    public final java.util.ArrayList b(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "key");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v6_4 = com.yunke.common.utils.b0.h(p6, "");
        if (!android.text.TextUtils.isEmpty(v6_4)) {
            Object v2_1 = new StringBuilder();
            v2_1.append("---getChattingWindowMenu--");
            v2_1.append(v6_4);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            java.util.Iterator v6_2 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v6_4, new com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel$getChattingWindowMenu$type$1().getType()));
            if (v6_2 != null) {
                java.util.ArrayList v1_5 = new java.util.ArrayList();
                java.util.Iterator v6_3 = v6_2.iterator();
                while (v6_3.hasNext()) {
                    Object v2_6 = v6_3.next();
                    if (((com.yunke.common.net.entity.WindowFunctionEntity) v2_6).getValue() == 1) {
                        v1_5.add(v2_6);
                    }
                }
                v0_2.addAll(v1_5);
            }
        }
        return v0_2;
    }

    public final String c()
    {
        String v1 = "";
        com.yunke.util.LogUtils v0_6 = com.yunke.common.utils.b0.h("key_enterprise_vip", "");
        if (v0_6 == null) {
            v0_6 = "";
        }
        if (v0_6.length() > 0) {
            com.yunke.util.LogUtils v0_1 = new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel$getConfig$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(string, type)");
            com.yunke.util.LogUtils v0_4 = ((String) ((java.util.HashMap) v0_1).get("config"));
            if (v0_4 != null) {
                v1 = v0_4;
            }
            String v2_5 = new StringBuilder();
            v2_5.append("--getConfig--");
            v2_5.append(v1);
            com.yunke.util.LogUtils.a.c(v2_5.toString());
        }
        return v1;
    }

    public final void f(int p5, int p6)
    {
        if (p5 == null) {
            this.a.setValue(this.y());
            return;
        } else {
            if (p5 == 1) {
                if (p6) {
                    java.util.ArrayList v0_0 = this.a;
                    java.util.List v5_3 = this.x(this.n(this.a(p6)), this.n("key_new_window_chat_menu"));
                    if (v5_3.isEmpty()) {
                        v5_3 = this.y();
                    }
                    v0_0.setValue(v5_3);
                    return;
                } else {
                    java.util.List v5_7;
                    boolean v6_4 = this.a;
                    java.util.List v5_4 = this.n("key_new_window_chat_menu");
                    if (v5_4 == null) {
                        v5_7 = this.q();
                    } else {
                        java.util.List v5_5 = this.m(v5_4);
                        java.util.ArrayList v0_2 = new java.util.ArrayList();
                        java.util.List v5_6 = v5_5.iterator();
                        while (v5_6.hasNext()) {
                            Object v1_1 = v5_6.next();
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.WindowFunctionAllEntity) v1_1).getFuncId(), "1")) {
                                v0_2.add(v1_1);
                            }
                        }
                        v5_7 = kotlin.collections.CollectionsKt.toMutableList(v0_2);
                        if (v5_7 == null) {
                        }
                    }
                    v6_4.setValue(v5_7);
                    return;
                }
            } else {
                if (p5 == 2) {
                    if (p6) {
                        java.util.ArrayList v0_5 = this.a;
                        java.util.List v5_10 = this.x(this.n(this.j(p6)), this.n("key_new_window_group_chat_menu"));
                        if (v5_10.isEmpty()) {
                            v5_10 = this.y();
                        }
                        v0_5.setValue(v5_10);
                        return;
                    } else {
                        java.util.List v5_15;
                        boolean v6_9 = this.a;
                        java.util.List v5_11 = this.n("key_new_window_group_chat_menu");
                        if (v5_11 == null) {
                            v5_15 = this.r();
                        } else {
                            java.util.List v5_13 = this.m(v5_11);
                            java.util.ArrayList v0_7 = new java.util.ArrayList();
                            java.util.List v5_14 = v5_13.iterator();
                            while (v5_14.hasNext()) {
                                Object v1_3 = v5_14.next();
                                if (!this.w(((com.yunke.common.net.entity.WindowFunctionAllEntity) v1_3))) {
                                    v0_7.add(v1_3);
                                }
                            }
                            v5_15 = kotlin.collections.CollectionsKt.toMutableList(v0_7);
                            if (v5_15 == null) {
                            }
                        }
                        v6_9.setValue(v5_15);
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.a;
    }

    public final void i()
    {
        if (!com.yunke.common.utils.b0.b("key_gpt_chatting_claim", 0)) {
            this.b.setValue(Integer.valueOf(0));
        }
        com.yunke.common.net.d.witchNewWxz().n2().enqueue(new com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel$getGptChattingNews$1(this));
        return;
    }

    public final com.yunke.common.net.entity.WindowFunctionEntity k(com.yunke.common.net.entity.WindowFunctionEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "entity");
        if ((p5.getValue() != 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getName(), "话术库")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getName(), "朋友圈互动-AI")))) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getName(), "自动打招呼")) || (com.yunke.common.net.PrivateDomainAddress.a.q())) {
                String v1_2;
                com.yunke.common.net.entity.WindowFunctionEntity v0_9 = new com.yunke.common.net.entity.WindowFunctionEntity();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getName(), "发小程序到好友")) {
                    v1_2 = p5.getName();
                } else {
                    v1_2 = "小程序到好友";
                }
                int v5_3;
                v0_9.setName(v1_2);
                v0_9.setJumpUrl("");
                v0_9.setIcon("");
                int v5_1 = p5.getName();
                if (v5_1 == 0) {
                    v5_3 = 2131231971;
                } else {
                    switch (v5_1.hashCode()) {
                        case -969738546:
                            if (v5_1.equals("发图文到群")) {
                                v5_3 = 2131231980;
                            }
                            break;
                        case -794273764:
                            if (v5_1.equals("发小程序到好友")) {
                                v5_3 = 2131231981;
                            }
                            break;
                        case 2594820:
                            if (v5_1.equals("发图文到好友")) {
                                v5_3 = 2131231979;
                            }
                            break;
                        case 222610887:
                            if (v5_1.equals("转发视频号")) {
                                v5_3 = 2131231976;
                            }
                            break;
                        case 994752047:
                            if (v5_1.equals("群发助手")) {
                                v5_3 = 2131231977;
                            }
                            break;
                        case 1305063382:
                            if (v5_1.equals("自动打招呼")) {
                                v5_3 = 2131231985;
                            }
                            break;
                        case 1359860662:
                            if (v5_1.equals("发小程序到群")) {
                                v5_3 = 2131231982;
                            }
                            break;
                        case 1368914905:
                            if (v5_1.equals("清理未读消息")) {
                                v5_3 = 2131231983;
                            }
                            break;
                        default:
                    }
                }
                v0_9.setDrawableId(v5_3);
                v0_9.setNewIcon(Boolean.FALSE);
                return v0_9;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean l()
    {
        return this.c;
    }

    public final java.util.List m(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "function");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(p6)) {
            Object v2_6 = new StringBuilder();
            v2_6.append("---getNewFUnctionMenu--");
            v2_6.append(p6);
            com.yunke.util.LogUtils.a.c(v2_6.toString());
            java.util.Iterator v6_2 = ((java.util.List) new com.google.gson.Gson().fromJson(p6, new com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel$getNewFUnctionMenu$type$1().getType()));
            if (v6_2 != null) {
                java.util.ArrayList v1_4 = new java.util.ArrayList();
                java.util.Iterator v6_3 = v6_2.iterator();
                while (v6_3.hasNext()) {
                    Object v2_4 = v6_3.next();
                    if (((com.yunke.common.net.entity.WindowFunctionAllEntity) v2_4).getStatus() == 1) {
                        v1_4.add(v2_4);
                    }
                }
                v0_2.addAll(v1_4);
            }
        }
        return v0_2;
    }

    public final String n(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        int v2_2 = com.yunke.common.utils.b0.h(p2, "");
        if ((v2_2 != 0) && (v2_2.length() != 0)) {
            return v2_2;
        } else {
            return 0;
        }
    }

    public final androidx.lifecycle.MutableLiveData o()
    {
        return this.b;
    }

    public final com.yunke.common.net.entity.WindowFunctionEntity p(String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "key");
        java.util.Iterator v7_4 = com.yunke.common.utils.b0.h(p7, "");
        Object v1 = 0;
        if (!android.text.TextUtils.isEmpty(v7_4)) {
            boolean v2_1 = new StringBuilder();
            v2_1.append("---getChattingWindowMenu--");
            v2_1.append(v7_4);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            java.util.Iterator v7_1 = new com.google.gson.Gson().fromJson(v7_4, new com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel$getOneChattingWindow$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "Gson().fromJson(string, type)");
            java.util.Iterator v7_3 = ((java.util.ArrayList) v7_1).iterator();
            while (v7_3.hasNext()) {
                Object v0_8 = v7_3.next();
                boolean v2_6 = ((com.yunke.common.net.entity.WindowFunctionEntity) v0_8);
                if ((v2_6.getValue() == 1) && (kotlin.jvm.internal.Intrinsics.areEqual(v2_6.getName(), p6))) {
                    v1 = v0_8;
                    break;
                }
            }
            v1 = ((com.yunke.common.net.entity.WindowFunctionEntity) v1);
        }
        return v1;
    }

    public final void z(boolean p1)
    {
        this.c = p1;
        return;
    }
}
