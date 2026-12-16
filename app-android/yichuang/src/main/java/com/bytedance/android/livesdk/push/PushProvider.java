package com.bytedance.android.livesdk.push;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;

/* compiled from: PushProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R*\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@GX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/push/PushProvider;", "", "()V", "<set-?>", "Lcom/bytedance/android/live/base/api/push/ILivePushWrapper;", "livePush", "getLivePush", "()Lcom/bytedance/android/live/base/api/push/ILivePushWrapper;", "setLivePush", "(Lcom/bytedance/android/live/base/api/push/ILivePushWrapper;)V", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.push.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PushProvider {
    public static final PushProvider a;
    private static ILivePushWrapper b;

    static {
        PushProvider pushProvider = new PushProvider();
        a = pushProvider;
        com.bytedance.android.livesdk.di.b.a().a(pushProvider);
    }

    private PushProvider() {
    }

    public final ILivePushWrapper a() {
        return b;
    }

    @Inject
    public final void a(ILivePushWrapper iLivePushWrapper) {
        b = (ILivePushWrapper) ZeusTransformUtils.wrapperContextForParams(iLivePushWrapper, ILivePushWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
