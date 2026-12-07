package com.yunke.helper.autoTask;
public final class EnterpriseAppChecker {
    public static final com.yunke.helper.autoTask.EnterpriseAppChecker a = None;
    private static final String b = "AutoTaskQueueService";
    private static final String c = "com.yunke.enterprisep.service.provider.EnterpriseProvider";
    private static final String d = "isAlive";
    private static final String e = "packageName";
    private static final String f = "isAlive";
    private static final long g = 3000;
    private static final kotlin.Lazy h;
    public static final int i;

    static EnterpriseAppChecker()
    {
        com.yunke.helper.autoTask.EnterpriseAppChecker.a = new com.yunke.helper.autoTask.EnterpriseAppChecker();
        com.yunke.helper.autoTask.EnterpriseAppChecker.h = kotlin.LazyKt.lazy(com.yunke.helper.autoTask.EnterpriseAppChecker$a.a);
        com.yunke.helper.autoTask.EnterpriseAppChecker.i = 8;
        return;
    }

    private EnterpriseAppChecker()
    {
        return;
    }

    public static synthetic Boolean a(android.content.Context p0, String p1)
    {
        return com.yunke.helper.autoTask.EnterpriseAppChecker.d(p0, p1);
    }

    private final java.util.concurrent.ExecutorService b()
    {
        return ((java.util.concurrent.ExecutorService) com.yunke.helper.autoTask.EnterpriseAppChecker.h.getValue());
    }

    private static final Boolean d(android.content.Context p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$packageName");
        return Boolean.valueOf(com.yunke.helper.autoTask.EnterpriseAppChecker.a.e(p1, p2));
    }

    private final boolean e(android.content.Context p7, String p8)
    {
        StringBuilder v3_3 = new android.os.Bundle();
        v3_3.putString("packageName", p8);
        String v7_2 = p7.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "isAlive", 0, v3_3);
        if (v7_2 != null) {
            String v7_3 = v7_2.getBoolean("isAlive", 1);
            String v0_2 = new StringBuilder();
            v0_2.append("EnterpriseAppChecker.isAppAlive: pkg=");
            v0_2.append(p8);
            v0_2.append(", isAlive=");
            v0_2.append(v7_3);
            com.yunke.util.j.a("AutoTaskQueueService", v0_2.toString());
            return v7_3;
        } else {
            String v7_5 = new StringBuilder();
            v7_5.append("EnterpriseAppChecker.isAppAlive: pkg=");
            v7_5.append(p8);
            v7_5.append(", 企业服务不支持该接口 → 返回 true（不拉起）");
            com.yunke.util.j.a("AutoTaskQueueService", v7_5.toString());
            return 1;
        }
    }

    public final boolean c(android.content.Context p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "packageName");
        try {
            int v5_2 = this.b().submit(new com.yunke.helper.autoTask.g(p5, p6)).get(3000, java.util.concurrent.TimeUnit.MILLISECONDS);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "{\n            val future…t.MILLISECONDS)\n        }");
            return ((Boolean) v5_2).booleanValue();
        } catch (java.util.concurrent.TimeoutException) {
            int v5_9 = new StringBuilder();
            v5_9.append("EnterpriseAppChecker.isAppAlive timeout: pkg=");
            v5_9.append(p6);
            v5_9.append(", 超过3000ms → 返回 true（不拉起）");
            com.yunke.util.j.c("AutoTaskQueueService", v5_9.toString());
            return 1;
        } catch (int v5_5) {
            String v1_4 = v5_5.getClass().getSimpleName();
            int v5_6 = v5_5.getMessage();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("EnterpriseAppChecker.isAppAlive err: pkg=");
            v2_2.append(p6);
            v2_2.append(", ");
            v2_2.append(v1_4);
            v2_2.append(": ");
            v2_2.append(v5_6);
            com.yunke.util.j.c("AutoTaskQueueService", v2_2.toString());
            return 1;
        }
    }
}
