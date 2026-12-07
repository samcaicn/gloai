package com.yunke.lib_common.util;
public final class GSonUtil {
    public static final com.yunke.lib_common.util.GSonUtil INSTANCE;
    private static com.google.gson.Gson gson;

    static GSonUtil()
    {
        com.yunke.lib_common.util.GSonUtil.INSTANCE = new com.yunke.lib_common.util.GSonUtil();
        com.yunke.lib_common.util.GSonUtil.gson = new com.google.gson.GsonBuilder().create();
        return;
    }

    private GSonUtil()
    {
        return;
    }

    public static final Object fromJson(com.google.gson.JsonElement p2, Class p3)
    {
        p3.getClass();
        try {
            com.google.gson.Gson v1 = com.yunke.lib_common.util.GSonUtil.gson;
        } catch (String v2_2) {
            v2_2.printStackTrace();
            com.yunke.lib_common.util.LogUtil.e("httpJSON", v2_2.toString());
            return 0;
        }
        if (v1 == null) {
            return 0;
        } else {
            return v1.fromJson(p2, p3);
        }
    }

    public static final Object fromJson(com.google.gson.JsonElement p2, reflect.Type p3)
    {
        p3.getClass();
        try {
            com.google.gson.Gson v1 = com.yunke.lib_common.util.GSonUtil.gson;
        } catch (String v2_2) {
            v2_2.printStackTrace();
            com.yunke.lib_common.util.LogUtil.e("httpJSON", v2_2.toString());
            return 0;
        }
        if (v1 == null) {
            return 0;
        } else {
            return v1.fromJson(p2, p3);
        }
    }

    public static final Object fromJson(String p2, Class p3)
    {
        p3.getClass();
        try {
            com.google.gson.Gson v1 = com.yunke.lib_common.util.GSonUtil.gson;
        } catch (Throwable v2_4) {
            Throwable v2_2 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_4)));
            if (v2_2 != null) {
                com.yunke.lib_common.util.LogUtil.e("httpJSON", v2_2.toString());
                throw v2_2;
            } else {
                return 0;
            }
        }
        if (v1 == null) {
            return 0;
        } else {
            return v1.fromJson(p2, p3);
        }
    }

    public static final Object fromJson(String p2, reflect.Type p3)
    {
        p3.getClass();
        try {
            com.google.gson.Gson v1 = com.yunke.lib_common.util.GSonUtil.gson;
        } catch (Throwable v2_4) {
            Throwable v2_2 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_4)));
            if (v2_2 != null) {
                com.yunke.lib_common.util.LogUtil.e("httpJSON", v2_2.toString());
                throw v2_2;
            } else {
                return 0;
            }
        }
        if (v1 == null) {
            return 0;
        } else {
            return v1.fromJson(p2, p3);
        }
    }

    public static final String toJson(Object p2)
    {
        try {
            com.google.gson.Gson v1 = com.yunke.lib_common.util.GSonUtil.gson;
        } catch (String v2_1) {
            v2_1.printStackTrace();
            return 0;
        }
        if (v1 == null) {
            return 0;
        } else {
            return v1.toJson(p2);
        }
    }

    public final com.google.gson.Gson getGson()
    {
        return com.yunke.lib_common.util.GSonUtil.gson;
    }

    public final void setGson(com.google.gson.Gson p1)
    {
        com.yunke.lib_common.util.GSonUtil.gson = p1;
        return;
    }
}
