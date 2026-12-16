package com.bytedance.applog.server;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.engine.Engine;
import com.bytedance.applog.priority.EventPriorityItem;
import com.bytedance.applog.util.EncryptUtils;
import com.bytedance.bdinstall.Level;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ApiParamsUtil {
    private static final String SEND_TAIL_ENCRYPT = "?tt_data=a";
    private final AppLogInstance appLogInstance;

    public ApiParamsUtil(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
    }

    public String[] getSendLogUris(Engine engine, boolean z, EventPriorityItem eventPriorityItem) {
        String[] priorityUris;
        UriConfig uriConfig = engine.getUriConfig();
        String[] realUris = z ? uriConfig.getRealUris() : uriConfig.getSendUris();
        if (eventPriorityItem != null && (priorityUris = eventPriorityItem.getPriorityUris(realUris, UriConfig.PATH_SEND)) != null && priorityUris.length > 0) {
            realUris = priorityUris;
        }
        return encryptSendLogUris((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(engine.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), realUris);
    }

    public String[] encryptSendLogUris(Context context, String[] strArr) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            strArr2[i] = encryptSendLogUri(context2, strArr[i]);
        }
        return strArr2;
    }

    public String encryptSendLogUri(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.appLogInstance.getEncryptAndCompress()) {
            str = str + SEND_TAIL_ENCRYPT;
        }
        return Api.filterQuery(this.appLogInstance.addNetCommonParams(context2, str, true, Level.L1), EncryptUtils.KEYS_REPORT_QUERY);
    }

    public <T> T getValue(JSONObject jSONObject, String str, T t, Class<T> cls) {
        if (jSONObject == null) {
            return (T) this.appLogInstance.getHeaderValue(str, t, cls);
        }
        T t2 = null;
        Object opt = jSONObject.opt(str);
        if (opt != null && cls != null) {
            try {
                t2 = cls.cast(opt);
            } catch (Throwable th) {
                this.appLogInstance.getLogger().error(Collections.singletonList("ApiParamsUtil"), "getValue cast failed", th, new Object[0]);
            }
        }
        return t2 == null ? t : t2;
    }
}
