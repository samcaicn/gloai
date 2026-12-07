package com.yunke.module_base.view.adapter;
public abstract class CeilingAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {

    public CeilingAdapter()
    {
        return;
    }

    public abstract String getTitle(int p0);

    public abstract boolean isItemHeader(int p0);
}
