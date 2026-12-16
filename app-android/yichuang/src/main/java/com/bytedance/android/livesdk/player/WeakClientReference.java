package com.bytedance.android.livesdk.player;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* compiled from: ClientReference.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00030\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/player/WeakClientReference;", "Lcom/bytedance/android/livesdk/player/IClientReference;", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "weakClient", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "get", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.ao, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WeakClientReference implements IClientReference {
    private final WeakReference<ILivePlayerClient> a;

    public WeakClientReference(ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iLivePlayerClient2, "client");
        this.a = new WeakReference<>(iLivePlayerClient2);
    }

    @Override // com.bytedance.android.livesdk.player.IClientReference
    /* renamed from: a */
    public ILivePlayerClient getA() {
        return (ILivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
