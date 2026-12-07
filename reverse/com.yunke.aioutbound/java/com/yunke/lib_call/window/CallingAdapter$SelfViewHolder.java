package com.yunke.lib_call.window;
public final class CallingAdapter$SelfViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    private final android.view.ViewGroup parent;
    private final com.yunke.module_call.databinding.ItemCallingSelfBinding viewBinding;

    public CallingAdapter$SelfViewHolder(android.view.ViewGroup p1, com.yunke.module_call.databinding.ItemCallingSelfBinding p2)
    {
        p1.getClass();
        p2.getClass();
        super(p2);
        super.parent = p1;
        super.viewBinding = p2;
        return;
    }

    public bridge synthetic void bindData(Object p1, int p2)
    {
        this.bindData(((k70) p1), p2);
        return;
    }

    public void bindData(k70 p1, int p2)
    {
        p1.getClass();
        this.viewBinding.tvContent.setText(p1.a);
        return;
    }

    public final android.view.ViewGroup getParent()
    {
        return this.parent;
    }

    public final com.yunke.module_call.databinding.ItemCallingSelfBinding getViewBinding()
    {
        return this.viewBinding;
    }
}
