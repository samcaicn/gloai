package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.helper.CustomGiftHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.helper.GiftImageMaskHelper;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: SimpleSweepGiftViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\t\u001a\u0004\u0018\u00010\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002J\b\u0010\r\u001a\u00020\u000eH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0004J\u0006\u0010\u0019\u001a\u00020\bJ\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/SimpleSweepGiftViewHolder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/SimpleGiftViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "alreadySend", "", "getGiftImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "absPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getGiftImageMaskHelper", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/GiftImageMaskHelper;", "getGiftImageMaskView", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/GiftIconMaskView;", "giftAlreadySelected", "giftId", "", "isLastSendGift", "currentGiftId", "loadMaskThenShowSweepAnim", "", "markGiftAlreadySelected", "showSweepAnim", "updateSweepCount", "curGiftShowTimes", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class SimpleSweepGiftViewHolder extends n {
    private final CompositeDisposable a;

    public abstract GiftIconMaskView f();

    public abstract GiftImageMaskHelper g();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleSweepGiftViewHolder(View view) {
        super(view);
        kotlin.jvm.internal.l.d(view, "itemView");
        this.a = new CompositeDisposable();
    }

    public final boolean k() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        g().b();
        this.a.clear();
        if (bVar == null || bVar.w() || b(bVar.s()) || !ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return false;
        }
        Object y = bVar.y();
        if (y == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
        }
        com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
        if (cVar.N() == 0 || cVar.O() || c(cVar.d()) || c()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar2 = com.bytedance.android.livesdk.ao.b.gG;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.GIFT_SWEEP_LIGHT_SHOW_TIMES");
        Map map = (Map) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
        kotlin.jvm.internal.l.b(bVar2, "mPanel");
        String str = (String) ZeusTransformUtils.preCheckCast(map.get(String.valueOf(bVar2.s())), String.class, "com.byted.broadcast.lite");
        int parseInt = str != null ? Integer.parseInt(str) : 0;
        if (parseInt >= cVar.N()) {
            return false;
        }
        a(parseInt);
        Object y2 = bVar.y();
        if (y2 == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
        }
        ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y2, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).b(true);
        d();
        return true;
    }

    private final boolean c() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            Object y = bVar2.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            GiftExtraInfo a2 = com.bytedance.android.livesdk.gift.util.f.a(cVar.d());
            if (a2 != null) {
                boolean z = cVar.P() != null && cVar.P().a == 0;
                if (a2.subscribeGiftPackInfo != null) {
                    SubscribeGiftPackInfo subscribeGiftPackInfo = a2.subscribeGiftPackInfo;
                    if (subscribeGiftPackInfo == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    if (subscribeGiftPackInfo.relatedGiftId != 0 && z) {
                        return true;
                    }
                }
                if (!a2.giftBuffInfos.isEmpty()) {
                    com.bytedance.android.livesdk.ao.c<HashSet<String>> cVar2 = com.bytedance.android.livesdk.ao.b.gE;
                    kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.GIFT_HAS_SEND_IN_CLIENT");
                    if (((HashSet) ZeusTransformUtils.preCheckCast(cVar2.getValue(), HashSet.class, "com.byted.broadcast.lite")).contains(String.valueOf(cVar.d()))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final boolean b(long j) {
        if (com.bytedance.android.livesdk.gift.util.a.a() == null) {
            return false;
        }
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 == null) {
            kotlin.jvm.internal.l.a();
        }
        if (a2.p() == null) {
            return false;
        }
        GiftContext a3 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a3 == null) {
            kotlin.jvm.internal.l.a();
        }
        if (a3.p().a() == null) {
            return false;
        }
        GiftContext a4 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a4 == null) {
            kotlin.jvm.internal.l.a();
        }
        long giftId = ((GiftContext.DefaultGiftStruct) ZeusTransformUtils.preCheckCast(a4.p().a(), GiftContext.DefaultGiftStruct.class, "com.byted.broadcast.lite")).getGiftId();
        if (giftId == 0 && this.i == 0) {
            return true;
        }
        return giftId != 0 && giftId == j;
    }

    private final void a(int i) {
        com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar = com.bytedance.android.livesdk.ao.b.gG;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.GIFT_SWEEP_LIGHT_SHOW_TIMES");
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(cVar.getValue(), Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(map, "allTimes");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        map.put(String.valueOf(bVar.s()), String.valueOf(i + 1));
        com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar2 = com.bytedance.android.livesdk.ao.b.gG;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.GIFT_SWEEP_LIGHT_SHOW_TIMES");
        cVar2.setValue(map);
    }

    private final void d() {
        IHostFrescoHelper iHostFrescoHelper = (IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        iHostFrescoHelper.loadFirstAvailableImageBitmap(b(bVar), (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.preCheckCast(new a(), IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: SimpleSweepGiftViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/SimpleSweepGiftViewHolder$loadMaskThenShowSweepAnim$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "fail", "", "failObject", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IHostFrescoHelper.GetBitmapCallBack {
        a() {
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void onNewResultImpl(Bitmap bitmap) {
            kotlin.jvm.internal.l.d(bitmap, "bitmap");
            SimpleSweepGiftViewHolder.this.g().a(bitmap);
            SimpleSweepGiftViewHolder.this.g().a();
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void fail(IHostFrescoHelper.BitmapDataSource failObject) {
            GiftIconMaskView f = SimpleSweepGiftViewHolder.this.f();
            if (f != null) {
                glide.setVisibility(8);
            }
        }
    }

    private final boolean c(long j) {
        com.bytedance.android.livesdk.ao.c<HashSet<String>> cVar = com.bytedance.android.livesdk.ao.b.gF;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.GIF…ELECTED_BY_USER_IN_CLIENT");
        return ((HashSet) ZeusTransformUtils.preCheckCast(cVar.getValue(), HashSet.class, "com.byted.broadcast.lite")).contains(String.valueOf(j));
    }

    public final void a(long j) {
        HashSet<String> hashSet = (HashSet) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gF.getValue(), HashSet.class, "com.byted.broadcast.lite");
        hashSet.add(String.valueOf(j));
        com.bytedance.android.livesdk.ao.b.gF.setValue(hashSet);
    }

    private final ImageModel b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            Object y = bVar.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c b = CustomGiftHelper.b((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"));
            if (b != null) {
                return b.b();
            }
        }
        return bVar.r();
    }
}
