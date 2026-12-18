package com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSettingInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LinkInRoomPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001*B\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0006\u0010 \u001a\u00020\u0017J\u0012\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(H\u0016J\u0006\u0010)\u001a\u00020\u0017R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkInRoomPresenter;", "Lcom/bytedance/android/livesdk/chatroom/presenter/WidgetPresenter;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkInRoomPresenter$IView;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "mCrossRoomDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "mIsAnchor", "", "getMIsAnchor", "()Z", "mIsAnchor$delegate", "Lkotlin/Lazy;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRoom$delegate", "mTimeOutDisposable", "Lio/reactivex/disposables/Disposable;", "attachView", "", "t", "detachView", "getBattleStats", "channelId", "", "interactFinish", "reqSrc", "", "joinChannel", "onChanged", "kvData", "onJoinInRoomPK", "roomLinkInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "openBattle", "IView", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkInRoomPresenter extends n<a> implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.android.live.linkpk.c f4819a;

    /* renamed from: b, reason: collision with root package name */
    private Disposable f4820b;
    private final kotlin.g e;
    private final kotlin.g f;

    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkInRoomPresenter$IView;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/IWidget;", "ensureLoadInRoomPkWidget", "", "getMInRoomPkListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$InRoomPkListener;", "pkEndInChijiWarmUpTimeOrIsJoin", "", "reloadChijiBanner", "unloadInRoomPkWidget", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void d();

        boolean e();

        void f();

        /* renamed from: g */
        InRoomControlWidget.a getF4797a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RoomLinkInfo roomLinkInfo) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Room c() {
        return (Room) ZeusTransformUtils.preCheckCast(this.e.a(), Room.class, "com.byted.broadcast.lite");
    }

    private final boolean d() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.f.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "roomLinkInfoResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<RoomLinkInfo>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f4822b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f4823c;

        b(long j, long j2) {
            this.f4822b = j;
            this.f4823c = j2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<RoomLinkInfo> dVar) {
            Disposable disposable;
            RoomLinkInfo roomLinkInfo;
            BattleSettingInRoom battleSettingInRoom;
            RoomLinkInfo roomLinkInfo2;
            List list;
            User owner;
            RoomLinkInfo roomLinkInfo3;
            RoomLinkInfo roomLinkInfo4;
            RoomLinkInfo roomLinkInfo5;
            BattleSettingInRoom battleSettingInRoom2;
            RoomLinkInfo roomLinkInfo6;
            BattleSettingInRoom battleSettingInRoom3;
            RoomLinkInfo roomLinkInfo7;
            BattleSettingInRoom battleSettingInRoom4;
            com.bytedance.android.live.liveinteract.api.c_.c.c(SystemClock.uptimeMillis() - this.f4822b);
            LinkInRoomPresenter.this.f4819a.aw = (dVar == null || (roomLinkInfo7 = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite")) == null || (battleSettingInRoom4 = roomLinkInfo7.battleSetting) == null) ? null : battleSettingInRoom4.bannerUrl;
            LinkInRoomPresenter.this.f4819a.f4368c = this.f4823c;
            long j = 0;
            LinkInRoomPresenter.this.f4819a.d = (dVar == null || (roomLinkInfo6 = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite")) == null || (battleSettingInRoom3 = roomLinkInfo6.battleSetting) == null) ? 0L : battleSettingInRoom3.battleId;
            com.bytedance.android.live.linkpk.c cVar = LinkInRoomPresenter.this.f4819a;
            if (dVar != null && (roomLinkInfo5 = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite")) != null && (battleSettingInRoom2 = roomLinkInfo5.battleSetting) != null) {
                j = battleSettingInRoom2.subType;
            }
            cVar.Q = j;
            LinkInRoomPresenter.this.f4819a.q = (dVar == null || (roomLinkInfo4 = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite")) == null) ? 0 : roomLinkInfo4.skinType;
            LinkInRoomPresenter.this.f4819a.r = (dVar == null || (roomLinkInfo3 = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite")) == null) ? null : roomLinkInfo3.battleUserInfoMap;
            User user = (User) ZeusTransformUtils.preCheckCast((Object) null, User.class, "com.byted.broadcast.lite");
            if (dVar != null && (roomLinkInfo2 = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite")) != null && (list = roomLinkInfo2.anchors) != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    User user2 = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
                    l.b(user2, "it");
                    CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(user2.getIdStr(), CharSequence.class, "com.byted.broadcast.lite");
                    Room c2 = LinkInRoomPresenter.this.c();
                    if (!TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast((c2 == null || (owner = c2.getOwner()) == null) ? null : owner.getIdStr(), CharSequence.class, "com.byted.broadcast.lite")) && user == null) {
                        LinkInRoomPresenter.this.f4819a.av = user2;
                        user = user2;
                    }
                }
            }
            if (dVar != null && (roomLinkInfo = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite")) != null && (battleSettingInRoom = roomLinkInfo.battleSetting) != null) {
                battleSettingInRoom.channelId = this.f4823c;
            }
            LinkInRoomPresenter.this.a(dVar != null ? (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite") : null);
            Disposable disposable2 = LinkInRoomPresenter.this.f4820b;
            if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = LinkInRoomPresenter.this.f4820b) != null) {
                disposable.dispose();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.ies.sdk.widgets.a aVar;
            l.d(th, "throwable");
            if (com.bytedance.android.live.linkpk.c.h().X && (aVar = LinkInRoomPresenter.this.c) != null) {
                aVar.a("cmd_chiji_match_status", 0);
            }
            th.printStackTrace();
            com.bytedance.android.live.liveinteract.api.c_.c.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "useless", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.ies.sdk.widgets.a aVar = LinkInRoomPresenter.this.c;
            if (aVar != null) {
                aVar.a("cmd_inroompk_state_change", new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b(2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            l.d(th, "throwable");
            LinkInRoomPresenter.this.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<w>> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<w> dVar) {
            com.bytedance.ies.sdk.widgets.a aVar = LinkInRoomPresenter.this.c;
            if (aVar != null) {
                aVar.a("cmd_inroompk_state_change", new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b(0));
            }
            LinkInRoomPresenter.a(LinkInRoomPresenter.this, ((y) ZeusTransformUtils.preCheckCast(Observable.timer(20L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(LinkInRoomPresenter.this.q(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c.f.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    LinkInRoomPresenter.this.a(LinkInRoomPresenter.this.f4819a.f4368c, "inroom_join_channel_timeout");
                    com.bytedance.ies.sdk.widgets.a aVar2 = LinkInRoomPresenter.this.c;
                    if (aVar2 != null) {
                        aVar2.a("cmd_chiji_match_status", 0);
                    }
                    LinkInRoomPresenter.this.f4819a.g();
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c.f.2
                public final void a(Throwable th) {
                }

                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.ies.sdk.widgets.a aVar;
            l.d(th, "throwable");
            if (com.bytedance.android.live.linkpk.c.h().X && (aVar = LinkInRoomPresenter.this.c) != null) {
                aVar.a("cmd_chiji_match_status", 0);
            }
            LinkInRoomPresenter.this.a(th);
        }
    }

    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h extends m implements Function0<Boolean> {
        h() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            DataCenterCommonFields a2;
            com.bytedance.ies.sdk.widgets.a aVar = LinkInRoomPresenter.this.c;
            if (aVar == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar)) == null) {
                return false;
            }
            return a2.getIsAnchor();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f4834b;

        j(long j) {
            this.f4834b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.live.liveinteract.api.c_.c.a(SystemClock.uptimeMillis() - this.f4834b);
            LinkInRoomPresenter.this.f4819a.a("cmd_log_link", "OPEN_BATTLE_SUCCEED");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k<T> implements Consumer<Throwable> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.ies.sdk.widgets.a aVar;
            l.d(th, "throwable");
            if (com.bytedance.android.live.linkpk.c.h().X && (aVar = LinkInRoomPresenter.this.c) != null) {
                aVar.a("cmd_chiji_match_status", 0);
            }
            LinkInRoomPresenter.this.a(th);
            com.bytedance.android.live.liveinteract.api.c_.c.a(th);
        }
    }

    public LinkInRoomPresenter() {
        com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
        l.b(h2, "LinkCrossRoomDataHolder.inst()");
        this.f4819a = h2;
        this.e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new i(), Function0.class, "com.byted.broadcast.lite"));
        this.f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new h(), Function0.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void a(LinkInRoomPresenter linkInRoomPresenter, Disposable disposable) {
        linkInRoomPresenter.f4820b = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LinkInRoomPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i extends m implements Function0<Room> {
        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Room invoke() {
            com.bytedance.ies.sdk.widgets.a aVar = LinkInRoomPresenter.this.c;
            if (aVar != null) {
                return (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
            }
            return null;
        }
    }

    public void a(a aVar) {
        super.a((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.preCheckCast((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.b("cmd_inroompk_state_change", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        this.d.a(MessageType.LINK_MIC.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        User owner;
        String str;
        User owner2;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "message");
        if (ZeusTransformUtils.instanceOf(bVar2, br.class)) {
            this.f4819a.d = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.battleId;
            this.f4819a.m = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.startTimeMs;
            this.f4819a.j = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.duration;
            this.f4819a.l = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.theme;
            this.f4819a.f4368c = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.channelId;
            if (((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.matchType == 2) {
                this.f4819a.aw = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a.bannerUrl;
                this.f4819a.N = 2;
                a(this.f4819a.f4368c);
                this.f4819a.U = System.currentTimeMillis();
                if (d()) {
                    com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
                    Room c2 = c();
                    if (c2 != null && c2.getId() == this.f4819a.f4368c) {
                        Room c3 = c();
                        if (c3 == null || (owner2 = c3.getOwner()) == null || (str = owner2.getId()) == null) {
                            str = "";
                        }
                        com.bytedance.android.livesdk.log.model.i c4 = iVar.c(str);
                        l.b(c4, "linkInfoLog.setInviterId…                   ?: \"\")");
                        c4.d(this.f4819a.e);
                    } else {
                        com.bytedance.android.livesdk.log.model.i c5 = iVar.c(this.f4819a.e);
                        l.b(c5, "linkInfoLog.setInviterId…omDataHolder.guestUserId)");
                        Room c6 = c();
                        c5.d((c6 == null || (owner = c6.getOwner()) == null) ? null : owner.getId());
                    }
                    iVar.a(Boolean.valueOf(this.f4819a.V));
                    this.f4819a.U = System.currentTimeMillis();
                    com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
                    com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
                    l.b(h2, "LinkCrossRoomDataHolder.inst()");
                    a2.a("connection_success", new Object[]{iVar, h2.l(), Room.class});
                    return;
                }
                com.bytedance.android.livesdk.log.h.a().a("pk_transform", new Object[]{new s().b("live_function").a("live_detail"), this.f4819a.l(), Room.class});
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class) && ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getType() == 106 && !this.f4819a.i && this.f4819a.f4368c == ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).g && d() && this.f4819a.N == 2) {
            a();
        }
    }

    public final void a() {
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).openBattle(this.f4819a.f4368c, this.f4819a.j, this.f4819a.N, this.f4819a.l).as((ObservableConverter) ZeusTransformUtils.preCheckCast(r(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new j(SystemClock.uptimeMillis()), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void a(long j2) {
        String str;
        User owner;
        long uptimeMillis = SystemClock.uptimeMillis();
        LinkPKApi linkPKApi = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
        Room c2 = c();
        if (c2 == null || (owner = c2.getOwner()) == null || (str = owner.getId()) == null) {
            str = "";
        }
        Room c3 = c();
        ((y) ZeusTransformUtils.preCheckCast(linkPKApi.battleStats(str, c3 != null ? c3.getId() : 0L).as((ObservableConverter) ZeusTransformUtils.preCheckCast(r(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(uptimeMillis, j2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void l_() {
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).joinChannelV3(this.f4819a.f4368c).as((ObservableConverter) ZeusTransformUtils.preCheckCast(r(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j2, String str) {
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        l.b(aVar, "mDataCenter");
        Object e2 = aVar.e("data_link_state");
        if (e2 == null) {
            e2 = 0;
        }
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).finishV3(j2, com.bytedance.android.live.liveinteract.api.l.b(((Number) ZeusTransformUtils.preCheckCast(e2, Number.class, "com.byted.broadcast.lite")).intValue(), 2) ? 1 : 0, str).as((ObservableConverter) ZeusTransformUtils.preCheckCast(r(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        InRoomControlWidget.a f4797a;
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 != null && a2.hashCode() == 204814877 && a2.equals("cmd_inroompk_state_change") && ZeusTransformUtils.instanceOf(dVar.b(), com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.class)) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b bVar = (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.class, "com.byted.broadcast.lite");
            Integer valueOf = bVar != null ? Integer.valueOf(bVar.f4907a) : null;
            if (valueOf != null && valueOf.intValue() == 0) {
                InRoomControlWidget.a f4797a2 = ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getF4797a();
                if (f4797a2 != null) {
                    f4797a2.e(16);
                    return;
                }
                return;
            }
            if (valueOf != null && valueOf.intValue() == 1) {
                if (d()) {
                    l_();
                    return;
                }
                return;
            }
            if (valueOf != null && valueOf.intValue() == 2) {
                InRoomControlWidget.a f4797a3 = ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getF4797a();
                if (f4797a3 != null) {
                    f4797a3.e(0);
                    return;
                }
                return;
            }
            if (valueOf != null && valueOf.intValue() == 3) {
                if (((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).e()) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).f();
                } else {
                    if (com.bytedance.android.live.linkpk.c.h().X || getViewInterface() == null || (f4797a = ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getF4797a()) == null || f4797a.k() != 0) {
                        return;
                    }
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d();
                }
            }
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
