package com.yunke.helper.ui.inputAdd.frag;
public final class InputNotAddedFragment extends com.yunke.helper.ui.base.BaseFragment implements com.yunke.helper.ui.inputAdd.InputAddMainActivity$OnClickActivityListener {
    public static final int g = 8;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.inputAdd.InputAddedAdapter c;
    private com.yunke.helper.ui.databinding.FragmentInputAddedBinding d;
    private com.lxj.xpopup.impl.LoadingPopupView e;
    private com.chad.library.adapter.base.listener.OnItemClickListener f;

    static InputNotAddedFragment()
    {
        return;
    }

    public InputNotAddedFragment()
    {
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel), new com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment$special$$inlined$activityViewModels$default$2(this));
        this.f = new com.yunke.helper.ui.inputAdd.frag.c(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment.w(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.inputAdd.InputAddedAdapter n(com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel o(com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment p0)
    {
        return p0.u();
    }

    private final void p()
    {
        this.u().e().observe(this, new com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment$bindLiveData$1(this)));
        return;
    }

    private final java.util.ArrayList q()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_1 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        java.util.Iterator v1_2 = v1_1.getData();
        if (!v1_2.isEmpty()) {
            java.util.Iterator v1_0 = v1_2.iterator();
            while (v1_0.hasNext()) {
                v0_1.add(((com.yunke.repository.db.table.InputAddPersonModel) v1_0.next()).getFriendKey());
            }
        }
        return v0_1;
    }

    private final java.util.ArrayList r()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_1 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        java.util.Iterator v1_2 = v1_1.getData();
        if (!v1_2.isEmpty()) {
            java.util.Iterator v1_0 = v1_2.iterator();
            while (v1_0.hasNext()) {
                String v2_2 = ((com.yunke.repository.db.table.InputAddPersonModel) v1_0.next());
                if (v2_2.getSelect()) {
                    v0_1.add(v2_2.getFriendKey());
                    v1_0.remove();
                }
            }
        }
        return v0_1;
    }

    private final java.util.ArrayList t()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_1 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        java.util.Iterator v1_2 = v1_1.getData();
        if (!v1_2.isEmpty()) {
            java.util.Iterator v1_0 = v1_2.iterator();
            while (v1_0.hasNext()) {
                String v2_2 = ((com.yunke.repository.db.table.InputAddPersonModel) v1_0.next());
                if (v2_2.getSelect()) {
                    v0_1.add(v2_2.getFriendKey());
                }
            }
        }
        return v0_1;
    }

    private final com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel u()
    {
        return ((com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel) this.b.getValue());
    }

    private static final void w(com.yunke.helper.ui.inputAdd.frag.InputNotAddedFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v2_1 = p1.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v2_14 = ((com.yunke.repository.db.table.InputAddPersonModel) v2_1.getData().get(p4));
        if ((v2_14.getSelect()) || (p1.u().d() < 20)) {
            com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v2_5;
            v2_14.setSelect((v2_14.getSelect() ^ 1));
            int v3_5 = com.yunke.util.LogUtils.a;
            v3_5.c(Integer.valueOf(p1.u().d()));
            com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v0_4 = p1.u();
            if (!v2_14.getSelect()) {
                v2_5 = (p1.u().d() - 1);
            } else {
                v2_5 = (p1.u().d() + 1);
            }
            v0_4.m(v2_5);
            v3_5.c(Integer.valueOf(p1.u().d()));
            p1.u().n(p1.u().d());
            com.yunke.helper.ui.inputAdd.InputAddedAdapter v1_1 = p1.c;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            v1_1.notifyItemChanged(p4);
            return;
        } else {
            com.yunke.helper.util.f.a("最多选择20个内容");
            return;
        }
    }

    public void b()
    {
        String v0_0 = this.t();
        if (v0_0.size() <= 0) {
            com.yunke.helper.util.f.a("请选择要添加的内容");
            return;
        } else {
            android.content.Intent v1_2 = new android.content.Intent();
            v1_2.putStringArrayListExtra("number", v0_0);
            v1_2.setClass(this.requireActivity(), com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity);
            this.requireActivity().finish();
            this.startActivity(v1_2);
            return;
        }
    }

    public void c(boolean p5)
    {
        int v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        int v0_7 = v0_0.getData();
        int v2 = 0;
        while (v2 < 20) {
            if (v2 < v0_7.size()) {
                ((com.yunke.repository.db.table.InputAddPersonModel) v0_7.get(v2)).setSelect(p5);
            }
            v2++;
        }
        if (p5 == null) {
            this.u().m(0);
        } else {
            com.yunke.helper.ui.inputAdd.InputAddedAdapter v5_2 = this.u();
            int v0_1 = this.c;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v5_2.m(Integer.min(20, v0_1.getData().size()));
        }
        this.u().n(this.u().d());
        com.yunke.helper.ui.inputAdd.InputAddedAdapter v5_4 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
        v5_4.notifyDataSetChanged();
        return;
    }

    public void l(boolean p5)
    {
        if (p5 == null) {
            com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v5_2 = this.r();
            if (v5_2.size() > 0) {
                com.yunke.common.utils.f.b();
                android.content.Context v3_0 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "requireContext()");
                com.yunke.repository.db.dao.InputAddPersonDao v1_2 = com.yunke.repository.db.AppDB.Companion.get(v3_0).getInputAddDao();
                String v2_1 = com.yunke.login.m1.b().userId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getRealAPPUser().userId");
                v1_2.inputAddPersonQueryDelete(v2_1, v5_2);
                com.yunke.common.utils.f.a();
            }
        } else {
            com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v5_1 = this.q();
            if (v5_1.size() > 0) {
                String v2_3 = this.e;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
                v2_3.P();
                android.content.Context v3_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext()");
                com.yunke.repository.db.dao.InputAddPersonDao v1_4 = com.yunke.repository.db.AppDB.Companion.get(v3_1).getInputAddDao();
                String v2_6 = com.yunke.login.m1.b().userId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "getRealAPPUser().userId");
                v1_4.inputAddPersonQueryDelete(v2_6, v5_1);
                com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v5_3 = this.e;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                v5_3.p(500);
            }
        }
        this.u().m(0);
        this.u().n(this.u().d());
        com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel.j(this.u(), 0, 1, 0);
        return;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentInputAddedBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
        this.d = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v0_0 = this.getActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0, "null cannot be cast to non-null type com.yunke.helper.ui.inputAdd.InputAddMainActivity");
        ((com.yunke.helper.ui.inputAdd.InputAddMainActivity) v0_0).T(this);
        this.u().n(this.u().d());
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.v();
        this.p();
        com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel.j(this.u(), 0, 1, 0);
        this.e = new com.lxj.xpopup.XPopup$Builder(this.getContext()).N(Boolean.FALSE).B("正在加载中");
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener s()
    {
        return this.f;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void v()
    {
        this.c = new com.yunke.helper.ui.inputAdd.InputAddedAdapter();
        com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_5 = this.d;
        com.chad.library.adapter.base.listener.OnItemClickListener v1_0 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext(), 1, 0));
        com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_2 = this.d;
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.rv.setAdapter(this.c);
        com.yunke.helper.ui.inputAdd.InputAddedAdapter v0_4 = this.c;
        if (v0_4 != null) {
            v0_4.setOnItemClickListener(this.f);
        }
        return;
    }
}
