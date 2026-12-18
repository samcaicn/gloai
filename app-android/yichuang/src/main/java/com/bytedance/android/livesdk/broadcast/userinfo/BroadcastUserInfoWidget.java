package com.bytedance.android.livesdk.broadcast.userinfo;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.j;
import com.bytedance.android.live.network.impl.utils.f;
import com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController;
import com.bytedance.android.livesdk.broadcast.userinfo.c;
import com.bytedance.android.livesdk.chatroom.utils.x;
import com.bytedance.android.livesdk.chatroom.widget.BaseUserInfoWidget;
import com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.bk;
import com.bytedance.android.livesdk.message.model.er;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.alog.middleware.ALogService;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: BroadcastUserInfoWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\bH\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bH\u0002J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0016J\u001f\u0010#\u001a\u00020\u001f2\u0010\u0010$\u001a\f\u0012\u0006\b\u0001\u0012\u00020&\u0018\u00010%H\u0016¢\u0006\u0002\u0010'J\u001f\u0010(\u001a\u00020\u001f2\u0010\u0010$\u001a\f\u0012\u0006\b\u0001\u0012\u00020&\u0018\u00010%H\u0016¢\u0006\u0002\u0010'J\u0012\u0010)\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020\u001fH\u0016J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u0010H\u0016J\b\u0010/\u001a\u00020\u001fH\u0002J\b\u00100\u001a\u00020\u001fH\u0002J\u0018\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\bH\u0002J\b\u00103\u001a\u00020\u001fH\u0014J\u0010\u00104\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\bH\u0002J\u0010\u00105\u001a\u00020\u001f2\u0006\u00106\u001a\u00020\u0010H\u0002J\u0012\u00107\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u000108H\u0016J\b\u00109\u001a\u00020\u001fH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/userinfo/BroadcastUserInfoWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/BaseUserInfoWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Lcom/bytedance/android/livesdk/broadcast/userinfo/LiveRoomUserInfoPresenter$IView;", "()V", "diggCountFlipperLayoutController", "Lcom/bytedance/android/livesdk/broadcast/userinfo/BroadcastDiggCountFlipperLayoutControllerImpl;", "lastRoomId", "", "mAnchorAvatarView", "Lcom/bytedance/lighten/loader/SmartImageView;", "getMAnchorAvatarView", "()Lcom/bytedance/lighten/loader/SmartImageView;", "mAnchorAvatarView$delegate", "Lkotlin/Lazy;", "mCurrentRoomTicketCount", "", "mLiveRoomUserInfoPresenter", "Lcom/bytedance/android/livesdk/broadcast/userinfo/LiveRoomUserInfoPresenter;", "mTvTicketCountLeft", "Landroid/widget/TextView;", "mTvTicketCountRight", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "totalDiggCount", "totalRoomFanTicketCount", "getDisplayCount", "", "ticketCount", "getLayoutId", "initDiggFlipperLayoutController", "", "flipType", "initUserInfo", "onClear", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "renderAnchorTabType", "anchorTabType", "renderFlipTicketAndDigg", "renderTicket", "setTicketCount", "res", "showAnchorProfile", "updateCurrentRoomTicketCount", "updateDiggCount", "diggCount", "updateFanTicket", "Lcom/bytedance/android/livesdk/message/model/UpdateFanTicketMessage;", "updateUserInfo", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BroadcastUserInfoWidget extends BaseUserInfoWidget implements c.a, g {
    private final kotlin.g b = h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
    private TextView c;
    private TextView d;
    private BroadcastDiggCountFlipperLayoutControllerImpl e;
    private d f;
    private int g;
    private c h;
    private long i;
    private int j;
    private long k;

    private final SmartImageView d() {
        return (SmartImageView) ZeusTransformUtils.preCheckCast(this.b.a(), SmartImageView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.BaseUserInfoWidget
    public void c() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    /* compiled from: BroadcastUserInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/lighten/loader/SmartImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<SmartImageView> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SmartImageView invoke() {
            return (SmartImageView) ZeusTransformUtils.preCheckCast(BroadcastUserInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.iv_anchor_avatar, "id", "iv_anchor_avatar")), SmartImageView.class, "com.byted.broadcast.lite");
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.open_broadcast_user_info_widget, "layout", "open_broadcast_user_info_widget");
    }

    public void a(Object[] objArr) {
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_number_left, "id", "ticket_number_left")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_number_right, "id", "ticket_number_right")), TextView.class, "com.byted.broadcast.lite");
    }

    private final void e() {
        if (this.a == null || this.dataCenter == null) {
            ALogService.eSafely(LiveRoomUserInfoWidget.a, "init user info failed; room=null");
            return;
        }
        c cVar = new c(this.a, this.dataCenter, true);
        this.h = cVar;
        if (cVar == null) {
            l.a();
        }
        cVar.a2((c.a) ZeusTransformUtils.preCheckCast(this, c.a.class, "com.byted.broadcast.lite"));
    }

    public void b(Object[] objArr) {
        d dVar = null;
        this.a = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        String str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_broadcast_avatar_url", ""), String.class, "com.byted.broadcast.lite");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || charSequence.length() == 0)) {
            x.a((ImageView) ZeusTransformUtils.preCheckCast(d(), ImageView.class, "com.byted.broadcast.lite"), ImageModel.genBy(str), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
        e();
        d dVar2 = (d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), d.class, "com.byted.broadcast.lite");
        if (dVar2 != null) {
            dVar2.a(MessageType.LIKE_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar2.a(MessageType.GIFT.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar2.a(MessageType.CONTROL.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar = dVar2;
        }
        this.f = dVar;
        long j = this.i;
        Room room = this.a;
        l.b(room, "mRoom");
        if (j != room.getRoomId()) {
            this.j = 0;
            this.k = 0L;
        }
        b(this.j);
        a(this.k);
        Room room2 = this.a;
        l.b(room2, "mRoom");
        this.i = room2.getRoomId();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (this.isViewValid) {
            if (ZeusTransformUtils.instanceOf(bVar2, bk.class)) {
                this.j = ((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).d;
                b(((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).d);
            }
            if (ZeusTransformUtils.instanceOf(bVar2, bb.class) && ((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).k() >= 0) {
                this.k = ((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).k();
                a(((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).k());
            }
            if (ZeusTransformUtils.instanceOf(bVar2, aa.class) && ((aa) ZeusTransformUtils.preCheckCast(bVar2, aa.class, "com.byted.broadcast.lite")).a() == 4) {
                au.a(TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((aa) ZeusTransformUtils.preCheckCast(bVar2, aa.class, "com.byted.broadcast.lite")).c(), CharSequence.class, "com.byted.broadcast.lite")) ? "你的直播间已被封禁" : ((aa) ZeusTransformUtils.preCheckCast(bVar2, aa.class, "com.byted.broadcast.lite")).c(), 1);
                this.dataCenter.a("cmd_open_lite_broadcast_baned", true);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.BaseUserInfoWidget
    public void b() {
        if (this.a != null) {
            b(this.a.diggCount);
        }
    }

    private final void b(int i) {
        BroadcastDiggCountFlipperLayoutControllerImpl broadcastDiggCountFlipperLayoutControllerImpl = this.e;
        if (broadcastDiggCountFlipperLayoutControllerImpl != null) {
            broadcastDiggCountFlipperLayoutControllerImpl.a(i);
        }
    }

    public void a_() {
        d dVar = this.f;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        BroadcastDiggCountFlipperLayoutControllerImpl broadcastDiggCountFlipperLayoutControllerImpl = this.e;
        if (broadcastDiggCountFlipperLayoutControllerImpl != null) {
            broadcastDiggCountFlipperLayoutControllerImpl.c();
        }
        this.e = (BroadcastDiggCountFlipperLayoutControllerImpl) ZeusTransformUtils.preCheckCast((Object) null, BroadcastDiggCountFlipperLayoutControllerImpl.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.broadcast.userinfo.c.a
    public void a(int i) {
        f();
    }

    private final void f() {
        j();
        a("flip");
    }

    /* compiled from: BroadcastUserInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/broadcast/userinfo/BroadcastUserInfoWidget$initDiggFlipperLayoutController$1", "Lcom/bytedance/android/livesdk/barrage/DiggCountFlipperLayoutController$Initializer;", "provideAnchorNewStyleCountView", "Landroid/view/View;", "provideAnchorNewStyleDescriptionView", "provideFlipperType", "", "provideNormalCountView", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements DiggCountFlipperLayoutController.a {
        final /* synthetic */ String b;

        @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a
        public View b() {
            return null;
        }

        a(String str) {
            this.b = str;
        }

        @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a
        /* renamed from: a, reason: from getter */
        public String getB() {
            return this.b;
        }

        @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a
        public View c() {
            return (View) ZeusTransformUtils.preCheckCast(BroadcastUserInfoWidget.this.c, View.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.barrage.DiggCountFlipperLayoutController.a
        public View d() {
            return (View) ZeusTransformUtils.preCheckCast(BroadcastUserInfoWidget.this.d, View.class, "com.byted.broadcast.lite");
        }
    }

    private final void a(String str) {
        BroadcastDiggCountFlipperLayoutControllerImpl broadcastDiggCountFlipperLayoutControllerImpl = new BroadcastDiggCountFlipperLayoutControllerImpl((DiggCountFlipperLayoutController.a) ZeusTransformUtils.preCheckCast(new a(str), DiggCountFlipperLayoutController.a.class, "com.byted.broadcast.lite"));
        this.e = broadcastDiggCountFlipperLayoutControllerImpl;
        if (broadcastDiggCountFlipperLayoutControllerImpl != null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            broadcastDiggCountFlipperLayoutControllerImpl.a(aVar);
        }
        BroadcastDiggCountFlipperLayoutControllerImpl broadcastDiggCountFlipperLayoutControllerImpl2 = this.e;
        if (broadcastDiggCountFlipperLayoutControllerImpl2 != null) {
            broadcastDiggCountFlipperLayoutControllerImpl2.b();
        }
    }

    public void q_() {
        BroadcastDiggCountFlipperLayoutControllerImpl broadcastDiggCountFlipperLayoutControllerImpl = this.e;
        if (broadcastDiggCountFlipperLayoutControllerImpl != null) {
            broadcastDiggCountFlipperLayoutControllerImpl.d();
        }
    }

    private final void j() {
        this.g = 0;
        a(0L);
    }

    private final void a(long j) {
        if (this.g > j) {
            return;
        }
        this.g = (int) j;
        a(ZeusTransformUtils.mapRes(R.string.ttlive_current_room_ticket_label, "string", "ttlive_current_room_ticket_label"), j);
    }

    @Override // com.bytedance.android.livesdk.broadcast.userinfo.c.a
    public void a(er erVar) {
        if (erVar != null && this.isViewValid) {
            if (erVar.c) {
                this.g = (int) erVar.b.longValue();
                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_current_room_ticket_label, "string", "ttlive_current_room_ticket_label");
                Long l = erVar.b;
                l.b(l, "message.count");
                a(mapRes, l.longValue());
                return;
            }
            Long l2 = erVar.b;
            l.b(l2, "message.count");
            a(l2.longValue());
        }
    }

    private final void a(int i, long j) {
        UIUtils.setText(this.c, (CharSequence) ZeusTransformUtils.preCheckCast(b(j), CharSequence.class, "com.byted.broadcast.lite"));
        UIUtils.setText(this.d, (CharSequence) ZeusTransformUtils.preCheckCast(this.context.getString(i, ""), CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final String b(long j) {
        f a2 = glide.a();
        l.b(a2, "TrialBroadcastHelper.getInstance()");
        return a2.b() ? "-" : j.f(j);
    }
}
