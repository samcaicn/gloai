package com.yunke.aioutbound.dialog;
public final class BaiRongAgentSelectDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int f;
    public String a;
    public java.util.List b;
    public int c;
    public kotlin.jvm.functions.Function1 d;
    public final bl e;

    public BaiRongAgentSelectDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = "";
        super.b = kotlin.collections.CollectionsKt.emptyList();
        super.e = new bl(super);
        return;
    }

    public final void c()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new cl(this));
        return;
    }

    public final void d(java.util.List p6, String p7)
    {
        p6.getClass();
        this.b = p6;
        androidx.recyclerview.widget.RecyclerView$Adapter v0_1 = p6.iterator();
        int v1 = 0;
        boolean v2_0 = 0;
        while(true) {
            int v4 = -1;
            if (!v0_1.hasNext()) {
                break;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.BaiRongAgentBean) v0_1.next()).getAgentCode(), p7)) {
                v2_0++;
            }
            int v7_1 = Integer.valueOf(v2_0);
            androidx.recyclerview.widget.RecyclerView$Adapter v0_0 = 0;
            if (v2_0) {
                v7_1 = 0;
            }
            if (v7_1 == 0) {
                androidx.recyclerview.widget.RecyclerView$Adapter v6_1 = p6.iterator();
                int v7_2 = 0;
                while (v6_1.hasNext()) {
                    if (!((com.yunke.module_api.bean.BaiRongAgentBean) v6_1.next()).isBand()) {
                        v7_2++;
                    } else {
                        v4 = v7_2;
                        break;
                    }
                }
                androidx.recyclerview.widget.RecyclerView$Adapter v6_2 = Integer.valueOf(v4);
                if (v4 >= 0) {
                    v0_0 = v6_2;
                }
                if (v0_0 != null) {
                    v1 = v0_0.intValue();
                }
            } else {
                v1 = v7_1.intValue();
            }
            this.c = v1;
            androidx.recyclerview.widget.RecyclerView$Adapter v6_4 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
            if (v6_4 != null) {
                androidx.recyclerview.widget.RecyclerView$Adapter v6_5 = v6_4.recyclerView;
                if ((v6_5 != null) && (v6_5.getAdapter() != null)) {
                    this.e.notifyDataSetChanged();
                }
            }
            return;
        }
        v2_0 = -1;
    }

    public final void initData()
    {
        int v2_0;
        android.widget.TextView v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        zk v1_2 = this.getContext();
        v1_2.getClass();
        int v2_5 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        if (v2_5 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_5.contentLayout;
        }
        v0_1.startAnimation(v1_2, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.tvTitle;
            if (v0_4 != null) {
                v0_4.setText(this.a);
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.recyclerView;
            if (v0_7 != null) {
                v0_7.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            }
        }
        android.widget.TextView v0_9 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.recyclerView;
            if (v0_10 != null) {
                v0_10.setItemAnimator(0);
            }
        }
        android.widget.TextView v0_12 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        zk v1_4 = this.e;
        if (v0_12 != null) {
            android.widget.TextView v0_13 = v0_12.recyclerView;
            if (v0_13 != null) {
                v0_13.setAdapter(v1_4);
            }
        }
        v1_4.notifyDataSetChanged();
        android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.TextView v0_16 = v0_15.contentLayout;
            if (v0_16 != null) {
                v0_16.setOnClickListener(new u2(2));
            }
        }
        android.widget.TextView v0_18 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        if (v0_18 != null) {
            android.widget.TextView v0_19 = v0_18.getRoot();
            if (v0_19 != null) {
                v0_19.setOnClickListener(new zk(this, 0));
            }
        }
        android.widget.TextView v0_21 = ((com.yunke.aioutbound.databinding.DialogBairongAgentSelectBinding) this.getMViewBinding());
        if (v0_21 != null) {
            android.widget.TextView v0_22 = v0_21.tvConfirm;
            if (v0_22 != null) {
                v0_22.setOnClickListener(new zk(this, 1));
            }
        }
        return;
    }
}
