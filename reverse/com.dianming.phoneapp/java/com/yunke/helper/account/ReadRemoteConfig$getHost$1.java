package com.yunke.helper.account;
public final class ReadRemoteConfig$getHost$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.account.ReadRemoteConfig a;

    ReadRemoteConfig$getHost$1(com.yunke.helper.account.ReadRemoteConfig p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        com.yunke.util.LogUtils.a.c("ReadRemoteConfig getHost error ");
        com.yunke.helper.account.ReadRemoteConfig.b(this.a);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.util.LogUtils.a.c("ReadRemoteConfig getHost netFail ");
        com.yunke.helper.account.ReadRemoteConfig.b(this.a);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "body");
        int v0_1 = com.yunke.util.LogUtils.a;
        boolean v1_9 = com.yunke.common.utils.e.N(new java.util.Date().getTime(), "yyyy-MM-dd HH:mm:ss");
        com.yunke.helper.j v2_1 = com.yunke.util.GsonUtils.a.d(p12);
        com.yunke.helper.j v3_1 = new StringBuilder();
        v3_1.append("获取域名配置 ");
        v3_1.append(v1_9);
        v3_1.append("  body=");
        v3_1.append(v2_1);
        v0_1.c(v3_1.toString());
        com.yunke.helper.account.ReadRemoteConfig v12_2 = ((com.yunke.common.net.entity.DomainEntity) p12.getData());
        if ((v12_2 == null) || (android.text.TextUtils.isEmpty(v12_2.getWxzDomain()))) {
            v0_1.c("ReadRemoteConfig getHost 地址为空 ");
        } else {
            int v0_2 = com.yunke.common.b.c(v12_2);
            com.yunke.common.utils.b0.p("server_is_private", v0_2);
            boolean v1_7 = com.yunke.common.b.d(v12_2);
            com.yunke.common.utils.b0.p("server_is_yk_slave", v1_7);
            com.yunke.helper.j.c().l(v0_2, v1_7);
            com.yunke.helper.j.c().e(v12_2.getWxzDomain(), v12_2.getPhoneDomain(), v12_2.getDomain(), com.yunke.helper.UiApp.mContext, v12_2.getWxzNewDomain(), v12_2.getUserDomain(), v12_2.getQuarkusDomain());
            com.yunke.helper.account.ReadRemoteConfig.c(this.a, 1);
        }
        com.yunke.helper.account.ReadRemoteConfig.b(this.a);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
