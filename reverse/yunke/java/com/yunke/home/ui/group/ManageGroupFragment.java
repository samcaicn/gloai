package com.yunke.home.ui.group;
public abstract class ManageGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public androidx.activity.result.ActivityResultLauncher d;
    public boolean e;
    public final kotlin.c f;

    public ManageGroupFragment()
    {
        this.f = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.group.ManageGroupFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.group.ManageGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.group.ManageGroupFragment.V(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.group.ManageGroupFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.group.ManageGroupFragment.S(p0, p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.group.ManageGroupFragment p0, int p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.group.ManageGroupFragment p0, int p1)
    {
        p0.Q(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.group.ManageGroupAdapter N(com.yunke.home.ui.group.ManageGroupFragment p0)
    {
        return p0.R();
    }

    public static final synthetic void O(com.yunke.home.ui.group.ManageGroupFragment p0, int p1)
    {
        p0.X(p1);
        return;
    }

    private final void P(int p7)
    {
        int v7_5 = ((com.yunke.home.model.vo.GroupVO) this.R().getItem(p7));
        if (v7_5 != 0) {
            com.yunke.home.ui.group.ManageGroupFragment$a v1_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_2, v7_5.getName(), 0, 4, 0);
            v0_1.T(new com.yunke.home.ui.group.ManageGroupFragment$a(this, v7_5));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
            return;
        } else {
            return;
        }
    }

    private final void Q(int p6)
    {
        com.yunke.home.ui.group.ManageGroupFragment$b v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.del_lib_name_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.del_lib_video_name_msg);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.group.ManageGroupFragment$b(this, p6));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public static final void S(com.yunke.home.ui.group.ManageGroupFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            String v3_4 = p3.getData();
            if (v3_4 != null) {
                String v3_2 = ((com.yunke.home.model.vo.GroupVO) v3_4.getParcelableExtra("result"));
                if (v3_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                    p2.T().b(v3_2.getName());
                }
            }
        }
        return;
    }

    private final void U()
    {
        ((com.yunke.home.databinding.FragmentManageGroupBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.group.ManageGroupFragment$d(this));
        android.widget.TextView v0_1 = ((com.yunke.home.databinding.FragmentManageGroupBinding) this.getVb()).baseListLayout;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v2_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
        v0_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_1, 10)));
        ((com.yunke.home.databinding.FragmentManageGroupBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.group.d(this));
        return;
    }

    public static final void V(com.yunke.home.ui.group.ManageGroupFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.W();
        return;
    }

    private final void X(int p4)
    {
        com.yunke.home.ui.group.ManageGroupFragment$e v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_0);
        v0_1.U(new com.yunke.home.ui.group.ManageGroupFragment$e(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void Y()
    {
        this.T().e().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.group.ManageGroupFragment$c(new com.yunke.home.ui.group.ManageGroupFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.T().d();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.group.ManageGroupFragment$c v4_1 = new com.yunke.home.ui.group.ManageGroupFragment$c;
        v4_1(new com.yunke.home.ui.group.ManageGroupFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public void C()
    {
        super.C();
        this.T().f();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.group.ManageGroupAdapter v1 = this.R();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentManageGroupBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.group.ManageGroupAdapter R()
    {
        return ((com.yunke.home.ui.group.ManageGroupAdapter) this.f.getValue());
    }

    public abstract com.yunke.home.ui.group.ManageGroupViewModel T();

    public final void W()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.AddGroupDialog v0_1 = new com.yunke.home.ui.dialog.AddGroupDialog(v1_3, "添加分组");
        v0_1.T(new com.yunke.home.ui.group.ManageGroupFragment$showAddGroupDialog$1(this, v0_1));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        androidx.activity.result.ActivityResultLauncher v2_2;
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        androidx.activity.result.ActivityResultLauncher v2_1 = this.getArguments();
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getBoolean("toAddGroup");
        }
        this.e = v2_2;
        androidx.activity.result.ActivityResultLauncher v2_6 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.group.c(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "registerForActivityResult(...)");
        this.d = v2_6;
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.c();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.U();
        this.Y();
        if (this.e) {
            this.e = 0;
            this.W();
        }
        return;
    }
}
