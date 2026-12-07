package com.yunke.helper.newScript.wechat;
public final class WakeUpSendMessageScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$Companion q = None;
    public static final int r = 0;
    private static final int s = 50;
    private final com.yunke.common.net.entity.TaskEntity e;
    private final java.util.List f;
    private final boolean g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private String l;
    private String m;
    private String n;
    private int o;
    private boolean p;

    static WakeUpSendMessageScript()
    {
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.q = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$Companion(0);
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.r = 8;
        return;
    }

    public WakeUpSendMessageScript(com.yunke.common.net.entity.TaskEntity p2, java.util.List p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wakeupInfo");
        this.e = p2;
        this.f = p3;
        this.g = p4;
        this.h = "唤醒发消息脚本";
        String v3_2 = com.yunke.login.l0.C().userId;
        if (v3_2 == null) {
            v3_2 = "";
        }
        this.i = v3_2;
        String v3_3 = p2.getTaskKey();
        if (v3_3 == null) {
            v3_3 = "";
        }
        this.j = v3_3;
        int v2_1 = p2.getCondition();
        if (v2_1 == 0) {
            v2_1 = "";
        }
        this.k = v2_1;
        this.l = "";
        this.m = "";
        this.n = "";
        this.o = 1;
        this.p = 1;
        return;
    }

    public synthetic WakeUpSendMessageScript(com.yunke.common.net.entity.TaskEntity p1, java.util.List p2, boolean p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.e0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, String p1, int p2, int p3, kotlin.coroutines.Continuation p4)
    {
        return p0.g0(p1, p2, p3, p4);
    }

    public static final synthetic int R(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0)
    {
        return p0.o;
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h0(p1);
    }

    public static final synthetic String T(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0)
    {
        return p0.n;
    }

    public static final synthetic String U(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0)
    {
        return p0.j;
    }

    public static final synthetic String V(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0)
    {
        return p0.i;
    }

    public static final synthetic Object W(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, com.yunke.common.net.entity.WakeupCusEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.j0(p1, p2);
    }

    public static final synthetic Object Y(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, String p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.k0(p1, p2, p3);
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, com.yunke.common.net.entity.WakeupCusEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l0(p1, p2);
    }

    public static final synthetic void a0(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, int p1)
    {
        p0.o = p1;
        return;
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.n0(p1);
    }

    public static final synthetic com.yunke.helper.newScript.core.StepResult c0(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0)
    {
        return p0.o0();
    }

    public static final synthetic Object d0(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    private final Object e0(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$i(this, 0), p4);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    private final Object f0(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$j)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$j(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$j) p8);
            com.yunke.helper.script.util.WechatScriptUtil v1_3 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$j) p8).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$j) p8).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$j v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Failed v8_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatScriptUtil v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (!this.g) {
                v4.c = 2;
                v8_1 = this.p0(v4);
                if (v8_1 != v0_1) {
                    if (!((Boolean) v8_1).booleanValue()) {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("未能进入微信首页");
                    }
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                }
            } else {
                v4.c = 1;
                v8_1 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0);
                if (v8_1 != v0_1) {
                    if (!((Boolean) v8_1).booleanValue()) {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("未能返回微信首页");
                    }
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                }
            }
            return v0_1;
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object g0(String p5, int p6, int p7, kotlin.coroutines.Continuation p8)
    {
        kotlin.coroutines.SafeContinuation v0_1 = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p8));
        com.yunke.common.net.d.with().q(new com.yunke.common.net.request.WakeupCusBody().taskKey(this.j).status(0).userWxId(p5).pageNum(p6).pageSize(p7)).enqueue(new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$fetchWakeUpData$2$1(this, v0_1));
        Object v5_5 = v0_1.getOrThrow();
        if (v5_5 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p8);
        }
        return v5_5;
    }

    private final Object h0(kotlin.coroutines.Continuation p5)
    {
        String v0_4;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$k)) {
            v0_4 = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$k(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$k) p5);
            String v1_4 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$k) p5).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$k) p5).d = (v1_4 - -2147483648);
            }
        }
        String v0_2;
        com.yunke.helper.newScript.core.StepResult$Success v5_1 = v0_4.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_4.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_4.a = this;
            v0_4.d = 1;
            v5_1 = com.yunke.helper.script.util.WechatScriptUtil.a.L(v0_4);
            if (v5_1 != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v5_6;
        com.yunke.helper.newScript.core.StepResult$Success v5_5 = ((kotlin.Pair) v5_1);
        v0_2.l = ((String) v5_5.getFirst());
        if (((CharSequence) v5_5.getSecond()).length() != 0) {
            v5_6 = v5_5.getSecond();
        } else {
            v5_6 = v5_5.getFirst();
        }
        com.yunke.helper.newScript.core.StepResult$Success v5_7 = ((String) v5_6);
        v0_2.m = v5_7;
        String v1_8 = v0_2.l;
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("当前登录信息: wxId=");
        v2_3.append(v1_8);
        v2_3.append(", name=");
        v2_3.append(v5_7);
        v0_2.x(v2_3.toString());
        if (v0_2.l.length() != 0) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("获取登录信息失败");
        }
    }

    private final Object i0(kotlin.coroutines.Continuation p26)
    {
        String v2_1;
        if (!(p26 instanceof com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$m)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$m(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$m) p26);
            Object v3_2 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$m) p26).c;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$m) p26).c = (v3_2 - -2147483648);
            }
        }
        Object v1_10 = v2_1.a;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v4_1 = v2_1.c;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_10);
            long v4_2 = 0;
            if (com.yunke.util.TaskAutoManager.a.k()) {
                if (this.m.length() != 0) {
                    Class v6_6 = new com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
                    Object v1_21 = this.e.getMaterial();
                    if (v1_21 != null) {
                        v4_2 = v1_21.getMsgs();
                    }
                    if (v4_2 != 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "taskEntity.material?.msg…ist<MaterialMsgsEntity>()");
                    } else {
                        v4_2 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    v6_6.setMsgList(v4_2);
                    v6_6.setRemarks("");
                    v6_6.setFriendName(this.m);
                    v6_6.setLabel(this.k);
                    android.content.Intent v7_2 = new android.content.Intent();
                    v7_2.putExtra("type", 66);
                    com.yunke.util.GsonUtils v8_2 = com.yunke.util.GsonUtils.a;
                    com.yunke.common.net.entity.PostAutoTaskLogModel v9_3 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                    v9_3.setType("customer_wakeup");
                    v9_3.setDuration(0);
                    String v10_6 = k3.d.A(System.currentTimeMillis());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "timestampToLocalizedDate…stem.currentTimeMillis())");
                    v9_3.setStartTime(v10_6);
                    String v10_0 = k3.d.A(System.currentTimeMillis());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_0, "timestampToLocalizedDate…stem.currentTimeMillis())");
                    v9_3.setEndTime(v10_0);
                    v9_3.setTarget("");
                    v9_3.setContent(v8_2.d(v6_6));
                    v9_3.setAssId("");
                    Object v1_2 = com.yunke.helper.task.TaskId.get().autoTerraceId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "get().autoTerraceId");
                    v9_3.setThirdUserId(v1_2);
                    Object v1_4 = com.yunke.helper.task.TaskId.get().autoTerraceName;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "get().autoTerraceName");
                    v9_3.setThirdUserName(v1_4);
                    v7_2.putExtra("body", v8_2.d(v9_3));
                    v7_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
                    com.yunke.helper.UiApp.mContext.startService(v7_2);
                    v2_1.c = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) == v3_1) {
                        return v3_1;
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Skip(0, 1, 0);
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Skip(0, 1, 0);
            }
        } else {
            if (v4_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v1_10);
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object j0(com.yunke.common.net.entity.WakeupCusEntity p19, kotlin.coroutines.Continuation p20)
    {
        String v2_3;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$n)) {
            v2_3 = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$n(this, p20);
        } else {
            v2_3 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$n) p20);
            com.yunke.common.net.entity.WakeupCusEntity v3_3 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$n) p20).e;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$n) p20).e = (v3_3 - -2147483648);
            }
        }
        Object v4_2;
        String v1_9;
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v5_2;
        com.yunke.common.net.entity.WakeupCusEntity v3_5;
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$n v14 = v2_3;
        String v1_7 = v14.c;
        String v2_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.WakeupCusEntity v3_1 = v14.e;
        if (v3_1 == null) {
            kotlin.ResultKt.throwOnFailure(v1_7);
            String v1_8 = p19.getCusWxAlias();
            String v6_0 = "";
            if (v1_8 == null) {
                v1_8 = "";
            }
            String v7_0 = p19.getCusWxRemark();
            if (v7_0 == null) {
                v7_0 = "";
            }
            int v8_0 = p19.getCusWxNickName();
            if (v8_0 == 0) {
                v8_0 = "";
            }
            int v9_0 = p19.getCusWxId();
            if (v9_0 != 0) {
                v6_0 = v9_0;
            }
            v14.a = this;
            v14.b = p19;
            v14.e = 1;
            v1_9 = 2;
            com.yunke.common.net.entity.WakeupCusEntity v3_4 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v1_8, v7_0, v8_0, v6_0, 0, 0, 0, 0, 0, 0, v14, 1008, 0);
            if (v3_4 != v2_4) {
                v5_2 = this;
                v4_2 = v3_4;
                v3_5 = p19;
                if (((Boolean) v4_2).booleanValue()) {
                    v14.a = 0;
                    v14.b = 0;
                    v14.e = v1_9;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v14) == v2_4) {
                        return v2_4;
                    }
                } else {
                    String v1_11 = v3_5.getCusWxNickName();
                    String v2_8 = new StringBuilder();
                    v2_8.append("搜索好友失败: ");
                    v2_8.append(v1_11);
                    v5_2.x(v2_8.toString());
                    v5_2.m0(String.valueOf(v3_5.getId()));
                    return new com.yunke.helper.newScript.core.StepResult$Failed("搜索好友失败");
                }
            }
        } else {
            if (v3_1 == 1) {
                v3_5 = ((com.yunke.common.net.entity.WakeupCusEntity) v14.b);
                v5_2 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v4_2 = v1_7;
                v1_9 = 2;
            } else {
                if (v3_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v1_7);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object k0(String p33, java.util.List p34, kotlin.coroutines.Continuation p35)
    {
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v2_0;
        com.yunke.helper.script.util.WechatChattingManager v1_1;
        if (!(p35 instanceof com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$o)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$o(this, p35);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$o) p35);
            com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v2_2 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$o) p35).j;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$o) p35).j = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v0_1;
        void v13_1;
        int v15_8;
        com.yunke.helper.script.util.WechatChattingManager v1_2;
        int v0_2;
        int v15_9;
        int v14_1;
        com.yunke.helper.newScript.core.StepResult$Failed v4_6;
        void v13_6;
        int v10_0;
        void v13_8;
        int v12_0;
        int v10_1;
        void v13_9;
        int v10_2;
        int v10_3;
        void v13_11;
        int v12_3;
        int v12_4;
        int v15_1;
        int v14_10;
        int v0_13;
        void v35_1;
        int v14_11;
        Object v11_0;
        int v14_13;
        com.yunke.helper.newScript.core.StepResult$Failed v4_0;
        void v21;
        com.yunke.helper.newScript.core.StepResult$Failed v4_2;
        int v0_3 = v1_1.h;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v8_0 = 1500;
        switch (v1_1.j) {
            case 0:
                v35_1 = 1;
                kotlin.ResultKt.throwOnFailure(v0_3);
                if (v2_0.K()) {
                    v10_0 = 0;
                    v12_0 = 0;
                    v4_2 = v1_1;
                    v13_6 = v2_0;
                    v0_2 = p33;
                    v1_2 = p34;
                    if (v12_0 >= v1_2.size()) {
                        void v13_7 = v4_2;
                        v13_6.m0(v0_2);
                        v13_7.a = 0;
                        v13_7.b = 0;
                        v13_7.c = 0;
                        v13_7.d = 0;
                        v13_7.j = 11;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v13_7) != v3_0) {
                            v1_1 = v13_7;
                            com.yunke.rpa.api.By.a.f();
                            v1_1.j = 12;
                            if (kotlinx.coroutines.DelayKt.delay(3000, v1_1) != v3_0) {
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            } else {
                            }
                        } else {
                        }
                    } else {
                        if (v13_6.K()) {
                            void v13_16;
                            Object v11_11;
                            com.yunke.helper.newScript.core.StepResult$Failed v4_9;
                            int v14_9 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_2.get(v12_0));
                            int v15_6 = v14_9.getType();
                            if (v15_6 == 0) {
                                v13_16 = v4_2;
                                v4_9 = v13_6;
                                v21 = v35_1;
                                v11_11 = v12_0;
                            } else {
                                switch (v15_6.hashCode()) {
                                    case 49:
                                        if (v15_6.equals("1")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                            int v14_20 = v14_9.getContent();
                                            if (v14_20 == 0) {
                                                v14_20 = "";
                                            }
                                            v4_2.a = v13_6;
                                            v4_2.b = v0_2;
                                            v4_2.c = v1_2;
                                            v4_2.d = 0;
                                            v4_2.e = v12_0;
                                            v4_2.f = v10_0;
                                            int v15_17 = v35_1;
                                            v4_2.j = v15_17;
                                            v21 = v15_17;
                                            com.yunke.common.net.entity.MaterialMsgsEntity v18_3 = v4_2;
                                            if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v14_20, 0, 0, 0, 0, v18_3, 30, 0) != v3_0) {
                                                v4_2 = v18_3;
                                                v11_0 = v10_0;
                                                v10_1 = v12_0;
                                                v12_0 = (v10_1 + 1);
                                                v10_0 = v11_0;
                                                v35_1 = v21;
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            v13_16 = v4_2;
                                            v4_9 = v13_6;
                                            v21 = v35_1;
                                            v11_11 = v12_0;
                                        }
                                    case 50:
                                        if (v15_6.equals("2")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                            int v14_18 = v35_1;
                                            while(true) {
                                                int v15_12 = (v12_0 + v14_18);
                                                if ((v15_12 >= v1_2.size()) || (v14_18 >= 5)) {
                                                    break;
                                                }
                                                long v8_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_2.get(v15_12));
                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_4.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v8_4.getType(), "3"))) {
                                                    break;
                                                }
                                                v14_18++;
                                            }
                                            v4_2.a = v13_6;
                                            v4_2.b = v0_2;
                                            v4_2.c = v1_2;
                                            v4_2.d = 0;
                                            v4_2.e = v12_0;
                                            v4_2.f = v10_0;
                                            v4_2.g = v14_18;
                                            v4_2.j = 2;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v4_2) != v3_0) {
                                                v14_1 = v0_2;
                                                v0_1 = v13_6;
                                                v13_1 = v1_2;
                                                v1_1 = v4_2;
                                                v4_0 = v14_18;
                                                v1_1.a = v0_1;
                                                v1_1.b = v14_1;
                                                v1_1.c = v13_1;
                                                v1_1.e = v12_0;
                                                v1_1.f = v10_0;
                                                v1_1.g = v4_0;
                                                v1_1.j = 3;
                                                com.yunke.common.net.entity.MaterialMsgsEntity v18_1 = v1_1;
                                                com.yunke.helper.script.util.WechatChattingManager v1_5 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v18_1, 2, 0);
                                                if (v1_5 != v3_0) {
                                                    v15_1 = v0_1;
                                                    v0_3 = v1_5;
                                                    v1_1 = v18_1;
                                                    if (!((Boolean) v0_3).booleanValue()) {
                                                        v8_0 = 1500;
                                                        v0_2 = v14_1;
                                                        v1_2 = v13_1;
                                                        v13_6 = v15_1;
                                                        v12_0 += v4_0;
                                                        v10_0 = (v4_0 + v10_0);
                                                        v4_2 = v1_1;
                                                    } else {
                                                        v1_1.a = v15_1;
                                                        v1_1.b = v14_1;
                                                        v1_1.c = v13_1;
                                                        v1_1.e = v12_0;
                                                        v1_1.f = v10_0;
                                                        v1_1.g = v4_0;
                                                        v1_1.j = 4;
                                                        v8_0 = 1500;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                            v1_1.a = v15_1;
                                                            v1_1.b = v14_1;
                                                            v1_1.c = v13_1;
                                                            v1_1.e = v12_0;
                                                            v1_1.f = v10_0;
                                                            v1_1.g = v4_0;
                                                            v1_1.j = 5;
                                                            int v27_1 = v1_1;
                                                            int v24_1 = v4_0;
                                                            int v23_1 = v10_0;
                                                            if (com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v23_1, v24_1, 0, 0, v27_1, 12, 0) != v3_0) {
                                                                v10_0 = v23_1;
                                                                v4_0 = v24_1;
                                                                v1_1 = v27_1;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 51:
                                        if (v15_6.equals("3")) {
                                        }
                                        break;
                                    case 53:
                                        if (v15_6.equals("5")) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                            v4_2.a = v13_6;
                                            v4_2.b = v0_2;
                                            v4_2.c = v1_2;
                                            v4_2.d = v14_9;
                                            v4_2.e = v12_0;
                                            v4_2.f = v10_0;
                                            v4_2.j = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(v8_0, v4_2) != v3_0) {
                                                v14_10 = v0_2;
                                                v0_13 = v13_6;
                                                v13_8 = v1_2;
                                                v1_1 = v4_2;
                                                v4_6 = v10_0;
                                                v10_2 = v12_0;
                                                v12_3 = v14_9;
                                                v1_1.a = v0_13;
                                                v1_1.b = v14_10;
                                                v1_1.c = v13_8;
                                                v1_1.d = v12_3;
                                                v1_1.e = v10_2;
                                                v1_1.f = v4_6;
                                                v1_1.j = 7;
                                                com.yunke.common.net.entity.MaterialMsgsEntity v18_0 = v1_1;
                                                com.yunke.helper.script.util.WechatChattingManager v1_3 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v18_0, 2, 0);
                                                if (v1_3 != v3_0) {
                                                    v15_8 = v14_10;
                                                    v14_11 = v13_8;
                                                    v13_9 = v12_3;
                                                    v12_4 = v10_2;
                                                    v10_3 = v0_13;
                                                    v0_3 = v1_3;
                                                    v1_1 = v18_0;
                                                    if (!((Boolean) v0_3).booleanValue()) {
                                                        v13_6 = v10_3;
                                                        v0_2 = v15_8;
                                                        v10_0 = v4_6;
                                                        v4_2 = v1_1;
                                                        v1_2 = v14_11;
                                                        v12_0 = (v12_4 + 1);
                                                    } else {
                                                        v1_1.a = v10_3;
                                                        v1_1.b = v15_8;
                                                        v1_1.c = v14_11;
                                                        v1_1.d = v13_9;
                                                        v1_1.e = v12_4;
                                                        v1_1.f = v4_6;
                                                        v1_1.j = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(v8_0, v1_1) != v3_0) {
                                                            int v23_0;
                                                            int v0_18 = v13_9.getDesc();
                                                            if (v0_18 != 0) {
                                                                v23_0 = v0_18;
                                                            } else {
                                                                v23_0 = "";
                                                            }
                                                            v1_1.a = v10_3;
                                                            v1_1.b = v15_8;
                                                            v1_1.c = v14_11;
                                                            v1_1.d = 0;
                                                            v1_1.e = v12_4;
                                                            v1_1.f = v4_6;
                                                            v1_1.j = 9;
                                                            com.yunke.helper.script.util.WechatChattingManager v28_0 = v1_1;
                                                            if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v23_0, 0, 0, 0, 0, v28_0, 30, 0) != v3_0) {
                                                                v13_11 = v14_11;
                                                                v14_13 = v15_8;
                                                                v1_1 = v28_0;
                                                                v15_9 = v10_3;
                                                                v1_1.a = v15_9;
                                                                v1_1.b = v14_13;
                                                                v1_1.c = v13_11;
                                                                v1_1.e = v12_4;
                                                                v1_1.f = v4_6;
                                                                v1_1.j = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(v8_0, v1_1) != v3_0) {
                                                                    v10_0 = v4_6;
                                                                    v0_2 = v14_13;
                                                                    v4_2 = v1_1;
                                                                    v1_2 = v13_11;
                                                                    v13_6 = v15_9;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                }
                            }
                            v12_0 = (v11_11 + 1);
                            v13_6 = v4_9;
                            v4_2 = v13_16;
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被取消");
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("任务被取消");
                }
            case 1:
                com.yunke.helper.newScript.core.StepResult$Failed v4_1 = v1_1.f;
                v10_1 = v1_1.e;
                int v12_2 = ((java.util.List) v1_1.c);
                void v13_5 = ((String) v1_1.b);
                int v14_5 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v21 = 1;
                v11_0 = v4_1;
                v0_2 = v13_5;
                v13_6 = v14_5;
                v4_2 = v1_1;
                v1_2 = v12_2;
                break;
            case 2:
                v35_1 = 1;
                v4_0 = v1_1.g;
                v10_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_1 = ((java.util.List) v1_1.c);
                v14_1 = ((String) v1_1.b);
                int v15_4 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_1 = v15_4;
                break;
            case 3:
                v35_1 = 1;
                v4_0 = v1_1.g;
                v10_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_1 = ((java.util.List) v1_1.c);
                v14_1 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 4:
                v35_1 = 1;
                v4_0 = v1_1.g;
                v10_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_1 = ((java.util.List) v1_1.c);
                v14_1 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 5:
                v35_1 = 1;
                v4_0 = v1_1.g;
                v10_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_1 = ((java.util.List) v1_1.c);
                v14_1 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 6:
                v35_1 = 1;
                v4_6 = v1_1.f;
                v10_2 = v1_1.e;
                v12_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_1.d);
                v13_8 = ((java.util.List) v1_1.c);
                v14_10 = ((String) v1_1.b);
                int v15_23 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_13 = v15_23;
                break;
            case 7:
                v35_1 = 1;
                v4_6 = v1_1.f;
                int v10_6 = v1_1.e;
                int v12_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_1.d);
                void v13_18 = ((java.util.List) v1_1.c);
                int v14_24 = ((String) v1_1.b);
                int v15_21 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v12_4 = v10_6;
                v10_3 = v15_21;
                v15_8 = v14_24;
                v14_11 = v13_18;
                v13_9 = v12_8;
                break;
            case 8:
                v4_6 = v1_1.f;
                v12_4 = v1_1.e;
                v13_9 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_1.d);
                v14_11 = ((java.util.List) v1_1.c);
                v15_8 = ((String) v1_1.b);
                v35_1 = 1;
                v10_3 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 9:
                v4_6 = v1_1.f;
                v12_4 = v1_1.e;
                v13_11 = ((java.util.List) v1_1.c);
                v14_13 = ((String) v1_1.b);
                v15_9 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v35_1 = 1;
                break;
            case 10:
                v4_6 = v1_1.f;
                v12_4 = v1_1.e;
                v13_11 = ((java.util.List) v1_1.c);
                v14_13 = ((String) v1_1.b);
                v15_9 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v35_1 = 1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_3);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    private final Object l0(com.yunke.common.net.entity.WakeupCusEntity p8, kotlin.coroutines.Continuation p9)
    {
        Object v0_3;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$p)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$p(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$p) p9);
            com.yunke.helper.script.util.WechatScriptUtil v1_2 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$p) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$p) p9).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v8_3;
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$p v4 = v0_3;
        Object v9_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatScriptUtil v1_1 = v4.d;
        if (v1_1 == null) {
            Object v9_4;
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_3 = this.e.getMaterial();
            if (v9_3 == null) {
                v9_4 = 0;
            } else {
                v9_4 = v9_3.getMsgs();
            }
            if (v9_4 == null) {
                v9_4 = kotlin.collections.CollectionsKt.emptyList();
            }
            com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v8_2 = String.valueOf(p8.getId());
            v4.a = this;
            v4.d = 1;
            v9_1 = this.k0(v8_2, v9_4, v4);
            if (v9_1 != v0_1) {
                v8_3 = this;
                Object v9_5 = ((com.yunke.helper.newScript.core.StepResult) v9_1);
                v8_3.x("发送完毕，返回主页");
                v4.a = v9_5;
                v4.d = 2;
                if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0) != v0_1) {
                    return v9_5;
                }
            }
        } else {
            if (v1_1 == 1) {
                v8_3 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v8_9 = ((com.yunke.helper.newScript.core.StepResult) v4.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    return v8_9;
                }
            }
        }
        return v0_1;
    }

    private final void m0(String p4)
    {
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$updateTaskStatus$1 v0_0 = this.j;
        com.yunke.common.net.request.TaskCompleteBody v1_4 = new StringBuilder();
        v1_4.append("更新任务状态: taskKey=");
        v1_4.append(v0_0);
        v1_4.append(", customerId=");
        v1_4.append(p4);
        this.x(v1_4.toString());
        com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(this.i).taskKey(this.j).num(1).doStatus(2).setCusId(p4)).enqueue(new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$updateTaskStatus$1(this));
        return;
    }

    private final Object n0(kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.core.StepResult$Success v5_0 = this.f;
        StringBuilder v0_2 = new java.util.ArrayList();
        com.yunke.helper.newScript.core.StepResult$Success v5_8 = v5_0.iterator();
        while (v5_8.hasNext()) {
            String v1_3 = v5_8.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.WakeupInfoEntity) v1_3).getUserWxAlias(), this.l)) {
                v0_2.add(v1_3);
            }
        }
        if (!v0_2.isEmpty()) {
            com.yunke.helper.newScript.core.StepResult$Success v5_4 = ((com.yunke.common.net.entity.WakeupInfoEntity) v0_2.get(0)).getUserWxAlias();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "matched[0].userWxAlias");
            this.n = v5_4;
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("账号匹配成功: ");
            v0_4.append(v5_4);
            this.x(v0_4.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            StringBuilder v0_5 = this.m;
            String v1_2 = new StringBuilder();
            v1_2.append("*");
            v1_2.append(v0_5);
            v1_2.append("* 内暂无可被唤醒客户，请根据任务详情中的提示，选择对应微信执行任务");
            return new com.yunke.helper.newScript.core.StepResult$Failed(v1_2.toString());
        }
    }

    private final com.yunke.helper.newScript.core.StepResult o0()
    {
        if (this.j.length() != 0) {
            if (this.i.length() != 0) {
                if (!this.f.isEmpty()) {
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("唤醒列表为空");
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("登录信息异常");
            }
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务异常：taskKey为空");
        }
    }

    private final Object p0(kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$q)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$q(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$q) p19);
            Object v3_2 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$q) p19).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$q) p19).f = (v3_2 - -2147483648);
            }
        }
        long v10_1;
        long v8_2;
        String v4_1;
        Object v1_2 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v2_1.f;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_2);
            v2_1.a = this;
            v2_1.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(4000, v2_1) != v3_1) {
                v4_1 = this;
                if (!com.yunke.helper.script.util.WechatScriptUtil.a.d0()) {
                    v10_1 = System.currentTimeMillis();
                    v8_2 = 20000;
                    if ((!v4_1.K()) || ((System.currentTimeMillis() - v10_1) >= v8_2)) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未能进入微信首页");
                        v2_1.a = 0;
                        v2_1.f = 3;
                        if (kotlinx.coroutines.DelayKt.delay(3000, v2_1) == v3_1) {
                            return v3_1;
                        }
                    } else {
                        v2_1.a = v4_1;
                        v2_1.b = v10_1;
                        v2_1.c = v8_2;
                        v2_1.f = 2;
                        if (kotlinx.coroutines.DelayKt.delay(3000, v2_1) == v3_1) {
                            return v3_1;
                        } else {
                            if (!com.yunke.helper.script.util.WechatScriptUtil.a.d0()) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("请选择执行的微信");
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
            } else {
                if (v4_0 == 2) {
                    v8_2 = v2_1.c;
                    v10_1 = v2_1.b;
                    v4_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_2);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v1_2);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    protected Object A(kotlin.coroutines.Continuation p4)
    {
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT_WAKE_UP_MSG");
        kotlin.Unit v4_4 = this.j;
        int v0_2 = this.f.size();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("任务开始 - taskKey: ");
        v1_1.append(v4_4);
        v1_1.append(", 待唤醒列表数: ");
        v1_1.append(v0_2);
        this.x(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("验证任务参数", new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$a(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入微信主页", new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$b(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Action("获取登录信息", com.yunke.helper.newScript.nodes.WechatNodes.a.e(), new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$c(this, 0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v13_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("验证账号匹配", new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$d(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v14_4 = new com.yunke.helper.newScript.core.ScriptStep$Loop("批量发送消息", new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$e(this, 0), com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$f.a, new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$g(this, 0), com.yunke.helper.newScript.core.LoopErrorStrategy.a, 0, 0, 0, 0, 0, 992, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v15_7 = new com.yunke.helper.newScript.core.ScriptStep$Logic("上报任务日志", new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$h(this, 0), 1, 0, 0, 0, 56, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_7 = new com.yunke.helper.newScript.core.ScriptStep[6];
        v2_7[0] = v1_1;
        v2_7[1] = v11_1;
        v2_7[2] = v12_2;
        v2_7[3] = v13_4;
        v2_7[4] = v14_4;
        v2_7[5] = v15_7;
        return kotlin.collections.CollectionsKt.listOf(v2_7);
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.WechatNodes.a;
        int v1_0 = v0_0.e();
        java.util.List v0_2 = v0_0.c();
        com.yunke.helper.newScript.core.PageNode[] v2_1 = new com.yunke.helper.newScript.core.PageNode[2];
        v2_1[0] = v1_0;
        v2_1[1] = v0_2;
        return kotlin.collections.CollectionsKt.listOf(v2_1);
    }

    protected String v()
    {
        return this.h;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$l v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$l)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$l(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$l) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$l) p7).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$l) p7).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v2_1;
        StringBuilder v7_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.b = p6;
            v0_2.e = 1;
            if (com.yunke.helper.newScript.core.NodeNavigator.a.c(v0_2) != v1_1) {
                v2_1 = this;
                if (!(p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
                    if (!(p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) {
                        if ((p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Cancelled)) {
                            v2_1.x("任务被取消");
                        }
                    } else {
                        String v6_5 = ((com.yunke.helper.newScript.core.ScriptResult$Failed) p6).g();
                        StringBuilder v7_7 = new StringBuilder();
                        v7_7.append("任务失败: ");
                        v7_7.append(v6_5);
                        v2_1.x(v7_7.toString());
                        if (v2_1.g) {
                            v0_2.a = 0;
                            v0_2.b = 0;
                            v0_2.e = 2;
                            if (v2_1.e0(v0_2) != v1_1) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v1_1;
                            }
                        }
                    }
                } else {
                    v2_1.x("任务完成");
                }
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 == 1) {
                p6 = ((com.yunke.helper.newScript.core.ScriptResult) v0_2.b);
                v2_1 = ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
