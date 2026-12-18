package com.bytedance.android.live.liveinteract.multianchor.pk;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.base.IMultiAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.b;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bo;
import com.bytedance.android.livesdk.message.model.bx;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.AppLifeCycleMonitor;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePair;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTask;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTaskConfig;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleStatsMeta;
import com.bytedance.live.datacontext.aa;
import com.bytedance.live.datacontext.MutableMemberConfig;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.Scheduler;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: MultiAnchorPkDataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0012\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u0002072\u0006\u0010>\u001a\u00020\u000fH\u0002J\u0006\u0010?\u001a\u00020<J\u0010\u0010@\u001a\u00020<2\u0006\u0010>\u001a\u00020\u000fH\u0002J\b\u0010A\u001a\u00020<H\u0002J\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0(J\u0006\u0010C\u001a\u00020\u000fJ\"\u0010D\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010J\b\u0010E\u001a\u00020<H\u0002J\u0018\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020\u000fH\u0002J\u0012\u0010I\u001a\u00020<2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J\b\u0010L\u001a\u00020<H\u0002J\u0010\u0010M\u001a\u00020<2\u0006\u0010N\u001a\u00020OH\u0002J\u0014\u0010P\u001a\u00020<2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020302J\u0010\u0010R\u001a\u00020<2\u0006\u0010S\u001a\u000207H\u0002J\b\u0010T\u001a\u00020<H\u0002R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0(0'¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0'¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001d\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020'¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0010\u00105\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002070'¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "Lcom/bytedance/live/datacontext/DataContext;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "battleSetting", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;", "getBattleSetting", "()Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;", "setBattleSetting", "(Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;)V", "battleUserRoleMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "callback", "com/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext$callback$1", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext$callback$1;", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "currentPkState", "getCurrentPkState", "()I", "isAnchor", "", "isFinisher", "isTopSecKillTrigger", "lastBattleResultVisible", "Lcom/bytedance/live/datacontext/IMutableNullable;", "getLastBattleResultVisible", "()Lcom/bytedance/live/datacontext/IMutableNullable;", "lastBattleResultVisible$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "pkCount", "pkEndTimeOutDisposable", "Lio/reactivex/disposables/Disposable;", "pkResult", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "getPkResult", "()Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "pkState", "getPkState", "pkStateObserver", "Landroidx/lifecycle/Observer;", "getRoomContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "scoreState", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleScorePair;", "getScoreState", "timeCountDown", "timeLeft", "", "getTimeLeft", "userCenter", "Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "battleFinish", "", "channelId", "source", "finishLink", "finishPk", "getBattleStats", "getCommonLogParams", "getPkCount", "getUserRoleMap", "logConnectionSuccess", "logPkEnd", "reason", "killFinishType", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "pkTimeOut", "sendPkAction", "action", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/IMultiAction;", "setPkResult", "scoreList", "startPenalty", "penaltyTimeMillis", "startTimeDown", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiAnchorPkDataContext extends com.bytedance.live.datacontext.DataContext implements com.ss.ugc.live.b.a.c_.g {
    private final CompositeDisposable c;
    private boolean d;
    private final com.bytedance.ies.sdk.widgets.e<Integer> e;
    private final com.bytedance.ies.sdk.widgets.e<Long> f;
    private final com.bytedance.ies.sdk.widgets.e<List<BattleScorePair>> g;
    private final com.bytedance.ies.sdk.widgets.e<Map<String, Integer>> h;
    private Disposable i;
    private Disposable j;
    private BattleSetting k;
    private HashMap<String, Integer> l;
    private final com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter m;
    private int n;
    private boolean o;
    private boolean p;
    private final z q;
    private final c r;
    private final Observer<Integer> s;
    private final RoomContext t;
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(MultiAnchorPkDataContext.class), "lastBattleResultVisible", "getLastBattleResultVisible()Lcom/bytedance/live/datacontext/IMutableNullable;")), kotlin.c.h.class, "com.byted.broadcast.lite")};
    public static final a b = new a(null);
    private static final String u = u;
    private static final String u = u;
    private static final int v = 1;
    private static final int w = 2;
    private static final int x = 3;

    public final com.bytedance.live.datacontext.IMutableNullable<Boolean> g() {
        return (com.bytedance.live.datacontext.IMutableNullable) ZeusTransformUtils.preCheckCast(this.q.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[0]), com.bytedance.live.datacontext.IMutableNullable.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        final /* synthetic */ int b;

        b(int i) {
            this.b = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            int i = this.b;
            if (i == 3) {
                IMultiAnchorService a = IMultiAnchorService.f.a();
                if (a != null) {
                    a.a(null, true, "close_link");
                }
                MultiAnchorPkDataContext.a(MultiAnchorPkDataContext.this, (IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPenalFinishAction(), IMultiAction.class, "com.byted.broadcast.lite"));
                return;
            }
            if (i != 2) {
                MultiAnchorPkDataContext.this.q();
            } else {
                MultiAnchorPkDataContext.a(MultiAnchorPkDataContext.this, (IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPenalFinishAction(), IMultiAction.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUserList;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.multianchor.g.f>> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.multianchor.g.f> dVar) {
            List<? extends BattleScorePair> list;
            BattleStatsMeta battleStatsMeta = ((com.bytedance.android.live.liveinteract.multianchor.g.f) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.multianchor.g.f.class, "com.byted.broadcast.lite")).b;
            if (battleStatsMeta != null) {
                MultiAnchorPkDataContext.this.a(battleStatsMeta.battleSetting);
                com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
                BattleSetting k = MultiAnchorPkDataContext.this.getK();
                h.d = k != null ? k.battleId : 0L;
                MultiAnchorPkDataContext multiAnchorPkDataContext = MultiAnchorPkDataContext.this;
                if (battleStatsMeta == null || (list = battleStatsMeta.battleScorePairList) == null) {
                    list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                multiAnchorPkDataContext.a(list);
                MultiAnchorPkDataContext.this.d().setValue(battleStatsMeta.battleScorePairList);
                BattleSetting k2 = MultiAnchorPkDataContext.this.getK();
                if (k2 != null && k2.needSkipPenal()) {
                    com.bytedance.android.live.core.b_.a.e(MultiAnchorPkDataContext.b.a(), "skip penal " + MultiAnchorPkDataContext.this.getK());
                    if (MultiAnchorPkDataContext.this.d) {
                        MultiAnchorPkDataContext.this.a(4);
                    }
                    MultiAnchorPkDataContext.a(MultiAnchorPkDataContext.this, (IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPKOptimizedEndAction(), IMultiAction.class, "com.byted.broadcast.lite"));
                    return;
                }
                MultiAnchorPkDataContext.a(MultiAnchorPkDataContext.this, (IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPKEndAction(), IMultiAction.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            MultiAnchorPkDataContext multiAnchorPkDataContext = MultiAnchorPkDataContext.this;
            List<? extends BattleScorePair> list = (List) ZeusTransformUtils.preCheckCast(multiAnchorPkDataContext.d().getValue(), List.class, "com.byted.broadcast.lite");
            if (list == null) {
                list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            multiAnchorPkDataContext.a(list);
            MultiAnchorPkDataContext.a(MultiAnchorPkDataContext.this, (IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPKEndAction(), IMultiAction.class, "com.byted.broadcast.lite"));
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/MutableMemberConfig;", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function1<ac<Boolean>, ab> {
        public static final f a = new f();

        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ac) ZeusTransformUtils.preCheckCast(obj, ac.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(ac<Boolean> acVar) {
            kotlin.jvm.internal.l.d(acVar, "$receiver");
            acVar.a((Scheduler) ZeusTransformUtils.preCheckCast((Object) null, Scheduler.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Observer<Integer> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            int b = com.bytedance.android.live.liveinteract.multianchor.pk.j.b();
            if (num != null && num.intValue() == b) {
                MultiAnchorPkDataContext.this.e().setValue(new HashMap());
                MultiAnchorPkDataContext.this.r();
                return;
            }
            int c = com.bytedance.android.live.liveinteract.multianchor.pk.j.c();
            if (num != null && num.intValue() == c) {
                BattleSetting k = MultiAnchorPkDataContext.this.getK();
                if (k != null) {
                    long optimizePunishDuration = k.getOptimizePunishDuration();
                    long j = 1000;
                    long a = (((k.duration + optimizePunishDuration) * j) + k.startTimeMs) - br.a();
                    if (k.punishStartTimeMs != 0) {
                        a = ((optimizePunishDuration * j) + k.punishStartTimeMs) - br.a();
                    }
                    if (a > 0) {
                        MultiAnchorPkDataContext.this.a(a);
                        return;
                    } else {
                        MultiAnchorPkDataContext.a(MultiAnchorPkDataContext.this, (IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPenalFinishAction(), IMultiAction.class, "com.byted.broadcast.lite"));
                        return;
                    }
                }
                return;
            }
            MultiAnchorPkDataContext.this.d().setValue(new ArrayList());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Long> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            MultiAnchorPkDataContext.this.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "aLong", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T, R> implements Function<T, R> {
        final /* synthetic */ int a;

        i(int i) {
            this.a = i;
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue()));
        }

        public final long a(long j) {
            return this.a - j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "time", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Long> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
        }

        public final void a(long j) {
            MultiAnchorPkDataContext.this.c().setValue(Long.valueOf(j));
            if (j <= 0) {
                if (MultiAnchorPkDataContext.this.d) {
                    MultiAnchorPkDataContext.this.a(4);
                }
                Disposable disposable = MultiAnchorPkDataContext.this.i;
                if (disposable != null) {
                    disposable.dispose();
                }
                MultiAnchorPkDataContext.a(MultiAnchorPkDataContext.this, (IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPenalFinishAction(), IMultiAction.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "left", "", "accept", "com/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext$startTimeDown$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<Long> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
        }

        public final void a(long j) {
            if (j >= 0) {
                MultiAnchorPkDataContext.this.c().setValue(Long.valueOf(j));
            }
            if (j == 0 && MultiAnchorPkDataContext.this.d) {
                Disposable disposable = MultiAnchorPkDataContext.this.i;
                if (disposable != null) {
                    disposable.dispose();
                }
                MultiAnchorPkDataContext.this.a(1);
            }
            if (j != 0 || MultiAnchorPkDataContext.this.d) {
                return;
            }
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(MultiAnchorPkDataContext.this.b().getValue(), Integer.class, "com.byted.broadcast.lite");
            int b = com.bytedance.android.live.liveinteract.multianchor.pk.j.b();
            if (num != null && num.intValue() == b) {
                MultiAnchorPkDataContext.this.s();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "aLong", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T, R> implements Function<T, R> {
        final /* synthetic */ long a;

        l(long j) {
            this.a = j;
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue()));
        }

        public final long a(long j) {
            return this.a - j;
        }
    }

    public MultiAnchorPkDataContext(RoomContext roomContext) {
        com.bytedance.ies.sdk.widgets.e a2;
        kotlin.jvm.internal.l.d(roomContext, "roomContext");
        this.t = roomContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        this.d = ((Boolean) ZeusTransformUtils.preCheckCast(roomContext.h().c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        com.bytedance.ies.sdk.widgets.e<Integer> eVar = new com.bytedance.ies.sdk.widgets.e<>();
        this.e = eVar;
        this.f = new com.bytedance.ies.sdk.widgets.e<>();
        this.g = new com.bytedance.ies.sdk.widgets.e<>();
        this.h = new com.bytedance.ies.sdk.widgets.e<>();
        this.l = new HashMap<>();
        IMultiAnchorService a3 = IMultiAnchorService.f.a();
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter f2 = a3 != null ? a3.f() : null;
        this.m = f2;
        this.q = aa.a(this, (Function1) ZeusTransformUtils.preCheckCast(glide.a, Function1.class, "com.byted.broadcast.lite"));
        c cVar = new c();
        this.r = cVar;
        Observer<Integer> observer = (Observer) ZeusTransformUtils.preCheckCast(new g(), Observer.class, "com.byted.broadcast.lite");
        this.s = observer;
        Disposable subscribe = getOnCleared().subscribe((Action) ZeusTransformUtils.preCheckCast(new Action() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.b.1
            public final void run() {
                com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(MultiAnchorPkDataContext.this.getT().i().c(), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
                if (dVar != null) {
                    dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(MultiAnchorPkDataContext.this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
                }
                com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar = MultiAnchorPkDataContext.this.m;
                if (bVar != null) {
                    bVar.b((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(MultiAnchorPkDataContext.this.r, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
                }
                MultiAnchorPkDataContext.this.b().removeObserver(MultiAnchorPkDataContext.this.s);
                MultiAnchorPkDataContext.this.c.dispose();
            }
        }, Action.class, "com.byted.broadcast.lite"));
        if (subscribe != null) {
            com.bytedance.android.live.core.rxutils.k.a(subscribe, compositeDisposable);
        }
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(roomContext.i().c(), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.LINK_MIC.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.LINK_MIC_BATTLE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.LINK_MIC_BATTLE_FINISH.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.LINK_MIC_BATTLE_TEAM_TASK.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.o = false;
        if (f2 != null) {
            f2.a((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(cVar, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
        eVar.observeForever(observer);
        if (this.d || f2 == null || (a2 = f2.a()) == null) {
            return;
        }
        a2.observeForever((Observer) ZeusTransformUtils.preCheckCast(new Observer<BattleStatsMeta>() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.b.2
            public /* synthetic */ void onChanged(Object obj) {
                a((BattleStatsMeta) ZeusTransformUtils.preCheckCast(obj, BattleStatsMeta.class, "com.byted.broadcast.lite"));
            }

            public final void a(BattleStatsMeta battleStatsMeta) {
                List<? extends BattleScorePair> list;
                BattleSetting battleSetting;
                BattleSetting battleSetting2;
                if (battleStatsMeta != null && (battleSetting2 = battleStatsMeta.battleSetting) != null && battleSetting2.battleId == 0) {
                    MultiAnchorPkDataContext.this.b().setValue(Integer.valueOf(com.bytedance.android.live.liveinteract.multianchor.pk.j.a()));
                    return;
                }
                Long valueOf = (battleStatsMeta == null || (battleSetting = battleStatsMeta.battleSetting) == null) ? null : Long.valueOf(battleSetting.battleId);
                BattleSetting k2 = MultiAnchorPkDataContext.this.getK();
                if (kotlin.jvm.internal.l.a(valueOf, k2 != null ? Long.valueOf(k2.battleId) : null)) {
                    MultiAnchorPkDataContext.this.b().setValue(Integer.valueOf(com.bytedance.android.live.liveinteract.multianchor.pk.j.a()));
                    return;
                }
                MultiAnchorPkDataContext.this.a(battleStatsMeta != null ? battleStatsMeta.battleSetting : null);
                com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
                BattleSetting k3 = MultiAnchorPkDataContext.this.getK();
                h2.d = k3 != null ? k3.battleId : 0L;
                BattleSetting k4 = MultiAnchorPkDataContext.this.getK();
                if (k4 != null) {
                    if (k4.finished > 0) {
                        MultiAnchorPkDataContext multiAnchorPkDataContext = MultiAnchorPkDataContext.this;
                        if (battleStatsMeta == null || (list = battleStatsMeta.battleScorePairList) == null) {
                            list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                        }
                        multiAnchorPkDataContext.a(list);
                    }
                    MultiAnchorPkDataContext multiAnchorPkDataContext2 = MultiAnchorPkDataContext.this;
                    MultiAnchorPkDataContext.a(multiAnchorPkDataContext2, (IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPKStartAction(multiAnchorPkDataContext2.getK()), IMultiAction.class, "com.byted.broadcast.lite"));
                    MultiAnchorPkDataContext.this.d().setValue(battleStatsMeta != null ? battleStatsMeta.battleScorePairList : null);
                }
            }
        }, Observer.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void a(MultiAnchorPkDataContext multiAnchorPkDataContext, IMultiAction iMultiAction) {
        multiAnchorPkDataContext.a((IMultiAction) ZeusTransformUtils.wrapperContextForParams(iMultiAction, IMultiAction.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: l, reason: from getter */
    public final RoomContext getT() {
        return this.t;
    }

    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext$Companion;", "", "()V", "EVEN", "", "getEVEN", "()I", "LOSE", "getLOSE", "TAG", "", "getTAG", "()Ljava/lang/String;", "WIN", "getWIN", "getContext", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a() {
            return MultiAnchorPkDataContext.u;
        }

        public final int b() {
            return MultiAnchorPkDataContext.v;
        }

        public final int c() {
            return MultiAnchorPkDataContext.w;
        }

        public final int d() {
            return MultiAnchorPkDataContext.x;
        }

        public final MultiAnchorPkDataContext getContext() {
            com.bytedance.live.datacontext.DataContext a = com.bytedance.live.datacontext.DataContexts.a(((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a());
            if (!ZeusTransformUtils.instanceOf(a, MultiAnchorPkDataContext.class)) {
                a = null;
            }
            return (MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast(a, MultiAnchorPkDataContext.class, "com.byted.broadcast.lite");
        }
    }

    public final int a() {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.e.getValue(), Integer.class, "com.byted.broadcast.lite");
        return num != null ? num.intValue() : com.bytedance.android.live.liveinteract.multianchor.pk.j.a();
    }

    public final com.bytedance.ies.sdk.widgets.e<Integer> b() {
        return this.e;
    }

    public final com.bytedance.ies.sdk.widgets.e<Long> c() {
        return this.f;
    }

    public final com.bytedance.ies.sdk.widgets.e<List<BattleScorePair>> d() {
        return this.g;
    }

    public final com.bytedance.ies.sdk.widgets.e<Map<String, Integer>> e() {
        return this.h;
    }

    public final void a(BattleSetting battleSetting) {
        this.k = battleSetting;
    }

    /* renamed from: f, reason: from getter */
    public final BattleSetting getK() {
        return this.k;
    }

    /* compiled from: MultiAnchorPkDataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext$callback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "onOnlineListChanged", "", "list", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends b.a {
        c() {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.b.a, com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
        public void a(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
            List<com.bytedance.android.live.liveinteract.multianchor.g.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            super.a(list2);
            if (list2 != null) {
                MultiAnchorPkDataContext.this.l.clear();
                Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it = list2.iterator();
                while (it.hasNext()) {
                    com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                    Map map = (Map) ZeusTransformUtils.preCheckCast(MultiAnchorPkDataContext.this.l, Map.class, "com.byted.broadcast.lite");
                    User a = eVar.a();
                    kotlin.jvm.internal.l.b(a, "linkUser.user");
                    String id = a.getId();
                    kotlin.jvm.internal.l.b(id, "linkUser.user.id");
                    map.put(id, Integer.valueOf(eVar.c()));
                }
            }
        }
    }

    public final void a(List<? extends BattleScorePair> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "scoreList");
        HashMap hashMap = new HashMap();
        String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            BattleScorePair battleScorePair = (BattleScorePair) ZeusTransformUtils.preCheckCast(it.next(), BattleScorePair.class, "com.byted.broadcast.lite");
            if (battleScorePair.battleRank == 1) {
                str = battleScorePair.userId;
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            BattleScorePair battleScorePair2 = (BattleScorePair) ZeusTransformUtils.preCheckCast(it2.next(), BattleScorePair.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String str2 = battleScorePair2.userId;
                kotlin.jvm.internal.l.b(str2, "scorePair.userId");
                map.put(str2, Integer.valueOf(x));
            } else if (kotlin.jvm.internal.l.a(str, battleScorePair2.userId)) {
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String str3 = battleScorePair2.userId;
                kotlin.jvm.internal.l.b(str3, "scorePair.userId");
                map2.put(str3, Integer.valueOf(v));
            } else {
                Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String str4 = battleScorePair2.userId;
                kotlin.jvm.internal.l.b(str4, "scorePair.userId");
                map3.put(str4, Integer.valueOf(w));
            }
        }
        this.h.setValue(hashMap);
    }

    public final HashMap<String, Integer> h() {
        return this.l;
    }

    private final void a(IMultiAction iMultiAction) {
        IMultiAction iMultiAction2 = (IMultiAction) ZeusTransformUtils.wrapperContextForParams(iMultiAction, IMultiAction.class, "com.byted.broadcast.lite");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.e.getValue(), Integer.class, "com.byted.broadcast.lite");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(this.e.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num2 == null) {
            num2 = Integer.valueOf(com.bytedance.android.live.liveinteract.multianchor.pk.j.a());
        }
        int a2 = com.bytedance.android.live.liveinteract.multianchor.pk.j.a(num2.intValue(), iMultiAction2);
        if (num != null && num.intValue() == a2) {
            return;
        }
        this.e.setValue(Integer.valueOf(a2));
        if (a2 == com.bytedance.android.live.liveinteract.multianchor.pk.j.a()) {
            Disposable disposable = this.i;
            if (disposable != null) {
                disposable.dispose();
            }
            this.i = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        TeamTask teamTask;
        TeamTaskConfig teamTaskConfig;
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter f2;
        List f3;
        CharSequence subSequence;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.message.model.br.class)) {
            this.k = ((com.bytedance.android.livesdk.message.model.br) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.br.class, "com.byted.broadcast.lite")).a;
            com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
            BattleSetting battleSetting = this.k;
            h2.d = battleSetting != null ? battleSetting.battleId : 0L;
            this.l.clear();
            Iterator<String> it = ((com.bytedance.android.livesdk.message.model.br) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.br.class, "com.byted.broadcast.lite")).e.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                Map map = (Map) ZeusTransformUtils.preCheckCast(this.l, Map.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(str, "key");
                BattleUserInfo battleUserInfo = (BattleUserInfo) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.message.model.br) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.br.class, "com.byted.broadcast.lite")).e.get(str), BattleUserInfo.class, "com.byted.broadcast.lite");
                map.put(str, Integer.valueOf(battleUserInfo != null ? battleUserInfo.pkRole : 0));
            }
            this.h.setValue(new HashMap());
            a((IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPKStartAction(this.k), IMultiAction.class, "com.byted.broadcast.lite"));
            this.g.setValue(new ArrayList());
            t();
            com.bytedance.android.live.core.b_.a.e(u, "message start");
            this.n++;
            this.p = false;
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bo.class)) {
            if (!this.o) {
                a(((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).d, ((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).i);
            }
            if (((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).d == 0) {
                Disposable disposable = this.j;
                if (disposable != null) {
                    disposable.dispose();
                }
                if (!this.d) {
                    a(1);
                }
            }
            if (((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).d == bo.a.BattleEndReason_SecKill.ordinal()) {
                Disposable disposable2 = this.i;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                q();
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            if (((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getType() == 202) {
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.e.getValue(), Integer.class, "com.byted.broadcast.lite");
                int b2 = com.bytedance.android.live.liveinteract.multianchor.pk.j.b();
                if (num != null && num.intValue() == b2) {
                    this.g.setValue(((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).r);
                    return;
                }
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ch.class)) {
            if (((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a == 7) {
                IMultiAnchorService a2 = IMultiAnchorService.f.a();
                if (a2 != null && (f2 = a2.f()) != null && (f3 = f2.f()) != null) {
                    User user = (User) ZeusTransformUtils.preCheckCast((Object) null, User.class, "com.byted.broadcast.lite");
                    Iterator it2 = f3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                        User a3 = eVar.a();
                        kotlin.jvm.internal.l.b(a3, "anchorLinkUser.user");
                        if (kotlin.jvm.internal.l.a(a3.getId(), ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).i.mUserId)) {
                            user = eVar.a();
                            break;
                        }
                    }
                    if (user != null && AppLifeCycleMonitor.INSTANCE.isAppBackground()) {
                        com.bytedance.ies.sdk.widgets.e<Integer> eVar2 = this.e;
                        if ((eVar2 != null ? (Integer) ZeusTransformUtils.preCheckCast(eVar2.getValue(), Integer.class, "com.byted.broadcast.lite") : null) != null) {
                            com.bytedance.ies.sdk.widgets.e<Integer> eVar3 = this.e;
                            Integer num2 = eVar3 != null ? (Integer) ZeusTransformUtils.preCheckCast(eVar3.getValue(), Integer.class, "com.byted.broadcast.lite") : null;
                            int a4 = com.bytedance.android.live.liveinteract.multianchor.pk.j.a();
                            if (num2 == null || num2.intValue() != a4) {
                                if (user.getNickName().length() <= 4) {
                                    subSequence = (CharSequence) ZeusTransformUtils.preCheckCast(user.getNickName(), CharSequence.class, "com.byted.broadcast.lite");
                                } else {
                                    subSequence = user.getNickName().subSequence(0, 4);
                                }
                                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_others_leave_link_pk, "string", "ttlive_anchor_link_others_leave_link_pk"), new Object[]{subSequence}));
                            }
                        }
                        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_others_leave_link, "string", "ttlive_anchor_link_others_leave_link"), new Object[]{user.getNickName()}));
                    }
                }
                a((IMultiAction) ZeusTransformUtils.preCheckCast(new MultiPenalFinishAction(), IMultiAction.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (!ZeusTransformUtils.instanceOf(bVar2, bx.class) || (teamTask = ((bx) ZeusTransformUtils.preCheckCast(bVar2, bx.class, "com.byted.broadcast.lite")).a) == null || (teamTaskConfig = teamTask.teamTaskConfig) == null || ((int) teamTaskConfig.taskType) != TeamTask.Type.TypeSummitInstantKill.ordinal()) {
            return;
        }
        this.p = true;
    }

    private final void a(long j2, int i2) {
        this.c.add(((MultiAnchorPkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(MultiAnchorPkApi.class), MultiAnchorPkApi.class, "com.byted.broadcast.lite")).battleFinish(j2, i2).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(i2), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        this.c.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getLinkAnchorList(com.bytedance.android.live.linkpk.c.h().c, 2, 0L, -1L, 7, !this.d, "finish_pk").compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        BattleSetting battleSetting = this.k;
        if (battleSetting != null) {
            int i2 = battleSetting.duration;
            long j2 = battleSetting.startTimeMs;
            if (i2 <= 0 || j2 <= 0) {
                return;
            }
            long a2 = (j2 - br.a()) + (i2 * 1000);
            long j3 = a2 / 1000;
            int i3 = ((int) a2) % 1000;
            if (a2 > 0) {
                this.f.setValue(Long.valueOf(j3 + 1));
            }
            if (a2 > 0) {
                Disposable disposable = this.i;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable subscribe = com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(1 + j3).delay(i3, TimeUnit.MILLISECONDS).map((Function) ZeusTransformUtils.preCheckCast(new l(j3), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite"));
                this.i = subscribe;
                if (subscribe != null) {
                    this.c.add(subscribe);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable subscribe = Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
        this.j = subscribe;
        if (subscribe != null) {
            this.c.add(subscribe);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j2) {
        long j3 = 1000;
        int i2 = (int) (j2 / j3);
        int i3 = (int) (j2 % j3);
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f.setValue(Long.valueOf(i2));
        Disposable subscribe = com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(i2 + 1).delay(i3, TimeUnit.MILLISECONDS).map((Function) ZeusTransformUtils.preCheckCast(new i(i2), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"));
        this.i = subscribe;
        if (subscribe != null) {
            this.c.add(subscribe);
        }
    }

    public final void i() {
        this.o = true;
        a(1, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        if (this.d) {
            a(com.bytedance.android.live.linkpk.c.h().c, i2);
        } else {
            q();
        }
    }

    private final void t() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(k());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", "npk");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_transform", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("from_room_status", "connection");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_connection_success", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    private final void a(int i2, int i3) {
        String str;
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        BattleSetting battleSetting = this.k;
        map.put("pk_id", String.valueOf(battleSetting != null ? battleSetting.battleId : 0L));
        if (i2 == 0) {
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            BattleSetting battleSetting2 = this.k;
            map2.put("pk_time", String.valueOf(battleSetting2 != null ? battleSetting2.duration : 0));
        } else {
            BattleSetting battleSetting3 = this.k;
            if (battleSetting3 != null) {
                long j2 = battleSetting3.startTimeMs;
                if (j2 > 0) {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_time", String.valueOf((System.currentTimeMillis() - j2) / 1000));
                }
            }
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        map3.put("is_cutoff", i2 == 0 ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_transform", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_type", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_anchor_cnt", String.valueOf(this.l.size()));
        if (i2 == 0) {
            str = "time_out";
        } else if (i2 == bo.a.BattleEndReason_SecKill.ordinal()) {
            str = i3 == bo.b.TopKillFinish.ordinal() ? "top_smash" : "seckill";
        } else {
            str = "in_advance";
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("end_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_top_smash", this.p ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("play_mode", "npk");
        Iterator<String> it = this.l.keySet().iterator();
        int i4 = 0;
        boolean z = false;
        while (it.hasNext()) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.l.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), Integer.class, "com.byted.broadcast.lite");
            if (num == null) {
                num = 0;
            }
            if (com.bytedance.android.live.liveinteract.multianchor.g.m.a(num.intValue())) {
                z = true;
            } else {
                i4++;
            }
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_anchor_cnt", String.valueOf(i4));
        Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (z) {
            str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        }
        map4.put("guest_in", str2);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_end", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    /* renamed from: j, reason: from getter */
    public final int getN() {
        return this.n;
    }

    public final Map<String, String> k() {
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        BattleSetting battleSetting = this.k;
        map.put("pk_id", String.valueOf(battleSetting != null ? battleSetting.battleId : 0L));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_anchor_cnt", String.valueOf(this.l.size()));
        Iterator<String> it = this.l.keySet().iterator();
        int i2 = 0;
        boolean z = false;
        while (it.hasNext()) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.l.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), Integer.class, "com.byted.broadcast.lite");
            if (num == null) {
                num = 0;
            }
            if (com.bytedance.android.live.liveinteract.multianchor.g.m.a(num.intValue())) {
                z = true;
            } else {
                i2++;
            }
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_anchor_cnt", String.valueOf(i2));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_in", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        return (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
    }
}
