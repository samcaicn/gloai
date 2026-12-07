package com.yunke.helper.ui.tiktok;
public final class TokerHistoryActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic com.yunke.helper.ui.tiktok.TokerHistoryActivity a;

    TokerHistoryActivity$initViewPager$1(com.yunke.helper.ui.tiktok.TokerHistoryActivity p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p2)
    {
        if (p2 == null) {
            return new com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment();
        } else {
            if (p2 == 1) {
                return new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment();
            } else {
                if (p2 == 2) {
                    return new com.yunke.helper.ui.tiktok.fragment.XHSHistoryFragment();
                } else {
                    return new com.yunke.helper.ui.tiktok.fragment.PYQHistoryFragment();
                }
            }
        }
    }

    public int getItemCount()
    {
        return com.yunke.helper.ui.tiktok.TokerHistoryActivity.L(this.a).size();
    }
}
