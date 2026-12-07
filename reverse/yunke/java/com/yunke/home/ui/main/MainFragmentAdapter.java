package com.yunke.home.ui.main;
public final class MainFragmentAdapter extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public static final com.yunke.home.ui.main.MainFragmentAdapter$Companion Companion;

    static MainFragmentAdapter()
    {
        com.yunke.home.ui.main.MainFragmentAdapter.Companion = new com.yunke.home.ui.main.MainFragmentAdapter$Companion(0);
        return;
    }

    public MainFragmentAdapter(androidx.fragment.app.Fragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        super(p2);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p3)
    {
        if (p3 == null) {
            IllegalArgumentException v2_0 = new com.yunke.home.ui.main.router.HomeFragment;
            v2_0();
            return v2_0;
        } else {
            if (p3 == 1) {
                IllegalArgumentException v2_4 = new com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment;
                v2_4();
                return v2_4;
            } else {
                if (p3 != 2) {
                    IllegalArgumentException v2_1 = new IllegalArgumentException;
                    StringBuilder v0_1 = new StringBuilder();
                    v0_1.append("Invalid position: ");
                    v0_1.append(p3);
                    v2_1(v0_1.toString());
                    throw v2_1;
                } else {
                    IllegalArgumentException v2_2 = new com.yunke.home.ui.main.mine.MineFragment;
                    v2_2();
                    return v2_2;
                }
            }
        }
    }

    public int getItemCount()
    {
        return 3;
    }
}
