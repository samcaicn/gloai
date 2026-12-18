package com.bytedance.android.live.recharge.period.viewmodel;

import android.app.Activity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.recharge.api.PeriodPackageApi;
import com.bytedance.android.live.recharge.pay.PayResult;
import com.bytedance.android.live.recharge.pay.WalletPayObserverAdapter;
import com.bytedance.android.live.recharge.period.model.Extra;
import com.bytedance.android.live.recharge.period.model.PeriodCardResult;
import com.bytedance.android.live.recharge.period.model.SingleCardInfo;
import com.bytedance.android.live.recharge.util.LiveRechargeDataConverter;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: PeriodPackageViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J/\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,¢\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020$J\u0006\u0010/\u001a\u00020$R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\f\u0010\u0007R!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0010\u0010\u0007R!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001b\u0010\u0007R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b\u001f\u0010\u0007R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/live/recharge/period/viewmodel/PeriodPackageViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "buyCardProgress", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "getBuyCardProgress", "()Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "buyCardProgress$delegate", "Lkotlin/Lazy;", "buyCardResult", "Lcom/bytedance/android/live/recharge/pay/PayResult;", "getBuyCardResult", "buyCardResult$delegate", "mCardExtra", "Lcom/bytedance/android/live/recharge/period/model/Extra;", "getMCardExtra", "mCardExtra$delegate", "mMonthCardInfo", "Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo;", "getMMonthCardInfo", "mMonthCardInfo$delegate", "mWeekCardInfo", "getMWeekCardInfo", "mWeekCardInfo$delegate", "periodCardException", "", "getPeriodCardException", "periodCardException$delegate", "periodCardResult", "Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "getPeriodCardResult", "periodCardResult$delegate", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "buyCard", "", "activity", "Landroid/app/Activity;", "deal", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "roomId", "", "requestPage", "", "(Landroid/app/Activity;Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;Ljava/lang/Long;Ljava/lang/String;)V", "getPeriodCardList", "onDestroy", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.d.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PeriodPackageViewModel extends ViewModel {
    private CompositeDisposable a = new CompositeDisposable();
    private final kotlin.g b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(j.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(i.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(h.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(g.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g h = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(glide.a, Function0.class, "com.byted.broadcast.lite"));

    public final com.bytedance.ies.sdk.widgets.e<PeriodCardResult> a() {
        return (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(this.b.a(), com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.ies.sdk.widgets.e<Throwable> b() {
        return (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(this.c.a(), com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.ies.sdk.widgets.e<PayResult> c() {
        return (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(this.d.a(), com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.ies.sdk.widgets.e<Integer> d() {
        return (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(this.e.a(), com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.ies.sdk.widgets.e<SingleCardInfo> e() {
        return (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(this.f.a(), com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.ies.sdk.widgets.e<SingleCardInfo> f() {
        return (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(this.g.a(), com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.ies.sdk.widgets.e<Extra> g() {
        return (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.ies.sdk.widgets.e.class, "com.byted.broadcast.lite");
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<PeriodCardResult>> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<PeriodCardResult> dVar) {
            List<SingleCardInfo> a;
            PeriodCardResult periodCardResult = dVar != null ? (PeriodCardResult) ZeusTransformUtils.preCheckCast(dVar.data, PeriodCardResult.class, "com.byted.broadcast.lite") : null;
            if (periodCardResult != null && (a = periodCardResult.a()) != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(a, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    SingleCardInfo singleCardInfo = (SingleCardInfo) ZeusTransformUtils.preCheckCast(it.next(), SingleCardInfo.class, "com.byted.broadcast.lite");
                    if (singleCardInfo.getCardType() == 1) {
                        PeriodPackageViewModel.this.e().postValue(singleCardInfo);
                    } else if (singleCardInfo.getCardType() == 2) {
                        PeriodPackageViewModel.this.f().postValue(singleCardInfo);
                    }
                }
            }
            PeriodPackageViewModel.this.g().postValue(periodCardResult != null ? periodCardResult.getExtra() : null);
            PeriodPackageViewModel.this.a().postValue(periodCardResult);
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<Throwable> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            PeriodPackageViewModel.this.b().postValue(th);
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j extends m implements Function0<com.bytedance.ies.sdk.widgets.e<PeriodCardResult>> {
        public static final j a = new j();

        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.sdk.widgets.e<PeriodCardResult> invoke() {
            return new com.bytedance.ies.sdk.widgets.e<>();
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends m implements Function0<com.bytedance.ies.sdk.widgets.e<Throwable>> {
        public static final i a = new i();

        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.sdk.widgets.e<Throwable> invoke() {
            return new com.bytedance.ies.sdk.widgets.e<>();
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/live/recharge/pay/PayResult;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<com.bytedance.ies.sdk.widgets.e<PayResult>> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.sdk.widgets.e<PayResult> invoke() {
            return new com.bytedance.ies.sdk.widgets.e<>();
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<com.bytedance.ies.sdk.widgets.e<Integer>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.sdk.widgets.e<Integer> invoke() {
            return new com.bytedance.ies.sdk.widgets.e<>();
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends m implements Function0<com.bytedance.ies.sdk.widgets.e<SingleCardInfo>> {
        public static final h a = new h();

        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.sdk.widgets.e<SingleCardInfo> invoke() {
            return new com.bytedance.ies.sdk.widgets.e<>();
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function0<com.bytedance.ies.sdk.widgets.e<SingleCardInfo>> {
        public static final g a = new g();

        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.sdk.widgets.e<SingleCardInfo> invoke() {
            return new com.bytedance.ies.sdk.widgets.e<>();
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/live/recharge/period/model/Extra;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<com.bytedance.ies.sdk.widgets.e<Extra>> {
        public static final f a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.sdk.widgets.e<Extra> invoke() {
            return new com.bytedance.ies.sdk.widgets.e<>();
        }
    }

    public final void h() {
        this.a.add(((PeriodPackageApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PeriodPackageApi.class), PeriodPackageApi.class, "com.byted.broadcast.lite")).getPeriodPackageList().compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(Activity activity, ChargeDeal chargeDeal, Long l, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(chargeDeal, "deal");
        com.bytedance.android.live.wallet.a a2 = LiveRechargeDataConverter.a.a(l != null ? l.longValue() : 0L, str, 2, chargeDeal);
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.createOrderAndPay(activity2, a2, (IWalletService.c) ZeusTransformUtils.preCheckCast(new a(), IWalletService.c.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PeriodPackageViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/recharge/period/viewmodel/PeriodPackageViewModel$buyCard$1", "Lcom/bytedance/android/live/recharge/pay/WalletPayObserverAdapter;", "onPayCallBack", "", "walletPayResult", "Lcom/bytedance/android/live/wallet/IWalletService$WalletPayResult;", "onPayProgress", "progressStatus", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends WalletPayObserverAdapter {
        a() {
        }
    }

    public final void i() {
        this.a.clear();
        a().setValue((Object) null);
        b().setValue((Object) null);
        c().setValue((Object) null);
        d().setValue((Object) null);
        e().setValue((Object) null);
        f().setValue((Object) null);
        g().setValue((Object) null);
    }
}
