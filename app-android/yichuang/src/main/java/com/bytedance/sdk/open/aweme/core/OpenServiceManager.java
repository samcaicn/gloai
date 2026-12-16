package com.bytedance.sdk.open.aweme.core;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OpenServiceManager {
    private static final String TAG = "OpenServiceManager";
    private final Map<String, Object> serviceInstanceMap;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class b {
        static final OpenServiceManager a = new OpenServiceManager();
    }

    private OpenServiceManager() {
        this.serviceInstanceMap = new ConcurrentHashMap();
    }

    public static OpenServiceManager getInst() {
        return b.a;
    }

    public <T extends IOpenService> T getService(Class<T> cls) {
        Object obj;
        if (cls != null && (obj = this.serviceInstanceMap.get(cls.getName())) != null) {
            try {
                return (T) ZeusTransformUtils.preCheckCast(obj, IOpenService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public <T extends IOpenService> void registerService(Class<T> cls, T t) {
        IOpenService iOpenService = (IOpenService) ZeusTransformUtils.wrapperContextForParams(t, IOpenService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cls == null || iOpenService == null) {
            return;
        }
        this.serviceInstanceMap.put(cls.getName(), iOpenService);
    }
}
