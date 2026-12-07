package com.yunke.lib_call.window.idle;
public final class IdleTypeAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    private final com.yunke.lib_common.listener.OnItemClickListener mListener;
    private final android.view.ViewGroup parent;
    private final com.yunke.module_call.databinding.ItemIdleTypeBinding viewBinding;

    public IdleTypeAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.module_call.databinding.ItemIdleTypeBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        super(p2);
        super.parent = p1;
        super.viewBinding = p2;
        super.mListener = p3;
        return;
    }

    public static synthetic void a(com.yunke.lib_call.window.idle.IdleTypeAdapter$ViewHolder p0, int p1, com.yunke.module_api.bean.SystemTagBean p2, android.view.View p3)
    {
        com.yunke.lib_call.window.idle.IdleTypeAdapter$ViewHolder.bindData$lambda$0(p0, p1, p2, p3);
        return;
    }

    private static final void bindData$lambda$0(com.yunke.lib_call.window.idle.IdleTypeAdapter$ViewHolder p0, int p1, com.yunke.module_api.bean.SystemTagBean p2, android.view.View p3)
    {
        p3 = p0.mListener;
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = p0.viewBinding.getRoot();
        v0_2.getClass();
        p3.onItemClick(v0_2, p1, p2);
        return;
    }

    public void bindData(com.yunke.module_api.bean.SystemTagBean p5, int p6)
    {
        p5.getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.viewBinding.tvName;
        if (v0_1 != null) {
            v0_1.setText(p5.getTagName());
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.viewBinding;
        if (v0_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_5 = v0_4.ivSolid;
            if (v0_5 != null) {
                int v1_2;
                int v2_0 = this.viewBinding;
                if (!p5.isSelected()) {
                    int v1_1 = v2_0.tvName;
                    if (v1_1 != 0) {
                        v1_1.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.color_748194));
                    }
                    v1_2 = 8;
                } else {
                    int v1_3 = v2_0.tvName;
                    if (v1_3 != 0) {
                        v1_3.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.color_1a1a1a));
                    }
                    v1_2 = 0;
                }
                v0_5.setVisibility(v1_2);
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.viewBinding.getRoot();
        if (v0_3 != null) {
            v0_3.setOnClickListener(new n(this, p6, p5, 18));
        }
        return;
    }

    public bridge synthetic void bindData(Object p1, int p2)
    {
        this.bindData(((com.yunke.module_api.bean.SystemTagBean) p1), p2);
        return;
    }
}
