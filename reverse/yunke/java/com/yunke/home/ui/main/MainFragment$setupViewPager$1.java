package com.yunke.home.ui.main;
public final class MainFragment$setupViewPager$1 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    public final synthetic com.yunke.home.ui.main.MainFragment a;

    public MainFragment$setupViewPager$1(com.yunke.home.ui.main.MainFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onPageSelected(int p4)
    {
        super.onPageSelected(p4);
        String v1_1 = new StringBuilder();
        v1_1.append("ViewPager2 page selected: ");
        v1_1.append(p4);
        Object[] v2_0 = new Object[0];
        timber.log.Timber.a.a(v1_1.toString(), v2_0);
        if (p4 == 0) {
            ((com.yunke.home.databinding.ActivityMainBinding) this.a.getVb()).navView.setSelectedItemId(com.yunke.home.R$id.navigation_quick_broadcasting_router);
            return;
        } else {
            if (p4 == 1) {
                ((com.yunke.home.databinding.ActivityMainBinding) this.a.getVb()).navView.setSelectedItemId(com.yunke.home.R$id.navigation_home_live_streaming_assistan);
                return;
            } else {
                if (p4 == 2) {
                    ((com.yunke.home.databinding.ActivityMainBinding) this.a.getVb()).navView.setSelectedItemId(com.yunke.home.R$id.navigation_home_mine);
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
