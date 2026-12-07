package com.yunke.lib_call.window.idle;
public final class IdleDataAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    private final com.yunke.lib_common.listener.OnItemClickListener mListener;
    private final android.view.ViewGroup parent;
    private final com.yunke.module_call.databinding.ItemIdleDataBinding viewBinding;

    public IdleDataAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.module_call.databinding.ItemIdleDataBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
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

    public static synthetic void a(com.yunke.lib_call.window.idle.IdleDataAdapter$ViewHolder p0, int p1, com.yunke.lib_call.window.idle.IdleDataBean p2, android.view.View p3)
    {
        com.yunke.lib_call.window.idle.IdleDataAdapter$ViewHolder.bindData$lambda$0(p0, p1, p2, p3);
        return;
    }

    private static final void bindData$lambda$0(com.yunke.lib_call.window.idle.IdleDataAdapter$ViewHolder p0, int p1, com.yunke.lib_call.window.idle.IdleDataBean p2, android.view.View p3)
    {
        p3 = p0.mListener;
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = p0.viewBinding.getRoot();
        v0_2.getClass();
        p3.onItemClick(v0_2, p1, p2);
        return;
    }

    public void bindData(com.yunke.lib_call.window.idle.IdleDataBean p4, int p5)
    {
        p4.getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.viewBinding.tvName;
        if (v0_6 != null) {
            v0_6.setText(p4.getTitle());
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = p4.getContent();
        if ((v0_9 == null) || (v0_9.length() <= 0)) {
            androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.viewBinding.tvNext;
            if (v0_3 != null) {
                v0_3.setText("");
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.viewBinding.tvNext;
            if (v0_5 != null) {
                v0_5.setText(p4.getContent());
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = this.viewBinding.getRoot();
        if (v0_8 != null) {
            v0_8.setOnClickListener(new n(this, p5, p4, 15));
        }
        return;
    }

    public bridge synthetic void bindData(Object p1, int p2)
    {
        this.bindData(((com.yunke.lib_call.window.idle.IdleDataBean) p1), p2);
        return;
    }
}
