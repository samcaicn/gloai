package com.bytedance.android.livesdk.openbroadcast;

import com.bytedance.android.livesdk.di.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;

/* compiled from: OpenBroadcastProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/openbroadcast/OpenBroadcastProvider;", "", "()V", "<set-?>", "Lcom/bytedance/android/livesdk/openbroadcast/IOpenBroadcast;", "openBroadcastService", "getOpenBroadcastService", "()Lcom/bytedance/android/livesdk/openbroadcast/IOpenBroadcast;", "setOpenBroadcastService", "(Lcom/bytedance/android/livesdk/openbroadcast/IOpenBroadcast;)V", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.z.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class OpenBroadcastProvider {
    public static final OpenBroadcastProvider a;
    private static IOpenBroadcast b;

    static {
        OpenBroadcastProvider openBroadcastProvider = new OpenBroadcastProvider();
        a = openBroadcastProvider;
        b.a().a(openBroadcastProvider);
    }

    private OpenBroadcastProvider() {
    }

    public final IOpenBroadcast a() {
        return b;
    }

    @Inject
    public final void a(IOpenBroadcast iOpenBroadcast) {
        b = (IOpenBroadcast) ZeusTransformUtils.wrapperContextForParams(iOpenBroadcast, IOpenBroadcast.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
