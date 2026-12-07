package com.yunke.home.ui.pasterbank.add.remote;
public final class RemotePasterByGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public String e;
    public int f;
    public final kotlin.c g;

    public RemotePasterByGroupFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_7 = kotlin.d.b(v1, new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel), new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$special$$inlined$viewModels$default$3(v0_7), new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$special$$inlined$viewModels$default$4(0, v0_7), new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$special$$inlined$viewModels$default$5(this, v0_7));
        this.f = 1;
        this.g = kotlin.d.b(v1, new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$adapter$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.remote.RemotePasterAdapter J(com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment p0)
    {
        return p0.M();
    }

    public static final synthetic int K(com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment p0)
    {
        return p0.f;
    }

    public static final synthetic void L(com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment p0, int p1)
    {
        p0.f = p1;
        return;
    }

    private final void O()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentChooseMediaBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_2.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 5)));
        return;
    }

    private final void P()
    {
        androidx.lifecycle.LiveData v0_1 = this.N().g();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$a v3_1 = new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$a;
        v3_1(new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        super.B();
        com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel v0 = this.N();
        int v1_0 = this.e;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v1_0 = 0;
        }
        v0.h(v1_0, this.f);
        return;
    }

    public void C()
    {
        super.C();
        this.f = 1;
        com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel v0_1 = this.N();
        int v1_0 = this.e;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v1_0 = 0;
        }
        v0_1.h(v1_0, this.f);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.pasterbank.add.remote.RemotePasterAdapter v1 = this.M();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChooseMediaBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.pasterbank.add.remote.RemotePasterAdapter M()
    {
        return ((com.yunke.home.ui.pasterbank.add.remote.RemotePasterAdapter) this.g.getValue());
    }

    public final com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel N()
    {
        return ((com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p3)
    {
        int v3_3;
        super.onCreate(p3);
        int v3_2 = this.getArguments();
        if (v3_2 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.getString("group_id");
        }
        if (v3_3 != 0) {
            this.e = v3_3;
            return;
        } else {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.O();
        this.P();
        this.c();
        return;
    }

    public void q()
    {
        super.q();
        this.A().getStateLayoutConfig().b(4, this.getString(com.android.lib.base.R$string.base_error_no_data), "去企业后台添加贴片");
        return;
    }
}
