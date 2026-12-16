package com.bytedance.android.livesdk.player;

import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerApi;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LivePlayerNetwork.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerNetwork;", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerNetwork;", "()V", "apiHost", "", "createLivePlayerAPI", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerApi;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.player.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerNetwork implements ILivePlayerNetwork {
    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
    public String apiHost() {
        return "aweme.snssdk.com";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
    public ILivePlayerApi createLivePlayerAPI() {
        Object a = com.bytedance.android.live.network.b.a().a(ILivePlayerApi.class);
        kotlin.jvm.internal.l.b(a, "LiveClient.get().getServ…ivePlayerApi::class.java)");
        return (ILivePlayerApi) ZeusTransformUtils.preCheckCast(a, ILivePlayerApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
