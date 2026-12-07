package com.yunke.home.ui.remotescript.cloud;
public final class ScriptCategoryManageFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$Companion Companion;
    public final kotlin.c d;
    public boolean e;
    public final kotlin.c f;

    static ScriptCategoryManageFragment()
    {
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment.Companion = new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$Companion(0);
        return;
    }

    public ScriptCategoryManageFragment()
    {
        this.d = kotlin.d.a(new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$viewModel$2(this));
        this.f = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$adapter$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel J(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p0)
    {
        return p0.R();
    }

    public static final synthetic void K(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p0)
    {
        p0.U();
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p0)
    {
        p0.W();
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p0, int p1)
    {
        p0.X(p1);
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p0, int p1)
    {
        p0.Y(p1);
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p0, int p1)
    {
        p0.Z(p1);
        return;
    }

    private final void T()
    {
        ((com.yunke.home.databinding.FragmentScriptCategoryManageBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$a(this));
        return;
    }

    private final void V()
    {
        this.R().f().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$b(new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$observeData$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.R().g();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$b v4_1 = new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$b;
        v4_1(new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$observeData$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    private final void Z(int p4)
    {
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$f v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_2 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1).T("删除分类");
        v0_2.U(new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$f(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_2).J();
        return;
    }

    public void C()
    {
        super.C();
        this.R().h();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageAdapter v1 = this.Q();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentScriptCategoryManageBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageAdapter Q()
    {
        return ((com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageAdapter) this.f.getValue());
    }

    public final com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel R()
    {
        return ((com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel) this.d.getValue());
    }

    public final void S()
    {
        ((com.yunke.home.databinding.FragmentScriptCategoryManageBinding) this.getVb()).baseListLayout.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        androidx.recyclerview.widget.RecyclerView v0_3 = ((com.yunke.home.databinding.FragmentScriptCategoryManageBinding) this.getVb()).baseListLayout;
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_3.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 10)));
        return;
    }

    public final void U()
    {
        if (this.e) {
            androidx.fragment.app.FragmentManager v3_1 = this.getParentFragmentManager();
            android.os.Bundle v0_2 = new android.os.Bundle();
            v0_2.putBoolean("category_changed", 1);
            v3_1.setFragmentResult("request_key_script_category_changed", v0_2);
            return;
        } else {
            return;
        }
    }

    public final void W()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.AddGroupDialog v0_1 = new com.yunke.home.ui.dialog.AddGroupDialog(v1_3, "新增分类");
        v0_1.T(new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$c(v0_1, this));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final void X(int p6)
    {
        int v6_5 = ((com.yunke.home.model.response.ScriptCategory) this.Q().getItem(p6));
        if (v6_5 != 0) {
            com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$d v1_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
            String v2_0 = v6_5.getName();
            String v3_1 = new StringBuilder();
            v3_1.append("确定删除「");
            v3_1.append(v2_0);
            v3_1.append("」吗？");
            com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, "删除分类", v3_1.toString());
            v0_1.S(new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$d(this, v6_5));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
            return;
        } else {
            return;
        }
    }

    public final void Y(int p5)
    {
        int v5_5 = ((com.yunke.home.model.response.ScriptCategory) this.Q().getItem(p5));
        if (v5_5 != 0) {
            com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$e v1_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_2, v5_5.getName(), "修改分类名称");
            v0_1.T(new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment$e(this, v5_5));
            new y1.a$a(this.requireContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v0_1).J();
            return;
        } else {
            return;
        }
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
        this.T();
        this.S();
        this.V();
        return;
    }
}
