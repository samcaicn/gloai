package com.bytedance.android.livesdk.gift.platform.business.dialog.topview;

import android.content.Context;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GiftBannerViewManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/GiftBannerViewManager;", "", "()V", "mNewLynxGiftBannerView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/NewLynxGiftBannerView;", "providerNewLynxGiftBanner", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "release", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftBannerViewManager {
    public static final GiftBannerViewManager a = new GiftBannerViewManager();
    private static NewLynxGiftBannerView b;

    private GiftBannerViewManager() {
    }

    public final NewLynxGiftBannerView a(Context context, a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "dataCenter");
        if (b == null) {
            b = new NewLynxGiftBannerView(context2, aVar, 0, 4, null);
        }
        NewLynxGiftBannerView newLynxGiftBannerView = b;
        if (newLynxGiftBannerView == null) {
            l.a();
        }
        return newLynxGiftBannerView;
    }

    public final void a() {
        NewLynxGiftBannerView newLynxGiftBannerView = b;
        if (newLynxGiftBannerView != null) {
            newLynxGiftBannerView.k();
        }
        b = (NewLynxGiftBannerView) ZeusTransformUtils.preCheckCast((Object) null, NewLynxGiftBannerView.class, "com.byted.broadcast.lite");
    }
}
