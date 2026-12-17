package com.bytedance.android.livesdk.gift.redpacket;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.ao;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.h;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RedPacketGiftManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/gift/redpacket/RedPacketGiftManager;", "Lcom/bytedance/android/livesdk/gift/platform/business/SimpleGiftPlugin;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;)V", "getPluginGiftViewHolder", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/BaseLiveGiftViewHolder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "layoutInflater", "Landroid/view/LayoutInflater;", "getWrappedGiftPanel", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "onGiftSelected", "", "panel", "redPacketClick", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.redpacket.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RedPacketGiftManager extends SimpleGiftPlugin {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RedPacketGiftManager(com.bytedance.ies.sdk.widgets.a r3, android.content.Context r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.redpacket.RedPacketGiftManager.<init>(com.bytedance.ies.sdk.widgets.a, android.content.Context):void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(b<?> bVar) {
        w<GiftContext.DefaultGiftStruct> p;
        GiftContext.DefaultGiftStruct defaultGiftStruct;
        if (bVar == null || bVar.a != 5) {
            return false;
        }
        e();
        c cVar = new c();
        GiftContext a = com.bytedance.android.livesdk.gift.util.a.a();
        cVar.a((a == null || (p = a.p()) == null || (defaultGiftStruct = (GiftContext.DefaultGiftStruct) ZeusTransformUtils.preCheckCast(p.a(), GiftContext.DefaultGiftStruct.class, "com.byted.broadcast.lite")) == null) ? 0L : defaultGiftStruct.getGiftId());
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.f(new LocateGiftInfo(0, cVar, null, 0, false, true, false, 77, null)), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        return true;
    }

    private final void e() {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(getB().b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        Room room = (Room) ZeusTransformUtils.preCheckCast(getB().b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        l.b(bool, "isAnchor");
        if (bool.booleanValue() && iMicRoomService != null && iMicRoomService.willNext(room)) {
            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_end_status, "string", "ttlive_mic_room_end_status"), new Object[]{5}));
        } else {
            com.bytedance.android.livesdk.ak.a.a().a(new ao(0));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b<b<?>> a(LayoutInflater layoutInflater) {
        l.d(layoutInflater, "layoutInflater");
        return (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b) ZeusTransformUtils.preCheckCast(new n(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_gift_simple_view_holder, "layout", "ttlive_gift_simple_view_holder"), (ViewGroup) null, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public b<?> a(c cVar) {
        l.d(cVar, "gift");
        if (cVar.getType() == 3) {
            return (b) ZeusTransformUtils.preCheckCast(new h(cVar), b.class, "com.byted.broadcast.lite");
        }
        return super.a(cVar);
    }
}
