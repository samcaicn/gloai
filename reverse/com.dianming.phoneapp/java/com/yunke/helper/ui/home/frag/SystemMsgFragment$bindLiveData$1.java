package com.yunke.helper.ui.home.frag;
final class SystemMsgFragment$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.home.frag.SystemMsgFragment a;

    SystemMsgFragment$bindLiveData$1(com.yunke.helper.ui.home.frag.SystemMsgFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p6)
    {
        androidx.fragment.app.FragmentActivity v6_10;
        if (p6 != null) {
            v6_10 = com.yunke.helper.ui.home.frag.SystemMsgFragment$bindLiveData$1$WhenMappings.a[p6.ordinal()];
        } else {
            v6_10 = -1;
        }
        String v2_0 = 0;
        if (v6_10 == 1) {
            com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel.c(com.yunke.helper.ui.home.frag.SystemMsgFragment.p(this.a), 0, 1, 0);
            return;
        } else {
            if (v6_10 == 2) {
                androidx.fragment.app.FragmentActivity v6_4 = com.yunke.helper.ui.home.frag.SystemMsgFragment.n(this.a);
                if (v6_4 != null) {
                    v2_0 = v6_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_0.srlRefresh.setRefreshing(1);
                return;
            } else {
                if (v6_10 == 3) {
                    androidx.fragment.app.FragmentActivity v6_8 = com.yunke.helper.ui.home.frag.SystemMsgFragment.n(this.a);
                    if (v6_8 != null) {
                        v2_0 = v6_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.srlRefresh.setRefreshing(0);
                    return;
                } else {
                    if (v6_10 == 4) {
                        androidx.fragment.app.FragmentActivity v6_12 = com.yunke.helper.ui.home.frag.SystemMsgFragment.n(this.a);
                        if (v6_12 != null) {
                            v2_0 = v6_12;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2_0.srlRefresh.setRefreshing(0);
                        return;
                    } else {
                        if (v6_10 == 5) {
                            androidx.fragment.app.FragmentActivity v6_15 = com.yunke.helper.ui.home.frag.SystemMsgFragment.n(this.a);
                            if (v6_15 != null) {
                                v2_0 = v6_15;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2_0.srlRefresh.setRefreshing(0);
                            androidx.fragment.app.FragmentActivity v6_18 = this.a.requireActivity();
                            android.content.Intent v0_3 = new android.content.Intent(this.a.requireActivity(), com.yunke.helper.service.BackgroundRefreshService);
                            v0_3.putExtra("configType", 1);
                            v6_18.startService(v0_3);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.helper.utils.LiveDataStatus) p1));
        return;
    }
}
