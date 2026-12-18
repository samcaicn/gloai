package com.bytedance.android.livesdk.gift.platform.core.manager;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.ag;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftEffectBehavior;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.ar;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: GiftEffectManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020\u000bH\u0002J\u0012\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0004H\u0002J\u001e\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-H\u0007J\u0010\u0010.\u001a\u00020(2\b\u0010/\u001a\u0004\u0018\u00010\u001eJ \u00100\u001a\u00020(2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00101\u001a\u00020 2\u0006\u00102\u001a\u00020\u000eH\u0007J\u001c\u00103\u001a\u00020(2\u0006\u00104\u001a\u0002052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-H\u0002J\b\u00106\u001a\u00020(H\u0002J\b\u00107\u001a\u00020(H\u0002J\u000e\u00108\u001a\u00020(2\u0006\u0010/\u001a\u00020\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/manager/GiftEffectManager;", "", "()V", "CLEAR_SCREEN_DEGRADE_NO_GIFT_EFFECT", "", "GIFT_EFFECT_SWITCH", "GIFT_EFFECT_SWITCH_DEGRADE", "NO_GIFT_EFFECT_SWITCH", "TAG", "", "currentIsClearScreen", "", "currentIsHorizontal", "currentRoomId", "", "degradeFuncEnable", "degradeStrategy", "getDegradeStrategy", "()I", "degradeStrategy$delegate", "Lkotlin/Lazy;", "giftEffectIsOpen", "giftEffectSwitchObserver", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "getGiftEffectSwitchObserver", "()Landroid/arch/lifecycle/Observer;", "giftEffectSwitchObserver$delegate", "mDataCenter", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mDialogContext", "Landroid/content/Context;", "showingDialog", "Landroid/app/AlertDialog;", "dialogCanShow", "giftNotIsFromMe", "fromUser", "Lcom/bytedance/android/live/base/model/user/User;", "handleDegradeEvent", "", "level", "interceptGiftMsg", "message", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "loadGiftEffectBehavior", "dataCenter", "loadGiftEffectSwitchObserver", "context", "roomId", "notifyTextScreenArea", "msg", "Lcom/bytedance/android/livesdk/message/model/GiftMessage;", "tipCloseGiftEffect", "tipOpenClearScreen", "unloadGiftEffectSwitchObserver", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.manager.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftEffectManager {
    private static WeakReference<Context> e;
    private static WeakReference<com.bytedance.ies.sdk.widgets.a> f;
    private static WeakReference<AlertDialog> g;
    private static long h;
    private static boolean i;
    private static boolean j;
    public static final GiftEffectManager a = new GiftEffectManager();
    private static boolean b = true;
    private static boolean c = true;
    private static final g d = h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));
    private static final g k = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));

    private final int a() {
        return ((Number) ZeusTransformUtils.preCheckCast(d.a(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final Observer<com.bytedance.ies.sdk.widgets.d> b() {
        return (Observer) ZeusTransformUtils.preCheckCast(k.a(), Observer.class, "com.byted.broadcast.lite");
    }

    static {
        com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.performance.d_.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.livesdk.performance.d>() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.b.1
            public /* synthetic */ void accept(Object obj) {
                a((com.bytedance.android.livesdk.performance.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.performance.d_.class, "com.byted.broadcast.lite"));
            }

            public final void a(com.bytedance.android.livesdk.performance.d dVar) {
                l.b(dVar, "it");
                if (dVar.a()) {
                    GiftEffectManager.a.a(dVar.b());
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.ak.a.a().a(HorizontalPlayEvent.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<HorizontalPlayEvent>() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.b.2
            public /* synthetic */ void accept(Object obj) {
                a((HorizontalPlayEvent) ZeusTransformUtils.preCheckCast(obj, HorizontalPlayEvent.class, "com.byted.broadcast.lite"));
            }

            public final void a(HorizontalPlayEvent horizontalPlayEvent) {
                GiftEffectManager giftEffectManager = GiftEffectManager.a;
                GiftEffectManager.j = true;
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.chatroom.event.f.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.livesdk.chatroom.event.f>() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.b.3
            public /* synthetic */ void accept(Object obj) {
                a((com.bytedance.android.livesdk.chatroom.event.f) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.chatroom.event.f.class, "com.byted.broadcast.lite"));
            }

            public final void a(com.bytedance.android.livesdk.chatroom.event.f fVar) {
                WeakReference a2;
                com.bytedance.ies.sdk.widgets.a aVar;
                GiftEffectManager giftEffectManager = GiftEffectManager.a;
                GiftEffectManager.i = fVar.a;
                if (!fVar.a || (a2 = GiftEffectManager.a(GiftEffectManager.a)) == null || (aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(a2.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                aVar.a("cmd_clear_gift_message", new Object());
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    private GiftEffectManager() {
    }

    public static final /* synthetic */ WeakReference a(GiftEffectManager giftEffectManager) {
        return f;
    }

    public static final /* synthetic */ WeakReference b(GiftEffectManager giftEffectManager) {
        return e;
    }

    public static final /* synthetic */ boolean c(GiftEffectManager giftEffectManager) {
        return c;
    }

    /* compiled from: GiftEffectManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.manager.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<Integer> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_GIFT_EFFECT_CONTROL;
            l.b(settingKey, "LiveSettingKeys.LIVE_GIFT_EFFECT_CONTROL");
            return (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: GiftEffectManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.manager.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<Observer<com.bytedance.ies.sdk.widgets.d>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Observer<com.bytedance.ies.sdk.widgets.d> invoke() {
            return (Observer) ZeusTransformUtils.preCheckCast(new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.b.b.1
                public /* synthetic */ void onChanged(Object obj) {
                    a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
                }

                public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
                    int i;
                    String str;
                    WeakReference a2;
                    com.bytedance.ies.sdk.widgets.a aVar;
                    Boolean bool;
                    GiftEffectManager giftEffectManager = GiftEffectManager.a;
                    boolean z = true;
                    if (dVar != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(true), Boolean.class, "com.byted.broadcast.lite")) != null) {
                        z = bool.booleanValue();
                    }
                    GiftEffectManager.c = z;
                    if (!GiftEffectManager.c(GiftEffectManager.a) && (a2 = GiftEffectManager.a(GiftEffectManager.a)) != null && (aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(a2.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) != null) {
                        aVar.a("cmd_clear_gift_message", new Object());
                    }
                    if (GiftEffectManager.c(GiftEffectManager.a)) {
                        i = R.string.ttlive_gift_tip_open_gift_effect;
                        str = "ttlive_gift_tip_open_gift_effect";
                    } else {
                        i = R.string.ttlive_gift_tip_close_gift_effect;
                        str = "ttlive_gift_tip_close_gift_effect";
                    }
                    au.a(ZeusTransformUtils.mapRes(i, "string", str));
                }
            }, Observer.class, "com.byted.broadcast.lite");
        }
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar, Context context, long j2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aVar, "dataCenter");
        l.d(context2, "context");
        f = new WeakReference<>(aVar);
        e = new WeakReference<>(context2);
        if (!j || h != j2) {
            c = true;
        }
        j = false;
        i = false;
        h = j2;
        aVar.a("cmd_gift_effect_is_open", Boolean.valueOf(c));
        aVar.a("cmd_gift_effect_is_open", b());
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        aVar.c("cmd_gift_effect_is_open", b());
        e = (WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, "com.byted.broadcast.lite");
        f = (WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final boolean a(Object obj, Room room) {
        if ((c && !i) || j || obj == null) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(obj, bb.class)) {
            if (!((bb) ZeusTransformUtils.preCheckCast(obj, bb.class, "com.byted.broadcast.lite")).t()) {
                GiftEffectManager giftEffectManager = a;
                if (giftEffectManager.a(((bb) ZeusTransformUtils.preCheckCast(obj, bb.class, "com.byted.broadcast.lite")).i())) {
                    giftEffectManager.a((bb) ZeusTransformUtils.preCheckCast(obj, bb.class, "com.byted.broadcast.lite"), room);
                }
            }
            return a.a(((bb) ZeusTransformUtils.preCheckCast(obj, bb.class, "com.byted.broadcast.lite")).i());
        }
        if (ZeusTransformUtils.instanceOf(obj, af.class)) {
            return a.a(((af) ZeusTransformUtils.preCheckCast(obj, af.class, "com.byted.broadcast.lite")).f());
        }
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.livesdk.message.model.l.class)) {
            GiftEffectManager giftEffectManager2 = a;
            bb bbVar = ((com.bytedance.android.livesdk.message.model.l) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.message.model.l.class, "com.byted.broadcast.lite")).a;
            return giftEffectManager2.a(bbVar != null ? bbVar.i() : null);
        }
        if (ZeusTransformUtils.instanceOf(obj, ar.class)) {
            return a.a(((ar) ZeusTransformUtils.preCheckCast(obj, ar.class, "com.byted.broadcast.lite")).g);
        }
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.livesdk.message.model.c.class)) {
            return a.a(((com.bytedance.android.livesdk.message.model.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.message.model.c.class, "com.byted.broadcast.lite")).i());
        }
        return false;
    }

    private final void a(bb bbVar, Room room) {
        WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference;
        com.bytedance.ies.sdk.widgets.a aVar;
        if (room != null && GiftManager.inst().getGiftType(bbVar.s()) == com.bytedance.android.live.gift.b_.b && bbVar.l() == 1) {
            CommonMessageData baseMessage = bbVar.getBaseMessage();
            com.bytedance.android.livesdk.gift.platform.business.normal.e.b a2 = new com.bytedance.android.livesdk.gift.platform.business.normal.a.a().a(bbVar, bbVar.s(), room.getOwner(), true);
            l.b(a2, "normalGiftMsg");
            ag agVar = new ag(a2.k(), a2.g(), a2.i());
            agVar.a(baseMessage);
            agVar.a(bbVar.t());
            GiftManager inst = GiftManager.inst();
            com.bytedance.android.livesdk.gift.model.c s = bbVar.s();
            l.b(s, "msg.gift");
            com.bytedance.android.livesdk.gift.model.c findGiftById = inst.findGiftById(s.d());
            if ((findGiftById != null && findGiftById.getType() == 8) || (weakReference = f) == null || (aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            aVar.a("data_normal_gift_end_event", agVar);
        }
    }

    public final void b(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return;
        }
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_GIFT_EFFECT_CONTROL;
        l.b(settingKey, "LiveSettingKeys.LIVE_GIFT_EFFECT_CONTROL");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 2)) {
            ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).toolbarManagerHelper().b().a(ToolbarButton.GIFT_EFFECT, (n.b) ZeusTransformUtils.preCheckCast(new ToolbarGiftEffectBehavior(aVar), n.b.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if ((r5 != null ? (android.content.Context) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5.get(), android.content.Context.class, "com.byted.broadcast.lite") : null) == null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r7) {
        /*
            r6 = this;
            boolean r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager.b
            if (r0 == 0) goto L57
            boolean r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager.j
            if (r0 == 0) goto L9
            goto L57
        L9:
            java.lang.ref.WeakReference<com.bytedance.ies.sdk.widgets.a> r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager.f
            r1 = 0
            java.lang.String r2 = "com.byted.broadcast.lite"
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L27
            if (r0 == 0) goto L21
            java.lang.Object r0 = r0.get()
            java.lang.Class<com.bytedance.ies.sdk.widgets.a> r5 = com.bytedance.ies.sdk.widgets.a.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r5, r2)
            com.bytedance.ies.sdk.widgets.a r0 = (com.bytedance.ies.sdk.widgets.a) r0
            goto L22
        L21:
            r0 = r3
        L22:
            if (r0 != 0) goto L25
            goto L27
        L25:
            r0 = 0
            goto L28
        L27:
            r0 = 1
        L28:
            java.lang.ref.WeakReference<android.content.Context> r5 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager.e
            if (r5 == 0) goto L3d
            if (r5 == 0) goto L3b
            java.lang.Object r3 = r5.get()
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r2)
            r3 = r2
            android.content.Context r3 = (android.content.Context) r3
        L3b:
            if (r3 != 0) goto L3e
        L3d:
            r1 = 1
        L3e:
            if (r0 != 0) goto L57
            if (r1 == 0) goto L43
            goto L57
        L43:
            int r0 = r6.a()
            r1 = 2
            if (r0 == r1) goto L54
            r2 = 3
            if (r0 == r2) goto L4e
            goto L57
        L4e:
            if (r7 != r1) goto L57
            r6.d()
            goto L57
        L54:
            r6.c()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager.a(int):void");
    }

    private final void c() {
        AlertDialog alertDialog;
        if (e() && c) {
            WeakReference<Context> weakReference = e;
            Context context = weakReference != null ? (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite") : null;
            if (context == null) {
                l.a();
            }
            WeakReference<AlertDialog> weakReference2 = new WeakReference<>(new AlertDialog.Builder(context).setCancelable(false).setTitle(ZeusTransformUtils.mapRes(R.string.ttlive_gift_close_effect_title, "string", "ttlive_gift_close_effect_title")).setMessage(ZeusTransformUtils.mapRes(R.string.ttlive_gift_tip_close_effect_msg, "string", "ttlive_gift_tip_close_effect_msg")).setNegativeButton(ZeusTransformUtils.mapRes(R.string.ttlive_gift_tip_close_cancel, "string", "ttlive_gift_tip_close_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(c.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).setPositiveButton(ZeusTransformUtils.mapRes(R.string.ttlive_gift_tip_close_effect_sure, "string", "ttlive_gift_tip_close_effect_sure"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(d.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).create());
            g = weakReference2;
            if (weakReference2 != null && (alertDialog = (AlertDialog) ZeusTransformUtils.preCheckCast(weakReference2.get(), AlertDialog.class, "com.byted.broadcast.lite")) != null) {
                alertDialog.show();
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_gift_effect_popup_show", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftEffectManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.manager.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements DialogInterface.OnClickListener {
        public static final c a = new c();

        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            GiftEffectManager giftEffectManager = GiftEffectManager.a;
            GiftEffectManager.b = false;
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
            com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
            HashMap hashMap = new HashMap();
            hashMap.put("button_type", "cancel");
            a2.a("livesdk_gift_effect_popup_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftEffectManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.manager.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements DialogInterface.OnClickListener {
        public static final d a = new d();

        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            n.b c;
            com.bytedance.ies.sdk.widgets.a aVar;
            GiftEffectManager giftEffectManager = GiftEffectManager.a;
            GiftEffectManager.b = false;
            WeakReference a2 = GiftEffectManager.a(GiftEffectManager.a);
            if (a2 != null && (aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(a2.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) != null) {
                aVar.a("cmd_show_gift_effect_red_dot", true);
            }
            ak a3 = al.a();
            if (!ZeusTransformUtils.instanceOf(a3, ak.class)) {
                a3 = null;
            }
            if (a3 != null && (c = a3.c(ToolbarButton.MORE)) != null) {
                WeakReference b = GiftEffectManager.b(GiftEffectManager.a);
                c.onClick(new View(b != null ? (Context) ZeusTransformUtils.preCheckCast(b.get(), Context.class, "com.byted.broadcast.lite") : null));
            }
            com.bytedance.android.livesdk.log.h a4 = com.bytedance.android.livesdk.log.h.a();
            HashMap hashMap = new HashMap();
            hashMap.put("button_type", "close");
            a4.a("livesdk_gift_effect_popup_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
        }
    }

    private final void d() {
        AlertDialog alertDialog;
        if (!e() || i) {
            return;
        }
        WeakReference<Context> weakReference = e;
        Context context = weakReference != null ? (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite") : null;
        if (context == null) {
            l.a();
        }
        WeakReference<AlertDialog> weakReference2 = new WeakReference<>(new AlertDialog.Builder(context).setCancelable(false).setTitle(ZeusTransformUtils.mapRes(R.string.ttlive_gift_close_effect_title, "string", "ttlive_gift_close_effect_title")).setMessage(ZeusTransformUtils.mapRes(R.string.ttlive_gift_tip_clear_screen_msg, "string", "ttlive_gift_tip_clear_screen_msg")).setNegativeButton(ZeusTransformUtils.mapRes(R.string.ttlive_gift_tip_close_cancel, "string", "ttlive_gift_tip_close_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(e.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).setPositiveButton(ZeusTransformUtils.mapRes(R.string.ttlive_gift_tip_clear_screen_sure, "string", "ttlive_gift_tip_clear_screen_sure"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(glide.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).create());
        g = weakReference2;
        if (weakReference2 == null || (alertDialog = (AlertDialog) ZeusTransformUtils.preCheckCast(weakReference2.get(), AlertDialog.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        alertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftEffectManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.manager.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements DialogInterface.OnClickListener {
        public static final e a = new e();

        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            GiftEffectManager giftEffectManager = GiftEffectManager.a;
            GiftEffectManager.b = false;
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftEffectManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.manager.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements DialogInterface.OnClickListener {
        public static final f a = new f();

        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            GiftEffectManager giftEffectManager = GiftEffectManager.a;
            GiftEffectManager.b = false;
            com.bytedance.android.livesdk.ak.a.a().a(new ToolbarClearScreenEvent(true));
        }
    }

    private final boolean e() {
        AlertDialog alertDialog;
        WeakReference<Context> weakReference = e;
        if ((weakReference != null ? (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite") : null) == null) {
            return false;
        }
        WeakReference<AlertDialog> weakReference2 = g;
        if ((weakReference2 != null ? (AlertDialog) ZeusTransformUtils.preCheckCast(weakReference2.get(), AlertDialog.class, "com.byted.broadcast.lite") : null) == null) {
            return true;
        }
        WeakReference<AlertDialog> weakReference3 = g;
        return (weakReference3 == null || (alertDialog = (AlertDialog) ZeusTransformUtils.preCheckCast(weakReference3.get(), AlertDialog.class, "com.byted.broadcast.lite")) == null || alertDialog.isShowing()) ? false : true;
    }

    private final boolean a(User user) {
        if (user == null) {
            return true;
        }
        return !l.a(user.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
    }
}
