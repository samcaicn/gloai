package com.bytedance.android.live.liveinteract.plantform.widgt;

import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.linkpk.a;
import com.bytedance.android.live.liveinteract.api.BaseLinkWidget;
import com.bytedance.android.live.liveinteract.plantform.a.h.c;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener;
import com.bytedance.android.live.liveinteract.plantform.base.IRtcLinkerService;
import com.bytedance.android.live.liveinteract.plantform.base.b;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorParamChangeListener;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorRtcManager;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcConfigInvocation;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcListener;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkInManager;
import com.bytedance.android.live.liveinteract.plantform.utils.AnchorALogUtils;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.room.e;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseEqualLinkWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\r\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\n\u0010+\u001a\u0004\u0018\u00010,H&J\n\u0010-\u001a\u0004\u0018\u00010.H&J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\b\u00103\u001a\u000200H\u0016J\b\u00104\u001a\u000200H\u0016J \u00105\u001a\u0002002\u0006\u00106\u001a\u0002072\u000e\u00108\u001a\n\u0018\u000109j\u0004\u0018\u0001`:H\u0016J\b\u0010;\u001a\u000200H\u0016J \u0010<\u001a\u0002002\u0006\u00106\u001a\u0002072\u000e\u00108\u001a\n\u0018\u000109j\u0004\u0018\u0001`:H\u0016J\u0012\u0010=\u001a\u0002002\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\b\u0010@\u001a\u000200H\u0016J\u0012\u0010A\u001a\u0002002\b\u0010B\u001a\u0004\u0018\u000102H\u0016J,\u0010C\u001a\u0002002\b\u0010B\u001a\u0004\u0018\u0001022\b\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020GH\u0016J,\u0010C\u001a\u0002002\b\u0010B\u001a\u0004\u0018\u0001022\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020GH\u0016J,\u0010K\u001a\u0002002\b\u0010B\u001a\u0004\u0018\u0001022\b\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020GH\u0016J,\u0010K\u001a\u0002002\b\u0010B\u001a\u0004\u0018\u0001022\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020GH\u0016J\u0012\u0010L\u001a\u0002002\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\u0016\u0010M\u001a\u0002002\f\u0010N\u001a\b\u0012\u0004\u0012\u00020P0OH\u0016J\u0012\u0010Q\u001a\u0002002\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\b\u0010R\u001a\u000200H\u0016J\u0018\u0010S\u001a\u0002002\u0006\u0010T\u001a\u0002072\u0006\u0010U\u001a\u000207H\u0016J\u001f\u0010V\u001a\u0002002\u0006\u0010W\u001a\u0002022\b\u0010X\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010YJ\u001f\u0010Z\u001a\u0002002\u0006\u0010W\u001a\u0002022\b\u0010X\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010YJ\"\u0010[\u001a\u0002002\b\u0010B\u001a\u0004\u0018\u0001022\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020GH\u0016J\b\u0010\\\u001a\u000200H\u0016J \u0010]\u001a\u0002002\u0006\u00106\u001a\u0002072\u000e\u00108\u001a\n\u0018\u000109j\u0004\u0018\u0001`:H\u0016J\b\u0010^\u001a\u000200H\u0016J\u0010\u0010_\u001a\u0002002\u0006\u0010`\u001a\u000207H\u0016J1\u0010a\u001a\u0002002\u000e\u0010b\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010c2\b\u0010d\u001a\u0004\u0018\u00010e2\b\u0010f\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0002\u0010hJ\u001a\u0010i\u001a\u0002002\b\u0010j\u001a\u0004\u0018\u0001022\u0006\u0010k\u001a\u000207H\u0016J\u0012\u0010l\u001a\u0002002\b\u0010m\u001a\u0004\u0018\u000102H\u0016J\u0012\u0010n\u001a\u0002002\b\u0010o\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010p\u001a\u000200H&R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\tR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006q"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseEqualLinkWidget;", "T", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$ILinkUserInfo;", "Lcom/bytedance/android/live/liveinteract/api/BaseLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcListener;", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkInListener;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcConfigInvocation;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "anchorParamChangeListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorParamChangeListener;", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "setDataHolder", "hasLeaveChannel", "", "getHasLeaveChannel", "()Z", "setHasLeaveChannel", "(Z)V", "isAnchor", "setAnchor", "linkInManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkInManager;", "getLinkInManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/LinkInManager;", "setLinkInManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/LinkInManager;)V", "mPushInfoCallback", "Lcom/bytedance/android/live/room/IInteractionFragment$PushInfoCallback;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "rtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "getRtcManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "setRtcManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;)V", "createLiveClient", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter;", "leaveChannel", "", "reqSrc", "", "onCreate", "onDestroy", "onEndFailed", "code", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onEndSuccess", "onError", "onFinishFailed", "throwable", "", "onFinishSuccess", "onFirstRemoteAudioFrame", "linkId", "onFirstRemoteVideoFrame", "surfaceView", "Landroid/view/SurfaceView;", "width", "", "height", "textureView", "Landroid/view/TextureView;", "onFirstRemoteVideoFrameRender", "onJoinFailed", "onJoinSuccess", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "onLeaveFailed", "onLeaveSuccess", "onPushStreamQuality", "videoBitrate", "audioBitrate", "onRemoteAudioMute", "interactId", "mute", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "onRemoteVideoMute", "onRemoteVideoSizeChanged", "onResume", "onStartFailed", "onStartSuccess", "onStreamDelay", "delayMs", "onTalkStateUpdated", "linkIds", "", "talkStates", "", "talkVolumes", "", "([Ljava/lang/String;[Z[I)V", "onUserLeaved", "linkInd", "reason", "onWarn", "msg", "setPushInfoCallback", "pushInfoCallback", "unloadModule", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseEqualLinkWidget<T extends h.c> extends BaseLinkWidget implements ILinkInListener, IRtcConfigInvocation, IRtcListener {
    private LinkInManager a;
    public Room b;
    private AnchorRtcManager c;
    private boolean d;
    private boolean e;
    private e.b f;
    private AnchorParamChangeListener g;
    private a h;

    public abstract b c();

    public abstract com.bytedance.android.livesdk.chatroom.g.e d();

    public abstract void g();

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onFinishFailed(Throwable throwable) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onFinishSuccess() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteAudioFrame(String linkId) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrame(String linkId, SurfaceView surfaceView, int width, int height) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrame(String linkId, TextureView textureView, int width, int height) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrameRender(String linkId, SurfaceView surfaceView, int width, int height) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrameRender(String linkId, TextureView textureView, int width, int height) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onRemoteAudioMute(String interactId, Boolean mute) {
        l.d(interactId, "interactId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onRemoteVideoMute(String interactId, Boolean mute) {
        l.d(interactId, "interactId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartSuccess() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStreamDelay(long delayMs) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onTalkStateUpdated(String[] linkIds, boolean[] talkStates, int[] talkVolumes) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onUserLeaved(String linkInd, long reason) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onWarn(String msg) {
    }

    public BaseEqualLinkWidget(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        this.h = aVar2;
    }

    /* renamed from: m, reason: from getter */
    public final a getH() {
        return this.h;
    }

    public final Room i() {
        Room room = this.b;
        if (room == null) {
            l.c("room");
        }
        return room;
    }

    /* renamed from: j, reason: from getter */
    public final AnchorRtcManager getC() {
        return this.c;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    public void onCreate() {
        super.onCreate();
        Object b = this.dataCenter.b("data_room", new Room());
        l.b(b, "dataCenter.get<Room>(Wid…nstant.DATA_ROOM, Room())");
        this.b = (Room) ZeusTransformUtils.preCheckCast(b, Room.class, "com.byted.broadcast.lite");
        Object b2 = this.dataCenter.b("data_is_anchor", false);
        l.b(b2, "dataCenter.get<Boolean>(…nt.DATA_IS_ANCHOR, false)");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.d = booleanValue;
        if (booleanValue) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            this.a = new LinkInManager(aVar, getScene());
            IRtcLinkerService a = IRtcLinkerService.a.a();
            this.c = a != null ? a.getB() : null;
            LinkInManager linkInManager = this.a;
            if (linkInManager != null) {
                linkInManager.a((ILinkInListener) ZeusTransformUtils.preCheckCast(this, ILinkInListener.class, "com.byted.broadcast.lite"));
            }
            LinkInManager linkInManager2 = this.a;
            if (linkInManager2 != null) {
                linkInManager2.a(this.h.e());
            }
            this.g = new AnchorParamChangeListener((IRtcManager) ZeusTransformUtils.preCheckCast(this.c, IRtcManager.class, "com.byted.broadcast.lite"));
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            if (aVar2 != null) {
                aVar2.b("data_interact_anchor_param_change", (Observer) ZeusTransformUtils.preCheckCast(this.g, Observer.class, "com.byted.broadcast.lite"));
            }
        }
        b c = c();
        if (c != null) {
            c.d();
        }
    }

    public void onResume() {
        super.onResume();
        if (this.d) {
            AnchorRtcManager anchorRtcManager = this.c;
            if (anchorRtcManager != null && anchorRtcManager.getI()) {
                anchorRtcManager.e();
            }
            b c = c();
            if (c != null) {
                c.i();
            }
        }
    }

    public void onDestroy() {
        LinkInManager linkInManager;
        super.onDestroy();
        AnchorRtcManager anchorRtcManager = this.c;
        if (anchorRtcManager != null) {
            anchorRtcManager.b((IRtcListener) ZeusTransformUtils.preCheckCast(this, IRtcListener.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this.g, Observer.class, "com.byted.broadcast.lite"));
        }
        if (!this.d || (linkInManager = this.a) == null) {
            return;
        }
        linkInManager.b((ILinkInListener) ZeusTransformUtils.preCheckCast(this, ILinkInListener.class, "com.byted.broadcast.lite"));
        linkInManager.a();
    }

    public final void b(String str) {
        l.d(str, "reqSrc");
        this.e = true;
        LinkInManager linkInManager = this.a;
        if (linkInManager != null) {
            linkInManager.a(this.h.e(), str);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onPushStreamQuality(long videoBitrate, long audioBitrate) {
        e.b bVar = this.f;
        if (bVar != null) {
            bVar.a(videoBitrate, audioBitrate);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndSuccess() {
        AnchorRtcManager anchorRtcManager = this.c;
        if (anchorRtcManager != null) {
            anchorRtcManager.a((IRtcListener) ZeusTransformUtils.preCheckCast(this, IRtcListener.class, "com.byted.broadcast.lite"));
        }
        g();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartFailed(long code, Exception exception) {
        b("rtc_start_error");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndFailed(long code, Exception exception) {
        AnchorALogUtils.a("error" + code);
        g();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onError(long code, Exception exception) {
        AnchorALogUtils.a("error" + code);
        b("rtc_error");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinSuccess(d<w> dVar) {
        l.d(dVar, "response");
        this.dataCenter.a("cmd_interact_state_change", new v(7));
        AnchorRtcManager anchorRtcManager = this.c;
        if (anchorRtcManager != null) {
            anchorRtcManager.a((IRtcListener) ZeusTransformUtils.preCheckCast(this, IRtcListener.class, "com.byted.broadcast.lite"));
        }
        AnchorRtcManager anchorRtcManager2 = this.c;
        if (anchorRtcManager2 != null) {
            AnchorRtcManager.a(anchorRtcManager2, d(), (IRtcConfigInvocation) ZeusTransformUtils.preCheckCast(this, IRtcConfigInvocation.class, "com.byted.broadcast.lite"), false, false, 12, null);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinFailed(Throwable throwable) {
        g();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onLeaveSuccess() {
        if (this.d) {
            AnchorRtcManager anchorRtcManager = this.c;
            if (anchorRtcManager != null && anchorRtcManager.getI()) {
                AnchorRtcManager anchorRtcManager2 = this.c;
                if (anchorRtcManager2 != null) {
                    anchorRtcManager2.d();
                    return;
                }
                return;
            }
            onEndSuccess();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onLeaveFailed(Throwable throwable) {
        onLeaveSuccess();
    }
}
