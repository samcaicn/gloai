package com.bytedance.android.live.recharge.exchange;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.CashExchangeApi;
import com.bytedance.android.live.recharge.exchange.model.StateBean;
import com.bytedance.android.live.recharge.exchange.monitor.LiveCashExchangeMonitor;
import com.bytedance.android.live.recharge.exchange.util.LiveCashExchangeLogHelper;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.ChargeDealSet;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.t;
import kotlin.u;

/* compiled from: ExchangeViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0010J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\b\u0010(\u001a\u00020#H\u0014J\u000e\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020#R'\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\bR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0011\u0010\bR!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0014\u0010\bR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b \u0010\b¨\u0006."}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/ExchangeViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "chargeDeals", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "getChargeDeals", "()Landroid/arch/lifecycle/MutableLiveData;", "chargeDeals$delegate", "Lkotlin/Lazy;", "exchangeInfo", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "getExchangeInfo", "exchangeInfo$delegate", "inputDiamond", "", "getInputDiamond", "inputDiamond$delegate", "inputDiamondDone", "getInputDiamondDone", "inputDiamondDone$delegate", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mRequestPage", "", "getMRequestPage", "()Ljava/lang/String;", "setMRequestPage", "(Ljava/lang/String;)V", "state", "Lcom/bytedance/android/live/recharge/exchange/model/StateBean;", "getState", "state$delegate", "buyDiamond", "", "diamond", "givingCount", "getDiamondList", "observeExchangeInfo", "onCleared", "openCashExchangeWithPortrait", "context", "Landroid/content/Context;", "syncExchangeInfo", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ExchangeViewModel extends ViewModel {
    public static final a a = new a(null);
    private final CompositeDisposable b = new CompositeDisposable();
    private String c = "live_detail";
    private final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(n.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(h.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g h = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(i.a, Function0.class, "com.byted.broadcast.lite"));

    public final MutableLiveData<StateBean> b() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(this.d.a(), MutableLiveData.class, "com.byted.broadcast.lite");
    }

    public final MutableLiveData<ExchangeInfo> c() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(this.e.a(), MutableLiveData.class, "com.byted.broadcast.lite");
    }

    public final MutableLiveData<List<ChargeDeal>> d() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(this.f.a(), MutableLiveData.class, "com.byted.broadcast.lite");
    }

    public final MutableLiveData<Long> e() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(this.g.a(), MutableLiveData.class, "com.byted.broadcast.lite");
    }

    public final MutableLiveData<Long> f() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(this.h.a(), MutableLiveData.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/recharge/exchange/ExchangeViewModel$buyDiamond$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        c(long j, long j2) {
            this.b = j;
            this.c = j2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ExchangeViewModel.this.b().postValue(new StateBean(6, th));
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDealSet;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<ChargeDealSet> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ChargeDealSet) ZeusTransformUtils.preCheckCast(obj, ChargeDealSet.class, "com.byted.broadcast.lite"));
        }

        public final void a(ChargeDealSet chargeDealSet) {
            if (chargeDealSet != null) {
                ExchangeViewModel.this.d().postValue(chargeDealSet.getChargeDeals());
                ExchangeViewModel.this.b().postValue(new StateBean(2, null, 2, null));
                LiveCashExchangeMonitor.a.a(chargeDealSet.getChargeDeals());
            }
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<Throwable> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ExchangeViewModel.this.b().postValue(new StateBean(3, th));
            LiveCashExchangeMonitor.a.b(th);
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Consumer<ExchangeInfo> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ExchangeInfo) ZeusTransformUtils.preCheckCast(obj, ExchangeInfo.class, "com.byted.broadcast.lite"));
        }

        public final void a(ExchangeInfo exchangeInfo) {
            ExchangeViewModel.this.c().setValue(exchangeInfo);
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Consumer<Throwable> {
        public static final k a = new k();

        k() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "test", "(Ljava/lang/Boolean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T> implements Predicate<Boolean> {
        public static final l a = new l();

        l() {
        }

        public final Boolean a(Boolean bool) {
            kotlin.jvm.internal.l.d(bool, "it");
            return bool;
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m<T> implements Consumer<Boolean> {
        final /* synthetic */ Context a;

        m(Context context) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            DialogFragment cashExchangeFragment = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).getCashExchangeFragment(this.a, new Bundle());
            if (ZeusTransformUtils.instanceOf(cashExchangeFragment, LiveDialogFragment.class)) {
                LiveDialogFragment.Companion companion = LiveDialogFragment.INSTANCE;
                Context context = this.a;
                if (context == null) {
                    throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                }
                companion.a((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), cashExchangeFragment);
            }
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/ExchangeViewModel$Companion;", "", "()V", "STATE_DISMISS", "", "STATE_LOADING", "STATE_PAY_CANCEL", "STATE_PAY_ERROR", "STATE_PAY_SUCCESS", "STATE_SHOW_DEALS", "STATE_SHOW_ERROR", "STATE_START_PAYING", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.c = str;
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MutableLiveData;", "Lcom/bytedance/android/live/recharge/exchange/model/StateBean;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n extends kotlin.jvm.internal.m implements Function0<MutableLiveData<StateBean>> {
        public static final n a = new n();

        n() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<StateBean> invoke() {
            return new MutableLiveData<>();
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MutableLiveData;", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<MutableLiveData<ExchangeInfo>> {
        public static final e a = new e();

        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<ExchangeInfo> invoke() {
            return new MutableLiveData<>();
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<MutableLiveData<List<? extends ChargeDeal>>> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<List<ChargeDeal>> invoke() {
            return new MutableLiveData<>();
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MutableLiveData;", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<MutableLiveData<Long>> {
        public static final h a = new h();

        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<Long> invoke() {
            return new MutableLiveData<>();
        }
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MutableLiveData;", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<MutableLiveData<Long>> {
        public static final i a = new i();

        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<Long> invoke() {
            return new MutableLiveData<>();
        }
    }

    public final void g() {
        this.b.add(((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().observeExchangeInfo().compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(k.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void h() {
        ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().sync();
        ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().syncExchangeInfo();
    }

    public final void i() {
        b().postValue(new StateBean(1, null, 2, null));
        this.b.add(((CashExchangeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(CashExchangeApi.class), CashExchangeApi.class, "com.byted.broadcast.lite")).getCashExchangeDiamondList(2).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j2, long j3) {
        b().postValue(new StateBean(4, null, 2, null));
        ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().createCashExchangeOrder(ak.c(new kotlin.n[]{t.a("diamond_count", Long.valueOf(j2)), t.a("given_diamond_count", Long.valueOf(j3)), t.a("currency", 0L), t.a("source", 0L), t.a("account_type", 0L)}), (Consumer) ZeusTransformUtils.preCheckCast(new b(j2, j3), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(j2, j3), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ExchangeViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/recharge/exchange/ExchangeViewModel$buyDiamond$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Object> {
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        b(long j, long j2) {
            this.b = j;
            this.c = j2;
        }

        public final void accept(Object obj) {
            ExchangeViewModel.this.b().postValue(new StateBean(5, null, 2, null));
            LiveCashExchangeLogHelper.a.b(ExchangeViewModel.this.getC(), Long.valueOf(this.b + this.c));
        }
    }

    public final void a(Context context) {
        w<Boolean> c2;
        Observable b2;
        Observable filter;
        Observable take;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        com.bytedance.live.datacontext.DataContext a2 = com.bytedance.live.datacontext.DataContexts.a(RoomContext.class);
        if (!ZeusTransformUtils.instanceOf(a2, RoomContext.class)) {
            a2 = null;
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a2, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext == null || (c2 = roomContext.c()) == null || (b2 = c2.b()) == null || (filter = b2.filter((Predicate) ZeusTransformUtils.preCheckCast(l.a, Predicate.class, "com.byted.broadcast.lite"))) == null || (take = filter.take(1L)) == null) {
            return;
        }
        take.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new m(context2), Consumer.class, "com.byted.broadcast.lite"));
    }

    public void onCleared() {
        this.b.clear();
    }
}
