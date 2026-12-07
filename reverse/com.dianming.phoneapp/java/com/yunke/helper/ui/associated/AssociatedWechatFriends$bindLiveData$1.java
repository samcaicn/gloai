package com.yunke.helper.ui.associated;
final class AssociatedWechatFriends$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.associated.AssociatedWechatFriends a;

    AssociatedWechatFriends$bindLiveData$1(com.yunke.helper.ui.associated.AssociatedWechatFriends p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p6)
    {
        com.yunke.view.PTRefresh v6_10;
        if (p6 != null) {
            v6_10 = com.yunke.helper.ui.associated.AssociatedWechatFriends$bindLiveData$1$WhenMappings.a[p6.ordinal()];
        } else {
            v6_10 = -1;
        }
        com.yunke.view.PTRefresh v2 = 0;
        if (v6_10 == 1) {
            com.yunke.helper.ui.associated.viewModel.AssociatedViewModel.c(com.yunke.helper.ui.associated.AssociatedWechatFriends.P(this.a), 0, 1, 0);
            return;
        } else {
            if (v6_10 == 2) {
                com.yunke.view.PTRefresh v6_4 = com.yunke.helper.ui.associated.AssociatedWechatFriends.M(this.a);
                if (v6_4 != null) {
                    v2 = v6_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.srlRefresh.setRefreshing(1);
                return;
            } else {
                if (v6_10 == 3) {
                    com.yunke.view.PTRefresh v6_8 = com.yunke.helper.ui.associated.AssociatedWechatFriends.M(this.a);
                    if (v6_8 != null) {
                        v2 = v6_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlRefresh.setRefreshing(0);
                    return;
                } else {
                    if (v6_10 == 4) {
                        com.yunke.view.PTRefresh v6_12 = com.yunke.helper.ui.associated.AssociatedWechatFriends.M(this.a);
                        if (v6_12 != null) {
                            v2 = v6_12;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlRefresh.setRefreshing(0);
                        return;
                    } else {
                        return;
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
