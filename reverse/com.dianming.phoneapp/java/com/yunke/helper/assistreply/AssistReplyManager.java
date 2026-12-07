package com.yunke.helper.assistreply;
public final class AssistReplyManager {
    private static final com.yunke.helper.assistreply.repository.AssistAiRepository A = None;
    private static final com.yunke.helper.assistreply.timeline.SuggestionTimeline B = None;
    private static int C = 0;
    private static kotlinx.coroutines.Job D = None;
    private static int E = 0;
    private static final android.os.Handler F = None;
    private static volatile android.content.Context G = None;
    private static volatile boolean H = False;
    private static final kotlinx.coroutines.flow.MutableStateFlow I = None;
    private static final kotlinx.coroutines.flow.StateFlow J = None;
    private static final java.util.Set K = None;
    public static final int L = 0;
    public static final com.yunke.helper.assistreply.AssistReplyManager a = None;
    private static final String b = "AssistReply";
    private static final String c = "com.tencent.mm";
    private static final int d = 5;
    private static final long e = 300;
    private static final int f = 3;
    private static final long g = 300;
    private static final int h = 3;
    private static final int i = 5;
    private static final kotlinx.coroutines.ExecutorCoroutineDispatcher j;
    private static final kotlinx.coroutines.CoroutineScope k;
    private static final kotlinx.coroutines.CoroutineScope l;
    private static final com.yunke.helper.assistreply.session.StartChecker m;
    private static com.yunke.helper.assistreply.session.AssistSession n;
    private static com.yunke.helper.assistreply.session.CurrentScreen o;
    private static com.yunke.helper.assistreply.session.AssistSessionState p;
    private static String q;
    private static kotlinx.coroutines.Job r;
    private static com.yunke.helper.assistreply.session.AssistSessionState s;
    private static String t;
    private static boolean u;
    private static boolean v;
    private static boolean w;
    private static boolean x;
    private static final java.util.LinkedHashMap y;
    private static com.yunke.helper.assistreply.session.ConversationState z;

