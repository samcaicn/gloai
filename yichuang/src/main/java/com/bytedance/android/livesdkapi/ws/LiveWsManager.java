package com.bytedance.android.livesdkapi.ws;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveWsManager {
    private static volatile LiveWsManager ourInstance;
    private WeakReference<LiveWsBridge> liveWsBridgeWeakRef = null;
    private WeakReference<OnLiveWsConnectListener> liveWsConnectListenerWeakRef = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface OnLiveWsConnectListener {
        void onConnected();

        void onDisconnect();
    }

    public static LiveWsManager getInstance() {
        if (ourInstance == null) {
            synchronized (LiveWsMessage.class) {
                ourInstance = new LiveWsManager();
            }
        }
        return ourInstance;
    }

    private LiveWsManager() {
    }

    public void connect(LiveWsBridge liveWsBridge) {
        this.liveWsBridgeWeakRef = new WeakReference<>((LiveWsBridge) ZeusTransformUtils.wrapperContextForParams(liveWsBridge, LiveWsBridge.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        WeakReference<OnLiveWsConnectListener> weakReference = this.liveWsConnectListenerWeakRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((OnLiveWsConnectListener) ZeusTransformUtils.preCheckCast(this.liveWsConnectListenerWeakRef.get(), OnLiveWsConnectListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onConnected();
    }

    public void disconnect() {
        WeakReference<LiveWsBridge> weakReference = this.liveWsBridgeWeakRef;
        if (weakReference == null) {
            return;
        }
        LiveWsBridge liveWsBridge = (LiveWsBridge) ZeusTransformUtils.preCheckCast(weakReference.get(), LiveWsBridge.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveWsBridge != null && liveWsBridge.isConnected()) {
            liveWsBridge.unregisterChannel();
        }
        WeakReference<OnLiveWsConnectListener> weakReference2 = this.liveWsConnectListenerWeakRef;
        if (weakReference2 != null && weakReference2.get() != null) {
            ((OnLiveWsConnectListener) ZeusTransformUtils.preCheckCast(this.liveWsConnectListenerWeakRef.get(), OnLiveWsConnectListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDisconnect();
        }
        this.liveWsBridgeWeakRef = null;
    }

    public boolean isWsConnected() {
        LiveWsBridge liveWsBridge;
        WeakReference<LiveWsBridge> weakReference = this.liveWsBridgeWeakRef;
        if (weakReference == null || (liveWsBridge = (LiveWsBridge) ZeusTransformUtils.preCheckCast(weakReference.get(), LiveWsBridge.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return false;
        }
        return liveWsBridge.isConnected();
    }

    public void setLiveWsConnectListener(OnLiveWsConnectListener onLiveWsConnectListener) {
        OnLiveWsConnectListener onLiveWsConnectListener2 = (OnLiveWsConnectListener) ZeusTransformUtils.wrapperContextForParams(onLiveWsConnectListener, OnLiveWsConnectListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (onLiveWsConnectListener2 != null) {
            this.liveWsConnectListenerWeakRef = new WeakReference<>(onLiveWsConnectListener2);
        } else {
            this.liveWsConnectListenerWeakRef = null;
        }
    }
}
