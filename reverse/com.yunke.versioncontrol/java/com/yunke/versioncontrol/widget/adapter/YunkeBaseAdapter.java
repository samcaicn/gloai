package com.yunke.versioncontrol.widget.adapter;
public abstract class YunkeBaseAdapter extends android.widget.BaseAdapter {
    private static final int ITEM_LIST_VIEW = 1;
    protected android.content.Context context;
    private java.util.List list;

    public YunkeBaseAdapter(java.util.List p1, android.content.Context p2)
    {
        this.list = p1;
        this.context = p2;
        return;
    }

    public int getCount()
    {
        int v0_0 = this.list;
        if (v0_0 != 0) {
            return v0_0.size();
        } else {
            return 0;
        }
    }

    public abstract com.yunke.versioncontrol.widget.holder.BaseHolder getHolder(int p0);

    public Object getItem(int p3)
    {
        java.util.List v0_0 = this.list;
        if ((v0_0 != null) && ((!v0_0.isEmpty()) && ((p3 >= null) && (p3 < this.list.size())))) {
            return this.list.get(p3);
        } else {
            return 0;
        }
    }

    public long getItemId(int p3)
    {
        return ((long) p3);
    }

    public int getItemViewType(int p1)
    {
        return 1;
    }

    public android.view.View getView(int p1, android.view.View p2, android.view.ViewGroup p3)
    {
        p3 = this.getItem(p1);
        if (p3 != null) {
            android.view.View v1_7;
            if (p2 != null) {
                v1_7 = ((com.yunke.versioncontrol.widget.holder.BaseHolder) p2.getTag());
            } else {
                v1_7 = this.getHolder(p1);
            }
            if (v1_7 == null) {
                return new android.view.View(this.context);
            } else {
                v1_7.setData(p3);
                return v1_7.getRootView();
            }
        } else {
            return new android.view.View(this.context);
        }
    }

    public int getViewTypeCount()
    {
        return 1;
    }
}
