package com.bytedance.applog.bdinstall;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.util.Utils;
import com.bytedance.bdinstall.w;
import com.bytedance.bdinstall.x;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class CustomHeaderAdapter implements x {
    private static final String CUSTOM_CUSTOM_INFO = "header_custom_info";
    private static final String SP_CUSTOM_HEADER = "header_custom";
    private final AppLogInstance appLogInstance;
    private volatile JSONObject customHeader;
    private volatile SharedPreferences mCustomSp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CustomHeaderAdapter(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
    }

    @Override // com.bytedance.bdinstall.x
    public Map<String, Object> getExtraParams() {
        JSONObject customInfo = getCustomInfo((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (customInfo == null) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = customInfo.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str != null) {
                hashMap.put(str, customInfo.opt(str));
            }
        }
        return hashMap;
    }

    public void appendHeaderInfo(HashMap<String, Object> hashMap, w wVar) {
        JSONObject jSONObject;
        w wVar2 = (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hashMap == null || hashMap.isEmpty()) {
            return;
        }
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
            try {
                JSONObject customInfo = getCustomInfo((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (customInfo != null) {
                    Utils.copy(jSONObject, customInfo);
                }
                Iterator<Map.Entry<String, Object>> it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
                    }
                }
            } catch (Throwable th) {
                th = th;
                jSONObject2 = jSONObject;
                this.appLogInstance.getLogger().error(Collections.singletonList("CustomHeaderAdapter"), "appendHeaderInfo failed", th, new Object[0]);
                jSONObject = jSONObject2;
                updateCustomInfo(jSONObject, wVar2);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        updateCustomInfo(jSONObject, wVar2);
    }

    private JSONObject getCustomInfo(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.customHeader == null && context2 != null) {
            try {
                SharedPreferences sp = getSp(context2);
                if (sp != null) {
                    String string = sp.getString(CUSTOM_CUSTOM_INFO, null);
                    if (string != null) {
                        this.customHeader = new JSONObject(string);
                    } else {
                        this.customHeader = new JSONObject();
                    }
                }
            } catch (Exception unused) {
            }
        }
        return this.customHeader;
    }

    private SharedPreferences getSp(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mCustomSp == null) {
            this.mCustomSp = context2.getSharedPreferences(AppLogHelper.getInstanceSpName(this.appLogInstance, SP_CUSTOM_HEADER), 0);
        }
        return this.mCustomSp;
    }

    public void removeHeader(String str, w wVar) {
        w wVar2 = (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject customInfo = getCustomInfo((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (customInfo == null || !customInfo.has(str)) {
            return;
        }
        customInfo.remove(str);
        JSONObject jSONObject = new JSONObject();
        Utils.copy(jSONObject, customInfo);
        updateCustomInfo(jSONObject, wVar2);
    }

    private void updateCustomInfo(JSONObject jSONObject, w wVar) {
        w wVar2 = (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.customHeader = jSONObject;
        SharedPreferences sp = getSp((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (sp != null) {
            sp.edit().putString(CUSTOM_CUSTOM_INFO, jSONObject != null ? jSONObject.toString() : "").apply();
        }
        wVar2.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), jSONObject);
    }
}
