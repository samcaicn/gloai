package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bk;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: MinimalistStyleUserInfoWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001c\u001a\u00020\u000bH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u001f\u0010\u001f\u001a\u00020\u001e2\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u00020\u001e2\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0002\u0010#J\u0012\u0010%\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010(\u001a\u00020\u001eH\u0016J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020\u001eH\u0014J\u0010\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u000bH\u0002J\u0012\u0010/\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u000101H\u0002J\b\u00102\u001a\u00020\u001eH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\r\u0010\u0007R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0015\u0010\u0007R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/MinimalistStyleUserInfoWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/BaseUserInfoWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "mAnchorNameView", "Landroid/widget/TextView;", "getMAnchorNameView", "()Landroid/widget/TextView;", "mAnchorNameView$delegate", "Lkotlin/Lazy;", "mCurrentRoomTicketCount", "", "mTicketCount", "getMTicketCount", "mTicketCount$delegate", "mTicketCountLayout", "Landroid/widget/RelativeLayout;", "getMTicketCountLayout", "()Landroid/widget/RelativeLayout;", "mTicketCountLayout$delegate", "mTicketCountText", "getMTicketCountText", "mTicketCountText$delegate", "mUserCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "maxWidth", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "getLayoutId", "hideCountView", "", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "setShadowLayer", "radius", "", "showAnchorProfile", "updateDiggCount", "ticketCount", "updateTicketCountMargin", "userNameText", "", "updateUserInfo", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MinimalistStyleUserInfoWidget extends BaseUserInfoWidget implements com.ss.ugc.live.b.a.c.g {
    private com.bytedance.android.livesdk.user.f f;
    private com.ss.ugc.live.b.a.c.d g;
    private int h;
    private final kotlin.g b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
    private int i = 120;

    private final TextView d() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.b.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final TextView e() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.c.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final TextView f() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.d.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final RelativeLayout j() {
        return (RelativeLayout) ZeusTransformUtils.preCheckCast(this.e.a(), RelativeLayout.class, "com.byted.broadcast.lite");
    }

    /* compiled from: MinimalistStyleUserInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<TextView> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(MinimalistStyleUserInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_name, "id", "anchor_name")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: MinimalistStyleUserInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<TextView> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(MinimalistStyleUserInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_count_text, "id", "ticket_count_text")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: MinimalistStyleUserInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<TextView> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(MinimalistStyleUserInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_count, "id", "ticket_count")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: MinimalistStyleUserInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/RelativeLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<RelativeLayout> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RelativeLayout invoke() {
            return (RelativeLayout) ZeusTransformUtils.preCheckCast(MinimalistStyleUserInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_info_layout, "id", "ticket_info_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_user_info_minimalist_style, "layout", "ttlive_module_live_room_user_info_minimalist_style");
    }

    public void a(Object[] objArr) {
        d().setMaxWidth((int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i));
        d().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        a(6.0f);
    }

    /* compiled from: MinimalistStyleUserInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MinimalistStyleUserInfoWidget.this.c();
        }
    }

    public void b(Object[] objArr) {
        this.a = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.f = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_center"), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
        e().setText((CharSequence) ZeusTransformUtils.preCheckCast(" " + an.a(ZeusTransformUtils.mapRes(R.string.ttlive_current_room_digg_label_description, "string", "ttlive_current_room_digg_label_description")) + " ", CharSequence.class, "com.byted.broadcast.lite"));
        b();
        com.ss.ugc.live.b.a.c.d dVar = null;
        com.ss.ugc.live.b.a.c.d dVar2 = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar2 != null) {
            dVar2.a(MessageType.LIKE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
            dVar = dVar2;
        }
        this.g = dVar;
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bk.class) && this.isViewValid) {
            this.h = ((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).d;
            a(((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).d);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.BaseUserInfoWidget
    public void b() {
        String str;
        if (((IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite")) != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(" @");
            Room room = this.a;
            kotlin.jvm.internal.l.b(room, "mRoom");
            User owner = room.getOwner();
            kotlin.jvm.internal.l.b(owner, "mRoom.owner");
            sb.append(owner.getNickName());
            str = sb.toString();
        } else {
            str = null;
        }
        d().setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        a(str);
        this.h = this.a.diggCount;
        a(this.a.diggCount);
    }

    private final void a(String str) {
        if (d().getPaint().measureText(TextUtils.ellipsize((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), d().getPaint(), d().getMaxWidth(), TextUtils.TruncateAt.END).toString()) < d().getPaint().measureText(str)) {
            ae.d((View) ZeusTransformUtils.preCheckCast(j(), View.class, "com.byted.broadcast.lite"), (int) bs.b(this.context, bs.c(this.context, d().getPaint().measureText(r0.toString()) - d().getMaxWidth()) - 5));
            return;
        }
        ae.d((View) ZeusTransformUtils.preCheckCast(j(), View.class, "com.byted.broadcast.lite"), (int) bs.b(this.context, 0.0f));
    }

    private final void a(float f) {
        d().setShadowLayer(f, 0.0f, 0.0f, an.b(ZeusTransformUtils.mapRes(R.color.black, "color", "black")));
        e().setShadowLayer(f, 0.0f, 0.0f, an.b(ZeusTransformUtils.mapRes(R.color.black, "color", "black")));
        f().setShadowLayer(f, 0.0f, 0.0f, an.b(ZeusTransformUtils.mapRes(R.color.black, "color", "black")));
    }

    private final void a(int i) {
        f().setText((CharSequence) ZeusTransformUtils.preCheckCast(" " + com.bytedance.android.live.core.utils.j.f(i) + " ", CharSequence.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        com.ss.ugc.live.b.a.c.d dVar = this.g;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.BaseUserInfoWidget
    public void c() {
        Room room = this.a;
        kotlin.jvm.internal.l.b(room, "mRoom");
        User owner = room.getOwner();
        kotlin.jvm.internal.l.b(owner, "mRoom.owner");
        UserProfileEvent userProfileEvent = new UserProfileEvent(owner.getId());
        userProfileEvent.mSource = UserProfileEvent.SOURCE_ANCHOR_AVATAR;
        userProfileEvent.setClickUserPosition(UserProfileEvent.POSITION_OPEN_TOP_LEFT_ANCHOR);
        userProfileEvent.setReportType(UserProfileEvent.DATA_TYPE_CARD_ANCHOR);
        com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
    }
}
