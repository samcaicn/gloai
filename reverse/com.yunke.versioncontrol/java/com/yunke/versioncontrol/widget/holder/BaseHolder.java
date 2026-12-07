package com.yunke.versioncontrol.widget.holder;
public abstract class BaseHolder {
    protected android.content.Context context;
    private Object data;
    private android.view.View mRootView;

    public BaseHolder(android.content.Context p1)
    {
        this.context = p1;
        android.view.View v1_1 = this.initView();
        this.mRootView = v1_1;
        v1_1.setTag(this);
        return;
    }

    public Object getData()
    {
        return this.data;
    }

    public android.view.View getRootView()
    {
        return this.mRootView;
    }

    public abstract android.view.View initView();

    public abstract void refreshView(Object p0);

    public void setData(Object p1)
    {
        this.data = p1;
        this.refreshView(p1);
        return;
    }
}
