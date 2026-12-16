package com.bytedance.android.livesdk.game.interactgame;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.broadcast.api.game.interactgame.j;
import com.bytedance.android.live.broadcast.api.game.interactgame.m;
import com.bytedance.android.live.broadcast.api.game.interactgame.p;
import com.bytedance.android.live.broadcast.api.game.interactgame.q;
import com.bytedance.android.live.broadcast.api.game.interactgame.r;
import com.bytedance.android.live.broadcast.api.model.i;
import com.bytedance.android.live.broadcast.api.model.k;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.helper.GameIntroductionAndCountDownHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: InteractTwoPlayerGameStartupWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001%B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001f\u0010\u001a\u001a\u00020\b2\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\b2\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001eJ\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020!H\u0002J \u0010\"\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010$\u001a\u00020\bH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/game/interactgame/InteractTwoPlayerGameStartupWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "gameIntroductionAndCountDownHelper", "Lcom/bytedance/android/livesdk/chatroom/helper/GameIntroductionAndCountDownHelper;", "doInviteGameStartup", "", "game", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "inviteInfo", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteInfo;", "isMeSend", "", "doSendGameInvite", "from", "", "doStartupGame", "generateGameInviteData", "Lcom/bytedance/android/live/broadcast/api/model/GameInviteData;", "onChanged", "t", "onGameBeInviteIAccepted", "state", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameBeInviteAcceptState;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onSendGameInviteAccepted", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteAcceptState;", "onTwoPlayerGameInvite", "needIntro", "onUnload", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractTwoPlayerGameStartupWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a a = new a(null);
    private GameIntroductionAndCountDownHelper b;

    public void a(Object[] objArr) {
    }

    /* compiled from: InteractTwoPlayerGameStartupWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteState;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<j> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((j) ZeusTransformUtils.preCheckCast(obj, j.class, "com.byted.broadcast.lite"));
        }

        public final void a(j jVar) {
            j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(jVar2, com.bytedance.android.live.broadcast.api.game.interactgame.e.class)) {
                InteractTwoPlayerGameStartupWidget.this.a((com.bytedance.android.live.broadcast.api.game.interactgame.e) ZeusTransformUtils.preCheckCast(jVar2, com.bytedance.android.live.broadcast.api.game.interactgame.e.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: InteractTwoPlayerGameStartupWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameBeInviteState;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.broadcast.api.game.interactgame.c> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.broadcast.api.game.interactgame.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.broadcast.api.game.interactgame.c.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.broadcast.api.game.interactgame.c cVar) {
            com.bytedance.android.live.broadcast.api.game.interactgame.c cVar2 = (com.bytedance.android.live.broadcast.api.game.interactgame.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.live.broadcast.api.game.interactgame.c.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(cVar2, com.bytedance.android.live.broadcast.api.game.interactgame.a.class)) {
                InteractTwoPlayerGameStartupWidget.this.a((com.bytedance.android.live.broadcast.api.game.interactgame.a) ZeusTransformUtils.preCheckCast(cVar2, com.bytedance.android.live.broadcast.api.game.interactgame.a.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: InteractTwoPlayerGameStartupWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/game/interactgame/InteractTwoPlayerGameStartupWidget$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public void b(Object[] objArr) {
        ((y) ZeusTransformUtils.preCheckCast(((q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(q.class), q.class, "com.byted.broadcast.lite")).gameInviteStateChange().as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        ((y) ZeusTransformUtils.preCheckCast(((q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(q.class), q.class, "com.byted.broadcast.lite")).gameBeInviteStateChange().as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("cmd_interact_two_player_game_startup_invite_show_intro", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("cmd_interact_two_player_game_startup_invite_no_intro", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        this.dataCenter.c("cmd_interact_two_player_game_startup_invite_show_intro", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.c("cmd_interact_two_player_game_startup_invite_no_intro", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        GameIntroductionAndCountDownHelper gameIntroductionAndCountDownHelper = this.b;
        if (gameIntroductionAndCountDownHelper != null) {
            gameIntroductionAndCountDownHelper.b();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        k kVar;
        k kVar2;
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 == null) {
            return;
        }
        int hashCode = a2.hashCode();
        if (hashCode != -1642796196) {
            if (hashCode == 1821136920 && a2.equals("cmd_interact_two_player_game_startup_invite_show_intro") && (kVar2 = (k) ZeusTransformUtils.preCheckCast(dVar.b(), k.class, "com.byted.broadcast.lite")) != null) {
                a(kVar2, true, "interaction");
                return;
            }
            return;
        }
        if (!a2.equals("cmd_interact_two_player_game_startup_invite_no_intro") || (kVar = (k) ZeusTransformUtils.preCheckCast(dVar.b(), k.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        a(kVar, false, "over");
    }

    private final void a(k kVar, boolean z, String str) {
        if (r.a.a(kVar)) {
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getPkState() == 1) {
                if (z) {
                    Context context = this.context;
                    l.b(context, "context");
                    com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                    l.b(aVar, "dataCenter");
                    GameIntroductionAndCountDownHelper gameIntroductionAndCountDownHelper = new GameIntroductionAndCountDownHelper(context, kVar, aVar, null, null, null, (Runnable) ZeusTransformUtils.preCheckCast(new f(kVar, str), Runnable.class, "com.byted.broadcast.lite"), 2);
                    this.b = gameIntroductionAndCountDownHelper;
                    gameIntroductionAndCountDownHelper.a();
                    return;
                }
                a(kVar, str);
                return;
            }
        }
        if (!r.a.a(kVar)) {
            au.a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_game_invite_send_error_no_two_player_tips, "string", "ttlive_game_invite_send_error_no_two_player_tips")));
            ((p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(p.class), p.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, kVar, "111");
            return;
        }
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        if (((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getPkState() != 1) {
            au.a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_game_invite_send_error_pk_end_tips, "string", "ttlive_game_invite_send_error_pk_end_tips")));
            ((p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(p.class), p.class, "com.byted.broadcast.lite")).logSendGameInviteError(1, kVar, str, "301");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractTwoPlayerGameStartupWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements Runnable {
        final /* synthetic */ k b;
        final /* synthetic */ String c;

        f(k kVar, String str) {
            this.b = kVar;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (r.a.b(this.b)) {
                InteractTwoPlayerGameStartupWidget.this.a(this.b, this.c);
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_effect_loading_resource, "string", "ttlive_game_effect_loading_resource"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(k kVar, String str) {
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        h pkRival = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getPkRival();
        if (pkRival != null) {
            long liveRoomId = pkRival.getLiveRoomId();
            String id = pkRival.getId();
            i a3 = kVar.a();
            long d2 = a3 != null ? a3.d() : 0L;
            if (liveRoomId <= 0 || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(id, CharSequence.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.live.core.b.a.e("InteractTwoPlayerGameStartupWidget", "发送游戏邀请时，从PK获取到的PK方信息错误，roomId=" + liveRoomId + ", uid=" + id);
                Context context = this.context;
                au.a(context != null ? context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_game_invite_send_error_pk_rival_info_wrong_tips, "string", "ttlive_game_invite_send_error_pk_rival_info_wrong_tips")) : null);
                ((p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(p.class), p.class, "com.byted.broadcast.lite")).logSendGameInviteError(1, kVar, str, "302");
                return;
            }
            q qVar = (q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(q.class), q.class, "com.byted.broadcast.lite");
            l.b(id, "beInviteAnchorId");
            qVar.inviteGame(4, liveRoomId, id, d2, str);
            return;
        }
        com.bytedance.android.live.core.b.a.e("InteractTwoPlayerGameStartupWidget", "发送游戏邀请时，从PK获取到的PK方信息为null");
        Context context2 = this.context;
        au.a(context2 != null ? context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_game_invite_send_error_pk_end_tips, "string", "ttlive_game_invite_send_error_pk_end_tips")) : null);
        ((p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(p.class), p.class, "com.byted.broadcast.lite")).logSendGameInviteError(1, kVar, str, "301");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.broadcast.api.game.interactgame.e eVar) {
        r rVar = r.a;
        long b2 = eVar.a().b();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        k a2 = rVar.a(b2, aVar);
        if (a2 != null) {
            a(a2, eVar.a(), true);
            return;
        }
        com.bytedance.android.live.core.b.a.e("InteractTwoPlayerGameStartupWidget", "对方接受邀请后，自己这边找不到游戏信息。gameId=" + eVar.a().b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.broadcast.api.game.interactgame.a aVar) {
        r rVar = r.a;
        long b2 = aVar.a().b();
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        l.b(aVar2, "dataCenter");
        k a2 = rVar.a(b2, aVar2);
        if (a2 != null) {
            a(a2, aVar.a(), false);
            return;
        }
        com.bytedance.android.live.core.b.a.e("InteractTwoPlayerGameStartupWidget", "接受对方的邀请后，找不到游戏信息。gameId=" + aVar.a().b());
    }

    private final void a(k kVar, com.bytedance.android.live.broadcast.api.game.interactgame.g gVar, boolean z) {
        Context context = this.context;
        l.b(context, "context");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        GameIntroductionAndCountDownHelper gameIntroductionAndCountDownHelper = new GameIntroductionAndCountDownHelper(context, kVar, aVar, null, (Runnable) ZeusTransformUtils.preCheckCast(new b(kVar), Runnable.class, "com.byted.broadcast.lite"), null, (Runnable) ZeusTransformUtils.preCheckCast(new c(kVar, gVar, z), Runnable.class, "com.byted.broadcast.lite"), 3);
        this.b = gameIntroductionAndCountDownHelper;
        gameIntroductionAndCountDownHelper.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractTwoPlayerGameStartupWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        final /* synthetic */ k a;

        b(k kVar) {
            this.a = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i a;
            String m;
            i a2 = this.a.a();
            if (a2 == null || !a2.l() || (a = this.a.a()) == null || (m = a.m()) == null || !(!n.a((CharSequence) ZeusTransformUtils.preCheckCast(m, CharSequence.class, "com.byted.broadcast.lite")))) {
                return;
            }
            ((q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(q.class), q.class, "com.byted.broadcast.lite")).sendSeiData(m.a.a(m), 1, false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractTwoPlayerGameStartupWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ k b;
        final /* synthetic */ com.bytedance.android.live.broadcast.api.game.interactgame.g c;
        final /* synthetic */ boolean d;

        c(k kVar, com.bytedance.android.live.broadcast.api.game.interactgame.g gVar, boolean z) {
            this.b = kVar;
            this.c = gVar;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InteractTwoPlayerGameStartupWidget.this.b(this.b, this.c, this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(k kVar, com.bytedance.android.live.broadcast.api.game.interactgame.g gVar, boolean z) {
        int b2 = kVar.b();
        if (b2 == com.bytedance.android.live.broadcast.api.model.j.h.a()) {
            this.dataCenter.a("cmd_broadcast_game_click", new com.bytedance.android.live.broadcast.api.model.h(kVar, a(gVar, z)));
            this.dataCenter.a("data_is_playing_network_game", true);
        } else if (b2 == com.bytedance.android.live.broadcast.api.model.j.j.a()) {
            this.dataCenter.a("cmd_wmini_game_item_start_up_immediately", kVar);
        }
    }

    private final com.bytedance.android.live.broadcast.api.model.d a(com.bytedance.android.live.broadcast.api.game.interactgame.g gVar, boolean z) {
        com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
        l.b(g, "TTLiveSDKContext.getHostService().user()");
        h a2 = g.a();
        l.b(a2, "TTLiveSDKContext.getHost…vice().user().currentUser");
        String id = a2.getId();
        if (z) {
            l.b(id, "myUid");
            return new com.bytedance.android.live.broadcast.api.model.d(true, id, gVar.a(), gVar);
        }
        String a3 = gVar.a();
        l.b(id, "myUid");
        return new com.bytedance.android.live.broadcast.api.model.d(false, a3, id, gVar);
    }
}
