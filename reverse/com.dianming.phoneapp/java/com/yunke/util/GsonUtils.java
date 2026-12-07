package com.yunke.util;
public final class GsonUtils {
    public static final com.yunke.util.GsonUtils a;
    private static com.google.gson.Gson b;

    static GsonUtils()
    {
        com.yunke.util.GsonUtils.a = new com.yunke.util.GsonUtils();
        com.yunke.util.GsonUtils.b = new com.google.gson.Gson();
        return;
    }

    private GsonUtils()
    {
        return;
    }

    public final Object a(String p2, Class p3)
    {
        if (com.yunke.util.GsonUtils.b == null) {
            com.yunke.util.GsonUtils.b = new com.google.gson.Gson();
        }
        com.google.gson.Gson v0_3 = com.yunke.util.GsonUtils.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        return v0_3.fromJson(p2, p3);
    }

    public final com.google.gson.Gson b()
    {
        return com.yunke.util.GsonUtils.b;
    }

    public final void c(com.google.gson.Gson p1)
    {
        com.yunke.util.GsonUtils.b = p1;
        return;
    }

    public final String d(Object p2)
    {
        if (com.yunke.util.GsonUtils.b == null) {
            com.yunke.util.GsonUtils.b = new com.google.gson.Gson();
        }
        String v0_3 = com.yunke.util.GsonUtils.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        String v2_1 = v0_3.toJson(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "gson!!.toJson(obj)");
        return v2_1;
    }
}
