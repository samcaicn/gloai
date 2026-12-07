package com.yunke.home.ui.digitalperson;
public final class DigitalPersonFragment extends com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment {
    public static final com.yunke.home.ui.digitalperson.DigitalPersonFragment$Companion Companion;
    public final kotlin.c l;
    public final com.yunke.home.ui.digitalperson.DigitalPersonItemMode m;
    public Integer n;
    public boolean o;
    public boolean p;
    public com.yunke.home.ui.digitalperson.DigitalOperationDialog q;
    public com.yunke.home.model.response.HBScriptInfo r;

    static DigitalPersonFragment()
    {
        com.yunke.home.ui.digitalperson.DigitalPersonFragment.Companion = new com.yunke.home.ui.digitalperson.DigitalPersonFragment$Companion(0);
        return;
    }

    public DigitalPersonFragment()
    {
        com.yunke.home.ui.digitalperson.DigitalPersonItemMode v0_4 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.digitalperson.DigitalPersonFragment$special$$inlined$viewModels$default$1(this)));
        this.l = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.digitalperson.DigitalPersonViewModel), new com.yunke.home.ui.digitalperson.DigitalPersonFragment$special$$inlined$viewModels$default$3(v0_4), new com.yunke.home.ui.digitalperson.DigitalPersonFragment$special$$inlined$viewModels$default$4(0, v0_4), new com.yunke.home.ui.digitalperson.DigitalPersonFragment$special$$inlined$viewModels$default$5(this, v0_4));
        this.m = com.yunke.home.ui.digitalperson.DigitalPersonItemMode.MANAGE;
        return;
    }

    public static synthetic void l0(com.yunke.home.ui.digitalperson.DigitalPersonFragment p0, int p1, com.yunke.home.model.response.HBScriptInfo p2)
    {
        com.yunke.home.ui.digitalperson.DigitalPersonFragment.w0(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.digitalperson.DigitalOperationDialog m0(com.yunke.home.ui.digitalperson.DigitalPersonFragment p0)
    {
        return p0.q;
    }

    public static final synthetic void n0(com.yunke.home.ui.digitalperson.DigitalPersonFragment p0, com.yunke.home.ui.digitalperson.DigitalOperationDialog p1)
    {
        p0.q = p1;
        return;
    }

    public static final synthetic void o0(com.yunke.home.ui.digitalperson.DigitalPersonFragment p0, com.yunke.home.model.response.HBScriptInfo p1)
    {
        p0.r = p1;
        return;
    }

    public static final synthetic void p0(com.yunke.home.ui.digitalperson.DigitalPersonFragment p0, com.yunke.home.model.response.HBScriptInfo p1)
    {
        p0.s0(p1);
        return;
    }

    public static final synthetic void q0(com.yunke.home.ui.digitalperson.DigitalPersonFragment p0, com.yunke.home.model.response.HBScriptInfo p1)
    {
        p0.u0(p1);
        return;
    }

    public static final void w0(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, int p2, com.yunke.home.model.response.HBScriptInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$scriptInfo");
        ((com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding) p1.getVb()).baseListLayout.smoothScrollToPosition(p2);
        p1.b0(p3, p2);
        return;
    }

    public void B()
    {
        this.p = 0;
        super.B();
        return;
    }

    public void C()
    {
        if ((this.n == null) || (this.o)) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        this.p = v0_2;
        super.C();
        return;
    }

    public com.yunke.home.ui.digitalperson.DigitalPersonItemMode T()
    {
        return this.m;
    }

    public com.yunke.home.ui.digitalperson.DigitalPersonViewModel U()
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel) this.l.getValue());
    }

    public Integer V()
    {
        return this.n;
    }

    public void X(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "scripts");
        this.t0(p2);
        if (this.p) {
            this.p = 0;
            if (!p2.isEmpty()) {
                this.v0(p2);
                return;
            } else {
                this.o = 1;
                return;
            }
        } else {
            return;
        }
    }

    public void Y(int p2)
    {
        int v0_0 = this.q;
        if ((v0_0 != 0) && (v0_0.getScriptId() == p2)) {
            com.yunke.home.ui.digitalperson.DigitalOperationDialog v1_1 = this.q;
            if (v1_1 != null) {
                v1_1.p();
            }
        }
        return;
    }

    public void a0(Integer p3)
    {
        com.yunke.home.model.response.HBScriptInfo v0 = this.r;
        if ((v0 != null) && ((p3 != null) && (p3.intValue() == v0.getId()))) {
            this.U().F(v0, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$onRoomStatusEvent$1(this, v0));
        }
        return;
    }

    public void b0(com.yunke.home.model.response.HBScriptInfo p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "scriptInfo");
        Object[] v1_3 = p5.getScript_title();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Script clicked: ");
        v2_1.append(v1_3);
        v2_1.append(", position: ");
        v2_1.append(p6);
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v1_2);
        this.r0(p5);
        return;
    }

    public void c0(com.yunke.home.model.response.HBScriptInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fresh");
        int v0_1 = this.q;
        if ((v0_1 != 0) && (v0_1.getScriptId() == p3.getId())) {
            com.yunke.home.ui.digitalperson.DigitalOperationDialog v2_1 = this.q;
            if (v2_1 != null) {
                v2_1.R(p3);
            }
        }
        return;
    }

    public boolean enableEnterTransition()
    {
        return 1;
    }

    public void g0()
    {
        ((com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.digitalperson.DigitalPersonFragment$a(this));
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        Integer v3_1 = this.getArguments();
        Integer v0 = 0;
        if (v3_1 != null) {
            Integer v3_3 = Integer.valueOf(v3_1.getInt("script_id"));
            if (v3_3.intValue() != 0) {
                v0 = v3_3;
            }
        }
        this.n = v0;
        return;
    }

    public final void r0(com.yunke.home.model.response.HBScriptInfo p5)
    {
        this.e0();
        Boolean v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.digitalperson.DigitalOperationDialog v0_1 = new com.yunke.home.ui.digitalperson.DigitalOperationDialog(v1_1, p5, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$showStreamOperationDialog$dialog$1(this, p5), new com.yunke.home.ui.digitalperson.DigitalPersonFragment$showStreamOperationDialog$dialog$2(this));
        this.q = v0_1;
        Boolean v1_0 = Boolean.TRUE;
        new y1.a$a(this.requireContext()).m(1).j(v1_0).n(1).l(v1_0).d(v0_1).J();
        return;
    }

    public final void s0(com.yunke.home.model.response.HBScriptInfo p9)
    {
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.K(this.U(), p9, 0, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1(this, p9, new kotlin.jvm.internal.Ref$BooleanRef()), 2, 0);
        return;
    }

    public final void t0(java.util.List p4)
    {
        com.yunke.home.ui.digitalperson.DigitalOperationDialog v3_1 = this.q;
        if (v3_1 != null) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                com.yunke.home.model.response.HBScriptInfo v0_2 = v4_1.next();
                if (((com.yunke.home.model.response.HBScriptInfo) v0_2).getId() == v3_1.getScriptId()) {
                }
                com.yunke.home.model.response.HBScriptInfo v0_0 = ((com.yunke.home.model.response.HBScriptInfo) v0_2);
                if (v0_0 != null) {
                    v3_1.R(v0_0);
                }
            }
            v0_2 = 0;
        }
        return;
    }

    public final void u0(com.yunke.home.model.response.HBScriptInfo p12)
    {
        this.r = p12;
        com.yunke.home.ui.digitalperson.DigitalPersonFragment$triggerCarouselMerge$2 v0_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        com.yunke.home.ui.digitalperson.DigitalOperationDialog v1_4 = p12.getCarousel();
        if (v1_4 == null) {
            this.showLoadingDialog();
        } else {
            com.yunke.home.ui.digitalperson.DigitalOperationDialog v1_5 = v1_4.getConfig_enable();
            if ((v1_5 == null) || (v1_5.intValue() != 1)) {
            } else {
                com.yunke.home.ui.digitalperson.DigitalOperationDialog v1_1 = p12.getCarousel();
                if (v1_1 != null) {
                    v1_1.setState(new com.yunke.home.model.response.HBCarouselState(Integer.valueOf(1), 0, 0, 0, 0, 30, 0));
                }
                com.yunke.home.ui.digitalperson.DigitalOperationDialog v1_2 = this.q;
                if (v1_2 != null) {
                    v1_2.R(p12);
                }
            }
        }
        this.U().O(p12, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$triggerCarouselMerge$1(this, v0_1), new com.yunke.home.ui.digitalperson.DigitalPersonFragment$triggerCarouselMerge$2(this));
        return;
    }

    public final void v0(java.util.List p5)
    {
        if (!this.o) {
            androidx.recyclerview.widget.RecyclerView v0_1 = this.n;
            if (v0_1 != null) {
                androidx.recyclerview.widget.RecyclerView v0_5 = v0_1.intValue();
                this.o = 1;
                com.yunke.home.ui.digitalperson.d v1_3 = p5.iterator();
                int v2 = 0;
                while (v1_3.hasNext()) {
                    if (((com.yunke.home.model.response.HBScriptInfo) v1_3.next()).getId() != v0_5) {
                        v2++;
                    }
                    if (v2 >= 0) {
                        ((com.yunke.home.databinding.FragmentRemoteDigitalPersonBinding) this.getVb()).baseListLayout.post(new com.yunke.home.ui.digitalperson.d(this, v2, ((com.yunke.home.model.response.HBScriptInfo) p5.get(v2))));
                    }
                }
                v2 = -1;
            }
        }
        return;
    }
}
