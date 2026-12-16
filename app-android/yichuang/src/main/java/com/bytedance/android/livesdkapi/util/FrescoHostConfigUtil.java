package com.bytedance.android.livesdkapi.util;

import android.content.Context;
import android.os.Build;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FrescoHostConfigUtil {
    public static final String LIVE_FRESCO_CONFIG_KEY = "live_fresco_config_key";

    public static boolean enable(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23 && context2.getApplicationInfo().targetSdkVersion == 26 && context2.getSystemService(StorageManager.class) == null) {
            return false;
        }
        String string = context2.getSharedPreferences("ttlive_sdk_shared_pref_cache", 0).getString(LIVE_FRESCO_CONFIG_KEY, "");
        if (!TextUtils.isEmpty(string)) {
            try {
                return new JSONObject(string).optBoolean("enable", false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static String[] allowDomains(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        String string = context2.getSharedPreferences("ttlive_sdk_shared_pref_cache", 0).getString(LIVE_FRESCO_CONFIG_KEY, "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray optJSONArray = new JSONObject(string).optJSONArray("allowDomains");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    String[] strArr = new String[length];
                    for (int i = 0; i < length; i++) {
                        strArr[i] = optJSONArray.getString(i);
                    }
                    return strArr;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
