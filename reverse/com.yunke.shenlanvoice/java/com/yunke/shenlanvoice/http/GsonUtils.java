package com.yunke.shenlanvoice.http;
public class GsonUtils {
    private static final com.google.gson.Gson gson;

    static GsonUtils()
    {
        com.google.gson.Gson v0_4 = new com.google.gson.GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss");
        com.google.gson.ExclusionStrategy[] v1_2 = new com.google.gson.ExclusionStrategy[1];
        v1_2[0] = new com.yunke.shenlanvoice.http.GsonUtils$1();
        com.yunke.shenlanvoice.http.GsonUtils.gson = v0_4.setExclusionStrategies(v1_2).create();
        return;
    }

    public GsonUtils()
    {
        return;
    }

    public static Object object(String p1, Class p2)
    {
        try {
            return com.yunke.shenlanvoice.http.GsonUtils.gson.fromJson(p1, p2);
        } catch (com.google.gson.JsonSyntaxException) {
            return 0;
        }
    }

    public static java.util.List objectToList(String p1, reflect.Type p2)
    {
        try {
            return ((java.util.List) com.yunke.shenlanvoice.http.GsonUtils.gson.fromJson(p1, p2));
        } catch (com.google.gson.JsonSyntaxException) {
            return 0;
        }
    }

    public static String toJson(Object p1)
    {
        return com.yunke.shenlanvoice.http.GsonUtils.gson.toJson(p1);
    }

    public static String toJson(java.util.Map p1)
    {
        return com.yunke.shenlanvoice.http.GsonUtils.gson.toJson(p1);
    }
}
