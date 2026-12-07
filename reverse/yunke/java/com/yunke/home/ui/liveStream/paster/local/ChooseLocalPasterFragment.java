package com.yunke.home.ui.liveStream.paster.local;
public final class ChooseLocalPasterFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public int d;
    public String e;
    public boolean f;
    public final kotlin.c g;
    public final kotlin.c h;
    public java.util.List i;
    public boolean j;
    public int k;
    public final kotlin.c l;

    public ChooseLocalPasterFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_11 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$special$$inlined$viewModels$default$1(this)));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel), new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$special$$inlined$viewModels$default$3(v0_11), new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$special$$inlined$viewModels$default$4(0, v0_11), new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$special$$inlined$viewModels$default$5(this, v0_11));
        this.h = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$special$$inlined$activityViewModels$default$3(this));
        this.j = 1;
        this.k = 5;
        this.l = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment.g0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment.i0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment.h0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter M(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0)
    {
        return p0.Z();
    }

    public static final synthetic boolean N(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0)
    {
        return p0.a0();
    }

    public static final synthetic int O(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0)
    {
        return p0.d;
    }

    public static final synthetic String P(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel Q(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0)
    {
        return p0.d0();
    }

    public static final synthetic void R(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0)
    {
        p0.e0();
        return;
    }

    public static final synthetic void S(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, boolean p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void T(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, int p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void U(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void V(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void W(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, java.util.List p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0)
    {
        p0.j0();
        return;
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel b0()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.h.getValue());
    }

    private final void f0()
    {
        android.widget.ImageView v0_7 = ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).baseListLayout;
        v0_7.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_7.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 5)));
        ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).clChooseAll.setOnClickListener(new com.yunke.home.ui.liveStream.paster.local.a(this));
        ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).tvSearchBtn.setOnClickListener(new com.yunke.home.ui.liveStream.paster.local.b(this));
        android.widget.ImageView v0_11 = ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).etSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "etSearch");
        v0_11.addTextChangedListener(new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$b(this));
        ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).tvConfirm.setOnClickListener(new com.yunke.home.ui.liveStream.paster.local.c(this));
        this.j0();
        return;
    }

    public static final void g0(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.Y();
        return;
    }

    public static final void h0(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p8, android.view.View p9)
    {
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel v9_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel v9_9 = ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) p8.getVb()).etSearch.getText();
        if (v9_9 == null) {
            v9_2 = 0;
        } else {
            com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel v9_1 = v9_9.toString();
            if (v9_1 == null) {
            } else {
                v9_2 = kotlin.text.StringsKt__StringsKt.T0(v9_1).toString();
            }
        }
        p8.e = v9_2;
        p8.d = 0;
        if ((v9_2 != null) && (v9_2.length() != 0)) {
            com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel v2_0 = p8.d0();
            String v3 = p8.e;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3);
            com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel.h(v2_0, v3, p8.d, 0, 4, 0);
            return;
        } else {
            com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel.e(p8.d0(), p8.d, 0, 2, 0);
            return;
        }
    }

    public static final void i0(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        java.util.ArrayList v6_2 = new java.util.ArrayList();
        com.yunke.api.live.model.PasterPlayMode v0_8 = p5.i;
        if ((v0_8 != null) && (!v0_8.isEmpty())) {
            com.yunke.api.live.model.PasterPlayMode v0_10 = p5.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10);
            com.yunke.api.live.model.PasterPlayMode v0_0 = v0_10.iterator();
            while (v0_0.hasNext()) {
                v6_2.addAll(((com.yunke.home.model.vo.ChoosePasterGroupVO) v0_0.next()).getPasterSceneList());
            }
        } else {
            com.yunke.api.live.model.PasterPlayMode v0_3 = p5.Z().g().iterator();
            while (v0_3.hasNext()) {
                java.util.List v1_7 = ((com.yunke.home.model.vo.ChoosePasterGroupVO) v0_3.next());
                if (v1_7.isChoose()) {
                    v6_2.addAll(v1_7.getPasterSceneList());
                }
            }
        }
        com.yunke.api.live.model.PasterPlayMode v0_6;
        if (!p5.j) {
            v0_6 = new com.yunke.api.live.model.PasterPlayMode(1, p5.k);
        } else {
            v0_6 = new com.yunke.api.live.model.PasterPlayMode(0, 0, 2, 0);
        }
        p5.b0().A0(v6_2, v0_6);
        com.android.lib.base.fragment.tools.b.a(p5, 1);
        return;
    }

    private final void l0()
    {
        androidx.lifecycle.LiveData v0_1 = this.d0().c();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$a v3_1 = new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$a;
        v3_1(new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel.e(this.d0(), this.d, 0, 2, 0);
        return;
    }

    public void C()
    {
        super.C();
        this.d = 0;
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel.e(this.d0(), this.d, 0, 2, 0);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter v1 = this.Z();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final void Y()
    {
        if (!this.Z().isEmpty()) {
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter v0_3 = this.a0();
            java.util.Iterator v1_1 = this.Z().g().iterator();
            while (v1_1.hasNext()) {
                ((com.yunke.home.model.vo.ChoosePasterGroupVO) v1_1.next()).setChoose((v0_3 ^ 1));
            }
            this.Z().notifyDataSetChanged();
            this.a0();
            this.j0();
            this.e0();
            return;
        } else {
            return;
        }
    }

    public final com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter Z()
    {
        return ((com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter) this.l.getValue());
    }

    public final boolean a0()
    {
        int v1 = 1;
        if (!this.Z().isEmpty()) {
            android.widget.TextView v0_7 = this.Z().g();
            if ((v0_7 == null) || (!v0_7.isEmpty())) {
                android.widget.TextView v0_1 = v0_7.iterator();
                while (v0_1.hasNext()) {
                    if (!((com.yunke.home.model.vo.ChoosePasterGroupVO) v0_1.next()).isChoose()) {
                        v1 = 0;
                        break;
                    }
                }
            }
            String v2_5;
            if (v1 != 0) {
                v2_5 = com.yunke.home.R$string.no_choose_all;
            } else {
                v2_5 = com.yunke.home.R$string.choose_all;
            }
            ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).tvAll.setText(this.getString(v2_5));
            this.f = v1;
            ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).image.setChecked(v1);
            return v1;
        } else {
            return 1;
        }
    }

    public final java.util.List c0()
    {
        java.util.ArrayList v0_0 = this.i;
        if ((v0_0 != null) && (!v0_0.isEmpty())) {
            java.util.List v3_4 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
            return v3_4;
        } else {
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            java.util.List v3_3 = this.Z().g().iterator();
            while (v3_3.hasNext()) {
                com.yunke.home.model.vo.ChoosePasterGroupVO v1_2 = ((com.yunke.home.model.vo.ChoosePasterGroupVO) v3_3.next());
                if (v1_2.isChoose()) {
                    v1_2.setOrder(v0_3.size());
                    v0_3.add(v1_2);
                }
            }
            return v0_3;
        }
    }

    public final com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel d0()
    {
        return ((com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel) this.g.getValue());
    }

    public final void e0()
    {
        this.i = 0;
        this.j = 1;
        return;
    }

    public final void j0()
    {
        android.text.Spanned v0_6 = this.Z().g().iterator();
        int v2_1 = 0;
        while (v0_6.hasNext()) {
            int v3_3 = ((com.yunke.home.model.vo.ChoosePasterGroupVO) v0_6.next());
            if (v3_3.isChoose()) {
                v2_1 += v3_3.getPasterSceneList().size();
            }
        }
        android.text.Spanned v0_2 = new StringBuilder();
        v0_2.append("共计<font color=\'#0375FF\'>");
        v0_2.append(v2_1);
        v0_2.append("</font>个场景<font color=\'#0375FF\'>\n");
        v0_2.append(v2_1);
        v0_2.append("</font>张贴片");
        android.text.Spanned v0_4 = android.text.Html.fromHtml(v0_2.toString(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "fromHtml(...)");
        ((com.yunke.home.databinding.FragmentChooseVoiceLibraryBinding) this.getVb()).tvBottomMsg.setText(v0_4);
        return;
    }

    public final void k0()
    {
        int v0_0 = this.c0();
        boolean v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment v1_1 = new com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceSettingDialogFragment(v2_0);
        v1_1.a0(v0_0, this.j);
        v1_1.b0(new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment$c(this));
        com.lxj.xpopup.core.BasePopupView v4_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v4_2).p(v4_2).h(0).o(0).k(0).d(v1_1).J();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.f0();
        this.l0();
        this.c();
        return;
    }
}
