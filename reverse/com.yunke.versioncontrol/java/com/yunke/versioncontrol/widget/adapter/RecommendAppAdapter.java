package com.yunke.versioncontrol.widget.adapter;
public class RecommendAppAdapter extends com.yunke.versioncontrol.widget.adapter.YunkeBaseAdapter {

    public RecommendAppAdapter(java.util.List p1, android.content.Context p2)
    {
        super(p1, p2);
        return;
    }

    public com.yunke.versioncontrol.widget.holder.BaseHolder getHolder(int p2)
    {
        return new com.yunke.versioncontrol.widget.holder.RecommendAppHolder(this.context);
    }
}
