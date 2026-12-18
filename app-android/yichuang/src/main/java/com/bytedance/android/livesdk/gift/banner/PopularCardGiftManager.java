package com.bytedance.android.livesdk.gift.banner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.depend.LocationResult;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.rank.model.h;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PopularCardGiftManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\t\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0016\u0010\u0016\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0016J,\u0010\u0018\u001a\u00020\u000f2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\bH\u0002J\u0016\u0010\u001d\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0003R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/gift/banner/PopularCardGiftManager;", "Lcom/bytedance/android/livesdk/gift/platform/business/SimpleGiftPlugin;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;)V", "mIsQuerying", "", "getPluginGiftViewHolder", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/BaseLiveGiftViewHolder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "layoutInflater", "Landroid/view/LayoutInflater;", "logPopularCardClick", "", "leftCount", "", "desc", "", "roomId", "", "onSendGift", "panel", "openPopularCardDialog", "prop", "Lcom/bytedance/android/livesdk/gift/model/Prop;", "cityCode", "hasNearbyOption", "sendPopularCard", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.banner.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PopularCardGiftManager extends SimpleGiftPlugin {
    private boolean a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PopularCardGiftManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012F\u0010\u0002\u001aB\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/livesdk/rank/model/PopularStatus;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/Extra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.banner.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.b<h, Extra>> {
        final /* synthetic */ com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b;
        final /* synthetic */ Prop c;
        final /* synthetic */ String d;

        a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, Prop prop, String str) {
            this.b = bVar;
            this.c = prop;
            this.d = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.b<h, Extra> bVar) {
            h hVar;
            List list;
            PopularCardGiftManager.this.a(this.b, this.c, this.d, (bVar == null || (hVar = (h) ZeusTransformUtils.preCheckCast(bVar.data, h.class, "com.byted.broadcast.lite")) == null || (list = hVar.d) == null || !(((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true)) ? false : true);
            PopularCardGiftManager.this.a = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PopularCardGiftManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.banner.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b;
        final /* synthetic */ Prop c;
        final /* synthetic */ String d;

        b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, Prop prop, String str) {
            this.b = bVar;
            this.c = prop;
            this.d = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            PopularCardGiftManager.this.a(this.b, this.c, this.d, false);
            PopularCardGiftManager.this.a = false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PopularCardGiftManager(com.bytedance.ies.sdk.widgets.a r3, android.content.Context r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.banner.PopularCardGiftManager.<init>(com.bytedance.ies.sdk.widgets.a, android.content.Context):void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return f(bVar);
    }

    private final boolean f(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        String str;
        LocationResult currentLocation;
        if (!ZeusTransformUtils.instanceOf(bVar, g.class) || !ZeusTransformUtils.instanceOf(((g) ZeusTransformUtils.preCheckCast(bVar, g.class, "com.byted.broadcast.lite")).y(), Prop.class)) {
            return false;
        }
        Prop prop = (Prop) ZeusTransformUtils.preCheckCast(((g) ZeusTransformUtils.preCheckCast(bVar, g.class, "com.byted.broadcast.lite")).y(), Prop.class, "com.byted.broadcast.lite");
        if (prop == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
        }
        if (prop.propType != 4 || prop.banner == null) {
            return false;
        }
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        if (iHostContext == null || (currentLocation = iHostContext.getCurrentLocation()) == null || (str = currentLocation.cityCode) == null) {
            str = "";
        }
        if (this.a) {
            return true;
        }
        this.a = true;
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).queryPopularCardStatus(str).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(bVar, prop, str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(bVar, prop, str), Consumer.class, "com.byted.broadcast.lite"));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, Prop prop, String str, boolean z) {
        String str2;
        Room room = (Room) ZeusTransformUtils.preCheckCast(getB().b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        if (prop.count <= 0) {
            map.put("has_popularity_card", false);
            BannerInRoom bannerInRoom = prop.banner;
            l.b(bannerInRoom, "prop.banner");
            bannerInRoom.setHeight(306);
        } else {
            map.put("has_popularity_card", true);
            BannerInRoom bannerInRoom2 = prop.banner;
            l.b(bannerInRoom2, "prop.banner");
            bannerInRoom2.setHeight(z ? 444 : 373);
        }
        BannerInRoom bannerInRoom3 = prop.banner;
        l.b(bannerInRoom3, "prop.banner");
        bannerInRoom3.setWidth(280);
        BannerInRoom bannerInRoom4 = prop.banner;
        l.b(bannerInRoom4, "prop.banner");
        bannerInRoom4.setActionType(2);
        map.put("count", 1);
        map.put(DefaultLivePlayerActivity.ROOM_ID, room != null ? Long.valueOf(room.getId()) : 0);
        map.put("prop_def_id", Long.valueOf(bVar.s()));
        if (room == null || (str2 = room.getOwnerUserId()) == null) {
            str2 = "";
        }
        map.put("to_uid", str2);
        map.put("is_aweme_free_gift", 0);
        String o = bVar.o();
        l.b(o, "panel.describe");
        map.put("describe", o);
        map.put("next_expire", Long.valueOf(prop.nextExpire));
        map.put("city_code", str);
        map.put("has_options", Boolean.valueOf(z));
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            com.bytedance.android.livesdk.gift.banner.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), prop.banner, map);
        }
        int i = prop.count;
        String str3 = prop.description;
        l.b(str3, "prop.description");
        a(i, str3, room != null ? room.getId() : 0L);
        IGiftInternalService b2 = com.bytedance.android.livesdk.gift.util.a.b();
        if (b2 != null) {
            b2.a();
        }
    }

    private final void a(int i, String str, long j) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("cards_left", String.valueOf(i));
        map.put("cards_time", str);
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j));
        com.bytedance.android.livesdk.log.h.a().a("popular_card_click", map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(LayoutInflater layoutInflater) {
        l.d(layoutInflater, "layoutInflater");
        return (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b) ZeusTransformUtils.preCheckCast(new d(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_gift_popularcard_view_holder, "layout", "ttlive_gift_popularcard_view_holder"), (ViewGroup) null, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.class, "com.byted.broadcast.lite");
    }
}
