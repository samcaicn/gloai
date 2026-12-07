package com.yunke.helper.accessibility.chatdetect;
public final class WechatChatDetectDelegate implements com.yunke.rpa.accessibilty.AccessibilityDelegate {
    private static volatile com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate A = None;
    private static final long B = 150;
    private static final long C = 100;
    private static final int D = 10;
    private static final long E = 500;
    private static final long F = 10000;
    private static final int G = 6;
    private static final kotlin.text.Regex H;
    public static final com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$Companion y;
    public static final int z;
    private final android.content.Context a;
    private final java.util.Set b;
    private final String c;
    private final com.yunke.helper.accessibility.chatdetect.ViewportTracker d;
    private final com.yunke.helper.accessibility.chatdetect.MessageDetector e;
    private final com.yunke.helper.accessibility.chatdetect.c f;
    private boolean g;
    private final kotlinx.coroutines.flow.MutableSharedFlow h;
    private final kotlinx.coroutines.flow.SharedFlow i;
    private volatile com.yunke.helper.accessibility.chatdetect.ViewportState j;
    private volatile boolean k;
    private volatile String l;
    private volatile String m;
    private Boolean n;
    private boolean o;
    private long p;
    private com.yunke.helper.accessibility.chatdetect.ViewportState q;
    private java.util.Set r;
    private long s;
    private volatile long t;
    private volatile int u;
    private final kotlinx.coroutines.CoroutineScope v;
    private long w;
    private kotlinx.coroutines.Job x;

    static WechatChatDetectDelegate()
    {
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y = new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$Companion(0);
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.z = 8;
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.H = new kotlin.text.Regex("^对方正在输入[.·…]{0,6}$");
        return;
    }

