package com.bytedance.android.dy.sdk.auth;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class CommonTokenHelper {
    private static final String SP_NAME = "sp_token";
    private static Map<String, Object> sCachedTokenInfo;
    private static SecStorage secStorage;

    private static Map<String, Object> fetchToken() {
        HashMap hashMap = new HashMap();
        SecStorage secStorage2 = secStorage;
        if (secStorage2 != null) {
            hashMap.put("access_token", secStorage2.getString("access_token", ""));
            hashMap.put("open_id", secStorage.getString("open_id", ""));
            hashMap.put("expire_at", Long.valueOf(secStorage.getLong("expire_at", 0L)));
            hashMap.put("refresh_token_expire_at", Long.valueOf(secStorage.getLong("refresh_token_expire_at", 0L)));
            hashMap.put("refresh_token", secStorage.getString("refresh_token", ""));
        }
        return hashMap;
    }

    public static Map<String, Object> getCacheTokenInfo() {
        if (sCachedTokenInfo == null) {
            sCachedTokenInfo = fetchToken();
        }
        Object obj = sCachedTokenInfo.get("access_token");
        Map<String, Object> fetchToken = fetchToken();
        Object obj2 = fetchToken.get("access_token");
        if (obj == null || ((obj instanceof String) && TextUtils.isEmpty((String) obj))) {
            sCachedTokenInfo = fetchToken;
        }
        if ((obj instanceof String) && (obj2 instanceof String) && !obj.equals(obj2)) {
            sCachedTokenInfo = fetchToken;
        }
        Object obj3 = sCachedTokenInfo.get("open_id");
        if (obj3 == null || ((obj3 instanceof String) && TextUtils.isEmpty((String) obj3))) {
            sCachedTokenInfo = fetchToken;
        }
        return sCachedTokenInfo;
    }

    public static void init(Context context, String str) {
        if (context != null && secStorage == null) {
            secStorage = new SecStorage(context, SP_NAME, 0, EncryptUtils.sha1Hex(str).substring(0, 5));
        }
    }

    private static void revokeToken() {
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", "");
        hashMap.put("open_id", "");
        hashMap.put("expire_at", 0L);
        hashMap.put("refresh_token_expire_at", 0L);
        hashMap.put("refresh_token", "");
        saveToken(hashMap);
        sCachedTokenInfo = null;
    }

    public static void saveToken(Map<String, Object> map) {
        if (map == null) {
            revokeToken();
            return;
        }
        sCachedTokenInfo = map;
        SecStorage secStorage2 = secStorage;
        if (secStorage2 == null || secStorage2.getEditor() == null) {
            return;
        }
        if (map.get("access_token") instanceof String) {
            secStorage.getEditor().putString("access_token", (String) map.get("access_token"));
        }
        if (map.get("open_id") instanceof String) {
            secStorage.getEditor().putString("open_id", (String) map.get("open_id"));
        }
        if (map.get("expire_at") instanceof Long) {
            secStorage.getEditor().putLong("expire_at", ((Long) map.get("expire_at")).longValue());
        }
        if (map.get("refresh_token_expire_at") instanceof Long) {
            secStorage.getEditor().putLong("refresh_token_expire_at", ((Long) map.get("refresh_token_expire_at")).longValue());
        }
        if (map.get("refresh_token") instanceof String) {
            secStorage.getEditor().putString("refresh_token", (String) map.get("refresh_token"));
        }
        secStorage.getEditor().apply();
    }
}
