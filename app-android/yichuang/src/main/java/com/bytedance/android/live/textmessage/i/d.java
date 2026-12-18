package com.bytedance.android.live.textmessage.i;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.w;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.textmessage.api.IModelLifeCircle;
import com.bytedance.android.live.textmessage.foldstrategy.b;
import com.bytedance.android.live.textmessage.intercept.BaseMessageShowInterceptor;
import com.bytedance.android.live.textmessage.intercept.CNYMessageShowInterceptor;
import com.bytedance.android.live.textmessage.intercept.ControlMessageShowInterceptor;
import com.bytedance.android.live.textmessage.intercept.DouyinMessageShowInterceptor;
import com.bytedance.android.live.textmessage.intercept.IMessageShowInterceptor;
import com.bytedance.android.live.textmessage.intercept.MessageShowSettingInterceptor;
import com.bytedance.android.live.textmessage.intercept.RoomIntroShowInterceptor;
import com.bytedance.android.live.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.live.textmessage.model.z;
import com.bytedance.android.live.textmessage.util.FloatMessageBufferQueue;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.model.af;
import com.bytedance.android.livesdk.chatroom.textmessage.AutoStatisticsMessageTypeHelper;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.bg;
import com.bytedance.android.livesdk.message.model.bk;
import com.bytedance.android.livesdk.message.model.cm;
import com.bytedance.android.livesdk.message.model.dn;
import com.bytedance.android.livesdk.message.model.du;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.ConfigExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.util.TextScrollConfigUtils;
import com.bytedance.common.utility.Lists;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* compiled from: TextMessagePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends b<com.bytedance.android.live.textmessage.widget.a> implements com.bytedance.android.a_.a, IModelLifeCircle, com.ss.android.ugc.a.a.a.a, com.ss.ugc.live.b.a.c_.e, g {
    private static final int B = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.HOT_LIVE_MESSAGE_SIZE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    private AutoStatisticsMessageTypeHelper A;
    private boolean C;
    private boolean D;
    private i E;
    private boolean F;
    private HashSet<String> G;
    private boolean H;
    private Subject<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> I;
    private boolean J;
    private boolean K;
    private WeakHandler L;
    private Runnable M;
    private Runnable N;
    private boolean a;
    private int b;
    private int e;
    private int f;
    private int g;
    private long h;
    private Room i;
    private boolean j;
    private boolean k;
    private final com.bytedance.android.live.textmessage.util.c<com.bytedance.android.livesdk.chatroom.textmessage.b> l;
    private final Queue<com.bytedance.android.livesdk.chatroom.textmessage.b> m;
    private final List<com.bytedance.android.livesdk.chatroom.textmessage.b> n;
    private final FloatMessageBufferQueue o;
    private List<ImageModel> p;
    private boolean q;
    private final List<IMessageShowInterceptor> r;
    private com.bytedance.android.live.textmessage.foldstrategy.b s;
    private boolean t;
    private com.bytedance.android.live.textmessage.g.a u;
    private MessageSceneType v;
    private Set<com.bytedance.android.livesdk.chatroom.textmessage.b> w;
    private int x;
    private boolean y;
    private boolean z;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(j jVar) {
        a((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite"));
    }

    public void a(boolean z) {
        this.F = z;
    }

    public void a(com.bytedance.android.live.textmessage.widget.a aVar) {
        com.bytedance.android.live.textmessage.widget.a aVar2 = (com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite");
        super.a((d) aVar2);
        this.u = new com.bytedance.android.live.textmessage.g.a(aVar2, this.j, this.i);
        a(this.c);
    }

    @Override // com.bytedance.android.live.textmessage.i.b
    public boolean c() {
        return this.j;
    }

    private void g() {
        this.r.add(new BaseMessageShowInterceptor(this.i));
        this.r.add(new MessageShowSettingInterceptor());
        if (!this.j) {
            this.r.add(new DouyinMessageShowInterceptor(this.i.giftMessageStyle == 3, this.i.fansMessageStyle == 3, this.i.shareMessageStyle == 3, this.i.followMessageStyle == 3));
            this.r.add(new RoomIntroShowInterceptor());
        }
        if (this.i.isKoiRoom() || this.i.isStar()) {
            this.r.add(new CNYMessageShowInterceptor(true, this.j));
        }
        this.r.add(new ControlMessageShowInterceptor());
    }

    public d(long j) {
        this.a = true;
        this.b = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.e = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.g = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.l = new com.bytedance.android.live.textmessage.util.c<>(false, 100);
        this.m = new ArrayDeque(100);
        this.n = new ArrayList(200);
        this.o = new FloatMessageBufferQueue(false);
        this.p = null;
        this.q = false;
        this.r = new ArrayList();
        this.t = false;
        this.w = new HashSet();
        this.x = 0;
        this.y = true;
        this.z = false;
        this.C = false;
        this.D = false;
        this.F = false;
        this.G = new HashSet<>();
        this.H = false;
        this.J = true;
        this.K = false;
        this.L = new WeakHandler(new WeakHandler.IHandler() { // from class: com.bytedance.android.live.textmessage.i.d.1
            public void handleMsg(Message message) {
            }
        });
        this.M = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.d.3
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.getViewInterface() == null) {
                    return;
                }
                if (!d.this.F) {
                    for (int min = Math.min(d.this.i(), d.this.m.size() + d.this.l.a()); min > 0; min--) {
                        if (min > d.this.m.size()) {
                            if (!d.this.l.b()) {
                                d dVar = d.this;
                                dVar.e(dVar.l.c());
                            }
                        } else {
                            d dVar2 = d.this;
                            dVar2.e((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(dVar2.m.poll(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
                d.this.L.postDelayed(d.this.M, d.this.j());
            }
        };
        this.N = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.d.4
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.I == null) {
                    return;
                }
                List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> a = d.this.o.a(d.this.i());
                if (a != null && !a.isEmpty()) {
                    d.this.I.onNext(a);
                }
                d.this.L.postDelayed(d.this.N, d.this.j());
            }
        };
        this.h = j;
        this.v = MessageSceneType.AUDIENCE_COMMENT_SECTION;
    }

    public d(long j, MessageSceneType messageSceneType, boolean z) {
        this.a = true;
        this.b = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.e = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.g = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.l = new com.bytedance.android.live.textmessage.util.c<>(false, 100);
        this.m = new ArrayDeque(100);
        this.n = new ArrayList(200);
        this.o = new FloatMessageBufferQueue(false);
        this.p = null;
        this.q = false;
        this.r = new ArrayList();
        this.t = false;
        this.w = new HashSet();
        this.x = 0;
        this.y = true;
        this.z = false;
        this.C = false;
        this.D = false;
        this.F = false;
        this.G = new HashSet<>();
        this.H = false;
        this.J = true;
        this.K = false;
        this.L = new WeakHandler(new WeakHandler.IHandler() { // from class: com.bytedance.android.live.textmessage.i.d.1
            public void handleMsg(Message message) {
            }
        });
        this.M = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.d.3
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.getViewInterface() == null) {
                    return;
                }
                if (!d.this.F) {
                    for (int min = Math.min(d.this.i(), d.this.m.size() + d.this.l.a()); min > 0; min--) {
                        if (min > d.this.m.size()) {
                            if (!d.this.l.b()) {
                                d dVar = d.this;
                                dVar.e(dVar.l.c());
                            }
                        } else {
                            d dVar2 = d.this;
                            dVar2.e((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(dVar2.m.poll(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
                d.this.L.postDelayed(d.this.M, d.this.j());
            }
        };
        this.N = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.d.4
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.I == null) {
                    return;
                }
                List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> a = d.this.o.a(d.this.i());
                if (a != null && !a.isEmpty()) {
                    d.this.I.onNext(a);
                }
                d.this.L.postDelayed(d.this.N, d.this.j());
            }
        };
        this.h = j;
        this.v = messageSceneType;
        this.t = z;
    }

    public d(long j, MessageSceneType messageSceneType, boolean z, List<com.bytedance.android.livesdk.chatroom.textmessage.b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.a = true;
        this.b = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.e = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.g = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.l = new com.bytedance.android.live.textmessage.util.c<>(false, 100);
        this.m = new ArrayDeque(100);
        ArrayList arrayList = new ArrayList(200);
        this.n = arrayList;
        this.o = new FloatMessageBufferQueue(false);
        this.p = null;
        this.q = false;
        this.r = new ArrayList();
        this.t = false;
        this.w = new HashSet();
        this.x = 0;
        this.y = true;
        this.z = false;
        this.C = false;
        this.D = false;
        this.F = false;
        this.G = new HashSet<>();
        this.H = false;
        this.J = true;
        this.K = false;
        this.L = new WeakHandler(new WeakHandler.IHandler() { // from class: com.bytedance.android.live.textmessage.i.d.1
            public void handleMsg(Message message) {
            }
        });
        this.M = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.d.3
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.getViewInterface() == null) {
                    return;
                }
                if (!d.this.F) {
                    for (int min = Math.min(d.this.i(), d.this.m.size() + d.this.l.a()); min > 0; min--) {
                        if (min > d.this.m.size()) {
                            if (!d.this.l.b()) {
                                d dVar = d.this;
                                dVar.e(dVar.l.c());
                            }
                        } else {
                            d dVar2 = d.this;
                            dVar2.e((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(dVar2.m.poll(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
                d.this.L.postDelayed(d.this.M, d.this.j());
            }
        };
        this.N = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.d.4
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.I == null) {
                    return;
                }
                List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> a = d.this.o.a(d.this.i());
                if (a != null && !a.isEmpty()) {
                    d.this.I.onNext(a);
                }
                d.this.L.postDelayed(d.this.N, d.this.j());
            }
        };
        this.h = j;
        this.v = messageSceneType;
        this.t = z;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        arrayList.addAll(list2);
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        CommonMessageData commonMessageData;
        af afVar;
        i iVar = (i) ZeusTransformUtils.preCheckCast((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), i.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iVar, az.class) && ((az) ZeusTransformUtils.preCheckCast(iVar, az.class, "com.byted.broadcast.lite")).g()) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(iVar, bg.class)) {
            a(((bg) ZeusTransformUtils.preCheckCast(iVar, bg.class, "com.byted.broadcast.lite")).a());
            return;
        }
        if (ZeusTransformUtils.instanceOf(iVar, eg.class)) {
            eg egVar = (eg) ZeusTransformUtils.preCheckCast(iVar, eg.class, "com.byted.broadcast.lite");
            if (getViewInterface() != null) {
                ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).a(egVar);
            }
        }
        if (ZeusTransformUtils.instanceOf(iVar, bk.class)) {
            boolean a = ((bk) ZeusTransformUtils.preCheckCast(iVar, bk.class, "com.byted.broadcast.lite")).a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a());
            if (a && this.K) {
                return;
            }
            if (a) {
                this.K = true;
            }
        }
        if (!ZeusTransformUtils.instanceOf(iVar, cm.class) || (afVar = ((cm) ZeusTransformUtils.preCheckCast(iVar, cm.class, "com.byted.broadcast.lite")).v) == null || afVar.a == null || !a(iVar, this.v, afVar.a)) {
            if ((ZeusTransformUtils.instanceOf(iVar, bb.class) || ZeusTransformUtils.instanceOf(iVar, az.class)) && (commonMessageData = iVar.baseMessage) != null && commonMessageData.displayText != null && a(iVar, this.v, commonMessageData.displayText)) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(iVar, com.bytedance.android.livesdk.message.model.e.class)) {
                a((com.bytedance.android.livesdk.message.model.e) ZeusTransformUtils.preCheckCast(iVar, com.bytedance.android.livesdk.message.model.e.class, "com.byted.broadcast.lite"));
                return;
            }
            if (ZeusTransformUtils.instanceOf(iVar, com.bytedance.android.livesdk.message.model.d.class) && TextUtils.equals(((com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(iVar, com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite")).a.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()) && ((com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(iVar, com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite")).f == 0) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(iVar, du.class)) {
                a(iVar);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iVar, com.bytedance.android.livesdk.message.model.a.class)) {
                a((com.bytedance.android.livesdk.message.model.a) ZeusTransformUtils.preCheckCast(iVar, com.bytedance.android.livesdk.message.model.a.class, "com.byted.broadcast.lite"));
                return;
            }
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (ZeusTransformUtils.instanceOf(iVar, aa.class) && currentRoom != null && currentRoom.isLiteTobBroadcast()) {
                aa aaVar = (aa) ZeusTransformUtils.preCheckCast(iVar, aa.class, "com.byted.broadcast.lite");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.u.a().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (aaVar.a() == 3 && ZeusTransformUtils.instanceOf(context, Activity.class) && currentRoom.getTobLiteStatus() == 1) {
                    ((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).finish();
                    return;
                } else if (aaVar.a() == 3 && ZeusTransformUtils.instanceOf(context, Activity.class) && currentRoom.getTobLiteStatus() == 2) {
                    TTLiveService.getLiveService().getOuterBroadcastService().onAnotherDeviceStartBroadcast();
                    return;
                }
            }
            a(iVar, this.v);
            if (this.j || this.E == null) {
                return;
            }
            this.c.a("data_room_game_extra_status", (Object) null);
            a(this.E, this.v);
        }
    }

    private void a(com.bytedance.android.livesdk.message.model.a aVar) {
        ConfigExtra.Extra extra;
        if (aVar.b != 1 || TextUtils.isEmpty(aVar.c) || (extra = (ConfigExtra.Extra) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(aVar.c, ConfigExtra.Extra.class), ConfigExtra.Extra.class, "com.byted.broadcast.lite")) == null || extra.isShow() != 1 || TextUtils.isEmpty(extra.getLegalText())) {
            return;
        }
        a(com.bytedance.android.livesdk.chatroom.bl.b.a(this.i.getId(), extra.getLegalText()), this.v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(i iVar, MessageSceneType messageSceneType) {
        com.bytedance.android.livesdk.chatroom.textmessage.b<i> a = z.a(iVar, messageSceneType);
        if (a == null) {
            return;
        }
        a(iVar, a);
        if (this.x == 0) {
            this.L.postDelayed(new Runnable() { // from class: com.bytedance.android.live.textmessage.i.-$$Lambda$d$BU5mypCVWGt5IGxrAbapz6y4SPQ
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.l();
                }
            }, 1000L);
        }
        this.x++;
        if (a.t() != null) {
            a.t().setTooMuchMsg(this.C);
        }
        this.D = iVar.isTooMuchMsg();
        if (this.A != null && this.y && a.t() != null) {
            this.A.a(a);
        }
        b(a);
        if (!i(a)) {
            d(a);
            if (this.a && !this.J) {
                c(a);
            } else {
                if (this.J) {
                    this.J = false;
                }
                e(a);
            }
        }
        if (this.c != null) {
            this.E = (i) ZeusTransformUtils.preCheckCast(this.c.b("data_room_game_extra_status", (Object) null), i.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.C = this.x >= B;
        this.x = 0;
    }

    private boolean a(final i iVar, final MessageSceneType messageSceneType, Text text) {
        boolean z;
        if (text != null) {
            List<ImageModel> b = com.bytedance.android.livesdk.chatroom.textmessage.e.b(text);
            if (!Lists.isEmpty(b)) {
                Iterator<ImageModel> it = b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (TextUtils.isEmpty(((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).getImageFilePath((ImageModel) ZeusTransformUtils.preCheckCast(it.next(), ImageModel.class, "com.byted.broadcast.lite")))) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    return false;
                }
                new w().a(com.bytedance.android.livesdk.chatroom.textmessage.e.b(text), new w.a() { // from class: com.bytedance.android.live.textmessage.i.d.2
                    public void a() {
                        d.this.a(iVar, messageSceneType);
                    }

                    public void b() {
                        d.this.a(iVar, messageSceneType);
                    }

                    public void c() {
                        d.this.a(iVar, messageSceneType);
                    }
                });
                return true;
            }
        }
        return false;
    }

    private void a(i iVar) {
        if (iVar.baseMessage == null || !a(iVar.baseMessage.roomId)) {
            return;
        }
        a(((du) ZeusTransformUtils.preCheckCast(iVar, du.class, "com.byted.broadcast.lite")).a());
    }

    private void a(TextScrollConfigUtils.TextSpeed textSpeed) {
        if (textSpeed != null) {
            if (textSpeed.perSize > 0) {
                this.b = (int) textSpeed.perSize;
            }
            if (textSpeed.perMillis > 0) {
                this.e = (int) textSpeed.perMillis;
            }
            if (textSpeed.perSizeNonHot > 0) {
                this.f = (int) textSpeed.perSizeNonHot;
            }
            if (textSpeed.perMillisNonHot > 0) {
                this.g = (int) textSpeed.perMillisNonHot;
            }
        }
    }

    private void a(i iVar, com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        String wsMethod;
        if (bVar.C() != 0 || (wsMethod = iVar.getMessageType().getWsMethod()) == null || this.G.contains(wsMethod)) {
            return;
        }
        com.bytedance.android.live.core.b_.a.d("TextMessagePresenter", "The message loss priority_score field " + wsMethod);
        this.G.add(wsMethod);
    }

    private void b(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (this.c != null) {
            bVar.a(((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            bVar.a(h());
        }
        if (b(bVar.t())) {
            bVar.a(this.p);
        } else {
            h((com.bytedance.android.livesdk.chatroom.textmessage.b<?>) bVar);
        }
    }

    private String h() {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        return currentRoom != null ? currentRoom.getOwnerUserId() : "";
    }

    @Override // com.bytedance.android.live.textmessage.i.b
    public boolean a(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (bVar == null) {
            return false;
        }
        return this.s.a(bVar.t(), this.i, this.j);
    }

    private void c(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (TextUtils.equals(bVar.w(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            if (this.m.size() < 100) {
                this.m.add(bVar);
            }
        } else {
            if (this.s.a(bVar.t(), this.i, c())) {
                bVar.c(true);
            } else {
                bVar.c(false);
            }
            this.l.a(bVar);
        }
    }

    private void d(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (this.H) {
            this.o.a(bVar, this.D);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int i() {
        return this.D ? this.b : this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j() {
        return this.D ? this.e : this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (this.n.size() >= 200) {
            this.n.subList(0, 70).clear();
            if (getViewInterface() != null && ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
                ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).a(70);
            }
        }
        if (this.t && !bVar.B()) {
            f(bVar);
        } else {
            g(bVar);
        }
    }

    private void f(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        int a = an.a(14.0f);
        if (MessageStyleFormatter.e()) {
            a = MessageStyleFormatter.b(this.j);
        }
        if (!this.k && (com.bytedance.android.livesdk.utils.b.b.a(this.j, this.i.isMediaRoom()) || com.bytedance.android.livesdk.utils.b.b.a(this.j))) {
            a = an.a(11.0f);
        }
        this.w.add(bVar);
        com.ss.android.ugc.a.a.a.a.a(new com.bytedance.android.live.textmessage.e.a(bVar, new com.bytedance.android.live.textmessage.f.a() { // from class: com.bytedance.android.live.textmessage.i.-$$Lambda$d$bqExp25gjmk5q3eSMW0l7bKl3ms
            @Override // com.bytedance.android.live.textmessage.f.a
            public final Room get() {
                Room k;
                k = d.this.k();
                return k;
            }
        }, ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).b(), a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Room k() {
        return this.i;
    }

    public void a(com.ss.android.ugc.live.async_pre_layout_view.provider.AbsLayoutProvider aVar) {
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.live.textmessage.e.a.class)) {
            com.bytedance.android.live.textmessage.e.a aVar2 = (com.bytedance.android.live.textmessage.e.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.live.textmessage.e.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(aVar2.g(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            bVar.a(aVar2.e());
            bVar.b(aVar2.a());
            this.w.remove(bVar);
            g(bVar);
        }
    }

    private void g(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (bVar == null) {
            return;
        }
        com.bytedance.android.live.textmessage.g.a aVar = this.u;
        if (aVar != null) {
            aVar.a(bVar.t());
        }
        if (ZeusTransformUtils.instanceOf(bVar.t(), dn.class)) {
            dn dnVar = (dn) ZeusTransformUtils.preCheckCast(bVar.t(), dn.class, "com.byted.broadcast.lite");
            if (dnVar.a() && dnVar.b() != null && dnVar.b().get() != null) {
                int indexOf = this.n.indexOf((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(dnVar.b().get(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                if (indexOf >= 0) {
                    this.n.remove(indexOf);
                    if (getViewInterface() != null && ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
                        ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).a(indexOf, false);
                    }
                }
            } else if (!dnVar.a()) {
                dnVar.a(new WeakReference<>(bVar));
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar.t(), cm.class)) {
            cm cmVar = (cm) ZeusTransformUtils.preCheckCast(bVar.t(), cm.class, "com.byted.broadcast.lite");
            if (cmVar.x && cmVar.y != null) {
                int indexOf2 = this.n.indexOf((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(cmVar.y.get(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                if (indexOf2 >= 0) {
                    this.n.remove(indexOf2);
                    if (getViewInterface() != null && ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
                        ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).a(indexOf2, false);
                    }
                }
            } else if (!cmVar.x) {
                cmVar.y = new WeakReference<>(bVar);
            }
        }
        if (bVar.B()) {
            bVar.a((Layout) null);
            bVar.b((Layout) null);
        }
        if (this.s.a(bVar.t(), this.i, this.j)) {
            if (!this.s.a()) {
                Log.i("TextMessagePresenter", "fold gap not satisfied, drop msg");
                return;
            }
            if (getViewInterface() == null) {
                return;
            }
            if (this.q) {
                this.n.add(bVar);
                this.n.remove(r7.size() - 2);
                ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).c(this.n.size() - 1, false);
                this.s.a(true, false);
            } else {
                this.n.add(bVar);
                ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).b(this.n.size() - 1, true);
            }
            this.q = true;
            return;
        }
        if (this.q && !ZeusTransformUtils.instanceOf(bVar, AudioChatTextMessage.class)) {
            if (this.s.b()) {
                this.n.add(bVar);
                this.n.remove(r7.size() - 2);
                if (getViewInterface() != null && ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
                    ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).c(this.n.size() - 1, false);
                    this.s.a(true, true);
                }
                this.q = false;
                return;
            }
            List<com.bytedance.android.livesdk.chatroom.textmessage.b> list = this.n;
            list.add(list.size() - 1, bVar);
            if (getViewInterface() != null && ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
                ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).b(this.n.size() - 2, true);
            }
            this.q = true;
            return;
        }
        this.n.add(bVar);
        if (getViewInterface() == null || !((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
            return;
        }
        ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).b(this.n.size() - 1, true);
        this.q = false;
    }

    public void a(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, i.class)) {
            h(z.a((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite"), this.v));
        }
    }

    private boolean b(BaseMessage baseMessage) {
        return ZeusTransformUtils.instanceOf(baseMessage, s.class) ? ((s) ZeusTransformUtils.preCheckCast(baseMessage, s.class, "com.byted.broadcast.lite")).b() == ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a() : ZeusTransformUtils.instanceOf(baseMessage, bb.class) && ((bb) ZeusTransformUtils.preCheckCast(baseMessage, bb.class, "com.byted.broadcast.lite")).i() == ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.livesdk.message.model.i] */
    private void h(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar) {
        if (bVar != null && TextUtils.equals(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), bVar.w())) {
            if (ZeusTransformUtils.instanceOf(bVar.t(), i.class)) {
                var t = bVar.t();
                if (t.getMessageType() != MessageType.CHAT && t.getMessageType() != MessageType.GIFT && t.getMessageType() != MessageType.DOODLE_GIFT && t.getMessageType() != MessageType.GIFT_GROUP && t.getMessageType() != MessageType.DIGG && t.getMessageType() != MessageType.MEMBER && t.getMessageType() != MessageType.SCREEN) {
                    return;
                }
            }
            this.p = bVar.r();
        }
    }

    private boolean i(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        Iterator<IMessageShowInterceptor> it = this.r.iterator();
        while (it.hasNext()) {
            if (((IMessageShowInterceptor) ZeusTransformUtils.preCheckCast(it.next(), IMessageShowInterceptor.class, "com.byted.broadcast.lite")).a(bVar)) {
                return true;
            }
        }
        return false;
    }

    public List<com.bytedance.android.livesdk.chatroom.textmessage.b> d() {
        return this.n;
    }

    public Observable<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> e() {
        if (!this.H) {
            return null;
        }
        Subject<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> subject = this.I;
        if (subject != null) {
            subject.onComplete();
        } else {
            this.L.postDelayed(this.N, j());
        }
        PublishSubject create = PublishSubject.create();
        this.I = create;
        return create;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        super.detachView();
        a();
    }

    public void a(BaseMessage baseMessage) {
        if (getViewInterface() == null) {
            return;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (baseMessage == ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.n.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).t()) {
                this.n.remove(i);
                if (((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e() && ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
                    ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).a(i, true);
                    return;
                }
                return;
            }
        }
    }

    private void a(List<Long> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || getViewInterface() == null) {
            return;
        }
        HashSet hashSet = new HashSet(list2);
        for (int size = this.n.size() - 1; size >= 0; size--) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.n.get(size), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            if (bVar != null && bVar.t() != null && hashSet.contains(Long.valueOf(bVar.t().getMessageId()))) {
                this.n.remove(size);
                if (getViewInterface() != null && ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
                    ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).a(size, false);
                }
            }
        }
    }

    public void f() {
        try {
            Iterator<com.bytedance.android.livesdk.chatroom.textmessage.b> it = this.w.iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).b(true);
            }
        } catch (Throwable unused) {
        }
    }

    private boolean a(long j) {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        return currentRoom != null && currentRoom.getId() == j;
    }

    private void a(com.bytedance.android.livesdk.message.model.e eVar) {
        if (TextUtils.isEmpty(eVar.k) || getViewInterface() == null) {
            return;
        }
        Iterator<com.bytedance.android.livesdk.chatroom.textmessage.b> it = this.m.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar, AudioChatTextMessage.class) && bVar.t() != null) {
                com.bytedance.android.livesdk.message.model.d dVar = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar, AudioChatTextMessage.class, "com.byted.broadcast.lite")).t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
                if (eVar.k.equals(dVar.d) || eVar.k.equals(dVar.c)) {
                    if (l.b(eVar.j, 2)) {
                        dVar.g = eVar.g;
                    }
                    if (l.b(eVar.j, 1)) {
                        dVar.f = eVar.f;
                    }
                    if (l.b(eVar.j, 4)) {
                        dVar.h = eVar.h;
                        try {
                            dVar.getBaseMessage().messageId = Long.parseLong(eVar.h);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (l.b(eVar.j, 8)) {
                        dVar.b = eVar.b;
                    }
                    if (l.b(eVar.j, 16)) {
                        dVar.a = eVar.a;
                        return;
                    }
                    return;
                }
            }
        }
        for (int size = this.n.size() - 1; size >= 0; size--) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar2 = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.n.get(size), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar2, AudioChatTextMessage.class) && bVar2.t() != null) {
                com.bytedance.android.livesdk.message.model.d dVar2 = (com.bytedance.android.livesdk.message.model.d) ZeusTransformUtils.preCheckCast(((AudioChatTextMessage) ZeusTransformUtils.preCheckCast(bVar2, AudioChatTextMessage.class, "com.byted.broadcast.lite")).t(), com.bytedance.android.livesdk.message.model.d.class, "com.byted.broadcast.lite");
                if (eVar.k.equals(dVar2.d) || eVar.k.equals(dVar2.c)) {
                    if (l.b(eVar.j, 2)) {
                        dVar2.g = eVar.g;
                    }
                    if (l.b(eVar.j, 1)) {
                        dVar2.f = eVar.f;
                    }
                    if (l.b(eVar.j, 4)) {
                        dVar2.h = eVar.h;
                        try {
                            dVar2.getBaseMessage().messageId = Long.parseLong(eVar.h);
                        } catch (NumberFormatException unused2) {
                        }
                    }
                    if (l.b(eVar.j, 8)) {
                        dVar2.b = eVar.b;
                    }
                    if (l.b(eVar.j, 16)) {
                        dVar2.a = eVar.a;
                    }
                    ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).c(size, false);
                    return;
                }
            }
        }
    }

    public void b(boolean z) {
        this.z = z;
    }

    public com.bytedance.android.livesdk.chatroom.textmessage.b a(int i) {
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            if (i == ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.n.get(i2), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).getType()) {
                return (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.n.get(i2), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    public com.bytedance.android.livesdk.chatroom.textmessage.b b(int i) {
        if (getViewInterface() == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            if (i == ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.n.get(i2), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).getType()) {
                com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.n.remove(i2), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
                if (((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e() && ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).e()) {
                    ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).a(i2, true);
                }
                return bVar;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.textmessage.api.IModelLifeCircle
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        Room room;
        this.c = aVar;
        com.bytedance.android.live.textmessage.foldstrategy.a.a f = getViewInterface() != null ? ((com.bytedance.android.live.textmessage.widget.a) ZeusTransformUtils.preCheckCast(getViewInterface(), com.bytedance.android.live.textmessage.widget.a.class, "com.byted.broadcast.lite")).f() : null;
        this.i = (Room) ZeusTransformUtils.preCheckCast(this.c.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.j = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.k = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_portrait", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.s = b.CC.a(this.i, Boolean.valueOf(this.j), f);
        g();
        if (this.j && (room = this.i) != null && room.getStreamType() == LiveMode.SCREEN_RECORD) {
            this.H = true;
        }
        if (this.d != null) {
            this.d.a(MessageType.CHAT.getIntType(), this);
            this.d.a(MessageType.AUDIO_CHAT_UPDATE.getIntType(), this);
            this.d.a(MessageType.GIFT.getIntType(), this);
            this.d.a(MessageType.FREE_CELL_GIFT_MESSAGE.getIntType(), this);
            this.d.a(MessageType.ENTER.getIntType(), this);
            this.d.a(MessageType.DIGG.getIntType(), this);
            this.d.a(MessageType.ROOM.getIntType(), this);
            this.d.a(MessageType.SOCIAL.getIntType(), this);
            this.d.a(MessageType.CONTROL.getIntType(), this);
            this.d.a(MessageType.SCREEN.getIntType(), this);
            this.d.a(MessageType.DOODLE_GIFT.getIntType(), this);
            this.d.a(MessageType.PRIVILEGE_BARRAGE.getIntType(), this);
            this.d.a(MessageType.DEFAULT.getIntType(), this);
            this.d.a(MessageType.ROOM_RICH_CHAT_MESSAGE.getIntType(), this);
            Room room2 = this.i;
            if (room2 != null && !room2.isStar()) {
                this.d.a(MessageType.LUCKY_BOX.getIntType(), this);
            }
            if (!this.j) {
                this.d.a(MessageType.ANCHOR_GAME_STATE_MESSAGE.getIntType(), this);
            }
            this.d.a(MessageType.LOTTERY_V2_EVENT.getIntType(), this);
            this.d.a(MessageType.COMMENT_IMAGE.getIntType(), this);
            this.d.a(MessageType.FANS_CLUB.getIntType(), this);
            this.d.a(MessageType.GOODS_ORDER.getIntType(), this);
            this.d.a(MessageType.ASSET_MESSAGE.getIntType(), this);
            this.d.a(MessageType.IM_DELETE.getIntType(), this);
            this.d.a(MessageType.GAME_GIFT_MESSAGE.getIntType(), this);
            this.d.a(MessageType.NOBLE_UPGRADE_MESSAGE.getIntType(), this);
            this.d.a(MessageType.PORTAL_MESSAGE.getIntType(), this);
            this.d.a(MessageType.LIKE_MESSAGE.getIntType(), this);
            this.d.a(MessageType.ROOM_CONFIG_MESSAGE.getIntType(), this);
            this.d.a(MessageType.ROOM_INTRO_MESSAGE.getIntType(), this);
            this.d.a(this);
        }
        Room room3 = this.i;
        if (room3 != null) {
            a(room3.getTextSpeed());
        }
        if (this.a) {
            this.L.postDelayed(this.M, this.e);
        }
        if (!this.z && this.y) {
            if (this.A == null) {
                this.A = new AutoStatisticsMessageTypeHelper(this.L, this);
            }
            this.A.a();
        }
        com.ss.android.ugc.a.a.a.a.a(1001, this);
    }

    @Override // com.bytedance.android.live.textmessage.api.IModelLifeCircle
    public void a() {
        com.bytedance.android.live.textmessage.g.a aVar = this.u;
        if (aVar != null) {
            aVar.b();
        }
        if (this.d != null) {
            this.d.b(this);
            this.d.a(this);
        }
        WeakHandler weakHandler = this.L;
        if (weakHandler != null) {
            weakHandler.removeCallbacks(this.M);
            this.A.b();
        }
        Subject<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> subject = this.I;
        if (subject != null) {
            subject.onComplete();
        }
        this.r.clear();
        com.ss.android.ugc.a.a.a.a.a(this);
    }

    @Override // com.bytedance.android.live.textmessage.i.b
    public Room z_() {
        return this.i;
    }
}
