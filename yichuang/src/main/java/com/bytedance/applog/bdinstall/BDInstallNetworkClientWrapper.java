package com.bytedance.applog.bdinstall;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.util.Utils;
import com.bytedance.bdinstall.ae;
import com.bytedance.bdinstall.aq;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BDInstallNetworkClientWrapper implements ae {
    private final AppLogInstance mAppLogInstance;

    private Map<String, String> wrapIsolateHeaders(String str, Map<String, String> map) {
        return (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public BDInstallNetworkClientWrapper(AppLogInstance appLogInstance) {
        this.mAppLogInstance = appLogInstance;
    }

    @Override // com.bytedance.bdinstall.ae
    public String get(String str, Map<String, String> map) throws Exception {
        Map<String, String> wrapIsolateHeaders = wrapIsolateHeaders(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        String sendGetRequest2DevTools = sendGetRequest2DevTools(str, wrapIsolateHeaders);
        String str2 = this.mAppLogInstance.getNetClient().get(str, wrapIsolateHeaders);
        sendResponse2DevTools(sendGetRequest2DevTools, str2);
        return str2;
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, byte[] bArr, Map<String, String> map) throws Exception {
        Map<String, String> wrapIsolateHeaders = wrapIsolateHeaders(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        String sendPostRequest2DevTools = sendPostRequest2DevTools(str, bArr, wrapIsolateHeaders);
        String post = this.mAppLogInstance.getNetClient().post(str, bArr, wrapIsolateHeaders);
        sendResponse2DevTools(sendPostRequest2DevTools, post);
        return post;
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, byte[] bArr, String str2) throws Exception {
        HashMap hashMap = new HashMap(2);
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(UrlUtils.CONTENT_TYPE, str2);
        }
        String sendPostRequest2DevTools = sendPostRequest2DevTools(str, bArr, hashMap);
        String post = this.mAppLogInstance.getNetClient().post(str, bArr, str2);
        sendResponse2DevTools(sendPostRequest2DevTools, post);
        return post;
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, List<Pair<String, String>> list) throws Exception {
        List<Pair<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        if (list2 != null) {
            Iterator<Pair<String, String>> it = list2.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), pair.second);
            }
        }
        HashMap hashMap = new HashMap(2);
        hashMap.put(UrlUtils.CONTENT_TYPE, "application/json; charset=utf-8");
        String sendPostRequest2DevTools = sendPostRequest2DevTools(str, jSONObject, hashMap);
        String post = this.mAppLogInstance.getNetClient().post(str, list2);
        sendResponse2DevTools(sendPostRequest2DevTools, post);
        return post;
    }

    @Override // com.bytedance.bdinstall.ae
    public byte[] postStream(String str, byte[] bArr, Map<String, String> map) throws aq {
        Map<String, String> wrapIsolateHeaders = wrapIsolateHeaders(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        String sendPostRequest2DevTools = sendPostRequest2DevTools(str, bArr, wrapIsolateHeaders);
        byte[] postStream = this.mAppLogInstance.getNetClient().postStream(str, bArr, wrapIsolateHeaders);
        sendResponse2DevTools(sendPostRequest2DevTools, postStream != null ? new String(postStream) : "");
        return postStream;
    }

    private String sendGetRequest2DevTools(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String uuid = UUID.randomUUID().toString();
        this.mAppLogInstance.getApi().sendRequestStart2DevTools(str, uuid, null, 0, map2);
        return uuid;
    }

    private String sendPostRequest2DevTools(String str, byte[] bArr, Map<String, String> map) {
        JSONObject jSONObject;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String uuid = UUID.randomUUID().toString();
        try {
            jSONObject = new JSONObject(new String(bArr));
        } catch (Throwable unused) {
            jSONObject = null;
        }
        this.mAppLogInstance.getApi().sendRequestStart2DevTools(str, uuid, jSONObject, 1, map2);
        return uuid;
    }

    private String sendPostRequest2DevTools(String str, JSONObject jSONObject, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String uuid = UUID.randomUUID().toString();
        this.mAppLogInstance.getApi().sendRequestStart2DevTools(str, uuid, jSONObject, 1, map2);
        return uuid;
    }

    private void sendResponse2DevTools(String str, String str2) {
        if (Utils.isNotEmpty(str2)) {
            try {
                this.mAppLogInstance.getApi().sendRequestEnd2DevTools(str, 200, str2.getBytes("UTF-8"), null);
            } catch (Throwable unused) {
            }
        } else {
            this.mAppLogInstance.getApi().sendRequestEnd2DevTools(str, -1, null, "BDInstall get response empty");
        }
    }
}
