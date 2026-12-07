package com.yunke.home.ui.pasterbank.add.remote;
public final class ShowPasterRemoteListFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment$Companion Companion;
    public java.util.List a;
    public final kotlin.c b;

    static ShowPasterRemoteListFragment()
    {
        com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment.Companion = new com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment$Companion(0);
        return;
    }

    public ShowPasterRemoteListFragment()
    {
        this.a = new java.util.ArrayList();
        this.b = kotlin.d.a(new com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment$adapter$2(this));
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment p0)
    {
        return p0.a;
    }

    private final void C()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getArguments();
        if (v0_0 != null) {
            androidx.recyclerview.widget.RecyclerView v0_4 = androidx.core.os.BundleCompat.getParcelableArrayList(v0_0, "data", com.yunke.home.model.response.PasterLibrary);
            if (v0_4 != null) {
                int v4_1;
                int v4_0 = this.getArguments();
                if (v4_0 == 0) {
                    v4_1 = 0;
                } else {
                    v4_1 = v4_0.getString("group", "");
                }
                if (v4_1 != 0) {
                    ((com.yunke.home.databinding.FragmentShowPasterListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment$a(this));
                    ((com.yunke.home.databinding.FragmentShowPasterListBinding) this.getVb()).titleBar.H(v4_1);
                    com.yunke.home.util.SpaceItemDecoration v1_7 = v0_4.size();
                    int v2_3 = 0;
                    while (v2_3 < v1_7) {
                        int v4_5 = v0_4.get(v2_3);
                        v2_3++;
                        int v4_6 = ((com.yunke.home.model.response.PasterLibrary) v4_5);
                        java.util.List v5_1 = this.a;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_6);
                        v5_1.add(v4_6);
                    }
                    androidx.recyclerview.widget.RecyclerView v0_3 = ((com.yunke.home.databinding.FragmentShowPasterListBinding) this.getVb()).baseListLayout;
                    v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
                    int v2_5 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
                    v0_3.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_5, 5)));
                    v0_3.setAdapter(this.B());
                    return;
                } else {
                    com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
                    return;
                }
            }
        }
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.remote.PasterRemoteListAdapter z(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment p0)
    {
        return p0.B();
    }

    public final com.yunke.home.ui.pasterbank.add.remote.PasterRemoteListAdapter B()
    {
        return ((com.yunke.home.ui.pasterbank.add.remote.PasterRemoteListAdapter) this.b.getValue());
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.C();
        return;
    }
}
