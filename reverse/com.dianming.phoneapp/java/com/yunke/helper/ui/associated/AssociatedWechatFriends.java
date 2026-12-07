package com.yunke.helper.ui.associated;
public final class AssociatedWechatFriends extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.associated.AssociatedWechatAdapter c;
    private final int d;

    static AssociatedWechatFriends()
    {
        return;
    }

    public AssociatedWechatFriends()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.associated.viewModel.AssociatedViewModel), new com.yunke.helper.ui.associated.AssociatedWechatFriends$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.associated.AssociatedWechatFriends$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.associated.AssociatedWechatFriends$special$$inlined$viewModels$default$3(0, this));
        this.d = 50;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.associated.AssociatedWechatFriends p0)
    {
        com.yunke.helper.ui.associated.AssociatedWechatFriends.V(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.associated.AssociatedWechatFriends p0, android.view.View p1)
    {
        com.yunke.helper.ui.associated.AssociatedWechatFriends.T(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.associated.AssociatedWechatFriends p0, android.view.View p1)
    {
        com.yunke.helper.ui.associated.AssociatedWechatFriends.U(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding M(com.yunke.helper.ui.associated.AssociatedWechatFriends p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.associated.AssociatedWechatAdapter N(com.yunke.helper.ui.associated.AssociatedWechatFriends p0)
    {
        return p0.c;
    }

    public static final synthetic int O(com.yunke.helper.ui.associated.AssociatedWechatFriends p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.associated.viewModel.AssociatedViewModel P(com.yunke.helper.ui.associated.AssociatedWechatFriends p0)
    {
        return p0.S();
    }

    private final void Q()
    {
        this.S().a().observeStatus(this, new com.yunke.helper.ui.associated.AssociatedWechatFriends$bindLiveData$1(this));
        this.S().a().observe(this, new com.yunke.helper.ui.associated.AssociatedWechatFriends$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.associated.AssociatedWechatFriends$bindLiveData$2(this)));
        return;
    }

    private final void R()
    {
        com.yunke.common.net.d.with().c1(new com.yunke.common.net.request.AssociatedBody().setPageNum(1).setPageSize(this.d)).enqueue(new com.yunke.helper.ui.associated.AssociatedWechatFriends$getFriendStart$1(this));
        return;
    }

    private final com.yunke.helper.ui.associated.viewModel.AssociatedViewModel S()
    {
        return ((com.yunke.helper.ui.associated.viewModel.AssociatedViewModel) this.b.getValue());
    }

    private static final void T(com.yunke.helper.ui.associated.AssociatedWechatFriends p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.common.utils.f.c(p0);
        p0.R();
        return;
    }

    private static final void U(com.yunke.helper.ui.associated.AssociatedWechatFriends p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.common.utils.f.c(p0);
        p0.R();
        return;
    }

    private static final void V(com.yunke.helper.ui.associated.AssociatedWechatFriends p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.associated.viewModel.AssociatedViewModel.c(p3.S(), 0, 1, 0);
        return;
    }

    protected void initView()
    {
        com.yunke.view.PTRefresh v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "关联好友");
        com.yunke.view.PTRefresh v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.btn.setOnClickListener(new com.yunke.helper.ui.associated.a(this));
        com.yunke.view.PTRefresh v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.btnStart.setOnClickListener(new com.yunke.helper.ui.associated.b(this));
        com.yunke.view.PTRefresh v0_6 = new com.yunke.helper.ui.associated.AssociatedWechatAdapter();
        this.c = v0_6;
        v0_6.setAnimationEnable(1);
        com.yunke.view.PTRefresh v0_7 = this.c;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_7 = 0;
        }
        v0_7.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.yunke.view.PTRefresh v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        com.yunke.view.PTRefresh v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        com.yunke.view.PTRefresh v0_11 = v0_10.rv;
        int v3_5 = this.c;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v0_11.setAdapter(v3_5);
        com.yunke.view.PTRefresh v0_12 = this.a;
        if (v0_12 != null) {
            v2 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.associated.c(this));
        this.Q();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAssociatedWechatFriendsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…AssociatedWechatFriends))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
