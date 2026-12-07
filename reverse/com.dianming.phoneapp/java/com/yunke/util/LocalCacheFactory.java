package com.yunke.util;
public final class LocalCacheFactory {
    public static final com.yunke.util.LocalCacheFactory$Companion a;
    private static final com.yunke.util.LocalCacheFactory b;

    static LocalCacheFactory()
    {
        com.yunke.util.LocalCacheFactory.a = new com.yunke.util.LocalCacheFactory$Companion(0);
        com.yunke.util.LocalCacheFactory.b = new com.yunke.util.LocalCacheFactory();
        return;
    }

    public LocalCacheFactory()
    {
        return;
    }

    public static final synthetic com.yunke.util.LocalCacheFactory a()
    {
        return com.yunke.util.LocalCacheFactory.b;
    }

    private final void c()
    {
        com.yunke.common.utils.b0.p("enable_wxz_service", 0);
        return;
    }

    private final void d()
    {
        com.yunke.common.utils.b0.s("host_server", "");
        return;
    }

    private final void e()
    {
        com.yunke.common.utils.b0.p("is_private", 0);
        return;
    }

    private final void k(boolean p2)
    {
        com.yunke.common.utils.b0.p("is_private", p2);
        return;
    }

    public final void b()
    {
        return;
    }

    public final com.yunke.common.net.entity.DomainEntity f()
    {
        int v0_1 = com.yunke.common.utils.b0.h("host_server", "");
        com.yunke.util.LogUtils v1_1 = com.yunke.util.LogUtils.a;
        StringBuilder v2_11 = new StringBuilder();
        v2_11.append("InitConfigService 获取host");
        v2_11.append(v0_1);
        v1_1.c(v2_11.toString());
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("InitConfigService 获取host非");
            v2_3.append(v0_1);
            v1_1.c(v2_3.toString());
            StringBuilder v2_7 = ((com.yunke.common.net.entity.DomainEntity) com.yunke.util.GsonUtils.a.a(v0_1, com.yunke.common.net.entity.DomainEntity));
            if ((v2_7 != null) && (!android.text.TextUtils.isEmpty(v2_7.getWxzDomain()))) {
                return v2_7;
            }
        }
        StringBuilder v2_9 = new StringBuilder();
        v2_9.append("InitConfigService 获取host");
        v2_9.append(v0_1);
        v1_1.c(v2_9.toString());
        return 0;
    }

    public final String g()
    {
        String v0_1 = com.yunke.common.utils.b0.h("key_miui_imei", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getString(SP.KEY_MIUI_IMEI, \"\")");
        return v0_1;
    }

    public final boolean h()
    {
        return com.yunke.common.utils.b0.b("is_private", 0);
    }

    public final void i(com.yunke.common.net.entity.DomainEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "host");
        com.yunke.common.utils.b0.s("host_server", com.yunke.util.GsonUtils.a.d(p3));
        int v0_1 = 1;
        if (p3.getIsPrivate() != 1) {
            v0_1 = 0;
        }
        this.k(v0_1);
        return;
    }

    public final void j(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "imei");
        com.yunke.common.utils.b0.s("key_miui_imei", p2);
        return;
    }
}
