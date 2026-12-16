package com.bytedance.android.livesdk.gift.lynxbanner;

import android.content.Context;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.AbsGiftBannerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.GiftBannerViewManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.PanelTopViewController;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LynxBannerGiftPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0016\u0010\r\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\b0\b0\u000eH\u0016¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/gift/lynxbanner/LynxBannerGiftPlugin;", "Lcom/bytedance/android/livesdk/gift/platform/business/AbsBannerGiftPlugin;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;)V", "canShowBanner", "", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "getBannerView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/AbsGiftBannerView;", "provideTopViewController", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopViewController;", "kotlin.jvm.PlatformType", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.lynxbanner.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxBannerGiftPlugin extends AbsBannerGiftPlugin {

    /* compiled from: LynxBannerGiftPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "visible", "", "kotlin.jvm.PlatformType", "service", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewService;", "invoke", "(Ljava/lang/Boolean;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewService;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.lynxbanner.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function2<Boolean, IPanelTopViewService, ab> {
        a() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"), (IPanelTopViewService) ZeusTransformUtils.preCheckCast(obj2, IPanelTopViewService.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Boolean bool, IPanelTopViewService iPanelTopViewService) {
            IPanelTopViewService iPanelTopViewService2 = (IPanelTopViewService) ZeusTransformUtils.wrapperContextForParams(iPanelTopViewService, IPanelTopViewService.class, "com.byted.broadcast.lite");
            l.d(iPanelTopViewService2, "service");
            l.b(bool, "visible");
            if (bool.booleanValue()) {
                AbsGiftBannerView g = LynxBannerGiftPlugin.this.g();
                if (iPanelTopViewService2.a() || g == null) {
                    return;
                }
                iPanelTopViewService2.a(g.getB());
                return;
            }
            iPanelTopViewService2.b();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxBannerGiftPlugin(com.bytedance.ies.sdk.widgets.a r3, android.content.Context r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.lynxbanner.LynxBannerGiftPlugin.<init>(com.bytedance.ies.sdk.widgets.a, android.content.Context):void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin
    public boolean b(c cVar) {
        l.d(cVar, "gift");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(cVar.J(), CharSequence.class, "com.byted.broadcast.lite");
        return !(charSequence == null || charSequence.length() == 0);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin
    public AbsGiftBannerView a(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aVar, "dataCenter");
        if (context2 != null) {
            c e = getB();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(e != null ? e.J() : null, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || charSequence.length() == 0)) {
                return (AbsGiftBannerView) ZeusTransformUtils.preCheckCast(GiftBannerViewManager.a.a(context2, aVar), AbsGiftBannerView.class, "com.byted.broadcast.lite");
            }
        }
        return super.a(context2, aVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public PanelTopViewController<Boolean> c() {
        return new PanelTopViewController<>((Observable) ZeusTransformUtils.preCheckCast(f(), Observable.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new a(), Function2.class, "com.byted.broadcast.lite"));
    }
}
