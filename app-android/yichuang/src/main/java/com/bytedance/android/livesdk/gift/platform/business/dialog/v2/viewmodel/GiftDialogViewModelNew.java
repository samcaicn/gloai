package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.GiftEventTime;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.StateMachine;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.eventbus.SwitchScreenAndOpenRechargeEvent;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IEventMember;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.live.datacontext.IMutableNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: GiftDialogViewModelNew.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 ?2\u00020\u0001:\u0001?B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010 \u001a\u00020\u0011H\u0002J\f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"J\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"J\u001f\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0000¢\u0006\u0002\b%J\r\u0010&\u001a\u00020\u000bH\u0000¢\u0006\u0002\b'J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020\u0011H\u0002J\u0010\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0017H\u0002J\b\u0010.\u001a\u00020\u0011H\u0002J\u0010\u0010/\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\fH\u0014J\u001c\u00100\u001a\u00020\u00112\n\u00101\u001a\u0006\u0012\u0002\b\u00030\"2\u0006\u00102\u001a\u00020\u0017H\u0002J\u0010\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u000205H\u0002J\u0010\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u000205H\u0002J\b\u00108\u001a\u00020\u0011H\u0014J\b\u00109\u001a\u00020\u0011H\u0002J\u0015\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u001dH\u0000¢\u0006\u0002\b<J\b\u0010=\u001a\u00020\u0011H\u0002J\u0010\u0010>\u001a\u00020\u00112\u0006\u00104\u001a\u000205H\u0002R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u000e\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogViewModelNew;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/AbsGiftViewModelNew;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "giftViewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;Landroid/arch/lifecycle/LifecycleOwner;)V", "dialogStateMachine", "Lcom/bytedance/android/livesdk/utils/StateMachine;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "listener", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "", "getListener", "()Lkotlin/jvm/functions/Function1;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mPosition", "", "getMPosition$livegift_impl_release", "()I", "setMPosition$livegift_impl_release", "(I)V", "mSendGiftResultForLog", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "needResendLog", "", "dismissDialog", "getCurrentPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getCurrentSendPanel", "getDialogStateMachine", "getDialogStateMachine$livegift_impl_release", "getDialogType", "getDialogType$livegift_impl_release", "handleSelectedGift", "event", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event$SelectGift;", "logSendRepeatGift", "login", "loginType", "noNeedToPostState", "onAction", "onComboFinish", "panel", "needResendGift", "openRechargePage", "chargeReason", "", "openWebView", "schemaUrl", "postState", "resendLogIfNeed", "setSendGiftLog", "sendGiftResultForLog", "setSendGiftLog$livegift_impl_release", "showGiftDialog", "showRechargeDialog", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftDialogViewModelNew extends AbsGiftViewModelNew {
    public static final a a = new a(null);
    private int b;
    private j c;
    private final Function1<bm.e<? extends GiftStateMachineConfig.a, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f>, ab> d;
    private final bm<GiftStateMachineConfig.a, GiftStateMachineConfig.b, GiftStateMachineConfig.f> e;
    private boolean f;
    private final com.bytedance.ies.sdk.widgets.a g;
    private final r h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftDialogViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements com.bytedance.android.live.wallet.c {
        e() {
        }
    }

    /* compiled from: GiftDialogViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/utils/StateMachine$Transition;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<bm.e<? extends GiftStateMachineConfig.a, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f>, ab> {
        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((bm.e) ZeusTransformUtils.preCheckCast(obj, bm.e.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(bm.e<? extends GiftStateMachineConfig.a, ? extends GiftStateMachineConfig.b, ? extends GiftStateMachineConfig.f> eVar) {
            GiftContext a;
            w<GiftEventTime> w;
            l.d(eVar, "it");
            bm.e.b bVar = (bm.e.b) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(eVar, bm.e.b.class) ? null : eVar, bm.e.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                GiftStateMachineConfig.f fVar = (GiftStateMachineConfig.f) ZeusTransformUtils.preCheckCast(bVar.d(), GiftStateMachineConfig.f.class, "com.byted.broadcast.lite");
                if (l.a(fVar, GiftStateMachineConfig.f.b_.a)) {
                    GiftDialogViewModelNew.this.e();
                } else if (ZeusTransformUtils.instanceOf(fVar, GiftStateMachineConfig.f.a_.class)) {
                    GiftDialogViewModelNew.this.a(((GiftStateMachineConfig.f.a) ZeusTransformUtils.preCheckCast(fVar, GiftStateMachineConfig.f.a_.class, "com.byted.broadcast.lite")).a(), ((GiftStateMachineConfig.f.a) ZeusTransformUtils.preCheckCast(fVar, GiftStateMachineConfig.f.a_.class, "com.byted.broadcast.lite")).getB());
                }
                if (!ZeusTransformUtils.instanceOf((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(eVar.a(), GiftStateMachineConfig.a.class, "com.byted.broadcast.lite"), GiftStateMachineConfig.a.c.class) || (a = com.bytedance.android.livesdk.gift.util.a.a()) == null || (w = a.w()) == null) {
                    return;
                }
                w.a(new GiftEventTime(0L, 0L, 0L, 0L, 0L));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftDialogViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<h> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
        }

        public final void a(h hVar) {
            ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().c();
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(GiftStateMachineConfig.b.k.a, GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            GiftDialogViewModelNew.this.e();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftDialogViewModelNew(com.bytedance.ies.sdk.widgets.a r3, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r r4, androidx.lifecycle.LifecycleOwner r5) {
        /*
            r2 = this;
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
            java.lang.String r0 = "giftViewModelManager"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r5)
            r2.g = r3
            r2.h = r4
            r3 = -1
            r2.b = r3
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.g$c r3 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.g$c
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function1> r4 = kotlin.jvm.functions.Function1.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.d = r3
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.o r4 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.a
            com.bytedance.android.livesdk.utils.StateMachine r3 = r4.a(r3)
            r2.e = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftDialogViewModelNew.<init>(com.bytedance.ies.sdk.widgets.a, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.r, androidx.lifecycle.LifecycleOwner):void");
    }

    /* renamed from: d, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* compiled from: GiftDialogViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogViewModelNew$Companion;", "", "()V", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public void e() {
        a().setValue(this.e.a());
    }

    private final void a(int i) {
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(GiftStateMachineConfig.b.k.a, GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        CompositeDisposable b2 = getC();
        f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        IGiftInternalService b3 = com.bytedance.android.livesdk.gift.util.a.b();
        b2.add(user.a(b3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b3.getH(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_gift, "string", "ttlive_login_dialog_2_1_live_gift"))).setFromType(i).setEnterFrom("live_detail").setActionType("gift_send").setSource("enableGift").build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite")));
    }

    private final void a(GiftStateMachineConfig.b.l lVar) {
        int i;
        x<com.bytedance.android.livesdk.gift.model.c> k;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a2 = lVar.a();
        Map<GiftPage, LongSparseArray<Integer>> i2 = com.bytedance.android.livesdk.gift.util.f.i();
        if (ZeusTransformUtils.instanceOf(a2.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            Object y = a2.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if ((cVar.M() & 2) == 2) {
                com.bytedance.android.livesdk.gift.util.f.a((List<Long>) s.a(Long.valueOf(cVar.d())));
            }
            Set<GiftPage> keySet = i2.keySet();
            LongSparseArray longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast((Object) null, LongSparseArray.class, "com.byted.broadcast.lite");
            GiftContext a3 = com.bytedance.android.livesdk.gift.util.a.a();
            if (a3 != null && (k = a3.k()) != null) {
                k.a(cVar);
            }
            Iterator<GiftPage> it = keySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage.pageType == com.bytedance.android.livesdk.gift.util.f.c()) {
                    longSparseArray = (LongSparseArray) ZeusTransformUtils.preCheckCast(i2.get(giftPage), LongSparseArray.class, "com.byted.broadcast.lite");
                    break;
                }
            }
            if (longSparseArray == null || longSparseArray.get(cVar.d()) == null) {
                i = -1;
            } else {
                Object obj = longSparseArray.get(cVar.d());
                l.b(obj, "positionMap[gift.id]");
                i = ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue();
            }
            this.b = i;
        }
        if (ZeusTransformUtils.instanceOf(a2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            if (((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).i()) {
                IGiftInternalService b2 = com.bytedance.android.livesdk.gift.util.a.b();
                new j.a(b2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b2.getH(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null, 1).b((CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).j(), CharSequence.class, "com.byted.broadcast.lite")).a(2, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(b.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
                com.bytedance.android.livesdk.ao.c<Set<Long>> cVar2 = com.bytedance.android.livesdk.ao.b.J;
                l.b(cVar2, "LivePluginProperties.GIFT_PANEL_SHOWED_MANUAL");
                Set<Long> set = (Set) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Set.class, "com.byted.broadcast.lite");
                set.add(Long.valueOf(a2.s()));
                com.bytedance.android.livesdk.ao.b.J.setValue(set);
                return;
            }
            if (((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).k()) {
                String l = ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).l();
                l.b(l, "panel.guideUrl");
                a(l);
                com.bytedance.android.livesdk.ao.c<Set<String>> cVar3 = com.bytedance.android.livesdk.ao.b.K;
                l.b(cVar3, "LivePluginProperties.GIFT_PANEL_OPENED_GUIDE_URL");
                Set<String> set2 = (Set) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Set.class, "com.byted.broadcast.lite");
                set2.add(String.valueOf(a2.s()));
                com.bytedance.android.livesdk.ao.c<Set<String>> cVar4 = com.bytedance.android.livesdk.ao.b.K;
                l.b(cVar4, "LivePluginProperties.GIFT_PANEL_OPENED_GUIDE_URL");
                cVar4.setValue(set2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftDialogViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnClickListener {
        public static final b a = new b();

        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    private final void a(String str) {
        Uri parse = Uri.parse(new UrlBuilder(str).build());
        com.bytedance.android.livesdk.schema.interfaces.b bVar = (com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite");
        IGiftInternalService b2 = com.bytedance.android.livesdk.gift.util.a.b();
        bVar.handle(b2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b2.getH(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null, parse);
    }

    private final void j() {
        com.bytedance.android.livesdk.gift.model.j jVar = this.c;
        if (jVar != null) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(jVar, this.h.f(), this.h.i(), this.h.h(), com.bytedance.android.livesdk.gift.util.f.c(), this.b, this.h.j(), this.g);
        } else {
            this.f = true;
        }
        this.c = (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, int i) {
        j();
        e();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew
    public void a(GiftStateMachineConfig.b bVar) {
        l.d(bVar, "event");
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.l.class)) {
            a((GiftStateMachineConfig.b.l) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.l.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.g.class)) {
            a(((GiftStateMachineConfig.b.g) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.g.class, "com.byted.broadcast.lite")).getA());
        } else {
            if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.m.class) || ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.n.class)) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.i.class)) {
                String a2 = ((GiftStateMachineConfig.b.i) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.i.class, "com.byted.broadcast.lite")).getA();
                if (a2 == null) {
                    a2 = "click";
                }
                b(a2);
            } else if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.d.class)) {
                k();
            } else if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.C0119b.class)) {
                if (((GiftStateMachineConfig.b.C0119b) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.C0119b.class, "com.byted.broadcast.lite")).getD()) {
                    this.e.a(GiftStateMachineConfig.b.k.a);
                }
            } else if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.a.class)) {
                com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(GiftStateMachineConfig.b.k.a, GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            }
        }
        this.e.a(bVar);
    }

    public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> f() {
        return ((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(this.e.a(), GiftStateMachineConfig.a.class, "com.byted.broadcast.lite")).a();
    }

    public final bm<GiftStateMachineConfig.a, GiftStateMachineConfig.b, GiftStateMachineConfig.f> g() {
        return this.e;
    }

    public final GiftStateMachineConfig.a h() {
        return (GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(this.e.a(), GiftStateMachineConfig.a.class, "com.byted.broadcast.lite");
    }

    public final void a(com.bytedance.android.livesdk.gift.model.j jVar) {
        l.d(jVar, "sendGiftResultForLog");
        this.c = jVar;
        l();
    }

    private final void k() {
        x<Boolean> u;
        t<ab> h;
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 != null && (h = a2.h()) != null) {
            h.a(ab.a);
        }
        GiftContext a3 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a3 == null || (u = a3.u()) == null) {
            return;
        }
        u.a(false);
    }

    private final void b(String str) {
        Context context;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.g(1002), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.f)) {
            return;
        }
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE;
        l.b(settingKey, "LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        if (l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("need_change_direction_when_show_recharge", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.ak.a.a().a(new SwitchScreenAndOpenRechargeEvent(true));
        } else {
            if (num != null && num.intValue() == 1) {
                c(str);
                return;
            }
            IGiftInternalService b2 = com.bytedance.android.livesdk.gift.util.a.b();
            if (b2 == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b2.getH(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || !ZeusTransformUtils.instanceOf(context, Activity.class)) {
                return;
            }
            ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).openWallet((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
        }
    }

    private final void c(String str) {
        Context context;
        q<Boolean> h;
        Boolean bool;
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast((Object) null, FragmentActivity.class, "com.byted.broadcast.lite");
        IGiftInternalService b2 = com.bytedance.android.livesdk.gift.util.a.b();
        if (b2 == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b2.getH(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(context, FragmentActivity.class)) {
            fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite");
        }
        if (fragmentActivity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(Integer.valueOf(aVar != null ? aVar.hashCode() : 0)), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext == null || (h = roomContext.h()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        bundle.putBoolean("key_bundle_is_anchor", bool.booleanValue());
        bundle.putString("KEY_CHARGE_REASON", str);
        IService a2 = com.bytedance.android.live.m.e.a(IWalletService.class);
        l.b(a2, "ServiceManager.getServic…alletService::class.java)");
        if (((IWalletService) ZeusTransformUtils.preCheckCast(a2, IWalletService.class, "com.byted.broadcast.lite")).getRechargeType() != 3) {
            ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).showRechargeDialog(fragmentActivity, bundle, this.g, (com.bytedance.android.live.wallet.c) ZeusTransformUtils.preCheckCast(new e(), com.bytedance.android.live.wallet.c.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        } else {
            ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).showRechargeDialog(fragmentActivity, bundle, this.g, null);
        }
    }

    public final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> i() {
        return ((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(this.e.a(), GiftStateMachineConfig.a.class, "com.byted.broadcast.lite")).c();
    }

    private final void l() {
        if (this.f) {
            j();
            this.f = false;
        }
    }
}
