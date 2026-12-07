package com.yunke.aioutbound.view.clue;
public final class ClueFollowActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private al1 activeChannelFragment;
    private final java.util.ArrayList tabViews;

    public ClueFollowActivity()
    {
        this.tabViews = new java.util.ArrayList();
        return;
    }

    public static final synthetic void access$updateTabState(com.yunke.aioutbound.view.clue.ClueFollowActivity p0, int p1)
    {
        p0.updateTabState(p1);
        return;
    }

    private final void buildTabs(java.util.List p9)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        qh0 v9_7 = ((Iterable) p9).iterator();
        while (v9_7.hasNext()) {
            com.yunke.lib_common.util.ToastUtils v2_2 = ((com.yunke.module_api.bean.SkbClueChannelBean) v9_7.next());
            void v3_3 = this.createChannelFragment(v2_2.getClueType());
            if (v3_3 != 0) {
                v0_1.add(v3_3);
                v1_1.add(v2_2.getName());
            }
        }
        if (!v0_1.isEmpty()) {
            androidx.viewpager2.widget.ViewPager2 v8_2 = ((com.yunke.aioutbound.databinding.ActivityClueFollowBinding) this.viewBinding());
            if (v8_2 != null) {
                androidx.viewpager2.widget.ViewPager2 v8_3 = v8_2.viewPager2;
                if (v8_3 != null) {
                    v8_3.setAdapter(new ah0(this, v0_1));
                }
            }
            androidx.viewpager2.widget.ViewPager2 v8_5 = ((com.yunke.aioutbound.databinding.ActivityClueFollowBinding) this.viewBinding());
            if (v8_5 != null) {
                androidx.viewpager2.widget.ViewPager2 v8_6 = v8_5.viewPager2;
                if (v8_6 != null) {
                    v8_6.registerOnPageChangeCallback(new qh0(this));
                }
            }
            this.setupTabBar(v1_1);
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "暂无线索渠道权限", 0, 4, 0);
            this.finish();
            return;
        }
    }

    private final androidx.fragment.app.Fragment createChannelFragment(int p1)
    {
        if (p1 == 3) {
            com.yunke.aioutbound.view.clue.SkbFollowFragment v0_2 = new com.yunke.aioutbound.view.clue.JingFollowFragment;
            v0_2();
            return v0_2;
        } else {
            if (p1 == 4) {
                com.yunke.aioutbound.view.clue.SkbFollowFragment v0_4 = new com.yunke.aioutbound.view.clue.SkbFollowFragment;
                v0_4();
                return v0_4;
            } else {
                return 0;
            }
        }
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.clue.ClueFollowActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.clue.ClueFollowActivity.setupTabBar$lambda$0$0(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.clue.ClueFollowActivity p0)
    {
        return com.yunke.aioutbound.view.clue.ClueFollowActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.clue.ClueFollowActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.clue.ClueFollowActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.clue.ClueFollowActivity p0)
    {
        kotlin.Unit v0_1 = p0.activeChannelFragment;
        if (v0_1 != null) {
            v0_1.a();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.clue.ClueFollowActivity p0, java.util.List p1)
    {
        p1.getClass();
        p0.buildTabs(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final void setupTabBar(java.util.List p9)
    {
        android.widget.LinearLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityClueFollowBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.LinearLayout v0_2 = v0_1.tabBar;
            if (v0_2 != null) {
                v0_2.removeAllViews();
                this.tabViews.clear();
                java.util.Iterator v9_1 = ((Iterable) p9).iterator();
                int v2_0 = 0;
                while (v9_1.hasNext()) {
                    com.yunke.lib_common.listener.ViewClick v3_1 = v9_1.next();
                    int v4 = (v2_0 + 1);
                    if (v2_0 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.yunke.lib_common.listener.ViewClick v3_2 = ((String) v3_1);
                    com.yunke.aioutbound.databinding.ItemClueFollowTabBinding v5_1 = com.yunke.aioutbound.databinding.ItemClueFollowTabBinding.inflate(this.getLayoutInflater(), v0_2, 0);
                    v5_1.getClass();
                    v5_1.tvTab.setText(v3_2);
                    com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v5_1.getRoot(), new ph0(this, v2_0, 0));
                    v0_2.addView(v5_1.getRoot());
                    this.tabViews.add(v5_1);
                    v2_0 = v4;
                }
                this.updateTabState(0);
            }
        }
        return;
    }

    private static final kotlin.Unit setupTabBar$lambda$0$0(com.yunke.aioutbound.view.clue.ClueFollowActivity p1, int p2)
    {
        kotlin.Unit v1_2 = ((com.yunke.aioutbound.databinding.ActivityClueFollowBinding) p1.viewBinding());
        if (v1_2 != null) {
            kotlin.Unit v1_3 = v1_2.viewPager2;
            if (v1_3 != null) {
                v1_3.setCurrentItem(p2, 0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void updateTabState(int p11)
    {
        int v0_1 = fn0.a(this, com.yunke.lib_common.R$color.app_theme_color);
        int v1_1 = fn0.a(this, un3.clue_follow_tab_normal);
        java.util.ArrayList v10_1 = this.tabViews;
        int v2 = v10_1.size();
        int v4_0 = 0;
        int v5 = 0;
        while (v5 < v2) {
            android.view.View v6_0 = v10_1.get(v5);
            v5++;
            int v7 = (v4_0 + 1);
            if (v4_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v4_1;
            android.view.View v6_1 = ((com.yunke.aioutbound.databinding.ItemClueFollowTabBinding) v6_0);
            if (v4_0 != p11) {
                v4_1 = 0;
            } else {
                v4_1 = 1;
            }
            int v9_0;
            if (v4_1 == 0) {
                v9_0 = v1_1;
            } else {
                v9_0 = v0_1;
            }
            int v4_2;
            v6_1.tvTab.setTextColor(v9_0);
            v6_1.tvTab.setTypeface(0, v4_1);
            if (v4_1 == 0) {
                v4_2 = 4;
            } else {
                v4_2 = 0;
            }
            v6_1.viewIndicator.setVisibility(v4_2);
            v4_0 = v7;
        }
        return;
    }

    public final void clearActiveChannelFragment(al1 p2)
    {
        p2.getClass();
        if (this.activeChannelFragment == p2) {
            this.activeChannelFragment = 0;
        }
        return;
    }

    public void initData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            com.yunke.aioutbound.view.clue.ClueFollowViewModel v1_4 = this.getString(com.yunke.lib_common.R$string.outbound_clue);
            v1_4.getClass();
            v0_0.setTitleText(v1_4);
        }
        int v0_3 = this.getToolBarView();
        if (v0_3 != 0) {
            v0_3.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.clue.ClueFollowViewModel v1_2 = ((com.yunke.aioutbound.view.clue.ClueFollowViewModel) this.viewModel());
        if (v1_2 != null) {
            v1_2.setContext(this);
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, new sh0(2, 0), new rh0(v1_2, 0), new rh0(v1_2, 1), 1, "加载中...", 0, 0, 32, 0);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public final void onSelectionBarChanged(boolean p4)
    {
        long v0_1 = ((com.yunke.aioutbound.databinding.ActivityClueFollowBinding) this.viewBinding());
        if (v0_1 != 0) {
            long v0_3 = v0_1.ibFilter;
            if (v0_3 != 0) {
                android.view.ViewPropertyAnimator v3_4;
                int v1_0 = this.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_56);
                android.view.ViewPropertyAnimator v3_2 = this.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_16);
                if (p4 == null) {
                    v3_4 = 0;
                } else {
                    v3_4 = (- ((float) (v3_2 + v1_0)));
                }
                v0_3.animate().translationY(v3_4).setDuration(200).start();
            }
        }
        return;
    }

    public final void setActiveChannelFragment(al1 p1)
    {
        p1.getClass();
        this.activeChannelFragment = p1;
        return;
    }

    public void setListener()
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityClueFollowBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.ibFilter;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v1_2, new f(this, 16));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.clue.ClueFollowViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(2, new j0(this, 23)));
            }
        }
        return;
    }
}
