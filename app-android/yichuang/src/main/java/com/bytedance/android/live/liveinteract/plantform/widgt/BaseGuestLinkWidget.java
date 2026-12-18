package com.bytedance.android.live.liveinteract.plantform.widgt;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.plantform.a.h.c;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcInvocation;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcListener;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.LinkPermissionCheckerFactory;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.InteractALogUtils;
import com.bytedance.android.live.liveinteract.videotalk.LinkControlUtils;
import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.g_.d;
import com.bytedance.android.livesdk.chatroom.g_.e;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseGuestLinkWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\r\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u000201H\u0016J2\u00103\u001a\u0002012\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\b\b\u0002\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0013H\u0016J&\u0010;\u001a\u0002012\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u0002052\u0006\u00104\u001a\u000205J&\u0010@\u001a\u0002012\u0006\u0010A\u001a\u00020B2\u0006\u00104\u001a\u0002052\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DH\u0004J\u0016\u0010F\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0013H&J\b\u0010H\u001a\u000205H&J\u000e\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000JH&J\b\u0010K\u001a\u000205H&J\u0006\u0010L\u001a\u00020\u0013J\b\u0010M\u001a\u00020\u000eH\u0016J\u0012\u0010N\u001a\u0002012\b\b\u0002\u0010O\u001a\u00020\u0013H\u0016J\u0012\u0010P\u001a\u0002012\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J \u0010S\u001a\u0002012\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u0002052\u0006\u00108\u001a\u000205H\u0016J\u001a\u0010W\u001a\u0002012\u0006\u0010O\u001a\u00020\u00132\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0010\u0010X\u001a\u0002012\u0006\u0010O\u001a\u00020\u0013H\u0016J\b\u0010Y\u001a\u000201H\u0016J\b\u0010Z\u001a\u000201H\u0016J \u0010[\u001a\u0002012\u0006\u0010\\u001a\u00020=2\u000e\u0010]\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_H\u0016J\b\u0010`\u001a\u000201H\u0016J \u0010a\u001a\u0002012\u0006\u0010\\u001a\u00020=2\u000e\u0010]\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_H\u0016J\u0012\u0010b\u001a\u0002012\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\b\u0010c\u001a\u000201H\u0016J\u0012\u0010d\u001a\u0002012\b\u0010e\u001a\u0004\u0018\u00010\u0013H\u0016J,\u0010f\u001a\u0002012\b\u0010e\u001a\u0004\u0018\u00010\u00132\b\u0010g\u001a\u0004\u0018\u00010h2\u0006\u0010i\u001a\u0002052\u0006\u0010j\u001a\u000205H\u0016J,\u0010f\u001a\u0002012\b\u0010e\u001a\u0004\u0018\u00010\u00132\b\u0010k\u001a\u0004\u0018\u00010l2\u0006\u0010i\u001a\u0002052\u0006\u0010j\u001a\u000205H\u0016J,\u0010m\u001a\u0002012\b\u0010e\u001a\u0004\u0018\u00010\u00132\b\u0010g\u001a\u0004\u0018\u00010h2\u0006\u0010i\u001a\u0002052\u0006\u0010j\u001a\u000205H\u0016J,\u0010m\u001a\u0002012\b\u0010e\u001a\u0004\u0018\u00010\u00132\b\u0010k\u001a\u0004\u0018\u00010l2\u0006\u0010i\u001a\u0002052\u0006\u0010j\u001a\u000205H\u0016J\u0012\u0010n\u001a\u0002012\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0016\u0010o\u001a\u0002012\f\u0010p\u001a\b\u0012\u0004\u0012\u00020r0qH\u0016J\b\u0010s\u001a\u000201H\u0016J\u0012\u0010t\u001a\u0002012\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\b\u0010u\u001a\u000201H\u0016J\u0018\u0010v\u001a\u0002012\u0006\u0010w\u001a\u00020=2\u0006\u0010x\u001a\u00020=H\u0016J\u0010\u0010y\u001a\u0002012\u0006\u0010z\u001a\u00020{H\u0016J\u0010\u0010|\u001a\u0002012\u0006\u0010z\u001a\u00020{H\u0016J \u0010}\u001a\u0002012\u0006\u0010~\u001a\u00020\u00132\b\u0010\u007f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0003\u0010\u0080\u0001J!\u0010\u0081\u0001\u001a\u0002012\u0006\u0010~\u001a\u00020\u00132\b\u0010\u007f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0003\u0010\u0080\u0001J#\u0010\u0082\u0001\u001a\u0002012\b\u0010e\u001a\u0004\u0018\u00010\u00132\u0006\u0010i\u001a\u0002052\u0006\u0010j\u001a\u000205H\u0016J\u0013\u0010\u0083\u0001\u001a\u0002012\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0012\u0010\u0084\u0001\u001a\u0002012\u0007\u0010z\u001a\u00030\u0085\u0001H\u0016J\u001c\u0010\u0086\u0001\u001a\u0002012\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0089\u0001\u001a\u000205H\u0016J!\u0010\u008a\u0001\u001a\u0002012\u0006\u0010\\u001a\u00020=2\u000e\u0010]\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_H\u0016J\t\u0010\u008b\u0001\u001a\u000201H\u0016J\u0012\u0010\u008c\u0001\u001a\u0002012\u0007\u0010\u008d\u0001\u001a\u00020=H\u0016J\u0012\u0010\u008e\u0001\u001a\u0002012\u0007\u0010z\u001a\u00030\u008f\u0001H\u0016J9\u0010\u0090\u0001\u001a\u0002012\u0010\u0010\u0091\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0092\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u00012\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001H\u0016¢\u0006\u0003\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u0002012\u0006\u0010~\u001a\u00020\u0013H\u0016J\u001d\u0010\u0099\u0001\u001a\u0002012\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u009b\u0001\u001a\u00020=H\u0016J\u0014\u0010\u009c\u0001\u001a\u0002012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0013H\u0016J\t\u0010\u009e\u0001\u001a\u000201H\u0016J\u0015\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u001f2\b\u0010G\u001a\u0004\u0018\u00010\u0013H\u0002J\u001d\u0010 \u0001\u001a\u0002012\u0006\u00104\u001a\u0002052\n\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u0001H\u0016J\u0015\u0010£\u0001\u001a\u0002012\n\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u0001H&R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006¦\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseGuestLinkWidget;", "T", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$ILinkUserInfo;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IGuestLinkListener;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcListener;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "setDataHolder", "isSilencedOnBackground", "", "()Z", "setSilencedOnBackground", "(Z)V", "leaveReqFrom", "", "getLeaveReqFrom", "()Ljava/lang/String;", "setLeaveReqFrom", "(Ljava/lang/String;)V", "linkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;", "getLinkManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;", "setLinkManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;)V", "liveVideoClient", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "getLiveVideoClient", "()Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "setLiveVideoClient", "(Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "rtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/RtcManager;", "getRtcManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/RtcManager;", "setRtcManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/RtcManager;)V", "beforeEndEngine", "", "beforeStartEngine", "checkAndApply", "linkType", "", "position", "layout", "applyType", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkApplyType;", "fromSource", "checkAndReply", "roomId", "", "secToUserId", "replyType", "checkLinkPermission", "operateType", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/OperateType;", "consumer", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "createLiveClient", "liveCoreSettings", "getCurrentSilenceState", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getSceneLayout", "getUserId", "isNeedCountDown", "leaveChannel", "reqFrom", "onApplyFailed", "throwable", "", "onApplySuccess", "applyResult", "Lcom/bytedance/android/livesdk/chatroom/model/ApplyResult;", "applyPosition", "onCancelApplyFailed", "onCancelApplySuccess", "onCreate", "onDestroy", "onEndFailed", "code", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onEndSuccess", "onError", "onFinishFailed", "onFinishSuccess", "onFirstRemoteAudioFrame", "linkId", "onFirstRemoteVideoFrame", "surfaceView", "Landroid/view/SurfaceView;", "width", "height", "textureView", "Landroid/view/TextureView;", "onFirstRemoteVideoFrameRender", "onJoinFailed", "onJoinSuccess", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "onKickOut", "onLeaveFailed", "onLeaveSuccess", "onPushStreamQuality", "videoBitrate", "audioBitrate", "onReceiveInvite", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "onReceivePermit", "onRemoteAudioMute", "interactId", "mute", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "onRemoteVideoMute", "onRemoteVideoSizeChanged", "onReplyFailed", "onReplyGuide", "Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage;", "onReplySuccess", "result", "Lcom/bytedance/android/livesdk/chatroom/model/interact/AudienceLinkReplyResult;", "replyStatus", "onStartFailed", "onStartSuccess", "onStreamDelay", "delayMs", "onSysKickOut", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "onTalkStateUpdated", "linkIds", "", "talkStates", "", "talkVolumes", "", "([Ljava/lang/String;[Z[I)V", "onUserJoined", "onUserLeaved", "linkInd", "reason", "onWarn", "msg", "resetStateToNormal", "safeCreateLiveClient", "showBeautyDialog", "callback", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseGuestLinkWidget<T extends h.c> extends RoomWidget implements IGuestLinkListener, IRtcInvocation, IRtcListener {
    private com.bytedance.android.live.linkpk.a dataHolder;
    private boolean isSilencedOnBackground;
    private String leaveReqFrom;
    private GuestLinkManager linkManager;
    private e liveVideoClient;
    public Room room;
    private RtcManager rtcManager;

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcInvocation
    public void beforeEndEngine() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcInvocation
    public void beforeStartEngine() {
    }

    public abstract e createLiveClient(String str);

    public abstract int getCurrentSilenceState();

    public abstract h<T> getLinkUserCenter();

    public abstract int getSceneLayout();

    public boolean isNeedCountDown() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onApplyFailed(Throwable throwable) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onApplySuccess(com.bytedance.android.livesdk.chatroom.model.c cVar, int i, int i2) {
        l.d(cVar, "applyResult");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onCancelApplyFailed(String reqFrom, Throwable throwable) {
        l.d(reqFrom, "reqFrom");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onCancelApplySuccess(String reqFrom) {
        l.d(reqFrom, "reqFrom");
    }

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
    public void onFirstRemoteVideoFrameRender(String linkId, SurfaceView surfaceView, int width, int height) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrameRender(String linkId, TextureView textureView, int width, int height) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onPushStreamQuality(long videoBitrate, long audioBitrate) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReceiveInvite(ca caVar) {
        l.d(caVar, "message");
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

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReplyFailed(Throwable throwable) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReplyGuide(bz bzVar) {
        l.d(bzVar, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStreamDelay(long delayMs) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onWarn(String msg) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcConfigInvocation
    public abstract void updateConfig(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar);

    public BaseGuestLinkWidget(com.bytedance.android.live.linkpk.a aVar) {
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "dataHolder");
        this.dataHolder = aVar2;
        this.leaveReqFrom = "leave_normally";
    }

    public com.bytedance.android.live.linkpk.a getDataHolder() {
        return this.dataHolder;
    }

    public void setDataHolder(com.bytedance.android.live.linkpk.a aVar) {
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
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

    public final GuestLinkManager getLinkManager() {
        return this.linkManager;
    }

    public final void setLinkManager(GuestLinkManager guestLinkManager) {
        this.linkManager = guestLinkManager;
    }

    public final e getLiveVideoClient() {
        return this.liveVideoClient;
    }

    public final void setLiveVideoClient(e eVar) {
        this.liveVideoClient = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
    }

    public final RtcManager getRtcManager() {
        return this.rtcManager;
    }

    public final void setRtcManager(RtcManager rtcManager) {
        this.rtcManager = rtcManager;
    }

    /* renamed from: isSilencedOnBackground, reason: from getter */
    public final boolean getIsSilencedOnBackground() {
        return this.isSilencedOnBackground;
    }

    public final void setSilencedOnBackground(boolean z) {
        this.isSilencedOnBackground = z;
    }

    public final String getLeaveReqFrom() {
        return this.leaveReqFrom;
    }

    public final void setLeaveReqFrom(String str) {
        l.d(str, "<set-?>");
        this.leaveReqFrom = str;
    }

    public void onCreate() {
        super.onCreate();
        Object b2 = this.dataCenter.b("data_room", new Room());
        l.b(b2, "dataCenter.get<Room>(Wid…nstant.DATA_ROOM, Room())");
        this.room = (Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        this.linkManager = new GuestLinkManager(aVar, getDataHolder());
        Room room = this.room;
        if (room == null) {
            l.c("room");
        }
        this.rtcManager = new RtcManager(room, getDataHolder(), (IRtcInvocation) ZeusTransformUtils.preCheckCast(this, IRtcInvocation.class, "com.byted.broadcast.lite"), false);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
        getLinkUserCenter().a();
        GuestLinkManager guestLinkManager = this.linkManager;
        if (guestLinkManager != null) {
            guestLinkManager.a();
        }
        GuestLinkManager guestLinkManager2 = this.linkManager;
        if (guestLinkManager2 != null) {
            guestLinkManager2.a((IGuestLinkListener) ZeusTransformUtils.preCheckCast(this, IGuestLinkListener.class, "com.byted.broadcast.lite"));
        }
    }

    public void onDestroy() {
        getLinkUserCenter().b();
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager != null) {
            rtcManager.d();
        }
        GuestLinkManager guestLinkManager = this.linkManager;
        if (guestLinkManager != null) {
            guestLinkManager.b();
        }
        super.onDestroy();
    }

    public static /* synthetic */ void leaveChannel$default(BaseGuestLinkWidget baseGuestLinkWidget, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: leaveChannel");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        baseGuestLinkWidget.leaveChannel(str);
    }

    public void leaveChannel(String reqFrom) {
        l.d(reqFrom, "reqFrom");
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager != null && rtcManager.getI()) {
            this.leaveReqFrom = reqFrom;
            RtcManager rtcManager2 = this.rtcManager;
            if (rtcManager2 != null) {
                rtcManager2.a();
            }
        } else {
            GuestLinkManager guestLinkManager = this.linkManager;
            if (guestLinkManager != null) {
                guestLinkManager.a(reqFrom);
            }
        }
        e eVar = this.liveVideoClient;
        if (!ZeusTransformUtils.instanceOf(eVar, d.class)) {
            eVar = null;
        }
        d dVar = (d) ZeusTransformUtils.preCheckCast(eVar, d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.d();
        }
    }

    public final void checkLinkPermission(OperateType operateType, int i, Consumer<LinkCheckResult> consumer) {
        Consumer<LinkCheckResult> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        l.d(operateType, "operateType");
        l.d(consumer2, "consumer");
        Context context = this.context;
        l.b(context, "context");
        int sceneLayout = getSceneLayout();
        Room room = this.room;
        if (room == null) {
            l.c("room");
        }
        LinkPermissionCheckerFactory.a().a(new LinkCheckPermissionParams(context, sceneLayout, operateType, i, room, null, 32, null), consumer2);
    }

    /* compiled from: BaseGuestLinkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/widgt/BaseGuestLinkWidget$checkAndApply$1", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "onFailure", "", "exception", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "onResult", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "result", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Consumer<LinkCheckResult> {
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType e;
        final /* synthetic */ String f;

        @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
        public void onFailure(BaseCheckException baseCheckException) {
            l.d(baseCheckException, "exception");
        }

        a(int i, int i2, int i3, com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType bVar, String str) {
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = bVar;
            this.f = str;
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
        public /* synthetic */ void onResult(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
            a(linkCheckPermissionParams, (LinkCheckResult) ZeusTransformUtils.preCheckCast(linkCheckResult, LinkCheckResult.class, "com.byted.broadcast.lite"));
        }

        public void a(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
            l.d(linkCheckPermissionParams, "params");
            GuestLinkManager linkManager = BaseGuestLinkWidget.this.getLinkManager();
            if (linkManager != null) {
                GuestLinkManager.a(linkManager, this.b, this.c, this.d, this.e, false, this.f, 16, null);
            }
        }
    }

    public static /* synthetic */ void checkAndApply$default(BaseGuestLinkWidget baseGuestLinkWidget, int i, int i2, int i3, com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType bVar, String str, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkAndApply");
        }
        if ((i4 & 8) != 0) {
            bVar = com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType.a;
        }
        baseGuestLinkWidget.checkAndApply(i, i2, i3, bVar, str);
    }

    public void checkAndApply(int i, int i2, int i3, com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType bVar, String str) {
        l.d(bVar, "applyType");
        l.d(str, "fromSource");
        checkLinkPermission(OperateType.APPLY, i, (Consumer) ZeusTransformUtils.preCheckCast(new a(i, i2, i3, bVar, str), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void checkAndReply(long roomId, String secToUserId, int replyType, int linkType) {
        l.d(secToUserId, "secToUserId");
        if (replyType == dq.Reject.ordinal()) {
            GuestLinkManager guestLinkManager = this.linkManager;
            if (guestLinkManager != null) {
                guestLinkManager.a(roomId, secToUserId, replyType, linkType);
                return;
            }
            return;
        }
        checkLinkPermission(OperateType.REPLY, linkType, (Consumer) ZeusTransformUtils.preCheckCast(new b(linkType, roomId, secToUserId, replyType), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BaseGuestLinkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/widgt/BaseGuestLinkWidget$checkAndReply$1", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "onFailure", "", "exception", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "onResult", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "result", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Consumer<LinkCheckResult> {
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;

        b(int i, long j, String str, int i2) {
            this.b = i;
            this.c = j;
            this.d = str;
            this.e = i2;
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
        public /* synthetic */ void onResult(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
            a(linkCheckPermissionParams, (LinkCheckResult) ZeusTransformUtils.preCheckCast(linkCheckResult, LinkCheckResult.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: BaseGuestLinkWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/widgt/BaseGuestLinkWidget$checkAndReply$1$onResult$1", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;", "getConfirmText", "", "getSurfaceView", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "onCancel", "", "onConfirm", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements InteractBeautyPreviewDialog.Callback {
            @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog.Callback
            public String getConfirmText() {
                return "";
            }

            a() {
            }

            @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog.Callback
            public void onConfirm() {
                GuestLinkManager linkManager = BaseGuestLinkWidget.this.getLinkManager();
                if (linkManager != null) {
                    linkManager.a(b.this.c, b.this.d, b.this.e, b.this.b);
                }
            }

            @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog.Callback
            public void onCancel() {
                GuestLinkManager linkManager = BaseGuestLinkWidget.this.getLinkManager();
                if (linkManager != null) {
                    linkManager.a(b.this.c, b.this.d, dq.Reject.ordinal(), b.this.b);
                }
            }

            @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog.Callback
            public e getSurfaceView() {
                return BaseGuestLinkWidget.createLiveClient$default(BaseGuestLinkWidget.this, null, 1, null);
            }
        }

        public void a(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
            l.d(linkCheckPermissionParams, "params");
            BaseGuestLinkWidget.this.showBeautyDialog(this.b, (InteractBeautyPreviewDialog.Callback) ZeusTransformUtils.preCheckCast(new a(), InteractBeautyPreviewDialog.Callback.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
        public void onFailure(BaseCheckException baseCheckException) {
            l.d(baseCheckException, "exception");
            GuestLinkManager linkManager = BaseGuestLinkWidget.this.getLinkManager();
            if (linkManager != null) {
                linkManager.a(this.c, this.d, dq.Reject.ordinal(), this.b);
            }
        }
    }

    public void showBeautyDialog(int linkType, InteractBeautyPreviewDialog.Callback callback) {
        InteractBeautyPreviewDialog.Callback callback2 = (InteractBeautyPreviewDialog.Callback) ZeusTransformUtils.wrapperContextForParams(callback, InteractBeautyPreviewDialog.Callback.class, "com.byted.broadcast.lite");
        if (callback2 != null) {
            callback2.onConfirm();
        }
    }

    public static /* synthetic */ e createLiveClient$default(BaseGuestLinkWidget baseGuestLinkWidget, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLiveClient");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        return baseGuestLinkWidget.createLiveClient(str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onKickOut() {
        leaveChannel("kick_out");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onSysKickOut(ch chVar) {
        l.d(chVar, "message");
        com.bytedance.android.live.liveinteract.api.c_.c.a("server_sys_kickout", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), getDataHolder());
        leaveChannel("sys_kick_out");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReceivePermit(ca caVar) {
        l.d(caVar, "message");
        GuestLinkManager guestLinkManager = this.linkManager;
        if (guestLinkManager != null) {
            guestLinkManager.c();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinSuccess(com.bytedance.android.live.network.response.d<w> dVar) {
        com.bytedance.android.live.pushstream.b e;
        l.d(dVar, "response");
        w wVar = (w) ZeusTransformUtils.preCheckCast(dVar.data, w.class, "com.byted.broadcast.lite");
        e safeCreateLiveClient = safeCreateLiveClient(wVar != null ? wVar.c : null);
        this.liveVideoClient = safeCreateLiveClient;
        if (safeCreateLiveClient != null && (e = safeCreateLiveClient.e()) != null) {
            e.c();
        }
        com.bytedance.android.live.liveinteract.plantform.utils.c.a(this.context, getDataHolder().f());
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager != null) {
            RtcManager.a(rtcManager, this.liveVideoClient, (IRtcListener) ZeusTransformUtils.preCheckCast(this, IRtcListener.class, "com.byted.broadcast.lite"), !isNeedCountDown(), false, 8, null);
        }
    }

    private final e safeCreateLiveClient(String str) {
        if (this.liveVideoClient == null) {
            this.liveVideoClient = createLiveClient(str);
        }
        return this.liveVideoClient;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinFailed(Throwable throwable) {
        if (!ZeusTransformUtils.instanceOf(throwable, com.bytedance.android.live.base.c_.b.class)) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_TURN_ON_OPT_ENABLE;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_TURN_ON_OPT_ENABLE");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…_TURN_ON_OPT_ENABLE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                leaveChannel("join_channel_fail");
            }
        }
        InteractALogUtils.a("join channel failed", throwable != null ? throwable.getMessage() : null);
        com.bytedance.android.live.core.d.a aVar = (com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(throwable, com.bytedance.android.live.core.d.a_.class) ? null : throwable, com.bytedance.android.live.core.d.a_.class, "com.byted.broadcast.lite");
        au.a(aVar != null ? aVar.c() : null);
        com.bytedance.android.live.liveinteract.api.c_.c.a("join_fail", throwable);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onLeaveSuccess() {
        resetStateToNormal();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onLeaveFailed(Throwable throwable) {
        resetStateToNormal();
    }

    public void resetStateToNormal() {
        if (this.dataCenter != null) {
            this.dataCenter.a("cmd_interact_state_change", new v(4));
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartSuccess() {
        LinkControlUtils.INSTANCE.setBuindingLink(false);
        com.bytedance.android.live.linkpk.c.h().T = System.currentTimeMillis();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("cmd_interact_state_change", new v(3));
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onUserLeaved(String linkInd, long reason) {
        getLinkUserCenter().a(linkInd);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndSuccess() {
        GuestLinkManager guestLinkManager = this.linkManager;
        if (guestLinkManager != null) {
            guestLinkManager.a(this.leaveReqFrom);
        }
        this.liveVideoClient = (e) ZeusTransformUtils.preCheckCast((Object) null, e.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrame(String linkId, SurfaceView surfaceView, int width, int height) {
        long j = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a;
        if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(linkId, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(getDataHolder().a(), CharSequence.class, "com.byted.broadcast.lite")) || j <= 0) {
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a = 0L;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrame(String linkId, TextureView textureView, int width, int height) {
        long j = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a;
        if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(linkId, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(getDataHolder().a(), CharSequence.class, "com.byted.broadcast.lite")) || j <= 0) {
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a = 0L;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onTalkStateUpdated(String[] linkIds, boolean[] talkStates, int[] talkVolumes) {
        String str;
        if (linkIds == null || talkStates == null) {
            return;
        }
        int length = linkIds.length;
        String b2 = getDataHolder().b();
        if (b2 == null || (str = b2.toString()) == null) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        for (int i = 0; i < length; i++) {
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(linkIds[i], CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && talkStates[i]) {
                e eVar = this.liveVideoClient;
                if (!ZeusTransformUtils.instanceOf(eVar, d.class)) {
                    eVar = null;
                }
                d dVar = (d) ZeusTransformUtils.preCheckCast(eVar, d.class, "com.byted.broadcast.lite");
                if (dVar != null) {
                    dVar.c();
                    return;
                }
                return;
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartFailed(long code, Exception exception) {
        LinkControlUtils.INSTANCE.setBuindingLink(false);
        GuestLinkManager guestLinkManager = this.linkManager;
        if (guestLinkManager != null) {
            guestLinkManager.a("leave_on_rtc_error");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndFailed(long code, Exception exception) {
        GuestLinkManager guestLinkManager = this.linkManager;
        if (guestLinkManager != null) {
            guestLinkManager.a("leave_on_rtc_error");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onError(long code, Exception exception) {
        RtcManager rtcManager = this.rtcManager;
        if (rtcManager != null) {
            rtcManager.a();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReplySuccess(com.bytedance.android.livesdk.chatroom.model.interact.a aVar, int i) {
        GuestLinkManager guestLinkManager;
        l.d(aVar, "result");
        if (i != dq.Agree.ordinal() || (guestLinkManager = this.linkManager) == null) {
            return;
        }
        guestLinkManager.c();
    }

    public final String getUserId() {
        String b2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        l.b(b2, "ServiceManager.getServic…ava).user().currentUserId");
        return b2;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onUserJoined(String interactId) {
        l.d(interactId, "interactId");
        InteractALogUtils.a("onUserJoined");
    }
}
