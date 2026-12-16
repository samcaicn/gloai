package com.bytedance.sdk.open.aweme.core.api;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OpenApiFactoryManager {
    private final Map<String, IOpenApiFactory> apiInstanceMap;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class b {
        static final OpenApiFactoryManager a = new OpenApiFactoryManager();
    }

    private OpenApiFactoryManager() {
        this.apiInstanceMap = new ConcurrentHashMap();
    }

    public static OpenApiFactoryManager getInst() {
        return b.a;
    }

    private <T extends IOpenApiFactory> T getOpenFactory(Class<T> cls) {
        IOpenApiFactory iOpenApiFactory;
        if (cls != null && (iOpenApiFactory = this.apiInstanceMap.get(cls.getName())) != null) {
            try {
                return (T) ZeusTransformUtils.preCheckCast(iOpenApiFactory, IOpenApiFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public <T extends IOpenApi> T createOpenApi(Context context, Class<T> cls) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cls == null) {
            return null;
        }
        Iterator<IOpenApiFactory> it = this.apiInstanceMap.values().iterator();
        while (it.hasNext()) {
            IOpenApiFactory iOpenApiFactory = (IOpenApiFactory) ZeusTransformUtils.preCheckCast(it.next(), IOpenApiFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iOpenApiFactory.apiClass() == cls) {
                return (T) iOpenApiFactory.createApi(context2);
            }
        }
        return null;
    }

    public <T extends IOpenApiFactory> void registerOpenApiFactory(T t) {
        IOpenApiFactory iOpenApiFactory = (IOpenApiFactory) ZeusTransformUtils.wrapperContextForParams(t, IOpenApiFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iOpenApiFactory != null) {
            this.apiInstanceMap.put(iOpenApiFactory.apiClass().getName(), iOpenApiFactory);
        }
    }
}
