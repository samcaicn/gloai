package com.yunke.helper.account;
public final class ReadRemoteConfig {
    public static final int e = 8;
    private final String a;
    private final com.yunke.helper.account.CompleteListener b;
    private boolean c;
    private int d;

    static ReadRemoteConfig()
    {
        return;
    }

    public ReadRemoteConfig(String p2, com.yunke.helper.account.CompleteListener p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "localImei");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "completeListener");
        this.a = p2;
        this.b = p3;
        this.h();
        return;
    }

    public static synthetic void a(com.yunke.helper.account.ReadRemoteConfig p0)
    {
        com.yunke.helper.account.ReadRemoteConfig.e(p0);
        return;
    }

    public static final synthetic void b(com.yunke.helper.account.ReadRemoteConfig p0)
    {
        p0.d();
        return;
    }

    public static final synthetic void c(com.yunke.helper.account.ReadRemoteConfig p0, boolean p1)
    {
        p0.c = p1;
        return;
    }

    private final void d()
    {
        com.yunke.helper.account.CompleteListener v0_0 = com.yunke.util.LogUtils.a;
        com.yunke.helper.account.b v1_0 = this.c;
        long v2_3 = new StringBuilder();
        v2_3.append("ReadLocalConfig checkReadRemoteConfig... hostState=");
        v2_3.append(v1_0);
        v2_3.append("   ");
        v0_0.c(v2_3.toString());
        if (!this.c) {
            long v2_2;
            com.yunke.helper.account.CompleteListener v0_2 = new android.os.Handler();
            com.yunke.helper.account.b v1_4 = new com.yunke.helper.account.b(this);
            long v2_0 = this.d;
            if (v2_0 != 0) {
                if (v2_0 >= 10) {
                    v2_2 = 900000;
                } else {
                    v2_2 = 120000;
                }
            } else {
                v2_2 = 1000;
            }
            v0_2.postDelayed(v1_4, v2_2);
            return;
        } else {
            try {
                v0_0.c("ReadLocalConfig checkReadRemoteConfig... 网络初始化完成");
            } catch (Exception) {
            }
            this.b.a();
            return;
        }
    }

    private static final void e(com.yunke.helper.account.ReadRemoteConfig p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        boolean v0_4 = (p4.d + 1);
        p4.d = v0_4;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ReadLocalConfig 重新读取...");
        v2_1.append(v0_4);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        if (!p4.c) {
            p4.h();
        }
        return;
    }

    private final void f(String p4)
    {
        com.yunke.common.net.d.E().e(p4, "99", com.blankj.utilcode.util.h.n()).enqueue(new com.yunke.helper.account.ReadRemoteConfig$getHost$1(this));
        return;
    }

    private final String g()
    {
        return "";
    }

    private final void h()
    {
        int v0_3 = com.yunke.common.utils.b0.h("host_server", "");
        if ((v0_3 != 0) && (!android.text.TextUtils.isEmpty(v0_3))) {
            int v0_2 = ((com.yunke.common.net.entity.DomainEntity) com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.common.net.entity.DomainEntity));
            if ((v0_2 != 0) && (!android.text.TextUtils.isEmpty(v0_2.getWxzDomain()))) {
                boolean v2_1 = new StringBuilder();
                v2_1.append("ReadRemoteConfig readLocalHost 本地host非空 ");
                v2_1.append(v0_2);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                boolean v1_4 = com.yunke.common.b.c(v0_2);
                com.yunke.common.utils.b0.p("server_is_private", v1_4);
                boolean v2_4 = com.yunke.common.b.d(v0_2);
                com.yunke.common.utils.b0.p("server_is_yk_slave", v2_4);
                com.yunke.helper.j.c().l(v1_4, v2_4);
                com.yunke.helper.j.c().e(v0_2.getWxzDomain(), v0_2.getPhoneDomain(), v0_2.getDomain(), com.yunke.helper.UiApp.mContext, v0_2.getWxzNewDomain(), v0_2.getUserDomain(), v0_2.getQuarkusDomain());
                this.c = 1;
                this.d();
                return;
            } else {
                com.yunke.util.LogUtils.a.c("ReadRemoteConfig readLocalHost 本地host为空 ");
                this.f(this.a);
            }
        }
        return;
    }
}
