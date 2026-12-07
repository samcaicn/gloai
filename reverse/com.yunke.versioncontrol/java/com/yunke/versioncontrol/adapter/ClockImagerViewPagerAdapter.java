package com.yunke.versioncontrol.adapter;
public class ClockImagerViewPagerAdapter extends A0.a {
    private com.yunke.versioncontrol.adapter.ClockImagerViewPagerAdapter$ImageOnClickListener listener;
    private int mChildCount;
    private final android.content.Context mContext;
    public java.util.ArrayList mData;

    public ClockImagerViewPagerAdapter(android.content.Context p2)
    {
        this.mData = new java.util.ArrayList();
        this.mChildCount = 0;
        this.mContext = p2;
        return;
    }

    public static synthetic com.yunke.versioncontrol.adapter.ClockImagerViewPagerAdapter$ImageOnClickListener access$000(com.yunke.versioncontrol.adapter.ClockImagerViewPagerAdapter p0)
    {
        return p0.listener;
    }

    public void destroyItem(android.view.ViewGroup p1, int p2, Object p3)
    {
        p1.removeView(((android.view.View) p3));
        return;
    }

    public int getCount()
    {
        return this.mData.size();
    }

    public int getItemPosition(Object p1)
    {
        return -2;
    }

    public Object instantiateItem(android.view.ViewGroup p2, int p3)
    {
        android.widget.ImageView v3_2 = ((android.widget.ImageView) this.mData.get(p3));
        v3_2.setOnClickListener(new com.yunke.versioncontrol.adapter.ClockImagerViewPagerAdapter$1(this));
        p2.addView(v3_2);
        return v3_2;
    }

    public boolean isViewFromObject(android.view.View p1, Object p2)
    {
        if (p1 != p2) {
            return 0;
        } else {
            return 1;
        }
    }

    public void notifyDataSetChanged()
    {
        this.mChildCount = this.getCount();
        super.notifyDataSetChanged();
        return;
    }

    public void setListener(com.yunke.versioncontrol.adapter.ClockImagerViewPagerAdapter$ImageOnClickListener p1)
    {
        this.listener = p1;
        return;
    }

    public void updateView(java.util.ArrayList p1)
    {
        this.mData = p1;
        this.notifyDataSetChanged();
        return;
    }
}
