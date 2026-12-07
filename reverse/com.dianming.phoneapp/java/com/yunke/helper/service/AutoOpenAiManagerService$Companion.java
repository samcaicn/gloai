package com.yunke.helper.service;
public final class AutoOpenAiManagerService$Companion {

    private AutoOpenAiManagerService$Companion()
    {
        return;
    }

    public synthetic AutoOpenAiManagerService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic boolean a(com.yunke.helper.service.AutoOpenAiManagerService$Companion p0)
    {
        return p0.c();
    }

    public static final synthetic void b(com.yunke.helper.service.AutoOpenAiManagerService$Companion p0)
    {
        p0.d();
        return;
    }

    private final boolean c()
    {
        return com.yunke.helper.service.AutoOpenAiManagerService.b();
    }

    private final void d()
    {
        com.yunke.helper.service.AutoOpenAiManagerService.e(0);
        return;
    }

    public final void e(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.helper.service.AutoOpenAiManagerService.e(1);
        com.yunke.util.j.a("AutoOpenAiManagerService", "标记服务需要停止");
        try {
            p4.stopService(new android.content.Intent(p4, com.yunke.helper.service.AutoOpenAiManagerService));
            return;
        } catch (String v4_1) {
            String v4_2 = v4_1.getMessage();
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("停止服务异常: ");
            v0_2.append(v4_2);
            com.yunke.util.j.a("AutoOpenAiManagerService", v0_2.toString());
            return;
        }
    }
}
