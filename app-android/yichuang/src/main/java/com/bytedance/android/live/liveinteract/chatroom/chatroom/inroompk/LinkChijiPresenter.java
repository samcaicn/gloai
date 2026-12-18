package com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk;

import android.net.Uri;
import android.os.CountDownTimer;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiWidget;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.i.a.a.a;
import com.bytedance.android.livesdk.message.model.t;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LinkChijiPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001<B\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010#\u001a\u00020\u0010H\u0002J\b\u0010$\u001a\u00020\u0010H\u0002J&\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\rJ\b\u0010*\u001a\u00020!H\u0016J\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u0010J\u000e\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020/J\u0012\u00100\u001a\u00020!2\b\u00101\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u00102\u001a\u00020!2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020!2\u0006\u00106\u001a\u00020\u0012H\u0002J\u0006\u00107\u001a\u00020!J\u0010\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020\u0010H\u0002J\u0010\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020\u000bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiPresenter;", "Lcom/bytedance/android/livesdk/chatroom/presenter/WidgetPresenter;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiPresenter$IView;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "ONE_MINUTE", "", "TEN_MINUTE", "TIME_GAP", "", "TYPE_JOINPK_STRING", "", "TYPE_STARTMATCH_STRING", "isUpdateJoinChijiCountTime", "", "mChijiNoticeMessage", "Lcom/bytedance/android/livesdk/message/model/ChijiNoticeMessage;", "mCountDownTimer", "Landroid/os/CountDownTimer;", "mCrossRoomDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "kotlin.jvm.PlatformType", "mIsJoinChiJi", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRoom$delegate", "Lkotlin/Lazy;", "mWarmUpLeftTime", "attachView", "", "t", "canStartChijiAgain", "canStartChijiPKMatch", "chijiMatchReply", "channelId", "roomId", "replyStatus", "invitedUserId", "detachView", "inRoomPkEndInJoinChiji", "inRoomPkEndInWarmUpTime", "matchSuccessInvite", "autoMatchModel", "Lcom/bytedance/android/live/liveinteract/api/data/LinkAutoMatchModel;", "onChanged", "kvData", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onShowChijiBanner", "chijiNoticeMessage", "reloadChijiBanner", "startChijiPKMatch", "isReloadBanner", "updateJoinChijiCountTime", "restTime", "IView", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkChijiPresenter extends n<a> implements Observer<com.bytedance.ies.sdk.widgets.d>, g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f4809a;

    /* renamed from: b, reason: collision with root package name */
    private t f4810b;
    private CountDownTimer e;
    private long f;
    private int m;
    private final long g = 600000;
    private final long h = 60000;
    private final com.bytedance.android.live.linkpk.c i = com.bytedance.android.live.linkpk.c.h();
    private final String j = "joinPk";
    private final String k = "startMatch";
    private final int l = 800;
    private final kotlin.g n = h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));

    /* compiled from: LinkChijiPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiPresenter$IView;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/IWidget;", "ensureLoadInRoomPkWidget", "", "getInRoomPkListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$InRoomPkListener;", "startChijiPKMatch", "reloadBanner", "", "chijiPkMatchListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiWidget$ChijiPkMatchListener;", "unloadInRoomPkWidget", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void a();

        void a(boolean z, LinkChijiWidget.a aVar);

        /* renamed from: b */
        InRoomControlWidget.a getF4804b();
    }

    private final Room d() {
        return (Room) ZeusTransformUtils.preCheckCast(this.n.a(), Room.class, "com.byted.broadcast.lite");
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        l.d((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), "message");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkChijiPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<o>> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f4812a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<o> dVar) {
            l.d(dVar, "response");
            com.bytedance.android.live.linkpk.c.h().n = ((o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")).b;
            com.bytedance.android.live.linkpk.c.h().f4368c = ((o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")).a;
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("event_name", "INVITE_BATTLE_SUCCEED");
            map.put("vendor", Integer.valueOf(((o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")).b));
            map.put("channel_id", Long.valueOf(((o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")).a));
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", map);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkChijiPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<Throwable> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ LinkAutoMatchModel f4814b;

        d(LinkAutoMatchModel linkAutoMatchModel) {
            this.f4814b = linkAutoMatchModel;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.ies.sdk.widgets.a aVar;
            if (com.bytedance.android.live.linkpk.c.h().X && (aVar = LinkChijiPresenter.this.c) != null) {
                aVar.a("cmd_chiji_match_status", 0);
            }
            com.bytedance.android.live.linkpk.c.h().g();
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("event_name", "INVITE_BATTLE_FAILED");
            Room rivalRoom = this.f4814b.getRivalRoom();
            l.b(rivalRoom, "autoMatchModel.rivalRoom");
            map.put("target_room_id", Long.valueOf(rivalRoom.getId()));
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", map);
        }
    }

    public /* synthetic */ void a(j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LinkChijiPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<Room> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Room invoke() {
            com.bytedance.ies.sdk.widgets.a aVar = LinkChijiPresenter.this.c;
            if (aVar != null) {
                return (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
            }
            return null;
        }
    }

    public void a(a aVar) {
        com.bytedance.ies.sdk.widgets.a b2;
        com.bytedance.ies.sdk.widgets.a a2;
        com.bytedance.ies.sdk.widgets.a a3;
        super.a((j) ZeusTransformUtils.preCheckCast((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar2 = this.c;
        if (aVar2 != null && (b2 = aVar2.b("cmd_inroompk_state_change", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) != null && (a2 = b2.a("cmd_audience_turn_on_link", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) != null && (a3 = a2.a("data_pk_chiji_stage", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) != null) {
            a3.a("cmd_chiji_pkaction", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        this.d.a(MessageType.CHIJI_NOTICE_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        this.d.a(MessageType.BEGINNER_GUIDE_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        this.d.a(MessageType.LINK_MIC.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 != null && a2.hashCode() == 1344668018 && a2.equals("cmd_chiji_pkaction") && ZeusTransformUtils.instanceOf(dVar.b(), a.a.class)) {
            a.a aVar = (a.a) ZeusTransformUtils.preCheckCast(dVar.b(), a.a.class, "com.byted.broadcast.lite");
            if (kotlin.e.n.a(aVar != null ? aVar.a : null, this.j, false, 2, (Object) null)) {
                if ((aVar != null ? aVar.b : null) != null) {
                    this.m = aVar.b.a;
                    a(aVar.b.b);
                    return;
                }
                return;
            }
            if (kotlin.e.n.a(aVar != null ? aVar.a : null, this.k, false, 2, (Object) null) && e()) {
                a(false);
            }
        }
    }

    private final boolean e() {
        InRoomControlWidget.a f4804b = ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getF4804b();
        Integer valueOf = f4804b != null ? Integer.valueOf(f4804b.k()) : null;
        if (valueOf == null) {
            valueOf = 0;
        }
        return (com.bytedance.android.live.liveinteract.api.l.b(valueOf.intValue(), 4) || com.bytedance.android.live.liveinteract.api.l.b(valueOf.intValue(), 2) || com.bytedance.android.live.liveinteract.api.l.b(valueOf.intValue(), 8)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f() {
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        Integer num = aVar != null ? (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_pk_chiji_stage", 0), Integer.class, "com.byted.broadcast.lite") : null;
        if (e()) {
            return num == null || num.intValue() != 3;
        }
        return false;
    }

    public final boolean a() {
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        Integer num = aVar != null ? (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_pk_chiji_stage", 0), Integer.class, "com.byted.broadcast.lite") : null;
        return num != null && num.intValue() == 3 && this.f == 0 && this.m == 1;
    }

    public final boolean k_() {
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        Integer num = aVar != null ? (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_pk_chiji_stage", 0), Integer.class, "com.byted.broadcast.lite") : null;
        return num != null && num.intValue() == 3 && this.f > 0 && this.f4810b != null;
    }

    private final void a(int i) {
        CountDownTimer countDownTimer = this.e;
        if (countDownTimer != null) {
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.e = (CountDownTimer) ZeusTransformUtils.preCheckCast((Object) null, CountDownTimer.class, "com.byted.broadcast.lite");
        }
        this.f4809a = true;
        CountDownTimer countDownTimer2 = (CountDownTimer) ZeusTransformUtils.preCheckCast(new f(i, (i * 1000) - this.l, 1000L), CountDownTimer.class, "com.byted.broadcast.lite");
        this.e = countDownTimer2;
        if (countDownTimer2 != null) {
            countDownTimer2.start();
        }
    }

    /* compiled from: LinkChijiPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiPresenter$updateJoinChijiCountTime$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f extends CountDownTimer {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4817b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i, long j, long j2) {
            super(j, j2);
            this.f4817b = i;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            LinkChijiPresenter.this.f = millisUntilFinished;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LinkChijiPresenter.this.f = 0L;
            if (LinkChijiPresenter.this.m == 1 && LinkChijiPresenter.this.f()) {
                LinkChijiPresenter.this.a(true);
                LinkChijiPresenter.this.m = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        com.bytedance.android.live.linkpk.c.h().N = 2;
        com.bytedance.android.live.linkpk.c.h().Q = 1L;
        com.bytedance.android.live.linkpk.c.h().j = 300;
        com.bytedance.android.live.linkpk.c.h().X = true;
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(z, (LinkChijiWidget.a) ZeusTransformUtils.preCheckCast(new e(), LinkChijiWidget.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LinkChijiPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiPresenter$startChijiPKMatch$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiWidget$ChijiPkMatchListener;", "onFailed", "", "onSucceess", "autoMatchModel", "Lcom/bytedance/android/live/liveinteract/api/data/LinkAutoMatchModel;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements LinkChijiWidget.a {
        e() {
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiWidget.a
        public void a(LinkAutoMatchModel linkAutoMatchModel) {
            l.d(linkAutoMatchModel, "autoMatchModel");
            LinkChijiPresenter.this.a(linkAutoMatchModel);
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiWidget.a
        public void a() {
            com.bytedance.android.live.linkpk.c.h().X = false;
        }
    }

    public final void a(LinkAutoMatchModel linkAutoMatchModel) {
        com.bytedance.ies.sdk.widgets.a aVar;
        l.d(linkAutoMatchModel, "autoMatchModel");
        if (linkAutoMatchModel.getRivalRoom() != null) {
            Room rivalRoom = linkAutoMatchModel.getRivalRoom();
            l.b(rivalRoom, "autoMatchModel.rivalRoom");
            if (rivalRoom.getOwner() != null && d() != null) {
                this.i.j = 300;
                this.i.l = "礼物PK";
                com.bytedance.android.live.linkpk.c cVar = this.i;
                Room rivalRoom2 = linkAutoMatchModel.getRivalRoom();
                l.b(rivalRoom2, "autoMatchModel.rivalRoom");
                User owner = rivalRoom2.getOwner();
                l.b(owner, "autoMatchModel.rivalRoom.owner");
                cVar.e = owner.getId();
                LinkApi linkApi = (LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite");
                Room rivalRoom3 = linkAutoMatchModel.getRivalRoom();
                l.b(rivalRoom3, "autoMatchModel.rivalRoom");
                long id = rivalRoom3.getId();
                Room d2 = d();
                long id2 = d2 != null ? d2.getId() : 0L;
                int i = com.bytedance.android.live.linkpk.c.h().N;
                Room rivalRoom4 = linkAutoMatchModel.getRivalRoom();
                l.b(rivalRoom4, "autoMatchModel.rivalRoom");
                User owner2 = rivalRoom4.getOwner();
                l.b(owner2, "autoMatchModel.rivalRoom.owner");
                ((y) ZeusTransformUtils.preCheckCast(linkApi.inviteWithBattleOn(4, 4, id, id2, "礼物PK", 15, i, 0, 1, owner2.getId()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(r(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(c.f4812a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(linkAutoMatchModel), Consumer.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        if (!com.bytedance.android.live.linkpk.c.h().X || (aVar = this.c) == null) {
            return;
        }
        aVar.a("cmd_chiji_match_status", 0);
    }

    public final void c() {
        long j = this.f;
        if (j > 0 && this.f4810b != null) {
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            t tVar = this.f4810b;
            h.aw = tVar != null ? tVar.b : null;
            t tVar2 = this.f4810b;
            if (tVar2 != null && tVar2.a == 1) {
                try {
                    com.bytedance.android.live.linkpk.c.h().aw = Uri.parse(com.bytedance.android.live.linkpk.c.h().aw).buildUpon().appendQueryParameter("is_join", String.valueOf(this.m)).toString();
                } catch (Exception unused) {
                }
                com.bytedance.ies.sdk.widgets.a aVar = this.c;
                if (aVar != null) {
                    aVar.a("data_pk_chiji_stage", 1);
                }
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
                return;
            }
            t tVar3 = this.f4810b;
            if (tVar3 == null || tVar3.a != 2) {
                return;
            }
            com.bytedance.ies.sdk.widgets.a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.a("data_pk_chiji_stage", 2);
            }
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
            return;
        }
        if (j == 0 && this.m == 1 && f()) {
            a(true);
            this.m = 0;
        }
    }

    public void detachView() {
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        super.detachView();
    }
}
