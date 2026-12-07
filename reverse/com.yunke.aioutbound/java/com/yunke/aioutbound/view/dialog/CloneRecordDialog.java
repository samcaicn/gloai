package com.yunke.aioutbound.view.dialog;
public final class CloneRecordDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int l;
    public final String a;
    public android.os.Handler b;
    public a0 c;
    public long d;
    public int e;
    public boolean f;
    public boolean g;
    public final int h;
    public final int i;
    public final String j;
    public rg0 k;

    public CloneRecordDialog(android.content.Context p4)
    {
        p4.getClass();
        super(p4, com.yunke.module_base.R$style.transparentDialog);
        super.a = "CloneRecordDialog";
        super.h = 1;
        super.i = 10;
        long v0_1 = System.currentTimeMillis();
        String v4_2 = xr3.b.a();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_1);
        v2_1.append(v4_2);
        super.j = v2_1.toString();
        return;
    }

    public final void c(String p1)
    {
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvContent;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void d(boolean p7)
    {
        String v0_0 = this.c;
        if (v0_0 != null) {
            int v1_4 = this.b;
            if (v1_4 != 0) {
                v1_4.removeCallbacks(v0_0);
            }
        }
        String v0_1 = 0;
        this.c = 0;
        fs3.a().j();
        int v1_3 = ec4.c(xs3.j().k().getAbsolutePath(), "/", this.j);
        if (p7 == 0) {
            int v7_1 = this.k;
            if (v7_1 != 0) {
                v7_1.j(v1_3);
            }
        } else {
            if (this.d >= 10) {
                Thread.sleep(200);
                int v7_3 = this.k;
                if (v7_3 != 0) {
                    v7_3.onConfirm(v1_3);
                }
            } else {
                int v7_7 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
                if (v7_7 != 0) {
                    int v7_8 = v7_7.tvErrorTips;
                    if (v7_8 != 0) {
                        v7_8.setText(this.getContext().getString(com.yunke.lib_common.R$string.record_too_short));
                    }
                }
                android.widget.TextView v6_2 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
                if (v6_2 != null) {
                    android.widget.TextView v6_3 = v6_2.tvErrorTips;
                    if (v6_3 != null) {
                        v6_3.setVisibility(0);
                    }
                }
                return;
            }
        }
        int v7_5 = new com.yunke.lib_common.animation.AnimationUtil();
        int v1_5 = this.getContext();
        v1_5.getClass();
        int v2_4 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
        if (v2_4 != 0) {
            v0_1 = v2_4.contentLayout;
        }
        v7_5.startAnimation(v1_5, v0_1, com.yunke.module_base.R$anim.view_out_from_down, new tg0(this));
        return;
    }

    public final void initData()
    {
        int v2_2;
        this.b = new android.os.Handler(android.os.Looper.getMainLooper());
        android.widget.ImageButton v0_15 = new com.yunke.lib_common.animation.AnimationUtil();
        qg0 v1_11 = this.getContext();
        v1_11.getClass();
        int v2_1 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.contentLayout;
        }
        v0_15.startAnimation(v1_11, v2_2, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.ImageButton v0_2 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.ImageButton v0_3 = v0_2.rootView;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new qg0(this, 0));
            }
        }
        android.widget.ImageButton v0_6 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.ImageButton v0_7 = v0_6.contentLayout;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new u2(7));
            }
        }
        android.widget.ImageButton v0_9 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.ImageButton v0_10 = v0_9.ibStart;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new qg0(this, 1));
            }
        }
        android.widget.ImageButton v0_13 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
        if (v0_13 != null) {
            android.widget.ImageButton v0_14 = v0_13.ibCancel;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new qg0(this, 2));
            }
        }
        android.widget.ImageButton v0_17 = ((com.yunke.aioutbound.databinding.DialogCloneRecordBinding) this.getMViewBinding());
        if (v0_17 != null) {
            android.widget.ImageButton v0_18 = v0_17.ibConfirm;
            if (v0_18 != null) {
                v0_18.setOnClickListener(new qg0(this, 3));
            }
        }
        return;
    }
}
