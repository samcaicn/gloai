package com.bytedance.android.live.liveinteract.interact.audience;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.n;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceAnchorKickOutDialog;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestApplyDialog;
import com.bytedance.android.live.liveinteract.interact.audience.log.InteractAudienceGuestLog;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.common.e;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: InteractAudienceGuestWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 92\u00020\u00012\u00020\u0002:\u000289B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001bJ\b\u0010&\u001a\u00020\rH\u0002J\b\u0010'\u001a\u00020$H\u0014J\b\u0010(\u001a\u00020$H\u0014J\u000e\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\rJ\u0010\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020\rH\u0016J\u0006\u0010-\u001a\u00020$J\u000e\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020\rJ\u0010\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020\rH\u0016J\u0010\u00102\u001a\u00020$2\u0006\u00103\u001a\u000204H\u0016J\u0012\u00105\u001a\u00020$2\b\u00106\u001a\u0004\u0018\u000107H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006:"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWindow;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkWindowContract$View;", "context", "Landroid/content/Context;", "presenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkWindowContract$Presenter;", "mCallback", "Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWindow$Callback;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkWindowContract$Presenter;Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWindow$Callback;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "hasAnim", "", "isAnchor", "isMicRoomHost", "()Z", "setMicRoomHost", "(Z)V", "isShowSendGift", "mCurrentUserIsBystander", "mDataCenter", "mDialog", "Landroidx/fragment/app/DialogFragment;", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mHostView", "Landroid/view/View;", "mOfflineStatus", "mOnlineContainer", "mOnlineName", "Landroid/widget/TextView;", "mSurfaceView", "getPresenter", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkWindowContract$Presenter;", "addSurfaceView", "", "surfaceView", "needNewLayout", "onAttachedToWindow", "onDetachedFromWindow", "setIsOpenSendGift", "isOpen", "setVisibility", "show", "startShowAnim", "updateCurrentUserRole", "currentUserIsBystander", "updatePlayerState", "online", "updateTicket", "count", "", "updateUserInfo", "playerInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Callback", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceGuestWindow extends FrameLayout implements n.b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f5450a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private View f5451b;

    /* renamed from: c, reason: collision with root package name */
    private View f5452c;
    private TextView d;
    private View e;
    private View f;
    private final com.bytedance.ies.sdk.widgets.a g;
    private boolean h;
    private boolean i;
    private boolean j;
    private Disposable k;
    private DialogFragment l;
    private boolean m;
    private boolean n;
    private final n.a o;
    private a p;

    /* compiled from: InteractAudienceGuestWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWindow$Callback;", "", "removeGuestWindow", "", "window", "Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWindow;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.b
    public void a(long j) {
    }

    public final void setIsOpenSendGift(boolean isOpen) {
    }

    /* renamed from: getPresenter, reason: from getter */
    public final n.a getO() {
        return this.o;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InteractAudienceGuestWindow(android.content.Context r3, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a r4, com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow.a r5, com.bytedance.ies.sdk.widgets.a r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.live.liveinteract.interact.audience.c$a> r0 = com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow.a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.live.liveinteract.interact.audience.c$a r5 = (com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow.a) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "presenter"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.o = r4
            r2.p = r5
            r2.g = r6
            r3 = 1
            r2.j = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow.<init>(android.content.Context, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n$a, com.bytedance.android.live.liveinteract.interact.audience.c$a, com.bytedance.ies.sdk.widgets.a):void");
    }

    /* compiled from: InteractAudienceGuestWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWindow$Companion;", "", "()V", "MAX_NAME_LEN", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    public final void setMicRoomHost(boolean z) {
        this.m = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Room room;
        super.onAttachedToWindow();
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_player_window, "layout", "ttlive_view_interact_player_window"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        this.f5452c = findViewById(ZeusTransformUtils.mapRes(R.id.offline_status, "id", "offline_status"));
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.online_name, "id", "online_name")), TextView.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        if (aVar != null && (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite")) != null && room.isThirdParty) {
            Object b2 = this.g.b("data_is_portrait", false);
            l.b(b2, "mDataCenter.get(WidgetCo….DATA_IS_PORTRAIT, false)");
            if (((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                TextView textView = this.d;
                if (textView != null) {
                    textView.setTextSize(9.0f);
                }
                UIUtils.updateLayoutMargin(findViewById(ZeusTransformUtils.mapRes(R.id.interact_info, "id", "interact_info")), ay.b(2), -3, ay.b(2), -3);
            }
        }
        this.f = findViewById(ZeusTransformUtils.mapRes(R.id.online_container, "id", "online_container"));
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_tv_host, "id", "ttlive_tv_host"));
        this.o.attach((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite"));
        a(true);
    }

    /* compiled from: InteractAudienceGuestWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            User a2 = InteractAudienceGuestWindow.this.getO().a();
            if (a2 != null) {
                IService a3 = com.bytedance.android.live.m.e.a(m.class);
                l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
                if (((m) ZeusTransformUtils.preCheckCast(a3, m.class, "com.byted.broadcast.lite")).isRecording()) {
                    IService a4 = com.bytedance.android.live.m.e.a(m.class);
                    l.b(a4, "ServiceManager.getServic…IRoomService::class.java)");
                    if (((m) ZeusTransformUtils.preCheckCast(a4, m.class, "com.byted.broadcast.lite")).isClearRecord()) {
                        return;
                    }
                }
                if (InteractAudienceGuestWindow.this.getO().e().i) {
                    com.bytedance.ies.sdk.widgets.a aVar = InteractAudienceGuestWindow.this.g;
                    if (aVar != null) {
                        aVar.a("cmd_show_user_profile", new UserProfileEvent(a2.getId()).setReportSource(PkFeedbackDialog.f4618c).setReportType("data_card_linked_audience").setClickUserPosition("pk_linked_audience").setShowSendGift(true));
                        return;
                    }
                    return;
                }
                InteractAudienceGuestWindow interactAudienceGuestWindow = InteractAudienceGuestWindow.this;
                com.bytedance.ies.sdk.widgets.a aVar2 = interactAudienceGuestWindow.g;
                Boolean bool = aVar2 != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null;
                if (bool == null) {
                    l.a();
                }
                interactAudienceGuestWindow.i = bool.booleanValue();
                if (InteractAudienceGuestWindow.this.i) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestWindow.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context, "context");
                    new InteractAudienceAnchorKickOutDialog(context, true, a2).show();
                    return;
                }
                InteractAudienceGuestLog interactAudienceGuestLog = InteractAudienceGuestLog.f5494a;
                String str = InteractAudienceGuestWindow.this.getO().d() ? "oneself" : "audience";
                String id = a2.getId();
                l.b(id, "user.id");
                interactAudienceGuestLog.a(str, id);
                if (InteractAudienceGuestWindow.this.getO().d()) {
                    com.bytedance.android.live.linkpk.d.h().t = "seat";
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestWindow.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context2, "context");
                    new InteractAudienceGuestApplyDialog(context2, InteractAudienceGuestWindow.this.g).show();
                    return;
                }
                if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                    com.bytedance.ies.sdk.widgets.a aVar3 = InteractAudienceGuestWindow.this.g;
                    if (aVar3 != null) {
                        aVar3.a("cmd_show_user_profile", new UserProfileEvent(a2.getId()).setReportSource(PkFeedbackDialog.f4618c).setReportType("data_card_linked_audience").setClickUserPosition("pk_linked_audience").setShowSendGift(true));
                        return;
                    }
                    return;
                }
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestWindow.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context3, "context");
                new InteractAudienceAnchorKickOutDialog(context3, false, a2).show();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Dialog dialog;
        DialogFragment dialogFragment;
        this.o.detach();
        this.p = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        DialogFragment dialogFragment2 = this.l;
        if (dialogFragment2 != null && (dialog = dialogFragment2.getDialog()) != null && dialog.isShowing() && (dialogFragment = this.l) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        this.l = (DialogFragment) ZeusTransformUtils.preCheckCast((Object) null, DialogFragment.class, "com.byted.broadcast.lite");
        super.onDetachedFromWindow();
    }

    public final void a(View view) {
        ViewParent parent;
        if (view == null) {
            return;
        }
        removeView(this.f5451b);
        view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.f5451b = view;
        if (view != null && (parent = view.getParent()) != null && ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(this.f5451b);
        }
        addView(this.f5451b, 0);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.b
    public void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        if (dVar != null) {
            User a2 = dVar.a();
            l.b(a2, "it.user");
            String realNickName = a2.getRealNickName();
            if ((realNickName != null ? realNickName.length() : 0) >= 5) {
                realNickName = l.a((String) ZeusTransformUtils.preCheckCast(realNickName != null ? realNickName.subSequence(0, 5) : null, String.class, "com.byted.broadcast.lite"), "...");
            }
            TextView textView = this.d;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(realNickName, CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (dVar.i) {
                View view = this.e;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                View view2 = this.e;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.m = dVar.i;
            if (!b() || ZeusTransformUtils.instanceOf(getChildAt(0), com.bytedance.android.live.liveinteract.widget.widget.d.class)) {
                return;
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            User a3 = dVar.a();
            l.b(a3, "it.user");
            a((View) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.widget.widget.d(context, a3), View.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.b
    public void a(boolean z) {
        View view = this.f5452c;
        if (view != null) {
            view.setVisibility(z ? 4 : 0);
        }
    }

    public final void b(boolean z) {
        this.h = z;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.b
    public void setVisibility(boolean show) {
        setVisibility(show ? 0 : 4);
    }

    public final void a() {
        if (this.n) {
            return;
        }
        this.n = true;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        l.b(duration, "animator");
        duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.b(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration.start();
    }

    /* compiled from: InteractAudienceGuestWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.d(valueAnimator, "animation");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            InteractAudienceGuestWindow.this.setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
        }
    }

    private final boolean b() {
        w a2;
        i a3 = i.a.a(i.b, (com.bytedance.ies.sdk.widgets.a) null, 0L, 3, (Object) null);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        if (room == null) {
            return false;
        }
        boolean z = room.getStreamType() == LiveMode.THIRD_PARTY;
        StreamUrlExtra streamUrlExtraSafely = room.getStreamUrlExtraSafely();
        l.b(streamUrlExtraSafely, "it.streamUrlExtraSafely");
        int height = streamUrlExtraSafely.getHeight();
        StreamUrlExtra streamUrlExtraSafely2 = room.getStreamUrlExtraSafely();
        l.b(streamUrlExtraSafely2, "it.streamUrlExtraSafely");
        return z && (height < streamUrlExtraSafely2.getWidth()) && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(room.getAudienceLinkOpt(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("1", CharSequence.class, "com.byted.broadcast.lite"));
    }
}
