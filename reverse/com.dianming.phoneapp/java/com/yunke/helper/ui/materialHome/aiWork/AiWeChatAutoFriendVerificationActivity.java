package com.yunke.helper.ui.materialHome.aiWork;
public final class AiWeChatAutoFriendVerificationActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatAutoFriendVerificationAdapter c;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener d;

    static AiWeChatAutoFriendVerificationActivity()
    {
        return;
    }

    public AiWeChatAutoFriendVerificationActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.materialHome.aiWork.o1(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.V(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.U(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding L(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatAutoFriendVerificationAdapter M(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel N(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0)
    {
        return p0.getViewModel();
    }

    public static final synthetic void O(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0, String p1, boolean p2)
    {
        p0.W(p1, p2);
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, java.util.ArrayList p2)
    {
        p0.Y(p1, p2);
        return;
    }

    private final void R()
    {
        try {
            long v0_0 = java.util.Calendar.getInstance();
            v0_0.set(11, 0);
            v0_0.set(12, 0);
            v0_0.set(13, 0);
            v0_0.set(14, 0);
            long v0_1 = v0_0.getTimeInMillis();
            android.app.Application v3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v3).getNotificationMessageDao().deleteOldUnmanagedMessages(v0_1);
        } catch (Exception) {
        }
        return;
    }

    private final java.util.ArrayList S(com.yunke.common.net.AutoMaticFriendVerificationModel p14)
    {
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v2_4 = p14.getContents();
        if ((v2_4 != null) && (!v2_4.isEmpty())) {
            java.util.Iterator v2_0 = new StringBuilder();
            v2_0.append("----");
            v2_0.append(p14);
            v2_0.append("--");
            com.yunke.util.j.c("AutoTaskQueueService", v2_0.toString());
            try {
                java.util.Iterator v2_3 = p14.getContents().iterator();
            } catch (Exception) {
                String v14_1 = p14.getContents();
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("----");
                v0_2.append(v14_1);
                v0_2.append("--");
                com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
                return v1_1;
            }
            while (v2_3.hasNext()) {
                String v6_3 = ((com.yunke.common.net.entity.ContentModel) v2_3.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "2")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "4")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "5")) || (kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "6")))))) {
                    String v7_10 = "";
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "2")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "3")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "4")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "5")) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_3.getType(), "6")) {
                                        boolean v8_0;
                                        if (!android.text.TextUtils.isEmpty(v6_3.getDesc())) {
                                            v8_0 = v6_3.getDesc();
                                        } else {
                                            v8_0 = com.yunke.helper.utils.DateTimeFormatterUtil.a.b(v6_3.getContent());
                                        }
                                        v1_1.add(new com.yunke.common.net.entity.DownloadModel(v6_3.getContent(), v7_10, v8_0, "money_material"));
                                    } else {
                                        v7_10 = "voice";
                                    }
                                } else {
                                }
                            }
                            v7_10 = "file";
                        } else {
                            v7_10 = "video";
                        }
                    } else {
                        v7_10 = "image";
                    }
                }
            }
            return v1_1;
        } else {
            return 0;
        }
    }

    private static final void U(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.getViewModel().getHistoryList(1);
        return;
    }

    private static final void V(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        if (p5.getId() == 2131363551) {
            if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                boolean v4_3 = p3.c;
                kotlin.Unit v0_1 = 0;
                if (!v4_3) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_3 = 0;
                }
                boolean v4_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_3.getData().get(p6));
                if (!android.text.TextUtils.isEmpty(v4_7.getThirdUserId())) {
                    String v6_6 = com.yunke.repository.db.AppDB.Companion.get(p3).getAppInstanceDao().getAccountsByCategorySelectOnly("微信", v4_7.getThirdUserId());
                    if (v6_6 != null) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_6.getAccount(), v4_7.getThirdUserId())) {
                            p3 = p3.W(v4_7.getThirdFriendName(), 1);
                        } else {
                            p3 = p3.X(v6_6, v4_7.getThirdFriendName());
                        }
                        v0_1 = kotlin.Unit.INSTANCE;
                    }
                    if (v0_1 == null) {
                        p3 = p3.W(v4_7.getThirdFriendName(), 1);
                    }
                } else {
                    p3 = p3.W(v4_7.getThirdFriendName(), 1);
                }
                if (com.yunke.helper.task.m4.p4(p3, v4_7.getThirdFriendName())) {
                    p3.finish();
                }
            } else {
                String v6_10 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(p3).M(v6_10).N(v6_10).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p3)).P();
                return;
            }
        }
        return;
    }

    private final void W(String p2, boolean p3)
    {
        com.yunke.helper.task.m4.q4(0, p2, p3);
        return;
    }

    private final void X(com.yunke.repository.db.table.AppInstanceModel p8, String p9)
    {
        com.yunke.util.j.a("aIWeChatFriendVerificationLocalityEntity===", com.yunke.util.GsonUtils.a.d(p8));
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$openWxSearchNickNameMore$1(p8, this, p9, 0), 3, 0);
        return;
    }

    private final void Y(com.yunke.common.net.AutoMaticFriendVerificationModel p7, java.util.ArrayList p8)
    {
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a.n(p7, this, "AiWeChatAutoFriendVerificationActivity", new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode(1, 1, 1, 0), p8);
        return;
    }

    static synthetic void Z(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, java.util.ArrayList p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        p0.Y(p1, p2);
        return;
    }

    private final void a0()
    {
        String v2_2 = "";
        com.yunke.common.net.AutoMaticFriendVerificationModel v1_6 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        if (!android.text.TextUtils.isEmpty(v1_6)) {
            v2_2 = v1_6;
        }
        android.app.Application v4_3;
        com.yunke.common.net.AutoMaticFriendVerificationModel v1_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        if (!android.text.TextUtils.isEmpty(v2_2)) {
            String v2_1 = new com.google.gson.Gson().fromJson(v2_2, com.yunke.common.net.AutoMaticFriendVerificationModel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "{\n                Gson()…class.java)\n            }");
            v4_3 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v2_1);
        } else {
            v4_3 = new com.yunke.common.net.AutoMaticFriendVerificationModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        }
        v1_1.element = v4_3;
        if (v4_3 == null) {
            v1_1.element = new com.yunke.common.net.AutoMaticFriendVerificationModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        }
        com.yunke.util.j.a("AutoMaticFriendVerificationModel=======", String.valueOf(v1_1.element));
        if ((((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.element).getContents() != null) && (!((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.element).getContents().isEmpty())) {
            String v2_14 = this.S(((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.element));
            com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$runJs$1 v5_6 = com.yunke.util.LogUtils.a;
            boolean v6_5 = com.yunke.util.GsonUtils.a.d(v2_14);
            StringBuilder v7_3 = new StringBuilder();
            v7_3.append("-0-----");
            v7_3.append(v6_5);
            v5_6.c(v7_3.toString());
            if ((v2_14 != null) && (!v2_14.isEmpty())) {
                android.app.Application v4_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
                com.yunke.service.DownloadResourcesService.e.e(v4_0, v2_14, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$runJs$1(this, v1_1));
                return;
            } else {
                v5_6.c("---copyList.isEmpty()");
                com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.Z(this, ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.element), 0, 2, 0);
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.Z(this, ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.element), 0, 2, 0);
            return;
        }
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel getViewModel()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel) this.b.getValue());
    }

    private final void initLiveData()
    {
        this.getViewModel().getHistoryLiveData().observeStatus(this, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$initLiveData$1(this));
        this.getViewModel().getHistoryLiveData().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$initLiveData$2(this)));
        this.getViewModel().getTjNumberLiveData().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatAutoFriendVerificationAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.n1(this));
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v0_2 = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatAutoFriendVerificationAdapter();
        this.c = v0_2;
        v0_2.addChildClickViewIds(new int[] {2131363551}));
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.d);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v0_7 = v0_6.rv;
        int v1_1 = this.c;
        if (v1_1 != 0) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_7.setAdapter(v2);
        this.getViewModel().getHistoryList(1);
        return;
    }

    public final void Q()
    {
        com.hjq.window.n.m("task_execute_log");
        com.hjq.window.n.J("task_execute_log");
        com.hjq.window.n.m("task_execute_suspend");
        com.hjq.window.n.J("task_execute_suspend");
        com.hjq.window.n.m("script_task_cancel");
        com.hjq.window.n.J("script_task_cancel");
        com.hjq.window.n.m("msg_deposit_ai");
        com.hjq.window.n.J("msg_deposit_ai");
        com.yunke.helper.script.Script.a.y(0);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener T()
    {
        return this.d;
    }

    public final void b0(android.app.Activity p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        new com.lxj.xpopup.XPopup$Builder(p4).r(new com.yunke.helper.dialog.AiPointReminderDialog(p4, p5).a0(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$showAiDialog$1(p5, p4, this))).P();
        return;
    }

    public final void c0(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.j(this, 1)) {
            if (com.blankj.utilcode.util.h.R("com.tencent.mm")) {
                this.a0();
                return;
            } else {
                com.yunke.helper.util.f.a("未安装微信");
                return;
            }
        } else {
            return;
        }
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity$initView$1(this));
        this.initRv();
        this.initLiveData();
        this.R();
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivStart.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clLeft.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clRight.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivL.setSelected(1);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 != null) {
            v1 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvL.setSelected(1);
        return;
    }

    public void onClick(android.view.View p8)
    {
        androidx.constraintlayout.widget.ConstraintLayout v8_4;
        com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v0_0 = 0;
        if (p8 == null) {
            v8_4 = 0;
        } else {
            v8_4 = Integer.valueOf(p8.getId());
        }
        com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v1_3 = v1_1.clLeft.getId();
        if ((v8_4 == null) || (v8_4.intValue() != v1_3)) {
            com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v1_4 = this.a;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v1_6 = v1_4.clRight.getId();
            if ((v8_4 == null) || (v8_4.intValue() != v1_6)) {
                com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v1_0 = this.a;
                if (v1_0 != null) {
                    v0_0 = v1_0;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v0_2 = v0_0.ivStart.getId();
                if ((v8_4 != null) && (v8_4.intValue() == v0_2)) {
                    this.c0(this);
                }
                return;
            } else {
                androidx.constraintlayout.widget.ConstraintLayout v8_18 = this.a;
                if (v8_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_18 = 0;
                }
                v8_18.ivL.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v8_20 = this.a;
                if (v8_20 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_20 = 0;
                }
                v8_20.tvL.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v8_22 = this.a;
                if (v8_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_22 = 0;
                }
                v8_22.ivR.setSelected(1);
                androidx.constraintlayout.widget.ConstraintLayout v8_24 = this.a;
                if (v8_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_24 = 0;
                }
                v8_24.tvR.setSelected(1);
                androidx.constraintlayout.widget.ConstraintLayout v8_26 = this.a;
                if (v8_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_26 = 0;
                }
                v8_26.clData.setVisibility(8);
                androidx.constraintlayout.widget.ConstraintLayout v8_1 = this.a;
                if (v8_1 != null) {
                    v0_0 = v8_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.clTutorial.setVisibility(0);
                return;
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v8_5 = this.a;
            if (v8_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_5 = 0;
            }
            v8_5.ivL.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v8_7 = this.a;
            if (v8_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_7 = 0;
            }
            v8_7.tvL.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v8_9 = this.a;
            if (v8_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_9 = 0;
            }
            v8_9.ivR.setSelected(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_12 = this.a;
            if (v8_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_12 = 0;
            }
            v8_12.tvR.setSelected(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_14 = this.a;
            if (v8_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_14 = 0;
            }
            v8_14.clData.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_16 = this.a;
            if (v8_16 != null) {
                v0_0 = v8_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.clTutorial.setVisibility(8);
            return;
        }
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…endVerificationActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }
}
