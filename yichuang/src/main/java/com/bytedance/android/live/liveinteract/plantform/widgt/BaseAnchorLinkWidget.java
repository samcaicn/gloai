package com.bytedance.android.live.liveinteract.plantform.widgt;

import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.a;
import com.bytedance.android.live.linkpk.d;
import com.bytedance.android.live.liveinteract.api.BaseLinkWidget;
import com.bytedance.android.live.liveinteract.plantform.a.h.c;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorParamChangeListener;
import com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener;
import com.bytedance.android.live.liveinteract.plantform.core.IAnchorLinkListener;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcListener;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcManager;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.utils.InteractALogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.room.e;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.avframework.livestreamv2.c_.b_.e_.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseAnchorLinkWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020 H\u0002J\b\u00101\u001a\u000202H&J\u0016\u00103\u001a\u00020/2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00104\u001a\u00020\fJ\u000e\u00105\u001a\b\u0012\u0004\u0012\u00028\u000006H&J\b\u00107\u001a\u00020\u0011H&J\b\u00108\u001a\u00020/H\u0016J\b\u00109\u001a\u00020/H\u0016J \u0010:\u001a\u00020/2\u0006\u0010;\u001a\u00020<2\u000e\u0010=\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?H\u0016J\b\u0010@\u001a\u00020/H\u0016J \u0010A\u001a\u00020/2\u0006\u0010;\u001a\u00020<2\u000e\u0010=\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?H\u0016J\u0012\u0010B\u001a\u00020/2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010E\u001a\u00020/H\u0016J\u0012\u0010F\u001a\u00020/2\b\u0010G\u001a\u0004\u0018\u00010\fH\u0016J,\u0010H\u001a\u00020/2\b\u0010G\u001a\u0004\u0018\u00010\f2\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u0011H\u0016J,\u0010H\u001a\u00020/2\b\u0010G\u001a\u0004\u0018\u00010\f2\b\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u0011H\u0016J,\u0010O\u001a\u00020/2\b\u0010G\u001a\u0004\u0018\u00010\f2\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u0011H\u0016J,\u0010O\u001a\u00020/2\b\u0010G\u001a\u0004\u0018\u00010\f2\b\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u0011H\u0016J\u001a\u0010P\u001a\u00020/2\u0006\u0010Q\u001a\u00020\f2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0018\u0010R\u001a\u00020/2\u0006\u0010Q\u001a\u00020\f2\u0006\u0010S\u001a\u00020TH\u0016J\u0012\u0010U\u001a\u00020/2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0016\u0010V\u001a\u00020/2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0XH\u0016J\u001a\u0010Z\u001a\u00020/2\u0006\u0010Q\u001a\u00020\f2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0010\u0010[\u001a\u00020/2\u0006\u0010Q\u001a\u00020\fH\u0016J\u0012\u0010\\u001a\u00020/2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010]\u001a\u00020/H\u0016J\u001a\u0010^\u001a\u00020/2\u0006\u0010Q\u001a\u00020\f2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0010\u0010_\u001a\u00020/2\u0006\u0010Q\u001a\u00020\fH\u0016J\u0018\u0010`\u001a\u00020/2\u0006\u0010a\u001a\u00020<2\u0006\u0010b\u001a\u00020<H\u0016J\u0010\u0010c\u001a\u00020/2\u0006\u0010d\u001a\u00020eH\u0016J\u0010\u0010f\u001a\u00020/2\u0006\u0010d\u001a\u00020eH\u0016J\u0010\u0010g\u001a\u00020/2\u0006\u0010d\u001a\u00020hH\u0016J\u0010\u0010i\u001a\u00020/2\u0006\u0010d\u001a\u00020eH\u0016J\u001f\u0010j\u001a\u00020/2\u0006\u0010k\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0002\u0010nJ\u001f\u0010o\u001a\u00020/2\u0006\u0010k\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0002\u0010nJ\"\u0010p\u001a\u00020/2\b\u0010G\u001a\u0004\u0018\u00010\f2\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u0011H\u0016J \u0010q\u001a\u00020/2\u0006\u0010;\u001a\u00020<2\u000e\u0010=\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?H\u0016J\b\u0010r\u001a\u00020/H\u0016J\u0010\u0010s\u001a\u00020/2\u0006\u0010t\u001a\u00020<H\u0016J1\u0010u\u001a\u00020/2\u000e\u0010v\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010w2\b\u0010x\u001a\u0004\u0018\u00010y2\b\u0010z\u001a\u0004\u0018\u00010{H\u0016¢\u0006\u0002\u0010|J\u0010\u0010}\u001a\u00020/2\u0006\u0010k\u001a\u00020\fH\u0016J\u001a\u0010~\u001a\u00020/2\b\u0010k\u001a\u0004\u0018\u00010\f2\u0006\u0010\u007f\u001a\u00020<H\u0016J\u0014\u0010\u0080\u0001\u001a\u00020/2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\fH\u0016J\u0011\u0010\u0082\u0001\u001a\u00020/2\u0006\u00100\u001a\u00020 H\u0016J\u0014\u0010\u0083\u0001\u001a\u00020/2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001dH\u0016J\u0015\u0010\u0085\u0001\u001a\u00020/2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001H&R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\bR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006\u0088\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseAnchorLinkWidget;", "T", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$ILinkUserInfo;", "Lcom/bytedance/android/live/liveinteract/api/BaseLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcListener;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IAnchorLinkListener;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "anchorParamChangeListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorParamChangeListener;", "currentAudienceId", "", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "setDataHolder", "layout", "", "getLayout", "()I", "setLayout", "(I)V", "linkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorLinkManager;", "getLinkManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorLinkManager;", "setLinkManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorLinkManager;)V", "mPushInfoCallback", "Lcom/bytedance/android/live/room/IInteractionFragment$PushInfoCallback;", "permittingUsers", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/base/model/user/User;", "Lkotlin/collections/ArrayList;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "rtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/RtcManager;", "getRtcManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/RtcManager;", "setRtcManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/RtcManager;)V", "addPermittingUser", "", "user", "createLiveClient", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "finish", "requestFrom", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getSceneLayout", "onCreate", "onDestroy", "onEndFailed", "code", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onEndSuccess", "onError", "onFinishFailed", "throwable", "", "onFinishSuccess", "onFirstRemoteAudioFrame", "linkId", "onFirstRemoteVideoFrame", "surfaceView", "Landroid/view/SurfaceView;", "width", "height", "textureView", "Landroid/view/TextureView;", "onFirstRemoteVideoFrameRender", "onInviteFailed", "uid", "onInviteSuccess", "result", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "onJoinFailed", "onJoinSuccess", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "onKickOutFailed", "onKickOutSuccess", "onLeaveFailed", "onLeaveSuccess", "onPermitFailed", "onPermitSuccess", "onPushStreamQuality", "videoBitrate", "audioBitrate", "onReceiveAgreeAdminFirstInvite", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "onReceiveAutoJoin", "onReceiveLinkMicGuide", "Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage;", "onReceiveReply", "onRemoteAudioMute", "interactId", "mute", "", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "onRemoteVideoMute", "onRemoteVideoSizeChanged", "onStartFailed", "onStartSuccess", "onStreamDelay", "delayMs", "onTalkStateUpdated", "linkIds", "", "talkStates", "", "talkVolumes", "", "([Ljava/lang/String;[Z[I)V", "onUserJoined", "onUserLeaved", "reason", "onWarn", "msg", "permit", "setPushInfoCallback", "pushInfoCallback", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseAnchorLinkWidget<T extends h.c> extends BaseLinkWidget implements IAnchorLinkListener, IRtcListener {
    private AnchorParamChangeListener anchorParamChangeListener;
    private String currentAudienceId;
    private a dataHolder;
    private int layout;
    public AnchorLinkManager linkManager;
    private e.b mPushInfoCallback;
    private ArrayList<User> permittingUsers;
    public Room room;
    public RtcManager rtcManager;

    public abstract com.bytedance.android.livesdk.chatroom.g_.e createLiveClient();

    public abstract h<T> getLinkUserCenter();

    public abstract int getSceneLayout();

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteAudioFrame(String linkId) {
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

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onInviteFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onInviteSuccess(String str, o oVar) {
        l.d(str, "uid");
        l.d(oVar, "result");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinFailed(Throwable throwable) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onKickOutFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onKickOutSuccess(String uid) {
        l.d(uid, "uid");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onLeaveFailed(Throwable throwable) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onLeaveSuccess() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onPermitFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onPermitSuccess(String uid) {
        l.d(uid, "uid");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveAutoJoin(ca caVar) {
        l.d(caVar, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveLinkMicGuide(bz bzVar) {
        l.d(bzVar, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onRemoteAudioMute(String interactId, Boolean mute) {
        l.d(interactId, "interactId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onRemoteVideoMute(String interactId, Boolean mute) {
        l.d(interactId, "interactId");
    }

    public void onRemoteVideoSizeChanged(String linkId, int width, int height) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStreamDelay(long delayMs) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onTalkStateUpdated(String[] linkIds, boolean[] talkStates, int[] talkVolumes) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onUserJoined(String interactId) {
        l.d(interactId, "interactId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onWarn(String msg) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcConfigInvocation
    public abstract void updateConfig(b bVar);

    public BaseAnchorLinkWidget(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        this.dataHolder = aVar2;
        this.currentAudienceId = "";
        this.permittingUsers = new ArrayList<>();
    }

    public final a getDataHolder() {
        return this.dataHolder;
    }

    public final void setDataHolder(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "<set-?>");
        this.dataHolder = aVar2;
    }

    public final Room getRoom() {
        Room room = this.room;
        if (room == null) {
            l.c("room");
        }
        return room;
    }

    public final void setRoom(Room room) {
        l.d(room, "<set-?>");
        this.room = room;
    }

    public final AnchorLinkManager getLinkManager() {
        AnchorLinkManager anchorLinkManager = this.linkManager;
        if (anchorLinkManager == null) {
            l.c("linkManager");
        }
        return anchorLinkManager;
    }

    public final void setLinkManager(AnchorLinkManager anchorLinkManager) {
        l.d(anchorLinkManager, "<set-?>");
        this.linkManager = anchorLinkManager;
    }

    public final RtcManager getRtcManager() {
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager == null) {
            l.c("rtcManager");
        }
        return rtcManager;
    }

    public final void setRtcManager(RtcManager rtcManager) {
        l.d(rtcManager, "<set-?>");
        this.rtcManager = rtcManager;
    }

    public final int getLayout() {
        return this.layout;
    }

    public final void setLayout(int i) {
        this.layout = i;
    }

    public void onCreate() {
        super.onCreate();
        Object b = this.dataCenter.b("data_room", new Room());
        l.b(b, "dataCenter.get<Room>(Wid…nstant.DATA_ROOM, Room())");
        this.room = (Room) ZeusTransformUtils.preCheckCast(b, Room.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        AnchorLinkManager anchorLinkManager = new AnchorLinkManager(aVar, this.dataHolder);
        this.linkManager = anchorLinkManager;
        if (anchorLinkManager == null) {
            l.c("linkManager");
        }
        anchorLinkManager.a();
        Room room = this.room;
        if (room == null) {
            l.c("room");
        }
        this.rtcManager = new RtcManager(room, this.dataHolder, null, true);
        this.layout = getSceneLayout();
        getLinkUserCenter().a();
        AnchorLinkManager anchorLinkManager2 = this.linkManager;
        if (anchorLinkManager2 == null) {
            l.c("linkManager");
        }
        anchorLinkManager2.a((IAdminLinkListener) ZeusTransformUtils.preCheckCast(this, IAdminLinkListener.class, "com.byted.broadcast.lite"));
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager == null) {
            l.c("rtcManager");
        }
        this.anchorParamChangeListener = new AnchorParamChangeListener((IRtcManager) ZeusTransformUtils.preCheckCast(rtcManager, IRtcManager.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.b("data_interact_anchor_param_change", (Observer) ZeusTransformUtils.preCheckCast(this.anchorParamChangeListener, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this.anchorParamChangeListener, Observer.class, "com.byted.broadcast.lite"));
        }
        getLinkUserCenter().b();
        AnchorLinkManager anchorLinkManager = this.linkManager;
        if (anchorLinkManager == null) {
            l.c("linkManager");
        }
        anchorLinkManager.b((IAdminLinkListener) ZeusTransformUtils.preCheckCast(this, IAdminLinkListener.class, "com.byted.broadcast.lite"));
        AnchorLinkManager anchorLinkManager2 = this.linkManager;
        if (anchorLinkManager2 == null) {
            l.c("linkManager");
        }
        anchorLinkManager2.d();
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager == null) {
            l.c("rtcManager");
        }
        if (rtcManager.getI()) {
            RtcManager rtcManager2 = this.rtcManager;
            if (rtcManager2 == null) {
                l.c("rtcManager");
            }
            rtcManager2.a();
        }
        RtcManager rtcManager3 = this.rtcManager;
        if (rtcManager3 == null) {
            l.c("rtcManager");
        }
        rtcManager3.e();
        d.h().a(false);
    }

    public void setPushInfoCallback(e.b bVar) {
        this.mPushInfoCallback = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
    }

    public void permit(User user) {
        l.d(user, "user");
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager == null) {
            l.c("rtcManager");
        }
        if (!rtcManager.getI()) {
            addPermittingUser(user);
            AnchorLinkManager anchorLinkManager = this.linkManager;
            if (anchorLinkManager == null) {
                l.c("linkManager");
            }
            anchorLinkManager.b();
            return;
        }
        AnchorLinkManager anchorLinkManager2 = this.linkManager;
        if (anchorLinkManager2 == null) {
            l.c("linkManager");
        }
        String id = user.getId();
        l.b(id, "user.id");
        String secUid = user.getSecUid();
        l.b(secUid, "user.secUid");
        anchorLinkManager2.a(id, secUid);
    }

    public final void finish(int layout, String requestFrom) {
        l.d(requestFrom, "requestFrom");
        AnchorLinkManager anchorLinkManager = this.linkManager;
        if (anchorLinkManager == null) {
            l.c("linkManager");
        }
        anchorLinkManager.a(layout, requestFrom);
        this.permittingUsers.clear();
    }

    private final void addPermittingUser(User user) {
        Object obj;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.permittingUsers, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            User user2 = (User) ZeusTransformUtils.preCheckCast(obj, User.class, "com.byted.broadcast.lite");
            if (l.a(user2.getId(), user.getId()) && l.a(user2.getSecUid(), user.getSecUid())) {
                break;
            }
        }
        User user3 = (User) ZeusTransformUtils.preCheckCast(obj, User.class, "com.byted.broadcast.lite");
        if (user3 != null) {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "user already in permitting list " + user3.getId());
            return;
        }
        this.permittingUsers.add(user);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onPushStreamQuality(long videoBitrate, long audioBitrate) {
        e.b bVar = this.mPushInfoCallback;
        if (bVar == null || bVar == null) {
            return;
        }
        bVar.a(videoBitrate, audioBitrate);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartSuccess() {
        InteractALogUtils.a("start engine success");
        Iterator<User> it = this.permittingUsers.iterator();
        while (it.hasNext()) {
            User user = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
            AnchorLinkManager anchorLinkManager = this.linkManager;
            if (anchorLinkManager == null) {
                l.c("linkManager");
            }
            l.b(user, "user");
            String id = user.getId();
            l.b(id, "user.id");
            String secUid = user.getSecUid();
            l.b(secUid, "user.secUid");
            anchorLinkManager.a(id, secUid);
        }
        this.permittingUsers.clear();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onUserLeaved(String interactId, long reason) {
        User a;
        String id;
        User a2;
        if (reason == 1) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LINK_INTERACT_AUDIENCE_OPT_ENABLE;
            l.b(settingKey, "LiveConfigSettingKeys.LI…ERACT_AUDIENCE_OPT_ENABLE");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…AUDIENCE_OPT_ENABLE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                String str = "";
                T a3 = getLinkUserCenter().a("", interactId);
                if (a3 != null && (a2 = a3.a()) != null) {
                    AnchorLinkManager anchorLinkManager = this.linkManager;
                    if (anchorLinkManager == null) {
                        l.c("linkManager");
                    }
                    String id2 = a2.getId();
                    l.b(id2, "it.id");
                    anchorLinkManager.a(id2, a2.getSecUid(), "rtc_user_lost");
                }
                if (a3 != null && (a = a3.a()) != null && (id = a.getId()) != null) {
                    str = id;
                }
                LinkSlardarMonitor.h(str);
            }
        }
        getLinkUserCenter().a(interactId);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrame(String linkId, SurfaceView surfaceView, int width, int height) {
        String id;
        User b = getLinkUserCenter().b(linkId);
        if (b == null || (id = b.getId()) == null) {
            return;
        }
        this.currentAudienceId = id;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartFailed(long code, Exception exception) {
        com.bytedance.android.live.core.b_.a.b("ttlive_link", (Throwable) ZeusTransformUtils.preCheckCast(exception, Throwable.class, "com.byted.broadcast.lite"));
        this.permittingUsers.clear();
        AnchorLinkManager anchorLinkManager = this.linkManager;
        if (anchorLinkManager == null) {
            l.c("linkManager");
        }
        anchorLinkManager.c();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("cmd_interact_state_change", new v(8));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndSuccess() {
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
        if (this.dataCenter != null) {
            this.dataCenter.a("cmd_interact_state_change", new v(8));
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.liveinteract.api.b.a.a(1));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndFailed(long code, Exception exception) {
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
        this.dataCenter.a("cmd_interact_state_change", new v(8));
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.liveinteract.api.b.a.a(1));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onError(long code, Exception exception) {
        finish(this.layout, "stop_on_rtc_error");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinSuccess(com.bytedance.android.live.network.response.d<w> dVar) {
        l.d(dVar, "response");
        this.dataCenter.a("cmd_interact_state_change", new v(7));
        com.bytedance.android.live.liveinteract.plantform.utils.c.a(this.context, this.dataHolder.f());
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager == null) {
            l.c("rtcManager");
        }
        RtcManager.a(rtcManager, createLiveClient(), (IRtcListener) ZeusTransformUtils.preCheckCast(this, IRtcListener.class, "com.byted.broadcast.lite"), false, false, 12, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onFinishSuccess() {
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager == null) {
            l.c("rtcManager");
        }
        if (rtcManager.getI()) {
            RtcManager rtcManager2 = this.rtcManager;
            if (rtcManager2 == null) {
                l.c("rtcManager");
            }
            rtcManager2.a();
            return;
        }
        onEndSuccess();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onFinishFailed(Throwable throwable) {
        com.bytedance.android.live.core.utils.o.a(this.context, throwable);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveReply(ca caVar) {
        l.d(caVar, "message");
        if (caVar.n == 1) {
            RtcManager rtcManager = this.rtcManager;
            if (rtcManager == null) {
                l.c("rtcManager");
            }
            if (rtcManager.getI()) {
                return;
            }
            AnchorLinkManager anchorLinkManager = this.linkManager;
            if (anchorLinkManager == null) {
                l.c("linkManager");
            }
            anchorLinkManager.b();
            return;
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(caVar.o, CharSequence.class, "com.byted.broadcast.lite"))) {
            au.a(caVar.o);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_battle_invite_reject, "string", "ttlive_live_interact_battle_invite_reject"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveAgreeAdminFirstInvite(ca caVar) {
        l.d(caVar, "message");
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager == null) {
            l.c("rtcManager");
        }
        if (!rtcManager.getI()) {
            AnchorLinkManager anchorLinkManager = this.linkManager;
            if (anchorLinkManager == null) {
                l.c("linkManager");
            }
            anchorLinkManager.b();
        }
        LinkSlardarMonitor.a(caVar.getMessageId());
    }
}
