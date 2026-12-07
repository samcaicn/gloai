package com.yunke.versioncontrol.utils;
public class StringUtils {

    public StringUtils()
    {
        return;
    }

    public static boolean isEmpty(String p2)
    {
        if ((p2 == 0) || (("".equalsIgnoreCase(p2.trim())) || ("null".equalsIgnoreCase(p2.trim())))) {
            return 1;
        } else {
            return 0;
        }
    }

    public static java.util.ArrayList parseCenterAppJson(String p5)
    {
        try {
            org.json.JSONArray v0_3 = new org.json.JSONArray(new org.json.JSONObject(p5).optString("recommendData"));
            int v5_6 = new java.util.ArrayList();
            int v1 = 0;
        } catch (int v5_1) {
            v5_1.printStackTrace();
            return 0;
        }
        while (v1 < v0_3.length()) {
            com.yunke.versioncontrol.model.DownloadInfo v2_2 = new com.yunke.versioncontrol.model.DownloadInfo();
            String v3_1 = ((org.json.JSONObject) v0_3.get(v1));
            v2_2.title = v3_1.optString("appName");
            v2_2.pkg = v3_1.optString("appPackageName");
            v2_2.version = v3_1.optString("appVersion");
            v2_2.url = v3_1.optString("appDownloadUrl");
            v2_2.webAppIcon = v3_1.optString("webAppIcon");
            v2_2.desc = v3_1.optString("briefIntroduction");
            v5_6.add(v2_2);
            v1++;
        }
        return v5_6;
    }

    public static java.util.ArrayList parseJson(String p6)
    {
        try {
            org.json.JSONArray v0_1 = new org.json.JSONArray(p6);
            int v6_3 = new java.util.ArrayList();
            int v1 = 0;
        } catch (int v6_4) {
            v6_4.printStackTrace();
            return 0;
        }
        while (v1 < v0_1.length()) {
            com.yunke.versioncontrol.model.DownloadInfo v2_1 = new com.yunke.versioncontrol.model.DownloadInfo();
            int v3_1 = ((org.json.JSONObject) v0_1.get(v1));
            v2_1.version = v3_1.optString("version");
            v2_1.versionCode = v3_1.optLong("versionCode");
            v2_1.url = v3_1.optString("url");
            v2_1.desc = v3_1.optString("desc");
            v2_1.update = v3_1.optInt("update");
            v2_1.force = v3_1.optInt("force");
            v2_1.empower = v3_1.optInt("empower");
            v2_1.title = v3_1.optString("title");
            v2_1.platform = v3_1.optInt("platform");
            v2_1.pkg = v3_1.optString("pkg");
            v2_1.pkgOld = v3_1.optString("pkgOld");
            v2_1.md5 = v3_1.optString("md5");
            v2_1.startupClass = v3_1.optString("startupClass");
            v2_1.otherStart = v3_1.optString("otherStart");
            v2_1.accessbility = v3_1.optString("accessbility");
            v2_1.grayscale = v3_1.optInt("grayscale");
            v6_3.add(v2_1);
            v1++;
        }
        return v6_3;
    }

    public static com.yunke.versioncontrol.model.DomainInfo parseJsonHost(String p3)
    {
        try {
            com.yunke.versioncontrol.model.DomainInfo v0_1 = new com.yunke.versioncontrol.model.DomainInfo();
            org.json.JSONObject v1_1 = new org.json.JSONObject(p3);
            v0_1.setIsPrivate(v1_1.optInt("isPrivate", 0));
            v0_1.setDomain(v1_1.optString("domain"));
            v0_1.setUserDomain(v1_1.optString("userDomain"));
            v0_1.setPhoneDomain(v1_1.optString("phoneDomain"));
            v0_1.setWxzDomain(v1_1.optString("wxzDomain"));
            v0_1.setWxzNewDomain(v1_1.optString("wxzNewDomain"));
            return v0_1;
        } catch (int v3_10) {
            v3_10.printStackTrace();
            return 0;
        }
    }

    public static java.util.ArrayList parseReleaseHistoryJson(String p5)
    {
        try {
            org.json.JSONArray v0_1 = new org.json.JSONArray(p5);
            int v5_3 = new java.util.ArrayList();
            int v1 = 0;
        } catch (int v5_4) {
            v5_4.printStackTrace();
            return 0;
        }
        while (v1 < v0_1.length()) {
            com.yunke.versioncontrol.model.HistoryModel v2_1 = new com.yunke.versioncontrol.model.HistoryModel();
            org.json.JSONObject v3_1 = ((org.json.JSONObject) v0_1.get(v1));
            v2_1.setDataStr(v3_1.optString("dateStr"));
            v3_1.optJSONArray("content");
            v5_3.add(v2_1);
            v1++;
        }
        return v5_3;
    }
}
