package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.a;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.api.PropApi;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.utils.StateMachine;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: GiftComboViewModelNew.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 62\u00020\u0001:\u00016B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u001c\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0018H\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001aH\u0014J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"H\u0002J \u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020\u0016H\u0014J\u0018\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0012H\u0002J(\u0010.\u001a\u00020\u00142\u0006\u0010+\u001a\u00020,2\u0006\u0010/\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0014H\u0002J\u0010\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u0012H\u0002J \u00103\u001a\u00020\u00142\u0006\u00104\u001a\u0002052\u0006\u0010-\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftComboViewModelNew;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/AbsGiftViewModelNew;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "giftViewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;Landroid/arch/lifecycle/LifecycleOwner;)V", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mSendGiftCallBack", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/IGiftDialog$SendGiftCallBack;", "getMSendGiftCallBack$livegift_impl_release", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/IGiftDialog$SendGiftCallBack;", "setMSendGiftCallBack$livegift_impl_release", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/IGiftDialog$SendGiftCallBack;)V", "mSendType", "", "mSendingGift", "", "cancelComboWhenFailed", "", "getDialogStateMachine", "Lcom/bytedance/android/livesdk/utils/StateMachine;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$SideEffect;", "getDialogViewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogViewModelNew;", "onAction", "event", "onSendGiftFail", "e", "Ljava/lang/Exception;", "onSendGiftSuccess", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "isProp", "originGiftID", "", "postState", "sendCommonGift", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "groupCount", "sendGift", "pageType", "shouldHide", "sendPanel", "count", "sendProp", "prop", "Lcom/bytedance/android/livesdk/gift/model/Prop;", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftComboViewModelNew extends AbsGiftViewModelNew {
    public static final a a = new a(null);
    private boolean b;
    private a.InterfaceC0117a c;
    private int d;
    private final com.bytedance.ies.sdk.widgets.a e;
    private final r f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftComboViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        public static final b a = new b();

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftComboViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "sendGiftResultResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<j>> {
        final /* synthetic */ long b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ com.bytedance.android.livesdk.gift.model.c e;

        c(long j, long j2, long j3, com.bytedance.android.livesdk.gift.model.c cVar) {
            this.b = j;
            this.c = j2;
            this.d = j3;
            this.e = cVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<j> dVar) {
            l.d(dVar, "sendGiftResultResponse");
            ((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite")).a = dVar.logId;
            GiftComboViewModelNew giftComboViewModelNew = GiftComboViewModelNew.this;
            j jVar = dVar.data;
            l.b(jVar, "sendGiftResultResponse.data");
            giftComboViewModelNew.a((j) ZeusTransformUtils.preCheckCast(jVar, j.class, "com.byted.broadcast.lite"), false, this.b);
            com.bytedance.android.livesdk.gift.platform.core.h.a(this.b, this.c, dVar.logId, SystemClock.uptimeMillis() - this.d);
            r rVar = GiftComboViewModelNew.this.f;
            j jVar2 = dVar.data;
            l.b(jVar2, "sendGiftResultResponse.data");
            rVar.a(((j) ZeusTransformUtils.preCheckCast(jVar2, j.class, "com.byted.broadcast.lite")).d());
            bm e = GiftComboViewModelNew.this.e();
            GiftStateMachineConfig.a aVar = e != null ? (GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(e.a(), GiftStateMachineConfig.a.class, "com.byted.broadcast.lite") : null;
            if (ZeusTransformUtils.instanceOf(aVar, GiftStateMachineConfig.a.b.class) && GiftComboViewModelNew.this.d != 0) {
                int b = ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getB() - ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getC();
                GiftStateMachineConfig.a.b bVar = (GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite");
                bVar.a(bVar.getC() + b);
                ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).a((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite"));
                GiftComboViewModelNew.this.a(this.e, b);
                com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.j(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            }
            if (ZeusTransformUtils.instanceOf(aVar, GiftStateMachineConfig.a.e.class) && ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getC() > ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getD()) {
                GiftStateMachineConfig.a.e eVar = (GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite");
                eVar.a(eVar.getD() + 1);
                ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).a((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite"));
                GiftComboViewModelNew.this.a(this.e, ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getB());
            }
            GiftComboViewModelNew.this.b = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftComboViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "error", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        d(long j, long j2) {
            this.b = j;
            this.c = j2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
                GiftComboViewModelNew.this.a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.livesdk.gift.platform.core.h.a(this.b, this.c, th);
            GiftComboViewModelNew.this.b = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftComboViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<j>> {
        final /* synthetic */ Prop b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ boolean e;

        g(Prop prop, long j, long j2, boolean z) {
            this.b = prop;
            this.c = j;
            this.d = j2;
            this.e = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<j> dVar) {
            l.d(dVar, "response");
            j jVar = (j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite");
            jVar.a = dVar.logId;
            long j = ((Extra) dVar.extra).now;
            long currentTimeMillis = System.currentTimeMillis();
            Iterator<Prop> it = jVar.o.iterator();
            while (it.hasNext()) {
                Prop prop = (Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite");
                l.b(prop, "p");
                prop.setNowTimeDiff((j - currentTimeMillis) / 1000);
            }
            GiftComboViewModelNew.this.b = false;
            GiftComboViewModelNew.this.f.a(jVar.g);
            GiftComboViewModelNew giftComboViewModelNew = GiftComboViewModelNew.this;
            l.b(jVar, "sendGiftResult");
            giftComboViewModelNew.a(jVar, true, this.b.id);
            com.bytedance.android.livesdk.gift.platform.core.h.c(this.b.id, this.c, dVar.logId, SystemClock.uptimeMillis() - this.d);
            bm e = GiftComboViewModelNew.this.e();
            GiftStateMachineConfig.a aVar = e != null ? (GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(e.a(), GiftStateMachineConfig.a.class, "com.byted.broadcast.lite") : null;
            if (ZeusTransformUtils.instanceOf(aVar, GiftStateMachineConfig.a.b.class) && GiftComboViewModelNew.this.d != 0) {
                int b = ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getB() - ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getC();
                GiftStateMachineConfig.a.b bVar = (GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite");
                bVar.a(bVar.getC() + b);
                GiftComboViewModelNew.this.a(this.b, b, this.e);
            }
            if (!ZeusTransformUtils.instanceOf(aVar, GiftStateMachineConfig.a.e.class) || ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getC() <= ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getD()) {
                return;
            }
            GiftStateMachineConfig.a.e eVar = (GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite");
            eVar.a(eVar.getD() + 1);
            GiftComboViewModelNew.this.a(this.b, ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getB(), this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftComboViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "error", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Throwable> {
        final /* synthetic */ Prop b;
        final /* synthetic */ long c;

        h(Prop prop, long j) {
            this.b = prop;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
                GiftComboViewModelNew.this.a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.livesdk.gift.platform.core.h.c(this.b.id, this.c, th);
            GiftComboViewModelNew.this.b = false;
        }
    }

    /* compiled from: GiftComboViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftComboViewModelNew$Companion;", "", "()V", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftComboViewModelNew(com.bytedance.ies.sdk.widgets.a r3, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r r4, androidx.lifecycle.LifecycleOwner r5) {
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
            r2.e = r3
            r2.f = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftComboViewModelNew.<init>(com.bytedance.ies.sdk.widgets.a, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.r, androidx.lifecycle.LifecycleOwner):void");
    }

    public final void a(a.InterfaceC0117a interfaceC0117a) {
        this.c = (a.InterfaceC0117a) ZeusTransformUtils.wrapperContextForParams(interfaceC0117a, a.InterfaceC0117a.class, "com.byted.broadcast.lite");
    }

    private final GiftDialogViewModelNew d() {
        q<Map<String, AbsGiftViewModelNew>> c2;
        Map map;
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        AbsGiftViewModelNew absGiftViewModelNew = (a2 == null || (c2 = a2.c()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(c2.c(), Map.class, "com.byted.broadcast.lite")) == null) ? null : (AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(map.get("GifDialogViewModel"), AbsGiftViewModelNew.class, "com.byted.broadcast.lite");
        return (GiftDialogViewModelNew) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(absGiftViewModelNew, GiftDialogViewModelNew.class) ? absGiftViewModelNew : null, GiftDialogViewModelNew.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final bm<GiftStateMachineConfig.a, GiftStateMachineConfig.b, GiftStateMachineConfig.f> e() {
        GiftDialogViewModelNew d2 = d();
        if (d2 != null) {
            return d2.g();
        }
        return null;
    }

    private final boolean a(int i) {
        GiftPage h2;
        if (!this.f.a()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return false;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.g(1001), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            return false;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.d)) {
            return false;
        }
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        if (((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
            return false;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d2 = com.bytedance.android.livesdk.gift.util.f.d();
        if (d2 != null && (h2 = com.bytedance.android.livesdk.gift.util.f.h()) != null) {
            if (ZeusTransformUtils.instanceOf(d2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) && ZeusTransformUtils.instanceOf(d2.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                Object y = d2.y();
                if (y != null) {
                    return a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"), h2.pageType, i, ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(d2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).h());
                }
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            if (ZeusTransformUtils.instanceOf(d2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class) && ZeusTransformUtils.instanceOf(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(d2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite")).y(), Prop.class)) {
                Prop prop = (Prop) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(d2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite")).y(), Prop.class, "com.byted.broadcast.lite");
                if (prop != null) {
                    return a(prop, i, ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g) ZeusTransformUtils.preCheckCast(d2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g.class, "com.byted.broadcast.lite")).h());
                }
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
            }
        }
        return false;
    }

    private final boolean a(com.bytedance.android.livesdk.gift.model.c cVar, int i, int i2, boolean z) {
        if (!((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b(cVar.e())) {
            IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
            l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
            if (!((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isLocalTest()) {
                String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? "other_gift" : "noble_gift" : "honor_level_gift" : "fans_club_gift" : "gift";
                long e2 = cVar.e() - ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b();
                if (LiveRechargeUtils.a.a(e2)) {
                    ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).showExchangeDialogWithCallBack((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ExchangeType.EXCHANGE_TYPE_GIFT, cVar.b(), e2, (IExchangeResultListener) ZeusTransformUtils.preCheckCast(new f(cVar, i2, str), IExchangeResultListener.class, "com.byted.broadcast.lite"));
                    return false;
                }
                com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.i(str), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                return false;
            }
        }
        boolean a3 = a(cVar, i2);
        if (z) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
        return a3;
    }

    /* compiled from: GiftComboViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftComboViewModelNew$sendGift$1", "Lcom/bytedance/android/live/recharge/api/IExchangeResultListener;", "onExchangeCancel", "", "onExchangeError", "throwable", "", "onExchangeSuccess", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements IExchangeResultListener {
        final /* synthetic */ com.bytedance.android.livesdk.gift.model.c b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        f(com.bytedance.android.livesdk.gift.model.c cVar, int i, String str) {
            this.b = cVar;
            this.c = i;
            this.d = str;
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void a() {
            GiftComboViewModelNew.this.a(this.b, this.c);
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void b() {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.i(this.d), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void a(Throwable th) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.i(this.d), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Prop prop, int i, boolean z) {
        String str;
        if (this.b) {
            return false;
        }
        if (i <= 0) {
            return true;
        }
        this.b = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        long id = currentRoom != null ? currentRoom.getId() : 0L;
        CompositeDisposable b2 = getC();
        PropApi propApi = (PropApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PropApi.class), PropApi.class, "com.byted.broadcast.lite");
        long j = prop.id;
        User f2 = this.f.f();
        if (f2 == null || (str = f2.getId()) == null) {
            str = "";
        }
        b2.add(propApi.sendProp(j, id, i, str, this.d, this.f.n(), prop.isAwemeFreeGift).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(prop, id, uptimeMillis, z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(prop, id), Consumer.class, "com.byted.broadcast.lite")));
        if (!z) {
            return true;
        }
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(com.bytedance.android.livesdk.gift.model.c cVar, int i) {
        long j;
        String str;
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        if (!((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isLocalTest() && !((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b(cVar.e())) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
            return false;
        }
        if (i <= 0) {
            return true;
        }
        long d2 = cVar.d();
        long uptimeMillis = SystemClock.uptimeMillis();
        IService a3 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a3, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        long id = currentRoom != null ? currentRoom.getId() : 0L;
        this.b = true;
        Log.d("test_combo_count", "count: " + i + " type: " + this.d);
        int n = this.f.n();
        if (this.f.p()) {
            User f2 = this.f.f();
            j = f2 != null ? f2.getLiveRoomId() : 0L;
        } else {
            j = id;
        }
        CompositeDisposable b2 = getC();
        GiftRetrofitApi giftRetrofitApi = (GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite");
        User f3 = this.f.f();
        if (f3 == null || (str = f3.getSecUid()) == null) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        long j2 = id;
        b2.add(giftRetrofitApi.send(d2, id, str, i, this.d, n, j, com.bytedance.android.live.core.gift.a.a.a().b()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(d2, j2, uptimeMillis, cVar), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(d2, j2), Consumer.class, "com.byted.broadcast.lite"), (Action) ZeusTransformUtils.preCheckCast(new e(), Action.class, "com.byted.broadcast.lite")));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftComboViewModelNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements Action {
        e() {
        }

        public final void run() {
            GiftComboViewModelNew.this.b = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(j jVar, boolean z, long j) {
        List<IGiftDialogInterceptor> g2;
        if (jVar.a() == 2) {
            return;
        }
        com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(jVar.d());
        l.b(findGiftById, "gift");
        if (findGiftById.getType() == 10) {
            com.bytedance.android.live.wallet.b walletCenter = ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter();
            l.b(walletCenter, "ServiceManager.getServic…lass.java).walletCenter()");
            walletCenter.a(jVar.n());
        } else {
            com.bytedance.android.live.wallet.b walletCenter2 = ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter();
            l.b(walletCenter2, "ServiceManager.getServic…lass.java).walletCenter()");
            walletCenter2.a(jVar.c());
        }
        if (jVar.m > 0) {
            jVar.u = com.bytedance.android.livesdk.gift.platform.core.manager.f.a().a(jVar.m);
        }
        a.InterfaceC0117a interfaceC0117a = this.c;
        if (interfaceC0117a != null) {
            GiftDialogViewModelNew d2 = d();
            if (!interfaceC0117a.a(jVar, d2 != null ? d2.getB() : -1, true, j)) {
                return;
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        long id = room != null ? room.getId() : 0L;
        if (jVar.o != null) {
            l.b(jVar.o, "result.props");
            if (!((Collection) ZeusTransformUtils.preCheckCast(r3, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                com.bytedance.android.livesdk.gift.platform.core.manager.f.a().a(jVar.o);
            }
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(true);
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_NEED_PROMOTION_AD, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.ah.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), room, findGiftById);
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
        com.ss.ugc.live.b.a.c_.d dVar = aVar2 != null ? (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar2.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite") : null;
        com.bytedance.ies.sdk.widgets.a aVar3 = this.e;
        User user = aVar3 != null ? (User) ZeusTransformUtils.preCheckCast(aVar3.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite") : null;
        List<bb> b2 = com.bytedance.android.livesdk.gift.platform.core.utils.d.b(id, jVar, this.f.f(), user);
        if (dVar != null) {
            if (Lists.isEmpty(b2)) {
                dVar.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(id, jVar, this.f.f(), user), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
            } else {
                Iterator<bb> it = b2.iterator();
                while (it.hasNext()) {
                    dVar.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast((bb) ZeusTransformUtils.preCheckCast(it.next(), bb.class, "com.byted.broadcast.lite"), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
                }
            }
        }
        GiftDialogViewModelNew d3 = d();
        if (d3 != null) {
            d3.a(jVar);
        }
        GiftLogUtils.a(jVar.d(), z, this.e);
        IGiftInternalService b3 = com.bytedance.android.livesdk.gift.util.a.b();
        if (b3 == null || (g2 = b3.g()) == null) {
            return;
        }
        Iterator<IGiftDialogInterceptor> it2 = g2.iterator();
        while (it2.hasNext()) {
            IGiftDialogInterceptor iGiftDialogInterceptor = (IGiftDialogInterceptor) ZeusTransformUtils.preCheckCast(it2.next(), IGiftDialogInterceptor.class, "com.byted.broadcast.lite");
            if (iGiftDialogInterceptor != null && iGiftDialogInterceptor.a(jVar)) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Exception exc) {
        a.InterfaceC0117a interfaceC0117a = this.c;
        if (interfaceC0117a != null) {
            interfaceC0117a.a(exc, (Runnable) ZeusTransformUtils.preCheckCast(b.a, Runnable.class, "com.byted.broadcast.lite"));
        }
        f();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew
    public void a(GiftStateMachineConfig.b bVar) {
        GiftStateMachineConfig.a aVar;
        w<GiftContext.DefaultGiftStruct> p;
        l.d(bVar, "event");
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.m.class)) {
            GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
            if (a2 != null && (p = a2.p()) != null) {
                p.a(new GiftContext.DefaultGiftStruct(((GiftStateMachineConfig.b.m) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.m.class, "com.byted.broadcast.lite")).a().s(), 0));
            }
            GiftLogUtils.a(((GiftStateMachineConfig.b.m) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.m.class, "com.byted.broadcast.lite")).a().s(), ZeusTransformUtils.instanceOf(((GiftStateMachineConfig.b.m) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.m.class, "com.byted.broadcast.lite")).a().y(), com.bytedance.android.livesdk.gift.model.c.class), ((GiftStateMachineConfig.b.m) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.m.class, "com.byted.broadcast.lite")).getE(), false);
            bm<GiftStateMachineConfig.a, GiftStateMachineConfig.b, GiftStateMachineConfig.f> e2 = e();
            if (e2 != null) {
                e2.a(bVar);
            }
            if (this.b) {
                return;
            }
            bm<GiftStateMachineConfig.a, GiftStateMachineConfig.b, GiftStateMachineConfig.f> e3 = e();
            aVar = e3 != null ? (GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(e3.a(), GiftStateMachineConfig.a.class, "com.byted.broadcast.lite") : null;
            if (ZeusTransformUtils.instanceOf(aVar, GiftStateMachineConfig.a.b.class)) {
                this.d = ((GiftStateMachineConfig.b.m) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.m.class, "com.byted.broadcast.lite")).getC();
                Log.d("test_combo_count1", "combo: " + ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getB() + ",send:" + ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getC() + ",type:" + this.d);
                int b2 = ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getB() - ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getC();
                GiftStateMachineConfig.a.b bVar2 = (GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite");
                bVar2.a(bVar2.getC() + b2);
                if (a(b2)) {
                    return;
                }
                f();
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar, GiftStateMachineConfig.b.n.class)) {
            bm<GiftStateMachineConfig.a, GiftStateMachineConfig.b, GiftStateMachineConfig.f> e4 = e();
            if (e4 != null) {
                e4.a(bVar);
            }
            if (this.b) {
                return;
            }
            bm<GiftStateMachineConfig.a, GiftStateMachineConfig.b, GiftStateMachineConfig.f> e5 = e();
            aVar = e5 != null ? (GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(e5.a(), GiftStateMachineConfig.a.class, "com.byted.broadcast.lite") : null;
            if (ZeusTransformUtils.instanceOf(aVar, GiftStateMachineConfig.a.e.class)) {
                this.d = ((GiftStateMachineConfig.b.n) ZeusTransformUtils.preCheckCast(bVar, GiftStateMachineConfig.b.n.class, "com.byted.broadcast.lite")).getC();
                Log.d("test_combo_count1", "combo: " + ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getC() + ",send:" + ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getD() + ",type:" + this.d);
                int b3 = ((GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite")).getB();
                GiftStateMachineConfig.a.e eVar = (GiftStateMachineConfig.a.e) ZeusTransformUtils.preCheckCast(aVar, GiftStateMachineConfig.a.e.class, "com.byted.broadcast.lite");
                eVar.a(eVar.getD() + 1);
                eVar.getD();
                if (a(b3)) {
                    return;
                }
                f();
            }
        }
    }

    private final void f() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d2 = com.bytedance.android.livesdk.gift.util.f.d();
        if (d2 != null) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.c(d2), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
    }
}
