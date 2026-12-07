package com.yunke.lib_common.tablayout;
public final class OnGlobalLayoutListener implements android.view.ViewTreeObserver$OnGlobalLayoutListener {
    private com.google.android.material.tabs.TabLayout mTabLayout;

    public OnGlobalLayoutListener(com.google.android.material.tabs.TabLayout p1)
    {
        p1.getClass();
        this.mTabLayout = p1;
        return;
    }

    public final com.google.android.material.tabs.TabLayout getMTabLayout()
    {
        return this.mTabLayout;
    }

    public void onGlobalLayout()
    {
        this.mTabLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int v0_3 = this.mTabLayout.getTabCount();
        int v2 = 0;
        while (v2 < v0_3) {
            com.google.android.material.tabs.TabLayout$TabView v3_1 = this.mTabLayout.getTabAt(v2);
            if (v3_1 != null) {
                com.google.android.material.tabs.TabLayout$TabView v3_2 = v3_1.view;
                if (v3_2 != null) {
                    v3_2.setLongClickable(0);
                }
            }
            com.google.android.material.tabs.TabLayout$TabView v3_4 = this.mTabLayout.getTabAt(v2);
            if (v3_4 != null) {
                com.google.android.material.tabs.TabLayout$TabView v3_5 = v3_4.view;
                if (v3_5 != null) {
                    v3_5.setTooltipText(0);
                }
            }
            v2++;
        }
        return;
    }

    public final void setMTabLayout(com.google.android.material.tabs.TabLayout p1)
    {
        p1.getClass();
        this.mTabLayout = p1;
        return;
    }
}
