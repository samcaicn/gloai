package com.bytedance.android.livesdk.gift.defaultbanner;

import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: NormalBannerGiftPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/defaultbanner/NormalBannerGiftPlugin;", "Lcom/bytedance/android/livesdk/gift/platform/business/AbsBannerGiftPlugin;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;)V", "canShowBanner", "", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.defaultbanner.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NormalBannerGiftPlugin extends AbsBannerGiftPlugin {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NormalBannerGiftPlugin(com.bytedance.ies.sdk.widgets.a r3, android.content.Context r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.defaultbanner.NormalBannerGiftPlugin.<init>(com.bytedance.ies.sdk.widgets.a, android.content.Context):void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin
    public boolean b(c cVar) {
        l.d(cVar, "gift");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(cVar.J(), CharSequence.class, "com.byted.broadcast.lite");
        return (!(charSequence == null || charSequence.length() == 0) || cVar.I() == null || cVar.E() || cVar.getType() == 11 || cVar.getType() == 12) ? false : true;
    }
}
