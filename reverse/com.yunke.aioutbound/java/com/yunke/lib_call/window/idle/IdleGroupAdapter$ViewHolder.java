package com.yunke.lib_call.window.idle;
public final class IdleGroupAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    private final com.yunke.lib_common.listener.OnItemClickListener mListener;
    private final android.view.ViewGroup parent;
    private final com.yunke.module_call.databinding.ItemIdleGroupBinding viewBinding;

    public IdleGroupAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.module_call.databinding.ItemIdleGroupBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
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

    public static synthetic void a(com.yunke.lib_call.window.idle.IdleGroupAdapter$ViewHolder p0, int p1, com.yunke.module_api.bean.CustomerGroupBean p2, android.view.View p3)
    {
        com.yunke.lib_call.window.idle.IdleGroupAdapter$ViewHolder.bindData$lambda$0(p0, p1, p2, p3);
        return;
    }

    private static final void bindData$lambda$0(com.yunke.lib_call.window.idle.IdleGroupAdapter$ViewHolder p0, int p1, com.yunke.module_api.bean.CustomerGroupBean p2, android.view.View p3)
    {
        p3 = p0.mListener;
        if (p3 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = p0.viewBinding.getRoot();
            v0_2.getClass();
            p3.onItemClick(v0_2, p1, p2);
        }
        return;
    }

    public void bindData(com.yunke.module_api.bean.CustomerGroupBean p4, int p5)
    {
        p4.getClass();
        this.viewBinding.tvTag.setText(p4.getName());
        n v1_11 = this.viewBinding;
        if (!p4.isSelected()) {
            v1_11.ivCheck.setVisibility(8);
            this.viewBinding.tvTag.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.app_text_color));
        } else {
            v1_11.ivCheck.setVisibility(0);
            this.viewBinding.tvTag.setTextColor(fn0.a(this.parent.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.viewBinding.getRoot();
        if (v0_9 != null) {
            v0_9.setOnClickListener(new n(this, p5, p4, 16));
        }
        return;
    }

    public bridge synthetic void bindData(Object p1, int p2)
    {
        this.bindData(((com.yunke.module_api.bean.CustomerGroupBean) p1), p2);
        return;
    }

    public final android.view.ViewGroup getParent()
    {
        return this.parent;
    }

    public final com.yunke.module_call.databinding.ItemIdleGroupBinding getViewBinding()
    {
        return this.viewBinding;
    }
}
