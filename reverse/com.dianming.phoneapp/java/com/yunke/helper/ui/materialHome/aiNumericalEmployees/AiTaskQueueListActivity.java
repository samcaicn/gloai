package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiTaskQueueListActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityAiTaskQueueListBinding a;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter b;
    private final kotlin.Lazy c;
    private final String d;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener e;

    static AiTaskQueueListActivity()
    {
        return;
    }

    public AiTaskQueueListActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        this.e = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.t0(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity.Y(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity.U(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity p0)
    {
        return p0.b;
    }

    public static final synthetic java.util.List M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity p0, java.util.ArrayList p1, java.util.List p2)
    {
        return p0.P(p1, p2);
    }

    private final java.util.List N()
    {
        java.util.Iterator v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        java.util.Iterator v0_3 = v0_0.getData();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            Object v2_1 = v0_1.next();
            if (((com.yunke.repository.model.GetEnterpriseHostingListModel) v2_1).isSelected()) {
                v1_1.add(v2_1);
            }
        }
        return v1_1;
    }

    private final java.util.List P(java.util.ArrayList p9, java.util.List p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Set v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p9, 10));
        int v2_9 = p9.iterator();
        while (v2_9.hasNext()) {
            v1_2.add(((com.yunke.repository.model.GetEnterpriseHostingListModel) v2_9.next()).getId());
        }
        java.util.Set v1_0 = kotlin.collections.CollectionsKt.toSet(v1_2);
        java.util.List v9_1 = p9.iterator();
        do {
            Object v3_1 = 0;
            if (!v9_1.hasNext()) {
                java.util.List v9_2 = p10.iterator();
                while (v9_2.hasNext()) {
                    boolean v10_4 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v9_2.next());
                    if (!v1_0.contains(v10_4.getId())) {
                        v10_4.setSelected(0);
                        v0_1.add(v10_4);
                    }
                }
                java.util.List v9_4 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.k(v0_1);
                if ((v9_4 != null) && (!v9_4.isEmpty())) {
                    return kotlin.collections.CollectionsKt.toMutableList(v9_4);
                } else {
                    return 0;
                }
            } else {
                int v2_6 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v9_1.next());
                java.util.Iterator v4 = p10.iterator();
                while (v4.hasNext()) {
                    Object v5_1 = v4.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v5_1).getId(), v2_6.getId())) {
                        v3_1 = v5_1;
                        break;
                    }
                }
                Object v3_2 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v3_1);
            }
        } while(v3_2 == null);
        v3_2.setSelected(1);
        v0_1.add(v3_2);
    }

    private final void Q()
    {
        if (!this.V()) {
            this.R().f();
            return;
        } else {
            return;
        }
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel R()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel) this.c.getValue());
    }

    private final void S()
    {
        if (!this.W()) {
            this.R().g();
            return;
        } else {
            return;
        }
    }

    private final void T()
    {
        if (!this.X()) {
            this.R().h();
            return;
        } else {
            return;
        }
    }

    private static final void U(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.demon.corektx.ActivityResultApiKt.finishResult(p1, new kotlin.Pair[] {kotlin.TuplesKt.to("data", com.yunke.util.GsonUtils.a.d(p1.N()))}));
        return;
    }

    private final boolean V()
    {
        return (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_auto_tiktok_video_comment_setting", "")) ^ 1);
    }

    private final boolean W()
    {
        return (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_auto_wechat_video_comment_setting", "")) ^ 1);
    }

    private final boolean X()
    {
        return (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_auto_xhs_video_comment_setting", "")) ^ 1);
    }

    private static final void Y(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity p6, com.chad.library.adapter.base.BaseQuickAdapter p7, android.view.View p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v4 = 0;
        if (p8.getId() == 2131365296) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_13 = p6.b;
            if (v7_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_13 = 0;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v7_13.getData().get(p9)).getTaskType(), "186")) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_37 = p6.b;
                if (v7_37 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v7_37 = 0;
                }
                if ((!((com.yunke.repository.model.GetEnterpriseHostingListModel) v7_37.getData().get(p9)).isSelected()) && (!p6.W())) {
                    com.yunke.common.util.a.b(p6, "请先完成设置");
                    return;
                }
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_44 = p6.b;
            if (v7_44 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_44 = 0;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v7_44.getData().get(p9)).getTaskType(), "187")) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_50 = p6.b;
                if (v7_50 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v7_50 = 0;
                }
                if ((!((com.yunke.repository.model.GetEnterpriseHostingListModel) v7_50.getData().get(p9)).isSelected()) && (!p6.V())) {
                    com.yunke.common.util.a.b(p6, "请先完成设置");
                    return;
                }
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_57 = p6.b;
            if (v7_57 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_57 = 0;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v7_57.getData().get(p9)).getTaskType(), "188")) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_63 = p6.b;
                if (v7_63 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v7_63 = 0;
                }
                if ((!((com.yunke.repository.model.GetEnterpriseHostingListModel) v7_63.getData().get(p9)).isSelected()) && (!p6.X())) {
                    com.yunke.common.util.a.b(p6, "请先完成设置");
                    return;
                }
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_2 = p6.b;
            if (v7_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_2 = 0;
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_5 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v7_2.getData().get(p9));
            int v0_1 = p6.b;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            v7_5.setSelected((((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_1.getData().get(p9)).isSelected() ^ 1));
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_6 = p6.b;
            if (v7_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_6 = 0;
            }
            v7_6.notifyItemChanged(p9);
        }
        if (p8.getId() == 2131364642) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_8 = p6.b;
            if (v7_8 != null) {
                v4 = v7_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v7_12 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v4.getData().get(p9)).getTaskType();
            Class v8_2 = v7_12.hashCode();
            switch (v8_2) {
                case 48626:
                    if (v7_12.equals("101")) {
                        p6.startActivity(new android.content.Intent(p6, com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationTwoActivity));
                    }
                case 48627:
                    if (v7_12.equals("102")) {
                        p6.startActivity(new android.content.Intent(p6, com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity));
                        return;
                    }
                case 48628:
                    if (v7_12.equals("103")) {
                        p6.startActivity(new android.content.Intent(p6, com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity));
                        return;
                    }
                default:
                    switch (v8_2) {
                        case 48879:
                            if (v7_12.equals("186")) {
                                p6.startActivity(new android.content.Intent(p6, com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity));
                                return;
                            }
                        case 48880:
                            if (v7_12.equals("187")) {
                                p6.startActivity(new android.content.Intent(p6, com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity));
                                return;
                            }
                        case 48881:
                            if (v7_12.equals("188")) {
                                p6.startActivity(new android.content.Intent(p6, com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentSettingActivity));
                                return;
                            }
                        default:
                    }
            }
        }
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener O()
    {
        return this.e;
    }

    public final void initLiveData()
    {
        androidx.lifecycle.MutableLiveData v0_4;
        androidx.lifecycle.MutableLiveData v0_0 = this.getIntent();
        if (v0_0 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_0.getStringExtra("data");
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$sam$androidx_lifecycle_Observer$0 v1_4 = new kotlin.jvm.internal.Ref$ObjectRef();
        v1_4.element = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            ((java.util.ArrayList) v1_4.element).addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_4, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$initLiveData$type$1().getType())));
        }
        this.R().d(this.d);
        this.R().c().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$initLiveData$1(v1_4, this)));
        return;
    }

    public final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter();
        int[] v0_5 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        int[] v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        int v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        int v3_5 = this.a;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        int[] v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        int[] v0_6 = v0_4.rv;
        int v3_7 = this.b;
        if (v3_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_7 = 0;
        }
        v0_6.setAdapter(v3_7);
        int v5 = this.b;
        if (v5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5 = 0;
        }
        int[] v0_8 = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.QueueDragCallback(v5));
        int v3_10 = this.a;
        if (v3_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_10 = 0;
        }
        v0_8.attachToRecyclerView(v3_10.rv);
        int[] v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_9 = 0;
        }
        v0_9.setOnItemChildClickListener(this.e);
        int[] v0_10 = this.b;
        if (v0_10 != null) {
            v2 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.addChildClickViewIds(new int[] {2131365296, 2131364642}));
        return;
    }

    protected void initView()
    {
        this.initRv();
        this.initLiveData();
        com.hjq.bar.TitleBar v0_2 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$initView$2 v1_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvBtn.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.u0(this));
        com.hjq.bar.TitleBar v0_0 = this.a;
        if (v0_0 != null) {
            v1_0 = v0_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity$initView$2(this));
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.S();
        this.Q();
        this.T();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAiTaskQueueListBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…AiTaskQueueListActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }
}
