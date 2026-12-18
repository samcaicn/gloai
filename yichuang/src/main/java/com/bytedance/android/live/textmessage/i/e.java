package com.bytedance.android.live.textmessage.i;

import android.os.Message;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.w;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.textmessage.api.IModelLifeCircle;
import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.live.textmessage.foldstrategy.a.a;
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
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.GamePromoteInfo;
import com.bytedance.android.livesdk.message.model.GamePromoteMessage;
import com.bytedance.android.livesdk.message.model.LotteryEventMessage;
import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.bg;
import com.bytedance.android.livesdk.message.model.bk;
import com.bytedance.android.livesdk.message.model.cm;
import com.bytedance.android.livesdk.message.model.dn;
import com.bytedance.android.livesdk.message.model.du;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.message.model.en;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.ConfigExtra;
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

/* compiled from: TransTextMessagePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends b<ITextMessageView> implements com.bytedance.android.a_.a, IModelLifeCircle, com.ss.ugc.live.b.a.c_.e, g {
    private static final int w = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.HOT_LIVE_MESSAGE_SIZE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    private final HashSet<String> A;
    private boolean B;
    private Subject<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> C;
    private boolean D;
    private boolean E;
    private final WeakHandler F;
    private final Runnable G;
    private final Runnable H;
    private final boolean a;
    private int b;
    private int e;
    private int f;
    private int g;
    private Room h;
    private boolean i;
    private final com.bytedance.android.live.textmessage.util.c<com.bytedance.android.livesdk.chatroom.textmessage.b> j;
    private final Queue<com.bytedance.android.livesdk.chatroom.textmessage.b> k;
    private final List<com.bytedance.android.livesdk.chatroom.textmessage.b> l;
    private final FloatMessageBufferQueue m;
    private List<ImageModel> n;
    private boolean o;
    private final List<IMessageShowInterceptor> p;
    private com.bytedance.android.live.textmessage.foldstrategy.b q;
    private final MessageSceneType r;
    private int s;
    private final boolean t;
    private boolean u;
    private AutoStatisticsMessageTypeHelper v;
    private boolean x;
    private boolean y;
    private i z;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Message message) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(j jVar) {
        a((ITextMessageView) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), ITextMessageView.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((ITextMessageView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), ITextMessageView.class, "com.byted.broadcast.lite"));
    }

    public void a(ITextMessageView iTextMessageView) {
        super.a((e) ZeusTransformUtils.wrapperContextForParams(iTextMessageView, ITextMessageView.class, "com.byted.broadcast.lite"));
        a(this.c);
    }

    @Override // com.bytedance.android.live.textmessage.i.b
    public boolean c() {
        return this.i;
    }

    private void d() {
        this.p.add(new BaseMessageShowInterceptor(this.h));
        this.p.add(new MessageShowSettingInterceptor());
        if (!this.i) {
            this.p.add(new DouyinMessageShowInterceptor(this.h.giftMessageStyle == 3, this.h.fansMessageStyle == 3, this.h.shareMessageStyle == 3, this.h.followMessageStyle == 3));
            this.p.add(new RoomIntroShowInterceptor());
        }
        if (this.h.isKoiRoom() || this.h.isStar()) {
            this.p.add(new CNYMessageShowInterceptor(true, this.i));
        }
        this.p.add(new ControlMessageShowInterceptor());
    }

    public e() {
        this.a = true;
        this.b = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.e = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.g = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.j = new com.bytedance.android.live.textmessage.util.c<>(false, 100);
        this.k = new ArrayDeque(100);
        this.l = new ArrayList(200);
        this.m = new FloatMessageBufferQueue(false);
        this.n = null;
        this.o = false;
        this.p = new ArrayList();
        this.s = 0;
        this.t = true;
        this.u = false;
        this.x = false;
        this.y = false;
        this.A = new HashSet<>();
        this.B = false;
        this.D = true;
        this.E = false;
        this.F = new WeakHandler($$Lambda$e$6IJ8_IaP19X64Ba_VVse7uIR8I.INSTANCE);
        this.G = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.e.2
            @Override // java.lang.Runnable
            public void run() {
                if (e.this.getViewInterface() == null) {
                    return;
                }
                for (int min = Math.min(e.this.g(), e.this.k.size() + e.this.j.a()); min > 0; min--) {
                    if (min > e.this.k.size()) {
                        if (!e.this.j.b()) {
                            e eVar = e.this;
                            eVar.e(eVar.j.c());
                        }
                    } else {
                        e eVar2 = e.this;
                        eVar2.e((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(eVar2.k.poll(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                    }
                }
                e.this.F.postDelayed(e.this.G, e.this.h());
            }
        };
        this.H = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.e.3
            @Override // java.lang.Runnable
            public void run() {
                if (e.this.C == null) {
                    return;
                }
                List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> a = e.this.m.a(e.this.g());
                if (a != null && !a.isEmpty()) {
                    e.this.C.onNext(a);
                }
                e.this.F.postDelayed(e.this.H, e.this.h());
            }
        };
        this.r = MessageSceneType.AUDIENCE_COMMENT_SECTION;
    }

    public e(MessageSceneType messageSceneType) {
        this.a = true;
        this.b = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.e = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.g = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS_NON_HOT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.j = new com.bytedance.android.live.textmessage.util.c<>(false, 100);
        this.k = new ArrayDeque(100);
        this.l = new ArrayList(200);
        this.m = new FloatMessageBufferQueue(false);
        this.n = null;
        this.o = false;
        this.p = new ArrayList();
        this.s = 0;
        this.t = true;
        this.u = false;
        this.x = false;
        this.y = false;
        this.A = new HashSet<>();
        this.B = false;
        this.D = true;
        this.E = false;
        this.F = new WeakHandler($$Lambda$e$6IJ8_IaP19X64Ba_VVse7uIR8I.INSTANCE);
        this.G = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.e.2
            @Override // java.lang.Runnable
            public void run() {
                if (e.this.getViewInterface() == null) {
                    return;
                }
                for (int min = Math.min(e.this.g(), e.this.k.size() + e.this.j.a()); min > 0; min--) {
                    if (min > e.this.k.size()) {
                        if (!e.this.j.b()) {
                            e eVar = e.this;
                            eVar.e(eVar.j.c());
                        }
                    } else {
                        e eVar2 = e.this;
                        eVar2.e((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(eVar2.k.poll(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                    }
                }
                e.this.F.postDelayed(e.this.G, e.this.h());
            }
        };
        this.H = new Runnable() { // from class: com.bytedance.android.live.textmessage.i.e.3
            @Override // java.lang.Runnable
            public void run() {
                if (e.this.C == null) {
                    return;
                }
                List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> a = e.this.m.a(e.this.g());
                if (a != null && !a.isEmpty()) {
                    e.this.C.onNext(a);
                }
                e.this.F.postDelayed(e.this.H, e.this.h());
            }
        };
        this.r = messageSceneType;
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        CommonMessageData commonMessageData;
        GamePromoteInfo gamePromoteInfo;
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
                ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).a(egVar);
            }
        }
        if (ZeusTransformUtils.instanceOf(iVar, bk.class)) {
            boolean a = ((bk) ZeusTransformUtils.preCheckCast(iVar, bk.class, "com.byted.broadcast.lite")).a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a());
            if (a && this.E) {
                return;
            }
            if (a) {
                this.E = true;
            }
        }
        if (ZeusTransformUtils.instanceOf(iVar, cm.class) && (afVar = ((cm) ZeusTransformUtils.preCheckCast(iVar, cm.class, "com.byted.broadcast.lite")).v) != null && a(iVar, this.r, afVar.a)) {
            return;
        }
        if ((ZeusTransformUtils.instanceOf(iVar, bb.class) || ZeusTransformUtils.instanceOf(iVar, az.class)) && (commonMessageData = iVar.baseMessage) != null && a(iVar, this.r, commonMessageData.displayText)) {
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
        if (iVar.getMessageType() == MessageType.LOTTERY_V2_EVENT && ZeusTransformUtils.instanceOf(iVar, LotteryEventMessage.class)) {
            this.c.a("data_live_anchor_lottery_event", (LotteryEventMessage) ZeusTransformUtils.preCheckCast(iVar, LotteryEventMessage.class, "com.byted.broadcast.lite"));
        }
        if (iVar.getMessageType() == MessageType.GAMECP_BASE_MESSAGE && ZeusTransformUtils.instanceOf(iVar, GamePromoteMessage.class) && (gamePromoteInfo = ((GamePromoteMessage) ZeusTransformUtils.preCheckCast(iVar, GamePromoteMessage.class, "com.byted.broadcast.lite")).a) != null && gamePromoteInfo.a == 6) {
            this.c.a("data_live_anchor_game_promote_baned", true);
            this.c.a("data_live_anchor_game_promote_float_window_status", false);
        }
        if (iVar.getMessageType() == MessageType.TOOLBAR_CONTROL_MESSAGE && ZeusTransformUtils.instanceOf(iVar, en.class)) {
            en enVar = (en) ZeusTransformUtils.preCheckCast(iVar, en.class, "com.byted.broadcast.lite");
            if (enVar.a == 5 && enVar.h == 0 && enVar.b == 2) {
                this.c.a("data_live_anchor_game_promote_baned", true);
                this.c.a("data_live_anchor_game_promote_float_window_status", false);
            }
        }
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (ZeusTransformUtils.instanceOf(iVar, aa.class) && currentRoom != null && currentRoom.isLiteTobBroadcast()) {
            aa aaVar = (aa) ZeusTransformUtils.preCheckCast(iVar, aa.class, "com.byted.broadcast.lite");
            if (aaVar.a() == 3) {
                this.c.a("cmd_open_lite_broadcast_end", true);
                return;
            } else if (aaVar.a() == 4) {
                this.c.a("cmd_open_lite_broadcast_baned", true);
                return;
            }
        }
        a(iVar, this.r);
        if (this.i || this.z == null) {
            return;
        }
        this.c.a("data_room_game_extra_status", (Object) null);
        a(this.z, this.r);
    }

    private void a(com.bytedance.android.livesdk.message.model.a aVar) {
        ConfigExtra.Extra extra;
        if (aVar.b != 1 || TextUtils.isEmpty(aVar.c) || (extra = (ConfigExtra.Extra) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(aVar.c, ConfigExtra.Extra.class), ConfigExtra.Extra.class, "com.byted.broadcast.lite")) == null || extra.isShow() != 1 || TextUtils.isEmpty(extra.getLegalText())) {
            return;
        }
        a(com.bytedance.android.livesdk.chatroom.bl.b.a(this.h.getId(), extra.getLegalText()), this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(i iVar, MessageSceneType messageSceneType) {
        com.bytedance.android.livesdk.chatroom.textmessage.b<i> a = z.a(iVar, messageSceneType);
        if (a == null) {
            return;
        }
        a(iVar, a);
        if (this.s == 0) {
            this.F.postDelayed(new Runnable() { // from class: com.bytedance.android.live.textmessage.i.-$$Lambda$e$GVonAOz5A5sDZ24c27KwWjsGvOY
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.i();
                }
            }, 1000L);
        }
        this.s++;
        if (a.t() != null) {
            a.t().setTooMuchMsg(this.x);
        }
        this.y = iVar.isTooMuchMsg();
        if (this.v != null && a.t() != null) {
            this.v.a(a);
        }
        b(a);
        if (!h(a)) {
            d(a);
            boolean z = this.D;
            if (!z) {
                c(a);
            } else {
                if (z) {
                    this.D = false;
                }
                e(a);
            }
        }
        if (this.c != null) {
            this.z = (i) ZeusTransformUtils.preCheckCast(this.c.b("data_room_game_extra_status", (Object) null), i.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        this.x = this.s >= w;
        this.s = 0;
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
                new w().a(com.bytedance.android.livesdk.chatroom.textmessage.e.b(text), new w.a() { // from class: com.bytedance.android.live.textmessage.i.e.1
                    public void a() {
                        e.this.a(iVar, messageSceneType);
                    }

                    public void b() {
                        e.this.a(iVar, messageSceneType);
                    }

                    public void c() {
                        e.this.a(iVar, messageSceneType);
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
        if (bVar.C() != 0 || (wsMethod = iVar.getMessageType().getWsMethod()) == null || this.A.contains(wsMethod)) {
            return;
        }
        com.bytedance.android.live.core.b_.a.d("TextMessagePresenter", "The message loss priority_score field " + wsMethod);
        this.A.add(wsMethod);
    }

    private void b(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (this.c != null) {
            bVar.a(((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            bVar.a(f());
        }
        if (b(bVar.t())) {
            bVar.a(this.n);
        } else {
            g((com.bytedance.android.livesdk.chatroom.textmessage.b<?>) bVar);
        }
    }

    private String f() {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        return currentRoom != null ? currentRoom.getOwnerUserId() : "";
    }

    @Override // com.bytedance.android.live.textmessage.i.b
    public boolean a(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (bVar == null) {
            return false;
        }
        return this.q.a(bVar.t(), this.h, this.i);
    }

    private void c(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (TextUtils.equals(bVar.w(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            if (this.k.size() < 100) {
                this.k.add(bVar);
            }
        } else {
            if (this.q.a(bVar.t(), this.h, c())) {
                bVar.c(true);
            } else {
                bVar.c(false);
            }
            this.j.a(bVar);
        }
    }

    private void d(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (this.B) {
            this.m.a(bVar, this.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int g() {
        return this.y ? this.b : this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h() {
        return this.y ? this.e : this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (this.l.size() >= 200) {
            this.l.subList(0, 70).clear();
            if (getViewInterface() != null && ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e()) {
                ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).a(70);
            }
        }
        f(bVar);
    }

    private void f(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (bVar == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar.t(), dn.class)) {
            dn dnVar = (dn) ZeusTransformUtils.preCheckCast(bVar.t(), dn.class, "com.byted.broadcast.lite");
            if (dnVar.a() && dnVar.b() != null && dnVar.b().get() != null) {
                int indexOf = this.l.indexOf((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(dnVar.b().get(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                if (indexOf >= 0) {
                    this.l.remove(indexOf);
                    if (getViewInterface() != null && ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e()) {
                        ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).a(indexOf, false);
                    }
                }
            } else if (!dnVar.a()) {
                dnVar.a(new WeakReference<>(bVar));
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar.t(), cm.class)) {
            cm cmVar = (cm) ZeusTransformUtils.preCheckCast(bVar.t(), cm.class, "com.byted.broadcast.lite");
            if (cmVar.x && cmVar.y != null) {
                int indexOf2 = this.l.indexOf((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(cmVar.y.get(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
                if (indexOf2 >= 0) {
                    this.l.remove(indexOf2);
                    if (getViewInterface() != null && ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e()) {
                        ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).a(indexOf2, false);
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
        if (this.q.a(bVar.t(), this.h, this.i)) {
            if (!this.q.a()) {
                Log.i("TextMessagePresenter", "fold gap not satisfied, drop msg");
                return;
            }
            if (getViewInterface() == null) {
                return;
            }
            if (this.o) {
                this.l.add(bVar);
                this.l.remove(r7.size() - 2);
                ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).c(this.l.size() - 1, false);
                this.q.a(true, false);
            } else {
                this.l.add(bVar);
                ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).b(this.l.size() - 1, true);
            }
            this.o = true;
            return;
        }
        if (this.o && !ZeusTransformUtils.instanceOf(bVar, AudioChatTextMessage.class)) {
            if (this.q.b()) {
                this.l.add(bVar);
                this.l.remove(r7.size() - 2);
                if (getViewInterface() != null && ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e()) {
                    ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).c(this.l.size() - 1, false);
                    this.q.a(true, true);
                }
                this.o = false;
                return;
            }
            List<com.bytedance.android.livesdk.chatroom.textmessage.b> list = this.l;
            list.add(list.size() - 1, bVar);
            if (getViewInterface() != null && ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e()) {
                ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).b(this.l.size() - 2, true);
            }
            this.o = true;
            return;
        }
        this.l.add(bVar);
        if (getViewInterface() == null || !((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e()) {
            return;
        }
        ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).b(this.l.size() - 1, true);
        this.o = false;
    }

    public void a(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, i.class)) {
            g(z.a((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite"), this.r));
        }
    }

    private boolean b(BaseMessage baseMessage) {
        return ZeusTransformUtils.instanceOf(baseMessage, s.class) ? ((s) ZeusTransformUtils.preCheckCast(baseMessage, s.class, "com.byted.broadcast.lite")).b() == ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a() : ZeusTransformUtils.instanceOf(baseMessage, bb.class) && ((bb) ZeusTransformUtils.preCheckCast(baseMessage, bb.class, "com.byted.broadcast.lite")).i() == ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.livesdk.message.model.i] */
    private void g(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar) {
        if (bVar != null && TextUtils.equals(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), bVar.w())) {
            if (ZeusTransformUtils.instanceOf(bVar.t(), i.class)) {
                var t = bVar.t();
                if (t.getMessageType() != MessageType.CHAT && t.getMessageType() != MessageType.GIFT && t.getMessageType() != MessageType.DOODLE_GIFT && t.getMessageType() != MessageType.GIFT_GROUP && t.getMessageType() != MessageType.DIGG && t.getMessageType() != MessageType.MEMBER && t.getMessageType() != MessageType.SCREEN) {
                    return;
                }
            }
            this.n = bVar.r();
        }
    }

    private boolean h(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        Iterator<IMessageShowInterceptor> it = this.p.iterator();
        while (it.hasNext()) {
            if (((IMessageShowInterceptor) ZeusTransformUtils.preCheckCast(it.next(), IMessageShowInterceptor.class, "com.byted.broadcast.lite")).a(bVar)) {
                return true;
            }
        }
        return false;
    }

    public Observable<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> e() {
        if (!this.B) {
            return null;
        }
        Subject<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> subject = this.C;
        if (subject != null) {
            subject.onComplete();
        } else {
            this.F.postDelayed(this.H, h());
        }
        PublishSubject create = PublishSubject.create();
        this.C = create;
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
        for (int i = 0; i < this.l.size(); i++) {
            if (baseMessage == ((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.l.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite")).t()) {
                this.l.remove(i);
                if (((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e() && ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e()) {
                    ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).a(i, true);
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
        for (int size = this.l.size() - 1; size >= 0; size--) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.l.get(size), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            if (bVar != null && bVar.t() != null && hashSet.contains(Long.valueOf(bVar.t().getMessageId()))) {
                this.l.remove(size);
                if (getViewInterface() != null && ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).e()) {
                    ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).a(size, false);
                }
            }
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
        Iterator<com.bytedance.android.livesdk.chatroom.textmessage.b> it = this.k.iterator();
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
        for (int size = this.l.size() - 1; size >= 0; size--) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar2 = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.l.get(size), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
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
                    ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).c(size, false);
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.live.textmessage.api.IModelLifeCircle
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.c = aVar;
        this.h = (Room) ZeusTransformUtils.preCheckCast(this.c.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.i = booleanValue;
        this.q = b.CC.a(this.h, Boolean.valueOf(booleanValue), a.CC.c());
        d();
        if (this.i && this.h != null) {
            this.B = true;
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
            Room room = this.h;
            if (room != null && !room.isStar()) {
                this.d.a(MessageType.LUCKY_BOX.getIntType(), this);
            }
            if (!this.i) {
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
            this.d.a(MessageType.TOOLBAR_CONTROL_MESSAGE.getIntType(), this);
            this.d.a(MessageType.GAMECP_BASE_MESSAGE.getIntType(), this);
            this.d.a(MessageType.GIFT_GROUP.getIntType(), this);
            this.d.a(this);
        }
        Room room2 = this.h;
        if (room2 != null) {
            a(room2.getTextSpeed());
        }
        this.F.postDelayed(this.G, this.e);
        if (this.u) {
            return;
        }
        if (this.v == null) {
            this.v = new AutoStatisticsMessageTypeHelper(this.F, this);
        }
        this.v.a();
    }

    @Override // com.bytedance.android.live.textmessage.api.IModelLifeCircle
    public void a() {
        if (this.d != null) {
            this.d.b(this);
            this.d.a(this);
        }
        WeakHandler weakHandler = this.F;
        if (weakHandler != null) {
            weakHandler.removeCallbacks(this.G);
            this.v.b();
        }
        Subject<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> subject = this.C;
        if (subject != null) {
            subject.onComplete();
        }
        this.p.clear();
    }

    @Override // com.bytedance.android.live.textmessage.i.b
    public Room z_() {
        return this.h;
    }
}
