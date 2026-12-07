package com.yunke.helper.ui.materialHome.aiWork;
public final class AiTiktokVideoCommentActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentHistroyBinding a;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiTiktokVideoCommentHistoryAdapter b;
    private final kotlin.Lazy c;

    static AiTiktokVideoCommentActivity()
    {
        return;
    }

    public AiTiktokVideoCommentActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity.Q(p0);
        return;
    }

    public static final synthetic String K(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity p0, String p1)
    {
        return p0.O(p1);
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentHistroyBinding L(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AiTiktokVideoCommentHistoryAdapter M(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel N(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity p0)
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

    private static final void Q(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.P().n(1, 1);
        return;
    }

    private final void initLiveData()
    {
        this.P().i().observeStatus(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$initLiveData$1(this));
        this.P().i().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$initLiveData$2(this)));
        this.P().p().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiTiktokVideoCommentHistoryAdapter();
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
        this.P().n(1, 1);
        return;
    }

    public final void R()
    {
        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(this)) {
            com.yunke.helper.script.Script.a.A(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$startTask$1.a, "抖音评论互动");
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
        v0_1.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity$initView$1(this));
        com.lihang.ShadowLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.u0(this));
        this.initLiveData();
        this.initRv();
        com.lihang.ShadowLayout v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivStart.r(90, this.getResources().getColor(2131099779), this.getResources().getColor(2131099782));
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
            com.yunke.util.LogUtils.a.c(this.P().b().getValue());
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v7_16 = com.yunke.common.utils.b0.h("key_auto_tiktok_video_comment_setting", "");
            if (!android.text.TextUtils.isEmpty(v7_16)) {
                com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v7_18 = ((com.yunke.repository.model.WechatVideoCommentTaskModel) new com.google.gson.Gson().fromJson(v7_16, com.yunke.repository.model.WechatVideoCommentTaskModel));
                if (v7_18 != null) {
                    if (((v7_18.getReplyPrivateEnabled() != 1) || (v7_18.getReplyPrivateType() == 0)) && ((v7_18.getReplyCommentEnabled() != 1) || (v7_18.getReplyCommentType() == 0))) {
                        this.R();
                    } else {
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
                this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity));
                return;
            }
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.P().c();
        this.P().q(1);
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentHistroyBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…tokVideoCommentActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
