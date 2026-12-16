package com.bytedance.android.livesdk.wminigame;

import com.bytedance.android.livesdk.di.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;

/* compiled from: WMiniGameProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u0004\u0018\u00010\u0004R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/wminigame/WMiniGameProvider;", "", "()V", "<set-?>", "Lcom/bytedance/android/livesdk/wminigame/IWMiniGameService;", "wWMiniGameService", "getWWMiniGameService", "()Lcom/bytedance/android/livesdk/wminigame/IWMiniGameService;", "setWWMiniGameService", "(Lcom/bytedance/android/livesdk/wminigame/IWMiniGameService;)V", "getWMiniGameService", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.au.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class WMiniGameProvider {
    public static final WMiniGameProvider a;
    private static IWMiniGameService b;

    static {
        WMiniGameProvider wMiniGameProvider = new WMiniGameProvider();
        a = wMiniGameProvider;
        b.a().a(wMiniGameProvider);
    }

    private WMiniGameProvider() {
    }

    @Inject
    public final void a(IWMiniGameService iWMiniGameService) {
        b = (IWMiniGameService) ZeusTransformUtils.wrapperContextForParams(iWMiniGameService, IWMiniGameService.class, "com.byted.broadcast.lite");
    }

    public final IWMiniGameService a() {
        return b;
    }
}
