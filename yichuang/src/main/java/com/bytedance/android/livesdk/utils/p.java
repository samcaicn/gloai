package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.OnLiveWsMessageReceiveListener;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: DelegateOnLiveWsMessageReceiveListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p implements OnLiveWsMessageReceiveListener {
    private com.bytedance.android.live.core.utils.a.d<OnLiveWsMessageReceiveListener> a = com.bytedance.android.live.core.utils.a.d.a();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(LiveWsConnectState liveWsConnectState, JSONObject jSONObject, OnLiveWsMessageReceiveListener onLiveWsMessageReceiveListener) {
        ((OnLiveWsMessageReceiveListener) ZeusTransformUtils.wrapperContextForParams(onLiveWsMessageReceiveListener, OnLiveWsMessageReceiveListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onReceiveConnectEvent(liveWsConnectState, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.ws.OnLiveWsMessageReceiveListener
    public void onReceiveConnectEvent(final LiveWsConnectState liveWsConnectState, final JSONObject jSONObject) {
        this.a.a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.utils.-$$Lambda$p$lRPZGdorn7bI2CKSw90swaOS8Iw
            public final void accept(Object obj) {
                p.a(LiveWsConnectState.this, jSONObject, (OnLiveWsMessageReceiveListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(LiveWsMessage liveWsMessage, OnLiveWsMessageReceiveListener onLiveWsMessageReceiveListener) {
        ((OnLiveWsMessageReceiveListener) ZeusTransformUtils.wrapperContextForParams(onLiveWsMessageReceiveListener, OnLiveWsMessageReceiveListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onReceiveMsg(liveWsMessage);
    }

    @Override // com.bytedance.android.livesdkapi.ws.OnLiveWsMessageReceiveListener
    public void onReceiveMsg(final LiveWsMessage liveWsMessage) {
        this.a.a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.utils.-$$Lambda$p$JThEDGnXdRL93gqPDv4ilapAFPA
            public final void accept(Object obj) {
                p.a(LiveWsMessage.this, (OnLiveWsMessageReceiveListener) obj);
            }
        });
    }

    public void a(OnLiveWsMessageReceiveListener onLiveWsMessageReceiveListener) {
        this.a = com.bytedance.android.live.core.utils.a.d.b((OnLiveWsMessageReceiveListener) ZeusTransformUtils.wrapperContextForParams(onLiveWsMessageReceiveListener, OnLiveWsMessageReceiveListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
