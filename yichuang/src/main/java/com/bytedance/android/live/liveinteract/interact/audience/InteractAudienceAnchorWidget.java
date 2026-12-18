package com.bytedance.android.live.liveinteract.interact.audience;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.HandleInteractCallback;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.a;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractAnchorContext;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.g_.e;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ce;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.u;

/* compiled from: InteractAudienceAnchorWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ë\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u001f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u00062\u00020\u0007B\u0015\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010%\u001a\u00020\tH\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000eH\u0016J\n\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u0016H\u0016J\u0012\u0010,\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010.\u001a\u00020\u0016H\u0016J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000200H\u0016J\b\u00101\u001a\u00020\u0016H\u0016J\b\u00102\u001a\u00020\u0016H\u0014J\b\u00103\u001a\u00020\u0016H\u0016J\u0012\u00104\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u000eH\u0016J(\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u0016H\u0016J\b\u0010:\u001a\u00020\u001dH\u0016J\u0012\u0010;\u001a\u00020\u001d2\b\u0010-\u001a\u0004\u0018\u00010\u000eH\u0016J\"\u0010<\u001a\u00020'2\u0006\u00107\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u00010\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0016J\b\u0010=\u001a\u00020'H\u0002J\u0012\u0010>\u001a\u00020'2\b\u0010?\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010@\u001a\u00020'H\u0016J\b\u0010A\u001a\u00020'H\u0016J \u0010B\u001a\u00020'2\u0006\u0010C\u001a\u00020\u001b2\u000e\u0010D\u001a\n\u0018\u00010Ej\u0004\u0018\u0001`FH\u0016J\b\u0010G\u001a\u00020'H\u0016J \u0010H\u001a\u00020'2\u0006\u0010C\u001a\u00020\u001b2\u000e\u0010D\u001a\n\u0018\u00010Ej\u0004\u0018\u0001`FH\u0016J,\u0010I\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010\u000e2\b\u0010J\u001a\u0004\u0018\u00010K2\u0006\u0010L\u001a\u00020\u00162\u0006\u0010M\u001a\u00020\u0016H\u0016J\u001a\u0010N\u001a\u00020'2\u0006\u00107\u001a\u00020\u000e2\b\u0010O\u001a\u0004\u0018\u00010PH\u0016J\u0018\u0010Q\u001a\u00020'2\u0006\u00107\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020SH\u0016J\u0012\u0010T\u001a\u00020'2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\b\u0010W\u001a\u00020'H\u0016J\u001a\u0010X\u001a\u00020'2\u0006\u00107\u001a\u00020\u000e2\b\u0010O\u001a\u0004\u0018\u00010PH\u0016J\u0010\u0010Y\u001a\u00020'2\u0006\u00107\u001a\u00020\u000eH\u0016J\u0010\u0010Z\u001a\u00020'2\u0006\u0010U\u001a\u00020[H\u0016J\u0010\u0010\\u001a\u00020'2\u0006\u0010U\u001a\u00020[H\u0016J\b\u0010]\u001a\u00020'H\u0016J \u0010^\u001a\u00020'2\u0006\u0010C\u001a\u00020\u001b2\u000e\u0010D\u001a\n\u0018\u00010Ej\u0004\u0018\u0001`FH\u0016J\b\u0010_\u001a\u00020'H\u0016J\u001a\u0010`\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010a\u001a\u00020\u001bH\u0016J\u0010\u0010b\u001a\u00020'2\u0006\u0010c\u001a\u00020dH\u0016J\u0010\u0010e\u001a\u00020'2\u0006\u0010f\u001a\u00020\u0012H\u0016J\b\u0010g\u001a\u00020'H\u0016J\u0012\u0010h\u001a\u00020'2\b\u0010i\u001a\u0004\u0018\u00010jH\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006k"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceAnchorWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseAnchorLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/mixer/NormalStreamMixer$Querier;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAnchorService;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "videoClientFactory", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "lastUserId", "", "mDisposes", "Lio/reactivex/disposables/CompositeDisposable;", "mHandleInteractCallback", "Lcom/bytedance/android/live/liveinteract/api/HandleInteractCallback;", "mInfoCenter", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenterV2;", "mMaxPcu", "", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mReadWaitingListNum", "mStartTs", "", "mStopEngineNotFinish", "", "mUserCallback", "com/bytedance/android/live/liveinteract/interact/audience/InteractAudienceAnchorWidget$mUserCallback$1", "Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceAnchorWidget$mUserCallback$1;", "mWindowManager", "Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceVideoWindowManager;", "getVideoClientFactory", "()Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "createLiveClient", "finishInteract", "", "reqFrom", "getAnchorLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorLinkManager;", "getAudienceOnLineCount", "getGuestLinkType", "interactId", "getLayoutId", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getReadWaitingListNum", "getScene", "getSceneLayout", "getUserId", "invite", "roomId", "uid", "secUid", "layout", "isEngineOn", "isGuestForeground", "kickOut", "logAdminAllowedStatus", "onChanged", "kvData", "onCreate", "onDestroy", "onEndFailed", "code", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onEndSuccess", "onError", "onFirstRemoteVideoFrame", "textureView", "Landroid/view/TextureView;", "width", "height", "onInviteFailed", "throwable", "", "onInviteSuccess", "result", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onPause", "onPermitFailed", "onPermitSuccess", "onReceiveAutoJoin", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "onReceiveReply", "onResume", "onStartFailed", "onStartSuccess", "onUserLeaved", "reason", "permit", "user", "Lcom/bytedance/android/live/base/model/user/User;", "setEndSuccessCallback", "callback", "stopEngineNotFinish", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceAnchorWidget extends BaseAnchorLinkWidget<com.bytedance.android.live.liveinteract.plantform.model.d> implements Observer<com.bytedance.ies.sdk.widgets.d>, a.InterfaceC0120a, com.bytedance.android.live.liveinteract.plantform.a.d, g {

    /* renamed from: b, reason: collision with root package name */
    private v f5353b;

    /* renamed from: c, reason: collision with root package name */
    private d f5354c;
    private final CompositeDisposable d;
    private a e;
    private String f;
    private HandleInteractCallback g;
    private boolean h;
    private com.ss.ugc.live.b.a.c_.d i;
    private long j;
    private int k;
    private final e l;

    public int getScene() {
        return 4;
    }

    public int getSceneLayout() {
        return 1;
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InteractAudienceAnchorWidget(com.bytedance.android.livesdk.chatroom.g_.e r3, com.bytedance.android.live.linkpk.a r4) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.g_.e> r0 = com.bytedance.android.livesdk.chatroom.g_.e.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.chatroom.g_.e r3 = (com.bytedance.android.livesdk.chatroom.g_.e) r3
            java.lang.Class<com.bytedance.android.live.linkpk.a> r0 = com.bytedance.android.live.linkpk.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.live.linkpk.a r4 = (com.bytedance.android.live.linkpk.a) r4
            java.lang.String r0 = "videoClientFactory"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataHolder"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r4)
            r2.l = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.d = r3
            com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget$a r3 = new com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget$a
            r3.<init>()
            r2.e = r3
            java.lang.String r3 = ""
            r2.f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget.<init>(com.bytedance.android.livesdk.chatroom.g_.e, com.bytedance.android.live.linkpk.a):void");
    }

    /* compiled from: InteractAudienceAnchorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\"\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/InteractAudienceAnchorWidget$mUserCallback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$PlayerCallback;", "onOnlineListChanged", "", "list", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onUserStateChanged", "userId", "", "interactId", "foreground", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends h.d {
        a() {
        }

        public void onOnlineListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            InteractAudienceAnchorWidget.this.dataCenter.a("data_online_changed_list", new ArrayList((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")));
            w rtcManager = InteractAudienceAnchorWidget.this.getRtcManager();
            if (rtcManager != null) {
                rtcManager.f();
            }
            InteractAudienceAnchorWidget interactAudienceAnchorWidget = InteractAudienceAnchorWidget.this;
            interactAudienceAnchorWidget.k = Math.max(interactAudienceAnchorWidget.k, list2 != null ? list2.size() : 0);
        }

        public void onUserStateChanged(String userId, String interactId, boolean foreground) {
            l.d(userId, "userId");
            InteractAudienceAnchorWidget.this.getRtcManager().f();
        }
    }

    public void onCreate() {
        super.onCreate();
        getDataHolder().c(4);
        n a2 = j.a((Function0) ZeusTransformUtils.preCheckCast(b.f5356a, Function0.class, "com.byted.broadcast.lite"));
        InteractAnchorContext interactAnchorContext = (InteractAnchorContext) ZeusTransformUtils.preCheckCast(a2.c(), InteractAnchorContext.class, "com.byted.broadcast.lite");
        Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(a2.d(), Disposable.class, "com.byted.broadcast.lite");
        com.bytedance.live.datacontext.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(interactAnchorContext, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), "interact_anchor_service");
        interactAnchorContext.a().b(this);
        this.d.add(disposable);
        this.dataCenter.a("cmd_force_close_linkin", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("cmd_force_close_linkin_before_videotalk", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        getLinkUserCenter().a((h.b) ZeusTransformUtils.preCheckCast(this.e, h.b.class, "com.byted.broadcast.lite"));
        Room room = getRoom();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(viewGroup, FrameLayout.class, "com.byted.broadcast.lite");
        h hVar = (h) ZeusTransformUtils.preCheckCast(this.f5353b, h.class, "com.byted.broadcast.lite");
        Context context = this.context;
        if (context != null) {
            d dVar = new d(room, true, frameLayout, hVar, (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
            this.f5354c = dVar;
            if (dVar == null) {
                l.c("mWindowManager");
            }
            dVar.a(this.dataCenter);
            d dVar2 = this.f5354c;
            if (dVar2 == null) {
                l.c("mWindowManager");
            }
            dVar2.a(false);
            if (!com.bytedance.android.live.linkpk.d.h().s) {
                SettingKey settingKey = LiveSettingKeys.LIVE_INTIMATE_CHAT_USE_NEW_PANEL;
                l.b(settingKey, "LiveSettingKeys.LIVE_INTIMATE_CHAT_USE_NEW_PANEL");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_open_success, "string", "ttlive_live_interact_open_success"), 1);
                }
            }
            com.bytedance.android.live.linkpk.d.h().s = false;
            com.ss.ugc.live.b.a.c_.d dVar3 = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
            this.i = dVar3;
            if (dVar3 != null) {
                dVar3.a(MessageType.LINKER.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            }
            this.j = System.currentTimeMillis();
            return;
        }
        throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
    }

    /* compiled from: InteractAudienceAnchorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/interact/audience/context/InteractAnchorContext;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<InteractAnchorContext> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f5356a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InteractAnchorContext invoke() {
            return new InteractAnchorContext();
        }
    }

    public void onResume() {
        super.onResume();
        if (getRtcManager().g()) {
            getRtcManager().b();
            getLinkUserCenter().h();
        }
    }

    public void onPause() {
        if (getRtcManager().g()) {
            getRtcManager().c();
            getLinkUserCenter().g();
        }
        super.onPause();
    }

    public void onDestroy() {
        InteractAudienceAnchorLog.f5395a.a(this.j, this.k);
        com.ss.ugc.live.b.a.c_.d dVar = this.i;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        super.onDestroy();
        this.d.dispose();
        d dVar2 = this.f5354c;
        if (dVar2 == null) {
            l.c("mWindowManager");
        }
        dVar2.c();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        e();
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.v(15));
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 0);
    }

    private final void e() {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            Object b2 = aVar.b("data_talk_room_admin_allowed_flag", false);
            l.b(b2, "it.get(WidgetConstant.DA…DMIN_ALLOWED_FLAG, false)");
            if (((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.ev;
                l.b(cVar, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
                Object value = cVar.getValue();
                l.b(value, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
                com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a("interact_chat", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                aVar.a("data_talk_room_admin_allowed_flag", false);
            }
        }
    }

    public void onPermitSuccess(String uid) {
        l.d(uid, "uid");
        super.onPermitSuccess(uid);
    }

    public void onPermitFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
        super.onPermitFailed(uid, throwable);
        if (ZeusTransformUtils.instanceOf(throwable, com.bytedance.android.live.base.c_.b.class)) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        }
    }

    public void onInviteSuccess(String str, o oVar) {
        l.d(str, "uid");
        l.d(oVar, "result");
        super.onInviteSuccess(str, oVar);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_invite_toast, "string", "ttlive_interact_video_talk_invite_toast"));
    }

    public void onInviteFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
        super.onInviteFailed(uid, throwable);
        if (ZeusTransformUtils.instanceOf(throwable, com.bytedance.android.live.base.c_.b.class)) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        }
    }

    public void onStartSuccess() {
        Boolean bool;
        super.onStartSuccess();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            a.i i = getRtcManager().i();
            aVar.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.event.b(true, i != null ? i.name() : null));
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        boolean z = false;
        if (aVar2 != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) != null) {
            z = bool.booleanValue();
        }
        LinkControlWidget.b("normal", z);
    }

    public void onStartFailed(long code, Exception exception) {
        super.onStartFailed(code, exception);
        au.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_permit_error, "string", "ttlive_live_interact_list_permit_error"));
    }

    public void onFirstRemoteVideoFrame(String interactId, TextureView textureView, int width, int height) {
        String str;
        super.onFirstRemoteVideoFrame(interactId, textureView, width, height);
        v vVar = this.f5353b;
        if (vVar == null || (str = vVar.l(interactId)) == null) {
            str = "";
        }
        this.f = str;
        d dVar = this.f5354c;
        if (dVar == null) {
            l.c("mWindowManager");
        }
        dVar.a(interactId, (View) ZeusTransformUtils.preCheckCast(textureView, View.class, "com.byted.broadcast.lite"), width, height);
    }

    public void onEndSuccess() {
        if (this.h) {
            this.h = false;
            HandleInteractCallback handleInteractCallback = this.g;
            if (handleInteractCallback != null) {
                handleInteractCallback.a();
                return;
            }
            return;
        }
        super.onEndSuccess();
    }

    public void onEndFailed(long code, Exception exception) {
        if (this.h) {
            this.h = false;
            HandleInteractCallback handleInteractCallback = this.g;
            if (handleInteractCallback != null) {
                handleInteractCallback.a(2);
                return;
            }
            return;
        }
        super.onEndFailed(code, exception);
    }

    public void onError(long code, Exception exception) {
        super.onError(code, exception);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_unrecoverable_error_happened, "string", "ttlive_live_interact_unrecoverable_error_happened"));
    }

    public void onUserLeaved(String interactId, long reason) {
        super.onUserLeaved(interactId, reason);
        if (interactId != null) {
            v vVar = this.f5353b;
            if (vVar != null) {
                vVar.a(interactId);
            }
            d dVar = this.f5354c;
            if (dVar == null) {
                l.c("mWindowManager");
            }
            dVar.onUserLeaved("", interactId);
        }
    }

    public void onReceiveReply(ca caVar) {
        l.d(caVar, "message");
        super.onReceiveReply(caVar);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_interact_radio, "layout", "ttlive_view_live_interact_radio");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.a.InterfaceC0120a
    public boolean a(String str) {
        v vVar = this.f5353b;
        if (vVar != null) {
            return vVar.h(str);
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.a.InterfaceC0120a
    public int b(String str) {
        v vVar = this.f5353b;
        if (vVar != null) {
            return vVar.i(str);
        }
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.a.InterfaceC0120a
    public String c(String str) {
        User b2;
        String id;
        v vVar = this.f5353b;
        return (vVar == null || (b2 = vVar.b(str)) == null || (id = b2.getId()) == null) ? "" : id;
    }

    public h<com.bytedance.android.live.liveinteract.plantform.model.d> getLinkUserCenter() {
        if (this.f5353b == null) {
            Room room = getRoom();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            this.f5353b = new v(room, aVar, 4);
        }
        v vVar = this.f5353b;
        if (vVar != null) {
            return (h) ZeusTransformUtils.preCheckCast(vVar, h.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2");
    }

    public com.bytedance.android.live.liveinteract.plantform.d.b a() {
        return getLinkManager();
    }

    /* renamed from: createLiveClient, reason: from getter */
    public e getL() {
        return this.l;
    }

    public void updateConfig(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        a.l lVar;
        com.ss.avframework.livestreamv2.c_.b_.e_.b a2;
        com.ss.avframework.livestreamv2.c_.b_.e_.b i;
        com.ss.avframework.livestreamv2.c_.b_.e_.b h;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a3;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a4;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a5;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a6;
        com.ss.avframework.livestreamv2.c_.b_.e_.a d;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a7;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a8;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a9;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a10;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a11;
        if (getRtcManager().j()) {
            lVar = a.l.e;
        } else {
            lVar = a.l.d;
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.a aVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.a(lVar, (a.InterfaceC0120a) ZeusTransformUtils.preCheckCast(this, a.InterfaceC0120a.class, "com.byted.broadcast.lite"));
        if (bVar != null && (a2 = bVar.a((b.g) ZeusTransformUtils.preCheckCast(aVar, b.g.class, "com.byted.broadcast.lite"))) != null && (i = a2.i("#1F212C")) != null && (h = i.h(getRoom().getStreamUrl().getRtmpPushUrl())) != null && (a3 = h.a(this.context)) != null && (a4 = a3.a(lVar)) != null && (a5 = a4.a(a.e.b)) != null && (a6 = a5.a(a.d.a)) != null && (d = a6.d(1)) != null && (a7 = d.a(a.m.b)) != null && (a8 = a7.a(1000)) != null && (a9 = a8.a(a.h.b)) != null && (a10 = a9.a(1000)) != null && (a11 = a10.a(true)) != null) {
            a11.b(1000);
        }
        aVar.a((com.ss.avframework.livestreamv2.c_.b_.e_.a) ZeusTransformUtils.preCheckCast(bVar, com.ss.avframework.livestreamv2.c_.b_.e_.a.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar != null) {
            String a2 = dVar.a();
            int hashCode = a2.hashCode();
            if (hashCode == -95319361) {
                if (a2.equals("cmd_force_close_linkin")) {
                    finish(getLayout(), "forbidden_notice");
                }
            } else if (hashCode == 1715701863 && a2.equals("cmd_force_close_linkin_before_videotalk")) {
                finish(getLayout(), "stop_intimate_before_big_party");
            }
        }
    }

    public void a(long j, String str, String str2, int i) {
        l.d(str, "uid");
        l.d(str2, "secUid");
        getLinkManager().a(j, str, str2, i);
    }

    public void permit(User user) {
        l.d(user, "user");
        super.permit(user);
    }

    public void d(String str) {
        l.d(str, "reqFrom");
        this.dataCenter.a("data_interact_number_dot_show", "");
        finish(getLayout(), str);
        e();
    }

    public boolean b() {
        return getRtcManager().g();
    }

    public void a(String str, String str2, String str3) {
        l.d(str, "uid");
        l.d(str3, "reqFrom");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            str3 = "anchor_stop_normal";
        }
        getLinkManager().a(str, str2, str3);
    }

    public void onReceiveAutoJoin(ca caVar) {
        l.d(caVar, "message");
        super.onReceiveAutoJoin(caVar);
        User user = new User();
        user.setId(caVar.x);
        user.setSecUid(caVar.x);
        permit(user);
    }

    public void a(HandleInteractCallback handleInteractCallback) {
        HandleInteractCallback handleInteractCallback2 = (HandleInteractCallback) ZeusTransformUtils.wrapperContextForParams(handleInteractCallback, HandleInteractCallback.class, "com.byted.broadcast.lite");
        l.d(handleInteractCallback2, "callback");
        this.g = handleInteractCallback2;
    }

    public int c() {
        v vVar = this.f5353b;
        if (vVar != null) {
            return vVar.i();
        }
        return 0;
    }

    public void d() {
        this.h = true;
        getRtcManager().a();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        String str;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        if (!ZeusTransformUtils.instanceOf(bVar2, ce.class)) {
            if (ZeusTransformUtils.instanceOf(bVar2, ch.class) && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a == 23) {
                d dVar = this.f5354c;
                if (dVar == null) {
                    l.c("mWindowManager");
                }
                dVar.a((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (((ce) ZeusTransformUtils.preCheckCast(bVar2, ce.class, "com.byted.broadcast.lite")).a == 3) {
            ce.b bVar3 = ((ce) ZeusTransformUtils.preCheckCast(bVar2, ce.class, "com.byted.broadcast.lite")).d;
            au.a(bVar3 != null ? bVar3.b : null);
            if (bVar3 == null || (str = bVar3.a) == null) {
                str = "";
            }
            a(str, "", "msequence_msg");
            d dVar2 = this.f5354c;
            if (dVar2 == null) {
                l.c("mWindowManager");
            }
            if (dVar2 != null) {
                dVar2.b(str);
            }
        }
    }
}
