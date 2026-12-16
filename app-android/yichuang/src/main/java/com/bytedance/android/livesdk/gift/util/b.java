package com.bytedance.android.livesdk.gift.util;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.imagepipeline.common.d;
import com.facebook.imagepipeline.core.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: GiftImageCacheHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u000e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0004\u001a \u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¨\u0006\u000e"}, d2 = {"loadFirstPanelIconIntoCache", "", "giftList", "", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "loadGiftIconIntoCache", "loadGiftImages", "gift", "loadImageIntoCache", "image", "Lcom/bytedance/android/live/base/model/ImageModel;", "height", "", "width", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class b {
    public static final void a() {
        Iterator<List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>>> it = f.l().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ZeusTransformUtils.preCheckCast(it.next(), List.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar.y(), c.class)) {
                    Object y = bVar.y();
                    if (y == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                    }
                    a((c) ZeusTransformUtils.preCheckCast(y, c.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    public static final void a(c cVar) {
        l.d(cVar, "gift");
        a(cVar.n(), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_left_logo_height, "dimen", "ttlive_gift_left_logo_height")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_left_logo_width, "dimen", "ttlive_gift_left_logo_width")));
        a(cVar.b(), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_panel_icon_size, "dimen", "ttlive_gift_panel_icon_size")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_panel_icon_size, "dimen", "ttlive_gift_panel_icon_size")));
    }

    public static final void a(ImageModel imageModel, int i, int i2) {
        if (imageModel != null) {
            com.facebook.imagepipeline.k.b[] a = x.a(imageModel, new d(i2, i), (com.facebook.imagepipeline.k.d) null);
            h c = com.facebook.drawee.backends.pipeline.c.c();
            if (c.a(a[0])) {
                return;
            }
            c.c(a[0], (Object) null);
        }
    }
}
