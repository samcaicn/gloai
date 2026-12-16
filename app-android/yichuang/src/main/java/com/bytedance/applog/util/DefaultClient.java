package com.bytedance.applog.util;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ae;
import com.bytedance.bdinstall.aq;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DefaultClient implements ae {
    public static final String CONTENT_TYPE = "application/json; charset=utf-8";
    private final Api api;
    private final AppLogInstance appLogInstance;

    public DefaultClient(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
        this.api = appLogInstance.getApi();
    }

    @Override // com.bytedance.bdinstall.ae
    public String get(String str, Map<String, String> map) throws aq {
        return this.api.http(0, str, (HashMap) ZeusTransformUtils.preCheckCast((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, byte[] bArr, Map<String, String> map) throws aq {
        return this.api.http(1, str, (HashMap) ZeusTransformUtils.preCheckCast((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bArr);
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, byte[] bArr, String str2) throws aq {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(UrlUtils.CONTENT_TYPE, str2);
        }
        return post(str, bArr, hashMap);
    }

    @Override // com.bytedance.bdinstall.ae
    public String post(String str, List<Pair<String, String>> list) throws aq {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        if (list2 != null) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jSONObject.put((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), pair.second);
                }
            } catch (Throwable th) {
                this.appLogInstance.getLogger().error(11, "post parse params to json failed", th, new Object[0]);
            }
        }
        return post(str, jSONObject.toString().getBytes(), "application/json; charset=utf-8");
    }

    @Override // com.bytedance.bdinstall.ae
    public byte[] postStream(String str, byte[] bArr, Map<String, String> map) throws aq {
        return this.api.httpStream(1, str, (HashMap) ZeusTransformUtils.preCheckCast((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bArr);
    }
}
