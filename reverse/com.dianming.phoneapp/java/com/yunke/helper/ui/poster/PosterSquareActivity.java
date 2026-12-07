package com.yunke.helper.ui.poster;
public final class PosterSquareActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityPosterSquareBinding a;
    private com.yunke.helper.ui.poster.adapter.PosterSquareAdapter b;
    private com.yunke.entity.YunkeStatusEntity c;
    private com.chad.library.adapter.base.listener.OnItemClickListener d;

    static PosterSquareActivity()
    {
        return;
    }

    public PosterSquareActivity()
    {
        this.d = new com.yunke.helper.ui.poster.l(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.poster.PosterSquareActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.poster.PosterSquareActivity.V(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.poster.PosterSquareActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.poster.PosterSquareActivity.R(p0, p1, p2, p3);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.poster.PosterSquareActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.poster.PosterSquareActivity.U(p0, p1);
        return;
    }

    public static final synthetic void M(com.yunke.helper.ui.poster.PosterSquareActivity p0, com.yunke.entity.YunkeStatusEntity p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic boolean N(com.yunke.helper.ui.poster.PosterSquareActivity p0)
    {
        return p0.W();
    }

    private final void P()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.poster.adapter.PosterSquareAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        com.yunke.helper.ui.poster.adapter.PosterSquareAdapter v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvPosterSquare.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this, 3));
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rvPosterSquare.addItemDecoration(new com.yunke.helper.ui.poster.PosterSquareActivity$GridSpaceItemDecoration(3, com.yunke.helper.ui.DpUtil.a(this, 15), com.yunke.helper.ui.DpUtil.a(this, 13)));
        androidx.recyclerview.widget.RecyclerView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_9 = v0_8.rvPosterSquare;
        com.yunke.helper.ui.poster.adapter.PosterSquareAdapter v3_3 = this.b;
        if (v3_3 != null) {
            v2 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_9.setAdapter(v2);
        return;
    }

    private final void Q()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.view.TitlebarUI v0_2 = v0_0.titleBar;
        v0_2.d();
        v0_2.a(this, "海报广场");
        v0_2.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        v0_2.setRightColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        v0_2.setLeftIvResId(2131232111);
        v0_2.setRightText("我的设计");
        return;
    }

    private static final void R(com.yunke.helper.ui.poster.PosterSquareActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p0.W()) {
            p0.startActivity(new android.content.Intent(p0, com.yunke.helper.ui.poster.PosterFunctionIntroductionActivity));
            return;
        } else {
            android.content.Intent v1_2 = new android.content.Intent(p0, com.yunke.helper.ui.web.PosterWebActivity);
            String v2_1 = p0.b;
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_1 = 0;
            }
            v1_2.putExtra("kind", String.valueOf(((com.yunke.helper.ui.poster.data.PosterSquareData) v2_1.getData().get(p3)).f()));
            p0.startActivity(v1_2);
            return;
        }
    }

    private final void S()
    {
        com.yunke.common.net.d.witchNewWxz().m2().enqueue(new com.yunke.helper.ui.poster.PosterSquareActivity$selecthPosterAuthority$1(this));
        return;
    }

    private final void T()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        com.yunke.helper.ui.poster.k v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.setTitleClickListener(new com.yunke.helper.ui.poster.PosterSquareActivity$setListener$1(this));
        com.google.android.material.appbar.AppBarLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvMore.setOnClickListener(new com.yunke.helper.ui.poster.j(this));
        com.google.android.material.appbar.AppBarLayout v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.poster.k(this));
        return;
    }

    private static final void U(com.yunke.helper.ui.poster.PosterSquareActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (!p1.W()) {
            p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.poster.PosterFunctionIntroductionActivity));
            return;
        } else {
            p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.web.PosterWebActivity));
            return;
        }
    }

    private static final void V(com.yunke.helper.ui.poster.PosterSquareActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.helper.ui.databinding.ActivityPosterSquareBinding v1 = 0;
        if (Math.abs(p6) != p5.getTotalScrollRange()) {
            com.yunke.login.m1.f(p4, p4.getResources().getColor(2131099737), 1);
            int v5_4 = p4.a;
            if (v5_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_4 = 0;
            }
            v5_4.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131100676));
            int v5_6 = p4.a;
            if (v5_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_6 = 0;
            }
            v5_6.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_8 = p4.a;
            if (v5_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_8 = 0;
            }
            v5_8.clTitle.setBackgroundColor(androidx.core.content.ContextCompat.getColor(p4, 2131100676));
            int v5_10 = p4.a;
            if (v5_10 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_10 = 0;
            }
            v5_10.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            com.yunke.view.TitlebarUI v4_2 = p4.a;
            if (v4_2 != null) {
                v1 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.titleBar.setLeftIvResId(2131231967);
            return;
        } else {
            com.yunke.login.m1.f(p4, p4.getResources().getColor(2131100721), 0);
            int v5_16 = p4.a;
            if (v5_16 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_16 = 0;
            }
            v5_16.clTitle.setBackgroundColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_18 = p4.a;
            if (v5_18 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_18 = 0;
            }
            v5_18.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131099986));
            int v5_20 = p4.a;
            if (v5_20 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_20 = 0;
            }
            v5_20.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_22 = p4.a;
            if (v5_22 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_22 = 0;
            }
            v5_22.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
            com.yunke.view.TitlebarUI v4_4 = p4.a;
            if (v4_4 != null) {
                v1 = v4_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.titleBar.setLeftIvResId(2131232109);
            return;
        }
    }

    private final boolean W()
    {
        boolean v0_0 = this.c;
        if (v0_0) {
            boolean v0_4;
            String v2_4 = 0;
            if (!v0_0) {
                v0_4 = 0;
            } else {
                v0_4 = v0_0.getCode();
            }
            if (!android.text.TextUtils.isEmpty(v0_4)) {
                boolean v0_3 = this.c;
                if (v0_3) {
                    v2_4 = v0_3.getCode();
                }
                return android.text.TextUtils.equals(v2_4, "10000");
            }
        }
        try {
            String v2_2 = com.yunke.common.net.d.witchNewWxz().m2().execute();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "witchNewWxz().ticket.execute()");
        } catch (String v1_1) {
            String v1_2 = v1_1.getMessage();
            String v2_5 = new StringBuilder();
            v2_5.append(" ---海报权限 权限校验=");
            v2_5.append(v1_2);
            com.yunke.util.j.c("wxz", v2_5.toString());
            return 0;
        }
        if ((v2_2.body() == null) || (v2_2.body() == null)) {
            return 0;
        } else {
            String v2_7 = v2_2.body();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_7);
            return android.text.TextUtils.equals(((com.yunke.entity.YunkeStatusEntity) v2_7).getCode(), "10000");
        }
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener O()
    {
        return this.d;
    }

    protected void initView()
    {
        this.Q();
        this.P();
        this.T();
        return;
    }

    protected void refresh()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("朋友圈", 2131232639, 4));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("节日海报", 2131232629, 208));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("公众号", 2131232633, 40));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("二维码美化", 2131232635, 41));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("竖版配图", 2131232638, 20));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("横版海报", 2131232631, 20));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("竖版海报", 2131232637, 166));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("名片", 2131232628, 12));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("营销海报", 2131232632, 13));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("贺卡", 2131232630, 2));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("明信片", 2131232634, 21));
        v0_1.add(new com.yunke.helper.ui.poster.data.PosterSquareData("手机截屏", 2131232636, 25));
        int v1_23 = this.b;
        if (v1_23 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_23 = 0;
        }
        v1_23.setNewInstance(v0_1);
        this.S();
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityPosterSquareBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…is@PosterSquareActivity))");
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
        this.d = p2;
        return;
    }

    protected void setSelfTheme()
    {
        super.setSelfTheme();
        android.view.Window v0 = this.getWindow();
        v0.clearFlags(67108864);
        v0.getDecorView().setSystemUiVisibility(9472);
        v0.addFlags(-2147483648);
        v0.setStatusBarColor(0);
        return;
    }
}
