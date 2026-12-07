package com.yunke.helper.ui;
public class WechatHelperAdapter extends androidx.viewpager2.adapter.FragmentStateAdapter {
    private java.util.List a;

    public WechatHelperAdapter(androidx.fragment.app.FragmentActivity p1, java.util.List p2)
    {
        super(p1);
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        super.a = v1_2;
        v1_2.addAll(p2);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p2)
    {
        return ((androidx.fragment.app.Fragment) this.a.get(p2));
    }

    public int getItemCount()
    {
        return this.a.size();
    }
}
