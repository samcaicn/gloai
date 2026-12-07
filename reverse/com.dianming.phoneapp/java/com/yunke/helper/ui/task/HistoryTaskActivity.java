package com.yunke.helper.ui.task;
public final class HistoryTaskActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding a;
    private com.yunke.helper.ui.home.adapter.TaskAdapter b;
    private final kotlin.Lazy c;
    private com.chad.library.adapter.base.listener.OnItemClickListener d;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener e;

    static HistoryTaskActivity()
    {
        return;
    }

    public HistoryTaskActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel), new com.yunke.helper.ui.task.HistoryTaskActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.task.HistoryTaskActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.task.HistoryTaskActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.task.a(this);
        this.e = new com.yunke.helper.ui.task.b(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.task.HistoryTaskActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.task.HistoryTaskActivity.W(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.task.HistoryTaskActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.task.HistoryTaskActivity.V(p0, p1, p2, p3);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.task.HistoryTaskActivity p0)
    {
        com.yunke.helper.ui.task.HistoryTaskActivity.T(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding M(com.yunke.helper.ui.task.HistoryTaskActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.home.adapter.TaskAdapter N(com.yunke.helper.ui.task.HistoryTaskActivity p0)
    {
        return p0.b;
    }

    private final void O()
    {
        return;
    }

    private final void P()
    {
        this.R().c().observeStatus(this, new com.yunke.helper.ui.task.HistoryTaskActivity$bindLiveData$1(this));
        this.R().c().observe(this, new com.yunke.helper.ui.task.HistoryTaskActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.task.HistoryTaskActivity$bindLiveData$2(this)));
        return;
    }

    private final void Q(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            if ((!kotlin.text.StringsKt.startsWith$default(p6, "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(p6, "https://", 0, 2, 0))) {
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("http://");
                v1_2.append(p6);
                p6 = v1_2.toString();
            }
            com.yunke.common.module.web.WebActivity.N(this, p6);
            return;
        } else {
            return;
        }
    }

    private final void S()
    {
        com.yunke.view.PTRefresh v0_1 = new com.yunke.helper.ui.home.adapter.TaskAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(1);
        com.yunke.view.PTRefresh v0_2 = this.b;
        com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.addChildClickViewIds(new int[] {2131365984, 2131362468, 2131363820}));
        com.yunke.view.PTRefresh v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.e);
        com.yunke.view.PTRefresh v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setOnItemClickListener(this.d);
        com.yunke.view.PTRefresh v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.yunke.view.PTRefresh v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rvTaskHistory.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.view.PTRefresh v0_9 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.yunke.helper.ui.task.c v1_2 = androidx.core.content.ContextCompat.getDrawable(this, 2131232647);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_9.setDrawable(v1_2);
        com.yunke.helper.ui.task.c v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.rvTaskHistory.addItemDecoration(v0_9);
        com.yunke.view.PTRefresh v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        com.yunke.view.PTRefresh v0_11 = v0_10.rvTaskHistory;
        com.yunke.helper.ui.task.c v1_5 = this.b;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        v0_11.setAdapter(v1_5);
        com.yunke.view.PTRefresh v0_12 = this.a;
        if (v0_12 != null) {
            v3 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.srlTaskHistory.setOnRefreshListener(new com.yunke.helper.ui.task.c(this));
        return;
    }

    private static final void T(com.yunke.helper.ui.task.HistoryTaskActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel.e(p3.R(), 0, 1, 0);
        return;
    }

    private final void U()
    {
        android.widget.TextView v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.a(this, "历史任务");
        if (com.yunke.helper.j.c().h()) {
            android.widget.TextView v0_3 = this.a;
            if (v0_3 != null) {
                v1_0 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.tvTips.setVisibility(0);
            return;
        } else {
            android.widget.TextView v0_5 = this.a;
            if (v0_5 != null) {
                v1_0 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.tvTips.setVisibility(8);
            return;
        }
    }

    private static final void V(com.yunke.helper.ui.task.HistoryTaskActivity p7, com.chad.library.adapter.base.BaseQuickAdapter p8, android.view.View p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "v");
        String v8_1 = p7.b;
        if (v8_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v8_1 = 0;
        }
        String v8_4 = ((com.yunke.helper.entity.TaskMultiEntity) v8_1.getData().get(p10));
        android.content.Intent v9_1 = p9.getId();
        if (v9_1 == 2131362468) {
            int v7_2 = v8_4.getTaskEntity().getLinkUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "item.taskEntity.linkUrl");
            p7.Q(v7_2);
            return;
        } else {
            if (v9_1 == 2131363820) {
                com.yunke.material.tools.photo.a.i(p7, v8_4.getTaskEntity().getVideoUrl());
                return;
            } else {
                if (v9_1 == 2131365984) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_4.getTaskEntity().getTaskType(), "11")) {
                        com.hjq.permissions.g0.a0(p7).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.task.HistoryTaskActivity$onItemChildListener$1$1$2(p7, v8_4));
                        return;
                    } else {
                        android.content.Intent v9_10 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_10);
                        if (v9_10.j()) {
                            com.yunke.common.net.entity.TaskEntity v3 = v8_4.getTaskEntity();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "it.taskEntity");
                            com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, p7, v3, 0, 4, 0);
                            return;
                        } else {
                            android.content.Intent v9_13 = new android.content.Intent(p7, com.yunke.rpa.capture.ScreenCaptureRequestActivity);
                            com.demon.core.DeMonActivityResult v10_7 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p7);
                            if (v10_7 != null) {
                                v10_7.c(v9_13, 0, new com.yunke.helper.ui.task.HistoryTaskActivity$onItemChildListener$lambda$4$lambda$3$$inlined$forActivityResult$default$1(p7, v8_4));
                                return;
                            }
                        }
                    }
                }
                return;
            }
        }
    }

    private static final void W(com.yunke.helper.ui.task.HistoryTaskActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        if (com.yunke.helper.j.c().h()) {
            android.content.Intent v2_2 = new android.content.Intent();
            v2_2.setClass(p1, com.yunke.helper.ui.task.TaskDetailsActivity);
            String v3_2 = p1.b;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_2 = 0;
            }
            v2_2.putExtra("task_key", ((com.yunke.helper.entity.TaskMultiEntity) v3_2.getData().get(p4)).getTaskEntity().getTaskKey());
            p1.startActivity(v2_2);
        }
        return;
    }

    public final com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel R()
    {
        return ((com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel) this.c.getValue());
    }

    public final void initView()
    {
        this.U();
        this.S();
        return;
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = com.yunke.helper.ui.databinding.ActivityTaskHistoryBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(LayoutInflater.f…his@HistoryTaskActivity))");
        this.a = v2_1;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        this.setContentView(v2_1.getRoot());
        this.initView();
        this.P();
        this.O();
        return;
    }
}
