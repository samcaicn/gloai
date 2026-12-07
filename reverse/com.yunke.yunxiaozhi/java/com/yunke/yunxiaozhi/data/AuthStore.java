package com.yunke.yunxiaozhi.data;
public final class AuthStore {
    private static final String K_ADMIN = "admin";
    private static final String K_COMPANY = "companyCode";
    private static final String K_HTTP_URL = "httpUrl";
    private static final String K_IDENTITIES = "identities";
    private static final String K_LOGIN_SOURCE = "loginSource";
    private static final String K_NAME = "name";
    private static final String K_PHONE = "phone";
    private static final String K_PRIVACY_AGREED = "privacyAgreed";
    private static final String K_TOKEN = "token";
    private static final String K_USERID = "userId";
    public static final String SOURCE_SELF = "self";
    public static final String SOURCE_SSO = "sso";
    private static final String SP_NAME = "xz_auth";
    private static final String SP_PRIVACY_NAME = "xz_privacy";

    private AuthStore()
    {
        return;
    }

    public static void clear(android.content.Context p0)
    {
        com.yunke.yunxiaozhi.data.AuthStore.sp(p0).edit().clear().apply();
        return;
    }

    public static void clearIdentities(android.content.Context p1)
    {
        com.yunke.yunxiaozhi.data.AuthStore.sp(p1).edit().remove("identities").apply();
        return;
    }

    public static void clearPreservingEnvironment(android.content.Context p2, boolean p3)
    {
        String v0 = "";
        if (p3) {
            v0 = com.yunke.yunxiaozhi.data.HttpUrlNormalizer.normalize(com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("httpUrl", ""));
        }
        com.yunke.yunxiaozhi.data.AuthStore.clear(p2);
        if (android.text.TextUtils.isEmpty(v0)) {
            v0 = "https://ykphone.yunkecn.com";
        }
        com.yunke.yunxiaozhi.data.AuthStore.saveHttpUrl(p2, v0);
        return;
    }

    public static String getCompanyCode(android.content.Context p2)
    {
        return com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("companyCode", "");
    }

    public static String getHttpUrl(android.content.Context p2)
    {
        String v2_2 = com.yunke.yunxiaozhi.data.HttpUrlNormalizer.normalize(com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("httpUrl", ""));
        if (android.text.TextUtils.isEmpty(v2_2)) {
            v2_2 = "https://ykphone.yunkecn.com";
        }
        return v2_2;
    }

    public static String getIdentitiesJson(android.content.Context p2)
    {
        return com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("identities", "");
    }

    public static String getLoginSource(android.content.Context p2)
    {
        String v1 = "self";
        if ("sso".equals(com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("loginSource", "self"))) {
            v1 = "sso";
        }
        return v1;
    }

    public static String getName(android.content.Context p2)
    {
        return com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("name", "");
    }

    public static String getPhone(android.content.Context p2)
    {
        return com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("phone", "");
    }

    public static String getToken(android.content.Context p2)
    {
        return com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("token", "");
    }

    public static String getUserId(android.content.Context p2)
    {
        return com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getString("userId", "");
    }

    public static boolean isAdmin(android.content.Context p2)
    {
        return com.yunke.yunxiaozhi.data.AuthStore.sp(p2).getBoolean("admin", 0);
    }

    public static boolean isLoggedIn(android.content.Context p1)
    {
        if ((android.text.TextUtils.isEmpty(com.yunke.yunxiaozhi.data.AuthStore.getUserId(p1))) || (android.text.TextUtils.isEmpty(com.yunke.yunxiaozhi.data.AuthStore.getToken(p1)))) {
            int v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        return v1_1;
    }

    public static boolean isPrivacyAgreed(android.content.Context p2)
    {
        return p2.getApplicationContext().getSharedPreferences("xz_privacy", 0).getBoolean("privacyAgreed", 0);
    }

    public static boolean isSsoLogin(android.content.Context p1)
    {
        return "sso".equals(com.yunke.yunxiaozhi.data.AuthStore.getLoginSource(p1));
    }

    public static void save(android.content.Context p1, String p2, String p3, String p4, boolean p5, String p6, String p7)
    {
        com.yunke.yunxiaozhi.data.AuthStore.sp(p1).edit().putString("userId", p2).putString("token", p3).putString("companyCode", p4).putBoolean("admin", p5).putString("name", p6).putString("phone", p7).apply();
        return;
    }

    public static void saveHttpUrl(android.content.Context p1, String p2)
    {
        com.yunke.yunxiaozhi.data.AuthStore.sp(p1).edit().putString("httpUrl", p2).apply();
        return;
    }

    public static void saveIdentities(android.content.Context p14, org.json.JSONArray p15)
    {
        if (p15 != null) {
            org.json.JSONArray v8_0 = new org.json.JSONArray();
            int v10 = 0;
            while (v10 < p15.length()) {
                Exception v11_1 = p15.optJSONObject(v10);
                if (v11_1 != null) {
                    String v12_1 = new org.json.JSONObject();
                    try {
                        v12_1.put("userId", v11_1.optString("userId"));
                        v12_1.put("userType", v11_1.optInt("userType", 0));
                        v12_1.put("companyCode", v11_1.optString("companyCode"));
                        v12_1.put("company", v11_1.optString("company"));
                        v12_1.put("domain", v11_1.optString("domain"));
                        v12_1.put("ykPhoneDomain", v11_1.optString("ykPhoneDomain"));
                        v12_1.put("reportUrl", v11_1.optString("reportUrl"));
                        v8_0.put(v12_1);
                    } catch (Exception v11_3) {
                        com.yunke.yunxiaozhi.common.XzLog.e("认证存储", "裁剪身份列表异常", v11_3);
                    }
                }
                v10++;
            }
            com.yunke.yunxiaozhi.data.AuthStore.sp(p14).edit().putString("identities", v8_0.toString()).apply();
            return;
        } else {
            com.yunke.yunxiaozhi.data.AuthStore.sp(p14).edit().remove("identities").apply();
            return;
        }
    }

    public static void saveLoginSource(android.content.Context p1, String p2)
    {
        String v0 = "sso";
        if (!"sso".equals(p2)) {
            v0 = "self";
        }
        com.yunke.yunxiaozhi.data.AuthStore.sp(p1).edit().putString("loginSource", v0).apply();
        return;
    }

    public static void setPrivacyAgreed(android.content.Context p2, boolean p3)
    {
        p2.getApplicationContext().getSharedPreferences("xz_privacy", 0).edit().putBoolean("privacyAgreed", p3).apply();
        return;
    }

    private static android.content.SharedPreferences sp(android.content.Context p2)
    {
        return p2.getApplicationContext().getSharedPreferences("xz_auth", 0);
    }
}