    static AssistReplyManager()
    {
        com.yunke.helper.assistreply.AssistReplyManager.a = new com.yunke.helper.assistreply.AssistReplyManager();
        int v0_19 = java.util.concurrent.Executors.newSingleThreadExecutor(new com.yunke.helper.assistreply.f());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "newSingleThreadExecutor …ply { isDaemon = true } }");
        int v0_2 = kotlinx.coroutines.ExecutorsKt.from(v0_19);
        com.yunke.helper.assistreply.AssistReplyManager.j = v0_2;
        kotlinx.coroutines.CoroutineExceptionHandler$Key v3_1 = kotlinx.coroutines.CoroutineExceptionHandler.Key;
        kotlinx.coroutines.CoroutineScope v4_2 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(v0_2).plus(new com.yunke.helper.assistreply.AssistReplyManager$special$$inlined$CoroutineExceptionHandler$1(v3_1)));
        com.yunke.helper.assistreply.AssistReplyManager.k = v4_2;
        com.yunke.helper.assistreply.AssistReplyManager.l = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain()).plus(new com.yunke.helper.assistreply.AssistReplyManager$special$$inlined$CoroutineExceptionHandler$2(v3_1)));
        com.yunke.helper.assistreply.AssistReplyManager.m = new com.yunke.helper.assistreply.session.StartChecker();
        com.yunke.helper.assistreply.AssistReplyManager.o = new com.yunke.helper.assistreply.session.CurrentScreen(0, com.yunke.helper.assistreply.session.ScreenType.d, 0, 0, 8, 0);
        com.yunke.helper.assistreply.AssistReplyManager.y = new java.util.LinkedHashMap();
        com.yunke.helper.assistreply.AssistReplyManager.A = com.yunke.helper.assistreply.repository.RealAssistAiRepository.a;
        com.yunke.helper.assistreply.AssistReplyManager.B = new com.yunke.helper.assistreply.timeline.SuggestionTimeline();
        com.yunke.helper.assistreply.AssistReplyManager.F = new android.os.Handler(android.os.Looper.getMainLooper());
        int v0_21 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.assistreply.model.AssistUiState(0, 0, 0, 0, 0, 31, 0));
        com.yunke.helper.assistreply.AssistReplyManager.I = v0_21;
        com.yunke.helper.assistreply.AssistReplyManager.J = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_21);
        kotlinx.coroutines.BuildersKt.launch$default(v4_2, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$a(0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(v4_2, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$b(0), 3, 0);
        com.yunke.helper.assistreply.AssistReplyManager.K = kotlin.collections.SetsKt.setOf(new com.yunke.helper.assistreply.session.AssistSessionState[] {com.yunke.helper.assistreply.session.AssistSessionState.a, com.yunke.helper.assistreply.session.AssistSessionState.l}));
        com.yunke.helper.assistreply.AssistReplyManager.L = 8;
        return;
    }

    private AssistReplyManager()
    {
        return;
    }

    public static final synthetic void A(com.yunke.helper.assistreply.AssistReplyManager p0, kotlin.jvm.functions.Function0 p1)
    {
        p0.u0(p1);
        return;
    }

    private final Object A0(boolean p17, kotlin.coroutines.Continuation p18)
    {
        String v2_2;
        if (!(p18 instanceof com.yunke.helper.assistreply.AssistReplyManager$z)) {
            v2_2 = new com.yunke.helper.assistreply.AssistReplyManager$z(this, p18);
        } else {
            v2_2 = ((com.yunke.helper.assistreply.AssistReplyManager$z) p18);
            Object v3_2 = ((com.yunke.helper.assistreply.AssistReplyManager$z) p18).c;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$z) p18).c = (v3_2 - -2147483648);
            }
        }
        boolean v7;
        Object v1_7 = v2_2.a;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.assistreply.AssistReplyManager v4_0 = v2_2.c;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_7);
            Object v1_8 = com.yunke.helper.assistreply.AssistReplyManager.r;
            if (v1_8 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_8, 0, 1, 0);
            }
            boolean v6_1;
            com.yunke.helper.assistreply.AssistReplyManager.r = 0;
            Object v1_9 = com.yunke.helper.assistreply.AssistReplyManager.p;
            v7 = 0;
            if (v1_9 != com.yunke.helper.assistreply.session.AssistSessionState.g) {
                v6_1 = 0;
            } else {
                v6_1 = 1;
            }
            if (!v6_1) {
                if (v1_9 == null) {
                    v1_9 = com.yunke.helper.assistreply.session.AssistSessionState.f;
                }
            } else {
                v1_9 = com.yunke.helper.assistreply.session.AssistSessionState.f;
            }
            com.yunke.helper.assistreply.aggregate.TriggerSource v8_0 = "已就位，新消息一到就更新建议";
            if (!v6_1) {
                int v9_0 = com.yunke.helper.assistreply.AssistReplyManager.q;
                if (v9_0 != 0) {
                    v8_0 = v9_0;
                }
            }
            void v0_1 = this.F0(v1_9, v8_0);
            if (v6_1) {
                boolean v6_2 = com.yunke.helper.assistreply.AssistReplyManager.z;
                if (v6_2) {
                    boolean v6_3 = v6_2.a();
                    if (v6_3) {
                        v6_3.k(com.yunke.helper.assistreply.aggregate.TriggerSource.b);
                    }
                }
            }
            boolean v6_6;
            com.yunke.helper.assistreply.AssistReplyManager.p = 0;
            com.yunke.helper.assistreply.AssistReplyManager.q = 0;
            com.yunke.helper.assistreply.AssistReplyManager.s = 0;
            com.yunke.helper.assistreply.AssistReplyManager.t = 0;
            com.yunke.helper.assistreply.AssistReplyManager.u = 0;
            com.yunke.helper.assistreply.AssistReplyManager.v = 0;
            com.yunke.helper.assistreply.AssistReplyManager.w = 0;
            com.yunke.helper.assistreply.AssistReplyManager v4_3 = new StringBuilder();
            v4_3.append("AssistReply [SUSPEND] 续上：回到同一会话，恢复 ");
            v4_3.append(v1_9);
            com.yunke.util.j.d(v4_3.toString());
            com.yunke.helper.assistreply.AssistReplyManager v4_5 = com.yunke.helper.assistreply.AssistReplyManager.I;
            boolean v6_5 = v4_5.getValue();
            if (!p17) {
                v6_6 = com.yunke.helper.assistreply.model.PanelForm.b;
            } else {
                v6_6 = com.yunke.helper.assistreply.model.PanelForm.a;
            }
            v4_5.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v6_5), 0, 0, v6_6, 0, 0, 11, 0));
            void v0_2 = v0_1.z0();
            com.yunke.helper.assistreply.AssistReplyManager v4_7 = com.yunke.helper.assistreply.session.AssistSessionState.d;
            if (v1_9 == v4_7) {
                v0_2.D0();
            }
            if ((!com.yunke.helper.assistreply.AssistReplyManager.x) || (v1_9 == v4_7)) {
                Object v1_10 = 0;
            } else {
                v1_10 = 1;
            }
            com.yunke.helper.assistreply.AssistReplyManager.x = 0;
            if (v1_10 != null) {
                Object v1_11 = com.yunke.helper.assistreply.AssistReplyManager.z;
                if (v1_11 != null) {
                    v2_2.c = 1;
                    v1_7 = com.yunke.helper.assistreply.AssistReplyManager.a.L0(v1_11, v2_2);
                    if (v1_7 != v3_1) {
                        v7 = ((Boolean) v1_7).booleanValue();
                    } else {
                        return v3_1;
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v1_7);
            }
        }
        if (v7) {
            com.yunke.util.j.d("AssistReply [SWITCH] 续上增量问已触发（群绕道返回补问）");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public static final synthetic Object B(com.yunke.helper.assistreply.AssistReplyManager p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    static synthetic Object B0(com.yunke.helper.assistreply.AssistReplyManager p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.A0(p1, p2);
    }

    public static final synthetic Object C(com.yunke.helper.assistreply.AssistReplyManager p0, com.yunke.helper.assistreply.aggregate.GenerationTrigger p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x0(p1, p2);
    }

    private final void C0(kotlin.jvm.functions.Function0 p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            com.yunke.helper.assistreply.AssistReplyManager.F.post(new com.yunke.helper.assistreply.AssistReplyManager$runOnMain$1(p3));
            return;
        } else {
            p3.invoke();
            return;
        }
    }

    public static final synthetic Object D(com.yunke.helper.assistreply.AssistReplyManager p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.A0(p1, p2);
    }

    private final void D0()
    {
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$a0(0), 3, 0);
        return;
    }

    public static final synthetic void E(int p0)
    {
        com.yunke.helper.assistreply.AssistReplyManager.E = p0;
        return;
    }

    public static final synthetic void F(boolean p0)
    {
        com.yunke.helper.assistreply.AssistReplyManager.v = p0;
        return;
    }

    private final void F0(com.yunke.helper.assistreply.session.AssistSessionState p14, String p15)
    {
        com.yunke.helper.assistreply.model.AssistUiState v0_0 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if (v0_0 != null) {
            String v14_1 = com.yunke.helper.assistreply.session.AssistSession.j(v0_0, 0, 0, 0, p14, 0, 0, 0, 0, 247, 0);
            if (v14_1 != null) {
                com.yunke.helper.assistreply.AssistReplyManager.n = v14_1;
                String v14_2 = com.yunke.helper.assistreply.AssistReplyManager.I;
                v14_2.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v14_2.getValue()), p14, p15, 0, 0, 0, 28, 0));
                String v14_4 = new StringBuilder();
                v14_4.append("AssistReply ===== STATE ===== ");
                v14_4.append(p14);
                com.yunke.util.j.d(v14_4.toString());
            }
        }
        return;
    }

    public static final synthetic void G(boolean p0)
    {
        com.yunke.helper.assistreply.AssistReplyManager.u = p0;
        return;
    }

    private final void G0()
    {
        this.u0(com.yunke.helper.assistreply.AssistReplyManager$c0.a);
        return;
    }

    public static final synthetic Object H(com.yunke.helper.assistreply.AssistReplyManager p0, com.yunke.helper.assistreply.session.ConversationState p1, kotlin.coroutines.Continuation p2)
    {
        return p0.L0(p1, p2);
    }

    public static final synthetic Object I(com.yunke.helper.assistreply.AssistReplyManager p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.M0(p1, p2);
    }

    private final void I0()
    {
        kotlinx.coroutines.Job v0_0 = com.yunke.helper.assistreply.AssistReplyManager.D;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        com.yunke.helper.assistreply.AssistReplyManager.D = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$e0(0), 3, 0);
        return;
    }

    private final void J(com.yunke.helper.assistreply.session.StartCheckResult$Proceed p3)
    {
        String v0_4;
        String v0_0 = p3.f();
        if (v0_0 == null) {
            v0_4 = 0;
        } else {
            v0_4 = kotlin.jvm.internal.Intrinsics.areEqual(v0_0.n(), Boolean.TRUE);
        }
        if (v0_4 == null) {
            if (!p3.e()) {
                this.F0(com.yunke.helper.assistreply.session.AssistSessionState.e, "已就位，客户发言后开始更新建议");
                com.yunke.util.j.d("AssistReply [CHECK] 无客户消息 → 等待态（AC-36：空上下文守卫）");
                return;
            } else {
                this.F0(com.yunke.helper.assistreply.session.AssistSessionState.e, "已就位，你发送消息后开始更新建议");
                com.yunke.util.j.d("AssistReply [CHECK] 方向=自己 → 等待态（AC-32：你发送消息后静默 2s 上传）");
                return;
            }
        } else {
            this.F0(com.yunke.helper.assistreply.session.AssistSessionState.f, "已就位，新消息一到就更新建议");
            com.yunke.util.j.d("AssistReply [CHECK] 方向=客户 → READY，立即首轮（INITIAL 触发）");
            String v3_8 = com.yunke.helper.assistreply.AssistReplyManager.z;
            if (v3_8 != null) {
                v3_8.a().g(com.yunke.helper.assistreply.aggregate.TriggerSource.a, v3_8.e().f());
            }
            return;
        }
    }

    private final void J0(com.yunke.helper.assistreply.session.AssistSession p18, com.yunke.helper.assistreply.context.AiContext p19, com.yunke.helper.assistreply.aggregate.GenerationTrigger p20, String p21, String p22, java.util.List p23)
    {
        int v5_0;
        com.yunke.helper.assistreply.AssistReplyManager$f0 v1_0 = p23;
        if (p21 != null) {
            v5_0 = p21;
        } else {
            int v2_8 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "randomUUID().toString()");
            v5_0 = v2_8;
        }
        int v2_3;
        int v6_1 = p18.n();
        int v2_1 = com.yunke.helper.assistreply.AssistReplyManager.z;
        if (v2_1 == 0) {
            v2_3 = 0;
        } else {
            int v2_2 = v2_1.e();
            if (v2_2 == 0) {
            } else {
                v2_3 = v2_2.c();
            }
        }
        String v8_0 = v2_3;
        int v2_4 = p20.g();
        boolean v10_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_4, 10));
        int v2_5 = v2_4.iterator();
        while (v2_5.hasNext()) {
            v10_1.add(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v2_5.next()).k());
        }
        int v2_6 = new com.yunke.helper.assistreply.repository.AiGenerateRequest(v5_0, v6_1, p22, v8_0, v10_1, p19);
        if (p21 == null) {
            int v6_2 = p18.n();
            String v8_1 = p20.i();
            java.util.List v9 = p20.g();
            boolean v10_2 = p20.j();
            boolean v11_1 = p20.h();
            long v13 = System.currentTimeMillis();
            if (p23 == 0) {
                v1_0 = kotlin.collections.CollectionsKt.emptyList();
            }
            com.yunke.helper.assistreply.AssistReplyManager.B.b(new com.yunke.helper.assistreply.timeline.Suggestion(v5_0, v6_2, p22, v8_1, v9, v10_2, v11_1, "", v13, com.yunke.helper.assistreply.timeline.SuggestionStatus.b, v1_0));
        } else {
            int v3_8 = com.yunke.helper.assistreply.AssistReplyManager.B;
            v3_8.h(p21);
            if (p23 != 0) {
                v3_8.k(p21, p23);
            }
        }
        kotlinx.coroutines.CoroutineScope v0_4;
        com.yunke.helper.assistreply.AssistReplyManager.C = (com.yunke.helper.assistreply.AssistReplyManager.C + 1);
        this.F0(com.yunke.helper.assistreply.session.AssistSessionState.h, "生成中");
        com.yunke.helper.assistreply.AssistReplyManager$f0 v1_6 = p20.i();
        if (p21 == null) {
            v0_4 = "append";
        } else {
            v0_4 = "in-place";
        }
        int v3_12 = p20.g().size();
        int v6_4 = p19.n().size();
        StringBuilder v7_3 = new StringBuilder();
        v7_3.append("AssistReply [GEN] request requestId=");
        v7_3.append(v5_0);
        v7_3.append(" source=");
        v7_3.append(v1_6);
        v7_3.append(" mode=");
        v7_3.append(v0_4);
        v7_3.append(" basis=");
        v7_3.append(v3_12);
        v7_3.append("条 turns=");
        v7_3.append(v6_4);
        com.yunke.util.j.d(v7_3.toString());
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$f0(v2_6, v5_0, 0), 3, 0);
        return;
    }

    private final void K()
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.assistreply.AssistReplyManager.o.h(), "com.tencent.mm")) || (com.yunke.helper.assistreply.AssistReplyManager.o.i() == com.yunke.helper.assistreply.session.ScreenType.c)) {
            if (com.yunke.helper.assistreply.AssistReplyManager.o.h() != null) {
                com.yunke.helper.assistreply.AssistReplyManager.w = 1;
                com.yunke.helper.assistreply.AssistReplyManager.u = 0;
                com.yunke.helper.assistreply.AssistReplyManager.v = 0;
                this.N();
                String v0_7 = com.yunke.helper.assistreply.AssistReplyManager.o.h();
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("AssistReply [SUSPEND] 档位=离开微信(面板轻关,挂起即决) pkg=");
                v1_2.append(v0_7);
                com.yunke.util.j.d(v1_2.toString());
            }
            return;
        } else {
            String v0_9 = com.yunke.helper.assistreply.AssistReplyManager.I;
            v0_9.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v0_9.getValue()), 0, 0, com.yunke.helper.assistreply.model.PanelForm.b, 0, 0, 27, 0));
            this.z0();
            com.yunke.util.j.d("AssistReply [SUSPEND] 档位=微信内非聊天页(收回头部条,挂起即决)");
            return;
        }
    }

    static synthetic void K0(com.yunke.helper.assistreply.AssistReplyManager p7, com.yunke.helper.assistreply.session.AssistSession p8, com.yunke.helper.assistreply.context.AiContext p9, com.yunke.helper.assistreply.aggregate.GenerationTrigger p10, String p11, String p12, java.util.List p13, int p14, Object p15)
    {
        if ((p14 & 32) != 0) {
            p13 = 0;
        }
        p7.J0(p8, p9, p10, p11, p12, p13);
        return;
    }

    private final Object L0(com.yunke.helper.assistreply.session.ConversationState p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.assistreply.aggregate.TriggerSource v0_9;
        if (!(p14 instanceof com.yunke.helper.assistreply.AssistReplyManager$g0)) {
            v0_9 = new com.yunke.helper.assistreply.AssistReplyManager$g0(this, p14);
        } else {
            v0_9 = ((com.yunke.helper.assistreply.AssistReplyManager$g0) p14);
            StringBuilder v1_8 = ((com.yunke.helper.assistreply.AssistReplyManager$g0) p14).g;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$g0) p14).g = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.assistreply.aggregate.TriggerSource v14_10;
        Throwable v7_0;
        com.yunke.helper.assistreply.AssistReplyManager v8_1;
        com.yunke.helper.assistreply.aggregate.TriggerSource v14_6;
        String v2_13;
        Boolean v13_14;
        Throwable v7_3;
        String v2_15;
        com.yunke.helper.assistreply.aggregate.TriggerSource v14_1 = v0_9.e;
        StringBuilder v1_6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_3 = v0_9.g;
        try {
            if (v2_3 == null) {
                kotlin.ResultKt.throwOnFailure(v14_1);
                v7_0 = this;
                v14_6 = p13;
                v2_13 = 0;
                v13_14 = 0;
                if (v13_14 < 3) {
                    try {
                        String v2_19 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                        v0_9.a = v7_0;
                        v0_9.b = v14_6;
                        v0_9.c = 0;
                        v0_9.d = v13_14;
                        v0_9.g = 1;
                        String v2_20 = v2_19.S(v0_9);
                    } catch (String v2_21) {
                        v2_15 = v14_6;
                        com.yunke.helper.assistreply.aggregate.TriggerSource v14_8 = v2_21;
                        v14_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v14_8));
                        v8_1 = v7_0;
                        v7_3 = v2_15;
                        if (kotlin.Result.isFailure-impl(v14_10)) {
                            v14_10 = 0;
                        }
                        v2_13 = ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) v14_10);
                        if (v2_13 != null) {
                            v14_6 = v7_3;
                        } else {
                            if (v13_14 < 2) {
                                v0_9.a = v8_1;
                                v0_9.b = v7_3;
                                v0_9.c = v2_13;
                                v0_9.d = v13_14;
                                v0_9.g = 2;
                                if (kotlinx.coroutines.DelayKt.delay(300, v0_9) == v1_6) {
                                    return v1_6;
                                } else {
                                    v14_6 = v7_3;
                                    v7_0 = v8_1;
                                    v13_14++;
                                }
                            }
                        }
                    }
                    if (v2_20 != v1_6) {
                        v2_15 = v14_6;
                        v14_1 = v2_20;
                        v14_10 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) v14_1));
                    }
                }
            } else {
                if (v2_3 == 1) {
                    v13_14 = v0_9.d;
                    v2_15 = ((com.yunke.helper.assistreply.session.ConversationState) v0_9.b);
                    v7_0 = ((com.yunke.helper.assistreply.AssistReplyManager) v0_9.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v2_3 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v13_14 = v0_9.d;
                        v2_13 = ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) v0_9.c);
                        v7_3 = ((com.yunke.helper.assistreply.session.ConversationState) v0_9.b);
                        v8_1 = ((com.yunke.helper.assistreply.AssistReplyManager) v0_9.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    }
                }
            }
        } catch (com.yunke.helper.assistreply.aggregate.TriggerSource v14_8) {
        }
        if (v2_13 != null) {
            Boolean v13_18 = com.yunke.helper.assistreply.context.SessionContext.c.a(v2_13.j());
            com.yunke.helper.assistreply.aggregate.TriggerSource v0_13 = new java.util.ArrayList();
            Boolean v13_19 = v13_18.iterator();
            while (v13_19.hasNext()) {
                String v2_12;
                StringBuilder v1_7 = v13_19.next();
                String v2_10 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v1_7).j();
                if ((v2_10 != null) && (!kotlin.text.StringsKt.isBlank(v2_10))) {
                    v2_12 = 0;
                } else {
                    v2_12 = 1;
                }
                if (v2_12 == null) {
                    v0_13.add(v1_7);
                }
            }
            if (!v0_13.isEmpty()) {
                Boolean v13_3 = v14_6.e().f();
                StringBuilder v1_3 = new java.util.HashSet();
                Boolean v13_4 = v13_3.iterator();
                while (v13_4.hasNext()) {
                    v1_3.add(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v13_4.next()).k());
                }
                Boolean v13_6 = new java.util.ArrayList();
                com.yunke.helper.assistreply.aggregate.TriggerSource v0_1 = v0_13.iterator();
                while (v0_1.hasNext()) {
                    String v2_4 = v0_1.next();
                    if (!v1_3.contains(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v2_4).k())) {
                        v13_6.add(v2_4);
                    }
                }
                if (v13_6.isEmpty()) {
                    v14_6.a().k(com.yunke.helper.assistreply.aggregate.TriggerSource.b);
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    v14_6.e().a(v13_6);
                    com.yunke.helper.assistreply.aggregate.TriggerSource v0_4 = v13_6.size();
                    StringBuilder v1_5 = new StringBuilder();
                    v1_5.append("AssistReply [SWITCH] 增量问 ");
                    v1_5.append(v0_4);
                    v1_5.append("条（fireBacklog 立即触发，合并冻结窗）");
                    com.yunke.util.j.d(v1_5.toString());
                    v14_6.a().f(com.yunke.helper.assistreply.aggregate.TriggerSource.c, v13_6);
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                v14_6.a().k(com.yunke.helper.assistreply.aggregate.TriggerSource.b);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            com.yunke.util.j.d("AssistReply [SWITCH] WARN 读屏连续 3 次失败（页面过渡/锚点未可见），本轮增量问跳过——屏上增量已被 delegate 基线播种、不会再来 NewIncoming（错过；后续新消息照常）");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final void M(String p5)
    {
        com.yunke.helper.assistreply.session.ConversationState v0 = com.yunke.helper.assistreply.AssistReplyManager.z;
        if (v0 != null) {
            String v1_1 = v0.c();
            if (v1_1 != null) {
                com.yunke.helper.assistreply.AssistReplyManager.B.g(v1_1);
                String v1_2 = kotlin.text.StringsKt.take(v1_1, 8);
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("AssistReply [GEN] pending 卡撤销 req=");
                v2_1.append(v1_2);
                v2_1.append(" reason=");
                v2_1.append(p5);
                com.yunke.util.j.d(v2_1.toString());
            }
            v0.i(0);
            v0.d().clear();
            return;
        } else {
            return;
        }
    }

    private final Object M0(String p19, kotlin.coroutines.Continuation p20)
    {
        kotlin.coroutines.Continuation v2_5 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if (v2_5 != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p19, v2_5.m())) {
                com.yunke.helper.assistreply.session.AssistSessionState v3_0 = com.yunke.helper.assistreply.AssistReplyManager.z;
                com.yunke.helper.assistreply.session.ConversationState v5_4 = com.yunke.helper.assistreply.AssistReplyManager.r;
                if (v5_4 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v5_4, 0, 1, 0);
                }
                com.yunke.helper.assistreply.AssistReplyManager.r = 0;
                com.yunke.helper.assistreply.AssistReplyManager.p = 0;
                com.yunke.helper.assistreply.AssistReplyManager.q = 0;
                com.yunke.helper.assistreply.AssistReplyManager.s = 0;
                com.yunke.helper.assistreply.AssistReplyManager.t = 0;
                com.yunke.helper.assistreply.AssistReplyManager.w = 0;
                com.yunke.helper.assistreply.AssistReplyManager.u = 0;
                com.yunke.helper.assistreply.AssistReplyManager.v = 0;
                com.yunke.helper.assistreply.AssistReplyManager.x = 0;
                if ((v3_0 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0.f(), p19))) {
                    v3_0.a().j();
                    Object v0_15 = v3_0.g();
                    if (v0_15 != null) {
                        kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_15, 0, 1, 0);
                    }
                    Object v0_19;
                    v3_0.j(0);
                    Object v0_18 = com.yunke.helper.assistreply.AssistReplyManager$WhenMappings.a[v2_5.p().ordinal()];
                    if ((v0_18 == 1) || (v0_18 == 2)) {
                        v0_19 = com.yunke.helper.assistreply.session.AssistSessionState.e;
                    } else {
                        v0_19 = com.yunke.helper.assistreply.session.AssistSessionState.f;
                    }
                    v3_0.h(v0_19);
                }
                Object v0_20 = com.yunke.helper.assistreply.AssistReplyManager.y;
                boolean v15 = v0_20.containsKey(p19);
                if (!v15) {
                    v0_20.put(p19, this.j0(p19));
                }
                kotlin.coroutines.Continuation v2_10;
                com.yunke.helper.assistreply.session.AssistSessionState v3_5 = ((com.yunke.helper.assistreply.session.ConversationState) kotlin.collections.MapsKt.getValue(v0_20, p19));
                com.yunke.helper.assistreply.AssistReplyManager.z = v3_5;
                com.yunke.helper.assistreply.session.ConversationState v17 = v3_5;
                com.yunke.helper.assistreply.AssistReplyManager.n = com.yunke.helper.assistreply.session.AssistSession.j(v2_5, 0, p19, 0, 0, 0, 0, 0, 0, 253, 0);
                kotlinx.coroutines.flow.MutableStateFlow v10 = com.yunke.helper.assistreply.AssistReplyManager.I;
                v10.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v10.getValue()), 0, 0, 0, p19, 0, 7, 0));
                if (!v15) {
                    v2_10 = "首次到访";
                } else {
                    v2_10 = "切回";
                }
                com.yunke.helper.assistreply.session.ConversationState v5_1;
                com.yunke.helper.assistreply.session.AssistSessionState v3_8 = p19.hashCode();
                Object v0_0 = v0_20.size();
                if (!com.yunke.helper.assistreply.AssistReplyManager.H) {
                    v5_1 = "";
                } else {
                    com.yunke.helper.assistreply.session.ConversationState v5_3 = new StringBuilder();
                    v5_3.append(" title=");
                    v5_3.append(p19);
                    v5_1 = v5_3.toString();
                }
                StringBuilder v6_2 = new StringBuilder();
                v6_2.append("AssistReply [SWITCH] ");
                v6_2.append(v2_10);
                v6_2.append(" conv=#");
                v6_2.append(v3_8);
                v6_2.append(" 仓数=");
                v6_2.append(v0_0);
                v6_2.append(v5_1);
                com.yunke.util.j.d(v6_2.toString());
                try {
                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().g0(p19);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (Object v0_5) {
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
                }
                kotlin.coroutines.Continuation v2_3;
                Object v0_7 = v17.b();
                if (v17.b() != com.yunke.helper.assistreply.session.AssistSessionState.e) {
                    v2_3 = "已就位，新消息一到就更新建议";
                } else {
                    v2_3 = "已就位，客户发言后开始更新建议";
                }
                return this.F0(v0_7, v2_3).L0(v17, p20);
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final void N()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator.A(com.yunke.helper.assistreply.AssistOverlayCoordinator.a, 0, com.yunke.helper.assistreply.AssistReplyManager$d.a, 1, 0);
        return;
    }

    private final void Q()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator.A(com.yunke.helper.assistreply.AssistOverlayCoordinator.a, 0, com.yunke.helper.assistreply.AssistReplyManager$g.a, 1, 0);
        return;
    }

    private static final Thread R(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "assist-reply");
        v0_1.setDaemon(1);
        return v0_1;
    }

    public static synthetic void T(com.yunke.helper.assistreply.AssistReplyManager p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.S(p1, p2);
        return;
    }

    private final Object U(String p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.assistreply.AssistReplyManager.o = new com.yunke.helper.assistreply.session.CurrentScreen("com.tencent.mm", com.yunke.helper.assistreply.session.ScreenType.a, p13, 0, 8, 0);
        kotlin.Unit v13_10 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if (v13_10 != null) {
            kotlin.Unit v13_3;
            String v0_1 = com.yunke.helper.assistreply.session.AssistSessionState.i;
            if ((v13_10.p() == v0_1) || (com.yunke.helper.assistreply.AssistReplyManager.K.contains(v13_10.p()))) {
                v13_3 = 0;
            } else {
                this.p0();
                v13_3 = 1;
            }
            StringBuilder v14_3;
            StringBuilder v14_2 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if (v14_2 == null) {
                v14_3 = 0;
            } else {
                v14_3 = v14_2.p();
            }
            if (v14_3 == v0_1) {
                StringBuilder v14_4 = com.yunke.helper.assistreply.AssistReplyManager.I;
                if (!((com.yunke.helper.assistreply.model.AssistUiState) v14_4.getValue()).h()) {
                    v14_4.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v14_4.getValue()), 0, 0, 0, 0, 1, 15, 0));
                    v13_3 = 1;
                }
            }
            com.yunke.helper.assistreply.AssistReplyManager.x = 1;
            if (v13_3 != null) {
                kotlin.Unit v13_6 = p13.hashCode();
                StringBuilder v14_6 = new StringBuilder();
                v14_6.append("AssistReply [SWITCH] 进群=挂起 conv=#");
                v14_6.append(v13_6);
                com.yunke.util.j.d(v14_6.toString());
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final com.yunke.helper.assistreply.timeline.Suggestion W(String p4)
    {
        java.util.Iterator v0_4 = ((Iterable) com.yunke.helper.assistreply.AssistReplyManager.B.f().getValue()).iterator();
        while (v0_4.hasNext()) {
            com.yunke.helper.assistreply.timeline.Suggestion v1_0 = v0_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v1_0).t(), p4)) {
            }
            return ((com.yunke.helper.assistreply.timeline.Suggestion) v1_0);
        }
        v1_0 = 0;
        return ((com.yunke.helper.assistreply.timeline.Suggestion) v1_0);
    }

    private final void X()
    {
        String v0_1 = (com.yunke.helper.assistreply.AssistReplyManager.C - 1);
        com.yunke.helper.assistreply.AssistReplyManager.C = v0_1;
        if (v0_1 <= null) {
            String v0_2;
            com.yunke.helper.assistreply.AssistReplyManager.C = 0;
            String v0_6 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if (v0_6 == null) {
                v0_2 = 0;
            } else {
                v0_2 = v0_6.p();
            }
            if (v0_2 == com.yunke.helper.assistreply.session.AssistSessionState.h) {
                this.F0(com.yunke.helper.assistreply.session.AssistSessionState.f, "已就位，新消息一到就更新建议");
                com.yunke.util.j.d("AssistReply [GEN] 全部生成完成 → READY");
            }
        }
        return;
    }

    public static synthetic Thread a(Runnable p0)
    {
        return com.yunke.helper.assistreply.AssistReplyManager.R(p0);
    }

    public static synthetic void b(kotlin.jvm.functions.Function0 p0)
    {
        com.yunke.helper.assistreply.AssistReplyManager.v0(p0);
        return;
    }

    private final void b0(String p4, String p5)
    {
        android.os.Handler v0_1 = new StringBuilder();
        v0_1.append("AssistReply [ABNORMAL] ");
        v0_1.append(p4);
        v0_1.append(" → ENDED（异常恢复全表 P6-2）");
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.helper.assistreply.AssistReplyManager.f0(this, p4, 0, 2, 0);
        android.content.Context v4_1 = com.yunke.helper.assistreply.AssistReplyManager.G;
        if (v4_1 != null) {
            com.yunke.helper.assistreply.AssistReplyManager.F.post(new com.yunke.helper.assistreply.g(v4_1, p5));
            return;
        } else {
            return;
        }
    }

    public static synthetic void c(android.content.Context p0, String p1)
    {
        com.yunke.helper.assistreply.AssistReplyManager.c0(p0, p1);
        return;
    }

    private static final void c0(android.content.Context p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$ctx");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$toastText");
        try {
            com.yunke.common.util.a.c(p1, p2);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            return;
        } catch (Object v1_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
            return;
        }
    }

    public static final synthetic void d(com.yunke.helper.assistreply.AssistReplyManager p0, com.yunke.helper.assistreply.session.StartCheckResult$Proceed p1)
    {
        p0.J(p1);
        return;
    }

    private final Object d0(com.yunke.helper.accessibility.chatdetect.ChatPageProbe p17, long p18, kotlin.coroutines.Continuation p20)
    {
        if (p18 > 500) {
            int v4_4 = new StringBuilder();
            v4_4.append("AssistReply [Probe] 探针往返=");
            v4_4.append(p18);
            v4_4.append("ms（>500 detect 排队/binder 慢）");
            com.yunke.util.j.d(v4_4.toString());
        }
        if (p17 != null) {
            com.yunke.helper.assistreply.AssistReplyManager.E = 0;
            com.yunke.helper.assistreply.model.AssistUiState v5_7 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if (v5_7 != null) {
                com.yunke.helper.assistreply.session.AssistSessionState v7 = 0;
                if (p17.i() != null) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p17.i(), v5_7.m())) {
                        StringBuilder v2_9 = com.yunke.helper.assistreply.AssistReplyManager.n;
                        if (v2_9 != null) {
                            v7 = v2_9.p();
                        }
                        if (!p17.j()) {
                            if ((v7 != null) && (!com.yunke.helper.assistreply.AssistReplyManager.K.contains(v7))) {
                                StringBuilder v2_13 = p17.i();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_13);
                                String v0_22 = this.M0(v2_13, p20);
                                if (v0_22 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    return v0_22;
                                }
                            }
                        } else {
                            StringBuilder v2_15 = p17.i();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_15);
                            String v0_24 = this.U(v2_15, p20);
                            if (v0_24 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v0_24;
                            }
                        }
                    } else {
                        if (v5_7.p() != com.yunke.helper.assistreply.session.AssistSessionState.i) {
                            try {
                                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().T();
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (String v0_29) {
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_29));
                            }
                            this.k0(p17.g());
                        } else {
                            String v0_32 = com.yunke.helper.assistreply.AssistReplyManager.B0(this, 0, p20, 1, 0);
                            if (v0_32 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v0_32;
                            }
                        }
                    }
                } else {
                    void v1_1 = this.p0();
                    String v0_34 = com.yunke.helper.assistreply.AssistReplyManager.n;
                    if (v0_34 != null) {
                        v7 = v0_34.p();
                    }
                    if ((v7 != null) && ((v7 == com.yunke.helper.assistreply.session.AssistSessionState.i) && (kotlin.jvm.internal.Intrinsics.areEqual(p17.h(), "com.tencent.mm")))) {
                        String v0_3 = com.yunke.helper.assistreply.AssistReplyManager.I;
                        if ((((com.yunke.helper.assistreply.model.AssistUiState) v0_3.getValue()).i() == com.yunke.helper.assistreply.model.PanelForm.a) && ((!com.yunke.helper.assistreply.AssistReplyManager.u) || (!com.yunke.helper.assistreply.AssistReplyManager.v))) {
                            com.yunke.helper.assistreply.AssistReplyManager.u = 0;
                            com.yunke.helper.assistreply.AssistReplyManager.v = 0;
                            v0_3.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v0_3.getValue()), 0, 0, com.yunke.helper.assistreply.model.PanelForm.b, 0, 0, 27, 0));
                            v1_1 = v1_1.z0();
                            com.yunke.util.j.d("AssistReply [SUSPEND] 档位=微信内非聊天页(收回头部条,探针路)");
                        }
                    }
                    if ((v7 != null) && ((v7 == com.yunke.helper.assistreply.session.AssistSessionState.i) && ((p17.h() != null) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p17.h(), "com.tencent.mm")) && (!com.yunke.helper.assistreply.AssistReplyManager.w))))) {
                        com.yunke.helper.assistreply.AssistReplyManager.w = 1;
                        com.yunke.helper.assistreply.AssistReplyManager.u = 0;
                        v1_1.N();
                        String v0_10 = p17.h();
                        StringBuilder v2_4 = new StringBuilder();
                        v2_4.append("AssistReply [SUSPEND] 档位=离开微信(面板轻关,探针路) pkg=");
                        v2_4.append(v0_10);
                        com.yunke.util.j.d(v2_4.toString());
                    }
                }
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            String v0_15 = (com.yunke.helper.assistreply.AssistReplyManager.E + 1);
            com.yunke.helper.assistreply.AssistReplyManager.E = v0_15;
            if ((v0_15 >= 3) && (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.assistreply.AssistReplyManager.o.h(), "com.tencent.mm"))) {
                this.b0("无障碍服务停止", "辅助已结束");
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final synthetic Object e(com.yunke.helper.assistreply.AssistReplyManager p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.U(p1, p2);
    }

    private final void e0(String p14, boolean p15)
    {
        String v0_0 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if (v0_0 != null) {
            com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().e0(0);
            int v1_9 = com.yunke.helper.assistreply.AssistReplyManager.r;
            if (v1_9 != 0) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_9, 0, 1, 0);
            }
            com.yunke.helper.assistreply.AssistReplyManager.r = 0;
            int v1_1 = com.yunke.helper.assistreply.AssistReplyManager.y.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "conversations.values");
            int v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                com.yunke.helper.assistreply.model.AssistUiState v5_6 = ((com.yunke.helper.assistreply.session.ConversationState) v1_2.next());
                v5_6.a().d();
                com.yunke.helper.assistreply.model.AssistUiState v5_7 = v5_6.g();
                if (v5_7 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v5_7, 0, 1, 0);
                }
            }
            com.yunke.helper.assistreply.AssistReplyManager.y.clear();
            com.yunke.helper.assistreply.AssistReplyManager.z = 0;
            com.yunke.helper.assistreply.AssistReplyManager.B.c();
            com.yunke.helper.assistreply.AssistReplyManager.C = 0;
            int v1_6 = com.yunke.helper.assistreply.AssistReplyManager.D;
            if (v1_6 != 0) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_6, 0, 1, 0);
            }
            com.yunke.helper.assistreply.AssistReplyManager.D = 0;
            com.yunke.helper.assistreply.AssistReplyManager.p = 0;
            com.yunke.helper.assistreply.AssistReplyManager.q = 0;
            com.yunke.helper.assistreply.AssistReplyManager.s = 0;
            com.yunke.helper.assistreply.AssistReplyManager.t = 0;
            com.yunke.helper.assistreply.AssistReplyManager.u = 0;
            com.yunke.helper.assistreply.AssistReplyManager.v = 0;
            com.yunke.helper.assistreply.AssistReplyManager.w = 0;
            com.yunke.helper.assistreply.AssistReplyManager.x = 0;
            com.yunke.helper.assistreply.session.AssistSessionState v4_0 = com.yunke.helper.assistreply.session.AssistSessionState.l;
            com.yunke.helper.assistreply.AssistReplyManager.n = com.yunke.helper.assistreply.session.AssistSession.j(v0_0, 0, 0, 0, v4_0, 0, 0, 0, 0, 247, 0);
            if (p15 != null) {
                this.Q();
            }
            StringBuilder v15_1 = com.yunke.helper.assistreply.AssistReplyManager.I;
            v15_1.setValue(((com.yunke.helper.assistreply.model.AssistUiState) v15_1.getValue()).f(v4_0, "", com.yunke.helper.assistreply.model.PanelForm.a, 0, 0));
            StringBuilder v15_3 = new StringBuilder();
            v15_3.append("AssistReply [END] reason=");
            v15_3.append(p14);
            v15_3.append("（一期无小结；上下文/时间轴随销毁清空；✕ 路径 toast 由 end() 负责）");
            com.yunke.util.j.d(v15_3.toString());
            return;
        } else {
            return;
        }
    }

    public static final synthetic int f()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.E;
    }

    static synthetic void f0(com.yunke.helper.assistreply.AssistReplyManager p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.e0(p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.assistreply.session.ConversationState g()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.z;
    }

    private final Object g0(kotlin.coroutines.Continuation p22)
    {
        void v2_2;
        if (!(p22 instanceof com.yunke.helper.assistreply.AssistReplyManager$j)) {
            v2_2 = new com.yunke.helper.assistreply.AssistReplyManager$j(this, p22);
        } else {
            v2_2 = ((com.yunke.helper.assistreply.AssistReplyManager$j) p22);
            boolean v3_21 = ((com.yunke.helper.assistreply.AssistReplyManager$j) p22).e;
            if ((v3_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$j) p22).e = (v3_21 - -2147483648);
            }
        }
        try {
            void v2_11;
            String v6_7;
            boolean v3_0;
            android.content.Context v4_8;
            void v2_1;
            com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_11 = v2_2.c;
            boolean v3_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String v6_2 = 0;
            com.yunke.helper.accessibility.chatdetect.ChatPageInfo v7_0 = 0;
            switch (v2_2.e) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_11);
                    com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_58 = com.yunke.helper.assistreply.AssistReplyManager.G;
                    if (v0_58 == null) {
                        v4_8 = this;
                        if (v6_2 == null) {
                            com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_62 = kotlinx.coroutines.Dispatchers.getIO();
                            String v6_17 = new com.yunke.helper.assistreply.AssistReplyManager$l(0);
                            v2_2.a = v4_8;
                            v2_2.e = 2;
                            v0_11 = kotlinx.coroutines.BuildersKt.withContext(v0_62, v6_17, v2_2);
                            if (v0_11 != v3_5) {
                                String v6_19 = ((String) v0_11);
                                com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_63 = com.yunke.helper.assistreply.AssistReplyManager.n;
                                if ((v0_63 == null) || (com.yunke.helper.assistreply.AssistReplyManager.K.contains(v0_63.p()))) {
                                    try {
                                        com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_65 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                                        v2_2.a = v4_8;
                                        v2_2.b = v6_19;
                                        v2_2.e = 6;
                                        v0_11 = v0_65.S(v2_2);
                                    } catch (com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_3) {
                                        v2_1 = v4_8;
                                        v3_0 = v6_19;
                                        com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
                                        int v12_0 = v3_0;
                                        if (!kotlin.Result.isFailure-impl(v0_2)) {
                                            v7_0 = v0_2;
                                        }
                                        com.yunke.helper.accessibility.chatdetect.ChatPageInfo v7_1 = ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) v7_0);
                                        if (v7_1 != null) {
                                            com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_5 = com.yunke.helper.assistreply.AssistReplyManager.n;
                                            if ((v0_5 == null) || (com.yunke.helper.assistreply.AssistReplyManager.K.contains(v0_5.p()))) {
                                                if (!v7_1.l()) {
                                                    android.content.Context v4_2;
                                                    com.yunke.helper.assistreply.model.AssistUiState v10_0 = java.util.UUID.randomUUID().toString();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_0, "randomUUID().toString()");
                                                    com.yunke.helper.assistreply.session.AssistSession v9_1 = new com.yunke.helper.assistreply.session.AssistSession(v10_0, v7_1.h(), v12_0, com.yunke.helper.assistreply.session.AssistSessionState.c, 0, System.currentTimeMillis(), 0, 0);
                                                    com.yunke.helper.assistreply.AssistReplyManager.n = v9_1;
                                                    com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_12 = com.yunke.helper.assistreply.AssistReplyManager.I;
                                                    v0_12.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v0_12.getValue()), 0, 0, 0, v7_1.h(), 0, 23, 0));
                                                    com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_13 = v9_1.n();
                                                    boolean v3_8 = v7_1.h().hashCode();
                                                    if (!com.yunke.helper.assistreply.AssistReplyManager.H) {
                                                        v4_2 = "";
                                                    } else {
                                                        android.content.Context v4_3 = v7_1.h();
                                                        String v5_1 = new StringBuilder();
                                                        v5_1.append(" conversation=");
                                                        v5_1.append(v4_3);
                                                        v4_2 = v5_1.toString();
                                                    }
                                                    String v5_4 = new StringBuilder();
                                                    v5_4.append("AssistReply [SESSION] start sessionId=");
                                                    v5_4.append(v0_13);
                                                    v5_4.append(" conv=#");
                                                    v5_4.append(v3_8);
                                                    v5_4.append(v4_2);
                                                    com.yunke.util.j.d(v5_4.toString());
                                                    boolean v3_9 = v2_1.j0(v7_1.h());
                                                    com.yunke.helper.assistreply.AssistReplyManager.y.put(v3_9.f(), v3_9);
                                                    com.yunke.helper.assistreply.AssistReplyManager.z = v3_9;
                                                    try {
                                                        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().X();
                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                    } catch (com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_21) {
                                                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_21));
                                                    }
                                                    String v5_6;
                                                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().e0(1);
                                                    if (!v7_1.l()) {
                                                        v5_6 = "single";
                                                    } else {
                                                        v5_6 = "group";
                                                    }
                                                    com.yunke.helper.assistreply.AssistTrack.a.e(com.yunke.helper.assistreply.AssistReplyManager.G, v5_6, "menu");
                                                    void v2_4 = v2_1.G0();
                                                    v3_9.e().e(v7_1.j());
                                                    void v2_5 = v2_4.I0();
                                                    com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_28 = com.yunke.helper.assistreply.AssistReplyManager.m.a(v7_1);
                                                    if (!(v0_28 instanceof com.yunke.helper.assistreply.session.StartCheckResult$WaitForBottom)) {
                                                        if ((v0_28 instanceof com.yunke.helper.assistreply.session.StartCheckResult$Proceed)) {
                                                            v2_5.J(((com.yunke.helper.assistreply.session.StartCheckResult$Proceed) v0_28));
                                                        }
                                                    } else {
                                                        v2_5.F0(com.yunke.helper.assistreply.session.AssistSessionState.d, "请先回到最新对话，辅助才准确");
                                                        com.yunke.util.j.d("AssistReply [CHECK] NotAtLatest → 不开始，等滑到底自动开始");
                                                    }
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                    com.yunke.util.j.d("AssistReply [START] blocked: 群聊（一期不支持，菜单入口 Phase 5 不展示）");
                                                    return kotlin.Unit.INSTANCE;
                                                }
                                            } else {
                                                com.yunke.util.j.d("AssistReply [START] 挂起期间已有活会话（并发 start 让位）");
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                            com.yunke.util.j.d("AssistReply [START] blocked: 不在聊天页或聊天区被遮挡（敏感场景/服务未连接）");
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    }
                                    if (v0_11 != v3_5) {
                                        v2_1 = v4_8;
                                        v3_0 = v6_19;
                                        v0_2 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) v0_11));
                                    } else {
                                        return v3_5;
                                    }
                                } else {
                                    if (v0_63.p() != com.yunke.helper.assistreply.session.AssistSessionState.i) {
                                        void v2_7 = com.yunke.helper.assistreply.AssistReplyManager.I;
                                        v2_7.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v2_7.getValue()), 0, 0, com.yunke.helper.assistreply.model.PanelForm.a, 0, 0, 27, 0));
                                        com.yunke.helper.assistreply.AssistReplyManager.u = 1;
                                        v4_8.z0();
                                        com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_39 = v0_63.p();
                                        void v2_10 = new StringBuilder();
                                        v2_10.append("AssistReply [START] active session state=");
                                        v2_10.append(v0_39);
                                        v2_10.append(" → 确保面板展开");
                                        com.yunke.util.j.d(v2_10.toString());
                                    } else {
                                        v2_2.a = v4_8;
                                        v2_2.b = v0_63;
                                        v2_2.e = 3;
                                        String v6_6 = v4_8.w0(v2_2);
                                        if (v6_6 != v3_5) {
                                            v6_7 = v0_63;
                                            v0_11 = v6_6;
                                            com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_41 = ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v0_11);
                                            com.yunke.helper.assistreply.session.AssistSession v9_5 = com.yunke.helper.assistreply.AssistReplyManager.n;
                                            if ((v9_5 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(v9_5.n(), v6_7.n())) && (!com.yunke.helper.assistreply.AssistReplyManager.K.contains(v9_5.p())))) {
                                                if (v9_5.p() == com.yunke.helper.assistreply.session.AssistSessionState.i) {
                                                    String v5_7;
                                                    if (v0_41 == null) {
                                                        v5_7 = 0;
                                                    } else {
                                                        v5_7 = v0_41.i();
                                                    }
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_7, v9_5.m())) {
                                                        String v5_9;
                                                        if (v0_41 == null) {
                                                            v5_9 = 0;
                                                        } else {
                                                            v5_9 = v0_41.i();
                                                        }
                                                        if ((v5_9 == null) || (v0_41.j())) {
                                                            v4_8.z0();
                                                            com.yunke.util.j.d("AssistReply [START] SUSPENDED 态点菜单（群聊/非聊天页）：维持挂起仅露面板");
                                                        } else {
                                                            com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_43 = v0_41.i();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_43);
                                                            v2_2.a = v4_8;
                                                            v2_2.b = 0;
                                                            v2_2.e = 5;
                                                            if (v4_8.M0(v0_43, v2_2) != v3_5) {
                                                                v2_11 = v4_8;
                                                                com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_45 = com.yunke.helper.assistreply.AssistReplyManager.I;
                                                                v0_45.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v0_45.getValue()), 0, 0, com.yunke.helper.assistreply.model.PanelForm.a, 0, 0, 27, 0));
                                                                com.yunke.helper.assistreply.AssistReplyManager.u = 1;
                                                                v2_11.z0();
                                                                com.yunke.util.j.d("AssistReply [START] 挂起态点菜单（异私聊）→ 切换跟随");
                                                            } else {
                                                                return v3_5;
                                                            }
                                                        }
                                                    } else {
                                                        v2_2.a = 0;
                                                        v2_2.b = 0;
                                                        v2_2.e = 4;
                                                        if (v4_8.A0(1, v2_2) != v3_5) {
                                                        } else {
                                                            return v3_5;
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_49 = com.yunke.helper.assistreply.AssistReplyManager.I;
                                                    v0_49.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v0_49.getValue()), 0, 0, com.yunke.helper.assistreply.model.PanelForm.a, 0, 0, 27, 0));
                                                    com.yunke.helper.assistreply.AssistReplyManager.u = 1;
                                                    v4_8.z0();
                                                    com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_50 = v9_5.p();
                                                    void v2_16 = new StringBuilder();
                                                    v2_16.append("AssistReply [START] SUSPENDED 分支重试期间状态推进为 ");
                                                    v2_16.append(v0_50);
                                                    v2_16.append(" → 确保面板展开");
                                                    com.yunke.util.j.d(v2_16.toString());
                                                }
                                            } else {
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                            return v3_5;
                                        }
                                    }
                                }
                            } else {
                                return v3_5;
                            }
                        } else {
                            v4_8.b0("悬浮窗权限回收(start前置)", "悬浮窗权限被收回，辅助已结束");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        android.content.Context v4_11 = kotlinx.coroutines.Dispatchers.getIO();
                        com.yunke.helper.assistreply.session.AssistSession v9_9 = new com.yunke.helper.assistreply.AssistReplyManager$k(v0_58, 0);
                        v2_2.a = this;
                        v2_2.e = 1;
                        v0_11 = kotlinx.coroutines.BuildersKt.withContext(v4_11, v9_9, v2_2);
                        if (v0_11 != v3_5) {
                            v4_8 = this;
                            if ((((Boolean) v0_11).booleanValue() ^ 1) != 1) {
                            } else {
                                v6_2 = 1;
                            }
                        } else {
                            return v3_5;
                        }
                    }
                case 1:
                    v4_8 = ((com.yunke.helper.assistreply.AssistReplyManager) v2_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_11);
                    break;
                case 2:
                    v4_8 = ((com.yunke.helper.assistreply.AssistReplyManager) v2_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_11);
                    break;
                case 3:
                    android.content.Context v4_7 = ((com.yunke.helper.assistreply.session.AssistSession) v2_2.b);
                    String v6_15 = ((com.yunke.helper.assistreply.AssistReplyManager) v2_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_11);
                    v6_7 = v4_7;
                    v4_8 = v6_15;
                    break;
                case 4:
                    kotlin.ResultKt.throwOnFailure(v0_11);
                    break;
                case 5:
                    v2_11 = ((com.yunke.helper.assistreply.AssistReplyManager) v2_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_11);
                    break;
                case 6:
                    v3_0 = ((String) v2_2.b);
                    v2_1 = ((com.yunke.helper.assistreply.AssistReplyManager) v2_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_11);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (com.yunke.helper.assistreply.session.StartCheckResult$Proceed v0_3) {
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic com.yunke.helper.assistreply.repository.AssistAiRepository h()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.A;
    }

    public static final synthetic android.content.Context i()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.G;
    }

    public static final synthetic boolean j()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.H;
    }

    private final com.yunke.helper.assistreply.session.ConversationState j0(String p4)
    {
        return new com.yunke.helper.assistreply.session.ConversationState(p4, com.yunke.helper.assistreply.AssistReplyManager.k, com.yunke.helper.assistreply.AssistReplyManager$m.a);
    }

    public static final synthetic kotlinx.coroutines.CoroutineScope k()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.k;
    }

    private final void k0(boolean p7)
    {
        com.yunke.helper.assistreply.aggregate.MessageAggregator v0_0 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if (v0_0 != null) {
            com.yunke.helper.assistreply.aggregate.TriggerSource v1_0 = 1;
            if (p7 == null) {
                if (kotlin.collections.SetsKt.setOf(new com.yunke.helper.assistreply.session.AssistSessionState[] {com.yunke.helper.assistreply.session.AssistSessionState.d, com.yunke.helper.assistreply.session.AssistSessionState.e, com.yunke.helper.assistreply.session.AssistSessionState.f, com.yunke.helper.assistreply.session.AssistSessionState.g})).contains(v0_0.p())) {
                    com.yunke.helper.assistreply.AssistReplyManager.s = v0_0.p();
                    com.yunke.helper.assistreply.AssistReplyManager.t = ((com.yunke.helper.assistreply.model.AssistUiState) com.yunke.helper.assistreply.AssistReplyManager.I.getValue()).l();
                    com.yunke.helper.assistreply.session.AssistSessionState v7_9 = com.yunke.helper.assistreply.AssistReplyManager.z;
                    if (v7_9 != null) {
                        com.yunke.helper.assistreply.session.AssistSessionState v7_10 = v7_9.a();
                        if (v7_10 != null) {
                            v7_10.j();
                        }
                    }
                    com.yunke.helper.assistreply.session.AssistSessionState v7_11 = com.yunke.helper.assistreply.AssistReplyManager.z;
                    if (v7_11 != null) {
                        com.yunke.helper.assistreply.aggregate.MessageAggregator v0_1 = v7_11.g();
                        if (v0_1 != null) {
                            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_1, 0, 1, 0);
                        }
                        v7_11.j(0);
                    }
                    this.F0(com.yunke.helper.assistreply.session.AssistSessionState.k, "已自动暂停");
                    com.yunke.util.j.d("AssistReply [PAUSE] 聊天区锚点丢失 → 自动暂停（敏感场景，不算离开）");
                    com.yunke.helper.assistreply.AssistTrack.a.a(com.yunke.helper.assistreply.AssistReplyManager.G);
                }
            } else {
                if (v0_0.p() == com.yunke.helper.assistreply.session.AssistSessionState.k) {
                    com.yunke.helper.assistreply.aggregate.MessageAggregator v0_5 = com.yunke.helper.assistreply.session.AssistSessionState.g;
                    if (com.yunke.helper.assistreply.AssistReplyManager.s != v0_5) {
                        v1_0 = 0;
                    }
                    com.yunke.helper.assistreply.session.AssistSessionState v7_20;
                    com.yunke.helper.assistreply.session.AssistSessionState v7_18 = com.yunke.helper.assistreply.AssistReplyManager.s;
                    if (v7_18 != null) {
                        v7_20 = com.yunke.helper.assistreply.AssistReplyManager$WhenMappings.a[v7_18.ordinal()];
                    } else {
                        v7_20 = -1;
                    }
                    com.yunke.helper.assistreply.session.AssistSessionState v7_21;
                    if (v7_20 != 3) {
                        v7_21 = com.yunke.helper.assistreply.AssistReplyManager.s;
                        if (v7_21 == null) {
                            v7_21 = com.yunke.helper.assistreply.session.AssistSessionState.f;
                        }
                    } else {
                        v7_21 = com.yunke.helper.assistreply.session.AssistSessionState.f;
                    }
                    String v4_1 = "已就位，新消息一到就更新建议";
                    if (com.yunke.helper.assistreply.AssistReplyManager.s != v0_5) {
                        com.yunke.helper.assistreply.aggregate.MessageAggregator v0_6 = com.yunke.helper.assistreply.AssistReplyManager.t;
                        if (v0_6 != null) {
                            v4_1 = v0_6;
                        }
                    }
                    this.F0(v7_21, v4_1);
                    if (v1_0 != null) {
                        com.yunke.helper.assistreply.aggregate.MessageAggregator v0_7 = com.yunke.helper.assistreply.AssistReplyManager.z;
                        if (v0_7 != null) {
                            com.yunke.helper.assistreply.aggregate.MessageAggregator v0_8 = v0_7.a();
                            if (v0_8 != null) {
                                v0_8.k(com.yunke.helper.assistreply.aggregate.TriggerSource.b);
                            }
                        }
                    }
                    com.yunke.helper.assistreply.AssistReplyManager.s = 0;
                    com.yunke.helper.assistreply.AssistReplyManager.t = 0;
                    com.yunke.helper.assistreply.aggregate.MessageAggregator v0_10 = new StringBuilder();
                    v0_10.append("AssistReply [PAUSE] 锚点回归，恢复 ");
                    v0_10.append(v7_21);
                    com.yunke.util.j.d(v0_10.toString());
                    if (v7_21 == com.yunke.helper.assistreply.session.AssistSessionState.d) {
                        this.D0();
                        return;
                    }
                }
            }
        }
        return;
    }

    public static final synthetic com.yunke.helper.assistreply.session.AssistSession l()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.n;
    }

    private final Object l0(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent p3, kotlin.coroutines.Continuation p4)
    {
        if (com.yunke.helper.assistreply.AssistReplyManager.n != null) {
            if (!(p3 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged)) {
                if (!(p3 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming)) {
                    if (!(p3 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewOutgoing)) {
                        if (!(p3 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged)) {
                            if (!(p3 instanceof com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(p3, com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$LeftChat.b)) {
                                    this.p0();
                                }
                            } else {
                                this.k0(((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$AnchorsChanged) p3).d());
                            }
                            return kotlin.Unit.INSTANCE;
                        } else {
                            kotlin.Unit v3_8 = this.t0(((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ViewportChanged) p3).d().m(), p4);
                            if (v3_8 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v3_8;
                            }
                        }
                    } else {
                        kotlin.Unit v3_12 = this.r0(((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewOutgoing) p3).a(), ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewOutgoing) p3).c(), p4);
                        if (v3_12 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v3_12;
                        }
                    }
                } else {
                    kotlin.Unit v3_16 = this.q0(((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming) p3).g(), ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming) p3).f(), ((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$NewIncoming) p3).h(), p4);
                    if (v3_16 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        return v3_16;
                    }
                }
            } else {
                kotlin.Unit v3_19 = this.m0(((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged) p3), p4);
                if (v3_19 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v3_19;
                }
            }
        } else {
            kotlin.Unit v3_23 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(p3.getClass()).getSimpleName();
            com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$LeftChat v4_8 = new StringBuilder();
            v4_8.append("AssistReply [EVENT] no session, ignored: ");
            v4_8.append(v3_23);
            com.yunke.util.j.d(v4_8.toString());
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final synthetic com.yunke.helper.assistreply.session.StartChecker m()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.m;
    }

    private final Object m0(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.assistreply.AssistReplyManager.o = new com.yunke.helper.assistreply.session.CurrentScreen("com.tencent.mm", com.yunke.helper.assistreply.session.ScreenType.a, p9.e(), 0, 8, 0);
        int v0_1 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if (v0_1 != 0) {
            if (!p9.f()) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p9.e(), v0_1.m())) {
                    if (!com.yunke.helper.assistreply.AssistReplyManager.K.contains(v0_1.p())) {
                        kotlin.Unit v9_2 = this.M0(p9.e(), p10);
                        if (v9_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v9_2;
                        }
                    }
                } else {
                    if (v0_1.p() == com.yunke.helper.assistreply.session.AssistSessionState.i) {
                        kotlin.Unit v9_7 = com.yunke.helper.assistreply.AssistReplyManager.B0(this, 0, p10, 1, 0);
                        if (v9_7 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v9_7;
                        }
                    }
                }
                return kotlin.Unit.INSTANCE;
            } else {
                kotlin.Unit v9_10 = this.U(p9.e(), p10);
                if (v9_10 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v9_10;
                }
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow n()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.I;
    }

    private final void n0(String p8, com.yunke.helper.assistreply.repository.AiGenerateChunk p9)
    {
        if (!(p9 instanceof com.yunke.helper.assistreply.repository.AiGenerateChunk$Delta)) {
            if (!(p9 instanceof com.yunke.helper.assistreply.repository.AiGenerateChunk$Done)) {
                if ((p9 instanceof com.yunke.helper.assistreply.repository.AiGenerateChunk$Error)) {
                    com.yunke.helper.assistreply.AssistReplyManager.B.d(p8);
                    int v0_1 = ((com.yunke.helper.assistreply.repository.AiGenerateChunk$Error) p9).e();
                    String v9_1 = ((com.yunke.helper.assistreply.repository.AiGenerateChunk$Error) p9).f();
                    com.yunke.helper.assistreply.AssistTrack v1_2 = new StringBuilder();
                    v1_2.append("AssistReply [SUGGEST] ✗");
                    v1_2.append(p8);
                    v1_2.append(" 失败 code=");
                    v1_2.append(v0_1);
                    v1_2.append(" ");
                    v1_2.append(v9_1);
                    v1_2.append("（旧建议保留，产品§十）");
                    com.yunke.util.j.d(v1_2.toString());
                    this.X();
                }
            } else {
                android.content.Context v2_2;
                com.yunke.helper.assistreply.AssistReplyManager.B.e(p8);
                String v9_3 = this.W(p8);
                int v0_3 = 0;
                if (v9_3 == null) {
                    v2_2 = 0;
                } else {
                    android.content.Context v2_1 = v9_3.p();
                    if (v2_1 == null) {
                    } else {
                        v2_2 = v2_1.length();
                    }
                }
                int v5_0;
                long v3_1 = new StringBuilder();
                v3_1.append("AssistReply [SUGGEST] ✓");
                v3_1.append(p8);
                v3_1.append(" 完成 共");
                v3_1.append(v2_2);
                v3_1.append("字");
                com.yunke.util.j.d(v3_1.toString());
                long v3_2 = System.currentTimeMillis();
                if (v9_3 == null) {
                    v5_0 = System.currentTimeMillis();
                } else {
                    v5_0 = v9_3.r();
                }
                int v5_1;
                long v3_3 = (v3_2 - v5_0);
                if (v9_3 == null) {
                    v5_1 = 0;
                } else {
                    java.util.List v8_9 = v9_3.p();
                    if (v8_9 == null) {
                    } else {
                        v5_1 = v8_9.length();
                    }
                }
                if (v9_3 != null) {
                    java.util.List v8_11 = v9_3.o();
                    if (v8_11 != null) {
                        v0_3 = v8_11.size();
                    }
                }
                com.yunke.helper.assistreply.AssistTrack.a.g(com.yunke.helper.assistreply.AssistReplyManager.G, v3_3, v5_1, v0_3);
                this.X();
                return;
            }
        } else {
            com.yunke.helper.assistreply.AssistReplyManager.B.a(p8, ((com.yunke.helper.assistreply.repository.AiGenerateChunk$Delta) p9).d());
            if (com.yunke.helper.assistreply.AssistReplyManager.H) {
                String v9_7 = ((com.yunke.helper.assistreply.repository.AiGenerateChunk$Delta) p9).d().length();
                android.content.Context v2_6 = new StringBuilder();
                v2_6.append("AssistReply [SUGGEST] ▸");
                v2_6.append(p8);
                v2_6.append(" +");
                v2_6.append(v9_7);
                v2_6.append("字");
                com.yunke.util.LogUtils.a.c(v2_6.toString());
                return;
            }
        }
        return;
    }

    public static final synthetic void o(com.yunke.helper.assistreply.AssistReplyManager p0, String p1, String p2)
    {
        p0.b0(p1, p2);
        return;
    }

    private final Object o0(com.yunke.helper.assistreply.aggregate.GenerationTrigger p19, kotlin.coroutines.Continuation p20)
    {
        Object v3_2;
        if (!(p20 instanceof com.yunke.helper.assistreply.AssistReplyManager$n)) {
            v3_2 = new com.yunke.helper.assistreply.AssistReplyManager$n(this, p20);
        } else {
            v3_2 = ((com.yunke.helper.assistreply.AssistReplyManager$n) p20);
            String v4_7 = ((com.yunke.helper.assistreply.AssistReplyManager$n) p20).i;
            if ((v4_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$n) p20).i = (v4_7 - -2147483648);
            }
        }
        com.yunke.helper.assistreply.session.ConversationState v5_1;
        kotlin.Unit v12_0;
        String v13_0;
        StringBuilder v10_0;
        void v9_0;
        com.yunke.helper.assistreply.context.AiContext v11_0;
        Object v2_0 = v3_2.g;
        String v4_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.assistreply.session.ConversationState v5_2 = v3_2.i;
        if (v5_2 == null) {
            kotlin.ResultKt.throwOnFailure(v2_0);
            Object v2_9 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if (v2_9 != null) {
                v5_1 = com.yunke.helper.assistreply.AssistReplyManager.z;
                if (v5_1 != null) {
                    void v9_1 = com.yunke.helper.assistreply.session.AssistSessionState.e;
                    if (kotlin.collections.SetsKt.setOf(new com.yunke.helper.assistreply.session.AssistSessionState[] {com.yunke.helper.assistreply.session.AssistSessionState.g, com.yunke.helper.assistreply.session.AssistSessionState.f, v9_1, com.yunke.helper.assistreply.session.AssistSessionState.h})).contains(v2_9.p())) {
                        com.yunke.helper.assistreply.context.AiContext v7_7 = com.yunke.helper.assistreply.context.ContextBuilder.a.a(v2_9.k(), v5_1.e(), p19);
                        if (v7_7 != null) {
                            String v8_5 = kotlin.collections.CollectionsKt.joinToString$default(v7_7.n(), "\n", 0, 0, 0, 0, com.yunke.helper.assistreply.AssistReplyManager$p.a, 30, 0);
                            void v9_4 = kotlin.collections.CollectionsKt.joinToString$default(p19.g(), "\n", 0, 0, 0, 0, com.yunke.helper.assistreply.AssistReplyManager$o.a, 30, 0);
                            StringBuilder v10_6 = p19.g().size();
                            com.yunke.helper.assistreply.context.AiContext v11_2 = p19.j();
                            kotlin.Unit v12_4 = v7_7.n().size();
                            String v13_4 = new StringBuilder();
                            v13_4.append("AssistReply [CTX] requestId 即将生成 basis=");
                            v13_4.append(v10_6);
                            v13_4.append("条 multi=");
                            v13_4.append(v11_2);
                            v13_4.append(" turns=");
                            v13_4.append(v12_4);
                            v13_4.append("\nbasis:\n");
                            v13_4.append(v9_4);
                            v13_4.append("\nsessionTurns:\n");
                            v13_4.append(v8_5);
                            com.yunke.util.j.d(v13_4.toString());
                            String v8_0 = v5_1.c();
                            v3_2.a = this;
                            v3_2.b = p19;
                            v3_2.c = v2_9;
                            v3_2.d = v5_1;
                            v3_2.e = v7_7;
                            v3_2.f = v8_0;
                            v3_2.i = 1;
                            Object v3_1 = this.x0(p19, v3_2);
                            if (v3_1 != v4_4) {
                                v9_0 = this;
                                v12_0 = p19;
                                v10_0 = v2_9;
                                v2_0 = v3_1;
                                v11_0 = v7_7;
                                v13_0 = v8_0;
                            } else {
                                return v4_4;
                            }
                        } else {
                            void v0_1 = this.F0(v9_1, "已就位，客户发言后开始更新建议");
                            com.yunke.util.j.d("AssistReply [AGG] 空上下文守卫：无客户消息不发起请求");
                            v0_1.M("空上下文守卫");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        kotlin.Unit v1_5 = v2_9.p();
                        Object v3_4 = new StringBuilder();
                        v3_4.append("AssistReply [AGG] TRIGGER ignored state=");
                        v3_4.append(v1_5);
                        v3_4.append("（挂起/暂停/结束期间的残留窗口）");
                        com.yunke.util.j.d(v3_4.toString());
                        kotlin.Unit v1_8 = v2_9.p();
                        Object v2_2 = new StringBuilder();
                        v2_2.append("TRIGGER state=");
                        v2_2.append(v1_8);
                        v2_2.append(" 白名单外");
                        this.M(v2_2.toString());
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v5_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.Unit v1_17 = ((String) v3_2.f);
                String v4_3 = ((com.yunke.helper.assistreply.context.AiContext) v3_2.e);
                v5_1 = ((com.yunke.helper.assistreply.session.ConversationState) v3_2.d);
                com.yunke.helper.assistreply.session.AssistSession v6_1 = ((com.yunke.helper.assistreply.session.AssistSession) v3_2.c);
                com.yunke.helper.assistreply.context.AiContext v7_1 = ((com.yunke.helper.assistreply.aggregate.GenerationTrigger) v3_2.b);
                Object v3_7 = ((com.yunke.helper.assistreply.AssistReplyManager) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_0 = v1_17;
                v9_0 = v3_7;
                v11_0 = v4_3;
                v10_0 = v6_1;
                v12_0 = v7_1;
            }
        }
        v9_0.J0(v10_0, v11_0, v12_0, v13_0, v10_0.m(), ((com.yunke.helper.assistreply.AssistReplyManager$c) v2_0).d());
        if (v13_0 != null) {
            com.yunke.helper.assistreply.AssistReplyManager.B.j(v13_0, v12_0.g(), v12_0.j(), v12_0.h());
            v5_1.i(0);
            v5_1.d().clear();
            kotlin.Unit v1_22 = kotlin.text.StringsKt.take(v13_0, 8);
            Object v2_8 = v12_0.g().size();
            Object v3_10 = new StringBuilder();
            v3_10.append("AssistReply [GEN] pending 卡转正 req=");
            v3_10.append(v1_22);
            v3_10.append(" basis=");
            v3_10.append(v2_8);
            v3_10.append("条");
            com.yunke.util.j.d(v3_10.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object p(com.yunke.helper.assistreply.AssistReplyManager p0, com.yunke.helper.accessibility.chatdetect.ChatPageProbe p1, long p2, kotlin.coroutines.Continuation p4)
    {
        return p0.d0(p1, p2, p4);
    }

    private final void p0()
    {
        int v0_0 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if ((v0_0 != 0) && (!com.yunke.helper.assistreply.AssistReplyManager.K.contains(v0_0.p()))) {
            kotlinx.coroutines.CoroutineScope v3_0 = com.yunke.helper.assistreply.session.AssistSessionState.i;
            if (v0_0.p() != v3_0) {
                int v1_1;
                int v2_0 = com.yunke.helper.assistreply.session.AssistSessionState.k;
                if (v0_0.p() != v2_0) {
                    v1_1 = v0_0.p();
                } else {
                    v1_1 = com.yunke.helper.assistreply.AssistReplyManager.s;
                    if (v1_1 == 0) {
                        v1_1 = v0_0.p();
                    }
                }
                int v1_7;
                com.yunke.helper.assistreply.AssistReplyManager.p = v1_1;
                if (v0_0.p() != v2_0) {
                    v1_7 = ((com.yunke.helper.assistreply.model.AssistUiState) com.yunke.helper.assistreply.AssistReplyManager.I.getValue()).l();
                } else {
                    v1_7 = com.yunke.helper.assistreply.AssistReplyManager.t;
                }
                com.yunke.helper.assistreply.AssistReplyManager.q = v1_7;
                int v4_2 = v3_0;
                com.yunke.helper.assistreply.AssistReplyManager.n = com.yunke.helper.assistreply.session.AssistSession.j(v0_0, 0, 0, 0, v4_2, 0, 0, Long.valueOf(System.currentTimeMillis()), Long.valueOf((System.currentTimeMillis() + 300000)), 55, 0);
                int v0_2 = com.yunke.helper.assistreply.AssistReplyManager.I;
                v0_2.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v0_2.getValue()), v4_2, 0, 0, 0, 0, 30, 0));
                com.yunke.util.j.d("AssistReply [SUSPEND] 离开聊天页 → 挂起，deadline=300s 后结束");
                int v0_4 = com.yunke.helper.assistreply.AssistReplyManager.z;
                if (v0_4 != 0) {
                    v0_4.a().j();
                    kotlinx.coroutines.CoroutineScope v3_4 = v0_4.g();
                    if (v3_4 != null) {
                        kotlinx.coroutines.Job$DefaultImpls.cancel$default(v3_4, 0, 1, 0);
                    }
                    v0_4.j(0);
                }
                int v0_5 = com.yunke.helper.assistreply.AssistReplyManager.r;
                if (v0_5 != 0) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_5, 0, 1, 0);
                }
                com.yunke.helper.assistreply.AssistReplyManager.r = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$q(0), 3, 0);
                com.yunke.helper.assistreply.AssistReplyManager.w = 0;
                this.K();
            }
        }
        return;
    }

    public static final synthetic void q(com.yunke.helper.assistreply.AssistReplyManager p0, String p1, boolean p2)
    {
        p0.e0(p1, p2);
        return;
    }

    private final Object q0(java.util.List p28, String p29, boolean p30, kotlin.coroutines.Continuation p31)
    {
        String v3_3;
        String v1_0 = p29;
        if (!(p31 instanceof com.yunke.helper.assistreply.AssistReplyManager$r)) {
            v3_3 = new com.yunke.helper.assistreply.AssistReplyManager$r(this, p31);
        } else {
            v3_3 = ((com.yunke.helper.assistreply.AssistReplyManager$r) p31);
            com.yunke.helper.assistreply.session.AssistSession v4_6 = ((com.yunke.helper.assistreply.AssistReplyManager$r) p31).g;
            if ((v4_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$r) p31).g = (v4_6 - -2147483648);
            }
        }
        int v2_0;
        String v1_1;
        com.yunke.helper.assistreply.session.AssistSession v4_0;
        String v5_2;
        com.yunke.helper.assistreply.session.ConversationState v6_0;
        String v5_0;
        String v1_9;
        String v3_4;
        String v3_0;
        int v2_1 = v3_3.e;
        com.yunke.helper.assistreply.session.AssistSession v4_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_3 = v3_3.g;
        com.yunke.helper.assistreply.session.AssistSessionState v7_2 = 0;
        int v10 = 1;
        if (v5_3 == null) {
            kotlin.ResultKt.throwOnFailure(v2_1);
            int v2_10 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if (v2_10 != 0) {
                if (!p30) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p29, v2_10.m())) {
                        v5_2 = this;
                        v1_9 = p28;
                        v2_0 = com.yunke.helper.assistreply.AssistReplyManager.n;
                        if (v2_0 != 0) {
                            v6_0 = com.yunke.helper.assistreply.AssistReplyManager.z;
                            if (v6_0 != null) {
                                if (v2_0.p() != com.yunke.helper.assistreply.session.AssistSessionState.i) {
                                    v3_0 = 0;
                                } else {
                                    com.yunke.util.j.d("AssistReply [SUSPEND] 事件路续上：挂起中收到 NewIncoming，先恢复再处理");
                                    v3_3.a = v5_2;
                                    v3_3.b = v1_9;
                                    v3_3.c = v2_0;
                                    v3_3.d = v6_0;
                                    v3_3.g = 3;
                                    String v3_2 = com.yunke.helper.assistreply.AssistReplyManager.B0(v5_2, 0, v3_3, 1, 0);
                                    if (v3_2 != v4_5) {
                                        v4_0 = v2_0;
                                        v2_1 = v3_2;
                                        v3_4 = v5_2;
                                        v5_0 = v1_9;
                                        v1_1 = v6_0;
                                        if (!((Boolean) v2_1).booleanValue()) {
                                            v6_0 = v1_1;
                                            v2_0 = v4_0;
                                            v1_9 = v5_0;
                                            v5_2 = v3_4;
                                            v3_0 = 1;
                                        } else {
                                            com.yunke.util.j.d("AssistReply [SWITCH] 续上增量问已含本批消息（fireBacklog 已触发），不重复入窗");
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        return v4_5;
                                    }
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        String v5_7 = p29.hashCode();
                        int v2_25 = v2_10.m().hashCode();
                        java.util.List v11_8 = new StringBuilder();
                        v11_8.append("AssistReply [SWITCH] NewIncoming 归属异会话 conv=#");
                        v11_8.append(v5_7);
                        v11_8.append("（当前=#");
                        v11_8.append(v2_25);
                        v11_8.append("），先切换再处理");
                        com.yunke.util.j.d(v11_8.toString());
                        v3_3.a = this;
                        v3_3.b = p28;
                        v3_3.g = 2;
                        String v1_39 = this.M0(p29, v3_3);
                        if (v1_39 != v4_5) {
                            v2_1 = v1_39;
                            v1_9 = p28;
                            v5_2 = this;
                            if (!((Boolean) v2_1).booleanValue()) {
                            } else {
                                com.yunke.util.j.d("AssistReply [SWITCH] 切换连段已含本批消息（fireBacklog 已触发），不重复入窗");
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                } else {
                    v3_3.a = p29;
                    v3_3.g = 1;
                    if (this.U(p29, v3_3) != v4_5) {
                        String v1_42 = v1_0.hashCode();
                        int v2_31 = new StringBuilder();
                        v2_31.append("AssistReply [EVENT] NewIncoming 群聊消息忽略（进群=挂起不采集）conv=#");
                        v2_31.append(v1_42);
                        com.yunke.util.j.d(v2_31.toString());
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v5_3 == 1) {
                v1_0 = ((String) v3_3.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v1_42 = v1_0.hashCode();
                v2_31 = new StringBuilder();
                v2_31.append("AssistReply [EVENT] NewIncoming 群聊消息忽略（进群=挂起不采集）conv=#");
                v2_31.append(v1_42);
                com.yunke.util.j.d(v2_31.toString());
                return kotlin.Unit.INSTANCE;
            } else {
                if (v5_3 == 2) {
                    v1_9 = ((java.util.List) v3_3.b);
                    v5_2 = ((com.yunke.helper.assistreply.AssistReplyManager) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                } else {
                    if (v5_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_1 = ((com.yunke.helper.assistreply.session.ConversationState) v3_3.d);
                        v4_0 = ((com.yunke.helper.assistreply.session.AssistSession) v3_3.c);
                        v5_0 = ((java.util.List) v3_3.b);
                        v3_4 = ((com.yunke.helper.assistreply.AssistReplyManager) v3_3.a);
                        kotlin.ResultKt.throwOnFailure(v2_1);
                    }
                }
            }
        }
        com.yunke.helper.assistreply.session.AssistSession v4_4 = new java.util.ArrayList();
        java.util.List v11_2 = v1_9.iterator();
        while (v11_2.hasNext()) {
            java.util.LinkedHashMap v13_7;
            int v12_14 = v11_2.next();
            java.util.LinkedHashMap v13_5 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v12_14).j();
            if ((v13_5 != null) && (!kotlin.text.StringsKt.isBlank(v13_5))) {
                v13_7 = 0;
            } else {
                v13_7 = 1;
            }
            if (v13_7 == null) {
                v4_4.add(v12_14);
            }
        }
        if (!v4_4.isEmpty()) {
            String v1_11;
            String v1_10 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if (v1_10 == null) {
                v1_11 = 0;
            } else {
                v1_11 = v1_10.p();
            }
            String v1_13;
            if (v1_11 != null) {
                v1_13 = com.yunke.helper.assistreply.AssistReplyManager$WhenMappings.a[v1_11.ordinal()];
            } else {
                v1_13 = -1;
            }
            if ((v1_13 == 1) || ((v1_13 == 3) || ((v1_13 == 4) || (v1_13 == 5)))) {
                v6_0.e().a(v4_4);
                v5_2.F0(com.yunke.helper.assistreply.session.AssistSessionState.g, "生成中");
                String v1_16 = v6_0.c();
                if (v1_16 != null) {
                    int v2_5 = v4_4.iterator();
                    while (v2_5.hasNext()) {
                        int v12_8 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v2_5.next());
                        v6_0.d().put(v12_8.k(), v12_8);
                    }
                    int v12_4 = v6_0.d().values();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_4, "cs.pendingWindow.values");
                    java.util.List v11_6 = kotlin.collections.CollectionsKt.toList(v12_4);
                    if (v6_0.d().size() <= 1) {
                        v10 = 0;
                    }
                    com.yunke.helper.assistreply.AssistReplyManager.B.j(v1_16, v11_6, v10, 0);
                    String v1_17 = kotlin.text.StringsKt.take(v1_16, 8);
                    int v2_9 = v6_0.d().size();
                    StringBuilder v8_5 = new StringBuilder();
                    v8_5.append("AssistReply [GEN] pending 卡增量 req=");
                    v8_5.append(v1_17);
                    v8_5.append(" basis=");
                    v8_5.append(v2_9);
                    v8_5.append("条");
                    com.yunke.util.j.d(v8_5.toString());
                } else {
                    v6_0.d().clear();
                    String v1_20 = v4_4.iterator();
                    while (v1_20.hasNext()) {
                        int v12_13 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v1_20.next());
                        v6_0.d().put(v12_13.k(), v12_13);
                    }
                    int v2_11;
                    java.util.LinkedHashMap v13_1 = java.util.UUID.randomUUID().toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_1, "randomUUID().toString()");
                    v6_0.i(v13_1);
                    String v14_1 = v2_0.n();
                    String v15 = v2_0.m();
                    if (v3_0 == null) {
                        v2_11 = com.yunke.helper.assistreply.aggregate.TriggerSource.b;
                    } else {
                        v2_11 = com.yunke.helper.assistreply.aggregate.TriggerSource.c;
                    }
                    String v18;
                    com.yunke.helper.assistreply.aggregate.TriggerSource v16 = v2_11;
                    int v2_13 = v6_0.d().values();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_13, "cs.pendingWindow.values");
                    java.util.List v17 = kotlin.collections.CollectionsKt.toList(v2_13);
                    if (v6_0.d().size() <= 1) {
                        v18 = 0;
                    } else {
                        v18 = 1;
                    }
                    com.yunke.helper.assistreply.AssistReplyManager.B.b(new com.yunke.helper.assistreply.timeline.Suggestion(v13_1, v14_1, v15, v16, v17, v18, 0, "", System.currentTimeMillis(), com.yunke.helper.assistreply.timeline.SuggestionStatus.a, 0, 1024, 0));
                    String v1_24 = kotlin.text.StringsKt.take(v13_1, 8);
                    int v2_17 = v6_0.d().size();
                    StringBuilder v8_7 = new StringBuilder();
                    v8_7.append("AssistReply [GEN] pending 卡建立（监听即时回显）req=");
                    v8_7.append(v1_24);
                    v8_7.append(" basis=");
                    v8_7.append(v2_17);
                    v8_7.append("条");
                    com.yunke.util.j.d(v8_7.toString());
                }
                if (v3_0 == null) {
                    v6_0.a().i(com.yunke.helper.assistreply.aggregate.TriggerSource.b, v4_4);
                } else {
                    v6_0.a().f(com.yunke.helper.assistreply.aggregate.TriggerSource.c, v4_4);
                }
            } else {
                String v1_28 = com.yunke.helper.assistreply.AssistReplyManager.n;
                if (v1_28 != null) {
                    v7_2 = v1_28.p();
                }
                String v1_30 = new StringBuilder();
                v1_30.append("AssistReply [EVENT] NewIncoming ignored state=");
                v1_30.append(v7_2);
                com.yunke.util.j.d(v1_30.toString());
            }
            return kotlin.Unit.INSTANCE;
        } else {
            String v1_33 = v1_9.size();
            int v2_23 = new StringBuilder();
            v2_23.append("AssistReply [EVENT] NewIncoming 全为非文本（");
            v2_23.append(v1_33);
            v2_23.append("条），按只处理文本口径忽略");
            com.yunke.util.j.d(v2_23.toString());
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final synthetic Object r(com.yunke.helper.assistreply.AssistReplyManager p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g0(p1);
    }

    private final Object r0(String p17, boolean p18, kotlin.coroutines.Continuation p19)
    {
        String v3_1;
        kotlin.Unit v1_0 = p17;
        if (!(p19 instanceof com.yunke.helper.assistreply.AssistReplyManager$s)) {
            v3_1 = new com.yunke.helper.assistreply.AssistReplyManager$s(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.assistreply.AssistReplyManager$s) p19);
            Object v4_2 = ((com.yunke.helper.assistreply.AssistReplyManager$s) p19).d;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$s) p19).d = (v4_2 - -2147483648);
            }
        }
        kotlin.Unit v5_0;
        kotlin.Unit v1_1;
        kotlin.Unit v1_28;
        String v2_6 = v3_1.b;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v5_1 = v3_1.d;
        com.yunke.helper.assistreply.session.AssistSessionState v9 = 0;
        if (v5_1 == null) {
            kotlin.ResultKt.throwOnFailure(v2_6);
            String v2_10 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if (v2_10 != null) {
                if (!p18) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p17, v2_10.m())) {
                        kotlin.Unit v5_4 = p17.hashCode();
                        String v2_12 = v2_10.m().hashCode();
                        kotlinx.coroutines.CoroutineScope v10_2 = new StringBuilder();
                        v10_2.append("AssistReply [SWITCH] NewOutgoing 归属异会话 conv=#");
                        v10_2.append(v5_4);
                        v10_2.append("（当前=#");
                        v10_2.append(v2_12);
                        v10_2.append("），先切换再处理");
                        com.yunke.util.j.d(v10_2.toString());
                        v3_1.a = this;
                        v3_1.d = 2;
                        if (this.M0(p17, v3_1) == v4_1) {
                            return v4_1;
                        }
                    }
                    v1_28 = this;
                    String v2_18 = com.yunke.helper.assistreply.AssistReplyManager.n;
                    if (v2_18 != null) {
                        v5_0 = com.yunke.helper.assistreply.AssistReplyManager.z;
                        if (v5_0 != null) {
                            if (v2_18.p() == com.yunke.helper.assistreply.session.AssistSessionState.i) {
                                com.yunke.util.j.d("AssistReply [SUSPEND] 事件路续上：挂起中收到 NewOutgoing，先恢复再处理");
                                v3_1.a = v5_0;
                                v3_1.d = 3;
                                v2_6 = com.yunke.helper.assistreply.AssistReplyManager.B0(v1_28, 0, v3_1, 1, 0);
                                if (v2_6 != v4_1) {
                                    v1_1 = v5_0;
                                    if (!((Boolean) v2_6).booleanValue()) {
                                        v5_0 = v1_1;
                                    } else {
                                        com.yunke.util.j.d("AssistReply [SWITCH] 续上增量问已触发，NewOutgoing 处理跳过");
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    v3_1.a = p17;
                    v3_1.d = 1;
                    if (this.U(p17, v3_1) != v4_1) {
                        kotlin.Unit v1_31 = v1_0.hashCode();
                        String v2_17 = new StringBuilder();
                        v2_17.append("AssistReply [EVENT] NewOutgoing 群聊消息忽略（进群=挂起不采集）conv=#");
                        v2_17.append(v1_31);
                        com.yunke.util.j.d(v2_17.toString());
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v5_1 == 1) {
                v1_0 = ((String) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v1_31 = v1_0.hashCode();
                v2_17 = new StringBuilder();
                v2_17.append("AssistReply [EVENT] NewOutgoing 群聊消息忽略（进群=挂起不采集）conv=#");
                v2_17.append(v1_31);
                com.yunke.util.j.d(v2_17.toString());
                return kotlin.Unit.INSTANCE;
            } else {
                if (v5_1 == 2) {
                    v1_28 = ((com.yunke.helper.assistreply.AssistReplyManager) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_6);
                } else {
                    if (v5_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_1 = ((com.yunke.helper.assistreply.session.ConversationState) v3_1.a);
                        kotlin.ResultKt.throwOnFailure(v2_6);
                    }
                }
            }
        }
        kotlin.Unit v1_8;
        kotlin.Unit v1_7 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.p();
        }
        kotlin.Unit v1_10;
        if (v1_8 != null) {
            v1_10 = com.yunke.helper.assistreply.AssistReplyManager$WhenMappings.a[v1_8.ordinal()];
        } else {
            v1_10 = -1;
        }
        if (v1_10 != 1) {
            kotlin.Unit v1_11 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if (v1_11 != null) {
                v9 = v1_11.p();
            }
            kotlin.Unit v1_13 = new StringBuilder();
            v1_13.append("AssistReply [EVENT] NewOutgoing ignored state=");
            v1_13.append(v9);
            com.yunke.util.j.d(v1_13.toString());
        } else {
            kotlin.Unit v1_16 = v5_0.e().f();
            if (!v1_16.isEmpty()) {
                kotlin.Unit v1_17 = v1_16.size();
                String v2_8 = new StringBuilder();
                v2_8.append("AssistReply [AGG] NewOutgoing(等待态解除，重置静默) → 2000ms 后以上下文既有 ");
                v2_8.append(v1_17);
                v2_8.append(" 条触发");
                com.yunke.util.j.d(v2_8.toString());
                kotlin.Unit v1_20 = v5_0.g();
                if (v1_20 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_20, 0, 1, 0);
                }
                v5_0.j(kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$t(v5_0, 0), 3, 0));
            } else {
                com.yunke.util.j.d("AssistReply [AGG] NewOutgoing 但上下文无客户消息，保持等待态（空上下文守卫，AC-36）");
                return kotlin.Unit.INSTANCE;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object s(com.yunke.helper.assistreply.AssistReplyManager p0, com.yunke.helper.accessibility.chatdetect.ChatDetectEvent p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l0(p1, p2);
    }

    private final void s0(com.yunke.helper.accessibility.screenstate.ScreenStateEvent p13)
    {
        if (!(p13 instanceof com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed)) {
            if (!(p13 instanceof com.yunke.helper.accessibility.screenstate.ScreenStateEvent$KeyboardShown)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p13, com.yunke.helper.accessibility.screenstate.ScreenStateEvent$ScreenOff.b)) {
                    com.yunke.helper.assistreply.AssistReplyManager.o = new com.yunke.helper.assistreply.session.CurrentScreen(com.yunke.helper.assistreply.AssistReplyManager.o.h(), com.yunke.helper.assistreply.session.ScreenType.c, com.yunke.helper.assistreply.AssistReplyManager.o.g(), 0, 8, 0);
                    String v13_5 = com.yunke.helper.assistreply.AssistReplyManager.n;
                    if ((v13_5 != null) && (!com.yunke.helper.assistreply.AssistReplyManager.K.contains(v13_5.p()))) {
                        com.yunke.helper.assistreply.AssistReplyManager.u = 0;
                        com.yunke.helper.assistreply.AssistReplyManager.v = 0;
                        this.N();
                    }
                    com.yunke.util.j.d("AssistReply [SCREEN_OFF] 锁屏（并入挂起档位：面板轻关）");
                }
            } else {
                String v13_9 = com.yunke.helper.assistreply.AssistReplyManager.n;
                if ((v13_9 != null) && ((!com.yunke.helper.assistreply.AssistReplyManager.K.contains(v13_9.p())) && (((com.yunke.helper.assistreply.model.AssistUiState) com.yunke.helper.assistreply.AssistReplyManager.I.getValue()).i() == com.yunke.helper.assistreply.model.PanelForm.a))) {
                    com.yunke.util.j.d("AssistReply [PANEL] 键盘弹起自动折叠");
                    this.O();
                    return;
                }
            }
        } else {
            int v3_2;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed) p13).f(), "com.tencent.mm")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed) p13).f(), "com.tencent.mm")) {
                    v3_2 = com.yunke.helper.assistreply.session.ScreenType.c;
                } else {
                    v3_2 = com.yunke.helper.assistreply.session.ScreenType.b;
                }
            } else {
                v3_2 = com.yunke.helper.assistreply.session.ScreenType.a;
                if (com.yunke.helper.assistreply.AssistReplyManager.o.i() != v3_2) {
                }
            }
            int v6_2 = v3_2;
            com.yunke.helper.assistreply.AssistReplyManager.o = new com.yunke.helper.assistreply.session.CurrentScreen(((com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed) p13).f(), v6_2, com.yunke.helper.assistreply.AssistReplyManager.o.g(), 0, 8, 0);
            String v13_20 = com.yunke.helper.assistreply.AssistReplyManager.n;
            if ((v13_20 != null) && (v13_20.p() == com.yunke.helper.assistreply.session.AssistSessionState.i)) {
                String v13_23 = com.yunke.helper.assistreply.AssistReplyManager$WhenMappings.b[v6_2.ordinal()];
                if (v13_23 == 1) {
                    String v13_24 = com.yunke.helper.assistreply.AssistReplyManager.I;
                    v13_24.setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) v13_24.getValue()), 0, 0, com.yunke.helper.assistreply.model.PanelForm.b, 0, 0, 27, 0));
                    this.z0();
                    com.yunke.util.j.d("AssistReply [SUSPEND] 档位=微信内非聊天页(收回头部条)");
                    return;
                } else {
                    if (v13_23 == 2) {
                        com.yunke.helper.assistreply.AssistReplyManager.u = 0;
                        com.yunke.helper.assistreply.AssistReplyManager.v = 0;
                        this.N();
                        com.yunke.util.j.d("AssistReply [SUSPEND] 档位=离开微信(面板轻关)");
                        return;
                    }
                }
            }
        }
        return;
    }

    public static final synthetic Object t(com.yunke.helper.assistreply.AssistReplyManager p0, com.yunke.helper.accessibility.chatdetect.ChatDetectEvent$ConversationChanged p1, kotlin.coroutines.Continuation p2)
    {
        return p0.m0(p1, p2);
    }

    private final Object t0(boolean p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.assistreply.session.StartChecker v0_2;
        if (!(p6 instanceof com.yunke.helper.assistreply.AssistReplyManager$u)) {
            v0_2 = new com.yunke.helper.assistreply.AssistReplyManager$u(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.assistreply.AssistReplyManager$u) p6);
            com.yunke.helper.assistreply.session.StartCheckResult$Proceed v1_3 = ((com.yunke.helper.assistreply.AssistReplyManager$u) p6).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$u) p6).d = (v1_3 - -2147483648);
            }
        }
        boolean v6_7;
        String v5_12;
        boolean v6_1 = v0_2.b;
        com.yunke.helper.assistreply.session.StartCheckResult$Proceed v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_0 = v0_2.d;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v6_1);
                boolean v6_2 = com.yunke.helper.assistreply.AssistReplyManager.n;
                if (v6_2) {
                    if ((v6_2.p() == com.yunke.helper.assistreply.session.AssistSessionState.d) && (p5 != null)) {
                        com.yunke.util.j.d("AssistReply [CHECK] 滑到底部 → 自动开始，续方向检查（AC-18）");
                        try {
                            com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().X();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            try {
                                String v5_11 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                                v0_2.a = this;
                                v0_2.d = 1;
                                v6_1 = v5_11.S(v0_2);
                            } catch (boolean v6_4) {
                                v5_12 = this;
                                v6_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_4));
                                com.yunke.helper.assistreply.session.StartCheckResult$Proceed v1_4 = 0;
                                if (kotlin.Result.isFailure-impl(v6_7)) {
                                    v6_7 = 0;
                                }
                                com.yunke.helper.assistreply.session.StartChecker v0_6;
                                boolean v6_9 = ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) v6_7);
                                com.yunke.helper.assistreply.session.StartChecker v0_4 = com.yunke.helper.assistreply.AssistReplyManager.n;
                                if (v0_4 == null) {
                                    v0_6 = 0;
                                } else {
                                    v0_6 = v0_4.p();
                                }
                                if (v0_6 == com.yunke.helper.assistreply.session.AssistSessionState.d) {
                                    if (v6_9) {
                                        com.yunke.helper.assistreply.session.StartChecker v0_7 = com.yunke.helper.assistreply.AssistReplyManager.z;
                                        if (v0_7 != null) {
                                            com.yunke.helper.assistreply.session.StartChecker v0_8 = v0_7.e();
                                            if (v0_8 != null) {
                                                v0_8.e(v6_9.j());
                                            }
                                        }
                                    }
                                    if (v6_9) {
                                        v1_4 = com.yunke.helper.assistreply.AssistReplyManager.m.a(v6_9);
                                    }
                                    if (!(v1_4 instanceof com.yunke.helper.assistreply.session.StartCheckResult$Proceed)) {
                                        com.yunke.util.j.d("AssistReply [WARN] 滑到底但查询失败，保持 WAIT_FOR_BOTTOM");
                                    } else {
                                        v5_12.J(((com.yunke.helper.assistreply.session.StartCheckResult$Proceed) v1_4));
                                    }
                                } else {
                                    return kotlin.Unit.INSTANCE;
                                }
                            }
                            if (v6_1 != v1_2) {
                                v5_12 = this;
                                v6_7 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) v6_1));
                            } else {
                                return v1_2;
                            }
                        } catch (String v5_8) {
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_8));
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v5_12 = ((com.yunke.helper.assistreply.AssistReplyManager) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        } catch (boolean v6_4) {
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic void u(com.yunke.helper.assistreply.AssistReplyManager p0, String p1, com.yunke.helper.assistreply.repository.AiGenerateChunk p2)
    {
        p0.n0(p1, p2);
        return;
    }

    private final void u0(kotlin.jvm.functions.Function0 p3)
    {
        com.yunke.helper.assistreply.AssistReplyManager.F.post(new com.yunke.helper.assistreply.e(p3));
        return;
    }

    public static final synthetic Object v(com.yunke.helper.assistreply.AssistReplyManager p0, com.yunke.helper.assistreply.aggregate.GenerationTrigger p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o0(p1, p2);
    }

    private static final void v0(kotlin.jvm.functions.Function0 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$action");
        try {
            String v3_2 = kotlin.Result.constructor-impl(p3.invoke());
        } catch (String v3_7) {
            v3_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_7));
        }
        String v3_3 = kotlin.Result.exceptionOrNull-impl(v3_2);
        if (v3_3 != null) {
            String v0_3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v3_3.getClass()).getSimpleName();
            String v3_4 = v3_3.getMessage();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("AssistReply [PANEL] window op failed: ");
            v1_1.append(v0_3);
            v1_1.append(": ");
            v1_1.append(v3_4);
            com.yunke.util.j.d(v1_1.toString());
        }
        return;
    }

    public static final synthetic Object w(com.yunke.helper.assistreply.AssistReplyManager p0, java.util.List p1, String p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        return p0.q0(p1, p2, p3, p4);
    }

    private final Object w0(kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.assistreply.AssistReplyManager$v)) {
            v0_2 = new com.yunke.helper.assistreply.AssistReplyManager$v(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.assistreply.AssistReplyManager$v) p12);
            Object v1_2 = ((com.yunke.helper.assistreply.AssistReplyManager$v) p12).h;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$v) p12).h = (v1_2 - -2147483648);
            }
        }
        int v2_3;
        Object v12_13;
        kotlin.jvm.internal.Ref$ObjectRef v7_0;
        int v5_2;
        int v2_0;
        kotlin.jvm.internal.Ref$ObjectRef v6_0;
        kotlin.jvm.internal.Ref$ObjectRef v6_1;
        kotlin.jvm.internal.Ref$ObjectRef v8_1;
        int v5_0;
        Object v12_3 = v0_2.f;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_1 = v0_2.h;
        try {
            if (v2_1 == 0) {
                kotlin.ResultKt.throwOnFailure(v12_3);
                v7_0 = new kotlin.jvm.internal.Ref$ObjectRef();
                v6_1 = 5;
                v2_3 = 0;
                if (v2_3 >= v6_1) {
                    return v7_0.element;
                } else {
                    try {
                        Object v12_10 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                        v0_2.a = v7_0;
                        v0_2.b = v7_0;
                        v0_2.c = v6_1;
                        v0_2.d = v2_3;
                        v0_2.e = v2_3;
                        v0_2.h = 1;
                        v12_3 = v12_10.W(v0_2);
                    } catch (Object v12_11) {
                        v5_2 = v2_3;
                        v8_1 = v7_0;
                        v12_13 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v12_11));
                        if (kotlin.Result.isFailure-impl(v12_13)) {
                            v12_13 = 0;
                        }
                        Object v12_17;
                        v7_0.element = v12_13;
                        Object v12_16 = ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v8_1.element);
                        if (v12_16 == null) {
                            v12_17 = 0;
                        } else {
                            v12_17 = v12_16.i();
                        }
                        if (v12_17 == null) {
                            if (v2_3 >= 4) {
                                v7_0 = v8_1;
                                v2_3 = (v5_2 + 1);
                            } else {
                                v0_2.a = v8_1;
                                v0_2.b = 0;
                                v0_2.c = v6_1;
                                v0_2.d = v5_2;
                                v0_2.h = 2;
                                if (kotlinx.coroutines.DelayKt.delay(300, v0_2) != v1_1) {
                                    v2_0 = v5_2;
                                    v5_0 = v6_1;
                                    v6_0 = v8_1;
                                    v7_0 = v6_0;
                                    v6_1 = v5_0;
                                    v5_2 = v2_0;
                                }
                            }
                        } else {
                            return v8_1.element;
                        }
                    }
                    if (v12_3 != v1_1) {
                        v5_2 = v2_3;
                        v8_1 = v7_0;
                        v12_13 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v12_3));
                    }
                }
            } else {
                if (v2_1 == 1) {
                    v2_3 = v0_2.e;
                    v5_2 = v0_2.d;
                    v6_1 = v0_2.c;
                    v7_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_2.b);
                    v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_3);
                } else {
                    if (v2_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_0 = v0_2.d;
                        v5_0 = v0_2.c;
                        v6_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_3);
                    }
                }
            }
        } catch (Object v12_11) {
        }
        return v1_1;
    }

    public static final synthetic Object x(com.yunke.helper.assistreply.AssistReplyManager p0, String p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.r0(p1, p2, p3);
    }

    private final Object x0(com.yunke.helper.assistreply.aggregate.GenerationTrigger p23, kotlin.coroutines.Continuation p24)
    {
        java.util.List v1_1;
        if (!(p24 instanceof com.yunke.helper.assistreply.AssistReplyManager$w)) {
            v1_1 = new com.yunke.helper.assistreply.AssistReplyManager$w(this, p24);
        } else {
            v1_1 = ((com.yunke.helper.assistreply.AssistReplyManager$w) p24);
            com.yunke.helper.assistreply.AssistReplyManager v2_2 = ((com.yunke.helper.assistreply.AssistReplyManager$w) p24).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$w) p24).e = (v2_2 - -2147483648);
            }
        }
        java.util.ArrayList v4_3;
        java.util.LinkedHashMap v9_1;
        Object v0_3 = v1_1.c;
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v4_0 = v1_1.e;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            Object v0_14 = p23.g();
            java.util.ArrayList v4_2 = new java.util.ArrayList();
            Object v0_15 = v0_14.iterator();
            while (v0_15.hasNext()) {
                java.util.LinkedHashMap v9_6;
                java.util.LinkedHashMap v9_4 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v0_15.next()).j();
                if (v9_4 == null) {
                    v9_6 = 0;
                } else {
                    v9_6 = kotlin.text.StringsKt.trim(v9_4).toString();
                    if ((v9_6 == null) || (v9_6.length() <= 0)) {
                    }
                }
                if (v9_6 != null) {
                    v4_2.add(v9_6);
                }
            }
            if (!v4_2.isEmpty()) {
                Object v0_18 = new java.util.LinkedHashMap();
                v4_3 = v4_2.iterator();
                v9_1 = v0_18;
                if (!v4_3.hasNext()) {
                    if (!v9_1.isEmpty()) {
                        Object v0_25 = v9_1.values();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_25, "merged.values");
                        Object v0_27 = kotlin.collections.CollectionsKt.take(kotlin.collections.CollectionsKt.sortedWith(v0_25, new com.yunke.helper.assistreply.AssistReplyManager$queryMatchRows$$inlined$thenBy$1(new com.yunke.helper.assistreply.AssistReplyManager$queryMatchRows$$inlined$compareByDescending$1())), 20);
                        java.util.ArrayList v4_11 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_27, 10));
                        Object v0_1 = v0_27.iterator();
                        while (v0_1.hasNext()) {
                            v4_11.add(((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) v0_1.next()).n());
                        }
                        v1_1.a = 0;
                        v1_1.b = 0;
                        v1_1.e = 2;
                        v0_3 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.j(v4_11, v1_1);
                        if (v0_3 != v3_0) {
                            Object v0_10 = ((Iterable) v0_3);
                            java.util.List v1_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_10, 10));
                            Object v0_11 = v0_10.iterator();
                            while (v0_11.hasNext()) {
                                v1_5.add(com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toLibraryRow(((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v0_11.next())));
                            }
                            return new com.yunke.helper.assistreply.AssistReplyManager$c(v1_5);
                        }
                    } else {
                        return new com.yunke.helper.assistreply.AssistReplyManager$c(kotlin.collections.CollectionsKt.emptyList());
                    }
                } else {
                    Object v0_7 = ((String) v4_3.next());
                    v1_1.a = v9_1;
                    v1_1.b = v4_3;
                    v1_1.e = 1;
                    v0_3 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.m(v0_7, v1_1);
                    if (v0_3 == v3_0) {
                    }
                }
                return v3_0;
            } else {
                return new com.yunke.helper.assistreply.AssistReplyManager$c(kotlin.collections.CollectionsKt.emptyList());
            }
        } else {
            if (v4_0 == 1) {
                v4_3 = ((java.util.Iterator) v1_1.b);
                v9_1 = ((java.util.LinkedHashMap) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                Object v0_22 = ((java.util.List) v0_3).iterator();
                while (v0_22.hasNext()) {
                    com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore v10_2 = ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) v0_22.next());
                    com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel v12_1 = ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) v9_1.get(v10_2.n()));
                    String v11_2 = v10_2.n();
                    if (v12_1 != null) {
                        v10_2 = com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel.i(v12_1, 0, 0, 0, 0, Math.max(v12_1.o(), v10_2.o()), 0, 0, 111, 0);
                    }
                    v9_1.put(v11_2, v10_2);
                }
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v0_3);
                }
            }
        }
    }

    public static final synthetic void y(com.yunke.helper.assistreply.AssistReplyManager p0, com.yunke.helper.accessibility.screenstate.ScreenStateEvent p1)
    {
        p0.s0(p1);
        return;
    }

    public static final synthetic Object z(com.yunke.helper.assistreply.AssistReplyManager p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.t0(p1, p2);
    }

    private final void z0()
    {
        this.u0(com.yunke.helper.assistreply.AssistReplyManager$y.a);
        return;
    }

    public final void E0(com.yunke.helper.assistreply.model.PanelForm p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "form");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$b0(p8, 0), 3, 0);
        return;
    }

    public final void H0()
    {
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$d0(0), 3, 0);
        return;
    }

    public final void L(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.helper.assistreply.AssistReplyManager.G = p2.getApplicationContext();
        com.yunke.helper.assistreply.AssistReplyManager.H = com.yunke.common.utils.b0.b("chatdetect_debug_detail", 0);
        return;
    }

    public final void O()
    {
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$e(0), 3, 0);
        return;
    }

    public final void P(String p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "suggestionId");
        String v0_18 = ((Iterable) com.yunke.helper.assistreply.AssistReplyManager.B.f().getValue()).iterator();
        do {
            boolean v1_2;
            String v2_0 = 0;
            if (!v0_18.hasNext()) {
                v1_2 = 0;
                break;
            } else {
                v1_2 = v0_18.next();
            }
        } while(!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v1_2).t(), p13));
        boolean v1_3 = ((com.yunke.helper.assistreply.timeline.Suggestion) v1_2);
        if (v1_3) {
            v2_0 = v1_3.p();
        }
        if (v2_0 == null) {
            v2_0 = "";
        }
        String v4_4 = v2_0;
        if (!kotlin.text.StringsKt.isBlank(v4_4)) {
            String v0_7 = com.yunke.helper.assistreply.AssistReplyManager.G;
            if (v0_7 != null) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                    com.yunke.helper.assistreply.AssistReplyManager.F.post(new com.yunke.helper.assistreply.AssistReplyManager$copySuggestion$$inlined$runOnMain$1(v0_7, v4_4));
                } else {
                    try {
                        String v2_5 = v0_7.getSystemService("clipboard");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_5, "null cannot be cast to non-null type android.content.ClipboardManager");
                        ((android.content.ClipboardManager) v2_5).setPrimaryClip(android.content.ClipData.newPlainText("assist_reply", v4_4));
                        com.yunke.common.util.a.c(v0_7, "已复制，请确认后发送");
                        String v0_11 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (String v0_12) {
                        v0_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_12));
                    }
                    String v0_15 = kotlin.Result.exceptionOrNull-impl(v0_11);
                    if (v0_15 != null) {
                        String v2_10 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v0_15.getClass()).getSimpleName();
                        String v0_16 = v0_15.getMessage();
                        StringBuilder v5_7 = new StringBuilder();
                        v5_7.append("AssistReply [COPY] failed: ");
                        v5_7.append(v2_10);
                        v5_7.append(": ");
                        v5_7.append(v0_16);
                        v5_7.append("（产品§十：不清空建议）");
                        com.yunke.util.j.d(v5_7.toString());
                    }
                }
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$f(p14, v1_3, p13, v4_4, 0), 3, 0);
                return;
            } else {
                com.yunke.util.j.d("AssistReply [COPY] failed: context 未 attach（入口未调 attachContext）");
                return;
            }
        } else {
            String v0_3 = new StringBuilder();
            v0_3.append("AssistReply [COPY] skipped: empty content id=");
            v0_3.append(p13);
            com.yunke.util.j.d(v0_3.toString());
            return;
        }
    }

    public final void S(String p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "reason");
        Object v0_4 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if ((v0_4 != null) && (!com.yunke.helper.assistreply.AssistReplyManager.K.contains(v0_4.p()))) {
            if (p10 != null) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                    com.yunke.helper.assistreply.AssistReplyManager.F.post(new com.yunke.helper.assistreply.AssistReplyManager$end$$inlined$runOnMain$1());
                } else {
                    Object v0_5 = com.yunke.helper.assistreply.AssistReplyManager.i();
                    if (v0_5 != null) {
                        try {
                            com.yunke.common.util.a.c(v0_5, "辅助已结束");
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (Object v0_7) {
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
                        }
                    }
                }
            }
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$h(p9, p10, 0), 3, 0);
            return;
        } else {
            StringBuilder v10_2 = new StringBuilder();
            v10_2.append("AssistReply [END] skipped: 无活会话（reason=");
            v10_2.append(p9);
            v10_2.append("）");
            com.yunke.util.j.d(v10_2.toString());
            return;
        }
    }

    public final void V(String p10, boolean p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "suggestionId");
        String v0_7 = ((Iterable) com.yunke.helper.assistreply.AssistReplyManager.B.f().getValue()).iterator();
        while (v0_7.hasNext()) {
            boolean v1_1 = v0_7.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v1_1).t(), p10)) {
            }
            String v0_2;
            boolean v1_2 = ((com.yunke.helper.assistreply.timeline.Suggestion) v1_1);
            if (!v1_2) {
                v0_2 = 0;
            } else {
                v0_2 = v1_2.p();
            }
            if (v0_2 == null) {
                v0_2 = "";
            }
            boolean v1_3;
            if (!v1_2) {
                v1_3 = 0;
            } else {
                v1_3 = v1_2.x();
            }
            if ((v1_3 == com.yunke.helper.assistreply.timeline.SuggestionStatus.c) && (!kotlin.text.StringsKt.isBlank(v0_2))) {
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.l, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$i(p11, p10, v0_2, 0), 3, 0);
                return;
            } else {
                StringBuilder v11_2 = new StringBuilder();
                v11_2.append("AssistReply [GESTURE] skipped: 非 DONE 卡或空内容 id=");
                v11_2.append(p10);
                com.yunke.util.j.d(v11_2.toString());
                return;
            }
        }
        v1_1 = 0;
    }

    public final java.util.Set Y()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.K;
    }

    public final com.yunke.helper.assistreply.timeline.SuggestionTimeline Z()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.B;
    }

    public final kotlinx.coroutines.flow.StateFlow a0()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.J;
    }

    public final boolean h0()
    {
        int v0_0 = com.yunke.helper.assistreply.AssistReplyManager.n;
        if ((v0_0 == 0) || (com.yunke.helper.assistreply.AssistReplyManager.K.contains(v0_0.p()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean i0()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.H;
    }

    public final void y0(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "suggestionId");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k, 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$x(p8, 0), 3, 0);
        return;
    }
}
