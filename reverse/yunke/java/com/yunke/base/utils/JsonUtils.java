package com.yunke.base.utils;
public final class JsonUtils {
    public static final com.yunke.base.utils.JsonUtils a;
    public static final kotlin.c b;

    static JsonUtils()
    {
        com.yunke.base.utils.JsonUtils.a = new com.yunke.base.utils.JsonUtils();
        com.yunke.base.utils.JsonUtils.b = kotlin.d.a(com.yunke.base.utils.JsonUtils$gson$2.INSTANCE);
        return;
    }

    private JsonUtils()
    {
        return;
    }

    public final Object a(String p2, Class p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "json");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clazz");
        try {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, String)) {
                return this.c().fromJson(p2, p3);
            } else {
                return p2;
            }
        } catch (Object v1_2) {
            timber.log.Timber.a.t(v1_2, "JsonSerializer fromJson error with: json = %s , class = %s", new Object[] {p2, p3.getName()}));
            return 0;
        }
    }

    public final Object b(String p3, reflect.Type p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "json");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        if (p4 != String) {
            try {
                return this.c().fromJson(p3, p4);
            } catch (int v2_1) {
                timber.log.Timber.a.t(v2_1, "JsonSerializer fromType error with: json = %s , type = %s", new Object[] {p3, p4}));
                return 0;
            }
        } else {
            return p3;
        }
    }

    public final com.google.gson.Gson c()
    {
        com.google.gson.Gson v1_1 = com.yunke.base.utils.JsonUtils.b.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getValue(...)");
        return ((com.google.gson.Gson) v1_1);
    }

    public final String d(Object p4)
    {
        if (p4 != null) {
            try {
                Exception v3_2 = this.c().toJson(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "toJson(...)");
                return v3_2;
            } catch (Exception v3_3) {
                timber.log.Timber.a.t(v3_3, "JsonSerializer toJson error with: entity = %s", new Object[] {p4.toString()}));
                return "";
            }
        } else {
            return "";
        }
    }
}
