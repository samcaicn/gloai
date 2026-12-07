package com.yunke.helper.ui.materialHome.windowReply;
public final class WindowNotificationReplyActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityWindowNotificationReplyBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationReplyHistoryAdapter c;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener d;

    static WindowNotificationReplyActivity()
    {
        return;
    }

    public WindowNotificationReplyActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.materialHome.windowReply.f(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p0)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.R(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.S(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWindowNotificationReplyBinding L(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationReplyHistoryAdapter M(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel N(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p0)
    {
        return p0.Q();
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel Q()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel) this.b.getValue());
    }

    private static final void R(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.Q().c(1, "4");
        return;
    }

    private static final void S(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        if (p4.getId() == 2131364626) {
            if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                boolean v3_3 = p2.c;
                com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationReplyHistoryAdapter v4_1 = 0;
                if (!v3_3) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_3 = 0;
                }
                boolean v3_6 = ((com.yunke.common.net.entity.AutoReplyHistoryEntity) v3_3.getData().get(p5));
                if (!v3_6.isTiktokType()) {
                    if (!v3_6.isXHSType()) {
                        boolean v3_7 = p2.c;
                        if (v3_7) {
                            v4_1 = v3_7;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        if (com.yunke.helper.task.m4.p4(p2, ((com.yunke.common.net.entity.AutoReplyHistoryEntity) v4_1.getData().get(p5)).getNickName())) {
                            p2.finish();
                        }
                    } else {
                        com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$onItemChildClickListener$1$2(v3_6), "小红书查询好友");
                        return;
                    }
                } else {
                    com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$onItemChildClickListener$1$1(v3_6), "抖音查询好友");
                    return;
                }
            } else {
                com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationReplyHistoryAdapter v4_6 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(p2).M(v4_6).N(v4_6).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p2)).P();
                return;
            }
        }
        return;
    }

    private final void initLiveData()
    {
        this.Q().c(1, "4");
        this.Q().m();
        this.Q().getHistoryLiveData().observeStatus(this, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$initLiveData$1(this));
        this.Q().e().observe(this, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$initLiveData$2(this)));
        this.Q().getHistoryLiveData().observe(this, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$initLiveData$3(this)));
        this.Q().b().observe(this, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$initLiveData$4(this)));
        return;
    }

    private final void initRv()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.a;
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationReplyHistoryAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.windowReply.g(this));
        androidx.recyclerview.widget.RecyclerView v0_2 = new com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationReplyHistoryAdapter();
        this.c = v0_2;
        v0_2.addChildClickViewIds(new int[] {2131364626}));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_7 = v0_6.rv;
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationReplyHistoryAdapter v1_1 = this.c;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_7.setAdapter(v2);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener O()
    {
        return this.d;
    }

    public final android.content.Intent P(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.putExtra("type", p3);
        v1_1.setClass(this, com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity);
        return v1_1;
    }

    protected void initView()
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityWindowNotificationReplyBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$initView$1(this));
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvTitle.setText("智能回复");
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvPermissionText.setText("智能回复未正常工作，请重新设置");
        this.initRv();
        this.initLiveData();
        android.widget.ImageView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.slPermission.setOnClickListener(this);
        android.widget.ImageView v0_7 = this.a;
        if (v0_7 != null) {
            v1 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.ivAdd.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p5)
    {
        android.content.Intent v5_2;
        String v0_0 = 0;
        if (p5 == null) {
            v5_2 = 0;
        } else {
            v5_2 = Integer.valueOf(p5.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.ivAdd.getId();
        if ((v5_2 == null) || (v5_2.intValue() != v1_2)) {
            int v1_6 = this.a;
            if (v1_6 != 0) {
                v0_0 = v1_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v0_6 = v0_0.slPermission.getId();
            if ((v5_2 != null) && (v5_2.intValue() == v0_6)) {
                android.content.Intent v5_10 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity);
                v5_10.putExtra("source", 4);
                this.startActivity(v5_10);
            }
            return;
        } else {
            String v0_1 = Boolean.FALSE;
            new com.lxj.xpopup.XPopup$Builder(this).M(v0_1).N(v0_1).r(new com.yunke.helper.dialog.AnswerTypeDialog(this, "新建应答方案", "新建默认回复").b0(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity$onClick$1(this))).P();
            return;
        }
    }

    protected void onResume()
    {
        super.onResume();
        this.Q().m();
        this.Q().a("4");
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityWindowNotificationReplyBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…tificationReplyActivity))");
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
