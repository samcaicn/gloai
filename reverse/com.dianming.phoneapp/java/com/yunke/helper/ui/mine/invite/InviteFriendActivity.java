package com.yunke.helper.ui.mine.invite;
public final class InviteFriendActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityInviteFriendBinding a;
    private com.yunke.helper.ui.mine.adapter.InviteBoundAdapter b;
    private final kotlin.Lazy c;

    static InviteFriendActivity()
    {
        return;
    }

    public InviteFriendActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel), new com.yunke.helper.ui.mine.invite.InviteFriendActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.mine.invite.InviteFriendActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.mine.invite.InviteFriendActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.mine.invite.InviteFriendActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.mine.invite.InviteFriendActivity.O(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.mine.adapter.InviteBoundAdapter K(com.yunke.helper.ui.mine.invite.InviteFriendActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel L(com.yunke.helper.ui.mine.invite.InviteFriendActivity p0)
    {
        return p0.M();
    }

    private final com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel M()
    {
        return ((com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel) this.c.getValue());
    }

    private final void N()
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.mine.invite.d v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.setBackground(android.graphics.Color.parseColor("#00000000"));
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.a(this, "");
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titleBar.setRightIvResId(2131231930);
        android.widget.ImageView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.titleBar.setTitleClickListener(new com.yunke.helper.ui.mine.invite.InviteFriendActivity$initTitle$1(this));
        android.widget.ImageView v0_7 = this.a;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivBtn.setOnClickListener(new com.yunke.helper.ui.mine.invite.d(this));
        return;
    }

    private static final void O(com.yunke.helper.ui.mine.invite.InviteFriendActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.P();
        return;
    }

    private final void initLiveData()
    {
        this.M().b(1);
        this.M().a().observe(this, new com.yunke.helper.ui.mine.invite.InviteFriendActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.mine.invite.InviteFriendActivity$initLiveData$1(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.mine.adapter.InviteBoundAdapter();
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        String v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.rv;
        String v1_0 = this.b;
        if (v1_0 != null) {
            v2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_3.setAdapter(v2);
        return;
    }

    public final void P()
    {
        com.lxj.xpopup.core.BasePopupView v0_3 = new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE);
        com.yunke.helper.ui.mine.invite.InviteFriendActivity$showDialog$1 v2_1 = ((String) this.M().e().getValue());
        String v3 = "";
        if (v2_1 == null) {
            v2_1 = "";
        }
        String v4_3 = ((String) this.M().d().getValue());
        if (v4_3 != null) {
            v3 = v4_3;
        }
        v0_3.r(new com.yunke.helper.dialog.InviteFriendsShareDialog(this, v2_1, v3).k0(new com.yunke.helper.ui.mine.invite.InviteFriendActivity$showDialog$1(this))).P();
        return;
    }

    protected void initView()
    {
        this.N();
        this.initRv();
        this.initLiveData();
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityInviteFriendBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…is@InviteFriendActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
