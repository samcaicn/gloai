package com.meicam.sdk;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsUnityPluginHelper {
    private static AtomicReference<EventCallback> m_eventCallback = new AtomicReference<>(null);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface EventCallback {
        void onPluginEvent(int i);
    }

    public static void onPluginEvent(int i) {
        EventCallback eventCallback = m_eventCallback.get();
        if (eventCallback != null) {
            try {
                eventCallback.onPluginEvent(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void setEventCallback(EventCallback eventCallback) {
        m_eventCallback.set(eventCallback);
    }
}
