package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.a.c;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ToolbarAirdropGiftBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 &2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001&B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u001b\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u000fH\u0002J\b\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020\u0019H\u0002J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\rH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/ToolbarAirdropGiftBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "giftStatus", "", "isAnchor", "", "popupView", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView;", "roomId", "", "toolbarView", "Landroid/view/View;", "getGiftConfig", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftConfig;", "onChanged", "", "t", "onClick", v.a, "onLoad", "view", "onUnload", "refreshOtherToolbarInPosition", "showAirDrop", "showAirdropGiftDialog", "showEnablePopup", "updateStatus", "status", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarAirdropGiftBehavior implements Observer<com.bytedance.ies.sdk.widgets.d>, n.b {
    public static final a a = new a(null);
    private View b;
    private int c;
    private com.bytedance.ies.sdk.widgets.a d;
    private boolean e;
    private long f;
    private com.bytedance.android.live.core.widget.a.c g;
    private Context h;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getH() {
        return this.h;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ToolbarAirdropGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/ToolbarAirdropGiftBehavior$Companion;", "", "()V", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.b = view;
        this.d = aVar;
        Object b2 = aVar.b("data_is_anchor", false);
        l.b(b2, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
        this.e = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object b3 = aVar.b("data_room_id", 0L);
        l.b(b3, "dataCenter.get(WidgetConstant.DATA_ROOM_ID, 0L)");
        this.f = ((Number) ZeusTransformUtils.preCheckCast(b3, Number.class, "com.byted.broadcast.lite")).longValue();
        al.a().b(ToolbarButton.AIRDROP_GIFT.extended());
        Object b4 = aVar.b("data_airdrop_gift_status", 1);
        l.b(b4, "dataCenter.get(WidgetCon…AIRDROP_GIFT_STATUS_HIDE)");
        a(((Number) ZeusTransformUtils.preCheckCast(b4, Number.class, "com.byted.broadcast.lite")).intValue());
        aVar.b("data_airdrop_gift_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_is_hiding_landscape_buttons", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.widget.a.c cVar = this.g;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        com.bytedance.android.livesdk.gift.platform.airdropgift.a a2 = a();
        if (a2 == null) {
            Logger.e("ToolbarAirdropGiftBehavior", "onClick,airdrop config is null");
            return;
        }
        int i = this.c;
        if (i == 2) {
            au.a(a2.j);
        } else {
            if (i != 3) {
                return;
            }
            b();
        }
    }

    private final com.bytedance.android.livesdk.gift.platform.airdropgift.a a() {
        com.bytedance.ies.sdk.widgets.a aVar = this.d;
        if (aVar != null) {
            return (com.bytedance.android.livesdk.gift.platform.airdropgift.a) ZeusTransformUtils.preCheckCast(aVar.b("data_airdrop_gift_config", (Object) null), com.bytedance.android.livesdk.gift.platform.airdropgift.a.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    private final void a(int i) {
        com.bytedance.android.livesdk.gift.platform.airdropgift.a a2 = a();
        if (a2 == null) {
            Logger.e("ToolbarAirdropGiftBehavior", "updateStatus,airdrop config is null");
            View view = this.b;
            if (view != null) {
                ay.a(view);
                return;
            }
            return;
        }
        this.c = i;
        if (i == 1) {
            com.bytedance.android.live.core.widget.a.c cVar = this.g;
            if (cVar != null) {
                cVar.dismiss();
                this.g = (com.bytedance.android.live.core.widget.a.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.core.widget.a.c.class, "com.byted.broadcast.lite");
            }
        } else if (i == 2) {
            com.bytedance.android.live.core.widget.a.c cVar2 = this.g;
            if (cVar2 != null) {
                cVar2.dismiss();
                this.g = (com.bytedance.android.live.core.widget.a.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.core.widget.a.c.class, "com.byted.broadcast.lite");
            }
        } else {
            if (i != 3) {
                return;
            }
            if (a2.d) {
                c();
                a2.d = false;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.post((Runnable) ZeusTransformUtils.preCheckCast(new d(a2), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarAirdropGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.i$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements Runnable {
        final /* synthetic */ com.bytedance.android.livesdk.gift.platform.airdropgift.a b;

        d(com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar) {
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToolbarAirdropGiftBehavior toolbarAirdropGiftBehavior = ToolbarAirdropGiftBehavior.this;
            toolbarAirdropGiftBehavior.a(toolbarAirdropGiftBehavior.c != 1);
            View view = ToolbarAirdropGiftBehavior.this.b;
            if (!ZeusTransformUtils.instanceOf(view, e.class)) {
                view = null;
            }
            e eVar = (e) ZeusTransformUtils.preCheckCast(view, e.class, "com.byted.broadcast.lite");
            if (eVar != null) {
                eVar.a(ToolbarAirdropGiftBehavior.this.c, this.b);
            }
        }
    }

    private final void b() {
        com.bytedance.android.livesdk.ak.a.a().a(new bg(100));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        Integer num;
        Boolean bool;
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 == null) {
            return;
        }
        int hashCode = a2.hashCode();
        if (hashCode == -1512835642) {
            if (!a2.equals("data_airdrop_gift_status") || (num = (Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            l.b(num, "it");
            a(num.intValue());
            com.bytedance.android.livesdk.gift.platform.airdropgift.a.a.a(num.intValue(), a());
            return;
        }
        if (hashCode == 1883240861 && a2.equals("data_is_hiding_landscape_buttons") && (bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")) != null) {
            l.b(bool, "it");
            if (bool.booleanValue()) {
                com.bytedance.android.live.core.widget.a.c cVar = this.g;
                if (cVar != null) {
                    cVar.f();
                }
                this.g = (com.bytedance.android.live.core.widget.a.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.core.widget.a.c.class, "com.byted.broadcast.lite");
            }
        }
    }

    private final void c() {
        com.bytedance.android.livesdk.gift.platform.airdropgift.a a2 = a();
        if (a2 == null) {
            Logger.e("ToolbarAirdropGiftBehavior", "onClick,airdrop config is null");
            return;
        }
        View view = this.b;
        if (view != null) {
            view.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new c(view, this, a2), Runnable.class, "com.byted.broadcast.lite"), 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarAirdropGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/ToolbarAirdropGiftBehavior$showEnablePopup$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ ToolbarAirdropGiftBehavior b;
        final /* synthetic */ com.bytedance.android.livesdk.gift.platform.airdropgift.a c;

        c(View view, ToolbarAirdropGiftBehavior toolbarAirdropGiftBehavior, com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar) {
            this.a = view;
            this.b = toolbarAirdropGiftBehavior;
            this.c = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.c.i;
            if (str != null) {
                ToolbarAirdropGiftBehavior toolbarAirdropGiftBehavior = this.b;
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(toolbarAirdropGiftBehavior.getH(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context == null) {
                    throw new u("null cannot be cast to non-null type android.app.Activity");
                }
                com.bytedance.android.live.core.widget.a.c F = new c.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).f(true).b(str).b(3000L).e(false).d(false).d((int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getH(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3.0f)).F();
                F.b();
                F.a(this.a, 48, true);
                toolbarAirdropGiftBehavior.g = F;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        RoomAuthStatus roomAuthStatus;
        if (this.e) {
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.d;
        if (aVar != null) {
            aVar.a("data_has_air_drop_gift", Boolean.valueOf(z));
        }
        if (z) {
            al.a().a(ToolbarButton.AIRDROP_GIFT.extended());
            al.a().b(ToolbarButton.FAST_GIFT.extended());
            al.a().b(ToolbarButton.RECHARGE_GUIDE.extended());
            al.a().b(ToolbarButton.USER_FIRST_RECHARGE.extended());
            return;
        }
        al.a().b(ToolbarButton.AIRDROP_GIFT.extended());
        com.bytedance.ies.sdk.widgets.a aVar2 = this.d;
        Room room = aVar2 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        if ((room == null || (roomAuthStatus = room.mRoomAuthStatus) == null) ? true : roomAuthStatus.enableGift) {
            al.a().a(ToolbarButton.FAST_GIFT.extended());
            com.bytedance.ies.sdk.widgets.a aVar3 = this.d;
            FirstChargeCheck firstChargeCheck = aVar3 != null ? (FirstChargeCheck) ZeusTransformUtils.preCheckCast(aVar3.b("data_first_charge_in_room", (Object) null), FirstChargeCheck.class, "com.byted.broadcast.lite") : null;
            if (firstChargeCheck == null || !firstChargeCheck.isFirstCharge() || firstChargeCheck.getExtra() == null) {
                return;
            }
            SettingKey<Boolean> settingKey = LiveSettingKeys.TTLIVE_SHOW_NEWS_GIFT;
            l.b(settingKey, "LiveSettingKeys.TTLIVE_SHOW_NEWS_GIFT");
            Object value = settingKey.getValue();
            l.b(value, "LiveSettingKeys.TTLIVE_SHOW_NEWS_GIFT.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                FirstChargeCheck.FirstChargeCheckExtra extra = firstChargeCheck.getExtra();
                l.b(extra, "firstChargeCheck.extra");
                boolean z2 = false;
                if (extra.getRoomChargeType() == 3) {
                    FirstChargeCheck.FirstChargeCheckExtra extra2 = firstChargeCheck.getExtra();
                    l.b(extra2, "firstChargeCheck.extra");
                    if (extra2.getIntroBgImg() != null) {
                        FirstChargeCheck.FirstChargeCheckExtra extra3 = firstChargeCheck.getExtra();
                        l.b(extra3, "firstChargeCheck.extra");
                        ImageModel introBgImg = extra3.getIntroBgImg();
                        l.b(introBgImg, "firstChargeCheck.extra.introBgImg");
                        if (!af.a(introBgImg.getUrls())) {
                            FirstChargeCheck.FirstChargeCheckExtra extra4 = firstChargeCheck.getExtra();
                            l.b(extra4, "firstChargeCheck.extra");
                            ImageModel introBgImg2 = extra4.getIntroBgImg();
                            l.b(introBgImg2, "firstChargeCheck.extra.introBgImg");
                            String str = (String) ZeusTransformUtils.preCheckCast(introBgImg2.getUrls().get(0), String.class, "com.byted.broadcast.lite");
                            if (((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).isDownloaded(Uri.parse(str))) {
                                com.bytedance.ies.sdk.widgets.a aVar4 = this.d;
                                if (aVar4 != null) {
                                    aVar4.a("show_user_first_charge_icon", true);
                                    return;
                                }
                                return;
                            }
                            ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).tryDownloadImage(str, (IHostFrescoHelper.DownloadImageCallBack) ZeusTransformUtils.preCheckCast(new b(), IHostFrescoHelper.DownloadImageCallBack.class, "com.byted.broadcast.lite"));
                            return;
                        }
                    }
                }
                FirstChargeCheck.FirstChargeCheckExtra extra5 = firstChargeCheck.getExtra();
                l.b(extra5, "firstChargeCheck.extra");
                if (extra5.getRoomChargeType() != 4 || firstChargeCheck.getExtra().getRoomChargeBtnStaticImg() == null || af.a(firstChargeCheck.getExtra().getRoomChargeBtnStaticImg().getUrls()) || firstChargeCheck.getExtra().getRoomChargeBtnImg() == null || af.a(firstChargeCheck.getExtra().getRoomChargeBtnImg().getUrls())) {
                    return;
                }
                Context context = this.h;
                if (context != null) {
                    if (context == null) {
                        l.a();
                    }
                    if (ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite") != null) {
                        Context context2 = this.h;
                        if (context2 == null) {
                            l.a();
                        }
                        if (ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration() != null) {
                            Context context3 = this.h;
                            if (context3 == null) {
                                l.a();
                            }
                            if (ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getConfiguration().orientation != 1) {
                                z2 = true;
                            }
                        }
                    }
                }
                com.bytedance.ies.sdk.widgets.a aVar5 = this.d;
                if (aVar5 != null) {
                    aVar5.a("need_change_direction_when_show_recharge", Boolean.valueOf(z2));
                }
                com.bytedance.ies.sdk.widgets.a aVar6 = this.d;
                if (aVar6 != null) {
                    aVar6.a("show_user_first_charge_icon", true);
                    return;
                }
                return;
            }
            return;
        }
        al.a().b(ToolbarButton.FAST_GIFT.extended());
    }

    /* compiled from: ToolbarAirdropGiftBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/ToolbarAirdropGiftBehavior$refreshOtherToolbarInPosition$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$DownloadImageCallBack;", "onFailureImpl", "", "onNewResultImpl", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IHostFrescoHelper.DownloadImageCallBack {
        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.DownloadImageCallBack
        public void onFailureImpl() {
        }

        b() {
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.DownloadImageCallBack
        public void onNewResultImpl() {
            com.bytedance.ies.sdk.widgets.a aVar = ToolbarAirdropGiftBehavior.this.d;
            if (aVar != null) {
                aVar.a("show_user_first_charge_icon", true);
            }
        }
    }
}
