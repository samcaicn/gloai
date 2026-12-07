package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class FollowInformationViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int c = 8;
    private androidx.lifecycle.MutableLiveData b;

    static FollowInformationViewModel()
    {
        return;
    }

    public FollowInformationViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel p1, int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, Integer p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p3 = "";
        }
        if ((p12 & 4) != 0) {
            p4 = "";
        }
        if ((p12 & 8) != 0) {
            p5 = "";
        }
        if ((p12 & 16) != 0) {
            p6 = "";
        }
        if ((p12 & 32) != 0) {
            p7 = "";
        }
        if ((p12 & 512) != 0) {
            p11 = Integer.valueOf(0);
        }
        p1.c(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.b;
    }

    public final void b(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void c(int p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, Integer p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "salesProgressId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "salesProgressStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "contactResultsId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "contactResultsStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "friendWxId");
        int v1_5 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel v2_1 = new com.yunke.repository.body.AddressBookFriendInfoBody();
        v2_1.setUserWxId(p17);
        v2_1.setFriendWxId(p18);
        if (p10 == 1) {
            v2_1.setSalesProgressId(p11);
        } else {
            if (p10 == 2) {
                v2_1.setContactResultsId(p13);
            } else {
                if (p10 == 3) {
                    v2_1.setRemark(p15);
                }
            }
        }
        v2_1.setCommunicationTime(com.yunke.common.utils.e.d(new java.util.Date()));
        v2_1.setStar(p19);
        v1_5.f2(v2_1).enqueue(new com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel$updateFriendInfo$2(p10, this, p12, p16, p17, p18, p14, p15));
        return;
    }
}
