package com.yunke.lib_call.window.idle;
public final class IdleTagAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    private final com.yunke.lib_common.listener.OnItemClickListener mListener;
    private final android.view.ViewGroup parent;
    private final com.yunke.module_call.databinding.ItemIdleTagBinding viewBinding;

    public IdleTagAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.module_call.databinding.ItemIdleTagBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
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

    public static synthetic void a(com.yunke.lib_call.window.idle.IdleTagAdapter$ViewHolder p0, int p1, com.yunke.module_api.bean.CallTipBean p2, android.view.View p3)
    {
        com.yunke.lib_call.window.idle.IdleTagAdapter$ViewHolder.bindData$lambda$0(p0, p1, p2, p3);
        return;
    }

    private static final void bindData$lambda$0(com.yunke.lib_call.window.idle.IdleTagAdapter$ViewHolder p0, int p1, com.yunke.module_api.bean.CallTipBean p2, android.view.View p3)
    {
        p3 = p0.mListener;
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = p0.viewBinding.getRoot();
        v0_2.getClass();
        p3.onItemClick(v0_2, p1, p2);
        return;
    }

    public void bindData(com.yunke.module_api.bean.CallTipBean p4, int p5)
    {
        p4.getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.viewBinding.tvTag;
        if (v0_2 != null) {
            v0_2.setText(p4.getTipName());
        }
        n v1_15 = this.viewBinding;
        if (!p4.isSelected()) {
            androidx.constraintlayout.widget.ConstraintLayout v0_1 = v1_15.tvTag;
            if (v0_1 != null) {
                v0_1.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.color_748194));
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.viewBinding.tvTag;
            if (v0_4 != null) {
                v0_4.setBackground(this.parent.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_tag_bg_n));
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v0_5 = v1_15.tvTag;
            if (v0_5 != null) {
                v0_5.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.white));
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.viewBinding.tvTag;
            if (v0_7 != null) {
                v0_7.setBackground(this.parent.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_tag_bg_p));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.viewBinding.getRoot();
        if (v0_9 != null) {
            v0_9.setOnClickListener(new n(this, p5, p4, 17));
        }
        return;
    }

    public bridge synthetic void bindData(Object p1, int p2)
    {
        this.bindData(((com.yunke.module_api.bean.CallTipBean) p1), p2);
        return;
    }
}
