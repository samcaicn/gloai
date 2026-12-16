package com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods;

import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.util.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DismissGiftPanelMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/jsbridge/methods/DismissGiftPanelMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "", "()V", "invoke", "p0", "p1", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.b.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DismissGiftPanelMethod extends f<Object, Object> {
    public static final DismissGiftPanelMethod a = new DismissGiftPanelMethod();

    private DismissGiftPanelMethod() {
    }

    public Object invoke(Object obj, g gVar) {
        l.d(obj, "p0");
        l.d(gVar, "p1");
        IGiftInternalService b = a.b();
        if (b == null) {
            return null;
        }
        b.a();
        return null;
    }
}
