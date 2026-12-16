package com.bytedance.frameworks.baselib.network.http.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.retrofit2.client.Header;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BoeUtils {
    private static final String TTNET_BOE_FLAG = "ttnet_boe.flag";
    private static final String TTNET_CONFIG_FILE = "ttnet_config.json";
    private static volatile String mBoeSuffix = null;
    private static volatile boolean mEnableOkhttpBoeProxy = false;
    private static volatile List<String> mOkhttpBypassBoeHostList = new ArrayList();
    private static volatile List<String> mOkhttpBypassBoePathList = new ArrayList();
    private static volatile boolean mHasReadBoeConfigFile = false;

    public static void enableOkhttpBoeProxy(boolean z) {
        mEnableOkhttpBoeProxy = z;
    }

    public static String getConfigFromAssets(Context context, String str) {
        InputStream inputStream;
        try {
            inputStream = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssets().open(str);
            try {
                byte[] bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                String str2 = new String(bArr, "UTF-8");
                if (inputStream == null) {
                    return str2;
                }
                try {
                    inputStream.close();
                    return str2;
                } catch (IOException e) {
                    e.printStackTrace();
                    return str2;
                }
            } catch (Throwable unused) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return "";
            }
        } catch (Throwable unused2) {
            inputStream = null;
        }
    }

    private static boolean inBypassBoeList(String str, String str2) {
        if (mOkhttpBypassBoeHostList.isEmpty() && mOkhttpBypassBoePathList.isEmpty()) {
            return false;
        }
        Iterator<String> it = mOkhttpBypassBoeHostList.iterator();
        while (it.hasNext()) {
            if (UrlUtils.matchPattern(str, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return true;
            }
        }
        Iterator<String> it2 = mOkhttpBypassBoePathList.iterator();
        while (it2.hasNext()) {
            if (UrlUtils.matchPattern(str2, (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isBoeProxyEnabledByBoeFlag(Context context) {
        String absolutePath = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFilesDir().getAbsolutePath();
        if (TextUtils.isEmpty(absolutePath)) {
            return false;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(absolutePath);
            sb.append("/");
            sb.append(TTNET_BOE_FLAG);
            return new File(sb.toString()).exists();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean isBoeProxyEnabledByTTNetConfig(Context context) {
        String configFromAssets = getConfigFromAssets((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), TTNET_CONFIG_FILE);
        if (!TextUtils.isEmpty(configFromAssets)) {
            try {
                if (new JSONObject(configFromAssets).optBoolean("boe_proxy_enabled", false)) {
                    return true;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static void setBoeSuffix(String str) {
        mBoeSuffix = str;
    }

    public static void setOkhttpBypassBoeJson(String str) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("bypass_boe_host_list");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString = optJSONArray.optString(i);
                    if (!StringUtils.isEmpty(optString)) {
                        mOkhttpBypassBoeHostList.add(optString);
                    }
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("bypass_boe_path_list");
            if (optJSONArray2 != null) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    String optString2 = optJSONArray2.optString(i2);
                    if (!StringUtils.isEmpty(optString2)) {
                        mOkhttpBypassBoePathList.add(optString2);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static String tryAddOkhttpBoeSuffix(Context context, String str, List<Header> list) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!mHasReadBoeConfigFile && !mEnableOkhttpBoeProxy) {
            mEnableOkhttpBoeProxy = isBoeProxyEnabledByTTNetConfig(context2) || isBoeProxyEnabledByBoeFlag(context2);
            mHasReadBoeConfigFile = true;
        }
        if (!mEnableOkhttpBoeProxy || StringUtils.isEmpty(mBoeSuffix)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        if (StringUtils.isEmpty(parse.getScheme()) || StringUtils.isEmpty(parse.getHost()) || StringUtils.isEmpty(parse.getPath()) || inBypassBoeList(parse.getHost(), parse.getPath())) {
            return str;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!StringUtils.isEmpty(header.getName()) && !StringUtils.isEmpty(header.getValue()) && header.getName().equals("bypass-boe") && header.getValue().equals("1")) {
                return str;
            }
        }
        String host = parse.getHost();
        if (!host.contains(mBoeSuffix)) {
            str = str.replaceFirst(host, host + mBoeSuffix);
        }
        String scheme = parse.getScheme();
        String str2 = scheme.equals("https") ? HttpHost.DEFAULT_SCHEME_NAME : scheme.equals("wss") ? "ws" : "";
        return !StringUtils.isEmpty(str2) ? str.replaceFirst(scheme, str2) : str;
    }
}
