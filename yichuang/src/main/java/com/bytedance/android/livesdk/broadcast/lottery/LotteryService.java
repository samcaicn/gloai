package com.bytedance.android.livesdk.broadcast.lottery;

import android.content.Context;
import android.os.CountDownTimer;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.broadcast.api.LotteryRetrofitApi;
import com.bytedance.android.livesdk.broadcast.lottery.dialog.LiveBroadcastLotteryCreateDialog;
import com.bytedance.android.livesdk.broadcast.lottery.dialog.LiveBroadcastLotteryDetailDialog;
import com.bytedance.android.livesdk.broadcast.lottery.model.GetLotteryResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.GetLotteryUserResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfo;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.LotteryEventMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.ranges.RangesKt;

/* compiled from: LotteryService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001<B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u001bJ\u0016\u0010!\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0014J\u000e\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020'J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0)2\u0006\u0010*\u001a\u00020\u0004H\u0007J\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0004H\u0007J\u0010\u0010,\u001a\u00020#2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u000e\u0010-\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u000200J\u0010\u00101\u001a\u00020#2\u0006\u0010*\u001a\u00020\u0004H\u0002J\u0006\u00102\u001a\u00020#J\u000e\u00103\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u001bJ\u000e\u00104\u001a\u00020#2\u0006\u0010&\u001a\u00020'J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020\u0004H\u0002J\u0010\u00107\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u00108\u001a\u00020#2\u0006\u00106\u001a\u00020\u0004H\u0002J\b\u00109\u001a\u00020#H\u0002J\u000e\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u00020\u0014*\u00020\u00188FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006="}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/LotteryService;", "", "()V", "AUDIT_POLLING_INTERVAL", "", "AUDIT_POLLING_LIMIT_TIME", "DRAW_POLLING_INTERVAL", "DRAW_POLLING_LIMIT", "LOTTERY_STATUS_AUDITING", "", "LOTTERY_STATUS_AUDIT_FAIL", "LOTTERY_STATUS_DRAW", "LOTTERY_STATUS_READY", "TAG", "", "countDownTimer", "Landroid/os/CountDownTimer;", "disposable", "Lio/reactivex/disposables/Disposable;", "hasLottery", "", "getHasLottery", "()Z", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "onLotteryStatusChangedListeners", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/broadcast/lottery/LotteryService$OnLotteryStatusChangedListener;", "Lkotlin/collections/ArrayList;", "isFinished", "isFinished$annotations", "(Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;)V", "(Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;)Z", "addOnLotteryStatusChangedListener", "listener", "", "notifyNow", "createLottery", "context", "Landroid/content/Context;", "formatTimeRemain", "Lkotlin/Pair;", "timeRemainInSecond", "formatTimeRemainString", "onLotteryStatusChanged", "onNewLotteryCreated", "onReceiveAuditMessage", "message", "Lcom/bytedance/android/livesdk/message/model/LotteryEventMessage;", "onTimerTick", "release", "removeOnLotteryStatusChangedListener", "showLottery", "startAuditPolling", "lotteryId", "startCountDownTimer", "startDrawPolling", "stopPolling", "tryShowLottery", "roomId", "OnLotteryStatusChangedListener", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LotteryService {
    private static LotteryInfo b;
    private static Disposable d;
    private static CountDownTimer e;
    public static final LotteryService a = new LotteryService();
    private static final ArrayList<a> c = new ArrayList<>();

    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/LotteryService$OnLotteryStatusChangedListener;", "", "onLotteryStatusChanged", "", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "onTimerTick", "timeRemainInSecond", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(long j);

        void a(LotteryInfo lotteryInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryResult;", "it", "", "apply", "(Ljava/lang/Long;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T, R> implements Function<T, ObservableSource<? extends R>> {
        final /* synthetic */ long a;

        b(long j) {
            this.a = j;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final Observable<com.bytedance.android.live.network.response.d<GetLotteryResult>> a(Long l) {
            kotlin.jvm.internal.l.d(l, "it");
            return ((LotteryRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LotteryRetrofitApi.class), LotteryRetrofitApi.class, "com.byted.broadcast.lite")).fetchLotteryInfo(this.a, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function2<Integer, String, ab> {
        public static final d a = new d();

        d() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            LotteryService.a.c();
            com.bytedance.android.live.core.b_.a.e("LotteryService", "startAuditPolling failed errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<GetLotteryResult>> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<GetLotteryResult> dVar) {
            GetLotteryResult getLotteryResult = (GetLotteryResult) ZeusTransformUtils.preCheckCast(dVar.data, GetLotteryResult.class, "com.byted.broadcast.lite");
            LotteryInfo a2 = getLotteryResult != null ? getLotteryResult.getA() : null;
            if (a2 == null) {
                com.bytedance.android.live.core.b_.a.e("LotteryService", "startAuditPolling failed lotteryInfo is null");
                LotteryService.a.c();
                return;
            }
            int status = a2.getStatus();
            LotteryInfo b = LotteryService.b(LotteryService.a);
            Integer valueOf = b != null ? Integer.valueOf(b.getStatus()) : null;
            if (valueOf == null || status != valueOf.intValue()) {
                LotteryService.a.c();
                LotteryService.a.c(a2);
                if (status == 1) {
                    LotteryService.a.d(a2);
                    return;
                } else {
                    com.bytedance.android.livesdk.broadcast.lottery.b.a();
                    return;
                }
            }
            LotteryService lotteryService = LotteryService.a;
            LotteryService.b = a2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryUserResult;", "it", "", "apply", "(Ljava/lang/Long;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T, R> implements Function<T, ObservableSource<? extends R>> {
        final /* synthetic */ long a;

        g(long j) {
            this.a = j;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final Observable<com.bytedance.android.live.network.response.d<GetLotteryUserResult>> a(Long l) {
            kotlin.jvm.internal.l.d(l, "it");
            return ((LotteryRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LotteryRetrofitApi.class), LotteryRetrofitApi.class, "com.byted.broadcast.lite")).fetchLotteryUserInfo(this.a, 11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends m implements Function2<Integer, String, ab> {
        public static final i a = new i();

        i() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            LotteryService.a.c();
            com.bytedance.android.live.core.b_.a.e("LotteryService", "fetchLotteryUserInfo failed errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryUserResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<com.bytedance.android.live.network.response.d<GetLotteryUserResult>> {
        public static final j a = new j();

        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<GetLotteryUserResult> dVar) {
            GetLotteryUserResult getLotteryUserResult = (GetLotteryUserResult) ZeusTransformUtils.preCheckCast(dVar.data, GetLotteryUserResult.class, "com.byted.broadcast.lite");
            LotteryInfo a2 = getLotteryUserResult != null ? getLotteryUserResult.getA() : null;
            if (a2 == null) {
                com.bytedance.android.live.core.b_.a.e("LotteryService", "fetchLotteryUserInfo failed lotteryUserInfo is null");
                LotteryService.a.c();
                return;
            }
            int status = a2.getStatus();
            LotteryInfo b = LotteryService.b(LotteryService.a);
            Integer valueOf = b != null ? Integer.valueOf(b.getStatus()) : null;
            if (valueOf == null || status != valueOf.intValue()) {
                LotteryService.a.c();
                LotteryService.a.c(a2);
                com.bytedance.android.livesdk.broadcast.lottery.b.a();
            } else {
                LotteryService lotteryService = LotteryService.a;
                LotteryService.b = a2;
            }
        }
    }

    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k extends m implements Function1<LotteryInfo, ab> {
        public static final k a = new k();

        k() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LotteryInfo) ZeusTransformUtils.preCheckCast(obj, LotteryInfo.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LotteryInfo lotteryInfo) {
            if (lotteryInfo == null) {
                com.bytedance.android.live.core.b_.a.e("LotteryService", "fetchLotteryInfo failed lotteryInfo is null");
            } else if (lotteryInfo.getStatus() == 4) {
                LotteryService.a.d(lotteryInfo.getLotteryId());
            } else if (lotteryInfo.getStatus() != 1) {
                return;
            } else {
                LotteryService.a.d(lotteryInfo);
            }
            LotteryService.a.c(lotteryInfo);
        }
    }

    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l extends m implements Function2<Integer, String, ab> {
        public static final l a = new l();

        l() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            com.bytedance.android.live.core.b_.a.e("LotteryService", "fetchLotteryInfo failed errorCode: " + i + ", errMsg: " + str);
        }
    }

    private LotteryService() {
    }

    public static final /* synthetic */ void a(LotteryService lotteryService, Disposable disposable) {
        d = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ LotteryInfo b(LotteryService lotteryService) {
        return b;
    }

    public static final boolean a(LotteryInfo lotteryInfo) {
        kotlin.jvm.internal.l.d(lotteryInfo, "$this$isFinished");
        return lotteryInfo.getStatus() == 2 || lotteryInfo.getStatus() == 5;
    }

    public final boolean a() {
        return b != null;
    }

    public final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        LotteryInfo lotteryInfo = b;
        if (lotteryInfo == null) {
            b(context2);
            return;
        }
        if (a(lotteryInfo)) {
            c((LotteryInfo) null);
        }
        new LiveBroadcastLotteryDetailDialog(context2, lotteryInfo).show();
    }

    public final void b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        Long valueOf = currentRoom != null ? Long.valueOf(currentRoom.getId()) : null;
        if (valueOf == null || valueOf.longValue() == 0) {
            return;
        }
        new LiveBroadcastLotteryCreateDialog(context2, valueOf.longValue()).show();
    }

    public final void b(LotteryInfo lotteryInfo) {
        kotlin.jvm.internal.l.d(lotteryInfo, "lotteryInfo");
        c(lotteryInfo);
        if (lotteryInfo.getStatus() == 4) {
            d(lotteryInfo.getLotteryId());
        } else if (lotteryInfo.getStatus() == 1) {
            d(lotteryInfo);
        } else {
            com.bytedance.android.livesdk.broadcast.lottery.b.a();
            return;
        }
        com.bytedance.android.livesdk.broadcast.lottery.b.a(Long.valueOf(lotteryInfo.getLotteryId()));
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "roomId");
        long a2 = com.bytedance.android.livesdk.broadcast.lottery.b.a(str);
        if (a2 == 0) {
            return;
        }
        LotteryDataSource.a.b(a2, (Function1) ZeusTransformUtils.preCheckCast(k.a, Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(l.a, Function2.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final String a(long j2) {
        n<String, String> b2 = b(j2);
        return ((String) ZeusTransformUtils.preCheckCast(b2.a(), String.class, "com.byted.broadcast.lite")) + ':' + ((String) ZeusTransformUtils.preCheckCast(b2.b(), String.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final n<String, String> b(long j2) {
        long coerceAtLeast = RangesKt.coerceAtLeast(j2, 0L);
        long j3 = 60;
        return new n<>(kotlin.e.n.a(String.valueOf(coerceAtLeast / j3), 2, '0'), kotlin.e.n.a(String.valueOf(coerceAtLeast % j3), 2, '0'));
    }

    public final void a(a aVar, boolean z) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar2, "listener");
        if (a(aVar2) && z) {
            aVar2.a(b);
        }
    }

    public final boolean a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar2, "listener");
        ArrayList<a> arrayList = c;
        if (arrayList.contains(aVar2)) {
            return false;
        }
        return arrayList.add(aVar2);
    }

    public final boolean b(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(aVar2, "listener");
        return c.remove(aVar2);
    }

    public final void c(LotteryInfo lotteryInfo) {
        LotteryInfo lotteryInfo2 = b;
        if (lotteryInfo2 != null && lotteryInfo2.getStatus() == 4 && lotteryInfo != null) {
            WeakReference<LiveBroadcastLotteryDetailDialog> a2 = LiveBroadcastLotteryDetailDialog.b.a();
            if ((a2 != null ? (LiveBroadcastLotteryDetailDialog) ZeusTransformUtils.preCheckCast(a2.get(), LiveBroadcastLotteryDetailDialog.class, "com.byted.broadcast.lite") : null) == null) {
                int status = lotteryInfo.getStatus();
                if (status == 1) {
                    au.b("审核通过，钻石福袋已发起");
                } else if (status == 5) {
                    au.b("福袋审核未通过");
                }
            }
        }
        b = lotteryInfo;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a(lotteryInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(long j2) {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a(j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(long j2) {
        Disposable disposable = d;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable doOnComplete = Observable.intervalRange(0L, 120L, 5L, 5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).flatMap((Function) ZeusTransformUtils.preCheckCast(new b(j2), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).doOnComplete((Action) ZeusTransformUtils.preCheckCast(c.a, Action.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(doOnComplete, "Observable.intervalRange…ete { disposable = null }");
        d = com.bytedance.android.livesdk.broadcast.game.a.a(doOnComplete, (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(d.a, Function2.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Action {
        public static final c a = new c();

        c() {
        }

        public final void run() {
            LotteryService.a(LotteryService.a, (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(LotteryEventMessage lotteryEventMessage) {
        int i2;
        kotlin.jvm.internal.l.d(lotteryEventMessage, "message");
        LotteryInfo lotteryInfo = b;
        if (lotteryInfo == null || lotteryInfo.getLotteryId() != lotteryEventMessage.lotteryId || (i2 = lotteryEventMessage.lotteryStatus) == lotteryInfo.getStatus()) {
            return;
        }
        LotteryInfo a2 = LotteryInfo.a(lotteryInfo, 0L, 0L, null, null, i2, 0L, 0L, 0L, lotteryEventMessage.lotteryStartTime, lotteryEventMessage.lotteryDrawTime, 0L, 0L, null, lotteryEventMessage.lotteryCurrentTime, 0L, 23791, null);
        c();
        c(a2);
        if (i2 == 1) {
            d(a2);
        } else {
            com.bytedance.android.livesdk.broadcast.lottery.b.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(long j2) {
        Disposable disposable = d;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable doOnComplete = Observable.intervalRange(0L, 10L, 0L, 3L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).flatMap((Function) ZeusTransformUtils.preCheckCast(new g(j2), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).doOnComplete((Action) ZeusTransformUtils.preCheckCast(h.a, Action.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(doOnComplete, "Observable.intervalRange…ete { disposable = null }");
        d = com.bytedance.android.livesdk.broadcast.game.a.a(doOnComplete, (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(i.a, Function2.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(j.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements Action {
        public static final h a = new h();

        h() {
        }

        public final void run() {
            LotteryService.a(LotteryService.a, (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LotteryService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/broadcast/lottery/LotteryService$startCountDownTimer$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends CountDownTimer {
        final /* synthetic */ LotteryInfo a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(LotteryInfo lotteryInfo, long j, long j2) {
            super(j, j2);
            this.a = lotteryInfo;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            LotteryService.a.c(millisUntilFinished / 1000);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LotteryService lotteryService = LotteryService.a;
            LotteryService.e = (CountDownTimer) ZeusTransformUtils.preCheckCast((Object) null, CountDownTimer.class, "com.byted.broadcast.lite");
            LotteryService.a.e(this.a.getLotteryId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(LotteryInfo lotteryInfo) {
        e = new f(lotteryInfo, 1000 * com.bytedance.android.livesdk.broadcast.lottery.model.j.a(lotteryInfo), 1000L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Disposable disposable = d;
        if (disposable != null) {
            d = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
            disposable.dispose();
        }
    }

    public final void b() {
        c();
        b = (LotteryInfo) ZeusTransformUtils.preCheckCast((Object) null, LotteryInfo.class, "com.byted.broadcast.lite");
        CountDownTimer countDownTimer = e;
        if (countDownTimer != null) {
            e = (CountDownTimer) ZeusTransformUtils.preCheckCast((Object) null, CountDownTimer.class, "com.byted.broadcast.lite");
            countDownTimer.cancel();
        }
    }
}
