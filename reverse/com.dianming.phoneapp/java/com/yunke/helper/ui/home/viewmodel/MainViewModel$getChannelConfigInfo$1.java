package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$getChannelConfigInfo$1 extends com.yunke.net.a {

    MainViewModel$getChannelConfigInfo$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        super.onError(p4);
        kotlin.jvm.internal.Intrinsics.checkNotNull(p4);
        String v4_3 = p4.getMessage();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("------当前登录企业不是渠道2222222");
        v1_1.append(v4_3);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        com.yunke.util.j.c("wxz", "---当前登录企业不是渠道2222222---");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        if ((android.text.TextUtils.isEmpty(p3.getMessage())) || (!kotlin.jvm.internal.Intrinsics.areEqual("未知渠道", p3.getMessage()))) {
            if (p3.getData() != null) {
                com.yunke.common.net.d.q(((com.yunke.common.net.entity.ChannelConfigInfoEntity) p3.getData()).getUserAgreement(), ((com.yunke.common.net.entity.ChannelConfigInfoEntity) p3.getData()).getPrivacyAgreement(), ((com.yunke.common.net.entity.ChannelConfigInfoEntity) p3.getData()).getCustomerServiceLink());
            }
            return;
        } else {
            com.yunke.util.LogUtils.a.c("------当前登录企业不是渠道");
            com.yunke.util.j.c("wxz", "---当前登录企业不是渠道---");
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
