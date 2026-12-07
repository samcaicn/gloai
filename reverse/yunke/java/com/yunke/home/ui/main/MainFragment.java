package com.yunke.home.ui.main;
public final class MainFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public com.yunke.home.ui.main.MainFragmentAdapter b;

    public MainFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.MainViewModel), new com.yunke.home.ui.main.MainFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.main.MainFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.main.MainFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    public static final boolean B(com.yunke.home.ui.main.MainFragment p3, android.view.MenuItem p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        int v4_2 = p4.getItemId();
        if (v4_2 != com.yunke.home.R$id.navigation_quick_broadcasting_router) {
            if (v4_2 != com.yunke.home.R$id.navigation_home_live_streaming_assistan) {
                if (v4_2 != com.yunke.home.R$id.navigation_home_mine) {
                    return 0;
                } else {
                    ((com.yunke.home.databinding.ActivityMainBinding) p3.getVb()).viewPager.setCurrentItem(2, 0);
                    return 1;
                }
            } else {
                ((com.yunke.home.databinding.ActivityMainBinding) p3.getVb()).viewPager.setCurrentItem(1, 0);
                return 1;
            }
        } else {
            ((com.yunke.home.databinding.ActivityMainBinding) p3.getVb()).viewPager.setCurrentItem(0, 0);
            return 1;
        }
    }

    public static synthetic boolean z(com.yunke.home.ui.main.MainFragment p0, android.view.MenuItem p1)
    {
        return com.yunke.home.ui.main.MainFragment.B(p0, p1);
    }

    public final void A()
    {
        ((com.yunke.home.databinding.ActivityMainBinding) this.getVb()).navView.setItemIconTintList(0);
        ((com.yunke.home.databinding.ActivityMainBinding) this.getVb()).navView.setOnItemSelectedListener(new com.yunke.home.ui.main.a(this));
        return;
    }

    public final void C()
    {
        this.b = new com.yunke.home.ui.main.MainFragmentAdapter(this);
        ((com.yunke.home.databinding.ActivityMainBinding) this.getVb()).viewPager.setAdapter(this.b);
        ((com.yunke.home.databinding.ActivityMainBinding) this.getVb()).viewPager.setUserInputEnabled(0);
        ((com.yunke.home.databinding.ActivityMainBinding) this.getVb()).viewPager.setOffscreenPageLimit(2);
        ((com.yunke.home.databinding.ActivityMainBinding) this.getVb()).viewPager.registerOnPageChangeCallback(new com.yunke.home.ui.main.MainFragment$setupViewPager$1(this));
        return;
    }

    public void onDestroyView()
    {
        this.b = 0;
        super.onDestroyView();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.C();
        this.A();
        return;
    }
}
