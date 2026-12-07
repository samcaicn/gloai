package com.yunke.aioutbound.view.skb;
public final class SkbEntryActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements rb4 {
    private int currentTab;
    private final java.util.ArrayList fragmentList;
    private boolean hasPermission;

    public SkbEntryActivity()
    {
        this.fragmentList = new java.util.ArrayList();
        return;
    }

    public static synthetic void l(com.yunke.aioutbound.view.skb.SkbEntryActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.skb.SkbEntryActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.skb.SkbEntryActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.skb.SkbEntryActivity.setListener$lambda$0(p0, p1);
        return;
    }

    private final void onTabClick()
    {
        if (this.currentTab != 0) {
            this.currentTab = 0;
            int v0_5 = ((com.yunke.aioutbound.databinding.ActivitySkbEntryBinding) this.viewBinding());
            if (v0_5 != 0) {
                int v0_6 = v0_5.viewPager2;
                if (v0_6 != 0) {
                    v0_6.setCurrentItem(0, 0);
                }
            }
            android.widget.ImageView v3_2 = ((com.yunke.aioutbound.databinding.ActivitySkbEntryBinding) this.viewBinding());
            if (v3_2 != null) {
                android.widget.ImageView v3_3 = v3_2.imgClueTab;
                if (v3_3 != null) {
                    v3_3.setImageResource(ep3.ic_clue_tab1);
                }
            }
        } else {
            this.currentTab = 1;
            androidx.viewpager2.widget.ViewPager2 v2_1 = ((com.yunke.aioutbound.databinding.ActivitySkbEntryBinding) this.viewBinding());
            if (v2_1 != null) {
                androidx.viewpager2.widget.ViewPager2 v2_2 = v2_1.viewPager2;
                if (v2_2 != null) {
                    v2_2.setCurrentItem(1, 0);
                }
            }
            android.widget.ImageView v3_5 = ((com.yunke.aioutbound.databinding.ActivitySkbEntryBinding) this.viewBinding());
            if (v3_5 != null) {
                android.widget.ImageView v3_6 = v3_5.imgClueTab;
                if (v3_6 != null) {
                    v3_6.setImageResource(ep3.ic_clue_tab2);
                    return;
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.skb.SkbEntryActivity p0, android.view.View p1)
    {
        p0.onBackPressed();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.skb.SkbEntryActivity p0, android.view.View p1)
    {
        p0.onTabClick();
        return;
    }

    public void initData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            v0_0.setTitleText("搜客宝");
        }
        int v0_7 = this.getToolBarView();
        if (v0_7 != 0) {
            v0_7.setMenuLayoutVisibility(8);
        }
        int v0_2 = new com.yunke.aioutbound.view.skb.SkbWebFragment();
        v0_2.b = this;
        this.fragmentList.add(v0_2);
        this.fragmentList.add(new com.yunke.aioutbound.view.skb.SkbListFragment());
        int v0_5 = new ah0(this, this.fragmentList);
        androidx.viewpager2.widget.ViewPager2 v1_5 = ((com.yunke.aioutbound.databinding.ActivitySkbEntryBinding) this.viewBinding());
        if (v1_5 != null) {
            androidx.viewpager2.widget.ViewPager2 v1_6 = v1_5.viewPager2;
            if (v1_6 != null) {
                v1_6.setAdapter(v0_5);
            }
        }
        androidx.viewpager2.widget.ViewPager2 v2_2 = ((com.yunke.aioutbound.databinding.ActivitySkbEntryBinding) this.viewBinding());
        if (v2_2 != null) {
            androidx.viewpager2.widget.ViewPager2 v2_3 = v2_2.viewPager2;
            if (v2_3 != null) {
                v2_3.setUserInputEnabled(0);
            }
        }
        return;
    }

    public void onPermissionResult(boolean p1)
    {
        this.hasPermission = p1;
        return;
    }

    public void setListener()
    {
        android.widget.ImageView v0_4 = ((com.yunke.aioutbound.databinding.ActivitySkbEntryBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.ImageView v0_5 = v0_4.imgBack;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new ua4(this, 0));
            }
        }
        android.widget.ImageView v0_2 = ((com.yunke.aioutbound.databinding.ActivitySkbEntryBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.ImageView v0_3 = v0_2.imgClueTab;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new ua4(this, 1));
            }
        }
        return;
    }
}
