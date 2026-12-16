package com.bytedance.android.livesdk.gift.portal;

import android.content.Context;
import android.content.DialogInterface;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.widget.k;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PortalGiftManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rH\u0016J&\u0010\u000e\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0011H\u0016¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/gift/portal/PortalGiftManager;", "Lcom/bytedance/android/livesdk/gift/platform/business/AbsBannerGiftPlugin;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;)V", "canShowBanner", "", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "needSendGiftAsync", "panel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "onSendGiftAsync", "", "callback", "Lcom/bytedance/android/live/core/utils/functional/Consumer;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.portal.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PortalGiftManager extends AbsBannerGiftPlugin {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PortalGiftManager(com.bytedance.ies.sdk.widgets.a r3, android.content.Context r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.portal.PortalGiftManager.<init>(com.bytedance.ies.sdk.widgets.a, android.content.Context):void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean e(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (!ZeusTransformUtils.instanceOf(bVar != null ? bVar.y() : null, c.class)) {
            return false;
        }
        Object y = bVar.y();
        if (y != null) {
            return ((c) ZeusTransformUtils.preCheckCast(y, c.class, "com.byted.broadcast.lite")).E();
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, com.bytedance.android.live.core.utils.a.a<Boolean> aVar) {
        f user;
        com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar != null ? bVar.y() : null, c.class)) {
            Object y = bVar.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            if (!((c) ZeusTransformUtils.preCheckCast(y, c.class, "com.byted.broadcast.lite")).E()) {
                if (aVar2 != null) {
                    aVar2.accept(false);
                    return;
                }
                return;
            }
        }
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        Room room = (Room) ZeusTransformUtils.preCheckCast(getB().b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        h a2 = (iUserService == null || (user = iUserService.user()) == null) ? null : user.a();
        if (iMicRoomService == null || !iMicRoomService.willNext(room)) {
            if (aVar2 != null) {
                aVar2.accept(false);
                return;
            }
            return;
        }
        if (l.a(room != null ? room.getOwnerUserId() : null, a2 != null ? a2.getId() : null)) {
            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_end_status, "string", "ttlive_mic_room_end_status"), new Object[]{5}));
            if (aVar2 != null) {
                aVar2.accept(true);
                return;
            }
            return;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ep;
        l.b(cVar, "LivePluginProperties.MIC_ROOM_GIFT_NOTIFY");
        if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (aVar2 != null) {
                aVar2.accept(false);
            }
        } else {
            k.a a3 = k.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            a3.d(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_end_tip, "string", "ttlive_mic_room_end_tip"));
            a3.b(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new a(aVar2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(aVar2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).c();
            com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.ep;
            l.b(cVar2, "LivePluginProperties.MIC_ROOM_GIFT_NOTIFY");
            cVar2.setValue(true);
        }
    }

    /* compiled from: PortalGiftManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.portal.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements DialogInterface.OnClickListener {
        final /* synthetic */ com.bytedance.android.live.core.utils.a.a a;

        a(com.bytedance.android.live.core.utils.a.a aVar) {
            this.a = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.utils.a.a aVar = this.a;
            if (aVar != null) {
                aVar.accept(false);
            }
            dialogInterface2.dismiss();
        }
    }

    /* compiled from: PortalGiftManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.portal.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements DialogInterface.OnClickListener {
        final /* synthetic */ com.bytedance.android.live.core.utils.a.a a;

        b(com.bytedance.android.live.core.utils.a.a aVar) {
            this.a = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.utils.a.a aVar = this.a;
            if (aVar != null) {
                aVar.accept(true);
            }
            dialogInterface2.dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin
    public boolean b(c cVar) {
        l.d(cVar, "gift");
        return cVar.E() && cVar.I() != null;
    }
}
