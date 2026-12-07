package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesCoverActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding a;
    private com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter b;
    private int c;
    private int d;
    private int e;
    private String f;
    private com.chad.library.adapter.base.listener.OnItemClickListener g;
    private com.chad.library.adapter.base.listener.OnLoadMoreListener h;

    static RedEnvelopesCoverActivity()
    {
        return;
    }

    public RedEnvelopesCoverActivity()
    {
        this.c = 1;
        this.d = 15;
        this.e = 1;
        this.f = "";
        this.g = new com.yunke.helper.ui.redenvelopes.e(this);
        this.h = new com.yunke.helper.ui.redenvelopes.f(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.d0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.e0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.f0(p0);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.c0(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding N(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String O(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter P(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0)
    {
        return p0.b;
    }

    public static final synthetic int Q(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0)
    {
        return p0.c;
    }

    public static final synthetic int R(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0)
    {
        return p0.d;
    }

    public static final synthetic int S(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0)
    {
        return p0.e;
    }

    public static final synthetic void T(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0, String p1)
    {
        p0.h0(p1);
        return;
    }

    private final void W()
    {
        com.yunke.common.net.d.witchNewWxz().f0(new com.yunke.common.net.request.redenvelopes.RedEnvelopesCoverListBody().setPageNum(this.c).setPageSize(this.d)).enqueue(new com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity$getData$1(this));
        return;
    }

    private final void Z()
    {
        com.yunke.common.net.d.witchNewWxz().w1().enqueue(new com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity$getRedEnvelopesDefault$1(this));
        return;
    }

    private final void a0()
    {
        String v0_1 = new com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(1);
        String v0_2 = this.b;
        com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemClickListener(this.g);
        String v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        String v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.getLoadMoreModule().setOnLoadMoreListener(this.h);
        String v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.getLoadMoreModule().setEnableLoadMore(1);
        String v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.getLoadMoreModule().setAutoLoadMore(1);
        String v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.rvCover.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this, 3));
        String v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.rvCover.addItemDecoration(new com.yunke.helper.utils.GridDividerItemDecoration(18, 15));
        String v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        String v0_15 = v0_14.rvCover;
        int v1_2 = this.b;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_2 = 0;
        }
        v0_15.setAdapter(v1_2);
        String v0_16 = this.b;
        if (v0_16 != null) {
            v3 = v0_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3.updateSelected(this.f);
        return;
    }

    private final void b0()
    {
        com.yunke.view.PTRefresh v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlCover.setOnRefreshListener(new com.yunke.helper.ui.redenvelopes.g(this));
        return;
    }

    private static final void c0(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.refresh();
        return;
    }

    private static final void d0(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.g0();
        return;
    }

    private static final void e0(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.RedEnvelopesCoverDialog v2_2 = new com.yunke.helper.dialog.RedEnvelopesCoverDialog();
        String v3_2 = new android.os.Bundle();
        int v0_0 = p1.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        v3_2.putSerializable("data", ((java.io.Serializable) v0_0.getData().get(p4)));
        v3_2.putInt("type", p1.e);
        v2_2.setArguments(v3_2);
        v2_2.show(p1.getSupportFragmentManager(), "");
        return;
    }

    private static final void f0(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.W();
        return;
    }

    private final void g0()
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity$selectImg$1 v1_0 = 1;
        com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).isCamera(1).selectionMode(1).enableCrop(1).withAspectRatio(5, 4).rotateEnabled(0).isReturnEmpty(v1_0).isAutomaticTitleRecyclerTop(v1_0).forResult(new com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity$selectImg$1(this));
        return;
    }

    private final void h0(String p11)
    {
        com.yunke.common.utils.f.b();
        String v1_0 = com.yunke.common.i.d().getUserId();
        String v2_1 = com.yunke.common.i.d().getToken();
        retrofit2.Call v11_3 = p11.substring((kotlin.text.StringsKt.lastIndexOf$default(p11, "/", 0, 0, 6, 0) + 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "this as java.lang.String).substring(startIndex)");
        ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).Y(v1_0, v2_1, okhttp3.MultipartBody$Part.Companion.createFormData("file", v11_3, okhttp3.RequestBody.Companion.create(new java.io.File(p11), okhttp3.MediaType.Companion.parse("file/*")))).enqueue(new com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity$uploadImage$1(p11, this));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener X()
    {
        return this.g;
    }

    public final com.chad.library.adapter.base.listener.OnLoadMoreListener Y()
    {
        return this.h;
    }

    protected void initView()
    {
        this.e = this.getIntent().getIntExtra("type", 1);
        try {
            this.f = String.valueOf(this.getIntent().getStringExtra("coverId"));
        } catch (Exception) {
            this.Z();
        }
        android.widget.TextView v0_3 = this.a;
        com.yunke.helper.ui.redenvelopes.h v1_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.a(this, "红包封面");
        this.b0();
        this.a0();
        android.widget.TextView v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvUploadCover.setOnClickListener(new com.yunke.helper.ui.redenvelopes.h(this));
        return;
    }

    protected void refresh()
    {
        com.yunke.view.PTRefresh v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlCover.setRefreshing(1);
        this.c = 1;
        this.W();
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityRedEnvelopesCoverBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…dEnvelopesCoverActivity))");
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
        this.g = p2;
        return;
    }

    public final void setOnLoadMoreListener(com.chad.library.adapter.base.listener.OnLoadMoreListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }
}
