package com.bytedance.geckox.listener;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.Interceptor;
import com.bytedance.pipeline.listener.EventListener;
import com.bytedance.pipeline.listener.EventListenerWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ListenerProvider {
    private static final Map<Class<? extends Interceptor<?, ?>>, EventListenerWrapper> mMap = new HashMap();

    public static void registerEventListener(Class<? extends Interceptor<?, ?>> cls, EventListener eventListener) {
        Map<Class<? extends Interceptor<?, ?>>, EventListenerWrapper> map = mMap;
        synchronized (map) {
            EventListenerWrapper eventListenerWrapper = (EventListenerWrapper) ZeusTransformUtils.preCheckCast(map.get(cls), EventListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eventListenerWrapper == null) {
                eventListenerWrapper = new EventListenerWrapper(new EventListener[0]);
                map.put(cls, eventListenerWrapper);
            }
            eventListenerWrapper.addListener(eventListener);
        }
    }

    public static void unregisterEventListener(Class<? extends Interceptor<?, ?>> cls, EventListener eventListener) {
        Map<Class<? extends Interceptor<?, ?>>, EventListenerWrapper> map = mMap;
        synchronized (map) {
            EventListenerWrapper eventListenerWrapper = (EventListenerWrapper) ZeusTransformUtils.preCheckCast(map.get(cls), EventListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eventListenerWrapper == null) {
                return;
            }
            eventListenerWrapper.removeListener(eventListener);
        }
    }

    public static EventListener getEventListenerForInterceptor(Class<? extends Interceptor<?, ?>> cls) {
        EventListener eventListener;
        Map<Class<? extends Interceptor<?, ?>>, EventListenerWrapper> map = mMap;
        synchronized (map) {
            eventListener = (EventListener) ZeusTransformUtils.preCheckCast(map.get(cls), EventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return eventListener;
    }
}
