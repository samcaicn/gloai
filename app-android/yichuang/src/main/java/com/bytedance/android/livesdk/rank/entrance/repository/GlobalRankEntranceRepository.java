package com.bytedance.android.livesdk.rank.entrance.repository;

import android.os.Message;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdk.rank.entrance.RankContext;
import com.bytedance.android.livesdk.rank.entrance.animator.Action;
import com.bytedance.android.livesdk.rank.entrance.animator.RankEntranceAnimState;
import com.bytedance.android.livesdk.rank.entrance.model.RankEntranceAction;
import com.bytedance.android.livesdk.rank.entrance.model.RankEntranceData;
import com.bytedance.android.livesdk.rank.entrance.utils.RankDataConstructor;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.date.DateDef;
import com.bytedance.ies.sdk.widgets.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: GlobalRankEntranceRepository.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0018\u001a\u00020\u0014J\u0012\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0014J\u0012\u0010\u001d\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0006\u0010 \u001a\u00020\u0014J\u001a\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010&\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/repository/GlobalRankEntranceRepository;", "Landroidx/lifecycle/ViewModel;", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler$IHandler;", "rankContext", "Lcom/bytedance/android/livesdk/rank/entrance/RankContext;", "(Lcom/bytedance/android/livesdk/rank/entrance/RankContext;)V", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "mCountDownHandler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "mRankEntranceAnimState", "Lcom/bytedance/android/livesdk/rank/entrance/animator/RankEntranceAnimState;", "rankEntranceAction", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceAction;", "getRankEntranceAction", "()Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "rankEntranceAction$delegate", "Lkotlin/Lazy;", "changeToLoopMode", "", "rankEntranceData", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceData;", "changeToStaticMode", "fetchAndObserve", "handleMsg", "msg", "Landroid/os/Message;", "onCleared", "onRankEntranceInfo", PlayerMonitorEvent.LEVEL_INFO, "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "resetAnimState", "resetHourTimeCount", "time", "", "switchEntranceMode", "updateLoopModeData", "updateStaticModeText", "Companion", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.e.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class GlobalRankEntranceRepository extends ViewModel implements WeakHandler.IHandler {
    public static final a a = new a(null);
    private final CompositeDisposable b;
    private final WeakHandler c;
    private RankEntranceAnimState d;
    private final g e;
    private final RankContext f;

    public final e<RankEntranceAction> a() {
        return (e) ZeusTransformUtils.preCheckCast(this.e.a(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GlobalRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T> implements Consumer<RankEntranceInfo> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((RankEntranceInfo) ZeusTransformUtils.preCheckCast(obj, RankEntranceInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(RankEntranceInfo rankEntranceInfo) {
            GlobalRankEntranceRepository.this.a(rankEntranceInfo);
        }
    }

    public GlobalRankEntranceRepository(RankContext rankContext) {
        l.d(rankContext, "rankContext");
        this.f = rankContext;
        this.b = new CompositeDisposable();
        this.c = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.d = RankEntranceAnimState.ANIM_STATE_UNKNOWN;
        this.e = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: GlobalRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/repository/GlobalRankEntranceRepository$Companion;", "", "()V", "MSG_WHAT_REFRESH_DATA", "", "REFRESH_DATA_DELAY", "", "TAG", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: GlobalRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceAction;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function0<e<RankEntranceAction>> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e<RankEntranceAction> invoke() {
            return new e<>();
        }
    }

    public final void b() {
        k.a(((AllRankEntranceRepository) ZeusTransformUtils.preCheckCast(this.f.a().c(), AllRankEntranceRepository.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RankEntranceInfo rankEntranceInfo) {
        Logger.d("RankEntranceRepository", "current mode: " + this.d + ", RankEntranceInfo: " + rankEntranceInfo);
        com.bytedance.android.live.core.b.a.b("ttlive_rank_entrance", "current mode: " + this.d + ", RankEntranceInfo: " + rankEntranceInfo);
        a(RankDataConstructor.a.a(rankEntranceInfo));
        a(rankEntranceInfo != null ? rankEntranceInfo.deltaTime * 1000 : DateDef.HOUR, rankEntranceInfo);
    }

    private final void a(RankEntranceData rankEntranceData) {
        Logger.d("RankEntranceRepository", "current mode: " + this.d + ", data: " + rankEntranceData);
        if (rankEntranceData.a()) {
            return;
        }
        int i = d.a[this.d.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (rankEntranceData.d()) {
                        e(rankEntranceData);
                    } else {
                        b(rankEntranceData);
                    }
                }
            } else if (rankEntranceData.d()) {
                d(rankEntranceData);
            } else {
                c(rankEntranceData);
            }
        } else if (rankEntranceData.d()) {
            d(rankEntranceData);
        } else {
            b(rankEntranceData);
        }
        Logger.d("RankEntranceRepository", "current mode: " + this.d);
    }

    private final void b(RankEntranceData rankEntranceData) {
        this.d = RankEntranceAnimState.ANIM_STATE_STATIC;
        a().setValue(new RankEntranceAction(Action.CHANGE_TO_STATIC, rankEntranceData));
    }

    private final void c(RankEntranceData rankEntranceData) {
        this.d = RankEntranceAnimState.ANIM_STATE_STATIC;
        a().setValue(new RankEntranceAction(Action.UPDATE_STATIC_DATA, rankEntranceData));
    }

    private final void d(RankEntranceData rankEntranceData) {
        this.d = RankEntranceAnimState.ANIM_STATE_LOOP;
        a().setValue(new RankEntranceAction(Action.CHANGE_TO_LOOP, rankEntranceData));
    }

    private final void e(RankEntranceData rankEntranceData) {
        this.d = RankEntranceAnimState.ANIM_STATE_LOOP;
        a().setValue(new RankEntranceAction(Action.UPDATE_LOOP_DATA, rankEntranceData));
    }

    private final void a(long j, RankEntranceInfo rankEntranceInfo) {
        this.c.removeMessages(1);
        this.c.sendMessageDelayed(this.c.obtainMessage(1, RankDataConstructor.a.b(rankEntranceInfo)), j + 5000);
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        Integer valueOf = msg != null ? Integer.valueOf(msg.what) : null;
        if (valueOf != null && valueOf.intValue() == 1 && ZeusTransformUtils.instanceOf(msg.obj, RankEntranceData.class)) {
            Logger.d("RankEntranceRepository", "refresh data: " + msg.obj);
            Object obj = msg.obj;
            if (obj == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.rank.entrance.model.RankEntranceData");
            }
            a((RankEntranceData) ZeusTransformUtils.preCheckCast(obj, RankEntranceData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final void c() {
        this.b.dispose();
        this.d = RankEntranceAnimState.ANIM_STATE_UNKNOWN;
    }

    public void onCleared() {
        this.c.removeMessages(1);
        c();
    }
}
