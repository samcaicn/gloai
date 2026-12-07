package com.yunke.home.ui.liveStream.digitalperson;
public abstract class BaseChooseDigitalPersonFragment extends com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment {
    public static final com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$Companion Companion;
    public final kotlin.c l;
    public final com.yunke.home.ui.digitalperson.DigitalPersonItemMode m;
    public Integer n;
    public Integer o;
    public String p;
    public int q;
    public boolean r;
    public int s;

    static BaseChooseDigitalPersonFragment()
    {
        com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment.Companion = new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$Companion(0);
        return;
    }

    public BaseChooseDigitalPersonFragment()
    {
        int v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$special$$inlined$viewModels$default$1(this)));
        this.l = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.digitalperson.DigitalPersonViewModel), new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.m = com.yunke.home.ui.digitalperson.DigitalPersonItemMode.CHOOSE;
        this.q = 2;
        return;
    }

    public static final synthetic int l0(com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment p0)
    {
        return p0.s;
    }

    public static final synthetic void m0(com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment p0, int p1)
    {
        p0.B0(p1);
        return;
    }

    public static final synthetic void n0(com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment p0, int p1)
    {
        p0.C0(p1);
        return;
    }

    public final void A0(int p14)
    {
        y1.a$a v0_3 = new y1.a$a(this.requireContext()).n(1).j(Boolean.TRUE);
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
        v0_3.d(new com.yunke.home.ui.dialog.CommonDialog(v2, "提示", "未推流，是否前往推流？", 0, "取消", "确定", com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$showNotPushingConfirmDialog$1.INSTANCE, new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$showNotPushingConfirmDialog$2(this, p14), 0, 264, 0)).J();
        return;
    }

    public final void B0(int p7)
    {
        this.s = p7;
        if (p7 != null) {
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvConfirm.setText("确认");
            androidx.recyclerview.widget.RecyclerView v7_9 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvPre;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "tvPre");
            x.c.r(v7_9);
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvStepStartLabel.setEnabled(0);
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvStepEndLabel.setEnabled(1);
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).viewStepConnect.setBackgroundColor(android.graphics.Color.parseColor("#0375FF"));
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvStepEnd.setText("");
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvStepEnd.setBackgroundResource(com.yunke.home.R$drawable.icon_step_start);
            androidx.recyclerview.widget.RecyclerView v7_27 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).baseListLayout;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_27, "baseListLayout");
            x.c.e(v7_27);
            androidx.appcompat.widget.LinearLayoutCompat v6_6 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).viewStep2;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "viewStep2");
            x.c.r(v6_6);
            return;
        } else {
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvConfirm.setText("下一步");
            androidx.recyclerview.widget.RecyclerView v7_33 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvPre;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_33, "tvPre");
            x.c.e(v7_33);
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvStepStartLabel.setEnabled(1);
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvStepEndLabel.setEnabled(0);
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).viewStepConnect.setBackgroundColor(android.graphics.Color.parseColor("#F7F7F7"));
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvStepEnd.setText("2");
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvStepEnd.setBackgroundResource(com.yunke.home.R$drawable.shape_fff7f7f7);
            androidx.recyclerview.widget.RecyclerView v7_6 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).baseListLayout;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "baseListLayout");
            x.c.r(v7_6);
            androidx.appcompat.widget.LinearLayoutCompat v6_3 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).viewStep2;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "viewStep2");
            x.c.e(v6_3);
            return;
        }
    }

    public final void C0(int p4)
    {
        this.q = p4;
        if (p4 == null) {
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivChoose.setSelected(1);
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivBDChoose.setSelected(0);
            ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivBothChoose.setSelected(0);
            return;
        } else {
            if (p4 == 1) {
                ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivChoose.setSelected(0);
                ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivBDChoose.setSelected(1);
                ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivBothChoose.setSelected(0);
                return;
            } else {
                if (p4 == 2) {
                    ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivChoose.setSelected(0);
                    ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivBDChoose.setSelected(0);
                    ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).ivBothChoose.setSelected(1);
                    return;
                } else {
                    return;
                }
            }
        }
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

    public void W(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "scripts");
        Integer v3_1 = this.n;
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            int v1_1;
            com.yunke.home.model.response.HBScriptInfo v0_2 = ((com.yunke.home.model.response.HBScriptInfo) v4_1.next());
            if ((v3_1 == null) || (v0_2.getId() != v3_1.intValue())) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
            v0_2.setSelected(v1_1);
        }
        return;
    }

    public void b0(com.yunke.home.model.response.HBScriptInfo p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "scriptInfo");
        com.yunke.home.model.response.HBExternalRoomInfo v0_1 = p5.getExternal_room_info();
        if (com.yunke.home.model.response.StreamPushStatus.INSTANCE.canSelect(v0_1.getRoom_id(), v0_1.getPush_status())) {
            p5.setSelected((p5.isSelected() ^ 1));
            this.R().notifyItemChanged(p6);
            if (!p5.isSelected()) {
                this.n = 0;
                this.o = 0;
                this.p = 0;
                return;
            } else {
                this.n = Integer.valueOf(p5.getId());
                this.o = Integer.valueOf(v0_1.getRoom_id());
                this.p = p5.getScript_title();
                return;
            }
        } else {
            this.A0(p5.getId());
            return;
        }
    }

    public boolean enableEnterTransition()
    {
        return 1;
    }

    public void g0()
    {
        ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).titleBar.H("选择直播间");
        ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).titleBar.C("管理直播间");
        ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$b(this));
        this.B0(0);
        this.C0(this.t0());
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvConfirm;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvConfirm");
        x.c.n(v1_3, 0, new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$setupViews$2(this), 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v1_4 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).tvPre;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "tvPre");
        x.c.n(v1_4, 0, new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$setupViews$3(this), 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v1_6 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).rbUseAppInteractionOnly;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "rbUseAppInteractionOnly");
        x.c.n(v1_6, 0, new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$setupViews$4(this), 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v1_7 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).rbUseBDInteractionOnly;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "rbUseBDInteractionOnly");
        x.c.n(v1_7, 0, new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$setupViews$5(this), 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v1_8 = ((com.yunke.home.databinding.FragmentChooseDigitalPersonBinding) this.getVb()).rbUseBoth;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "rbUseBoth");
        x.c.n(v1_8, 0, new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$setupViews$6(this), 1, 0);
        return;
    }

    public void j0()
    {
        androidx.lifecycle.LiveData v0_1 = this.U().u();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$a v3_1 = new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$a;
        v3_1(new com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment$subscribeExtra$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public boolean o0()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p3)
    {
        boolean v3_2;
        super.onCreate(p3);
        boolean v3_1 = this.getArguments();
        if (!v3_1) {
            v3_2 = this.r;
        } else {
            v3_2 = v3_1.getBoolean("isFront", this.r);
        }
        this.r = v3_2;
        return;
    }

    public final int p0()
    {
        return this.q;
    }

    public final Integer q0()
    {
        return this.o;
    }

    public final Integer r0()
    {
        return this.n;
    }

    public final String s0()
    {
        return this.p;
    }

    public int t0()
    {
        return 2;
    }

    public final boolean u0()
    {
        return this.r;
    }

    public abstract void v0();

    public abstract void w0(com.yunke.home.model.response.DigitalStreamInfoData p0);

    public final void x0(Integer p1)
    {
        this.o = p1;
        return;
    }

    public final void y0(Integer p1)
    {
        this.n = p1;
        return;
    }

    public final void z0(String p1)
    {
        this.p = p1;
        return;
    }
}
