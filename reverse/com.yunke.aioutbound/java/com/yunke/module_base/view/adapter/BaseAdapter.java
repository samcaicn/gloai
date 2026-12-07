package com.yunke.module_base.view.adapter;
public abstract class BaseAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private com.yunke.lib_common.listener.OnItemClickListener mItemListener;
    private com.yunke.lib_common.listener.OnItemClickListener mItemTouchListener;
    private java.util.List mList;

    public BaseAdapter()
    {
        this.mList = new java.util.ArrayList();
        return;
    }

    public static synthetic kotlin.Unit d(com.yunke.lib_common.listener.OnItemClickListener p0, com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p1, int p2, com.yunke.module_base.view.adapter.BaseAdapter p3)
    {
        return com.yunke.module_base.view.adapter.BaseAdapter.onBindViewHolder$lambda$0$0(p0, p1, p2, p3);
    }

    public static synthetic kotlin.Unit e(com.yunke.lib_common.listener.OnItemClickListener p0, com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p1, int p2, com.yunke.module_base.view.adapter.BaseAdapter p3)
    {
        return com.yunke.module_base.view.adapter.BaseAdapter.onBindViewHolder$lambda$1$0(p0, p1, p2, p3);
    }

    private static final kotlin.Unit onBindViewHolder$lambda$0$0(com.yunke.lib_common.listener.OnItemClickListener p0, com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p1, int p2, com.yunke.module_base.view.adapter.BaseAdapter p3)
    {
        android.view.View v1_1 = p1.itemView;
        v1_1.getClass();
        p0.onItemClick(v1_1, p2, p3.getMList().get(p2));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit onBindViewHolder$lambda$1$0(com.yunke.lib_common.listener.OnItemClickListener p0, com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p1, int p2, com.yunke.module_base.view.adapter.BaseAdapter p3)
    {
        android.view.View v1_1 = p1.itemView;
        v1_1.getClass();
        p0.onItemClick(v1_1, p2, p3.getMList().get(p2));
        return kotlin.Unit.INSTANCE;
    }

    public void addData(int p2, Object p3)
    {
        this.getMList().add(p2, p3);
        this.notifyItemChanged(p2);
        return;
    }

    public void addData(Object p2)
    {
        this.addData(this.getMList().size(), p2);
        return;
    }

    public void addData(java.util.List p3)
    {
        p3.getClass();
        int v0_1 = this.getMList().size();
        this.getMList().addAll(((java.util.Collection) p3));
        if (v0_1 <= 0) {
            this.notifyDataSetChanged();
            return;
        } else {
            this.notifyItemRangeChanged(v0_1, this.getMList().size());
            return;
        }
    }

    public void clearAllData()
    {
        this.getMList().clear();
        this.notifyDataSetChanged();
        return;
    }

    public Object getItem(int p2)
    {
        if ((p2 < 0) || (p2 >= this.getMList().size())) {
            return 0;
        } else {
            return this.getMList().get(p2);
        }
    }

    public int getItemCount()
    {
        return this.getMList().size();
    }

    public android.view.LayoutInflater getLayoutInflater(android.view.ViewGroup p1)
    {
        p1.getClass();
        android.view.LayoutInflater v0_1 = android.view.LayoutInflater.from(p1.getContext());
        v0_1.getClass();
        return v0_1;
    }

    public java.util.List getList()
    {
        return this.getMList();
    }

    public final com.yunke.lib_common.listener.OnItemClickListener getMItemListener()
    {
        return this.mItemListener;
    }

    public java.util.List getMList()
    {
        return this.mList;
    }

    public final void moveItem(int p3, int p4)
    {
        this.getList().add(p4, this.getList().remove(p3));
        this.notifyItemMoved(p3, p4);
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder) p1), p2);
        return;
    }

    public void onBindViewHolder(com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p9, int p10)
    {
        p9.getClass();
        com.yunke.lib_common.listener.OnItemClickListener v1_0 = this.mItemListener;
        if (v1_0 != null) {
            com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(p9.itemView, new hn(v1_0, p9, p10, this, 0));
        }
        com.yunke.lib_common.listener.OnItemClickListener v1_1 = this.mItemTouchListener;
        if (v1_1 != null) {
            com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(p9.itemView, new hn(v1_1, p9, p10, this, 1));
        }
        p9.bindData(this.getMList().get(p10), p10);
        return;
    }

    public void removeData(Object p2)
    {
        this.getMList().remove(p2);
        this.notifyDataSetChanged();
        return;
    }

    public void setData(int p2, Object p3)
    {
        if (p3 != null) {
            this.getMList().set(p2, p3);
            this.notifyItemChanged(p2);
        }
        return;
    }

    public void setList(Boolean p2, java.util.List p3)
    {
        p3.getClass();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, Boolean.TRUE)) {
            this.addData(p3);
            return;
        } else {
            this.setList(p3);
            return;
        }
    }

    public void setList(java.util.List p2)
    {
        p2.getClass();
        this.getMList().clear();
        this.getMList().addAll(((java.util.Collection) p2));
        this.notifyDataSetChanged();
        return;
    }

    public final void setMItemListener(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        this.mItemListener = p1;
        return;
    }

    public void setMList(java.util.List p1)
    {
        p1.getClass();
        this.mList = p1;
        return;
    }

    public final void setOnItemAnimListener(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        this.mItemTouchListener = p1;
        return;
    }

    public final void setOnItemClickListener(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        this.mItemListener = p1;
        return;
    }
}
