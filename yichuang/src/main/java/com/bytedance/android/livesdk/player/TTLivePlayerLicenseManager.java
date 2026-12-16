package com.bytedance.android.livesdk.player;

import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: TTLivePlayerLicenseManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/player/TTLivePlayerLicenseManager;", "", "()V", "initLicense", "", "hostService", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerHostService;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.am, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TTLivePlayerLicenseManager {
    public static final TTLivePlayerLicenseManager a = new TTLivePlayerLicenseManager();

    public final void a(ILivePlayerHostService iLivePlayerHostService) {
        kotlin.jvm.internal.l.e((ILivePlayerHostService) ZeusTransformUtils.wrapperContextForParams(iLivePlayerHostService, ILivePlayerHostService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "hostService");
    }

    private TTLivePlayerLicenseManager() {
    }
}
