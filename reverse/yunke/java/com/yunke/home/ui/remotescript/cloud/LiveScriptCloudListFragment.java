package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudListFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$Companion Companion;
    public final kotlin.c d;
    public final kotlin.c e;
    public final kotlin.c f;
    public String g;
    public final androidx.activity.result.ActivityResultLauncher h;
    public final androidx.activity.result.ActivityResultLauncher i;

    static LiveScriptCloudListFragment()
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.Companion = new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$Companion(0);
        return;
    }

    public LiveScriptCloudListFragment()
    {
        this.d = kotlin.d.a(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$viewModel$2(this));
        androidx.activity.result.ActivityResultLauncher v0_10 = kotlin.LazyThreadSafetyMode.NONE;
        this.e = kotlin.d.b(v0_10, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$categoryAdapter$2(this));
        this.f = kotlin.d.b(v0_10, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$scriptAdapter$2(this));
        androidx.activity.result.ActivityResultLauncher v0_5 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$GetContent(), new com.yunke.home.ui.remotescript.cloud.a(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "registerForActivityResult(...)");
        this.h = v0_5;
        androidx.activity.result.ActivityResultLauncher v0_8 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.remotescript.cloud.b(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "registerForActivityResult(...)");
        this.i = v0_8;
        return;
    }

    public static synthetic void J(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.k0(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.f0(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.b0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0, android.net.Uri p1)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.d0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.i0(p0, p1, p2);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.h0(p0, p1, p2);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.g0(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.remotescript.ScriptCategoryPickAdapter Q(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0)
    {
        return p0.W();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher R(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0)
    {
        return p0.i;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher S(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel T(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0)
    {
        return p0.Y();
    }

    public static final synthetic void U(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0, String p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void V(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p0)
    {
        p0.l0();
        return;
    }

    private final void a0()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$a(this));
        return;
    }

    public static final void b0(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p8, androidx.activity.result.ActivityResult p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        if (p9.getResultCode() == -1) {
            String v0_2 = ((Integer) p8.Y().q().getValue());
            if (v0_2 != null) {
                String v1_1;
                String v0_3 = v0_2.intValue();
                String v1_0 = p9.getData();
                boolean v2 = 0;
                if (v1_0 == null) {
                    v1_1 = 0;
                } else {
                    v1_1 = v1_0.getStringExtra("script_title");
                }
                int v3_1 = "";
                if (v1_1 == null) {
                    v1_1 = "";
                }
                long v4_1;
                long v4_0 = p9.getData();
                if (v4_0 == 0) {
                    v4_1 = 0;
                } else {
                    v4_1 = v4_0.getStringExtra("script_content");
                }
                if (v4_1 != 0) {
                    v3_1 = v4_1;
                }
                com.android.lib.base.utils.l v9_1 = p9.getData();
                if (v9_1 != null) {
                    com.android.lib.base.utils.l v9_2 = Long.valueOf(v9_1.getLongExtra("goods_id", -1));
                    if (v9_2.longValue() > 0) {
                        v2 = v9_2;
                    }
                }
                if (!kotlin.text.StringsKt__StringsKt.W(v1_1)) {
                    p8.Y().t(v0_3, v1_1, v3_1, v2);
                    return;
                } else {
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v8_2 = p8.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v8_2, "请输入剧本标题");
                    return;
                }
            }
        }
        return;
    }

    private final void c0()
    {
        this.Y().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$b(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$observeData$1(this)));
        this.Y().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$b(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$observeData$2(this)));
        this.Y().q().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$b(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$observeData$3(this)));
        this.Y().o().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$b(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$observeData$4(this)));
        androidx.lifecycle.LiveData v0_9 = this.Y().n();
        androidx.lifecycle.LifecycleOwner v1_3 = this.getViewLifecycleOwner();
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$b v4_1 = new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$b;
        v4_1(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$observeData$5(this));
        v0_9.observe(v1_3, v4_1);
        return;
    }

    public static final void d0(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p5, android.net.Uri p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        if (p6 != null) {
            Throwable v0_8 = ((Integer) p5.Y().q().getValue());
            if (v0_8 != null) {
                try {
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$pickTxtLauncher$1$1 v6_1 = p5.requireContext().getContentResolver().openInputStream(p6);
                    Throwable v2_2 = 0;
                } catch (com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$pickTxtLauncher$1$1 v6_7) {
                    android.content.Context v5_1 = p5.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "requireContext(...)");
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$pickTxtLauncher$1$1 v6_8 = v6_7.getMessage();
                    if (v6_8 == null) {
                        v6_8 = "读取文件失败";
                    }
                    com.android.lib.base.utils.l.a.d(v5_1, v6_8);
                    return;
                }
                if (v6_1 != null) {
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$pickTxtLauncher$1$1 v6_3 = new java.io.BufferedReader(new java.io.InputStreamReader(v6_1, kotlin.text.c.b), 8192);
                    try {
                        String v3_2 = kotlin.io.k.e(v6_3);
                    } catch (Throwable v0_1) {
                        try {
                            throw v0_1;
                        } catch (Throwable v2_3) {
                            kotlin.io.b.a(v6_3, v0_1);
                            throw v2_3;
                        }
                    }
                    kotlin.io.b.a(v6_3, 0);
                    v2_2 = v3_2;
                }
                if (v2_2 != null) {
                    if (!kotlin.text.StringsKt__StringsKt.W(v2_2)) {
                        p5.g = v2_2;
                        p5.n0(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$pickTxtLauncher$1$1(p5, v0_8, v2_2));
                        return;
                    } else {
                    }
                }
                Throwable v0_4 = p5.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_4, "文件内容为空");
                return;
            } else {
                android.content.Context v5_2 = p5.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v5_2, "请先选择分类");
                return;
            }
        } else {
            return;
        }
    }

    public static final void f0(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1, String p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bundle");
        if (p3.getBoolean("script_saved", 0)) {
            int v2_4 = ((Integer) p1.Y().q().getValue());
            if (v2_4 != 0) {
                p1.Y().v(v2_4.intValue());
            }
        }
        return;
    }

    public static final void g0(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1, String p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bundle");
        if (p3.getBoolean("script_deleted", 0)) {
            int v2_4 = ((Integer) p1.Y().q().getValue());
            if (v2_4 != 0) {
                p1.Y().v(v2_4.intValue());
            }
        }
        return;
    }

    public static final void h0(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1, String p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bundle");
        if (p3.getBoolean("category_changed", 0)) {
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.s(p1.Y(), 0, 1, 0);
        }
        return;
    }

    public static final void i0(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1, String p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        int v2_2 = ((Integer) p1.Y().q().getValue());
        if (v2_2 != 0) {
            p1.Y().v(v2_2.intValue());
        }
        return;
    }

    public static final void k0(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1, String p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bundle");
        com.yunke.home.model.response.ScriptLibrary v2_4 = ((com.yunke.home.model.response.ScriptLibrary) p3.getParcelable("script"));
        if (v2_4 != null) {
            p1.m0(v2_4);
            return;
        } else {
            return;
        }
    }

    public void C()
    {
        super.C();
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.s(this.Y(), 0, 1, 0);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter v1 = this.X();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.remotescript.ScriptCategoryPickAdapter W()
    {
        return ((com.yunke.home.ui.remotescript.ScriptCategoryPickAdapter) this.e.getValue());
    }

    public final com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter X()
    {
        return ((com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter) this.f.getValue());
    }

    public final com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel Y()
    {
        return ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel) this.d.getValue());
    }

    public final void Z()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).rvCategories.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).rvCategories.setAdapter(this.W());
        String v0_6 = ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).rvCategories;
        long v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_6.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 1)));
        ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).baseListLayout.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).baseListLayout.setAdapter(this.X());
        String v0_17 = ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).baseListLayout;
        long v2_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
        v0_17.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_3, 10), 0));
        com.lihang.ShadowLayout v1_9 = ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.getVb()).btnAddScript;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "btnAddScript");
        x.c.n(v1_9, 0, new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$initLists$1(this), 1, 0);
        return;
    }

    public final void e0()
    {
        this.requireActivity().getSupportFragmentManager().setFragmentResultListener("request_key_script_category_changed", this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.c(this));
        this.requireActivity().getSupportFragmentManager().setFragmentResultListener("request_key_cloud_script_saved", this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.d(this));
        this.requireActivity().getSupportFragmentManager().setFragmentResultListener("request_key_cloud_script_library_saved", this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.e(this));
        this.requireActivity().getSupportFragmentManager().setFragmentResultListener("request_key_cloud_script_library_deleted", this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.f(this));
        return;
    }

    public final void j0()
    {
        this.getChildFragmentManager().setFragmentResultListener("script_library_option_request_delete", this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.g(this));
        return;
    }

    public final void l0()
    {
        com.yunke.home.ui.dialog.ChooseThreeItemDialog v0_5 = ((Integer) this.Y().q().getValue());
        if (v0_5 != null) {
            android.content.Context v3 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "requireContext(...)");
            com.lxj.xpopup.core.BasePopupView v8_2 = Boolean.TRUE;
            new y1.a$a(this.requireContext()).i(v8_2).j(v8_2).n(1).d(new com.yunke.home.ui.dialog.ChooseThreeItemDialog(v3, "新增剧本", "AI生成", "手动输入", "本地TXT导入").X(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$c(this, v0_5))).J();
            return;
        } else {
            com.lxj.xpopup.core.BasePopupView v8_6 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v8_6, "请先新建并选择分类");
            return;
        }
    }

    public final void m0(com.yunke.home.model.response.ScriptLibrary p6)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$d v0_0 = p6.getTitle();
        if (kotlin.text.StringsKt__StringsKt.W(v0_0)) {
            v0_0 = "未命名剧本";
        }
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
        String v3_1 = new StringBuilder();
        v3_1.append("确定删除「");
        v3_1.append(v0_0);
        v3_1.append("」吗？");
        com.yunke.home.ui.dialog.DelDialog v1_0 = new com.yunke.home.ui.dialog.DelDialog(v2, "删除剧本", v3_1.toString());
        v1_0.S(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$d(this, p6));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
        return;
    }

    public final void n0(j4.l p4)
    {
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$e v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).k(0).n(1).d(new com.yunke.home.ui.dialog.ScriptTitleDialog(v1_0).T(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment$e(p4, this))).J();
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.c();
        return;
    }

    public void onViewPrepared(android.view.View p1, android.os.Bundle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        this.a0();
        this.Z();
        this.e0();
        this.j0();
        this.c0();
        return;
    }
}
