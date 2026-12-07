package com.yunke.module_base.view.adapter;
public abstract class BaseAdapter$BaseViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {

    public BaseAdapter$BaseViewHolder(androidx.viewbinding.ViewBinding p1)
    {
        p1.getClass();
        super(p1.getRoot());
        return;
    }

    public abstract void bindData(Object p0, int p1);
}
