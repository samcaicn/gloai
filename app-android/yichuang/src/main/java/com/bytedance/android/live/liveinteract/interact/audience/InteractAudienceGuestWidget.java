package com.bytedance.android.live.liveinteract.interact.audience;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.c.c;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.InteractService;
import com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.ChatRoomDistributeTipsDialog;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractAdminContext;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractGuestContext;
import com.bytedance.android.live.liveinteract.interact.audience.context.LinkApplyExpiredContext;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestAppliedDialogV2;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestApplyDialog;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestInviteDialog;
import com.bytedance.android.live.liveinteract.interact.audience.log.AudienceLogParams;
import com.bytedance.android.live.liveinteract.interact.audience.log.InteractAudienceGuestLog;
import com.bytedance.android.live.liveinteract.multianchor.dialog.LinkAlertDialog;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.live.liveinteract.plantform.d.v;
import com.bytedance.android.live.liveinteract.plantform.f.b_.a;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget;
import com.bytedance.android.live.liveinteract.utils.LinkUserTalkDurationHelper;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdk.u.b.t;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.widget.f;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: InteractAudienceGuestWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0097\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J \u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u00020/H\u0002J\b\u00105\u001a\u00020/H\u0016J\u0014\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u000103H\u0016J\b\u00109\u001a\u00020/H\u0016J\n\u0010:\u001a\u0004\u0018\u00010;H\u0016J\n\u0010<\u001a\u0004\u0018\u00010=H\u0016J\b\u0010>\u001a\u00020\tH\u0016J\b\u0010?\u001a\u00020\tH\u0016J\n\u0010@\u001a\u0004\u0018\u00010AH\u0016J\b\u0010B\u001a\u00020\tH\u0016J\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00020DH\u0016J\b\u0010E\u001a\u00020\tH\u0016J\b\u0010F\u001a\u00020\tH\u0016J\u0016\u0010G\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u0010J\b\u0010J\u001a\u00020\u0010H\u0016J\b\u0010K\u001a\u00020\u0010H\u0016J\u000f\u0010L\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010MJ \u0010N\u001a\u00020/2\u0006\u0010O\u001a\u0002032\u0006\u0010P\u001a\u0002032\u0006\u0010Q\u001a\u000203H\u0016J\u0010\u0010R\u001a\u00020/2\u0006\u0010Q\u001a\u000203H\u0016J\u0012\u0010S\u001a\u00020/2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J \u0010V\u001a\u00020/2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010Z\u001a\u00020\tH\u0016J\u001a\u0010[\u001a\u00020/2\u0006\u0010Q\u001a\u0002032\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\u0010\u0010\\\u001a\u00020/2\u0006\u0010Q\u001a\u000203H\u0016J\b\u0010]\u001a\u00020/H\u0016J\b\u0010^\u001a\u00020/H\u0016J\b\u0010_\u001a\u00020/H\u0016J \u0010`\u001a\u00020/2\u0006\u0010a\u001a\u00020\u00072\u000e\u0010b\u001a\n\u0018\u00010cj\u0004\u0018\u0001`dH\u0016J,\u0010e\u001a\u00020/2\b\u0010f\u001a\u0004\u0018\u0001032\b\u0010g\u001a\u0004\u0018\u00010=2\u0006\u0010h\u001a\u00020\t2\u0006\u0010i\u001a\u00020\tH\u0016J\u000e\u0010j\u001a\u00020/2\u0006\u0010k\u001a\u00020\u0010J\u0016\u0010l\u001a\u00020/2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020o0nH\u0016J\u0012\u0010p\u001a\u00020/2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\b\u0010q\u001a\u00020/H\u0016J\b\u0010r\u001a\u00020/H\u0016J\u0010\u0010s\u001a\u00020/2\u0006\u0010t\u001a\u00020uH\u0016J\u0010\u0010v\u001a\u00020/2\u0006\u0010t\u001a\u00020uH\u0016J\u0012\u0010w\u001a\u00020/2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\u0010\u0010x\u001a\u00020/2\u0006\u0010t\u001a\u00020yH\u0016J\u0018\u0010z\u001a\u00020/2\u0006\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020\tH\u0016J\b\u0010~\u001a\u00020/H\u0016J\u000f\u0010\u007f\u001a\u00020/2\u0007\u0010\u0080\u0001\u001a\u000203J\u0012\u0010\u0081\u0001\u001a\u00020/2\u0007\u0010\u0082\u0001\u001a\u00020\u0010H\u0016J!\u0010\u0083\u0001\u001a\u00020/2\u0006\u0010a\u001a\u00020\u00072\u000e\u0010b\u001a\n\u0018\u00010cj\u0004\u0018\u0001`dH\u0016J\t\u0010\u0084\u0001\u001a\u00020/H\u0016J9\u0010\u0085\u0001\u001a\u00020/2\u0010\u0010\u0086\u0001\u001a\u000b\u0012\u0004\u0012\u000203\u0018\u00010\u0087\u00012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0003\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020/2\u0006\u0010f\u001a\u000203H\u0016J\u001c\u0010\u008e\u0001\u001a\u00020/2\b\u0010f\u001a\u0004\u0018\u0001032\u0007\u0010\u008f\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010\u0090\u0001\u001a\u00020/2\u0007\u0010\u0091\u0001\u001a\u00020\u0002H\u0016J,\u0010\u0092\u0001\u001a\u00020/2\u0007\u0010\u0093\u0001\u001a\u00020\u00072\u0007\u0010\u0094\u0001\u001a\u0002032\u0007\u0010\u0095\u0001\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0016J\u0012\u0010\u0096\u0001\u001a\u00020/2\u0007\u0010\u0097\u0001\u001a\u00020=H\u0016J\t\u0010\u0098\u0001\u001a\u00020/H\u0016J\t\u0010\u0099\u0001\u001a\u00020/H\u0016J\t\u0010\u009a\u0001\u001a\u00020/H\u0016J9\u0010\u009b\u0001\u001a\u00020/2\u0007\u0010\u009c\u0001\u001a\u00020\u00102\u0007\u0010\u009d\u0001\u001a\u00020\u00102\u0007\u0010\u009e\u0001\u001a\u00020\u00102\u0007\u0010\u009f\u0001\u001a\u00020\u00102\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u0001H\u0016J\u0015\u0010¢\u0001\u001a\u00020/2\n\u0010£\u0001\u001a\u0005\u0018\u00010¤\u0001H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¥\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseAdminLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IInteractAdminService;", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCamera;", "()V", "DELAY_CLOSE_INTERACT", "", "ONE_DAY", "", "VOLUME_INTERVAL", "getVOLUME_INTERVAL", "()I", "dialogV2", "Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestAppliedDialogV2;", "isLeaveRoom", "", "logParams", "Lcom/bytedance/android/live/liveinteract/interact/audience/log/AudienceLogParams;", "mCallback", "com/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWidget$mCallback$1", "Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWidget$mCallback$1;", "mCreateTs", "mCurrentSilenceStatus", "mDelayDisposable", "Lio/reactivex/disposables/Disposable;", "mDisposables", "Lio/reactivex/disposables/CompositeDisposable;", "mInfoCenter", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenterV2;", "mInteractRoomCloseRunnable", "Ljava/lang/Runnable;", "mInteractVideoView", "Lcom/bytedance/android/live/broadcast/api/widget/IInteractVideoView;", "mInvitedDialg", "Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestInviteDialog;", "mIsInBackground", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mTurnOnTs", "mWindowManager", "Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceVideoWindowManager;", "switchCameraManager", "Lcom/bytedance/android/live/liveinteract/plantform/camera/SwitchCameraManager;", "talkDurationHelper", "Lcom/bytedance/android/live/liveinteract/utils/LinkUserTalkDurationHelper;", "apply", "", "linkType", "applySource", "fromSource", "", "autoApplyByRemind", "cancelApply", "createLiveClient", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "liveCoreString", "disconnect", "getAdminLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AdminLinkManager;", "getAnchorSurfaceView", "Landroid/view/SurfaceView;", "getAudienceOnLineCount", "getCurrentSilenceState", "getGuestLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;", "getLayoutId", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getReadWaitingListNum", "getSceneLayout", "interceptCloseRoom", "runnable", "skippingToOtherRoom", "isCameraOn", "isEngineOn", "isHostAutoApply", "()Ljava/lang/Integer;", "kickOut", "userId", "secUid", "reqFrom", "leaveChannel", "onApplyFailed", "throwable", "", "onApplySuccess", "applyResult", "Lcom/bytedance/android/livesdk/chatroom/model/ApplyResult;", "applyPosition", "applyType", "onCancelApplyFailed", "onCancelApplySuccess", "onCreate", "onDestroy", "onEndSuccess", "onError", "code", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onFirstRemoteVideoFrame", "interactId", "surfaceView", "width", "height", "onInteractIconClick", "interceptOBS", "onJoinSuccess", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "onLeaveFailed", "onLeaveSuccess", "onPause", "onReceiveInvite", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "onReceivePermit", "onReplyFailed", "onReplyGuide", "Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage;", "onReplySuccess", "result", "Lcom/bytedance/android/livesdk/chatroom/model/interact/AudienceLinkReplyResult;", "replyStatus", "onResume", "onSei", "sei", "onSplitAreaShowChanged", "show", "onStartFailed", "onStartSuccess", "onTalkStateUpdated", "linkIds", "", "talkStates", "", "talkVolumes", "", "([Ljava/lang/String;[Z[I)V", "onUserJoined", "onUserLeaved", "reason", "permit", "linkPlayerInfo", "reply", "roomId", "secToUserId", "replyType", "resetAnchorSurfaceView", "view", "resetReadWaitingList", "resetStateToNormal", "showApplyDialog", "switchCamera", "openCamera", "switchCapture", "skipServer", "skipFrequncy", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCallback;", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceGuestWidget extends BaseAdminLinkWidget<com.bytedance.android.live.liveinteract.plantform.model.d> implements com.bytedance.android.live.liveinteract.plantform.a.c, com.bytedance.android.live.liveinteract.plantform.b.b {

    /* renamed from: c, reason: collision with root package name */
    private boolean f5357c;
    private v d;
    private com.bytedance.android.live.liveinteract.interact.audience.d e;
    private Room f;
    private InteractAudienceGuestInviteDialog g;
    private final CompositeDisposable h;
    private com.bytedance.android.live.broadcast.api.c.c i;
    private Runnable j;
    private final int k;
    private long l;
    private final long m;
    private final int n;
    private Disposable o;
    private int p;
    private boolean q;
    private long r;
    private InteractAudienceGuestAppliedDialogV2 s;
    private com.bytedance.android.live.liveinteract.plantform.b.e t;
    private final AudienceLogParams u;
    private final LinkUserTalkDurationHelper v;
    private final g w;

    public void b(boolean z) {
    }

    public int getSceneLayout() {
        return 1;
    }

    public static final /* synthetic */ void a(InteractAudienceGuestWidget interactAudienceGuestWidget, Runnable runnable) {
        interactAudienceGuestWidget.j = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InteractAudienceGuestWidget() {
        super((com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(r0, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        kotlin.jvm.internal.l.b(h2, "LinkInRoomDataHolder.inst()");
        this.h = new CompositeDisposable();
        this.k = 300;
        this.m = 180000L;
        this.n = 86400000;
        this.u = new AudienceLogParams();
        this.v = new LinkUserTalkDurationHelper();
        this.w = new g();
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\u001e\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWidget$mCallback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$PlayerCallback;", "onOnlineListChanged", "", "list", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onWaitingListChanged", "", "totalCount", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g extends h.d {
        g() {
        }

        public void onOnlineListChanged(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            super.onOnlineListChanged(list2);
            if (list2 == null) {
                kotlin.jvm.internal.l.a();
            }
            InteractAudienceGuestWidget.this.dataCenter.a("data_online_changed_list", new ArrayList((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")));
        }

        public void onWaitingListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list, int totalCount) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(list2, "list");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(InteractAudienceGuestWidget.this.dataCenter.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(num, "linkState");
            if (com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 2)) {
                IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class);
                if (a2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                String b2 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().b();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    User a3 = ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a();
                    kotlin.jvm.internal.l.b(a3, "player.user");
                    if (kotlin.jvm.internal.l.a(a3.getId(), b2)) {
                        com.bytedance.android.live.liveinteract.api.a.a.a.a().a((Integer) 1);
                        return;
                    }
                }
            }
        }
    }

    public void onCreate() {
        String str;
        super.onCreate();
        this.r = System.currentTimeMillis();
        getDataHolder().c(4);
        this.f = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        InteractAudienceGuestLog.f5494a.e();
        getLinkUserCenter().a((h.b) ZeusTransformUtils.preCheckCast(this.w, h.b.class, "com.byted.broadcast.lite"));
        Room room = this.f;
        View view = this.contentView;
        if (view == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view, FrameLayout.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.plantform.a.h hVar = (com.bytedance.android.live.liveinteract.plantform.a.h) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.android.live.liveinteract.plantform.a.h.class, "com.byted.broadcast.lite");
        Context context = this.context;
        if (context != null) {
            com.bytedance.android.live.liveinteract.interact.audience.d dVar = new com.bytedance.android.live.liveinteract.interact.audience.d(room, false, frameLayout, hVar, (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
            this.e = dVar;
            if (dVar != null) {
                dVar.a(this.dataCenter);
            }
            com.bytedance.android.live.liveinteract.interact.audience.d dVar2 = this.e;
            if (dVar2 != null) {
                dVar2.a(true);
            }
            AudienceLogParams audienceLogParams = this.u;
            Room room2 = this.f;
            if (room2 == null || (str = room2.getOwnerUserId()) == null) {
                str = "";
            }
            audienceLogParams.c(str);
            Context context2 = this.context;
            kotlin.jvm.internal.l.b(context2, "context");
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar, "dataCenter");
            com.bytedance.android.live.liveinteract.plantform.b.e eVar = new com.bytedance.android.live.liveinteract.plantform.b.e(context2, aVar, getLinkUserCenter(), (com.bytedance.android.live.liveinteract.plantform.b.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.liveinteract.plantform.b.b.class, "com.byted.broadcast.lite"));
            this.t = eVar;
            if (eVar != null) {
                eVar.b();
            }
            AudienceLogParams audienceLogParams2 = this.u;
            Room room3 = this.f;
            audienceLogParams2.a(room3 != null ? room3.getId() : 0L);
            kotlin.n a2 = com.bytedance.c.a.j.a((Function0) ZeusTransformUtils.preCheckCast(j.f5368a, Function0.class, "com.byted.broadcast.lite"));
            com.bytedance.c.a.h.a((com.bytedance.c.a.g) ZeusTransformUtils.preCheckCast(a2.a(), com.bytedance.c.a.g.class, "com.byted.broadcast.lite"), "interact_guest_service");
            ((InteractGuestContext) ZeusTransformUtils.preCheckCast(a2.a(), InteractGuestContext.class, "com.byted.broadcast.lite")).a().b(this);
            this.h.add((Disposable) ZeusTransformUtils.preCheckCast(a2.b(), Disposable.class, "com.byted.broadcast.lite"));
            kotlin.n a3 = com.bytedance.c.a.j.a((Function0) ZeusTransformUtils.preCheckCast(k.f5369a, Function0.class, "com.byted.broadcast.lite"));
            com.bytedance.c.a.h.a((com.bytedance.c.a.g) ZeusTransformUtils.preCheckCast(a3.a(), com.bytedance.c.a.g.class, "com.byted.broadcast.lite"), "interact_admin_service");
            ((InteractAdminContext) ZeusTransformUtils.preCheckCast(a3.a(), InteractAdminContext.class, "com.byted.broadcast.lite")).a().b(this);
            this.h.add((Disposable) ZeusTransformUtils.preCheckCast(a3.b(), Disposable.class, "com.byted.broadcast.lite"));
            w.d dVar3 = new w.d();
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            dVar3.a = aVar2 != null ? (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar2.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite") : null;
            if (((com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(dVar3.a, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite")) != null) {
                this.h.add((Disposable) ZeusTransformUtils.preCheckCast(com.bytedance.c.a.j.a((Function0) ZeusTransformUtils.preCheckCast(new h(dVar3), Function0.class, "com.byted.broadcast.lite")).b(), Disposable.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.liveinteract.api.a.a.a.a().a((Integer) 0);
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.dE;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INTERACT_AUDIENCE_TIPS_SHOW");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.dE;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.INTERACT_AUDIENCE_TIPS_SHOW");
                cVar2.setValue(true);
            }
            this.h.add(com.bytedance.android.livesdk.ak.a.a().a(y.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new i(), Consumer.class, "com.byted.broadcast.lite")));
            Integer h2 = h();
            if (h2 != null) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(h2, Number.class, "com.byted.broadcast.lite")).intValue();
                if (intValue > 0) {
                    a(intValue, com.bytedance.android.live.liveinteract.plantform.c.a.a, "host_auto_apply");
                    return;
                } else {
                    i();
                    return;
                }
            }
            return;
        }
        throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/interact/audience/context/InteractGuestContext;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class j extends kotlin.jvm.internal.m implements Function0<InteractGuestContext> {

        /* renamed from: a, reason: collision with root package name */
        public static final j f5368a = new j();

        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InteractGuestContext invoke() {
            return new InteractGuestContext();
        }
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/interact/audience/context/InteractAdminContext;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k extends kotlin.jvm.internal.m implements Function0<InteractAdminContext> {

        /* renamed from: a, reason: collision with root package name */
        public static final k f5369a = new k();

        k() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InteractAdminContext invoke() {
            return new InteractAdminContext();
        }
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/interact/audience/context/LinkApplyExpiredContext;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<LinkApplyExpiredContext> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.d f5366a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(w.d dVar) {
            super(0);
            this.f5366a = dVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinkApplyExpiredContext invoke() {
            return new LinkApplyExpiredContext((com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.f5366a.a, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWidget$onCreate$3", "Lio/reactivex/functions/Consumer;", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "accept", "", "t", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements Consumer<y> {
        i() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite"));
        }

        public void a(y yVar) {
            com.bytedance.android.live.liveinteract.interact.audience.d dVar;
            if (yVar != null) {
                int b2 = yVar.b();
                if (b2 != 30) {
                    if (b2 == 31 && (dVar = InteractAudienceGuestWidget.this.e) != null) {
                        dVar.b();
                        return;
                    }
                    return;
                }
                com.bytedance.android.live.liveinteract.interact.audience.d dVar2 = InteractAudienceGuestWidget.this.e;
                if (dVar2 != null) {
                    dVar2.a();
                }
            }
        }
    }

    /* renamed from: getCurrentSilenceState, reason: from getter */
    public int getP() {
        return this.p;
    }

    public void a() {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || this.dataCenter == null) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "getContext()");
        new InteractAudienceGuestApplyDialog(context, this.dataCenter).show();
    }

    public void onJoinSuccess(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.w> dVar) {
        kotlin.jvm.internal.l.d(dVar, "response");
        super.onJoinSuccess(dVar);
        ChatRoomDistributeTipsDialog.a aVar = ChatRoomDistributeTipsDialog.f4554a;
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        aVar.a(context, ((com.bytedance.android.livesdk.chatroom.model.w) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.w.class, "com.byted.broadcast.lite")).b);
    }

    public void onResume() {
        com.ss.avframework.livestreamv2.c_.j d2;
        super.onResume();
        this.f5357c = false;
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        com.bytedance.android.live.liveinteract.plantform.d.w rtcManager = getRtcManager();
        if (rtcManager == null || !rtcManager.g()) {
            return;
        }
        getLinkUserCenter().h();
        if (getP() == 3) {
            com.bytedance.android.live.liveinteract.plantform.d.w rtcManager2 = getRtcManager();
            if (rtcManager2 != null) {
                rtcManager2.b();
            }
            this.p = 0;
        }
        this.dataCenter.a("cmd_interact_state_change", new com.bytedance.android.livesdk.chatroom.event.v(3));
        com.bytedance.android.live.broadcast.api.c.c cVar = this.i;
        if (cVar == null || (d2 = cVar.d()) == null) {
            return;
        }
        d2.b();
    }

    public void onPause() {
        com.ss.avframework.livestreamv2.c_.j d2;
        super.onPause();
        this.f5357c = true;
        com.bytedance.android.live.liveinteract.plantform.d.w rtcManager = getRtcManager();
        if (rtcManager == null || !rtcManager.g()) {
            return;
        }
        if (getP() == 0) {
            com.bytedance.android.live.liveinteract.plantform.d.w rtcManager2 = getRtcManager();
            if (rtcManager2 != null) {
                rtcManager2.c();
            }
            this.p = 3;
        }
        if (!this.q) {
            getLinkUserCenter().g();
        }
        com.bytedance.android.live.broadcast.api.c.c cVar = this.i;
        if (cVar != null && (d2 = cVar.d()) != null) {
            d2.d();
        }
        this.o = Observable.timer(this.m, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new o(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWidget$onPause$1", "Lio/reactivex/functions/Consumer;", "", "accept", "", "t", "(Ljava/lang/Long;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class o implements Consumer<Long> {
        o() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public void a(Long l) {
            InteractAudienceGuestWidget.this.leaveChannel("leave_background_time_out");
        }
    }

    public void onDestroy() {
        com.bytedance.android.live.liveinteract.plantform.d.w rtcManager = getRtcManager();
        if (rtcManager != null && rtcManager.g()) {
            this.u.b(this.v.getF4464b());
            InteractAudienceGuestLog interactAudienceGuestLog = InteractAudienceGuestLog.f5494a;
            Room room = this.f;
            AudienceLogParams audienceLogParams = this.u;
            long j2 = this.l;
            com.bytedance.android.live.broadcast.api.c.c cVar = this.i;
            interactAudienceGuestLog.a(room, "kick_out", audienceLogParams, j2, cVar != null ? cVar.b() : 0L);
        }
        com.bytedance.android.live.liveinteract.plantform.b.e eVar = this.t;
        if (eVar != null) {
            eVar.d();
        }
        super.onDestroy();
        InteractAudienceGuestLog.f5494a.a(this.r);
        this.q = false;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("data_interact_audience_video_translation", false);
        }
        this.h.dispose();
        com.bytedance.android.live.broadcast.api.c.c cVar2 = this.i;
        if (cVar2 != null) {
            cVar2.f();
        }
        com.bytedance.android.live.liveinteract.api.a.a.a a2 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
        kotlin.jvm.internal.l.b(a2, "LinkPlayerState.inst()");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
        if (num == null || num.intValue() != 0) {
            resetStateToNormal();
        }
        com.bytedance.android.live.linkpk.d.h().a((Boolean) false);
        com.bytedance.android.live.liveinteract.interact.audience.d dVar = this.e;
        if (dVar != null) {
            dVar.c();
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.v(15));
        this.v.a();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_interact_guest, "layout", "ttlive_view_live_interact_guest");
    }

    public void updateConfig(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        com.ss.avframework.livestreamv2.c_.b_.e_.a a2;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a3;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a4;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a5;
        com.bytedance.android.live.liveinteract.api.a.a.a.a().f4411a = SystemClock.currentThreadTimeMillis();
        int i2 = this.k;
        a.l lVar = new a.l(IBrowserService.DEFAULT_HALF_SCREEN_WIDTH_DP_LANDSCAPE, IBrowserService.DEFAULT_HALF_SCREEN_WIDTH_DP_LANDSCAPE, 15, 360);
        if (bVar == null || (a2 = bVar.a(lVar)) == null || (a3 = a2.a(a.e.b)) == null || (a4 = a3.a(a.d.b)) == null || (a5 = a4.a(i2)) == null) {
            return;
        }
        a5.a(a.h.b);
    }

    public com.bytedance.android.livesdk.chatroom.g_.e createLiveClient(String str) {
        if (this.i == null) {
            this.u.b(com.bytedance.android.live.liveinteract.api.a.a.a.a().g);
            c.a aVar = new c.a();
            aVar.a(com.bytedance.android.live.liveinteract.api.a.a.a.a().g == 1);
            this.i = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).createLinkVideoView(this.context, aVar, str);
        }
        com.bytedance.android.live.broadcast.api.c.c cVar = this.i;
        if (cVar != null) {
            return (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.preCheckCast(cVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStartSuccess() {
        CharSequence charSequence;
        Boolean bool;
        a.i i2;
        com.bytedance.android.live.liveinteract.plantform.d.w rtcManager;
        super.onStartSuccess();
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.ge;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INTERACT_FIRST_APPLY");
        boolean z = true;
        cVar.setValue(1);
        if (this.f5357c && (rtcManager = getRtcManager()) != null && rtcManager.g()) {
            if (getP() == 0) {
                com.bytedance.android.live.liveinteract.plantform.d.w rtcManager2 = getRtcManager();
                if (rtcManager2 != null) {
                    rtcManager2.c();
                }
                this.p = 3;
            }
        } else {
            com.bytedance.android.live.liveinteract.plantform.d.w rtcManager3 = getRtcManager();
            if (rtcManager3 != null) {
                rtcManager3.b(true);
            }
        }
        this.l = System.currentTimeMillis();
        InteractAudienceGuestLog.f5494a.a(this.f, this.u);
        com.bytedance.android.live.liveinteract.interact.audience.d dVar = this.e;
        if (dVar != null) {
            dVar.b(false);
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            com.bytedance.android.live.liveinteract.plantform.d.w rtcManager4 = getRtcManager();
            aVar.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.event.b(true, (rtcManager4 == null || (i2 = rtcManager4.i()) == null) ? null : i2.name()));
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        LinkControlWidget.b("normal", (aVar2 == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue());
        if (com.bytedance.android.live.liveinteract.api.a.a.a.a().g != 2) {
            SettingKey settingKey = LiveSettingKeys.ENABLE_LINK_BEAUTY;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.ENABLE_LINK_BEAUTY");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.ENABLE_LINK_BEAUTY.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.gj;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LINK_BEAUTY_TIP");
                Object value2 = cVar2.getValue();
                kotlin.jvm.internal.l.b(value2, "LivePluginProperties.LINK_BEAUTY_TIP.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    com.bytedance.android.livesdk.ao.c cVar3 = com.bytedance.android.livesdk.ao.b.gj;
                    kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LINK_BEAUTY_TIP");
                    cVar3.setValue(false);
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_beauty_tip, "string", "ttlive_interact_beauty_tip"));
                    com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
                    kotlin.jvm.internal.l.b(h2, "LinkInRoomDataHolder.inst()");
                    String b2 = h2.b();
                    charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, "com.byted.broadcast.lite");
                    if (charSequence != null && charSequence.length() != 0) {
                        z = false;
                    }
                    if (z) {
                        this.v.a(b2);
                        return;
                    } else {
                        this.v.a();
                        return;
                    }
                }
            }
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_accepted, "string", "ttlive_interact_audience_accepted"));
        com.bytedance.android.live.linkpk.d h22 = com.bytedance.android.live.linkpk.d.h();
        kotlin.jvm.internal.l.b(h22, "LinkInRoomDataHolder.inst()");
        String b22 = h22.b();
        charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(b22, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence != null) {
            z = false;
        }
        if (z) {
        }
    }

    public void onStartFailed(long code, Exception exception) {
        super.onStartFailed(code, exception);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_turn_on_failed_common, "string", "ttlive_live_interact_turn_on_failed_common"));
    }

    public void onFirstRemoteVideoFrame(String interactId, SurfaceView surfaceView, int width, int height) {
        com.bytedance.android.live.liveinteract.plantform.d.w rtcManager;
        com.ss.avframework.livestreamv2.c_.j d2;
        com.bytedance.android.live.liveinteract.interact.audience.d dVar;
        super.onFirstRemoteVideoFrame(interactId, surfaceView, width, height);
        long j2 = com.bytedance.android.live.liveinteract.api.a.a.a.a().f4411a;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(interactId, CharSequence.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        kotlin.jvm.internal.l.b(h2, "LinkInRoomDataHolder.inst()");
        if (TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(h2.i(), CharSequence.class, "com.byted.broadcast.lite")) && j2 > 0) {
            com.bytedance.android.live.liveinteract.api.a.a.a.a().f4411a = 0L;
        }
        com.bytedance.android.live.liveinteract.interact.audience.d dVar2 = this.e;
        if (dVar2 != null) {
            dVar2.a(interactId, (View) ZeusTransformUtils.preCheckCast(surfaceView, View.class, "com.byted.broadcast.lite"), width, height);
        }
        com.bytedance.android.live.liveinteract.interact.audience.d dVar3 = this.e;
        if ((dVar3 != null ? dVar3.a("", com.bytedance.android.live.linkpk.d.h().d) : null) == null && this.i != null && (dVar = this.e) != null) {
            String str = com.bytedance.android.live.linkpk.d.h().d;
            com.bytedance.android.live.broadcast.api.c.c cVar = this.i;
            if (cVar == null) {
                throw new u("null cannot be cast to non-null type android.view.SurfaceView");
            }
            dVar.a(str, (View) ZeusTransformUtils.preCheckCast((SurfaceView) ZeusTransformUtils.preCheckCast(cVar, SurfaceView.class, "com.byted.broadcast.lite"), View.class, "com.byted.broadcast.lite"), 0, 0);
        }
        if (this.f5357c && (rtcManager = getRtcManager()) != null && rtcManager.g()) {
            if (getP() == 0) {
                com.bytedance.android.live.liveinteract.plantform.d.w rtcManager2 = getRtcManager();
                if (rtcManager2 != null) {
                    rtcManager2.c();
                }
                this.p = 3;
            }
            if (!this.q) {
                getLinkUserCenter().g();
            }
            com.bytedance.android.live.broadcast.api.c.c cVar2 = this.i;
            if (cVar2 != null && (d2 = cVar2.d()) != null) {
                d2.d();
            }
            this.o = Observable.timer(this.m, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new l(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWidget$onFirstRemoteVideoFrame$1", "Lio/reactivex/functions/Consumer;", "", "accept", "", "t", "(Ljava/lang/Long;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class l implements Consumer<Long> {
        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public void a(Long l) {
            InteractAudienceGuestWidget.this.leaveChannel("leave_background_time_out");
        }
    }

    public void onEndSuccess() {
        super.onEndSuccess();
        LinkControlWidget.r();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.event.b(false, null));
        }
        this.i = (com.bytedance.android.live.broadcast.api.c.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.broadcast.api.c.c.class, "com.byted.broadcast.lite");
    }

    public void onTalkStateUpdated(String[] linkIds, boolean[] talkStates, int[] talkVolumes) {
        super.onTalkStateUpdated(linkIds, talkStates, talkVolumes);
        this.v.a(linkIds, talkStates, talkVolumes);
    }

    public void onError(long code, Exception exception) {
        leaveChannel("leave_on_rtc_error");
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_unrecoverable_error_happened, "string", "ttlive_live_interact_unrecoverable_error_happened"));
    }

    public void onUserJoined(String interactId) {
        kotlin.jvm.internal.l.d(interactId, "interactId");
        super.onUserJoined(interactId);
        this.l = System.currentTimeMillis();
    }

    public void onUserLeaved(String interactId, long reason) {
        super.onUserLeaved(interactId, reason);
        this.l = 0L;
        com.bytedance.android.live.liveinteract.interact.audience.d dVar = this.e;
        if (dVar != null) {
            dVar.onUserLeaved("", interactId);
        }
    }

    public void onLeaveSuccess() {
        super.onLeaveSuccess();
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_close_link, "string", "ttlive_live_interact_guest_close_link"));
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        kotlin.jvm.internal.l.b(h2, "LinkInRoomDataHolder.inst()");
        h2.e("");
        this.v.a();
    }

    public void onLeaveFailed(Throwable throwable) {
        super.onLeaveFailed(throwable);
        com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), throwable, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_leave_error, "string", "ttlive_live_interact_player_leave_error"));
    }

    public void onCancelApplySuccess(String reqFrom) {
        kotlin.jvm.internal.l.d(reqFrom, "reqFrom");
        com.bytedance.android.live.liveinteract.api.a.a.a.a().a((Integer) 0);
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        kotlin.jvm.internal.l.b(h2, "LinkInRoomDataHolder.inst()");
        h2.e("");
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interactive_apply_canceled, "string", "ttlive_interactive_apply_canceled"));
    }

    public void onCancelApplyFailed(String reqFrom, Throwable throwable) {
        kotlin.jvm.internal.l.d(reqFrom, "reqFrom");
        com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), throwable, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_cancel_error, "string", "ttlive_live_interact_player_cancel_error"));
    }

    public void onApplySuccess(com.bytedance.android.livesdk.chatroom.model.c cVar, int i2, int i3) {
        kotlin.jvm.internal.l.d(cVar, "applyResult");
        super.onApplySuccess(cVar, i2, i3);
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        kotlin.jvm.internal.l.b(h2, "LinkInRoomDataHolder.inst()");
        h2.e("");
        AudienceLogParams audienceLogParams = this.u;
        Boolean bool = cVar.e;
        kotlin.jvm.internal.l.b(bool, "applyResult.autoJoin");
        audienceLogParams.a(bool.booleanValue());
        InteractAudienceGuestLog.f5494a.a(cVar, this.u);
        if (cVar.e.booleanValue()) {
            return;
        }
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        InteractAudienceGuestAppliedDialogV2 interactAudienceGuestAppliedDialogV2 = new InteractAudienceGuestAppliedDialogV2(context, aVar);
        this.s = interactAudienceGuestAppliedDialogV2;
        if (interactAudienceGuestAppliedDialogV2 != null) {
            interactAudienceGuestAppliedDialogV2.show();
        }
    }

    public void onApplyFailed(Throwable throwable) {
        super.onApplyFailed(throwable);
        if (ZeusTransformUtils.instanceOf(throwable, com.bytedance.android.live.base.c_.b.class)) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
            InteractAudienceGuestLog.f5494a.a((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite"), this.u);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_apply_failed, "string", "ttlive_live_interact_apply_failed"));
        }
    }

    public void onReplySuccess(com.bytedance.android.livesdk.chatroom.model.interact.a aVar, int i2) {
        kotlin.jvm.internal.l.d(aVar, "result");
        com.bytedance.android.live.liveinteract.api.a.a.a.a().g = 2;
        super.onReplySuccess(aVar, i2);
        if (i2 == dq.b.ordinal()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_start_link, "string", "ttlive_interact_start_link"));
        }
    }

    public void onReplyFailed(Throwable throwable) {
        super.onReplyFailed(throwable);
        if (isViewValid()) {
            com.bytedance.android.live.core.utils.o.a(this.context, throwable);
        }
    }

    public void onReceivePermit(ca caVar) {
        kotlin.jvm.internal.l.d(caVar, "message");
        com.bytedance.android.live.liveinteract.api.a.a.a.a().g = caVar.T;
        super.onReceivePermit(caVar);
    }

    public void onReceiveInvite(ca caVar) {
        kotlin.jvm.internal.l.d(caVar, "message");
        super.onReceiveInvite(caVar);
        this.u.a("invite");
        AudienceLogParams audienceLogParams = this.u;
        String str = caVar.x;
        kotlin.jvm.internal.l.b(str, "message.fromUserId");
        audienceLogParams.b(str);
        InteractAudienceGuestInviteDialog interactAudienceGuestInviteDialog = this.g;
        if (interactAudienceGuestInviteDialog != null && interactAudienceGuestInviteDialog.isShowing()) {
            interactAudienceGuestInviteDialog.dismiss();
        }
        InteractAudienceGuestLog.f5494a.a();
        InteractAudienceGuestInviteDialog a2 = InteractAudienceGuestInviteDialog.f5440a.a(getRoom(), caVar);
        this.g = a2;
        if (a2 != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            a2.show(fragmentActivity != null ? fragmentActivity.getSupportFragmentManager() : null, "InteractAudienceInvitedDialog");
        }
    }

    public com.bytedance.android.live.liveinteract.plantform.a.h<com.bytedance.android.live.liveinteract.plantform.model.d> getLinkUserCenter() {
        if (this.d == null) {
            Room room = getRoom();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar, "dataCenter");
            this.d = new v(room, aVar, 4);
        }
        v vVar = this.d;
        if (vVar != null) {
            return (com.bytedance.android.live.liveinteract.plantform.a.h) ZeusTransformUtils.preCheckCast(vVar, com.bytedance.android.live.liveinteract.plantform.a.h.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo>");
    }

    public SurfaceView b() {
        com.bytedance.android.live.liveinteract.interact.audience.d dVar = this.e;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    public void a(SurfaceView surfaceView) {
        kotlin.jvm.internal.l.d(surfaceView, "view");
        com.bytedance.android.live.liveinteract.interact.audience.d dVar = this.e;
        if (dVar != null) {
            com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
            kotlin.jvm.internal.l.b(h2, "LinkInRoomDataHolder.inst()");
            dVar.a(h2.i(), (View) ZeusTransformUtils.preCheckCast(surfaceView, View.class, "com.byted.broadcast.lite"), dVar.f5485a, dVar.f5486b);
        }
    }

    public com.bytedance.android.live.liveinteract.plantform.d.a c() {
        return getMAdminManager();
    }

    public void kickOut(String userId, String secUid, String reqFrom) {
        kotlin.jvm.internal.l.d(userId, "userId");
        kotlin.jvm.internal.l.d(secUid, "secUid");
        kotlin.jvm.internal.l.d(reqFrom, "reqFrom");
        super.kickOut(userId, secUid, "");
    }

    public void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        kotlin.jvm.internal.l.d(dVar, "linkPlayerInfo");
        User a2 = dVar.a();
        kotlin.jvm.internal.l.b(a2, "linkPlayerInfo.user");
        super.permit(a2);
    }

    public void onReplyGuide(bz bzVar) {
        kotlin.jvm.internal.l.d(bzVar, "message");
        if (bzVar.c == 1) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(num, "mode");
            boolean z = com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 2) && getLinkUserCenter().i() == 0;
            long currentTimeMillis = System.currentTimeMillis();
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.fp;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_LAST_CLICK_APPLY_ICON");
            Object value = cVar.getValue();
            kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIV…ST_CLICK_APPLY_ICON.value");
            boolean z2 = currentTimeMillis - ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue() > ((long) this.n);
            boolean z3 = !((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_promotion_right_card_container_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            if (z && z2 && z3) {
                this.dataCenter.a("cmd_apply_tips", true);
            }
        }
    }

    public void a(int i2, int i3, String str) {
        kotlin.jvm.internal.l.d(str, "fromSource");
        this.u.a(i3);
        this.u.a("apply");
        checkAndApply(i2, -1, 1, LinkApplyType.NORMAL, str);
    }

    public void a(long j2, String str, int i2, int i3) {
        kotlin.jvm.internal.l.d(str, "secToUserId");
        checkAndReply(j2, str, i2, i3);
    }

    public void leaveChannel(String reqFrom) {
        kotlin.jvm.internal.l.d(reqFrom, "reqFrom");
        this.u.b(this.v.getF4464b());
        InteractAudienceGuestLog interactAudienceGuestLog = InteractAudienceGuestLog.f5494a;
        Room room = this.f;
        AudienceLogParams audienceLogParams = this.u;
        long j2 = this.l;
        com.bytedance.android.live.broadcast.api.c.c cVar = this.i;
        interactAudienceGuestLog.a(room, reqFrom, audienceLogParams, j2, cVar != null ? cVar.b() : 0L);
        super.leaveChannel(reqFrom);
    }

    public void d() {
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        glide.a d2 = new glide.a(context).d(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_be_really_cancel_apply, "string", "ttlive_interact_audience_be_really_cancel_apply")));
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_confirm, "string", "ttlive_confirm"));
        kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.string.ttlive_confirm)");
        glide.a b2 = d2.b(a2, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        kotlin.jvm.internal.l.b(a3, "ResUtil.getString(R.string.ttlive_cancel)");
        b2.a(a3, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(b.f5359a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f();
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            com.bytedance.android.live.liveinteract.plantform.d.h linkManager = InteractAudienceGuestWidget.this.getLinkManager();
            if (linkManager != null) {
                linkManager.b("cancel_application");
            }
        }
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final b f5359a = new b();

        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    public void e() {
        Room room = this.f;
        User owner = room != null ? room.getOwner() : null;
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        glide.a aVar = new glide.a(context);
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_close_confirm, "string", "ttlive_interact_audience_close_confirm");
        Object[] objArr = new Object[1];
        objArr[0] = owner != null ? owner.getNickName() : "";
        glide.a d2 = aVar.d(an.a(mapRes, objArr));
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_disconnect, "string", "ttlive_disconnect"));
        kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.string.ttlive_disconnect)");
        glide.a b2 = d2.b(a2, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        kotlin.jvm.internal.l.b(a3, "ResUtil.getString(R.string.ttlive_cancel)");
        b2.a(a3, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(d.f5361a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f();
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            InteractAudienceGuestWidget.this.leaveChannel("leave_normally");
        }
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final d f5361a = new d();

        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    public void resetStateToNormal() {
        super.resetStateToNormal();
        com.bytedance.android.live.liveinteract.interact.audience.d dVar = this.e;
        if (dVar != null) {
            dVar.b(true);
        }
        Runnable runnable = this.j;
        if (runnable != null) {
            runnable.run();
        }
        this.j = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }

    public final boolean a(Runnable runnable, boolean z) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(runnable2, "runnable");
        com.bytedance.android.live.liveinteract.api.a.a.a a2 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
        kotlin.jvm.internal.l.b(a2, "LinkPlayerState.inst()");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
        if (num == null || 2 != num.intValue()) {
            return false;
        }
        if (g.s() != null) {
            com.bytedance.android.live.liveinteract.plantform.a.g s = g.s();
            kotlin.jvm.internal.l.b(s, "ILinkInternalService.getInstance()");
            if (s.p()) {
                this.q = true;
                return false;
            }
        }
        if (this.dataCenter != null) {
            Object b2 = this.dataCenter.b("cmd_mic_room_jump", false);
            kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetCon…CMD_MIC_ROOM_JUMP, false)");
            if (((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.q = true;
                return false;
            }
        }
        new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4).c(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_exit_room_confirm, "string", "ttlive_live_interact_player_exit_room_confirm")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new e(this, runnable2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(glide.f5364a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InteractAudienceGuestWidget f5362a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f5363b;

        e(InteractAudienceGuestWidget interactAudienceGuestWidget, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            this.f5362a = interactAudienceGuestWidget;
            this.f5363b = runnable2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            InteractAudienceGuestWidget.a(this.f5362a, this.f5363b);
            com.bytedance.android.live.linkpk.d.h().t = "";
            this.f5362a.leaveChannel("leave_normally");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final f f5364a = new f();

        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    public boolean f() {
        com.bytedance.android.live.liveinteract.plantform.d.w rtcManager = getRtcManager();
        return rtcManager != null && rtcManager.g();
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "sei");
        com.bytedance.android.live.liveinteract.interact.audience.d dVar = this.e;
        if (dVar != null) {
            dVar.a(str);
        }
    }

    public final void a(boolean z) {
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class);
        if (a2 == null) {
            kotlin.jvm.internal.l.a();
        }
        if (!((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().d()) {
            IService a3 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class);
            if (a3 == null) {
                kotlin.jvm.internal.l.a();
            }
            ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().a(this.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_login_tip, "string", "ttlive_live_interact_login_tip"))).setSource("interact").setFromType(0).build()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(getAutoUnbindTransformer(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), Observer.class, "com.byted.broadcast.lite"));
            return;
        }
        com.bytedance.android.live.liveinteract.api.a.a.a a4 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
        kotlin.jvm.internal.l.b(a4, "LinkPlayerState.inst()");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a4.q(), Integer.class, "com.byted.broadcast.lite");
        if (z) {
            Room room = this.f;
            if ((room != null ? room.getStreamType() : null) == LiveMode.THIRD_PARTY && num != null && num.intValue() == 0) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "getContext()");
                LinkAlertDialog.a aVar = new LinkAlertDialog.a(context);
                aVar.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_obs_switch_orientation_tip_title, "string", "ttlive_interact_obs_switch_orientation_tip_title")));
                aVar.b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_obs_switch_orientation_tip_content, "string", "ttlive_interact_obs_switch_orientation_tip_content")));
                aVar.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_obs_switch_orientation_tip_left_btn, "string", "ttlive_interact_obs_switch_orientation_tip_left_btn")), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(m.f5371a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
                aVar.b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_obs_switch_orientation_tip_right_btn, "string", "ttlive_interact_obs_switch_orientation_tip_right_btn")), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new n(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
                aVar.g();
                return;
            }
        }
        com.bytedance.android.live.linkpk.d.h().t = "bottom";
        if (num != null && num.intValue() == 0) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.ge;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INTERACT_FIRST_APPLY");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num2 != null && num2.intValue() == 0) {
                a();
                return;
            } else {
                com.bytedance.android.live.liveinteract.plantform.a.g s = g.s();
                a((s == null || !s.p()) ? 2 : 1, com.bytedance.android.live.liveinteract.plantform.c.a.c, "interact_icon_click");
                return;
            }
        }
        if (InteractAudienceAbConfig.f5377a.a(getRoom()) && num != null && 1 == num.intValue()) {
            Context context2 = this.context;
            kotlin.jvm.internal.l.b(context2, "context");
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar2, "dataCenter");
            InteractAudienceGuestAppliedDialogV2 interactAudienceGuestAppliedDialogV2 = new InteractAudienceGuestAppliedDialogV2(context2, aVar2);
            this.s = interactAudienceGuestAppliedDialogV2;
            interactAudienceGuestAppliedDialogV2.show();
            return;
        }
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class m implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final m f5371a = new m();

        m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class n implements DialogInterface.OnClickListener {
        n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
            if (InteractAudienceGuestWidget.this.context != null) {
                InteractAudienceGuestWidget.this.a(false);
            }
        }
    }

    public int g() {
        return getLinkUserCenter().i();
    }

    public void switchCamera(boolean z, boolean z2, boolean z3, boolean z4, com.bytedance.android.live.liveinteract.plantform.b.a aVar) {
        com.bytedance.android.live.liveinteract.plantform.f.a b2;
        com.bytedance.android.live.liveinteract.plantform.b.a aVar2 = (com.bytedance.android.live.liveinteract.plantform.b.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.liveinteract.plantform.b.a.class, "com.byted.broadcast.lite");
        if (z && z2) {
            if (aVar2 != null) {
                aVar2.onSuccess();
            }
            com.bytedance.android.live.broadcast.api.c.c cVar = this.i;
            if (cVar != null) {
                cVar.a(z, z2);
                return;
            }
            return;
        }
        if (!z4) {
            InteractAudienceGuestLog.f5494a.a(this.u, isCameraOn());
        }
        int i2 = z ? 1 : 2;
        Context context = this.context;
        if (context == null) {
            context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "ResUtil.getContext()");
        }
        com.bytedance.android.live.liveinteract.plantform.f.b_.b bVar = new com.bytedance.android.live.liveinteract.plantform.f.b_.b(context, 1, com.bytedance.android.live.liveinteract.plantform.f.b_.d.a, i2, getRoom(), (String) null, 32, (kotlin.jvm.internal.g) null);
        String b3 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().b();
        kotlin.jvm.internal.l.b(b3, "ServiceManager.getServic…ava).user().currentUserId");
        bVar.a(b3);
        if (z3) {
            b2 = com.bytedance.android.live.liveinteract.plantform.f.c_.a(false, 1, (Object) null);
        } else {
            b2 = com.bytedance.android.live.liveinteract.plantform.f.c_.b();
        }
        b2.a(bVar, (com.bytedance.android.live.liveinteract.plantform.f.b) ZeusTransformUtils.preCheckCast(new p(this, aVar2, z), com.bytedance.android.live.liveinteract.plantform.f.b_.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: InteractAudienceGuestWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/InteractAudienceGuestWidget$switchCamera$1", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "", "onFailure", "", "exception", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "onResult", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "result", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class p implements com.bytedance.android.live.liveinteract.plantform.f.b<Object> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InteractAudienceGuestWidget f5374a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.live.liveinteract.plantform.b.a f5375b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f5376c;

        p(InteractAudienceGuestWidget interactAudienceGuestWidget, com.bytedance.android.live.liveinteract.plantform.b.a aVar, boolean z) {
            com.bytedance.android.live.liveinteract.plantform.b.a aVar2 = (com.bytedance.android.live.liveinteract.plantform.b.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.liveinteract.plantform.b.a.class, "com.byted.broadcast.lite");
            this.f5374a = interactAudienceGuestWidget;
            this.f5375b = aVar2;
            this.f5376c = z;
        }

        public void onFailure(com.bytedance.android.live.liveinteract.plantform.f.b_.a aVar) {
            kotlin.jvm.internal.l.d(aVar, "exception");
            com.bytedance.android.live.liveinteract.plantform.b.a aVar2 = this.f5375b;
            if (aVar2 != null) {
                aVar2.onError((Exception) ZeusTransformUtils.preCheckCast(aVar, Exception.class, "com.byted.broadcast.lite"));
            }
            if (aVar.a() == a.a.f) {
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.gd;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.INT…CT_AUDIENCE_OPENED_CAMERA");
                cVar.setValue(2);
            }
        }

        public void onResult(com.bytedance.android.live.liveinteract.plantform.f.b_.b bVar, Object obj) {
            kotlin.jvm.internal.l.d(bVar, "params");
            com.bytedance.android.live.liveinteract.plantform.b.a aVar = this.f5375b;
            if (aVar != null) {
                aVar.onSuccess();
            }
            com.bytedance.android.live.broadcast.api.c.c cVar = this.f5374a.i;
            if (cVar != null) {
                cVar.a(this.f5376c, false);
            }
        }
    }

    public boolean isCameraOn() {
        com.bytedance.android.live.broadcast.api.c.c cVar = this.i;
        if (cVar != null) {
            return cVar.a();
        }
        return false;
    }

    private final Integer h() {
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.s();
        boolean p2 = s != null ? s.p() : false;
        HashMap<String, Integer> hashMap = InteractService.micRoomHostStateMap;
        if (hashMap != null && hashMap.containsKey("is_host_auto_apply") && p2) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(hashMap.get("is_host_auto_apply"), Integer.class, "com.byted.broadcast.lite");
            hashMap.remove("is_host_auto_apply");
            return num;
        }
        return 0;
    }

    private final void i() {
        com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a2, t.class) && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).h(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("true", CharSequence.class, "com.byted.broadcast.lite"))) {
            this.u.a(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_FAILED);
            this.u.a("invite_mutual");
            com.bytedance.android.live.liveinteract.plantform.a.g s = g.s();
            checkAndApply((s == null || !s.p()) ? 2 : 1, -1, 16, LinkApplyType.NORMAL, "auto_apply_remind");
        }
    }
}
