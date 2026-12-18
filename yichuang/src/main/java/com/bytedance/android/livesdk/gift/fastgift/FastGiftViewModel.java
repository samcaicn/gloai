package com.bytedance.android.livesdk.gift.fastgift;

import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.event.au;
import com.bytedance.android.livesdk.chatroom.event.m;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.model.FirstChargeTipInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: FastGiftViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 R2\u00020\u0001:\u0001RB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00106\u001a\u00020\u0014J\b\u00107\u001a\u0004\u0018\u00010\u0011J\u0006\u00108\u001a\u000209J\u0006\u0010:\u001a\u000209J\u0006\u0010;\u001a\u00020\u0014J\u0006\u0010<\u001a\u00020=J\u0006\u0010>\u001a\u00020\u0014J\b\u0010?\u001a\u00020\u0014H\u0002J\b\u0010@\u001a\u00020=H\u0014J\u000e\u0010A\u001a\u00020=2\u0006\u0010B\u001a\u00020CJ\u0010\u0010A\u001a\u00020=2\b\u0010B\u001a\u0004\u0018\u00010DJ\b\u0010E\u001a\u00020=H\u0002J\u001c\u0010F\u001a\u00020=\"\u0004\b\u0000\u0010G2\f\u0010H\u001a\b\u0012\u0004\u0012\u0002HG0IH\u0002J\u0006\u0010J\u001a\u00020=J\u0006\u0010K\u001a\u00020=J\u0010\u0010L\u001a\u00020=2\b\u0010M\u001a\u0004\u0018\u00010NJ\u0012\u0010O\u001a\u00020=2\b\u0010M\u001a\u0004\u0018\u00010NH\u0002J\b\u0010P\u001a\u00020\u0014H\u0002J\u0010\u0010Q\u001a\u00020=2\b\u0010M\u001a\u0004\u0018\u00010NR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0016\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002040\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007¨\u0006S"}, d2 = {"Lcom/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "apiException", "Landroidx/lifecycle/MutableLiveData;", "Lcom/bytedance/android/live/base/exception/ApiServerException;", "getApiException", "()Landroid/arch/lifecycle/MutableLiveData;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "fastGift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "getFastGift", "fastGiftHint", "", "getFastGiftHint", "isAnchor", "()Z", "setAnchor", "(Z)V", "isSending", "setSending", "moneyNotEnough", "Lcom/bytedance/android/livesdk/gift/fastgift/NotEnoughMessage;", "getMoneyNotEnough", "needConfirm", "getNeedConfirm", "notLogin", "getNotLogin", "repeatCount", "", "getRepeatCount", "()I", "setRepeatCount", "(I)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "rxCompositeDisposable", "sendGiftResult", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "getSendGiftResult", "toastData", "", "getToastData", "enableGift", "getGift", "getGiftId", "", "getGiftValue", "hasGift", "hideConfirm", "", "isCombo", "needShowConfirm", "onCleared", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/FastGiftUpdateEvent;", "Lcom/bytedance/android/livesdk/event/RechargeDialogPaySuccessEvent;", "plusRepeatCount", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "reset", "resetRepeatCount", "sendGift", "context", "Landroid/content/Context;", "sendGiftInternal", "shouldShowFirstChargeGuide", "trySendGift", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.fastgift.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FastGiftViewModel extends ViewModel {
    public static final a a = new a(null);
    private com.bytedance.ies.sdk.widgets.a b;
    private Room c;
    private boolean d;
    private final MutableLiveData<com.bytedance.android.livesdk.gift.model.c> e = new MutableLiveData<>();
    private final MutableLiveData<Boolean> f = new MutableLiveData<>();
    private final MutableLiveData<j> g = new MutableLiveData<>();
    private final MutableLiveData<com.bytedance.android.live.base.c_.b> h = new MutableLiveData<>();
    private final MutableLiveData<String> i = new MutableLiveData<>();
    private final MutableLiveData<NotEnoughMessage> j = new MutableLiveData<>();
    private final MutableLiveData<Boolean> k = new MutableLiveData<>();
    private final MutableLiveData<Boolean> l = new MutableLiveData<>();
    private final CompositeDisposable m = new CompositeDisposable();
    private final CompositeDisposable n = new CompositeDisposable();
    private boolean o;
    private int p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "sendGiftResultResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "accept", "com/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel$sendGiftInternal$1$1$1", "com/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<j>> {
        final /* synthetic */ Room a;
        final /* synthetic */ long b;
        final /* synthetic */ com.bytedance.android.livesdk.gift.model.c c;
        final /* synthetic */ FastGiftViewModel d;
        final /* synthetic */ Context e;

        d(Room room, long j, com.bytedance.android.livesdk.gift.model.c cVar, FastGiftViewModel fastGiftViewModel, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = room;
            this.b = j;
            this.c = cVar;
            this.d = fastGiftViewModel;
            this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<j> dVar) {
            com.bytedance.android.live.wallet.b walletCenter;
            l.d(dVar, "sendGiftResultResponse");
            this.d.b(false);
            com.bytedance.android.livesdk.gift.platform.core.h.a(this.c.d(), this.a.getId(), dVar.logId, SystemClock.uptimeMillis() - this.b);
            if (this.c.F()) {
                com.bytedance.android.livesdk.gift.platform.core.h.a(this.c.d(), this.a.getId(), dVar.logId, 1, "fast_gift", SystemClock.uptimeMillis() - this.b);
            }
            j jVar = (j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite");
            jVar.a = dVar.logId;
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(true);
            com.bytedance.ies.sdk.widgets.a b = this.d.getB();
            User user = b != null ? (User) ZeusTransformUtils.preCheckCast(b.e("data_user_in_room"), User.class, "com.byted.broadcast.lite") : null;
            com.bytedance.ies.sdk.widgets.a b2 = this.d.getB();
            com.ss.ugc.live.b.a.c_.d dVar2 = b2 != null ? (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(b2.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite") : null;
            if (dVar2 != null) {
                dVar2.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(this.a.getId(), jVar, user), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
            }
            this.d.y();
            com.bytedance.ies.sdk.widgets.a b3 = this.d.getB();
            Room room = this.a;
            l.b(jVar, "result");
            FastGiftLoggerHelper.a(b3, room, jVar.d());
            this.d.f().postValue(jVar);
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService == null || (walletCenter = iWalletService.walletCenter()) == null) {
                return;
            }
            walletCenter.a(jVar.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"<anonymous>", "", "error", "", "accept", "com/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel$sendGiftInternal$1$1$2", "com/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        final /* synthetic */ Room a;
        final /* synthetic */ com.bytedance.android.livesdk.gift.model.c b;
        final /* synthetic */ FastGiftViewModel c;
        final /* synthetic */ Context d;

        e(Room room, com.bytedance.android.livesdk.gift.model.c cVar, FastGiftViewModel fastGiftViewModel, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = room;
            this.b = cVar;
            this.c = fastGiftViewModel;
            this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(final Throwable th) {
            this.c.b(false);
            com.bytedance.android.livesdk.gift.platform.core.h.a(this.b.d(), this.a.getId(), th);
            if (this.b.F()) {
                com.bytedance.android.livesdk.gift.platform.core.h.a(this.b.d(), this.a.getId(), 1, "fast_gift", th);
            }
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                long t = this.c.t() - ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b();
                if (40001 == ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() && LiveRechargeUtils.a.a(t)) {
                    IRechargeService iRechargeService = (IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite");
                    Context context = this.d;
                    ExchangeType exchangeType = ExchangeType.EXCHANGE_TYPE_FAST_GIFT;
                    com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.c.d().getValue(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                    iRechargeService.showExchangeDialogWithCallBack(context, exchangeType, cVar != null ? cVar.b() : null, t, (IExchangeResultListener) ZeusTransformUtils.preCheckCast(new IExchangeResultListener() { // from class: com.bytedance.android.livesdk.gift.fastgift.e.e.1
                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void a() {
                            FastGiftViewModel.a(e.this.c, e.this.d);
                        }

                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void b() {
                            e.this.c.g().postValue(th);
                        }

                        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                        public void a(Throwable th2) {
                            e.this.c.g().postValue(th);
                        }
                    }, IExchangeResultListener.class, "com.byted.broadcast.lite"));
                    return;
                }
                this.c.g().postValue(th);
                return;
            }
            this.c.h().postValue(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_gift_send_failed, "string", "ttlive_live_fast_gift_send_failed")));
        }
    }

    public FastGiftViewModel() {
        a(m.class);
        a(com.bytedance.android.livesdk.event.i.class);
    }

    public static final /* synthetic */ void a(FastGiftViewModel fastGiftViewModel, Context context) {
        fastGiftViewModel.c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getB() {
        return this.b;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.b = aVar;
    }

    public final void a(Room room) {
        this.c = room;
    }

    /* renamed from: b, reason: from getter */
    public final Room getC() {
        return this.c;
    }

    public final void a(boolean z) {
        this.d = z;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    public final MutableLiveData<com.bytedance.android.livesdk.gift.model.c> d() {
        return this.e;
    }

    public final MutableLiveData<Boolean> e() {
        return this.f;
    }

    public final MutableLiveData<j> f() {
        return this.g;
    }

    public final MutableLiveData<com.bytedance.android.live.base.c_.b> g() {
        return this.h;
    }

    public final MutableLiveData<String> h() {
        return this.i;
    }

    public final MutableLiveData<NotEnoughMessage> i() {
        return this.j;
    }

    public final MutableLiveData<Boolean> j() {
        return this.k;
    }

    public final MutableLiveData<Boolean> k() {
        return this.l;
    }

    public final void b(boolean z) {
        this.o = z;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    /* renamed from: m, reason: from getter */
    public final int getP() {
        return this.p;
    }

    private final <T> void a(Class<T> cls) {
        this.n.add(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "t", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<T> {
        b() {
        }

        public final void accept(T t) {
            if (ZeusTransformUtils.instanceOf(t, m.class)) {
                FastGiftViewModel fastGiftViewModel = FastGiftViewModel.this;
                if (t == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.event.FastGiftUpdateEvent");
                }
                fastGiftViewModel.a((m) ZeusTransformUtils.preCheckCast(t, m.class, "com.byted.broadcast.lite"));
                return;
            }
            if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.event.i.class)) {
                FastGiftViewModel fastGiftViewModel2 = FastGiftViewModel.this;
                if (t == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.event.RechargeDialogPaySuccessEvent");
                }
                fastGiftViewModel2.a((com.bytedance.android.livesdk.event.i) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.event.i.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void a(com.bytedance.android.livesdk.event.i iVar) {
        if (iVar == null || iVar.getType() != 2) {
            return;
        }
        b((Context) null);
    }

    public final void a(m mVar) {
        l.d(mVar, "event");
        int i = mVar.a() == null ? 8 : 0;
        GiftManager inst = GiftManager.inst();
        l.b(inst, "GiftManager.inst()");
        if (!inst.isTemporaryFastGiftPresent() || mVar.getType() == 1) {
            if (mVar.getType() == 2 || mVar.getType() == 1) {
                this.f.postValue(Boolean.valueOf(mVar.b()));
            }
            this.e.postValue(mVar.a());
            al.e().a(ToolbarButton.FAST_GIFT, i);
        }
    }

    public final void a(Context context) {
        String a2;
        RoomAuthStatus roomAuthStatus;
        RoomAuthStatus.OffReason offReason;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.user.h a3 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        l.b(a3, "ServiceManager.getServic….java).user().currentUser");
        if (a3.childrenManagerForbidWalletFunctions()) {
            this.i.postValue(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_children_manager_wallet_info, "string", "ttlive_children_manager_wallet_info")));
            return;
        }
        if (!n()) {
            MutableLiveData<String> mutableLiveData = this.i;
            Room room = this.c;
            if (room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || (offReason = roomAuthStatus.offReason) == null || (a2 = offReason.gift) == null) {
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_disable_send_gift, "string", "ttlive_disable_send_gift"));
            }
            mutableLiveData.postValue(a2);
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            this.k.postValue(true);
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.d)) {
            return;
        }
        if (x()) {
            SettingKey<FirstChargeTipInfo> settingKey = LiveSettingKeys.LIVE_FIRST_CHARGE_TIP_INFO;
            l.b(settingKey, "LiveSettingKeys.LIVE_FIRST_CHARGE_TIP_INFO");
            FirstChargeTipInfo firstChargeTipInfo = (FirstChargeTipInfo) ZeusTransformUtils.preCheckCast(settingKey.getValue(), FirstChargeTipInfo.class, "com.byted.broadcast.lite");
            l.b(firstChargeTipInfo, "info");
            au auVar = new au(firstChargeTipInfo.getChargeDeal(), "gift", "live_detail", 2);
            com.bytedance.ies.sdk.widgets.a aVar = this.b;
            if (aVar != null) {
                aVar.a("cmd_show_pay_dialog", auVar);
                return;
            }
            return;
        }
        if (w()) {
            this.l.postValue(true);
        } else {
            b(context2);
        }
    }

    public final void b(Context context) {
        com.bytedance.android.live.wallet.b walletCenter;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.o || !p()) {
            return;
        }
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        if (((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
            this.i.postValue(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage")));
            return;
        }
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null && (walletCenter = iWalletService.walletCenter()) != null && !walletCenter.b(t()) && !k.a()) {
            long t = t() - ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b();
            if (LiveRechargeUtils.a.a(t)) {
                IRechargeService iRechargeService = (IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite");
                ExchangeType exchangeType = ExchangeType.EXCHANGE_TYPE_FAST_GIFT;
                com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.e.getValue(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                iRechargeService.showExchangeDialogWithCallBack(context2, exchangeType, cVar != null ? cVar.b() : null, t, (IExchangeResultListener) ZeusTransformUtils.preCheckCast(new c(this, context2), IExchangeResultListener.class, "com.byted.broadcast.lite"));
                return;
            }
            this.j.postValue(new NotEnoughMessage(true, ""));
            return;
        }
        c(context2);
    }

    /* compiled from: FastGiftViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel$sendGift$1", "Lcom/bytedance/android/live/recharge/api/IExchangeResultListener;", "onExchangeCancel", "", "onExchangeError", "throwable", "", "onExchangeSuccess", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements IExchangeResultListener {
        final /* synthetic */ FastGiftViewModel a;
        final /* synthetic */ Context b;

        c(FastGiftViewModel fastGiftViewModel, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = fastGiftViewModel;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void a() {
            FastGiftViewModel.a(this.a, this.b);
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void b() {
            this.a.i().postValue(new NotEnoughMessage(true, ""));
        }

        @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
        public void a(Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a_.class)) {
                MutableLiveData<NotEnoughMessage> i = this.a.i();
                String c = ((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a_.class, "com.byted.broadcast.lite")).c();
                l.b(c, "throwable.prompt");
                i.postValue(new NotEnoughMessage(true, c));
                return;
            }
            this.a.i().postValue(new NotEnoughMessage(true, ""));
        }
    }

    private final void c(Context context) {
        Room room;
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.model.c q = q();
        if (q == null || (room = this.c) == null) {
            return;
        }
        this.o = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        IGiftInternalService b2 = com.bytedance.android.livesdk.gift.util.a.b();
        int d2 = b2 != null ? b2.d() : 1;
        CompositeDisposable compositeDisposable = this.m;
        GiftRetrofitApi giftRetrofitApi = (GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite");
        long d3 = q.d();
        long id = room.getId();
        User owner = room.getOwner();
        if (owner == null || (str = owner.getId()) == null) {
            str = "";
        }
        compositeDisposable.add(giftRetrofitApi.sendWithExtra(d3, id, str, 1, 126, 0, d2, room.getId(), com.bytedance.android.live.core.gift.a.a.a().b()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(room, uptimeMillis, q, this, context2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(room, q, this, context2), Consumer.class, "com.byted.broadcast.lite"), (Action) ZeusTransformUtils.preCheckCast(new f(q, this, context2), Action.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel$sendGiftInternal$1$1$3", "com/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel$$special$$inlined$let$lambda$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements Action {
        final /* synthetic */ com.bytedance.android.livesdk.gift.model.c a;
        final /* synthetic */ FastGiftViewModel b;
        final /* synthetic */ Context c;

        f(com.bytedance.android.livesdk.gift.model.c cVar, FastGiftViewModel fastGiftViewModel, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = cVar;
            this.b = fastGiftViewModel;
            this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public final void run() {
            this.b.b(false);
        }
    }

    public final boolean n() {
        RoomAuthStatus roomAuthStatus;
        Room room = this.c;
        if (room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null) {
            return false;
        }
        return roomAuthStatus.enableGift;
    }

    private final boolean w() {
        com.bytedance.android.livesdk.ao.c<Set<String>> cVar = com.bytedance.android.livesdk.ao.b.ai;
        l.b(cVar, "LivePluginProperties.FAST_GIFT_HIDE_CONFIRM_GIFT");
        Set set = (Set) ZeusTransformUtils.preCheckCast(cVar.getValue(), Set.class, "com.byted.broadcast.lite");
        if (q() == null) {
            l.a();
        }
        return !set.contains(String.valueOf(r1.d()));
    }

    public final boolean o() {
        com.bytedance.android.livesdk.gift.model.c q = q();
        if (q != null) {
            return q.f();
        }
        return false;
    }

    public final boolean p() {
        return q() != null;
    }

    public final com.bytedance.android.livesdk.gift.model.c q() {
        GiftManager inst = GiftManager.inst();
        l.b(inst, "GiftManager.inst()");
        return inst.getFastGift();
    }

    public final long r() {
        com.bytedance.android.livesdk.gift.model.c q = q();
        if (q != null) {
            return q.d();
        }
        return 0L;
    }

    private final boolean x() {
        com.bytedance.ies.sdk.widgets.a aVar = this.b;
        User user = aVar != null ? (User) ZeusTransformUtils.preCheckCast(aVar.e("data_user_in_room"), User.class, "com.byted.broadcast.lite") : null;
        SettingKey<FirstChargeTipInfo> settingKey = LiveSettingKeys.LIVE_FIRST_CHARGE_TIP_INFO;
        l.b(settingKey, "LiveSettingKeys.LIVE_FIRST_CHARGE_TIP_INFO");
        FirstChargeTipInfo firstChargeTipInfo = (FirstChargeTipInfo) ZeusTransformUtils.preCheckCast(settingKey.getValue(), FirstChargeTipInfo.class, "com.byted.broadcast.lite");
        if (!(user != null ? user.isNeverRecharge() : false)) {
            return false;
        }
        l.b(firstChargeTipInfo, "info");
        return firstChargeTipInfo.getType() == 2 && firstChargeTipInfo.getChargeDeal() != null;
    }

    public final void s() {
        com.bytedance.android.livesdk.ao.c<Set<String>> cVar = com.bytedance.android.livesdk.ao.b.ai;
        l.b(cVar, "LivePluginProperties.FAST_GIFT_HIDE_CONFIRM_GIFT");
        Set<String> set = (Set) ZeusTransformUtils.preCheckCast(cVar.getValue(), Set.class, "com.byted.broadcast.lite");
        if (set == null) {
            set = (Set) ZeusTransformUtils.preCheckCast(new HashSet(), Set.class, "com.byted.broadcast.lite");
        }
        if (q() != null) {
            com.bytedance.android.livesdk.gift.model.c q = q();
            if (q == null) {
                l.a();
            }
            set.add(String.valueOf(q.d()));
            com.bytedance.android.livesdk.ao.c<Set<String>> cVar2 = com.bytedance.android.livesdk.ao.b.ai;
            l.b(cVar2, "LivePluginProperties.FAST_GIFT_HIDE_CONFIRM_GIFT");
            cVar2.setValue(set);
        }
    }

    public final long t() {
        if (q() != null) {
            return r0.e();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        this.p++;
    }

    public final void u() {
        this.p = 0;
    }

    public final void v() {
        this.l.setValue((Object) null);
        this.k.setValue((Object) null);
        this.j.setValue((Object) null);
        this.g.setValue((Object) null);
        this.f.setValue((Object) null);
        this.h.setValue((Object) null);
        this.i.setValue((Object) null);
    }

    public void onCleared() {
        this.m.dispose();
        this.n.dispose();
        this.b = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite");
        super.onCleared();
    }

    /* compiled from: FastGiftViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel$Companion;", "", "()V", "GIFT_SOURCE", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
