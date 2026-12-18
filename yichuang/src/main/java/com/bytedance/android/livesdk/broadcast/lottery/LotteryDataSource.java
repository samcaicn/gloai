package com.bytedance.android.livesdk.broadcast.lottery;

import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.broadcast.api.LotteryRetrofitApi;
import com.bytedance.android.livesdk.broadcast.lottery.model.GetLotteryResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.GetLotteryUserResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryConfig;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryConfigResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfo;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfoResult;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;

/* compiled from: LotteryDataSource.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u009d\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u001028\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00150\u0017Jm\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u001028\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00150\u0017Jm\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u000e2#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u001028\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00150\u0017Jm\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00062#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u001028\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00150\u0017Ju\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000e2#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010#¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u001028\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00150\u0017¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/LotteryDataSource;", "", "()V", "createLottery", "Lio/reactivex/disposables/Disposable;", "roomId", "", "prizeCount", "luckyCount", "countDown", IHostShare.ShareType.COMMAND, "", "conditions", "minFansLevel", "", "onResult", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "Lkotlin/ParameterName;", "name", "result", "", "onFail", "Lkotlin/Function2;", "errorCode", "errMsg", "fetchLotteryConfig", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryConfig;", "fetchLotteryHistory", "offset", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfoResult;", "fetchLotteryInfo", "lotteryId", "fetchLotteryUserInfo", "scene", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryUserResult;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LotteryDataSource {
    public static final LotteryDataSource a = new LotteryDataSource();

    /* compiled from: LotteryDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<GetLotteryResult>> {
        final /* synthetic */ Function1 a;

        a(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<GetLotteryResult> dVar) {
            Function1 function1 = this.a;
            GetLotteryResult getLotteryResult = (GetLotteryResult) ZeusTransformUtils.preCheckCast(dVar.data, GetLotteryResult.class, "com.byted.broadcast.lite");
            function1.invoke(getLotteryResult != null ? getLotteryResult.getA() : null);
        }
    }

    /* compiled from: LotteryDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryConfigResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<LotteryConfigResult>> {
        final /* synthetic */ Function1 a;

        b(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<LotteryConfigResult> dVar) {
            List<LotteryConfig> a;
            Function1 function1 = this.a;
            LotteryConfigResult lotteryConfigResult = (LotteryConfigResult) ZeusTransformUtils.preCheckCast(dVar.data, LotteryConfigResult.class, "com.byted.broadcast.lite");
            LotteryConfig lotteryConfig = null;
            if (lotteryConfigResult != null && (a = lotteryConfigResult.a()) != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(a, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    T next = it.next();
                    boolean z = true;
                    if (((LotteryConfig) ZeusTransformUtils.preCheckCast(next, LotteryConfig.class, "com.byted.broadcast.lite")).getB() != 1) {
                        z = false;
                    }
                    if (z) {
                        lotteryConfig = next;
                        break;
                    }
                }
                lotteryConfig = (LotteryConfig) ZeusTransformUtils.preCheckCast(lotteryConfig, LotteryConfig.class, "com.byted.broadcast.lite");
            }
            function1.invoke(lotteryConfig);
        }
    }

    /* compiled from: LotteryDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfoResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<LotteryInfoResult>> {
        final /* synthetic */ Function1 a;

        c(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<LotteryInfoResult> dVar) {
            this.a.invoke(dVar.data);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<GetLotteryResult>> {
        final /* synthetic */ Function1 a;

        d(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<GetLotteryResult> dVar) {
            Function1 function1 = this.a;
            GetLotteryResult getLotteryResult = (GetLotteryResult) ZeusTransformUtils.preCheckCast(dVar.data, GetLotteryResult.class, "com.byted.broadcast.lite");
            function1.invoke(getLotteryResult != null ? getLotteryResult.getA() : null);
        }
    }

    /* compiled from: LotteryDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryUserResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<GetLotteryUserResult>> {
        final /* synthetic */ Function1 a;

        e(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<GetLotteryUserResult> dVar) {
            this.a.invoke(dVar.data);
        }
    }

    private LotteryDataSource() {
    }

    public final Disposable a(long j, Function1<? super LotteryConfig, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        l.d(function22, "onFail");
        Observable observeOn = ((LotteryRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LotteryRetrofitApi.class), LotteryRetrofitApi.class, "com.byted.broadcast.lite")).fetchLotteryConfig(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "LiveClient.get().getServ…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(function12), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…ype == 1 })\n            }");
        return subscribe;
    }

    public final Disposable a(long j, long j2, long j3, long j4, String str, String str2, int i, Function1<? super LotteryInfo, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(str, IHostShare.ShareType.COMMAND);
        l.d(str2, "conditions");
        l.d(function12, "onResult");
        l.d(function22, "onFail");
        Observable observeOn = ((LotteryRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LotteryRetrofitApi.class), LotteryRetrofitApi.class, "com.byted.broadcast.lite")).createLottery(1L, j, 1L, j2, j3, j4, str, str2, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "LiveClient.get().getServ…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(function12), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…onse.data?.lotteryInfo) }");
        return subscribe;
    }

    public final Disposable b(long j, Function1<? super LotteryInfo, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        l.d(function22, "onFail");
        Observable observeOn = ((LotteryRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LotteryRetrofitApi.class), LotteryRetrofitApi.class, "com.byted.broadcast.lite")).fetchLotteryInfo(j, 5).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "LiveClient.get().getServ…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(function12), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…onse.data?.lotteryInfo) }");
        return subscribe;
    }

    public final Disposable a(long j, int i, Function1<? super GetLotteryUserResult, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        l.d(function22, "onFail");
        Observable observeOn = ((LotteryRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LotteryRetrofitApi.class), LotteryRetrofitApi.class, "com.byted.broadcast.lite")).fetchLotteryUserInfo(j, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "LiveClient.get().getServ…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(function12), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…t.invoke(response.data) }");
        return subscribe;
    }

    public final Disposable a(int i, Function1<? super LotteryInfoResult, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        l.d(function22, "onFail");
        Observable observeOn = ((LotteryRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LotteryRetrofitApi.class), LotteryRetrofitApi.class, "com.byted.broadcast.lite")).fetchLotteryHistory(10, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "LiveClient.get().getServ…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(function12), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…t.invoke(response.data) }");
        return subscribe;
    }
}
