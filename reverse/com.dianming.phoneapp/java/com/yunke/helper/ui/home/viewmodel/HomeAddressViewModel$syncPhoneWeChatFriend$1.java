package com.yunke.helper.ui.home.viewmodel;
public final class HomeAddressViewModel$syncPhoneWeChatFriend$1 extends com.yunke.net.a {
    final synthetic long a;
    final synthetic com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel b;

    HomeAddressViewModel$syncPhoneWeChatFriend$1(long p1, com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel p3)
    {
        this.a = p1;
        this.b = p3;
        return;
    }

    public void a(com.yunke.common.net.entity.SyncTimeFriendDataListEntity p5)
    {
        super.onError(p5);
        if (p5 != null) {
            Integer v0_8 = com.yunke.util.GsonUtils.a.d(p5.getMessage());
            String v1_3 = new StringBuilder();
            v1_3.append("syncPhoneWeChatFriend------onError  -----");
            v1_3.append(v0_8);
            com.yunke.util.j.c("wxz", v1_3.toString());
        }
        Integer v0_1 = this.a;
        if (v0_1 <= 0) {
            if ((p5 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p5.getMessage(), "暂时没有需要同步的数据"))) {
                this.b.g().setValue(Integer.valueOf(2));
            }
            return;
        } else {
            this.b.n(v0_1);
            this.b.g().setValue(Integer.valueOf(1));
            return;
        }
    }

    public void b(com.yunke.common.net.entity.SyncTimeFriendDataListEntity p8)
    {
        if (p8 != null) {
            com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v3_17 = com.yunke.util.GsonUtils.a.d(p8.getData());
            long v4_5 = new StringBuilder();
            v4_5.append("syncPhoneWeChatFriend------");
            v4_5.append(v3_17);
            com.yunke.util.j.c("wxz", v4_5.toString());
            if (this.a <= 0) {
                if ((!p8.getMessage().equals("暂时没有需要同步的数据")) && (p8.getSyncTime() != null)) {
                    com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v3_6 = p8.getSyncTime();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "body.syncTime");
                    if (v3_6.longValue() > 0) {
                        com.yunke.util.j.c("wxz", "syncPhoneWeChatFriend------上次同步成功，使用这次时间，不用取调上次的数据");
                        com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v3_10 = p8.getSyncTime();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "body.syncTime");
                        com.yunke.common.utils.b0.r("key_phone_sync_time", v3_10.longValue());
                        com.yunke.util.LogUtils.a.c("-------保存一下时间");
                        com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v3_13 = this.b;
                        Long v8_2 = p8.getSyncTime();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "body.syncTime");
                        v3_13.n(v8_2.longValue());
                        Integer v0_2;
                        com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel v3_16 = this.b.d();
                        Long v8_8 = new StringBuilder();
                        v8_8.append("syncPhoneWeChatFriend------currentTime ");
                        v8_8.append(v3_16);
                        com.yunke.util.j.c("wxz", v8_8.toString());
                        Long v8_11 = this.b.g();
                        if (this.b.d() <= 0) {
                            v0_2 = 2;
                        } else {
                            v0_2 = 1;
                        }
                        v8_11.setValue(Integer.valueOf(v0_2));
                        return;
                    }
                }
                this.b.n(0);
            } else {
                com.yunke.util.j.c("wxz", "syncPhoneWeChatFriend------次同步失败，用上次的");
                com.yunke.util.LogUtils.a.c("-------上次同步失败，用上次的");
                this.b.n(this.a);
            }
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.SyncTimeFriendDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        String v3_8 = p4.getMessage();
        Integer v4_7 = new StringBuilder();
        v4_7.append("syncPhoneWeChatFriend------onFailure  -----");
        v4_7.append(v3_8);
        com.yunke.util.j.c("wxz", v4_7.toString());
        String v3_2 = this.a;
        if (v3_2 <= 0) {
            this.b.g().setValue(Integer.valueOf(2));
            com.yunke.helper.util.f.a("网络错误，同步失败！");
            return;
        } else {
            this.b.n(v3_2);
            this.b.g().setValue(Integer.valueOf(1));
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.SyncTimeFriendDataListEntity) p1));
        return;
    }
}
