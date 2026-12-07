package com.yunke.helper.ui.wxWindows;
public final class WechatHomeWindowActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding a;
    private com.yunke.helper.ui.wxWindows.adapter.WechatHomeWindowAdapter b;
    private final kotlin.Lazy c;
    private int d;
    private int e;
    private String f;
    private com.chad.library.adapter.base.listener.OnItemClickListener g;
    private final java.util.Map h;

    static WechatHomeWindowActivity()
    {
        return;
    }

    public WechatHomeWindowActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel), new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$special$$inlined$viewModels$default$3(0, this));
        this.f = "";
        this.g = new com.yunke.helper.ui.wxWindows.n(this);
        kotlin.Pair v2_0 = kotlin.TuplesKt.to("6", com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
        kotlin.TuplesKt.to("5", com.yunke.helper.ui.MassSendGroupSettingActivity);
        kotlin.TuplesKt.to("148", com.yunke.helper.ui.ChattingCardSendFriendActivity);
        kotlin.TuplesKt.to("136", com.yunke.helper.ui.ChattingGroupSendFriendActivity);
        kotlin.TuplesKt.to("4", com.yunke.helper.ui.MassSendFriendSettingActivity);
        kotlin.TuplesKt.to("53", com.yunke.helper.ui.GroupMiniProgramActivity);
        kotlin.TuplesKt.to("61", com.yunke.helper.ui.GroupMiniProgramSendGroupActivity);
        this.h = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v2_0, kotlin.TuplesKt.to("300", com.yunke.helper.ui.home.HomeFunctionActivity)}));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.n0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K()
    {
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.S();
        return;
    }

    public static synthetic void L()
    {
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.e0();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding M(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.adapter.WechatHomeWindowAdapter N(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p0)
    {
        return p0.b;
    }

    public static final synthetic int O(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p0)
    {
        return p0.e;
    }

    public static final synthetic int P(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void Q(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p0)
    {
        p0.initRv();
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p0, com.yunke.common.net.entity.WindowFunctionAllEntity p1)
    {
        p0.o0(p1);
        return;
    }

    private static final void S()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_menu_home_move", com.yunke.helper.UiApp.mContext);
        return;
    }

    private final void U()
    {
        com.yunke.common.net.d.witchNewWxz().O1().enqueue(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$getHidSetting$1());
        return;
    }

    private final com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel X()
    {
        return ((com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel) this.c.getValue());
    }

    private final void Z()
    {
        int v3_3;
        android.content.Intent v0_4 = com.yunke.helper.utils.FunctionConfigHelper.a.c(1);
        if (v0_4 == null) {
            v3_3 = 0;
        } else {
            String v2_3 = new android.content.Intent(this, com.yunke.helper.ui.function.FunctionActivity);
            ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.first(v0_4.getTabItem())).setIntentType(1);
            v3_3 = kotlin.Unit.INSTANCE;
            v2_3.putExtra("functionItem", v0_4);
            v2_3.setFlags(268435456);
            this.startActivity(v2_3);
        }
        if (v3_3 == 0) {
            android.content.Intent v0_3 = new android.content.Intent(this, com.yunke.helper.ui.GroupAddFriendSettingActivity);
            v0_3.putExtra("type", 1);
            this.startActivity(v0_3);
            this.finish();
        }
        return;
    }

    private final void a0()
    {
        if (this.d != 1) {
            com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, -1, com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity, 0, 4, 0);
            return;
        } else {
            android.content.Intent v0_2 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationThreeActivity);
            v0_2.addFlags(805306368);
            v0_2.putExtra("type", 1);
            v0_2.putExtra("fromPage", 1);
            this.startActivity(v0_2);
            this.finish();
            return;
        }
    }

    private final void b0()
    {
        if (com.yunke.helper.task.m4.R2(this)) {
            this.finish();
        }
        return;
    }

    private final void c0(com.yunke.common.net.entity.WindowFunctionAllEntity p7)
    {
        if (p7.getJumpUrl().length() <= 0) {
            com.yunke.util.LogUtils.a.c("----功能有问题，无法识别---");
            this.finish();
            return;
        } else {
            android.content.Intent v0_1 = com.yunke.common.net.PrivateDomainAddress.a;
            if (!v0_1.p()) {
                if (!v0_1.g()) {
                    if (!v0_1.f()) {
                        if (p7.getVariables().length() <= 0) {
                            android.content.Intent v0_7 = new android.content.Intent(this, com.yunke.helper.ui.web.WindowWebActivity);
                            v0_7.putExtra("url", p7.getJumpUrl());
                            this.startActivity(v0_7);
                            this.finish();
                            return;
                        } else {
                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$handleCustomFunction$3(this, p7, 0), "悬浮窗获取好友信息");
                            this.finish();
                            return;
                        }
                    } else {
                        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$handleCustomFunction$2(p7, 0), "悬浮窗获取好友信息");
                        this.finish();
                        return;
                    }
                } else {
                    this.V(p7.getJumpUrl(), this.f);
                    return;
                }
            } else {
                if (!kotlin.text.StringsKt.contains$default(p7.getJumpUrl(), "type=3023", 0, 2, 0)) {
                    if (android.text.TextUtils.isEmpty(this.f)) {
                        com.yunke.util.j.d("获取昵称异常，直接去获取信息");
                        this.q0(p7.getJumpUrl(), "");
                        return;
                    } else {
                        this.Y(this.f, p7.getJumpUrl());
                        return;
                    }
                } else {
                    android.content.Intent v0_20 = new android.content.Intent(this, com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity);
                    v0_20.putExtra("url", p7.getJumpUrl());
                    this.startActivity(v0_20);
                    this.finish();
                    return;
                }
            }
        }
    }

    private final void d0()
    {
        this.U();
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.wxWindows.p(), 500);
        this.finish();
        return;
    }

    private static final void e0()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
            com.yunke.helper.ui.FloatWindowUtil.Q().t0(0);
            return;
        } else {
            com.yunke.helper.ui.FloatWindowUtil.Q().r0(0);
            return;
        }
    }

    private final void f0(boolean p3)
    {
        com.yunke.helper.utils.AiQuotaGateHelper.a.i(this, new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$handleGptAnalysis$1(this, p3));
        return;
    }

    private final void g0(com.yunke.common.net.entity.WindowFunctionAllEntity p14)
    {
        int v0_0 = p14.getName();
        switch (v0_0.hashCode()) {
            case -969738546:
                if (v0_0.equals("发图文到群")) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, 5, com.yunke.helper.ui.MassSendGroupSettingActivity, 0, 4, 0);
                    return;
                } else {
                }
            case -75766517:
                if (v0_0.equals("小程序到好友")) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, 53, com.yunke.helper.ui.GroupMiniProgramActivity, 0, 4, 0);
                    return;
                } else {
                }
            case 2594820:
                if (v0_0.equals("发图文到好友")) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, 6, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity, 0, 4, 0);
                    return;
                } else {
                }
            case 35251681:
                if (v0_0.equals("话术库")) {
                    this.h0();
                    return;
                } else {
                }
            case 222610887:
                if (v0_0.equals("转发视频号")) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, 148, com.yunke.helper.ui.ChattingCardSendFriendActivity, 0, 4, 0);
                    return;
                } else {
                }
            case 723856876:
                if (v0_0.equals("客户标签")) {
                    this.U();
                    if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
                        com.yunke.helper.ui.FloatWindowUtil.Q().t0(2);
                    } else {
                        com.yunke.helper.ui.FloatWindowUtil.Q().r0(2);
                    }
                    this.finish();
                    return;
                } else {
                }
            case 724146794:
                if (v0_0.equals("客户资料")) {
                    this.d0();
                    return;
                } else {
                }
            case 807780708:
                if (v0_0.equals("更多功能")) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, -1, com.yunke.helper.ui.home.HomeFunctionActivity, 0, 4, 0);
                    return;
                } else {
                }
            case 813947725:
                if (v0_0.equals("智能分析")) {
                    int v14_7;
                    int v14_6 = p14.getNewIcon();
                    if (v14_6 == 0) {
                        v14_7 = 0;
                    } else {
                        v14_7 = v14_6.booleanValue();
                    }
                    this.f0(v14_7);
                    return;
                } else {
                }
            case 974406147:
                if (v0_0.equals("群@消息")) {
                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$handleLegacyFunction$1(this, 0), 3, 0);
                    return;
                } else {
                }
            case 994237455:
                if (v0_0.equals("群内好友")) {
                    this.Z();
                    return;
                } else {
                }
            case 994752047:
                if (v0_0.equals("群发助手")) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, 4, com.yunke.helper.ui.MassSendFriendSettingActivity, 0, 4, 0);
                    return;
                } else {
                }
            case 1115599027:
                if (v0_0.equals("辅助回复")) {
                    this.i0();
                    return;
                } else {
                }
            case 1305063382:
                if (v0_0.equals("自动打招呼")) {
                    this.a0();
                    return;
                } else {
                }
            case 1359860662:
                if (v0_0.equals("发小程序到群")) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, 61, com.yunke.helper.ui.GroupMiniProgramSendGroupActivity, 0, 4, 0);
                    return;
                } else {
                }
            case 1368914905:
                if (v0_0.equals("清理未读消息")) {
                    this.b0();
                    return;
                } else {
                }
            case 1841047788:
                if (v0_0.equals("群发9个好友")) {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, 136, com.yunke.helper.ui.ChattingGroupSendFriendActivity, 0, 4, 0);
                    return;
                } else {
                }
            default:
        }
        this.c0(p14);
        return;
    }

    private final void h0()
    {
        if (!this.j0()) {
            int v1 = this.d;
            int v2 = 1;
            if ((v1 != 1) && (v1 != 2)) {
                v2 = 0;
            }
            com.yunke.helper.assistreply.AssistOverlayCoordinator.a.x(v2);
            this.finish();
            return;
        } else {
            return;
        }
    }

    private final void i0()
    {
        if (!this.j0()) {
            com.yunke.helper.utils.AiQuotaGateHelper.a.i(this, new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$handleSmartReply$1(this));
            return;
        } else {
            return;
        }
    }

    private final void initRv()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.wxWindows.adapter.WechatHomeWindowAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        com.yunke.helper.ui.wxWindows.adapter.WechatHomeWindowAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.SlideInLeft);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.setOnItemClickListener(this.g);
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_7 = v0_6.rv;
        com.yunke.helper.ui.wxWindows.adapter.WechatHomeWindowAdapter v1_2 = this.b;
        if (v1_2 != null) {
            v3 = v1_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_7.setAdapter(v3);
        return;
    }

    private final boolean j0()
    {
        if (this.e != 0) {
            com.yunke.common.util.a.b(this, "该功能暂未支持当前平台，敬请期待");
            this.finish();
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean k0(android.view.View p6, int p7, int p8)
    {
        if (p6 != 0) {
            int v1_1 = new int[2];
            p6.getLocationOnScreen(v1_1);
            int v2 = v1_1[0];
            int v1_2 = v1_1[1];
            int v4_0 = (p6.getMeasuredWidth() + v2);
            int v6_1 = p6.getMeasuredHeight();
            if ((v1_2 > p8) || ((p8 > (v6_1 + v1_2)) || ((p7 < v2) || (p7 > v4_0)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final void l0(int p2, Class p3, boolean p4)
    {
        Class v2_3 = com.yunke.helper.utils.FunctionConfigHelper.a.c(p2);
        if (v2_3 != null) {
            android.content.Intent v3_2 = new android.content.Intent();
            v3_2.putExtra("functionItem", v2_3);
            v3_2.setClass(this, com.yunke.helper.ui.function.FunctionActivity);
            this.startActivity(v3_2);
        } else {
            this.startActivity(new android.content.Intent(this, p3));
        }
        if (p4) {
            this.finish();
        }
        return;
    }

    static synthetic void m0(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p0, int p1, Class p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        p0.l0(p1, p2, p3);
        return;
    }

    private static final void n0(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        if (com.yunke.helper.util.g.P()) {
            com.yunke.common.net.entity.WindowFunctionAllEntity v2_2 = p1.b;
            if (v2_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_2 = 0;
            }
            com.yunke.common.net.entity.WindowFunctionAllEntity v2_5 = ((com.yunke.common.net.entity.WindowFunctionAllEntity) v2_2.getData().get(p4));
            com.yunke.util.LogUtils.a.c(com.yunke.util.GsonUtils.a.d(v2_5));
            p1.o0(v2_5);
            return;
        } else {
            com.yunke.common.util.a.b(p1, "当前系统不适配，请联系管理员");
            p1.finish();
            return;
        }
    }

    private final void o0(com.yunke.common.net.entity.WindowFunctionAllEntity p10)
    {
        String v1_9 = com.yunke.util.GsonUtils.a.d(p10);
        String v2_6 = new StringBuilder();
        v2_6.append("---get---");
        v2_6.append(v1_9);
        com.yunke.util.LogUtils.a.c(v2_6.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getName(), "客户资料")) {
            boolean v0_11;
            boolean v0_10 = com.yunke.material.f0.b().c();
            if (!v0_10) {
                v0_11 = 0;
            } else {
                v0_11 = v0_10.g();
            }
            if (!v0_11) {
                boolean v0_8 = new android.content.Intent(this, com.yunke.helper.ui.newMain.NewMainActivity);
                v0_8.putExtra("function", 1);
                v0_8.putExtra("functionName", p10.getName());
                this.startActivity(v0_8);
                this.finish();
                return;
            }
        }
        if (p10.getFuncId().length() > 0) {
            boolean v0_14 = this.T();
            String v2_2 = p10.getFuncId();
            com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v3_4 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getNotNullAPPUser().userId");
            com.yunke.util.FunctionClickStatisticsHelper.n(this, v0_14, v2_2, v3_4);
        }
        boolean v0_16 = com.yunke.helper.utils.FunctionConfigHelper.a.b(p10.getName());
        if (!v0_16) {
            if ((p10.getFuncId().length() <= 0) || (p10.getFuncSource() != 2)) {
                Class v5_1 = ((Class) this.h.get(p10.getFuncId()));
                if (v5_1 == null) {
                    if (p10.getFuncId().length() <= 0) {
                        this.g0(p10);
                        return;
                    } else {
                        boolean v0_24 = p10.getFuncId();
                        switch (v0_24.hashCode()) {
                            case 49:
                                if (v0_24.equals("1")) {
                                    this.Z();
                                    return;
                                } else {
                                }
                            case 1599:
                                if (v0_24.equals("21")) {
                                    this.b0();
                                    return;
                                } else {
                                }
                            case 1695:
                                if (v0_24.equals("54")) {
                                    this.d0();
                                    return;
                                } else {
                                }
                            case 48882:
                                if (v0_24.equals("189")) {
                                    int v10_2;
                                    int v10_1 = p10.getNewIcon();
                                    if (v10_1 == 0) {
                                        v10_2 = 0;
                                    } else {
                                        v10_2 = v10_1.booleanValue();
                                    }
                                    this.f0(v10_2);
                                    return;
                                } else {
                                }
                            case 48904:
                                if (v0_24.equals("190")) {
                                    this.i0();
                                    return;
                                } else {
                                }
                            case 48905:
                                if (v0_24.equals("191")) {
                                    this.h0();
                                    return;
                                } else {
                                }
                            case 48907:
                                if (v0_24.equals("193")) {
                                    this.a0();
                                    return;
                                } else {
                                }
                            default:
                        }
                        this.c0(p10);
                        return;
                    }
                } else {
                    com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.m0(this, Integer.parseInt(p10.getFuncId()), v5_1, 0, 4, 0);
                    return;
                }
            } else {
                this.c0(p10);
                return;
            }
        } else {
            if ((kotlin.jvm.internal.Intrinsics.areEqual(p10.getName(), "群内好友")) || (kotlin.jvm.internal.Intrinsics.areEqual(p10.getFuncId(), "1"))) {
                ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.first(v0_16.getTabItem())).setIntentType(1);
            }
            int v10_10 = new android.content.Intent(this, com.yunke.helper.ui.function.FunctionActivity);
            v10_10.putExtra("functionItem", v0_16);
            this.startActivity(v10_10);
            this.finish();
            return;
        }
    }

    public final int T()
    {
        int v0_0 = this.d;
        if (v0_0 == 0) {
            return 2;
        } else {
            if (v0_0 == 1) {
                int v0_6 = this.e;
                if (v0_6 == 1) {
                    return 9;
                } else {
                    if (v0_6 == 2) {
                        return 10;
                    } else {
                        if (v0_6 == 3) {
                            return 7;
                        } else {
                            return 3;
                        }
                    }
                }
            } else {
                if (this.e != 3) {
                    return 4;
                } else {
                    return 8;
                }
            }
        }
    }

    public final void V(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "friendWxNickname");
        retrofit2.Call v0_6 = new StringBuilder();
        v0_6.append("--getLanTuInfo--friendWxNickname--");
        v0_6.append(p4);
        v0_6.append("--url--");
        v0_6.append(p3);
        com.yunke.util.j.d(v0_6.toString());
        com.yunke.common.net.d.H().l(new com.yunke.common.net.request.FriendWxNicknameBody().friendWxNickname(p4)).enqueue(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$getLanTuInfo$1(p4, this, p3));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener W()
    {
        return this.g;
    }

    public final void Y(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        com.yunke.common.net.d.with().g1(new com.yunke.common.net.request.ContactInfoBody().setCustomerWechatNickName(p3).isDuo(0)).enqueue(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$getWechatInfo$1(this, p4));
        return;
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p5)
    {
        if ((p5) && (p5.getAction() == 1)) {
            android.os.Handler v0_7 = ((int) p5.getRawX());
            com.yunke.helper.ui.wxWindows.o v1_0 = ((int) p5.getRawY());
            long v2_0 = this.a;
            if (v2_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_0 = 0;
            }
            if (!this.k0(v2_0.rv, v0_7, v1_0)) {
                com.yunke.util.LogUtils.a.c("---2222222");
                new android.os.Handler().postDelayed(new com.yunke.helper.ui.wxWindows.o(), 1000);
                this.finish();
            } else {
                com.yunke.util.LogUtils.a.c("---11111111");
            }
        }
        return super.dispatchTouchEvent(p5);
    }

    public final void initLiveData()
    {
        this.X().f(this.d, this.e);
        if (this.d == 1) {
            this.X().i();
        }
        this.X().h().observe(this, new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$initLiveData$1(this)));
        this.X().o().observe(this, new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$initLiveData$2(this)));
        return;
    }

    protected void initView()
    {
        com.yunke.util.InjectSdkHelper.h(new com.yunke.helper.rgx.PhoneBridgeHostBridge(), this);
        this.f = "";
        if ((this.getIntent() != null) && (this.getIntent().getExtras() != null)) {
            String v1_2 = this.getIntent().getExtras();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            this.d = v1_2.getInt("type", 0);
            String v1_5 = this.getIntent().getExtras();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
            this.e = v1_5.getInt("platform", 0);
            String v1_8 = this.getIntent().getExtras();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
            String v0_3 = v1_8.getString("remark", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "intent.extras!!.getString(\"remark\", \"\")");
            this.f = v0_3;
        }
        String v0_4 = this.f;
        String v1_10 = this.e;
        String v2_4 = new StringBuilder();
        v2_4.append("--remark--");
        v2_4.append(v0_4);
        v2_4.append("--platform--");
        v2_4.append(v1_10);
        com.yunke.util.j.d(v2_4.toString());
        com.yunke.helper.ui.FloatWindowUtils.Q().P("fl_menu_home_move");
        this.initRv();
        this.initLiveData();
        com.yunke.helper.utils.AiQuotaGateHelper.a.m();
        return;
    }

    public final void p0(com.yunke.common.net.entity.LanTuInfoEntity p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        if (p3 != null) {
            com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$startLanTuInfo$1 v0_3 = p3.getSalesConsultantId();
            if ((v0_3 != null) && (v0_3.length() != 0)) {
                p3.setUrl(p4);
                com.yunke.helper.script.CoroutineScriptExecutor v4_1 = p3.getFriendWxId();
                if ((v4_1 == null) || (v4_1.length() == 0)) {
                    com.yunke.helper.script.CoroutineScriptExecutor v4_3 = p3.getFriendWxAlias();
                    if ((v4_3 == null) || (v4_3.length() == 0)) {
                        com.yunke.util.j.d("--没有对应微信信息，直接去获取--");
                        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$startLanTuInfo$1(p3, 0), "获取客户信息中");
                        this.finish();
                        return;
                    }
                }
                com.yunke.util.j.d("--数据完整，直接启动界面--");
                com.yunke.helper.script.CoroutineScriptExecutor v4_7 = new android.content.Intent();
                v4_7.putExtra("lantu_info", p3);
                v4_7.addFlags(268435456);
                v4_7.setClass(this, com.yunke.helper.ui.web.LanTuWebActivity);
                this.startActivity(v4_7);
                this.finish();
                return;
            } else {
                com.yunke.common.util.a.b(this, "ID获取异常");
                return;
            }
        } else {
            com.yunke.common.util.a.b(this, "数据异常");
            return;
        }
    }

    public final void q0(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "code");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$startTask$1(p9, this, p8, 0), 3, 0);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWechatHomeWindowBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…echatHomeWindowActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }
}