    public WechatChatDetectDelegate(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mContext");
        this.a = p5;
        this.b = kotlin.collections.SetsKt.setOf(new Integer[] {Integer.valueOf(4096), Integer.valueOf(2048), Integer.valueOf(32)}));
        this.c = "com.tencent.mm";
        this.d = new com.yunke.helper.accessibility.chatdetect.ViewportTracker();
        this.e = new com.yunke.helper.accessibility.chatdetect.MessageDetector();
        this.f = new com.yunke.helper.accessibility.chatdetect.c();
        this.g = com.yunke.common.utils.b0.b("chatdetect_debug_detail", 0);
        kotlinx.coroutines.CoroutineScope v5_13 = kotlinx.coroutines.flow.SharedFlowKt.MutableSharedFlow$default(0, 64, kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST, 1, 0);
        this.h = v5_13;
        this.i = kotlinx.coroutines.flow.FlowKt.asSharedFlow(v5_13);
        try {
            kotlinx.coroutines.CoroutineScope v5_18 = kotlin.Result.constructor-impl(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a());
        } catch (kotlinx.coroutines.CoroutineScope v5_19) {
            v5_18 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_19));
        }
        if (kotlin.Result.isFailure-impl(v5_18)) {
            v5_18 = 0;
        }
        kotlinx.coroutines.CoroutineScope v5_22 = ((com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate) v5_18);
        if ((v5_22 != null) && (v5_22 != this)) {
            com.yunke.util.j.d("AssistReply [Detect] [DELEGATE] instance replaced（旧实例 cancel，挂账bug排查锚点）");
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(v5_22.v, 0, 1, 0);
        }
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.A = this;
        this.v = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.access$getDetectDispatcher()).plus(new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$special$$inlined$CoroutineExceptionHandler$1(kotlinx.coroutines.CoroutineExceptionHandler.Key)));
        return;
    }

    private final String A(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        int v0_0 = com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE;
        if (v0_0 != 0) {
            try {
                String v3_5 = p3.findAccessibilityNodeInfosByViewId(v0_0);
            } catch (Exception) {
                return 0;
            }
            if (v3_5 == null) {
                return 0;
            } else {
                String v3_7 = ((android.view.accessibility.AccessibilityNodeInfo) kotlin.collections.CollectionsKt.firstOrNull(v3_5));
                if (v3_7 == null) {
                    return 0;
                } else {
                    String v3_1 = v3_7.getText();
                    if (v3_1 == null) {
                        return 0;
                    } else {
                        String v3_2 = v3_1.toString();
                        if (v3_2 == null) {
                            return 0;
                        } else {
                            String v3_4 = kotlin.text.StringsKt.trim(v3_2).toString();
                            if ((v3_4 == null) || (v3_4.length() <= 0)) {
                                return 0;
                            } else {
                                return v3_4;
                            }
                        }
                    }
                }
            }
        } else {
            return 0;
        }
    }

    private final android.view.accessibility.AccessibilityNodeInfo B(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        try {
            android.view.accessibility.AccessibilityNodeInfo v2_1 = p2.findAccessibilityNodeInfosByViewId(p3);
        } catch (Exception) {
            return 0;
        }
        if (v2_1 == null) {
            return 0;
        } else {
            return ((android.view.accessibility.AccessibilityNodeInfo) kotlin.collections.CollectionsKt.firstOrNull(v2_1));
        }
    }

    private final boolean G(String p3)
    {
        if ((!new kotlin.text.Regex("\\(\\d+\\)$").containsMatchIn(p3)) && (!kotlin.jvm.internal.Intrinsics.areEqual("折叠的群聊", p3))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean H(String p2)
    {
        return com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.H.matches(p2);
    }

    private final int K(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        int v3_4;
        int v3_1;
        int v3_8 = this.f.f(p3);
        if (v3_8 == 0) {
            v3_1 = -1;
        } else {
            int v3_9 = v3_8.getCollectionInfo();
            if (v3_9 == 0) {
            } else {
                v3_1 = v3_9.getRowCount();
            }
        }
        v3_4 = kotlin.Result.constructor-impl(Integer.valueOf(v3_1));
        Integer v0_1 = Integer.valueOf(-1);
        if (kotlin.Result.isFailure-impl(v3_4)) {
            v3_4 = v0_1;
        }
        return ((Number) v3_4).intValue();
    }

    private final void L(String p6, int p7, com.yunke.helper.accessibility.chatdetect.VisibleMessage p8)
    {
        if (this.g) {
            String v0_1;
            String v0_2 = p8.n();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, Boolean.TRUE)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, Boolean.FALSE)) {
                    if (v0_2 != null) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v0_1 = "未知";
                    }
                } else {
                    v0_1 = "自己";
                }
            } else {
                v0_1 = "客户";
            }
            String v1_1 = p8.i();
            String v2 = p8.j();
            if (v2 == null) {
                v2 = "[非文本]";
            }
            String v8_1 = p8.k();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("AssistReply [Detect] message[");
            v3_1.append(p6);
            v3_1.append("][");
            v3_1.append(p7);
            v3_1.append("] avatarDesc=");
            v3_1.append(v1_1);
            v3_1.append(" direction=");
            v3_1.append(v0_1);
            v3_1.append(" content=");
            v3_1.append(v2);
            v3_1.append(" key=");
            v3_1.append(v8_1);
            com.yunke.util.j.d(v3_1.toString());
            return;
        } else {
            return;
        }
    }

    private final void M(com.yunke.helper.accessibility.chatdetect.MessageDetectResult p6, com.yunke.helper.accessibility.chatdetect.MessageSnapshot p7)
    {
        int v1 = 0;
        if (!(p6 instanceof com.yunke.helper.accessibility.chatdetect.MessageDetectResult$Baseline)) {
            if (!(p6 instanceof com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History)) {
                com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_9;
                String v7_13 = (p6 instanceof com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming);
                if (v7_13 == null) {
                    v0_9 = (p6 instanceof com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing);
                } else {
                    v0_9 = 1;
                }
                if (v0_9 == null) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p6, com.yunke.helper.accessibility.chatdetect.MessageDetectResult$Changed.a)) {
                        kotlin.jvm.internal.Intrinsics.areEqual(p6, com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NoChange.a);
                        return;
                    } else {
                        com.yunke.util.j.d("AssistReply [Detect] ===== MESSAGE ===== result=CHANGED");
                        return;
                    }
                } else {
                    java.util.Iterator v6_9;
                    if (v7_13 == null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(p6, "null cannot be cast to non-null type com.yunke.helper.accessibility.chatdetect.MessageDetectResult.NewOutgoing");
                        v6_9 = kotlin.TuplesKt.to("NEW_OUTGOING", ((com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing) p6).d());
                    } else {
                        v6_9 = kotlin.TuplesKt.to("NEW_INCOMING", ((com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming) p6).d());
                    }
                    String v7_12 = ((String) v6_9.component1());
                    java.util.Iterator v6_13 = ((java.util.List) v6_9.component2());
                    com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_4 = v6_13.size();
                    int v2_3 = new StringBuilder();
                    v2_3.append("AssistReply [Detect] ===== MESSAGE ===== result=");
                    v2_3.append(v7_12);
                    v2_3.append(" count=");
                    v2_3.append(v0_4);
                    com.yunke.util.j.d(v2_3.toString());
                    java.util.Iterator v6_14 = v6_13.iterator();
                    while (v6_14.hasNext()) {
                        com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_7 = v6_14.next();
                        int v2_4 = (v1 + 1);
                        if (v1 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_8 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v0_7);
                        String v3_3 = v7_12.toLowerCase(java.util.Locale.ROOT);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        this.L(v3_3, v1, v0_8);
                        v1 = v2_4;
                    }
                }
            } else {
                String v7_15 = ((com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History) p6).d().size();
                com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_11 = new StringBuilder();
                v0_11.append("AssistReply [Detect] ===== MESSAGE ===== result=HISTORY count=");
                v0_11.append(v7_15);
                com.yunke.util.j.d(v0_11.toString());
                java.util.Iterator v6_17 = ((com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History) p6).d().iterator();
                while (v6_17.hasNext()) {
                    String v7_18 = v6_17.next();
                    com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_12 = (v1 + 1);
                    if (v1 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    this.L("history", v1, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v7_18));
                    v1 = v0_12;
                }
            }
        } else {
            java.util.Iterator v6_2 = p7.f().size();
            com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_2 = new StringBuilder();
            v0_2.append("AssistReply [Detect] ===== MESSAGE ===== result=BASELINE count=");
            v0_2.append(v6_2);
            com.yunke.util.j.d(v0_2.toString());
            java.util.Iterator v6_5 = p7.f().iterator();
            while (v6_5.hasNext()) {
                String v7_4 = v6_5.next();
                com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_3 = (v1 + 1);
                if (v1 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                this.L("baseline", v1, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v7_4));
                v1 = v0_3;
            }
        }
        return;
    }

    private final void N(android.view.accessibility.AccessibilityNodeInfo p7)
    {
        if (p7 != null) {
            int v0_0 = System.currentTimeMillis();
            if ((v0_0 - this.p) >= 10000) {
                this.p = v0_0;
                this.w(p7, 0);
                return;
            }
        }
        return;
    }

    private final void O(android.accessibilityservice.AccessibilityService p10, android.view.accessibility.AccessibilityNodeInfo p11, int p12, int p13, int p14)
    {
        long v12_3 = this.d.a(p12, p13, p14);
        this.j = v12_3;
        com.yunke.helper.accessibility.chatdetect.MessageDetector v13_7 = this.q;
        int v14_1 = 1;
        if ((v13_7 == null) || ((v13_7.h() != v12_3.h()) || ((v13_7.l() != v12_3.l()) || (v13_7.i() != v12_3.i())))) {
            int v0_8;
            this.q = v12_3;
            if (p11 == null) {
                v0_8 = 0;
            } else {
                v0_8 = p11.getViewIdResourceName();
            }
            String v6_1;
            int v1_5 = v12_3.h();
            StringBuilder v2_3 = v12_3.l();
            String v3_1 = v12_3.i();
            com.yunke.helper.accessibility.chatdetect.ViewportMode v4 = v12_3.j();
            boolean v5 = v12_3.m();
            if (!this.g) {
                v6_1 = "";
            } else {
                String v6_2 = this.l;
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append(" conversation=");
                v7_1.append(v6_2);
                v6_1 = v7_1.toString();
            }
            int v0_10;
            StringBuilder v7_3 = new StringBuilder();
            v7_3.append("AssistReply [Detect] ===== VIEWPORT ===== from=");
            v7_3.append(v1_5);
            v7_3.append(" to=");
            v7_3.append(v2_3);
            v7_3.append(" count=");
            v7_3.append(v3_1);
            v7_3.append(" mode=");
            v7_3.append(v4);
            v7_3.append(" atLatest=");
            v7_3.append(v5);
            v7_3.append(v6_1);
            v7_3.append(" viewId=");
            v7_3.append(v0_8);
            com.yunke.util.j.d(v7_3.toString());
            if (v13_7 == null) {
                v0_10 = v12_3.i();
            } else {
                v0_10 = v13_7.i();
            }
            com.yunke.helper.accessibility.chatdetect.MessageDetector v13_8;
            int v0_12 = Math.max(v0_10, this.e.b());
            int v1_14 = (v12_3.i() - v0_12);
            if (v13_7 == null) {
                v13_8 = v12_3.h();
            } else {
                v13_8 = v13_7.h();
            }
            if ((v1_14 > 1) && (((v12_3.h() - v13_8) == v1_14) || (!v12_3.m()))) {
                com.yunke.helper.accessibility.chatdetect.MessageDetector v13_10 = v12_3.i();
                int v1_2 = (v12_3.i() - v0_12);
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("AssistReply [Detect] [LOAD_MORE] itemCount ");
                v2_1.append(v0_12);
                v2_1.append(" -> ");
                v2_1.append(v13_10);
                v2_1.append(" (+");
                v2_1.append(v1_2);
                v2_1.append(") 历史分页加载，顶部插入 index 平移");
                com.yunke.util.j.d(v2_1.toString());
                this.e.d(v12_3.i());
            }
            this.P(new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged(v12_3));
        }
        if (this.o) {
            this.N(p11);
        }
        long v12_2 = android.os.SystemClock.uptimeMillis();
        if ((v12_2 - this.w) >= 500) {
            v14_1 = 0;
        }
        this.w = v12_2;
        if (v14_1 == 0) {
            this.y(p10, p11);
            return;
        } else {
            this.t(p10);
            return;
        }
    }

    private final void P(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent p2)
    {
        this.h.tryEmit(p2);
        return;
    }

    private final Boolean Q(android.view.accessibility.AccessibilityNodeInfo p8)
    {
        Boolean v8_1 = this.f.f(p8);
        if (v8_1 != null) {
            if (!v8_1.getActionList().contains(android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_FORWARD)) {
                int v1_1;
                int v1_0 = v8_1.getCollectionInfo();
                int v2_0 = 0;
                if (v1_0 == 0) {
                    v1_1 = 0;
                } else {
                    v1_1 = v1_0.getRowCount();
                }
                if (v1_1 > 0) {
                    int v3 = v8_1.getChildCount();
                    int v5 = -1;
                    while (v2_0 < v3) {
                        int v6_2;
                        int v6_0 = v8_1.getChild(v2_0);
                        if (v6_0 == 0) {
                            v6_2 = -1;
                        } else {
                            int v6_1 = v6_0.getCollectionItemInfo();
                            if (v6_1 == 0) {
                            } else {
                                v6_2 = v6_1.getRowIndex();
                            }
                        }
                        if (v6_2 > v5) {
                            v5 = v6_2;
                        }
                        v2_0++;
                    }
                    if ((v5 >= 0) && (v5 < (v1_1 - 1))) {
                        return 0;
                    }
                }
                return Boolean.TRUE;
            } else {
                return Boolean.FALSE;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.helper.accessibility.chatdetect.ChatPageInfo R()
    {
        try {
            android.view.accessibility.AccessibilityNodeInfo v0_1 = kotlin.Result.constructor-impl(com.dianming.phoneapp.MyAccessibilityService.Companion.b());
        } catch (android.view.accessibility.AccessibilityNodeInfo v0_9) {
            v0_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_9));
        }
        if (kotlin.Result.isFailure-impl(v0_1)) {
            v0_1 = 0;
        }
        android.view.accessibility.AccessibilityNodeInfo v0_2 = ((com.dianming.phoneapp.MyAccessibilityService) v0_1);
        if (v0_2 != null) {
            try {
                android.view.accessibility.AccessibilityNodeInfo v0_4 = kotlin.Result.constructor-impl(v0_2.getRootInActiveWindow());
            } catch (android.view.accessibility.AccessibilityNodeInfo v0_5) {
                v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
            }
            if (kotlin.Result.isFailure-impl(v0_4)) {
                v0_4 = 0;
            }
            android.view.accessibility.AccessibilityNodeInfo v0_8 = ((android.view.accessibility.AccessibilityNodeInfo) v0_4);
            if (v0_8 != null) {
                String v4 = this.c0(this.A(v0_8));
                if (v4 != null) {
                    Object v1_3 = com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "ID_DOWN_MORE_LINEAR_LAYOUT");
                    Object v1_4 = this.B(v0_8, v1_3);
                    if ((v1_4 == null) || (v1_4.isVisibleToUser() != 1)) {
                        return 0;
                    } else {
                        java.util.List v7 = this.f.a(v0_8, v4, 0);
                        return new com.yunke.helper.accessibility.chatdetect.ChatPageInfo(v4, this.G(v4), this.Q(v0_8), v7, ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) kotlin.collections.CollectionsKt.lastOrNull(v7)));
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void U()
    {
        String v0_0 = System.currentTimeMillis();
        if ((v0_0 - this.s) >= 150) {
            try {
                StringBuilder v2_1 = kotlin.Result.constructor-impl(com.dianming.phoneapp.MyAccessibilityService.Companion.b());
            } catch (StringBuilder v2_2) {
                v2_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            }
            if (kotlin.Result.isFailure-impl(v2_1)) {
                v2_1 = 0;
            }
            StringBuilder v2_8 = ((com.dianming.phoneapp.MyAccessibilityService) v2_1);
            if (v2_8 != null) {
                try {
                    StringBuilder v2_11 = kotlin.Result.constructor-impl(v2_8.getRootInActiveWindow());
                } catch (StringBuilder v2_12) {
                    v2_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_12));
                }
                if (kotlin.Result.isFailure-impl(v2_11)) {
                    v2_11 = 0;
                }
                StringBuilder v2_14 = ((android.view.accessibility.AccessibilityNodeInfo) v2_11);
                if (v2_14 != null) {
                    String v3_4 = this.c0(this.A(v2_14));
                    if (v3_4 != null) {
                        this.x(v3_4);
                        try {
                            com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged v5_11 = kotlin.Result.constructor-impl(this.f.f(v2_14));
                        } catch (com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged v5_12) {
                            v5_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_12));
                        }
                        if (kotlin.Result.isFailure-impl(v5_11)) {
                            v5_11 = 0;
                        }
                        Boolean v6_1;
                        com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged v5_14 = ((android.view.accessibility.AccessibilityNodeInfo) v5_11);
                        if (v5_14 == null) {
                            v6_1 = 0;
                        } else {
                            try {
                                Boolean v6_3 = kotlin.Result.constructor-impl(this.Q(v5_14));
                            } catch (Boolean v6_4) {
                                v6_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_4));
                            }
                            if (kotlin.Result.isFailure-impl(v6_3)) {
                                v6_3 = 0;
                            }
                            v6_1 = ((Boolean) v6_3);
                        }
                        int v7_0 = -1;
                        com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged v5_1;
                        com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged v5_16;
                        if (v5_14 == null) {
                            v5_16 = -1;
                            v5_1 = kotlin.Result.constructor-impl(Integer.valueOf(v5_16));
                        } else {
                            com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged v5_15 = v5_14.getCollectionInfo();
                            if (v5_15 == null) {
                            } else {
                                v5_16 = v5_15.getRowCount();
                            }
                        }
                        int v8_0 = Integer.valueOf(-1);
                        if (kotlin.Result.isFailure-impl(v5_1)) {
                            v5_1 = v8_0;
                        }
                        int v8_2;
                        com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged v5_3 = ((Number) v5_1).intValue();
                        int v8_1 = this.j;
                        if (v8_1 == 0) {
                            v8_2 = 0;
                        } else {
                            v8_2 = v8_1.j();
                        }
                        this.s = v0_0;
                        String v0_2 = this.f.a(v2_14, v3_4, 0);
                        if (v6_1 != null) {
                            String v1_0 = this.d;
                            boolean v9_1 = v6_1.booleanValue();
                            if (v5_3 > null) {
                                v7_0 = v5_3;
                            }
                            String v1_1 = v1_0.c(v9_1, v7_0, v0_2.size());
                            this.j = v1_1;
                            if ((v6_1.booleanValue()) && (v8_2 != com.yunke.helper.accessibility.chatdetect.ViewportMode.a)) {
                                this.P(new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged(v1_1));
                            }
                        }
                        String v1_2 = this.u(v2_14, v3_4, 0, v0_2);
                        if (!(v1_2 instanceof com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NoChange)) {
                            String v0_3 = v0_2.size();
                            String v1_5 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v1_2.getClass()).getSimpleName();
                            StringBuilder v2_5 = new StringBuilder();
                            v2_5.append("AssistReply [Detect] [ProbeDetect] visible=");
                            v2_5.append(v0_3);
                            v2_5.append(" atLatest=");
                            v2_5.append(v6_1);
                            v2_5.append(" result=");
                            v2_5.append(v1_5);
                            com.yunke.util.j.d(v2_5.toString());
                        }
                    }
                }
            }
        }
        return;
    }

    private final com.yunke.helper.accessibility.chatdetect.ChatPageProbe V()
    {
        try {
            boolean v0_1 = kotlin.Result.constructor-impl(com.dianming.phoneapp.MyAccessibilityService.Companion.b());
        } catch (boolean v0_10) {
            v0_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_10));
        }
        String v2 = 0;
        if (kotlin.Result.isFailure-impl(v0_1)) {
            v0_1 = 0;
        }
        boolean v0_2 = ((com.dianming.phoneapp.MyAccessibilityService) v0_1);
        if (v0_2) {
            try {
                boolean v0_4 = kotlin.Result.constructor-impl(v0_2.getRootInActiveWindow());
            } catch (boolean v0_5) {
                v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
            }
            if (kotlin.Result.isFailure-impl(v0_4)) {
                v0_4 = 0;
            }
            boolean v0_8 = ((android.view.accessibility.AccessibilityNodeInfo) v0_4);
            if (v0_8) {
                int v4_3;
                String v1_3 = this.c0(this.A(v0_8));
                int v4_0 = com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "ID_DOWN_MORE_LINEAR_LAYOUT");
                int v4_1 = this.B(v0_8, v4_0);
                int v5_1 = 0;
                if ((v4_1 == 0) || (v4_1.isVisibleToUser() != 1)) {
                    v4_3 = 0;
                } else {
                    v4_3 = 1;
                }
                boolean v0_9 = v0_8.getPackageName();
                if (v0_9) {
                    v2 = v0_9.toString();
                }
                if ((v1_3 != null) && (this.G(v1_3))) {
                    v5_1 = 1;
                }
                return new com.yunke.helper.accessibility.chatdetect.ChatPageProbe(v1_3, v4_3, v2, v5_1);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void Y()
    {
        try {
            String v0_1 = kotlin.Result.constructor-impl(com.dianming.phoneapp.MyAccessibilityService.Companion.b());
        } catch (String v0_10) {
            v0_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_10));
        }
        android.view.accessibility.AccessibilityNodeInfo v2_0 = 0;
        if (kotlin.Result.isFailure-impl(v0_1)) {
            v0_1 = 0;
        }
        String v0_2 = ((com.dianming.phoneapp.MyAccessibilityService) v0_1);
        if (v0_2 != null) {
            try {
                String v0_4 = kotlin.Result.constructor-impl(v0_2.getRootInActiveWindow());
            } catch (String v0_5) {
                v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
            }
            if (!kotlin.Result.isFailure-impl(v0_4)) {
                v2_0 = v0_4;
            }
            android.view.accessibility.AccessibilityNodeInfo v2_1 = ((android.view.accessibility.AccessibilityNodeInfo) v2_0);
            if (v2_1 != null) {
                String v0_9 = this.c0(this.A(v2_1));
                if (v0_9 != null) {
                    this.x(v0_9);
                    this.Z(v2_1, v0_9);
                    return;
                }
            }
        }
        return;
    }

    private final void Z(android.view.accessibility.AccessibilityNodeInfo p9, String p10)
    {
        int v10_1;
        java.util.List v3 = this.f.a(p9, p10, 0);
        String v9_6 = this.K(p9);
        if (v9_6 <= null) {
            v10_1 = v3.size();
        } else {
            v10_1 = v9_6;
        }
        String v9_1;
        if (v9_6 <= null) {
            v9_1 = 0;
        } else {
            v9_1 = 1;
        }
        this.e.e(v3, v10_1, v9_1);
        this.r = new com.yunke.helper.accessibility.chatdetect.MessageSnapshot(v3, 0, 2, 0).e();
        String v9_3 = v3.size();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("AssistReply [Detect] [BASELINE] re-baseline ");
        v0_3.append(v9_3);
        v0_3.append(" 条 seedCount=");
        v0_3.append(v10_1);
        com.yunke.util.j.d(v0_3.toString());
        return;
    }

    private final void a0(boolean p3)
    {
        this.l = 0;
        this.n = 0;
        this.d.b();
        this.j = 0;
        this.q = 0;
        if (p3 == null) {
            this.e.g();
            this.r = 0;
        }
        return;
    }

    static synthetic void b0(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.a0(p1);
        return;
    }

    public static final synthetic void c(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, android.accessibilityservice.AccessibilityService p1, android.view.accessibility.AccessibilityNodeInfo p2)
    {
        p0.y(p1, p2);
        return;
    }

    private final String c0(String p2)
    {
        if ((p2 != null) && (this.H(p2))) {
            p2 = this.l;
        }
        return p2;
    }

    public static final synthetic String d(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, android.view.accessibility.AccessibilityNodeInfo p1)
    {
        return p0.A(p1);
    }

    public static final synthetic String e(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0)
    {
        return p0.l;
    }

    public static final synthetic com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate f()
    {
        return com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.A;
    }

    public static final synthetic long g(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p2)
    {
        return p2.s;
    }

    public static final synthetic long h(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p2)
    {
        return p2.w;
    }

    public static final synthetic void i(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, android.accessibilityservice.AccessibilityService p1, android.view.accessibility.AccessibilityNodeInfo p2, int p3, int p4, int p5)
    {
        p0.O(p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic com.yunke.helper.accessibility.chatdetect.ChatPageInfo j(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0)
    {
        return p0.R();
    }

    public static final synthetic void k(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0)
    {
        p0.U();
        return;
    }

    public static final synthetic com.yunke.helper.accessibility.chatdetect.ChatPageProbe l(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0)
    {
        return p0.V();
    }

    public static final synthetic void m(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic void n(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, android.view.accessibility.AccessibilityNodeInfo p1, String p2)
    {
        p0.Z(p1, p2);
        return;
    }

    public static final synthetic void o(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, boolean p1)
    {
        p0.a0(p1);
        return;
    }

    public static final synthetic String p(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, String p1)
    {
        return p0.c0(p1);
    }

    public static final synthetic void q(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, String p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void r(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, String p1)
    {
        p0.m = p1;
        return;
    }

    public static final synthetic void s(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, long p1)
    {
        p0.s = p1;
        return;
    }

    private final void t(android.accessibilityservice.AccessibilityService p10)
    {
        kotlinx.coroutines.Job v0 = this.x;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.x = kotlinx.coroutines.BuildersKt.launch$default(this.v, 0, 0, new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$a(this, p10, 0), 3, 0);
        return;
    }

    private final com.yunke.helper.accessibility.chatdetect.MessageDetectResult u(android.view.accessibility.AccessibilityNodeInfo p18, String p19, android.view.accessibility.AccessibilityNodeInfo p20, java.util.List p21)
    {
        StringBuilder v7_2;
        String v2_13 = android.os.SystemClock.uptimeMillis();
        if (p21 != null) {
            v7_2 = p21;
        } else {
            v7_2 = this.f.a(p18, p19, p20);
        }
        boolean v8_8 = (android.os.SystemClock.uptimeMillis() - v2_13);
        if (v8_8 > 100) {
            String v2_11 = new StringBuilder();
            v2_11.append("AssistReply [Detect] [EXTRACT] cost=");
            v2_11.append(v8_8);
            v2_11.append("ms（>100ms 慢提取，P6 埋点数据源）");
            com.yunke.util.j.d(v2_11.toString());
        }
        String v2_16;
        this.t = v8_8;
        com.yunke.helper.assistreply.AssistTrack.a.c(this.a, v8_8);
        int v3_0 = 0;
        if (!v7_2.isEmpty()) {
            v2_16 = 0;
        } else {
            v2_16 = (this.u + 1);
        }
        this.u = v2_16;
        com.yunke.helper.accessibility.chatdetect.MessageSnapshot v6_1 = new com.yunke.helper.accessibility.chatdetect.MessageSnapshot(v7_2, 0, 2, 0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1.e(), this.r)) {
            String v2_22;
            this.r = v6_1.e();
            if (!this.g) {
                v2_22 = "";
            } else {
                String v2_24 = new StringBuilder();
                v2_24.append("conversation=");
                v2_24.append(p19);
                v2_24.append(" ");
                v2_22 = v2_24.toString();
            }
            int v9_2;
            java.util.List v4_10 = v7_2.size();
            if (!v7_2.isEmpty()) {
                boolean v8_12 = v7_2.iterator();
                v9_2 = 0;
                while (v8_12.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v8_12.next()).n(), Boolean.TRUE)) {
                        v9_2++;
                        if (v9_2 < 0) {
                            kotlin.collections.CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                v9_2 = 0;
            }
            if (!v7_2.isEmpty()) {
                StringBuilder v7_5 = v7_2.iterator();
                while (v7_5.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v7_5.next()).n(), Boolean.FALSE)) {
                        v3_0++;
                        if (v3_0 < 0) {
                            kotlin.collections.CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            }
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("AssistReply [Detect] [SNAPSHOT] ");
            v7_1.append(v2_22);
            v7_1.append("visible=");
            v7_1.append(v4_10);
            v7_1.append(" incoming=");
            v7_1.append(v9_2);
            v7_1.append(" outgoing=");
            v7_1.append(v3_0);
            com.yunke.util.j.d(v7_1.toString());
        }
        String v2_4 = this.j;
        if (v2_4 == null) {
            if (this.e.c()) {
                v2_4 = new com.yunke.helper.accessibility.chatdetect.ViewportState(-1, -1, -1, com.yunke.helper.accessibility.chatdetect.ViewportMode.c, 0, 16, 0);
            } else {
                v2_4 = new com.yunke.helper.accessibility.chatdetect.ViewportState(-1, -1, this.K(p18), com.yunke.helper.accessibility.chatdetect.ViewportMode.c, 0, 16, 0);
            }
        }
        String v2_7 = this.e.a(v6_1, v2_4);
        void v0_1 = this.M(v2_7, v6_1);
        if (!(v2_7 instanceof com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming)) {
            if ((v2_7 instanceof com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing)) {
                v0_1.P(new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewOutgoing(((com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing) v2_7).d(), p19, v0_1.G(String v1)));
            }
            return v2_7;
        } else {
            v0_1.P(new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming(((com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming) v2_7).d(), p19, v0_1.G(v1)));
            return v2_7;
        }
    }

    static synthetic com.yunke.helper.accessibility.chatdetect.MessageDetectResult v(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, android.view.accessibility.AccessibilityNodeInfo p1, String p2, android.view.accessibility.AccessibilityNodeInfo p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        return p0.u(p1, p2, p3, p4);
    }

    private final void w(android.view.accessibility.AccessibilityNodeInfo p11, int p12)
    {
        if (p11 != null) {
            int v0_1 = new android.graphics.Rect();
            p11.getBoundsInScreen(v0_1);
            int v1_8 = kotlin.text.StringsKt.repeat("  ", p12);
            android.view.accessibility.AccessibilityNodeInfo v2_1 = p11.getClassName();
            int v3_0 = p11.getViewIdResourceName();
            CharSequence v4 = p11.getText();
            CharSequence v5 = p11.getContentDescription();
            boolean v6 = p11.isLongClickable();
            int v7 = p11.getChildCount();
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("AssistReply [DetectNode] ");
            v8_1.append(v1_8);
            v8_1.append(" class=");
            v8_1.append(v2_1);
            v8_1.append(" id=");
            v8_1.append(v3_0);
            v8_1.append(" text=");
            v8_1.append(v4);
            v8_1.append(" desc=");
            v8_1.append(v5);
            v8_1.append(" longClickable=");
            v8_1.append(v6);
            v8_1.append(" bounds=");
            v8_1.append(v0_1);
            v8_1.append(" childCount=");
            v8_1.append(v7);
            com.yunke.util.j.d(v8_1.toString());
            if (p12 < 6) {
                int v0_5 = p11.getChildCount();
                int v1_7 = 0;
                while (v1_7 < v0_5) {
                    this.w(p11.getChild(v1_7), (p12 + 1));
                    v1_7++;
                }
            }
        }
        return;
    }

    private final void x(String p3)
    {
        if (this.l == null) {
            String v3_1;
            this.l = p3;
            this.m = p3;
            if (!this.g) {
                v3_1 = "";
            } else {
                StringBuilder v0_5 = new StringBuilder();
                v0_5.append(" conversation=");
                v0_5.append(p3);
                v3_1 = v0_5.toString();
            }
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("AssistReply [Detect] [CONVERSATION] probe-init");
            v0_2.append(v3_1);
            com.yunke.util.j.d(v0_2.toString());
            return;
        } else {
            return;
        }
    }

    private final void y(android.accessibilityservice.AccessibilityService p9, android.view.accessibility.AccessibilityNodeInfo p10)
    {
        try {
            String v9_4 = kotlin.Result.constructor-impl(p9.getRootInActiveWindow());
        } catch (int v0_2) {
            v9_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
        }
        if (kotlin.Result.isFailure-impl(v9_4)) {
            v9_4 = 0;
        }
        android.view.accessibility.AccessibilityNodeInfo v2_1 = ((android.view.accessibility.AccessibilityNodeInfo) v9_4);
        if (v2_1 != null) {
            String v3 = this.c0(this.A(v2_1));
            int v0_0 = 1;
            String v1_7 = "";
            if (v3 != null) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3, this.l)) {
                    String v4_4;
                    if (!this.G(v3)) {
                        v4_4 = "单聊";
                    } else {
                        v4_4 = "群聊";
                    }
                    if ((this.l != null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v3, this.m))) {
                        int v6_4 = 0;
                    } else {
                        v6_4 = 1;
                    }
                    if (v6_4 == 0) {
                        if (this.l != null) {
                            if (this.g) {
                                String v9_24 = this.l;
                                String v1_9 = new StringBuilder();
                                v1_9.append(" ");
                                v1_9.append(v9_24);
                                v1_9.append(" -> ");
                                v1_9.append(v3);
                                v1_7 = v1_9.toString();
                            }
                            String v9_28 = new StringBuilder();
                            v9_28.append("AssistReply [Detect] [CONVERSATION] switch chatType=");
                            v9_28.append(v4_4);
                            v9_28.append(v1_7);
                            com.yunke.util.j.d(v9_28.toString());
                        } else {
                            if (this.g) {
                                String v1_11 = new StringBuilder();
                                v1_11.append(" conversation=");
                                v1_11.append(v3);
                                v1_7 = v1_11.toString();
                            }
                            String v9_31 = new StringBuilder();
                            v9_31.append("AssistReply [Detect] [CONVERSATION] enter chatType=");
                            v9_31.append(v4_4);
                            v9_31.append(v1_7);
                            com.yunke.util.j.d(v9_31.toString());
                        }
                    } else {
                        if (this.g) {
                            String v1_13 = new StringBuilder();
                            v1_13.append(" conversation=");
                            v1_13.append(v3);
                            v1_7 = v1_13.toString();
                        }
                        String v9_35 = new StringBuilder();
                        v9_35.append("AssistReply [Detect] [CONVERSATION] re-enter（保留检测基线，离开期间新消息将按 New 判定）");
                        v9_35.append(v1_7);
                        com.yunke.util.j.d(v9_35.toString());
                    }
                    this.a0(v6_4);
                    this.l = v3;
                    this.m = v3;
                    this.P(new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged(v3, this.G(v3)));
                }
                String v9_5 = com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "ID_DOWN_MORE_LINEAR_LAYOUT");
                String v9_6 = this.B(v2_1, v9_5);
                if ((v9_6 == null) || (v9_6.isVisibleToUser() != 1)) {
                    v0_0 = 0;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.n, Boolean.valueOf(v0_0))) {
                    this.n = Boolean.valueOf(v0_0);
                    String v9_12 = new StringBuilder();
                    v9_12.append("AssistReply [Detect] [ANCHOR] 输入区锚点 visible=");
                    v9_12.append(v0_0);
                    com.yunke.util.j.d(v9_12.toString());
                    this.P(new com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged(v0_0));
                }
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.v(this, v2_1, v3, p10, 0, 8, 0);
                return;
            } else {
                if (this.l != null) {
                    if (this.g) {
                        String v10_3 = this.l;
                        String v1_6 = new StringBuilder();
                        v1_6.append(" conversation=");
                        v1_6.append(v10_3);
                        v1_7 = v1_6.toString();
                    }
                    String v9_17 = new StringBuilder();
                    v9_17.append("AssistReply [Detect] [CONVERSATION] left");
                    v9_17.append(v1_7);
                    com.yunke.util.j.d(v9_17.toString());
                    this.a0(1);
                    this.P(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$LeftChat.b);
                }
            }
        }
        return;
    }

    static synthetic void z(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p0, android.accessibilityservice.AccessibilityService p1, android.view.accessibility.AccessibilityNodeInfo p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.y(p1, p2);
        return;
    }

    public final boolean C()
    {
        return this.g;
    }

    public final boolean D()
    {
        return this.k;
    }

    public final boolean E()
    {
        return this.o;
    }

    public final kotlinx.coroutines.flow.SharedFlow F()
    {
        return this.i;
    }

    public final boolean I()
    {
        if (this.u < 10) {
            return 0;
        } else {
            return 1;
        }
    }

    public final long J()
    {
        return this.t;
    }

    public final Object S(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.access$getDetectDispatcher(), new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$d(this, 0), p4);
    }

    public final void T()
    {
        kotlinx.coroutines.BuildersKt.launch$default(this.v, 0, 0, new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$e(this, 0), 3, 0);
        return;
    }

    public final Object W(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.access$getProbeDispatcher(), new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$f(this, 0), p4);
    }

    public final void X()
    {
        kotlinx.coroutines.BuildersKt.launch$default(this.v, 0, 0, new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$g(this, 0), 3, 0);
        return;
    }

    public void a(android.accessibilityservice.AccessibilityService p14, android.view.accessibility.AccessibilityEvent p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "event");
        if (this.k) {
            com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b v0_12 = p15.getEventType();
            if (v0_12 == 32) {
                android.accessibilityservice.AccessibilityService v2_1;
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b v0_1 = p15.getClassName();
                if (!this.g) {
                    v2_1 = "";
                } else {
                    android.accessibilityservice.AccessibilityService v2_2 = p15.getText();
                    android.view.accessibility.AccessibilityNodeInfo v3_1 = new StringBuilder();
                    v3_1.append(" text=");
                    v3_1.append(v2_2);
                    v2_1 = v3_1.toString();
                }
                android.view.accessibility.AccessibilityNodeInfo v3_3 = new StringBuilder();
                v3_3.append("AssistReply [Detect] [WINDOW] class=");
                v3_3.append(v0_1);
                v3_3.append(v2_1);
                com.yunke.util.j.d(v3_3.toString());
                return;
            } else {
                if (v0_12 == 2048) {
                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b v0_4 = p15.getClassName();
                    if (v0_4 != null) {
                        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b v0_6 = v0_4.toString();
                        if ((v0_6 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_6, "androidx.recyclerview.widget.RecyclerView"))) {
                            kotlinx.coroutines.BuildersKt.launch$default(this.v, 0, 0, new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$c(this, p14, p15.getSource(), 0), 3, 0);
                        }
                    }
                } else {
                    if (v0_12 == 4096) {
                        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b v0_9 = p15.getClassName();
                        if (v0_9 != null) {
                            com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b v0_10 = v0_9.toString();
                            if ((v0_10 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_10, "androidx.recyclerview.widget.RecyclerView"))) {
                                kotlinx.coroutines.BuildersKt.launch$default(this.v, 0, 0, new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b(this, p14, p15.getSource(), p15.getFromIndex(), p15.getToIndex(), p15.getItemCount(), 0), 3, 0);
                                return;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public java.util.Set b()
    {
        return this.b;
    }

    public final void d0(boolean p1)
    {
        this.g = p1;
        return;
    }

    public final void e0(boolean p1)
    {
        this.k = p1;
        return;
    }

    public final void f0(boolean p1)
    {
        this.o = p1;
        return;
    }

    public final void g0(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "title");
        kotlinx.coroutines.BuildersKt.launch$default(this.v, 0, 0, new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$h(p8, this, 0), 3, 0);
        return;
    }

    public String getPackageName()
    {
        return this.c;
    }
}
