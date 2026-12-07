package com.yunke.helper.ui.materialHome.aiWork;
public final class AiWechatVideoCommentActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentHistroyBinding a;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiWechatVideoCommentHistoryAdapter b;
    private final kotlin.Lazy c;

    static AiWechatVideoCommentActivity()
    {
        return;
    }

    public AiWechatVideoCommentActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity.Q(p0);
        return;
    }

    public static final synthetic String K(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity p0, String p1)
    {
        return p0.O(p1);
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentHistroyBinding L(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AiWechatVideoCommentHistoryAdapter M(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel N(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity p0)
    {
        return p0.P();
    }

    private final String O(String p4)
    {
        try {
            String v0_2 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf(Double.parseDouble(p4))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(format, *args)");
            return v0_2;
        } catch (NumberFormatException) {
            return p4;
        }
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel P()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel) this.c.getValue());
    }

    private static final void Q(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.P().n(1, 0);
        return;
    }

    private final void initLiveData()
    {
        this.P().i().observeStatus(this, new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$initLiveData$1(this));
        this.P().i().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$initLiveData$2(this)));
        this.P().p().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiWechatVideoCommentHistoryAdapter();
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v0_5 = this.a;
        String v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v0_3 = v0_2.rv;
        String v1_0 = this.b;
        if (v1_0 != null) {
            v2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_3.setAdapter(v2);
        this.P().n(1, 0);
        return;
    }

    public final void R()
    {
        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(this)) {
            com.yunke.helper.script.Script.a.A(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$startTask$1.a, "微信视频号互动");
            return;
        } else {
            return;
        }
    }

    protected void initView()
    {
        com.lihang.ShadowLayout v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivStart.setOnClickListener(this);
        com.lihang.ShadowLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity$initView$1(this));
        com.lihang.ShadowLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.q2(this));
        this.initLiveData();
        this.initRv();
        com.lihang.ShadowLayout v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivStart.r(90, this.getResources().getColor(2131099823), this.getResources().getColor(2131099825));
        return;
    }

    public void onClick(android.view.View p7)
    {
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v7_14;
        int v0_0 = 0;
        if (p7 == null) {
            v7_14 = 0;
        } else {
            v7_14 = Integer.valueOf(p7.getId());
        }
        int v1_3 = this.a;
        if (v1_3 != 0) {
            v0_0 = v1_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v0_8 = v0_0.ivStart.getId();
        if ((v7_14 != null) && (v7_14.intValue() == v0_8)) {
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v7_15 = com.yunke.common.utils.b0.h("key_auto_wechat_video_comment_setting", "");
            if (!android.text.TextUtils.isEmpty(v7_15)) {
                com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v7_17 = ((com.yunke.repository.model.WechatVideoCommentTaskModel) new com.google.gson.Gson().fromJson(v7_15, com.yunke.repository.model.WechatVideoCommentTaskModel));
                if (v7_17 != null) {
                    if (((v7_17.getReplyPrivateEnabled() != 1) || (v7_17.getReplyPrivateType() == 0)) && ((v7_17.getReplyCommentEnabled() != 1) || (v7_17.getReplyCommentType() == 0))) {
                        this.R();
                    } else {
                        com.yunke.util.LogUtils.a.c(this.P().b().getValue());
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v7_24 = ((com.yunke.common.net.entity.AiReminderEntity) this.P().d().getValue());
                        if (v7_24 == null) {
                            com.yunke.common.util.a.b(this, "获取AI点数失败，请退出重新获取");
                            return;
                        } else {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) this.P().e().getValue()), Boolean.TRUE)) {
                                if (((double) v7_24.getRechargePointsMust()) < v7_24.getRemainingTimes()) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.P().b().getValue(), Boolean.FALSE)) {
                                        this.R();
                                        return;
                                    } else {
                                        this.P().v(this, 2);
                                        return;
                                    }
                                } else {
                                    this.P().v(this, 3);
                                    return;
                                }
                            } else {
                                if (((double) v7_24.getRechargePointsMust()) < v7_24.getRemainingTimes()) {
                                    if (((double) v7_24.getRechargePoints()) < v7_24.getRemainingTimes()) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.P().b().getValue(), Boolean.FALSE)) {
                                            this.R();
                                            return;
                                        } else {
                                            this.P().v(this, 1);
                                            return;
                                        }
                                    } else {
                                        this.P().v(this, 5);
                                        return;
                                    }
                                } else {
                                    this.P().v(this, 4);
                                    return;
                                }
                            }
                        }
                    }
                }
            } else {
                this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity));
                return;
            }
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.P().c();
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel.r(this.P(), 0, 1, 0);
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentHistroyBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…hatVideoCommentActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
