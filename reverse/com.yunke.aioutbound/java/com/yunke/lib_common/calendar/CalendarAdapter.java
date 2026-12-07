package com.yunke.lib_common.calendar;
public final class CalendarAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private java.util.List mList;
    private final com.yunke.lib_common.listener.OnItemClickListener mListener;

    public CalendarAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.mListener = p1;
        this.mList = new java.util.ArrayList();
        return;
    }

    public int getItemCount()
    {
        return this.mList.size();
    }

    public final java.util.List getList()
    {
        return this.mList;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.lib_common.calendar.CalendarAdapter$ViewHolder) p1), p2);
        return;
    }

    public void onBindViewHolder(com.yunke.lib_common.calendar.CalendarAdapter$ViewHolder p1, int p2)
    {
        p1.getClass();
        p1.bindData(((com.yunke.lib_common.calendar.CalendarBean) this.mList.get(p2)), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.onCreateViewHolder(p1, p2);
    }

    public com.yunke.lib_common.calendar.CalendarAdapter$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.lib_common.databinding.ItemCalendarBinding v0_2 = com.yunke.lib_common.databinding.ItemCalendarBinding.inflate(android.view.LayoutInflater.from(p3.getContext()), p3, 0);
        v0_2.getClass();
        return new com.yunke.lib_common.calendar.CalendarAdapter$ViewHolder(p3, v0_2, this.mListener);
    }

    public final void setList(java.util.List p1)
    {
        p1.getClass();
        this.mList = p1;
        this.notifyDataSetChanged();
        return;
    }
}
