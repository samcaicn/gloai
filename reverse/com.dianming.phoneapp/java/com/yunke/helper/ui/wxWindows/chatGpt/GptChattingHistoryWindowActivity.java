package com.yunke.helper.ui.wxWindows.chatGpt;
public final class GptChattingHistoryWindowActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding a;
    private com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter b;
    private final kotlin.Lazy c;
    private String d;

    static GptChattingHistoryWindowActivity()
    {
        return;
    }

    public GptChattingHistoryWindowActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingHistoryViewModel), new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p0)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.V(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p0, boolean p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.W(p0, p1, p2);
        return;
    }

    public static synthetic void L()
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.R();
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.U(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding N(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter O(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingHistoryViewModel P(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p0)
    {
        return p0.S();
    }

    public static final synthetic String Q(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p0)
    {
        return p0.d;
    }

    private static final void R()
    {
        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.chatting.ChattingUI");
        return;
    }

    private final com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingHistoryViewModel S()
    {
        return ((com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingHistoryViewModel) this.c.getValue());
    }

    private static final void U(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        android.content.Intent v2_3 = new android.content.Intent(p1, com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity);
        v2_3.putExtra("history", 1);
        String v3_1 = p1.b;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        v2_3.putExtra("id", ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) v3_1.getData().get(p4)).getId());
        p1.startActivity(v2_3);
        return;
    }

    private static final void V(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.S().a(p2.d, 1);
        return;
    }

    private static final void W(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p2, boolean p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.script.CoroutineScriptExecutor.a.e(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$initView$3$1(p3, 0), "获取分析内容");
        p2.finish();
        return;
    }

    private final boolean X(android.view.View p6, int p7, int p8)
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

    public final void T()
    {
        this.S().a(this.d, 1);
        this.S().getHistoryLiveData().observeStatus(this, new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$initLivedata$1(this));
        this.S().getHistoryLiveData().observe(this, new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$initLivedata$2(this)));
        return;
    }

    public final void Y()
    {
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$setEmptyView$1(this, 0), 3, 0);
        return;
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p5)
    {
        if ((p5) && (p5.getAction() == 1)) {
            android.os.Handler v0_7 = ((int) p5.getRawX());
            com.yunke.helper.ui.wxWindows.chatGpt.i v1_0 = ((int) p5.getRawY());
            long v2_0 = this.a;
            if (v2_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_0 = 0;
            }
            if (!this.X(v2_0.clData, v0_7, v1_0)) {
                com.yunke.util.LogUtils.a.c("---2222222");
                new android.os.Handler().postDelayed(new com.yunke.helper.ui.wxWindows.chatGpt.i(), 300);
                this.finish();
            } else {
                com.yunke.util.LogUtils.a.c("---11111111");
            }
        }
        return super.dispatchTouchEvent(p5);
    }

    public final void initRv()
    {
        this.b = new com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter();
        com.yunke.helper.ui.wxWindows.chatGpt.h v0_5 = this.a;
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.GptChattingHistoryAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        com.yunke.helper.ui.wxWindows.chatGpt.h v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.yunke.helper.ui.wxWindows.chatGpt.h v0_3 = v0_2.rv;
        int v1_0 = this.b;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        com.yunke.helper.ui.wxWindows.chatGpt.h v0_4 = this.b;
        if (v0_4 != null) {
            v2 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setOnItemClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.h(this));
        return;
    }

    protected void initView()
    {
        com.lihang.ShadowLayout v0_6;
        com.lihang.ShadowLayout v0_0 = this.getIntent();
        com.yunke.helper.ui.wxWindows.chatGpt.g v1_0 = 0;
        if (v0_0 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_0.getStringExtra("wxid");
        }
        if (v0_6 == null) {
            v0_6 = "";
        }
        this.d = v0_6;
        com.lihang.ShadowLayout v0_1 = this.getIntent();
        boolean v2_0 = 0;
        if (v0_1 != null) {
            v2_0 = v0_1.getBooleanExtra("group", 0);
        }
        String v3_1 = this.d;
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$initView$2 v4_1 = new StringBuilder();
        v4_1.append("----当前微信--");
        v4_1.append(v3_1);
        com.yunke.util.LogUtils.a.c(v4_1.toString());
        this.initRv();
        this.T();
        com.lihang.ShadowLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.srl.setOnRefreshListener(new com.yunke.helper.ui.wxWindows.chatGpt.f(this));
        com.lihang.ShadowLayout v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.titleBar.D(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$initView$2(this));
        com.lihang.ShadowLayout v0_8 = this.a;
        if (v0_8 != null) {
            v1_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btn.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.g(this, v2_0));
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.S().a(this.d, 1);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityGptChattingHistoryWindowBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ngHistoryWindowActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
