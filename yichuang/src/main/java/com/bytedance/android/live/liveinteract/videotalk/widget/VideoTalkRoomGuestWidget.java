package com.bytedance.android.live.liveinteract.videotalk.widget;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.c.f;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.ChatRoomDistributeTipsDialog;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCallback;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCamera;
import com.bytedance.android.live.liveinteract.plantform.camera.SwitchCameraManager;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.permission.Checker;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.LinkPermissionCheckerFactory;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.plantform.utils.VideoTalkLogParams;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget;
import com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.VideoTalkAdminContext;
import com.bytedance.android.live.liveinteract.videotalk.VideoTalkGuestContext;
import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialog;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter;
import com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog;
import com.bytedance.android.live.liveinteract.widget.widget.i;
import com.bytedance.android.live.room.e;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.bc;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.LinkAudioInviteGuideConfig;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.avframework.livestreamv2.c_.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.n;
import kotlin.u;

/* compiled from: VideoTalkRoomGuestWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0089\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000*\u0001G\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u00042\u00020\u00062\u00020\u00072\u00020\b2\u00020\tB\u0005¢\u0006\u0002\u0010\nJ \u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u001b2\u0006\u0010X\u001a\u00020\u001b2\u0006\u0010Y\u001a\u00020\rH\u0016J\b\u0010Z\u001a\u00020VH\u0002J\b\u0010[\u001a\u00020VH\u0002J\b\u0010\\u001a\u00020VH\u0016J\b\u0010]\u001a\u00020VH\u0016J0\u0010^\u001a\u00020V2\u0006\u0010_\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u001b2\u0006\u0010`\u001a\u00020\u001b2\u0006\u0010a\u001a\u00020\u001e2\u0006\u0010b\u001a\u00020\rH\u0016J\u0014\u0010c\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010f\u001a\u00020V2\u0006\u0010g\u001a\u00020\u001b2\u0006\u0010h\u001a\u00020\u0011H\u0016J\b\u0010i\u001a\u00020VH\u0016J\n\u0010j\u001a\u0004\u0018\u00010kH\u0016J\n\u0010l\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010m\u001a\u00020\u001bH\u0016J\n\u0010n\u001a\u0004\u0018\u00010oH\u0016J\b\u0010p\u001a\u00020\u001bH\u0016J\u0010\u0010q\u001a\u00020\u001b2\u0006\u0010r\u001a\u00020\u001bH\u0002J\u000e\u0010s\u001a\b\u0012\u0004\u0012\u00020\u000207H\u0016J\u0010\u0010t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000107H\u0016J\u0018\u0010u\u001a\u0012\u0012\u0004\u0012\u00020\u00020Lj\b\u0012\u0004\u0012\u00020\u0002`MH\u0016J\b\u0010v\u001a\u00020\u001bH\u0016J\b\u0010w\u001a\u00020\u001bH\u0016J\b\u0010x\u001a\u00020\u001bH\u0016J\n\u0010y\u001a\u0004\u0018\u00010\rH\u0016J,\u0010z\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010Q0\fj\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010Q`\u000fH\u0016J,\u0010{\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fj\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u0011`\u000fH\u0016J\n\u0010|\u001a\u0004\u0018\u000109H\u0016J\u0018\u0010}\u001a\u00020\u00112\b\u0010~\u001a\u0004\u0018\u00010+2\u0006\u0010\u007f\u001a\u00020\u0011J\t\u0010\u0080\u0001\u001a\u00020VH\u0016J,\u0010\u0081\u0001\u001a\u00020V2\u0007\u0010\u0082\u0001\u001a\u00020-2\u0007\u0010\u0083\u0001\u001a\u00020\r2\u0007\u0010\u0084\u0001\u001a\u00020\r2\u0006\u0010`\u001a\u00020\u001bH\u0016J\t\u0010\u0085\u0001\u001a\u00020\u0011H\u0016J\t\u0010\u0086\u0001\u001a\u00020\u0011H\u0016J\t\u0010\u0087\u0001\u001a\u00020\u0011H\u0016J\t\u0010\u0088\u0001\u001a\u00020\u0011H\u0016J\u0012\u0010\u0089\u0001\u001a\u00020\u00112\u0007\u0010\u008a\u0001\u001a\u00020\u001bH\u0016J\u001b\u0010\u008b\u0001\u001a\u00020V2\u0007\u0010\u008c\u0001\u001a\u00020\r2\u0007\u0010\u0084\u0001\u001a\u00020\rH\u0016J\t\u0010\u008d\u0001\u001a\u00020VH\u0002J\t\u0010\u008e\u0001\u001a\u00020VH\u0002J\u001a\u0010\u008f\u0001\u001a\u00020V2\u0006\u0010W\u001a\u00020\u001b2\u0007\u0010\u0090\u0001\u001a\u00020\u001bH\u0016J\t\u0010\u0091\u0001\u001a\u00020VH\u0002J\t\u0010\u0092\u0001\u001a\u00020VH\u0002J3\u0010\u0093\u0001\u001a\u00020V2\u0006\u0010W\u001a\u00020\u001b2\u0007\u0010\u0094\u0001\u001a\u00020\u001b2\u0006\u0010a\u001a\u00020\u001e2\u0007\u0010\u0095\u0001\u001a\u00020;2\u0006\u0010b\u001a\u00020\rH\u0016J\u0013\u0010\u0096\u0001\u001a\u00020V2\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001H\u0016J\u0015\u0010\u0099\u0001\u001a\u00020V2\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J$\u0010\u009c\u0001\u001a\u00020V2\b\u0010\u009d\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u001b2\u0006\u0010a\u001a\u00020\u001bH\u0016J\u0012\u0010 \u0001\u001a\u00020V2\u0007\u0010¡\u0001\u001a\u00020\u001bH\u0016J\u001e\u0010¢\u0001\u001a\u00020V2\u0007\u0010£\u0001\u001a\u00020\r2\n\u0010¤\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J\u0012\u0010¥\u0001\u001a\u00020V2\u0007\u0010£\u0001\u001a\u00020\rH\u0016J\u0014\u0010¦\u0001\u001a\u00020V2\t\u0010§\u0001\u001a\u0004\u0018\u00010\u0005H\u0016J\t\u0010¨\u0001\u001a\u00020VH\u0016J\t\u0010©\u0001\u001a\u00020VH\u0016J\t\u0010ª\u0001\u001a\u00020VH\u0016J%\u0010«\u0001\u001a\u00020V2\u0007\u0010¬\u0001\u001a\u00020-2\u0011\u0010\u00ad\u0001\u001a\f\u0018\u00010®\u0001j\u0005\u0018\u0001`¯\u0001H\u0016J1\u0010°\u0001\u001a\u00020V2\t\u0010±\u0001\u001a\u0004\u0018\u00010\r2\t\u0010²\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010³\u0001\u001a\u00020\u001b2\u0007\u0010´\u0001\u001a\u00020\u001bH\u0016J\u0007\u0010µ\u0001\u001a\u00020VJ\u001c\u0010¶\u0001\u001a\u00020V2\u0007\u0010\u0083\u0001\u001a\u00020\r2\b\u0010·\u0001\u001a\u00030¸\u0001H\u0016J\u0015\u0010¹\u0001\u001a\u00020V2\n\u0010¤\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J\u001a\u0010º\u0001\u001a\u00020V2\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030½\u00010¼\u0001H\u0016J\t\u0010¾\u0001\u001a\u00020VH\u0016J\u0015\u0010¿\u0001\u001a\u00020V2\n\u0010¤\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J\t\u0010À\u0001\u001a\u00020VH\u0016J\t\u0010Á\u0001\u001a\u00020VH\u0016J\t\u0010Â\u0001\u001a\u00020VH\u0016J\t\u0010Ã\u0001\u001a\u00020VH\u0016J\u001b\u0010Ä\u0001\u001a\u00020V2\u0007\u0010Å\u0001\u001a\u00020-2\u0007\u0010Æ\u0001\u001a\u00020-H\u0016J\u0013\u0010Ç\u0001\u001a\u00020V2\b\u0010\u0097\u0001\u001a\u00030È\u0001H\u0016J\u0013\u0010É\u0001\u001a\u00020V2\b\u0010\u0097\u0001\u001a\u00030È\u0001H\u0016J#\u0010Ê\u0001\u001a\u00020V2\u0007\u0010Ë\u0001\u001a\u00020\r2\t\u0010Ì\u0001\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0003\u0010Í\u0001J\u0015\u0010Î\u0001\u001a\u00020V2\n\u0010¤\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J\u001c\u0010Ï\u0001\u001a\u00020V2\b\u0010·\u0001\u001a\u00030Ð\u00012\u0007\u0010Ñ\u0001\u001a\u00020\u001bH\u0016J\t\u0010Ò\u0001\u001a\u00020VH\u0016J\u0012\u0010Ó\u0001\u001a\u00020V2\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\rJ\u0015\u0010Õ\u0001\u001a\u00020V2\n\u0010Ô\u0001\u001a\u0005\u0018\u00010Ö\u0001H\u0016J\u001e\u0010×\u0001\u001a\u00020V2\u0007\u0010Ø\u0001\u001a\u00020\r2\n\u0010Ù\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J\u0012\u0010Ú\u0001\u001a\u00020V2\u0007\u0010Ø\u0001\u001a\u00020\rH\u0016J%\u0010Û\u0001\u001a\u00020V2\u0007\u0010¬\u0001\u001a\u00020-2\u0011\u0010\u00ad\u0001\u001a\f\u0018\u00010®\u0001j\u0005\u0018\u0001`¯\u0001H\u0016J\t\u0010Ü\u0001\u001a\u00020VH\u0016J-\u0010Ý\u0001\u001a\u00020V2\u0010\u0010Þ\u0001\u001a\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010ß\u00012\n\u0010à\u0001\u001a\u0005\u0018\u00010á\u0001H\u0016¢\u0006\u0003\u0010â\u0001J9\u0010Ý\u0001\u001a\u00020V2\u0010\u0010ã\u0001\u001a\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010ß\u00012\n\u0010à\u0001\u001a\u0005\u0018\u00010á\u00012\n\u0010ä\u0001\u001a\u0005\u0018\u00010å\u0001H\u0016¢\u0006\u0003\u0010æ\u0001J\u001e\u0010ç\u0001\u001a\u00020V2\u0007\u0010Ø\u0001\u001a\u00020\r2\n\u0010Ù\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J\u0012\u0010è\u0001\u001a\u00020V2\u0007\u0010Ø\u0001\u001a\u00020\rH\u0016J\u0012\u0010é\u0001\u001a\u00020V2\u0007\u0010Ë\u0001\u001a\u00020\rH\u0016J\u0012\u0010ê\u0001\u001a\u00020V2\u0007\u0010ë\u0001\u001a\u00020\u0002H\u0016J\u0013\u0010ì\u0001\u001a\u00020V2\b\u0010í\u0001\u001a\u00030î\u0001H\u0016J,\u0010ï\u0001\u001a\u00020V2\u0007\u0010\u0082\u0001\u001a\u00020-2\u0007\u0010ð\u0001\u001a\u00020\r2\u0007\u0010ñ\u0001\u001a\u00020\u001b2\u0006\u0010_\u001a\u00020\u001bH\u0016J\u0012\u0010ò\u0001\u001a\u00020V2\u0007\u0010ó\u0001\u001a\u00020\u000eH\u0016J\u0012\u0010ô\u0001\u001a\u00020V2\u0007\u0010õ\u0001\u001a\u00020\u001bH\u0002J\u001d\u0010ö\u0001\u001a\u00020V2\u0006\u0010_\u001a\u00020\u001b2\n\u0010í\u0001\u001a\u0005\u0018\u00010÷\u0001H\u0016J\t\u0010ø\u0001\u001a\u00020VH\u0002J#\u0010ù\u0001\u001a\u00020V2\u0007\u0010ú\u0001\u001a\u00020\u001b2\u0007\u0010û\u0001\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u001bH\u0016J\u0012\u0010ü\u0001\u001a\u00020V2\u0007\u0010û\u0001\u001a\u00020\rH\u0016J\u0012\u0010ý\u0001\u001a\u00020V2\u0007\u0010Ø\u0001\u001a\u00020\rH\u0016J\u0012\u0010þ\u0001\u001a\u00020V2\u0007\u0010ÿ\u0001\u001a\u00020\u0011H\u0016J9\u0010\u0080\u0002\u001a\u00020V2\u0007\u0010\u0081\u0002\u001a\u00020\u00112\u0007\u0010\u0082\u0002\u001a\u00020\u00112\u0007\u0010\u0083\u0002\u001a\u00020\u00112\u0007\u0010\u0084\u0002\u001a\u00020\u00112\n\u0010í\u0001\u001a\u0005\u0018\u00010\u0085\u0002H\u0016J\u0013\u0010\u0086\u0002\u001a\u00020V2\b\u0010\u0087\u0002\u001a\u00030È\u0001H\u0016J\u001d\u0010\u0086\u0002\u001a\u00020V2\u0007\u0010\u0088\u0002\u001a\u00020\u001b2\t\b\u0002\u0010\u008a\u0001\u001a\u00020\u001bH\u0002J\t\u0010\u0089\u0002\u001a\u00020VH\u0002J\t\u0010\u008a\u0002\u001a\u00020VH\u0002J\u0013\u0010\u008b\u0002\u001a\u00020V2\b\u0010í\u0001\u001a\u00030î\u0001H\u0016J\u0012\u0010\u008c\u0002\u001a\u00020V2\u0007\u0010Ø\u0001\u001a\u00020\rH\u0016J\u0015\u0010\u008d\u0002\u001a\u00020V2\n\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u008f\u0002H\u0016R2\u0010\u000b\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fj\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00106\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010=\u001a\u0004\u0018\u00010>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u000e\u0010C\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u00020GX\u0082\u000e¢\u0006\u0004\n\u0002\u0010HR\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010K\u001a\u0012\u0012\u0004\u0012\u00020\u00020Lj\b\u0012\u0004\u0012\u00020\u0002`MX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001b0OX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010P\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010Q0\fj\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010Q`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010T\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fj\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u0011`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0090\u0002"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/widget/VideoTalkRoomGuestWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseAdminLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAdminService;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/bytedance/android/live/liveinteract/videotalk/presenter/AudioManagerPresenter$IView;", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCamera;", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager$CallBack;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "()V", "anchorSurfaceMap", "Ljava/util/HashMap;", "", "Landroid/view/SurfaceView;", "Lkotlin/collections/HashMap;", "autoJoinApplyFull", "", "cameraManager", "Lcom/bytedance/android/live/liveinteract/plantform/camera/SwitchCameraManager;", "isAutoJoin", "isFollowApply", "isOnBackground", "isVideoFriend", "logParams", "Lcom/bytedance/android/live/liveinteract/plantform/utils/VideoTalkLogParams;", "mApplyPosition", "", "mApplySource", "mApplyType", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkApplyType;", "mAudioManagerPresenter", "Lcom/bytedance/android/live/liveinteract/videotalk/presenter/AudioManagerPresenter;", "mChatMatchWidget", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchWidget;", "mComposedDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mCurrentScene", "mDisconnectBySelf", "mDisconnectSource", "mFollowGuideDialog", "Lcom/bytedance/android/live/liveinteract/widget/widget/LinkFollowGuideDialog;", "mInteractRoomCloseRunnable", "Ljava/lang/Runnable;", "mInteractStartTime", "", "mInviteAndPermitDialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/LinkDialog;", "mInviteDialogForGuest", "mInvitedDialg", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkBeInvitedDialog;", "mIsBackGroundSilence", "mIsCountDowning", "mIsTurningOffEngine", "mLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "mLinkView", "Lcom/bytedance/android/live/broadcast/api/widget/IVideoTalkLinkView;", "mMatchType", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkMatchType;", "mNeedToastWhenDisconnectSuccess", "mPushInfoCallback", "Lcom/bytedance/android/live/room/IInteractionFragment$PushInfoCallback;", "getMPushInfoCallback", "()Lcom/bytedance/android/live/room/IInteractionFragment$PushInfoCallback;", "setMPushInfoCallback", "(Lcom/bytedance/android/live/room/IInteractionFragment$PushInfoCallback;)V", "mSeiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "mTalkRoomBeginTime", "mUserCallback", "com/bytedance/android/live/liveinteract/videotalk/widget/VideoTalkRoomGuestWidget$mUserCallback$1", "Lcom/bytedance/android/live/liveinteract/videotalk/widget/VideoTalkRoomGuestWidget$mUserCallback$1;", "mWindowManager", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager;", "onlineList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "seiVerList", "", "surfaceViewMap", "Landroid/view/View;", "talkDurationHelper", "Lcom/bytedance/android/live/liveinteract/utils/LinkUserTalkDurationHelper;", "videoState", "apply", "", "position", "source", "from", "autoApply", "becomeNormalAudience", "beforeStartEngine", "cancelApply", "checkAndApply", "linkType", "layout", "applyType", "fromSource", "createLiveClient", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "liveCoreSettings", "disconnect", "disconnectSource", "needToastWhenSuccess", "endCountDown", "getAdminLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AdminLinkManager;", "getAnchorSurfaceView", "getCurrentSilenceState", "getGuestLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;", "getLayoutId", "getLinkType", "type", "getLinkUserCenter", "getLinkUserInfoCenter", "getOnlineList", "getReadWaitingListNum", "getSceneLayout", "getSelfSilenceType", "getSpm", "getSurfaceViewMap", "getVideoState", "guestLinkView", "interceptCloseRoom", "runnable", "skippingToOtherRoom", "invalidateSei", "invite", "roomId", "uid", "secUid", "isCameraFront", "isCameraOn", "isEngineOn", "isNeedCountDown", "isVersionSupported", "ver", "kickOut", "userId", "loadGuestBattleWidget", "loadMatchWidget", "lockPosition", "lockStatus", "logAudienceClickApply", "logSwitchCamera", "matchApply", "applySource", "matchType", "onAnchorSwitchStream", "message", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "onApplyFailed", "t", "", "onApplySuccess", "applyResult", "Lcom/bytedance/android/livesdk/chatroom/model/ApplyResult;", "applyPosition", "onAudioStatusChange", "silenceStatus", "onCancelApplyFailed", "reqFrom", "throwable", "onCancelApplySuccess", "onChanged", "kvData", "onCreate", "onDestroy", "onEndSuccess", "onError", "code", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onFirstRemoteVideoFrame", "linkId", "surfaceView", "width", "height", "onInteractIconClick", "onInviteSuccess", "result", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "onJoinFailed", "onJoinSuccess", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "onKickOut", "onLeaveFailed", "onLeaveSuccess", "onLinkTurnOn", "onLiveRoomEnd", "onPause", "onPushStreamQuality", "videoBitrate", "audioBitrate", "onReceiveInvite", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "onReceivePermit", "onRemoteVideoMute", "interactId", "mute", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "onReplyFailed", "onReplySuccess", "Lcom/bytedance/android/livesdk/chatroom/model/interact/AudienceLinkReplyResult;", "replyStatus", "onResume", "onSei", "sei", "onSeiUpdated", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onSilenceFailed", "toUserId", "e", "onSilenceSuccess", "onStartFailed", "onStartSuccess", "onTalkStateUpdated", "ids", "", "talkStates", "", "([Ljava/lang/String;[Z)V", "linkIds", "talkVolumes", "", "([Ljava/lang/String;[Z[I)V", "onUnSilenceFailed", "onUnSilenceSuccess", "onUserJoined", "permit", "linkPlayerInfo", "registLinkUserCallback", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$PlayerCallback;", "reply", "secToUserId", "replyType", "resetAnchorSurfaceView", "view", "sendVideoPositionEvent", "mode", "showBeautyDialog", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/InteractBeautyPreviewDialog$Callback;", "showFollowGuideDialog", "showInviteAndPermitDialog", "currentItem", "requestPage", "showInviteDialog", "silence", "switchAudioByClient", "isSilence", "switchCamera", "openCamera", "switchCature", "skipServer", "skipFrequency", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCallback;", "switchScene", "linkMicMessage", "toScene", "unloadGuestBattleWidget", "unloadMatchWidget", "unregistLinkUserCallback", "unsilence", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkRoomGuestWidget extends BaseAdminLinkWidget<d> implements Observer<com.bytedance.ies.sdk.widgets.d>, a.a, IVideoTalkAdminService, ISwitchCamera, AudioManagerPresenter.IView, IWindowManager.CallBack {
    private HashMap<String, SurfaceView> anchorSurfaceMap;
    private boolean autoJoinApplyFull;
    private SwitchCameraManager cameraManager;
    private boolean isAutoJoin;
    private boolean isFollowApply;
    private boolean isOnBackground;
    private boolean isVideoFriend;
    private final VideoTalkLogParams logParams;
    private int mApplyPosition;
    private int mApplySource;
    private b mApplyType;
    private AudioManagerPresenter mAudioManagerPresenter;
    private ChatMatchWidget mChatMatchWidget;
    private final CompositeDisposable mComposedDisposable;
    private int mCurrentScene;
    private boolean mDisconnectBySelf;
    private int mDisconnectSource;
    private i mFollowGuideDialog;
    private Runnable mInteractRoomCloseRunnable;
    private long mInteractStartTime;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a mInviteAndPermitDialog;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a mInviteDialogForGuest;
    private VideoTalkBeInvitedDialog mInvitedDialg;
    private boolean mIsBackGroundSilence;
    private boolean mIsCountDowning;
    private boolean mIsTurningOffEngine;
    private h<d> mLinkUserCenter;
    private f mLinkView;
    private c mMatchType;
    private boolean mNeedToastWhenDisconnectSuccess;
    private e.b mPushInfoCallback;
    private com.bytedance.android.live.liveinteract.api.c_.f mSeiHelper;
    private long mTalkRoomBeginTime;
    private VideoTalkRoomGuestWidget$mUserCallback$1 mUserCallback;
    private IWindowManager mWindowManager;
    private final ArrayList<d> onlineList;
    private final List<Integer> seiVerList;
    private final HashMap<String, View> surfaceViewMap;
    private final com.bytedance.android.live.liveinteract.c.a talkDurationHelper;
    private final HashMap<String, Boolean> videoState;

    private final int getLinkType(int type) {
        return type;
    }

    private final void loadGuestBattleWidget() {
    }

    private final void unloadGuestBattleWidget() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public int getSceneLayout() {
        return 16;
    }

    public String getSpm() {
        return "a100.a100.a178";
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager.CallBack
    public void invalidateSei() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$mUserCallback$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoTalkRoomGuestWidget() {
        /*
            r4 = this;
            com.bytedance.android.live.linkpk.d r0 = com.bytedance.android.live.linkpk.d.h()
            java.lang.String r1 = "LinkInRoomDataHolder.inst()"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Class<com.bytedance.android.live.linkpk.a> r1 = com.bytedance.android.live.linkpk.a.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.bytedance.android.live.linkpk.a r0 = (com.bytedance.android.live.linkpk.a) r0
            r4.<init>(r0)
            int r0 = com.bytedance.android.live.liveinteract.plantform.c.a.a
            r4.mApplySource = r0
            com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType r0 = com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType.a
            r4.mApplyType = r0
            com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType r0 = com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType.a
            r4.mMatchType = r0
            int r0 = com.bytedance.android.live.liveinteract.plantform.c.a.h
            r4.mDisconnectSource = r0
            r0 = 1
            r4.mNeedToastWhenDisconnectSuccess = r0
            io.reactivex.disposables.CompositeDisposable r1 = new io.reactivex.disposables.CompositeDisposable
            r1.<init>()
            r4.mComposedDisposable = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r4.anchorSurfaceMap = r1
            com.bytedance.android.live.liveinteract.api.c_.f r1 = new com.bytedance.android.live.liveinteract.api.c_.f
            java.lang.Class<com.bytedance.android.live.liveinteract.api.data.a_.a_.a$a> r3 = com.bytedance.android.live.liveinteract.api.data.a_.a_.a.a.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r2)
            com.bytedance.android.live.liveinteract.api.data.a_.a_.a$a r2 = (com.bytedance.android.live.liveinteract.api.data.a_.a_.a.a) r2
            r1.<init>(r2)
            r4.mSeiHelper = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.onlineList = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r4.surfaceViewMap = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r4.videoState = r1
            r1 = 4
            java.lang.Integer[] r1 = new java.lang.Integer[r1]
            r2 = 9
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 0
            r1[r3] = r2
            r2 = 8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1[r0] = r2
            r0 = 5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 2
            r1[r2] = r0
            r0 = 10
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 3
            r1[r2] = r0
            java.util.List r0 = kotlin.collections.s.b(r1)
            r4.seiVerList = r0
            com.bytedance.android.live.liveinteract.plantform.g.l r0 = new com.bytedance.android.live.liveinteract.plantform.g.l
            r0.<init>()
            r4.logParams = r0
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$mUserCallback$1 r0 = new com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$mUserCallback$1
            r0.<init>()
            r4.mUserCallback = r0
            com.bytedance.android.live.liveinteract.c.a r0 = new com.bytedance.android.live.liveinteract.c.a
            r0.<init>()
            r4.talkDurationHelper = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget.<init>():void");
    }

    public /* synthetic */ void onChanged(Object obj) {
        onChanged((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void onCreate() {
        String str;
        w<Room> a;
        Room room;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a2;
        IWindowManager iWindowManager;
        View findViewById;
        View findViewById2;
        View findViewById3;
        View findViewById4;
        View findViewById5;
        View findViewById6;
        View findViewById7;
        super.onCreate();
        getDataHolder().c(8);
        n a3 = j.a((Function0) ZeusTransformUtils.preCheckCast(VideoTalkRoomGuestWidget$onCreate$pair$1.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
        ((VideoTalkGuestContext) ZeusTransformUtils.preCheckCast(a3.a(), VideoTalkGuestContext.class, "com.byted.broadcast.lite")).getService().b(this);
        com.bytedance.live.datacontext.h.a((g) ZeusTransformUtils.preCheckCast(a3.a(), g.class, "com.byted.broadcast.lite"), "guest_video_talk");
        this.mComposedDisposable.add((Disposable) ZeusTransformUtils.preCheckCast(a3.b(), Disposable.class, "com.byted.broadcast.lite"));
        n a4 = j.a((Function0) ZeusTransformUtils.preCheckCast(VideoTalkRoomGuestWidget$onCreate$pair2$1.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
        ((VideoTalkAdminContext) ZeusTransformUtils.preCheckCast(a4.a(), VideoTalkAdminContext.class, "com.byted.broadcast.lite")).getService().b(this);
        com.bytedance.live.datacontext.h.a((g) ZeusTransformUtils.preCheckCast(a4.a(), g.class, "com.byted.broadcast.lite"), "admin_video_talk");
        this.mComposedDisposable.add((Disposable) ZeusTransformUtils.preCheckCast(a4.b(), Disposable.class, "com.byted.broadcast.lite"));
        Context context = this.context;
        l.b(context, "context");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        SwitchCameraManager switchCameraManager = new SwitchCameraManager(context, aVar, this.mLinkUserCenter, (ISwitchCamera) ZeusTransformUtils.preCheckCast(this, ISwitchCamera.class, "com.byted.broadcast.lite"));
        this.cameraManager = switchCameraManager;
        switchCameraManager.b();
        RoomContext roomContext = getDataContext();
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a2 = iVideoTalkRoomSubScene.a()) != null) {
            if (a2.getA() == 12) {
                loadGuestBattleWidget();
                View view = this.contentView;
                if (view != null && (findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
                    findViewById7.setVisibility(8);
                }
                View view2 = this.contentView;
                if (view2 != null && (findViewById6 = view2.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"))) != null) {
                    findViewById6.setVisibility(8);
                }
                getDataHolder().c(12);
                Room room2 = getRoom();
                View view3 = this.contentView;
                l.b(view3, "contentView");
                View findViewById8 = view3.findViewById(ZeusTransformUtils.mapRes(R.id.nine_window_layout, "id", "nine_window_layout"));
                if (findViewById8 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById8, ConstraintLayout.class, "com.byted.broadcast.lite");
                    Context context2 = this.context;
                    l.b(context2, "context");
                    com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
                    l.b(aVar2, "dataCenter");
                    this.mWindowManager = (IWindowManager) ZeusTransformUtils.preCheckCast(new EqualTalkRoomWindowManager(room2, false, constraintLayout, context2, aVar2, (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), null, 64, null), IWindowManager.class, "com.byted.broadcast.lite");
                } else {
                    throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                }
            } else if (a2.getA() == 8) {
                View view4 = this.contentView;
                if (view4 != null && (findViewById5 = view4.findViewById(ZeusTransformUtils.mapRes(R.id.nine_window_layout, "id", "nine_window_layout"))) != null) {
                    findViewById5.setVisibility(8);
                }
                List<Integer> b = a2.b();
                if (b == null) {
                    b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                if (b.contains(2)) {
                    View view5 = this.contentView;
                    if (view5 != null && (findViewById4 = view5.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"))) != null) {
                        findViewById4.setVisibility(0);
                    }
                    View view6 = this.contentView;
                    if (view6 != null && (findViewById3 = view6.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
                        findViewById3.setVisibility(8);
                    }
                    Room room3 = getRoom();
                    View view7 = this.contentView;
                    l.b(view7, "contentView");
                    View findViewById9 = view7.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"));
                    if (findViewById9 != null) {
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById9, ConstraintLayout.class, "com.byted.broadcast.lite");
                        Context context3 = this.context;
                        l.b(context3, "context");
                        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
                        l.b(aVar3, "dataCenter");
                        iWindowManager = (IWindowManager) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManagerV2(room3, false, constraintLayout2, context3, aVar3, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), null, 128, null), IWindowManager.class, "com.byted.broadcast.lite");
                    } else {
                        throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                    }
                } else {
                    View view8 = this.contentView;
                    if (view8 != null && (findViewById2 = view8.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
                        findViewById2.setVisibility(0);
                    }
                    View view9 = this.contentView;
                    if (view9 != null && (findViewById = view9.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"))) != null) {
                        findViewById.setVisibility(8);
                    }
                    Room room4 = getRoom();
                    View view10 = this.contentView;
                    l.b(view10, "contentView");
                    View findViewById10 = view10.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"));
                    if (findViewById10 != null) {
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById10, ConstraintLayout.class, "com.byted.broadcast.lite");
                        Context context4 = this.context;
                        l.b(context4, "context");
                        com.bytedance.ies.sdk.widgets.a aVar4 = this.dataCenter;
                        l.b(aVar4, "dataCenter");
                        iWindowManager = (IWindowManager) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManager(room4, false, constraintLayout3, context4, aVar4, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), null, 128, null), IWindowManager.class, "com.byted.broadcast.lite");
                    } else {
                        throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                    }
                }
                this.mWindowManager = iWindowManager;
            }
            this.mCurrentScene = a2.getA();
        }
        IWindowManager iWindowManager2 = this.mWindowManager;
        if (iWindowManager2 != null) {
            iWindowManager2.start();
        }
        VideoTalkLogParams videoTalkLogParams = this.logParams;
        RoomContext roomContext2 = getDataContext();
        if (roomContext2 == null || (a = roomContext2.a()) == null || (room = (Room) ZeusTransformUtils.preCheckCast(a.a(), Room.class, "com.byted.broadcast.lite")) == null || (str = room.getOwnerUserId()) == null) {
            str = "";
        }
        videoTalkLogParams.c(str);
        h<d> hVar = this.mLinkUserCenter;
        if (hVar != null) {
            hVar.a((h.b<d>) ZeusTransformUtils.preCheckCast(this.mUserCallback, h.b.class, "com.byted.broadcast.lite"));
        }
        AudioManagerPresenter audioManagerPresenter = new AudioManagerPresenter(getRoom(), false, this.dataCenter);
        this.mAudioManagerPresenter = audioManagerPresenter;
        audioManagerPresenter.attachView((AudioManagerPresenter.IView) ZeusTransformUtils.preCheckCast(this, AudioManagerPresenter.IView.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
        this.mTalkRoomBeginTime = System.currentTimeMillis();
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("live_type", "video_live");
        TalkRoomLogUtils.a(map, Integer.valueOf(this.mCurrentScene), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.a(map);
        TalkRoomLogUtils.a((Map<String, String>) map, this.dataCenter);
        TalkRoomLogUtils.b((Map<String, String>) map, this.dataCenter);
        com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = com.bytedance.android.livesdk.ao.b.gp;
        l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
        com.bytedance.android.livesdk.log.h.a().a("audience_voice_room_show", map, new Object[]{Room.class, s.class});
        com.bytedance.android.live.linkpk.d.h().b = System.currentTimeMillis();
        this.dataCenter.a("cmd_open_interact_manage_dialog_by_anchor", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("cmd_video_talk_invite", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        loadMatchWidget();
        autoApply();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onLiveRoomEnd() {
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null) {
            rtcManager.b(false);
        }
    }

    private final void autoApply() {
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a, t.class)) {
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite")).c(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("true", CharSequence.class, "com.byted.broadcast.lite"))) {
                checkAndApply(2, -1, 16, b.d, "video_city_auto_apply");
            }
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite")).h(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("true", CharSequence.class, "com.byted.broadcast.lite"))) {
                checkAndApply(2, -1, 16, b.a, "video_auto_link_mic");
            }
        }
    }

    private final void loadMatchWidget() {
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_BIG_PARTY_ENABLE_FAST_MATCH;
        l.b(settingKey, "LiveSettingKeys.LIVE_BIG_PARTY_ENABLE_FAST_MATCH");
        if (((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.mChatMatchWidget == null) {
            enableSubWidgetManager();
            this.mChatMatchWidget = new ChatMatchWidget();
            this.subWidgetManager.a((Widget) ZeusTransformUtils.preCheckCast(this.mChatMatchWidget, Widget.class, "com.byted.broadcast.lite"));
        }
    }

    private final void unloadMatchWidget() {
        if (this.mChatMatchWidget == null || this.subWidgetManager == null) {
            return;
        }
        this.subWidgetManager.b((Widget) ZeusTransformUtils.preCheckCast(this.mChatMatchWidget, Widget.class, "com.byted.broadcast.lite"));
        this.mChatMatchWidget = (ChatMatchWidget) ZeusTransformUtils.preCheckCast((Object) null, ChatMatchWidget.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public int getCurrentSilenceState() {
        h<d> hVar = this.mLinkUserCenter;
        d dVar = hVar != null ? (d) ZeusTransformUtils.preCheckCast(hVar.b(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), com.bytedance.android.live.linkpk.d.h().d), d.class, "com.byted.broadcast.lite") : null;
        if (dVar != null) {
            return dVar.d;
        }
        return -1;
    }

    private final void sendVideoPositionEvent(int mode) {
        this.dataCenter.a("cmd_video_talkroom_state_change", new bc(mode));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public com.bytedance.android.livesdk.chatroom.g_.e createLiveClient(String str) {
        f createVideoTalkView = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).createVideoTalkView(this.context, str, com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g == 1);
        this.mLinkView = createVideoTalkView;
        return (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.preCheckCast(createVideoTalkView, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcConfigInvocation
    public void updateConfig(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        com.ss.avframework.livestreamv2.c_.b_.e_.b i;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a2;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a3;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a4;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a5;
        a.e eVar = a.e.e;
        RoomContext roomContext = getDataContext();
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a5 = iVideoTalkRoomSubScene.a()) != null && a5.getA() == 12) {
            eVar = a.e.l;
        }
        if (bVar == null || (i = bVar.i("#1F212C")) == null || (a = i.a(eVar)) == null || (a2 = a.a(300)) == null || (a3 = a2.a(a.d.b)) == null || (a4 = a3.a(a.h.b)) == null) {
            return;
        }
        a4.d(8);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public h<d> getLinkUserCenter() {
        if (this.mLinkUserCenter == null) {
            Room room = getRoom();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            this.mLinkUserCenter = (h) ZeusTransformUtils.preCheckCast(new LinkUserInfoCenterV2(room, aVar, 8), h.class, "com.byted.broadcast.lite");
        }
        h<d> hVar = this.mLinkUserCenter;
        if (hVar != null) {
            return hVar;
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo>");
    }

    public void registLinkUserCallback(h.d dVar) {
        l.d(dVar, "callback");
        getLinkUserCenter().a((h.b<d>) ZeusTransformUtils.preCheckCast(dVar, h.b.class, "com.byted.broadcast.lite"));
    }

    public void unregistLinkUserCallback(h.d dVar) {
        l.d(dVar, "callback");
        getLinkUserCenter().b((h.b<d>) ZeusTransformUtils.preCheckCast(dVar, h.b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public GuestLinkManager getGuestLinkManager() {
        return getLinkManager();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService
    public AdminLinkManager getAdminLinkManager() {
        return getMAdminManager();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget, com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService
    public void invite(long roomId, String uid, String secUid, int layout) {
        l.d(uid, "uid");
        l.d(secUid, "secUid");
        super.invite(roomId, uid, secUid, layout);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onInviteSuccess(String str, o oVar) {
        l.d(str, "uid");
        l.d(oVar, "result");
        super.onInviteSuccess(str, oVar);
        h<d> hVar = this.mLinkUserCenter;
        if (hVar != null) {
            hVar.g(str);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService
    public void permit(d dVar) {
        l.d(dVar, "linkPlayerInfo");
        User a = dVar.a();
        l.b(a, "linkPlayerInfo.user");
        super.permit(a);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService
    public void kickOut(String userId, String secUid) {
        l.d(userId, "userId");
        l.d(secUid, "secUid");
        super.kickOut(userId, secUid, "admin_stop_normal");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void silence(String toUserId) {
        RtcManager rtcManager;
        l.d(toUserId, "toUserId");
        if (l.a(toUserId, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()) && ((rtcManager = getRtcManager()) == null || !rtcManager.getI())) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_silence_warn, "string", "ttlive_live_interact_guest_silence_warn"));
            return;
        }
        this.mIsBackGroundSilence = false;
        AudioManagerPresenter audioManagerPresenter = this.mAudioManagerPresenter;
        if (audioManagerPresenter == null) {
            l.c("mAudioManagerPresenter");
        }
        audioManagerPresenter.silence(toUserId);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void unsilence(String toUserId) {
        RtcManager rtcManager;
        l.d(toUserId, "toUserId");
        if (l.a(toUserId, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()) && ((rtcManager = getRtcManager()) == null || !rtcManager.getI())) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_silence_warn, "string", "ttlive_live_interact_guest_silence_warn"));
            return;
        }
        AudioManagerPresenter audioManagerPresenter = this.mAudioManagerPresenter;
        if (audioManagerPresenter == null) {
            l.c("mAudioManagerPresenter");
        }
        audioManagerPresenter.unSilence(toUserId);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void apply(int position, int source, String from) {
        l.d(from, "from");
        this.mApplyPosition = position;
        this.mApplySource = source;
        this.mApplyType = b.a;
        this.mMatchType = c.a;
        logAudienceClickApply();
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        checkAndApply(getLinkType(com.bytedance.android.livesdk.config.link.b.a(2, h.j())), position, 16, b.a, from);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void matchApply(int i, int i2, b bVar, c cVar, String str) {
        l.d(bVar, "applyType");
        l.d(cVar, "matchType");
        l.d(str, "fromSource");
        this.mApplyPosition = i;
        this.mApplySource = i2;
        this.mApplyType = bVar;
        this.mMatchType = cVar;
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        checkAndApply(com.bytedance.android.livesdk.config.link.b.a(2, h.j()), i, 16, bVar, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void checkAndApply(int i, int i2, int i3, b bVar, String str) {
        l.d(bVar, "applyType");
        l.d(str, "fromSource");
        w.b bVar2 = new w.b();
        bVar2.a = i;
        checkLinkPermission(OperateType.APPLY, bVar2.a, (Consumer) ZeusTransformUtils.preCheckCast(new VideoTalkRoomGuestWidget$checkAndApply$1(this, i, bVar2, i2, i3, bVar, str), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFollowGuideDialog() {
        RoomContext roomContext = getDataContext();
        if (roomContext != null) {
            roomContext.v().a(true);
            i iVar = this.mFollowGuideDialog;
            if (iVar == null || !iVar.isShowing()) {
                i iVar2 = new i(this.context, roomContext, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), false, (com.bytedance.android.live.liveinteract.api.j) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.api.j() { // from class: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$showFollowGuideDialog$1
                    public final void onFollowSuccess() {
                        b bVar;
                        c cVar;
                        int i;
                        boolean z;
                        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
                        l.b(h, "LinkInRoomDataHolder.inst()");
                        bVar = VideoTalkRoomGuestWidget.this.mApplyType;
                        h.a(bVar);
                        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
                        l.b(h2, "LinkInRoomDataHolder.inst()");
                        cVar = VideoTalkRoomGuestWidget.this.mMatchType;
                        h2.a(cVar);
                        GuestLinkManager linkManager = VideoTalkRoomGuestWidget.this.getLinkManager();
                        if (linkManager != null) {
                            i = VideoTalkRoomGuestWidget.this.mApplyPosition;
                            b bVar2 = b.a;
                            z = VideoTalkRoomGuestWidget.this.isFollowApply;
                            linkManager.a(2, i, 16, bVar2, z, "video_from_follow_guide");
                        }
                    }
                }, com.bytedance.android.live.liveinteract.api.j.class, "com.byted.broadcast.lite"));
                this.mFollowGuideDialog = iVar2;
                iVar2.show();
            }
        }
    }

    private final void logAudienceClickApply() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("room_type", getRoom().getStreamType() == LiveMode.AUDIO ? "radio" : FileUtils.VIDEO);
        map.put("audience_connection_type", "voice");
        com.bytedance.android.livesdk.log.h.a().a("audience_connection_apply", map, new Object[]{new s().a("live_detail").b("live").f("click"), s.class, Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void reply(long roomId, String secToUserId, int replyType, int linkType) {
        l.d(secToUserId, "secToUserId");
        this.isFollowApply = false;
        checkAndReply(roomId, secToUserId, replyType, getLinkType(2));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void cancelApply() {
        GuestLinkManager linkManager = getLinkManager();
        if (linkManager != null) {
            linkManager.b("cancel_application");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void switchAudioByClient(boolean isSilence) {
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null) {
            rtcManager.b(!isSilence);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void disconnect(int disconnectSource, boolean needToastWhenSuccess) {
        this.mDisconnectSource = disconnectSource;
        this.mNeedToastWhenDisconnectSuccess = needToastWhenSuccess;
        this.mDisconnectBySelf = true;
        if (this.mIsTurningOffEngine) {
            return;
        }
        this.mIsTurningOffEngine = true;
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null) {
            rtcManager.a();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onKickOut() {
        if (isViewValid() && this.isOnBackground) {
            RtcManager rtcManager = getRtcManager();
            if (rtcManager != null) {
                rtcManager.b(false);
            }
            this.dataCenter.a("data_talk_room_capture_audio_notification_show_state", false);
        }
        super.onKickOut();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public h<d> getLinkUserInfoCenter() {
        return this.mLinkUserCenter;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public boolean isEngineOn() {
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null) {
            return rtcManager.getI();
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public int getSelfSilenceType() {
        if (isEngineOn()) {
            return getCurrentSilenceState();
        }
        return -1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public SurfaceView getAnchorSurfaceView() {
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            return iWindowManager.getAnchorView();
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void resetAnchorSurfaceView(SurfaceView view) {
        l.d(view, "view");
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
            l.b(h, "LinkInRoomDataHolder.inst()");
            iWindowManager.onFirstRemoteVideoFrame(h.a(), (View) ZeusTransformUtils.preCheckCast(view, View.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onLeaveSuccess() {
        super.onLeaveSuccess();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
        becomeNormalAudience();
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        h.e("");
        this.dataCenter.a("DATA_DISCONNECT_LINK", true);
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.resetStateToNormal();
        }
        this.mIsTurningOffEngine = false;
        if (this.mNeedToastWhenDisconnectSuccess) {
            if (this.mDisconnectBySelf) {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_disconnect_audience_tips, "string", "ttlive_video_talk_disconnect_audience_tips")));
            } else {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_kickout_audience_tips, "string", "ttlive_video_talk_kickout_audience_tips")));
            }
        }
        this.mNeedToastWhenDisconnectSuccess = true;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onLeaveFailed(Throwable throwable) {
        super.onLeaveFailed(throwable);
        this.mIsTurningOffEngine = false;
        if (isViewValid()) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), throwable, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_cancel_error, "string", "ttlive_live_interact_player_cancel_error"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onCancelApplySuccess(String reqFrom) {
        l.d(reqFrom, "reqFrom");
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        h.e("");
        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interactive_apply_canceled, "string", "ttlive_interactive_apply_canceled")));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onCancelApplyFailed(String reqFrom, Throwable throwable) {
        l.d(reqFrom, "reqFrom");
        com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), throwable, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_cancel_error, "string", "ttlive_live_interact_player_cancel_error"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_video_talkroom_with_play, "layout", "ttlive_video_talkroom_with_play");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onApplySuccess(com.bytedance.android.livesdk.chatroom.model.c cVar, int i, int i2) {
        ChatMatchWidget chatMatchWidget;
        String valueOf;
        l.d(cVar, "applyResult");
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g = cVar.j;
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(1);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b = System.currentTimeMillis();
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        h.e("");
        if (isViewValid()) {
            if ((!cVar.e.booleanValue() || cVar.g) && i2 != b.c.a()) {
                boolean h2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h();
                if ((!com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a(getRoom()) || h2) && com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a() && (chatMatchWidget = this.mChatMatchWidget) != null) {
                    ChatMatchWidget.a(chatMatchWidget, null, cVar.i, false, false, null, 28, null);
                }
            }
            Boolean bool = cVar.e;
            l.b(bool, "applyResult.autoJoin");
            this.isAutoJoin = bool.booleanValue();
            this.logParams.a("apply");
            this.autoJoinApplyFull = cVar.g;
            com.bytedance.android.live.linkpk.d h3 = com.bytedance.android.live.linkpk.d.h();
            l.b(h3, "LinkInRoomDataHolder.inst()");
            h3.b(cVar.h == 1);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("live_type", "video_live");
            int i3 = this.mApplySource;
            if (i3 == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
                map.put("request_page", "seat");
            } else if (i3 == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
                map.put("request_page", "bottom");
            } else if (i3 == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
                map.put("request_page", "popup");
            }
            com.bytedance.android.live.linkpk.d h4 = com.bytedance.android.live.linkpk.d.h();
            l.b(h4, "LinkInRoomDataHolder.inst()");
            if (h4.n() == b.c) {
                com.bytedance.android.live.linkpk.d h5 = com.bytedance.android.live.linkpk.d.h();
                l.b(h5, "LinkInRoomDataHolder.inst()");
                map.put("request_page", h5.o().a());
            }
            boolean z = this.isAutoJoin;
            String str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            if (z) {
                map.put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            } else {
                map.put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            }
            map.put("guest_connection_type", "live_chat");
            map.put("is_full", this.autoJoinApplyFull ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            map.put("is_fans_guide", this.isFollowApply ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            h<d> hVar = this.mLinkUserCenter;
            if (hVar != null && (valueOf = String.valueOf(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(hVar))) != null) {
                str = valueOf;
            }
            map.put("link_cnt", str);
            IService a = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a, "ServiceManager.getServic…eractService::class.java)");
            TalkRoomLogUtils.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
            TalkRoomLogUtils.a(map);
            map.put("previous_page", ChatMatchLogger.a.a());
            if (ChatMatchLogger.a.b()) {
                map.put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                TalkRoomLogUtils.d(map);
            }
            TalkRoomLogUtils.e(map);
            TalkRoomLogUtils.a((Map<String, String>) map, this.dataCenter);
            TalkRoomLogUtils.b((Map<String, String>) map, this.dataCenter);
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar2 = com.bytedance.android.livesdk.ao.b.gp;
            l.b(cVar2, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar2.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_apply", map, new Object[]{Room.class, s.class});
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onApplyFailed(Throwable t) {
        ChatMatchWidget chatMatchWidget;
        if (isViewValid()) {
            if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.live.base.c_.b.class)) {
                au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
                if (((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() != 31101 || (chatMatchWidget = this.mChatMatchWidget) == null) {
                    return;
                }
                ChatMatchWidget.a(chatMatchWidget, null, null, false, false, null, 28, null);
                return;
            }
            com.bytedance.android.live.core.utils.o.b(this.context, t, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_apply_failed, "string", "ttlive_live_interact_apply_failed")));
        }
    }

    public void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        User user;
        if (!isViewValid() || dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite")) || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        l.b(a, "kvData.key");
        if (l.a(a, "cmd_open_interact_manage_dialog_by_anchor")) {
            com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(getRoom().getOwner()));
            return;
        }
        if (!l.a(a, "cmd_video_talk_invite") || (user = (User) ZeusTransformUtils.preCheckCast(dVar.b(), User.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            long id = getRoom().getId();
            l.b(user, "it");
            String id2 = user.getId();
            l.b(id2, "it.id");
            String secUid = user.getSecUid();
            l.b(secUid, "it.secUid");
            invite(id, id2, secUid, 16);
        } else {
            if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().g()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
            }
            LinkSlardarMonitor.a(TalkRoomOperate.INVITE);
        }
        l.b(user, "it");
        String id3 = user.getId();
        l.b(id3, "it.id");
        TalkRoomLogUtils.a("administrator", id3, "card", (Boolean) null, 8, (Object) null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void onDestroy() {
        Object obj;
        Object obj2;
        Object obj3;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        i iVar;
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar;
        String str;
        long j;
        String str2;
        VideoTalkBeInvitedDialog videoTalkBeInvitedDialog;
        VideoTalkBeInvitedDialog videoTalkBeInvitedDialog2 = this.mInvitedDialg;
        if (videoTalkBeInvitedDialog2 != null && videoTalkBeInvitedDialog2.isShowing() && (videoTalkBeInvitedDialog = this.mInvitedDialg) != null) {
            videoTalkBeInvitedDialog.dismiss();
        }
        RtcManager rtcManager = getRtcManager();
        if (rtcManager == null || !rtcManager.getI()) {
            obj = "on";
            obj2 = "off";
            obj3 = "duration";
        } else {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("live_type", "video_live");
            if (this.mInteractStartTime > 0) {
                obj = "on";
                map.put("duration", String.valueOf((System.currentTimeMillis() - this.mInteractStartTime) / 1000));
            } else {
                obj = "on";
            }
            map.put("over_type", this.mDisconnectBySelf ? "audience" : "anchor");
            map.put("connect_type", this.logParams.getA());
            if (l.a("apply", this.logParams.getA())) {
                int i = this.mApplySource;
                obj2 = "off";
                if (i == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
                    map.put("request_page", "seat");
                } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
                    map.put("request_page", "bottom");
                } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
                    map.put("request_page", "popup");
                }
                com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
                l.b(h, "LinkInRoomDataHolder.inst()");
                obj3 = "duration";
                if (h.n() == b.c) {
                    com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
                    l.b(h2, "LinkInRoomDataHolder.inst()");
                    map.put("request_page", h2.o().a());
                }
                if (this.isAutoJoin) {
                    map.put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                } else {
                    map.put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                }
            } else {
                obj2 = "off";
                obj3 = "duration";
            }
            if (this.mDisconnectBySelf) {
                int i2 = this.mDisconnectSource;
                if (i2 == com.bytedance.android.live.liveinteract.plantform.c.a.i) {
                    map.put("break_page", "seat");
                } else if (i2 == com.bytedance.android.live.liveinteract.plantform.c.a.j) {
                    map.put("break_page", "bottom");
                }
            }
            f fVar = this.mLinkView;
            if (fVar == null || fVar.c() != 0) {
                f fVar2 = this.mLinkView;
                if (fVar2 != null) {
                    j = fVar2.c();
                    str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                } else {
                    str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                    j = 0;
                }
                map.put("camera_duration", String.valueOf(j / 1000));
            } else {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            map.put("distribute_status", LinkDistributeSettingDialog.a.b());
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = com.bytedance.android.livesdk.ao.b.gp;
            l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? obj : obj2);
            map.put("talk_duration", String.valueOf(this.talkDurationHelper.b()));
            map.put("live_type", "video_live");
            TalkRoomLogUtils.a(map, Integer.valueOf(this.mCurrentScene), (Integer) null, 4, (Object) null);
            TalkRoomLogUtils.a(map);
            map.put("previous_page", ChatMatchLogger.a.a());
            if (ChatMatchLogger.a.b()) {
                map.put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                TalkRoomLogUtils.d(map);
            }
            TalkRoomLogUtils.e(map);
            TalkRoomLogUtils.a((Map<String, String>) map, this.dataCenter);
            TalkRoomLogUtils.b((Map<String, String>) map, this.dataCenter);
            h<d> hVar = this.mLinkUserCenter;
            if (hVar == null || (str2 = String.valueOf(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(hVar))) == null) {
                str2 = str;
            }
            map.put("link_cnt", str2);
            map.put("is_camera_open", isCameraOn() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : str);
            if (l.a(this.logParams.getA(), "invite")) {
                map.put("from_user_id", this.logParams.getB());
                if (l.a(this.logParams.getB(), this.logParams.getC())) {
                    map.put("from_user_type", "anchor");
                } else {
                    map.put("from_user_type", "admin");
                }
            }
            com.bytedance.android.livesdk.log.h.a().a("guest_connection_over", map, new Object[]{Room.class, s.class});
        }
        this.onlineList.clear();
        this.surfaceViewMap.clear();
        SwitchCameraManager switchCameraManager = this.cameraManager;
        if (switchCameraManager != null) {
            switchCameraManager.d();
        }
        super.onDestroy();
        com.bytedance.android.livesdk.chatroom.g_.e liveVideoClient = getLiveVideoClient();
        if (liveVideoClient != null) {
            liveVideoClient.f();
        }
        resetStateToNormal();
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.end();
        }
        sendVideoPositionEvent(1);
        com.bytedance.android.live.linkpk.d.h().a(false);
        this.mComposedDisposable.clear();
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar2 = this.mInviteAndPermitDialog;
        if (aVar2 != null && aVar2.isShowing() && (aVar = this.mInviteAndPermitDialog) != null) {
            aVar.dismiss();
        }
        i iVar2 = this.mFollowGuideDialog;
        if (iVar2 != null && iVar2.isShowing() && (iVar = this.mFollowGuideDialog) != null) {
            iVar.dismiss();
        }
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map2.put("live_type", "video_live");
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.mTalkRoomBeginTime;
        long j3 = (currentTimeMillis - j2) / 1000;
        map2.put(obj3, String.valueOf((j3 < 0 || j2 <= 0) ? 0L : j3));
        map2.put("function_type", "radio");
        TalkRoomLogUtils.a(map2, Integer.valueOf(this.mCurrentScene), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.a(map2);
        TalkRoomLogUtils.a((Map<String, String>) map2, this.dataCenter);
        TalkRoomLogUtils.b((Map<String, String>) map2, this.dataCenter);
        com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar2 = com.bytedance.android.livesdk.ao.b.gp;
        l.b(cVar2, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map2.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar2.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? obj : obj2);
        com.bytedance.android.livesdk.log.h.a().a("voice_room_watch_duration", map2, new Object[]{Room.class, s.class});
        RoomContext roomContext = getDataContext();
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null) {
            iVideoTalkRoomSubScene.c();
        }
        this.talkDurationHelper.a();
    }

    public final void onSei(String sei) {
        if (this.isViewValid && !isEngineOn()) {
            this.mSeiHelper.a(sei);
        }
    }

    public final boolean interceptCloseRoom(Runnable runnable, boolean skippingToOtherRoom) {
        MutableLiveData<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a> a;
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) ZeusTransformUtils.preCheckCast(j.a(ChatMatchWidget.a, ChatMatchViewModel.class), ChatMatchViewModel.class, "com.byted.broadcast.lite");
        if (((chatMatchViewModel == null || (a = chatMatchViewModel.a()) == null) ? null : (com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a) ZeusTransformUtils.preCheckCast(a.getValue(), com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a.class, "com.byted.broadcast.lite")) != null) {
            return false;
        }
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a2, t.class)) {
            String c = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).c();
            if (c != null && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(c, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("true", CharSequence.class, "com.byted.broadcast.lite"))) {
                return false;
            }
            String h = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).h();
            if (h != null && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(h, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("true", CharSequence.class, "com.byted.broadcast.lite"))) {
                return false;
            }
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a3 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a3, "LinkPlayerState.inst()");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            return false;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a4 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a4, "LinkPlayerState.inst()");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(a4.q(), Integer.class, "com.byted.broadcast.lite");
        if (num2 == null || 2 != num2.intValue()) {
            return false;
        }
        new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4).c(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_exit_room_confirm, "string", "ttlive_live_interact_player_exit_room_confirm")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener(this, runnable2) { // from class: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$interceptCloseRoom$1
            final /* synthetic */ Runnable $runnable;
            final /* synthetic */ VideoTalkRoomGuestWidget this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.$runnable = runnable3;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                this.this$0.mInteractRoomCloseRunnable = (Runnable) ZeusTransformUtils.wrapperContextForParams(this.$runnable, Runnable.class, "com.byted.broadcast.lite");
                this.this$0.mDisconnectBySelf = true;
                this.this$0.leaveChannel("leave_normally");
                this.this$0.mDisconnectBySelf = true;
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$interceptCloseRoom$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
        return true;
    }

    private final void becomeNormalAudience() {
        Runnable runnable = this.mInteractRoomCloseRunnable;
        if (runnable != null) {
            runnable.run();
        }
        this.mInteractRoomCloseRunnable = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }

    public final e.b getMPushInfoCallback() {
        return this.mPushInfoCallback;
    }

    public final void setMPushInfoCallback(e.b bVar) {
        this.mPushInfoCallback = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onPushStreamQuality(long videoBitrate, long audioBitrate) {
        super.onPushStreamQuality(videoBitrate, audioBitrate);
        StringBuilder sb = new StringBuilder();
        sb.append(videoBitrate);
        sb.append(' ');
        sb.append(audioBitrate);
        Logger.d("bitrate_callback", sb.toString());
        e.b bVar = this.mPushInfoCallback;
        if (bVar != null) {
            bVar.a(videoBitrate, audioBitrate);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onTalkStateUpdated(String[] linkIds, boolean[] talkStates, int[] talkVolumes) {
        super.onTalkStateUpdated(linkIds, talkStates, talkVolumes);
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onTalkStateUpdated(linkIds, talkStates);
        }
        this.talkDurationHelper.a(linkIds, talkStates, talkVolumes);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onError(long code, Exception exception) {
        super.onError(code, exception);
        Logger.e("ttlive_link", "onError: " + exception);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_unrecoverable_error_happened, "string", "ttlive_live_interact_unrecoverable_error_happened"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartFailed(long code, Exception exception) {
        super.onStartFailed(code, exception);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_turn_on_failed_common, "string", "ttlive_live_interact_turn_on_failed_common"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartSuccess() {
        String str;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        super.onStartSuccess();
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        com.bytedance.android.livesdk.message.linker.a k = h.k();
        if (k != null) {
            if (k.c) {
                RtcManager rtcManager = getRtcManager();
                if (rtcManager != null) {
                    String str2 = k.b;
                    l.b(str2, "it.linkmicIdStr");
                    rtcManager.a(str2, false);
                }
                RtcManager rtcManager2 = getRtcManager();
                if (rtcManager2 != null) {
                    String str3 = k.b;
                    l.b(str3, "it.linkmicIdStr");
                    rtcManager2.b(str3, false);
                }
                RtcManager rtcManager3 = getRtcManager();
                if (rtcManager3 != null) {
                    String a2 = getDataHolder().a();
                    l.b(a2, "dataHolder.anchorInteractId");
                    rtcManager3.a(a2, true);
                }
                RtcManager rtcManager4 = getRtcManager();
                if (rtcManager4 != null) {
                    String a3 = getDataHolder().a();
                    l.b(a3, "dataHolder.anchorInteractId");
                    rtcManager4.b(a3, true);
                }
            } else {
                RtcManager rtcManager5 = getRtcManager();
                if (rtcManager5 != null) {
                    String str4 = k.b;
                    l.b(str4, "it.linkmicIdStr");
                    rtcManager5.a(str4, true);
                }
                RtcManager rtcManager6 = getRtcManager();
                if (rtcManager6 != null) {
                    String str5 = k.b;
                    l.b(str5, "it.linkmicIdStr");
                    rtcManager6.b(str5, true);
                }
                RtcManager rtcManager7 = getRtcManager();
                if (rtcManager7 != null) {
                    String a4 = getDataHolder().a();
                    l.b(a4, "dataHolder.anchorInteractId");
                    rtcManager7.a(a4, false);
                }
                RtcManager rtcManager8 = getRtcManager();
                if (rtcManager8 != null) {
                    String a5 = getDataHolder().a();
                    l.b(a5, "dataHolder.anchorInteractId");
                    rtcManager8.b(a5, false);
                }
            }
        }
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onStart();
        }
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        l.b(h2, "LinkInRoomDataHolder.inst()");
        if (h2.l()) {
            RtcManager rtcManager9 = getRtcManager();
            if (rtcManager9 != null) {
                rtcManager9.b(false);
            }
            com.bytedance.android.live.linkpk.d h3 = com.bytedance.android.live.linkpk.d.h();
            l.b(h3, "LinkInRoomDataHolder.inst()");
            h3.b(false);
        } else {
            RtcManager rtcManager10 = getRtcManager();
            if (rtcManager10 != null) {
                rtcManager10.b(true);
            }
        }
        f fVar = this.mLinkView;
        if (fVar != null) {
            com.bytedance.android.live.linkpk.d h4 = com.bytedance.android.live.linkpk.d.h();
            l.b(h4, "LinkInRoomDataHolder.inst()");
            String b = h4.b();
            if (b == null) {
                b = "";
            }
            onRemoteVideoMute(b, Boolean.valueOf(!fVar.a()));
            if (fVar.a()) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(this.surfaceViewMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.linkpk.d h5 = com.bytedance.android.live.linkpk.d.h();
                l.b(h5, "LinkInRoomDataHolder.inst()");
                map.put(h5.b(), fVar.b());
                IWindowManager iWindowManager2 = this.mWindowManager;
                if (iWindowManager2 != null) {
                    com.bytedance.android.live.linkpk.d h6 = com.bytedance.android.live.linkpk.d.h();
                    l.b(h6, "LinkInRoomDataHolder.inst()");
                    iWindowManager2.onFirstRemoteVideoFrame(h6.b(), (View) ZeusTransformUtils.preCheckCast(fVar.b(), View.class, "com.byted.broadcast.lite"));
                }
                if (isNeedCountDown() && ZeusTransformUtils.instanceOf(this.mWindowManager, EqualTalkRoomWindowManager.class)) {
                    this.mIsCountDowning = true;
                    IWindowManager iWindowManager3 = this.mWindowManager;
                    if (iWindowManager3 == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager");
                    }
                    ((EqualTalkRoomWindowManager) ZeusTransformUtils.preCheckCast(iWindowManager3, EqualTalkRoomWindowManager.class, "com.byted.broadcast.lite")).setNeedCountDown();
                }
            }
            if (com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g == 1) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gj;
                l.b(cVar, "LivePluginProperties.LINK_BEAUTY_TIP");
                Boolean value = cVar.getValue();
                l.b(value, "LivePluginProperties.LINK_BEAUTY_TIP.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && com.bytedance.android.livesdk.config.link.b.a()) {
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.gj;
                    l.b(cVar2, "LivePluginProperties.LINK_BEAUTY_TIP");
                    cVar2.setValue(false);
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_beauty_tip, "string", "ttlive_interact_beauty_tip"));
                }
            }
        }
        this.mDisconnectBySelf = false;
        this.mInteractStartTime = System.currentTimeMillis();
        RoomContext roomContext = getDataContext();
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null) {
            if (a.getA() == 12 && this.mCurrentScene != 12) {
                switchScene$default(this, 12, 0, 2, null);
            } else if (a.getA() == 8 && this.mCurrentScene != 8) {
                List<Integer> b2 = a.b();
                if (b2 == null) {
                    b2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                if (b2.contains(2)) {
                    switchScene(8, 10);
                } else {
                    switchScene(8, 8);
                }
            }
        }
        com.bytedance.android.live.linkpk.d h7 = com.bytedance.android.live.linkpk.d.h();
        l.b(h7, "LinkInRoomDataHolder.inst()");
        String b3 = h7.b();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(b3, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || charSequence.length() == 0)) {
            this.talkDurationHelper.a(b3);
        } else {
            this.talkDurationHelper.a();
        }
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map2.put("live_type", "video_live");
        int i = this.mApplySource;
        if (i == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
            map2.put("request_page", "seat");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
            map2.put("request_page", "bottom");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
            map2.put("request_page", "popup");
        } else {
            map2.put("request_page", "");
        }
        com.bytedance.android.live.linkpk.d h8 = com.bytedance.android.live.linkpk.d.h();
        l.b(h8, "LinkInRoomDataHolder.inst()");
        if (h8.n() == b.c) {
            com.bytedance.android.live.linkpk.d h9 = com.bytedance.android.live.linkpk.d.h();
            l.b(h9, "LinkInRoomDataHolder.inst()");
            map2.put("request_page", h9.o().a());
        }
        map2.put("connect_type", this.logParams.getA());
        map2.put("type", this.logParams.getA());
        boolean a6 = l.a(this.logParams.getA(), "apply");
        String str6 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        if (a6) {
            if (this.isAutoJoin) {
                map2.put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            } else {
                map2.put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            }
        }
        map2.put("guest_connection_type", "live_chat");
        h<d> hVar = this.mLinkUserCenter;
        if (hVar == null || (str = String.valueOf(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(hVar))) == null) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map2.put("link_cnt", str);
        map2.put("is_candidate", this.autoJoinApplyFull ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        map2.put("is_fans_guide", this.isFollowApply ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        IService a7 = com.bytedance.android.live.m.e.a(IInteractService.class);
        l.b(a7, "ServiceManager.getServic…eractService::class.java)");
        TalkRoomLogUtils.a(map2, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a7, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.a(map2);
        if (isCameraOn()) {
            str6 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        }
        map2.put("is_camera_open", str6);
        map2.put("previous_page", ChatMatchLogger.a.a());
        if (ChatMatchLogger.a.b()) {
            map2.put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            TalkRoomLogUtils.d(map2);
        }
        TalkRoomLogUtils.e(map2);
        TalkRoomLogUtils.a((Map<String, String>) map2, this.dataCenter);
        TalkRoomLogUtils.b((Map<String, String>) map2, this.dataCenter);
        com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar3 = com.bytedance.android.livesdk.ao.b.gp;
        l.b(cVar3, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map2.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar3.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
        if (l.a(this.logParams.getA(), "invite")) {
            map2.put("from_user_id", this.logParams.getB());
            if (l.a(this.logParams.getB(), this.logParams.getC())) {
                map2.put("from_user_type", "anchor");
            } else {
                map2.put("from_user_type", "admin");
            }
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_success", map2, new Object[]{Room.class, s.class});
        this.isFollowApply = false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndSuccess() {
        String str;
        com.bytedance.android.livesdk.chatroom.g_.e liveVideoClient = getLiveVideoClient();
        if (liveVideoClient != null) {
            liveVideoClient.f();
        }
        setLiveVideoClient((com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite"));
        super.onEndSuccess();
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onStopSuccess();
        }
        this.talkDurationHelper.a();
        if (isViewValid()) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("live_type", "video_live");
            if (this.mInteractStartTime > 0) {
                map.put("duration", String.valueOf((System.currentTimeMillis() - this.mInteractStartTime) / 1000));
            }
            map.put("over_type", this.mDisconnectBySelf ? "audience" : "anchor");
            map.put("connect_type", this.logParams.getA());
            boolean a = l.a(this.logParams.getA(), "apply");
            String str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
            if (a) {
                int i = this.mApplySource;
                if (i == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
                    map.put("request_page", "seat");
                } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
                    map.put("request_page", "bottom");
                } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
                    map.put("request_page", "popup");
                }
                com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
                l.b(h, "LinkInRoomDataHolder.inst()");
                if (h.n() == b.c) {
                    com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
                    l.b(h2, "LinkInRoomDataHolder.inst()");
                    map.put("request_page", h2.o().a());
                }
                if (this.isAutoJoin) {
                    map.put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                } else {
                    map.put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                }
            }
            if (this.mDisconnectBySelf) {
                int i2 = this.mDisconnectSource;
                if (i2 == com.bytedance.android.live.liveinteract.plantform.c.a.i) {
                    map.put("break_page", "seat");
                } else if (i2 == com.bytedance.android.live.liveinteract.plantform.c.a.j) {
                    map.put("break_page", "bottom");
                }
            }
            f fVar = this.mLinkView;
            if (fVar == null || fVar.c() != 0) {
                f fVar2 = this.mLinkView;
                map.put("camera_duration", String.valueOf((fVar2 != null ? fVar2.c() : 0L) / 1000));
            }
            map.put("is_camera_open", isCameraOn() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = com.bytedance.android.livesdk.ao.b.gp;
            l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
            map.put("talk_duration", String.valueOf(this.talkDurationHelper.b()));
            map.put("live_type", "video_live");
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            TalkRoomLogUtils.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
            TalkRoomLogUtils.a(map);
            map.put("distribute_status", LinkDistributeSettingDialog.a.b());
            map.put("previous_page", ChatMatchLogger.a.a());
            if (ChatMatchLogger.a.b()) {
                map.put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                TalkRoomLogUtils.d(map);
            }
            TalkRoomLogUtils.e(map);
            TalkRoomLogUtils.a((Map<String, String>) map, this.dataCenter);
            TalkRoomLogUtils.b((Map<String, String>) map, this.dataCenter);
            h<d> hVar = this.mLinkUserCenter;
            if (hVar == null || (str = String.valueOf(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(hVar))) == null) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            map.put("link_cnt", str);
            if (!isCameraOn()) {
                str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            map.put("is_camera_open", str2);
            if (l.a(this.logParams.getA(), "invite")) {
                map.put("from_user_id", this.logParams.getB());
                if (l.a(this.logParams.getB(), this.logParams.getC())) {
                    map.put("from_user_type", "anchor");
                } else {
                    map.put("from_user_type", "admin");
                }
            }
            com.bytedance.android.livesdk.log.h.a().a("guest_connection_over", map, new Object[]{Room.class, s.class});
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onUserJoined(String interactId) {
        l.d(interactId, "interactId");
        super.onUserJoined(interactId);
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onUserJoin(interactId);
        }
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        com.bytedance.android.livesdk.message.linker.a k = h.k();
        if (k != null) {
            if (k.c) {
                RtcManager rtcManager = getRtcManager();
                if (rtcManager != null) {
                    String str = k.b;
                    l.b(str, "it.linkmicIdStr");
                    rtcManager.a(str, false);
                }
                RtcManager rtcManager2 = getRtcManager();
                if (rtcManager2 != null) {
                    String str2 = k.b;
                    l.b(str2, "it.linkmicIdStr");
                    rtcManager2.b(str2, false);
                }
                RtcManager rtcManager3 = getRtcManager();
                if (rtcManager3 != null) {
                    String a = getDataHolder().a();
                    l.b(a, "dataHolder.anchorInteractId");
                    rtcManager3.a(a, true);
                }
                RtcManager rtcManager4 = getRtcManager();
                if (rtcManager4 != null) {
                    String a2 = getDataHolder().a();
                    l.b(a2, "dataHolder.anchorInteractId");
                    rtcManager4.b(a2, true);
                    return;
                }
                return;
            }
            RtcManager rtcManager5 = getRtcManager();
            if (rtcManager5 != null) {
                String str3 = k.b;
                l.b(str3, "it.linkmicIdStr");
                rtcManager5.a(str3, true);
            }
            RtcManager rtcManager6 = getRtcManager();
            if (rtcManager6 != null) {
                String str4 = k.b;
                l.b(str4, "it.linkmicIdStr");
                rtcManager6.b(str4, true);
            }
            RtcManager rtcManager7 = getRtcManager();
            if (rtcManager7 != null) {
                String a3 = getDataHolder().a();
                l.b(a3, "dataHolder.anchorInteractId");
                rtcManager7.a(a3, false);
            }
            RtcManager rtcManager8 = getRtcManager();
            if (rtcManager8 != null) {
                String a4 = getDataHolder().a();
                l.b(a4, "dataHolder.anchorInteractId");
                rtcManager8.b(a4, false);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onAudioStatusChange(int silenceStatus) {
        if (isViewValid()) {
            if (silenceStatus == 0) {
                RtcManager rtcManager = getRtcManager();
                if (rtcManager != null) {
                    rtcManager.b(true);
                }
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_unsilince_hint, "string", "ttlive_live_interact_unsilince_hint"));
                return;
            }
            if (silenceStatus != 1 && silenceStatus != 2) {
                if (silenceStatus != 3) {
                    return;
                }
                RtcManager rtcManager2 = getRtcManager();
                if (rtcManager2 != null) {
                    rtcManager2.b(false);
                }
                getLinkUserCenter().a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), com.bytedance.android.live.linkpk.d.h().d, 3);
                return;
            }
            RtcManager rtcManager3 = getRtcManager();
            if (rtcManager3 != null) {
                rtcManager3.b(false);
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_silence_by_anchor, "string", "ttlive_live_interact_silence_by_anchor"));
            if (this.isOnBackground) {
                this.dataCenter.a("data_talk_room_capture_audio_notification_show_state", false);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onUnSilenceSuccess(String toUserId) {
        User c;
        l.d(toUserId, "toUserId");
        if (l.a(toUserId, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            RtcManager rtcManager = getRtcManager();
            if (rtcManager != null) {
                rtcManager.b(true);
            }
            if (!this.mIsBackGroundSilence) {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_unsilence_audience_tips, "string", "ttlive_video_talk_unsilence_audience_tips")));
            }
            this.mIsBackGroundSilence = false;
        } else {
            h<d> linkUserInfoCenter = getLinkUserInfoCenter();
            if (linkUserInfoCenter != null && (c = linkUserInfoCenter.c(toUserId)) != null) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c.getNickName(), CharSequence.class, "com.byted.broadcast.lite")) || c.getNickName().length() <= 10) {
                    au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_unsilence_anchor_tips, "string", "ttlive_video_talk_unsilence_anchor_tips"), new Object[]{c.getNickName()}));
                } else {
                    au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_unsilence_anchor_tips, "string", "ttlive_video_talk_unsilence_anchor_tips"), new Object[]{c.getNickName().subSequence(0, 10).toString() + "..."}));
                }
            }
        }
        LinkSlardarMonitor.d(toUserId);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onSilenceFailed(String toUserId, Throwable e) {
        l.d(toUserId, "toUserId");
        LinkSlardarMonitor.c(toUserId, e);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onSilenceSuccess(String toUserId) {
        User c;
        l.d(toUserId, "toUserId");
        if (l.a(toUserId, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            RtcManager rtcManager = getRtcManager();
            if (rtcManager != null) {
                rtcManager.b(false);
            }
            if (!this.mIsBackGroundSilence) {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_silence_audience_tips, "string", "ttlive_video_talk_silence_audience_tips")));
            }
        } else {
            h<d> linkUserInfoCenter = getLinkUserInfoCenter();
            if (linkUserInfoCenter != null && (c = linkUserInfoCenter.c(toUserId)) != null) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c.getNickName(), CharSequence.class, "com.byted.broadcast.lite")) || c.getNickName().length() <= 10) {
                    au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_silence_anchor_tips, "string", "ttlive_video_talk_silence_anchor_tips"), new Object[]{c.getNickName()}));
                } else {
                    au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_silence_anchor_tips, "string", "ttlive_video_talk_silence_anchor_tips"), new Object[]{c.getNickName().subSequence(0, 10).toString() + "..."}));
                }
            }
        }
        LinkSlardarMonitor.c(toUserId);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onUnSilenceFailed(String toUserId, Throwable e) {
        l.d(toUserId, "toUserId");
        if (ZeusTransformUtils.instanceOf(e, com.bytedance.android.live.base.c_.b.class)) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(e, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        }
        LinkSlardarMonitor.d(toUserId, e);
    }

    public void onPause() {
        com.ss.avframework.livestreamv2.c_.j d;
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null && rtcManager.getI()) {
            if (!((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).enableCaptureAudioOnBackground(true) && getCurrentSilenceState() == 0) {
                RtcManager rtcManager2 = getRtcManager();
                if (rtcManager2 != null) {
                    rtcManager2.c();
                }
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
                if (activity != null && !activity.isFinishing()) {
                    this.mIsBackGroundSilence = true;
                    getLinkUserCenter().a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), com.bytedance.android.live.linkpk.d.h().d, 3);
                    AudioManagerPresenter audioManagerPresenter = this.mAudioManagerPresenter;
                    if (audioManagerPresenter == null) {
                        l.c("mAudioManagerPresenter");
                    }
                    String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                    l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                    audioManagerPresenter.silence(b, 1);
                    setSilencedOnBackground(true);
                }
            }
            getLinkUserCenter().g();
            f fVar = this.mLinkView;
            if (fVar != null && (d = fVar.d()) != null) {
                d.d();
            }
        }
        this.isOnBackground = true;
        super.onPause();
    }

    public void onResume() {
        com.ss.avframework.livestreamv2.c_.j d;
        RtcManager rtcManager;
        super.onResume();
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onResume();
        }
        this.isOnBackground = false;
        RtcManager rtcManager2 = getRtcManager();
        if (rtcManager2 == null || !rtcManager2.getI()) {
            return;
        }
        RtcManager rtcManager3 = getRtcManager();
        if (rtcManager3 != null) {
            rtcManager3.a(false, "onResume");
        }
        getLinkUserCenter().h();
        if (getCurrentSilenceState() == 3 && (rtcManager = getRtcManager()) != null) {
            rtcManager.b();
        }
        this.dataCenter.a("cmd_interact_state_change", new v(3));
        if (getCurrentSilenceState() == 3) {
            AudioManagerPresenter audioManagerPresenter = this.mAudioManagerPresenter;
            if (audioManagerPresenter == null) {
                l.c("mAudioManagerPresenter");
            }
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
            audioManagerPresenter.unSilence(b);
            setSilencedOnBackground(false);
        }
        f fVar = this.mLinkView;
        if (fVar == null || (d = fVar.d()) == null) {
            return;
        }
        d.b();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReceiveInvite(ca caVar) {
        l.d(caVar, "message");
        super.onReceiveInvite(caVar);
        this.logParams.a("invite");
        VideoTalkLogParams videoTalkLogParams = this.logParams;
        String str = caVar.x;
        l.b(str, "message.fromUserId");
        videoTalkLogParams.b(str);
        VideoTalkBeInvitedDialog newInstance = VideoTalkBeInvitedDialog.INSTANCE.newInstance(getRoom(), caVar);
        this.mInvitedDialg = newInstance;
        if (newInstance != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            newInstance.show(fragmentActivity != null ? fragmentActivity.getSupportFragmentManager() : null, "VideoTalkBeInvitedDialog");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReceivePermit(ca caVar) {
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        l.d(caVar, "message");
        if (caVar.T != 0) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g = caVar.T;
        }
        RoomContext roomContext = getDataContext();
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null) {
            Integer valueOf = Integer.valueOf(a.getA());
            if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue() == 12)) {
                valueOf = null;
            }
            if (valueOf != null) {
                ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue();
                com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g = caVar.T;
            }
        }
        if (com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g == 2) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_auto_audio, "string", "ttlive_interact_auto_audio"), 1);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_auto_video, "string", "ttlive_interact_auto_video"), 1);
        }
        super.onReceivePermit(caVar);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrame(String linkId, SurfaceView surfaceView, int width, int height) {
        super.onFirstRemoteVideoFrame(linkId, surfaceView, width, height);
        ((Map) ZeusTransformUtils.preCheckCast(this.surfaceViewMap, Map.class, "com.byted.broadcast.lite")).put(linkId, surfaceView);
        if (surfaceView != null) {
            surfaceView.setTag(new n(Integer.valueOf(width), Integer.valueOf(height)));
        }
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onFirstRemoteVideoFrame(linkId, (View) ZeusTransformUtils.preCheckCast(surfaceView, View.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        if (l.a(linkId, h.a())) {
            ((Map) ZeusTransformUtils.preCheckCast(this.anchorSurfaceMap, Map.class, "com.byted.broadcast.lite")).put(linkId, surfaceView);
            return;
        }
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        l.b(h2, "LinkInRoomDataHolder.inst()");
        com.bytedance.android.livesdk.message.linker.a k = h2.k();
        if (k == null || !l.a(linkId, k.b)) {
            return;
        }
        ((Map) ZeusTransformUtils.preCheckCast(this.anchorSurfaceMap, Map.class, "com.byted.broadcast.lite")).put(linkId, surfaceView);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public boolean isNeedCountDown() {
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        RoomContext roomContext = getDataContext();
        return (roomContext == null || (r = roomContext.r()) == null || (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null || (a = iVideoTalkRoomSubScene.a()) == null || a.getA() != 12 || com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g != 1) ? false : true;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinSuccess(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.w> dVar) {
        IWindowManager iWindowManager;
        l.d(dVar, "response");
        super.onJoinSuccess(dVar);
        SwitchCameraManager switchCameraManager = this.cameraManager;
        if (switchCameraManager != null) {
            switchCameraManager.c();
        }
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        if (!com.bytedance.android.livesdk.config.link.b.a(false, h.j())) {
            if (this.isFollowApply) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_follow_connect_hint, "string", "ttlive_live_interact_guest_follow_connect_hint"));
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_intersct_guest_connect_hint, "string", "ttlive_live_intersct_guest_connect_hint"));
            }
        }
        b.a aVar = com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.ChatRoomDistributeTipsDialog.a;
        Context context = this.context;
        l.b(context, "context");
        aVar.a(context, ((com.bytedance.android.livesdk.chatroom.model.w) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.w.class, "com.byted.broadcast.lite")).b);
        SettingKey<LinkAudioInviteGuideConfig> settingKey = LiveConfigSettingKeys.LIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_AUDIENCE;
        l.b(settingKey, "LiveConfigSettingKeys.LI…ITE_GUIDE_CONFIG_AUDIENCE");
        if (((LinkAudioInviteGuideConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LinkAudioInviteGuideConfig.class, "com.byted.broadcast.lite")).enabled != 1 || (iWindowManager = this.mWindowManager) == null) {
            return;
        }
        iWindowManager.startInviteGuideEffect();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onLinkTurnOn() {
        Log.e("VideoTalkRoom", "VideoTalkRoomGuestWidget:onLinkTurnOn");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinFailed(Throwable throwable) {
        super.onJoinFailed(throwable);
        if (this.autoJoinApplyFull) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_auto_apply_join_failed, "string", "ttlive_live_interact_auto_apply_join_failed"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onRemoteVideoMute(String interactId, Boolean mute) {
        l.d(interactId, "interactId");
        super.onRemoteVideoMute(interactId, mute);
        ((Map) ZeusTransformUtils.preCheckCast(this.videoState, Map.class, "com.byted.broadcast.lite")).put(interactId, mute);
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onRemoteVideoMute(interactId, l.a(mute, true));
        }
    }

    public final void onInteractIconClick() {
        if (!isViewValid() || this.context == null) {
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(this.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_login_tip, "string", "ttlive_live_interact_login_tip"))).setSource(IHostPlugin.ENTER_FROM_LINKMIC_TYPE).setFromType(0).build()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(getAutoUnbindTransformer(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a, "LinkPlayerState.inst()");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a.q(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
            l.b(h, "LinkInRoomDataHolder.inst()");
            com.bytedance.android.livesdk.config.link.b.a(2, h.j());
            apply(-1, com.bytedance.android.live.liveinteract.plantform.c.a.c, "video_interact_icon_click");
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a2, "LinkPlayerState.inst()");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
        if (num2 != null && 1 == num2.intValue()) {
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a(getRoom())) {
                return;
            }
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a()) {
                ChatMatchWidget chatMatchWidget = this.mChatMatchWidget;
                if (chatMatchWidget != null) {
                    ChatMatchWidget.a(chatMatchWidget, null, null, false, false, null, 28, null);
                    return;
                }
                return;
            }
            Context context = this.context;
            l.b(context, "context");
            new com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.d(context, this.dataCenter, -1, false).show();
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a3 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a3, "LinkPlayerState.inst()");
        Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
        if (num3 != null && 2 == num3.intValue()) {
            h<d> linkUserInfoCenter = getLinkUserInfoCenter();
            d dVar = linkUserInfoCenter != null ? (d) ZeusTransformUtils.preCheckCast(linkUserInfoCenter.b(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(), com.bytedance.android.live.linkpk.d.h().d), d.class, "com.byted.broadcast.lite") : null;
            if (dVar != null) {
                this.dataCenter.a("data_self_is_silenced", Boolean.valueOf(dVar.d != 0));
            }
            IService a4 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a4, "ServiceManager.getServic…eractService::class.java)");
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a4, IInteractService.class, "com.byted.broadcast.lite")).isEnableTalkRoomEmoji()) {
                DynamicEmojiDialog.Companion companion = DynamicEmojiDialog.INSTANCE;
                Context context2 = this.context;
                l.b(context2, "context");
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                l.b(aVar, "dataCenter");
                companion.newInstance(context2, aVar, true, "bottom").show();
                return;
            }
            Context context3 = this.context;
            l.b(context3, "context");
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
            new VideoTalkRoomManageDialog(context3, null, false, b).setParams("bottom").show();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReplySuccess(com.bytedance.android.livesdk.chatroom.model.interact.a aVar, int i) {
        l.d(aVar, "result");
        super.onReplySuccess(aVar, i);
        if (i == dq.Agree.ordinal()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_start_link, "string", "ttlive_interact_start_link"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReplyFailed(Throwable throwable) {
        super.onReplyFailed(throwable);
        if (isViewValid()) {
            com.bytedance.android.live.core.utils.o.a(this.context, throwable);
        }
    }

    public int getReadWaitingListNum() {
        return getMReadWaitingListNum();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService
    public void showInviteAndPermitDialog(int currentItem, String requestPage, int position) {
        l.d(requestPage, "requestPage");
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")).a(currentItem, requestPage, position);
            this.mInviteAndPermitDialog = a;
            if (a != null) {
                Context context = this.context;
                if (context == null) {
                    throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                }
                a.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void showInviteDialog(String requestPage) {
        l.d(requestPage, "requestPage");
        if (isViewValid()) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")).a(requestPage);
            this.mInviteDialogForGuest = a;
            if (a != null) {
                Context context = this.context;
                if (context == null) {
                    throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                }
                a.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCamera
    public void switchCamera(final boolean z, boolean z2, boolean z3, boolean z4, ISwitchCallback iSwitchCallback) {
        Checker<Object> b;
        final ISwitchCallback iSwitchCallback2 = (ISwitchCallback) ZeusTransformUtils.wrapperContextForParams(iSwitchCallback, ISwitchCallback.class, "com.byted.broadcast.lite");
        if (z && z2) {
            if (iSwitchCallback2 != null) {
                iSwitchCallback2.onSuccess();
            }
            f fVar = this.mLinkView;
            if (fVar != null) {
                fVar.a(true);
                return;
            }
            return;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gf;
        l.b(cVar, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !z4) {
            logSwitchCamera();
        }
        int i = z ? 1 : 2;
        Context context = this.context;
        l.b(context, "context");
        OperateType operateType = OperateType.APPLY;
        Room room = getRoom();
        String a = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a();
        if (a == null) {
            a = "";
        }
        LinkCheckPermissionParams linkCheckPermissionParams = new LinkCheckPermissionParams(context, 16, operateType, i, room, a);
        if (z3) {
            b = LinkPermissionCheckerFactory.a(false, 1, null);
        } else {
            b = LinkPermissionCheckerFactory.b();
        }
        b.a(linkCheckPermissionParams, (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Object>(this, iSwitchCallback2, z) { // from class: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$switchCamera$1
            final /* synthetic */ ISwitchCallback $callback;
            final /* synthetic */ boolean $openCamera;
            final /* synthetic */ VideoTalkRoomGuestWidget this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                ISwitchCallback iSwitchCallback3 = (ISwitchCallback) ZeusTransformUtils.wrapperContextForParams(iSwitchCallback2, ISwitchCallback.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.$callback = iSwitchCallback3;
                this.$openCamera = z;
            }

            @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
            public void onFailure(BaseCheckException baseCheckException) {
                l.d(baseCheckException, "exception");
                ISwitchCallback iSwitchCallback3 = this.$callback;
                if (iSwitchCallback3 != null) {
                    iSwitchCallback3.onError((Exception) ZeusTransformUtils.preCheckCast(baseCheckException, Exception.class, "com.byted.broadcast.lite"));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x0118  */
            @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResult(com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams r6, java.lang.Object r7) {
                /*
                    Method dump skipped, instructions count: 289
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget$switchCamera$1.onResult(com.bytedance.android.live.liveinteract.plantform.f.b_.b, java.lang.Object):void");
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void logSwitchCamera() {
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        RoomContext roomContext = getDataContext();
        map.put("function_type", (roomContext == null || (r = roomContext.r()) == null || (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null || (a = iVideoTalkRoomSubScene.a()) == null || a.getA() != 12) ? "radio" : "party");
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", "guest");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", isCameraOn() ? "off" : "on");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_connection_type", FileUtils.VIDEO);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connect_type", this.logParams.getA());
        if (l.a(this.logParams.getA(), "apply")) {
            int i = this.mApplySource;
            if (i == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "seat");
            } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "bottom");
            } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "popup");
            }
            if (this.isAutoJoin) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            } else {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_approve_needed", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            }
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_audience_connection_user_camera_open_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCamera
    public boolean isCameraOn() {
        f fVar = this.mLinkView;
        return fVar != null && fVar.a();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public boolean isCameraFront() {
        com.ss.avframework.livestreamv2.c_.j d;
        j.a q;
        f fVar = this.mLinkView;
        return (fVar == null || (d = fVar.d()) == null || (q = d.q()) == null || q.E() != 1) ? false : true;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void switchScene(ca caVar) {
        a.e eVar;
        Object obj;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        r<IVideoTalkRoomSubScene> r2;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
        SwitchSceneWithPlayModeEvent a;
        List<Integer> b;
        l.d(caVar, "linkMicMessage");
        this.isVideoFriend = false;
        RoomContext roomContext = getDataContext();
        if (roomContext != null && (r2 = roomContext.r()) != null && (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene2.a()) != null && (b = a.b()) != null) {
            if (!b.contains(1)) {
                b = null;
            }
            if (b != null) {
                this.isVideoFriend = true;
            }
        }
        RoomContext roomContext2 = getDataContext();
        if (roomContext2 != null && (r = roomContext2.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null) {
            iVideoTalkRoomSubScene.a(new SwitchSceneWithPlayModeEvent(caVar.a(), caVar.Q));
        }
        List<com.bytedance.android.live.liveinteract.multianchor.g.e> list = caVar.R;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.liveinteract.multianchor.g.e eVar2 = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.onlineList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    d dVar = (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite");
                    User user = eVar2.a;
                    String id = user != null ? user.getId() : null;
                    User a2 = dVar.a();
                    if (l.a(id, a2 != null ? a2.getId() : null)) {
                        break;
                    }
                }
                d dVar2 = (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite");
                if (dVar2 == null) {
                    l.b(eVar2, "linkUser");
                    arrayList.add(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(eVar2, false, 1, (Object) null));
                } else {
                    d j = dVar2.j();
                    l.b(j, "newPlayerInfo");
                    l.b(eVar2, "linkUser");
                    com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(j, eVar2, false, 2, (Object) null);
                    arrayList.add(j);
                }
            }
            this.onlineList.clear();
            this.onlineList.addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite"));
        }
        RtcManager rtcManager = getRtcManager();
        if (rtcManager == null || !rtcManager.getI()) {
            return;
        }
        RtcManager rtcManager2 = getRtcManager();
        if (rtcManager2 != null) {
            rtcManager2.b(caVar.F);
        }
        if (caVar.O == 12) {
            eVar = a.e.l;
        } else {
            eVar = a.e.e;
        }
        RtcManager rtcManager3 = getRtcManager();
        if (rtcManager3 != null) {
            rtcManager3.a(eVar);
        }
        if (caVar.O == 8 && this.mIsCountDowning) {
            endCountDown();
        }
        List<Integer> list2 = caVar.Q;
        if (list2 == null) {
            list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        if (list2.contains(2)) {
            switchScene(caVar.O, 10);
        } else {
            switchScene$default(this, caVar.O, 0, 2, null);
        }
    }

    static /* synthetic */ void switchScene$default(VideoTalkRoomGuestWidget videoTalkRoomGuestWidget, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        videoTalkRoomGuestWidget.switchScene(i, i2);
    }

    private final void switchScene(int toScene, int ver) {
        View findViewById;
        View findViewById2;
        View findViewById3;
        View findViewById4;
        View findViewById5;
        View findViewById6;
        View findViewById7;
        if (this.isViewValid && this.mCurrentScene != toScene) {
            getLinkUserCenter().a((List<com.bytedance.android.live.liveinteract.multianchor.g.g>) null);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("live_type", "video_live");
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.mTalkRoomBeginTime;
            long j2 = (currentTimeMillis - j) / 1000;
            if (j2 < 0 || j <= 0) {
                j2 = 0;
            }
            map.put("duration", String.valueOf(j2));
            TalkRoomLogUtils.a(map, Integer.valueOf(this.mCurrentScene), (Integer) null, 4, (Object) null);
            if (this.isVideoFriend) {
                map.put("play_type", "video_friend");
                this.isVideoFriend = false;
            }
            TalkRoomLogUtils.a((Map<String, String>) map, this.dataCenter);
            TalkRoomLogUtils.b((Map<String, String>) map, this.dataCenter);
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = com.bytedance.android.livesdk.ao.b.gp;
            l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
            com.bytedance.android.livesdk.log.h.a().a("voice_room_watch_duration", map, new Object[]{Room.class, s.class});
            this.mTalkRoomBeginTime = System.currentTimeMillis();
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map2.put("live_type", "video_live");
            TalkRoomLogUtils.a(map2, Integer.valueOf(toScene), (Integer) null, 4, (Object) null);
            TalkRoomLogUtils.a(map2);
            TalkRoomLogUtils.a((Map<String, String>) map2, this.dataCenter);
            TalkRoomLogUtils.b((Map<String, String>) map2, this.dataCenter);
            com.bytedance.android.livesdk.ao.c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar2 = com.bytedance.android.livesdk.ao.b.gp;
            l.b(cVar2, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
            map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar2.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "off" : "on");
            com.bytedance.android.livesdk.log.h.a().a("audience_voice_room_show", map2, new Object[]{Room.class, s.class});
            this.mCurrentScene = toScene;
            if (toScene != 8) {
                if (toScene != 12) {
                    return;
                }
                loadGuestBattleWidget();
                View view = this.contentView;
                if (view != null && (findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
                    findViewById7.setVisibility(8);
                }
                View view2 = this.contentView;
                if (view2 != null && (findViewById6 = view2.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"))) != null) {
                    findViewById6.setVisibility(8);
                }
                IWindowManager iWindowManager = this.mWindowManager;
                if (iWindowManager != null) {
                    iWindowManager.end();
                }
                Room room = getRoom();
                View view3 = this.contentView;
                l.b(view3, "contentView");
                View findViewById8 = view3.findViewById(ZeusTransformUtils.mapRes(R.id.nine_window_layout, "id", "nine_window_layout"));
                if (findViewById8 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById8, ConstraintLayout.class, "com.byted.broadcast.lite");
                    Context context = this.context;
                    l.b(context, "context");
                    com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                    l.b(aVar, "dataCenter");
                    EqualTalkRoomWindowManager equalTalkRoomWindowManager = new EqualTalkRoomWindowManager(room, false, constraintLayout, context, aVar, (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), null, 64, null);
                    equalTalkRoomWindowManager.setLoadFromGuestSwitchScene(isEngineOn());
                    IWindowManager iWindowManager2 = (IWindowManager) ZeusTransformUtils.preCheckCast(equalTalkRoomWindowManager, IWindowManager.class, "com.byted.broadcast.lite");
                    this.mWindowManager = iWindowManager2;
                    if (iWindowManager2 != null) {
                        iWindowManager2.start();
                        return;
                    }
                    return;
                }
                throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
            }
            unloadGuestBattleWidget();
            View view4 = this.contentView;
            if (view4 != null && (findViewById5 = view4.findViewById(ZeusTransformUtils.mapRes(R.id.nine_window_layout, "id", "nine_window_layout"))) != null) {
                findViewById5.setVisibility(8);
            }
            IWindowManager iWindowManager3 = this.mWindowManager;
            if (iWindowManager3 != null) {
                iWindowManager3.end();
            }
            if (ver == 10) {
                View view5 = this.contentView;
                if (view5 != null && (findViewById4 = view5.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"))) != null) {
                    findViewById4.setVisibility(0);
                }
                View view6 = this.contentView;
                if (view6 != null && (findViewById3 = view6.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
                    findViewById3.setVisibility(8);
                }
                Room room2 = getRoom();
                View view7 = this.contentView;
                l.b(view7, "contentView");
                View findViewById9 = view7.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"));
                if (findViewById9 != null) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById9, ConstraintLayout.class, "com.byted.broadcast.lite");
                    Context context2 = this.context;
                    l.b(context2, "context");
                    com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
                    l.b(aVar2, "dataCenter");
                    this.mWindowManager = (IWindowManager) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManagerV2(room2, false, constraintLayout2, context2, aVar2, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), null, 128, null), IWindowManager.class, "com.byted.broadcast.lite");
                } else {
                    throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                }
            } else {
                View view8 = this.contentView;
                if (view8 != null && (findViewById2 = view8.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
                    findViewById2.setVisibility(0);
                }
                View view9 = this.contentView;
                if (view9 != null && (findViewById = view9.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"))) != null) {
                    findViewById.setVisibility(8);
                }
                Room room3 = getRoom();
                View view10 = this.contentView;
                l.b(view10, "contentView");
                View findViewById10 = view10.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"));
                if (findViewById10 != null) {
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById10, ConstraintLayout.class, "com.byted.broadcast.lite");
                    Context context3 = this.context;
                    l.b(context3, "context");
                    com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
                    l.b(aVar3, "dataCenter");
                    this.mWindowManager = (IWindowManager) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManager(room3, false, constraintLayout3, context3, aVar3, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), null, 128, null), IWindowManager.class, "com.byted.broadcast.lite");
                } else {
                    throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                }
            }
            IWindowManager iWindowManager4 = this.mWindowManager;
            if (iWindowManager4 != null) {
                iWindowManager4.start();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void showBeautyDialog(int linkType, InteractBeautyPreviewDialog.Callback callback) {
        InteractBeautyPreviewDialog.Callback callback2 = (InteractBeautyPreviewDialog.Callback) ZeusTransformUtils.wrapperContextForParams(callback, InteractBeautyPreviewDialog.Callback.class, "com.byted.broadcast.lite");
        if (callback2 != null) {
            callback2.onConfirm();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService
    public void lockPosition(int position, int lockStatus) {
        AdminLinkManager mAdminManager = getMAdminManager();
        Context context = this.context;
        l.b(context, "context");
        mAdminManager.a(context, position, lockStatus);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcInvocation
    public void beforeStartEngine() {
        f fVar;
        com.ss.avframework.livestreamv2.c_.j d;
        super.beforeStartEngine();
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null) {
            f fVar2 = this.mLinkView;
            rtcManager.a((fVar2 == null || fVar2.a()) ? false : true);
        }
        if (!this.isOnBackground || (fVar = this.mLinkView) == null || (d = fVar.d()) == null) {
            return;
        }
        d.d();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onAnchorSwitchStream(ch chVar) {
        IWindowManager iWindowManager;
        IWindowManager iWindowManager2;
        l.d(chVar, "message");
        super.onAnchorSwitchStream(chVar);
        com.bytedance.android.livesdk.message.linker.b bVar = chVar.v;
        if (bVar != null) {
            com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
            l.b(h, "LinkInRoomDataHolder.inst()");
            com.bytedance.android.livesdk.message.linker.a k = h.k();
            if (k != null) {
                k.c = bVar.a;
                if (bVar.a) {
                    RtcManager rtcManager = getRtcManager();
                    if (rtcManager != null) {
                        String str = k.b;
                        l.b(str, "it.linkmicIdStr");
                        rtcManager.a(str, false);
                    }
                    RtcManager rtcManager2 = getRtcManager();
                    if (rtcManager2 != null) {
                        String str2 = k.b;
                        l.b(str2, "it.linkmicIdStr");
                        rtcManager2.b(str2, false);
                    }
                    RtcManager rtcManager3 = getRtcManager();
                    if (rtcManager3 != null) {
                        String a = getDataHolder().a();
                        l.b(a, "dataHolder.anchorInteractId");
                        rtcManager3.a(a, true);
                    }
                    RtcManager rtcManager4 = getRtcManager();
                    if (rtcManager4 != null) {
                        String a2 = getDataHolder().a();
                        l.b(a2, "dataHolder.anchorInteractId");
                        rtcManager4.b(a2, true);
                    }
                    String str3 = k.b;
                    if (str3 == null || this.anchorSurfaceMap.get(str3) == null || (iWindowManager2 = this.mWindowManager) == null) {
                        return;
                    }
                    iWindowManager2.onFirstRemoteVideoFrame(str3, (View) ZeusTransformUtils.preCheckCast(this.anchorSurfaceMap.get(str3), View.class, "com.byted.broadcast.lite"));
                    return;
                }
                RtcManager rtcManager5 = getRtcManager();
                if (rtcManager5 != null) {
                    String str4 = k.b;
                    l.b(str4, "it.linkmicIdStr");
                    rtcManager5.a(str4, true);
                }
                RtcManager rtcManager6 = getRtcManager();
                if (rtcManager6 != null) {
                    String str5 = k.b;
                    l.b(str5, "it.linkmicIdStr");
                    rtcManager6.b(str5, true);
                }
                RtcManager rtcManager7 = getRtcManager();
                if (rtcManager7 != null) {
                    String a3 = getDataHolder().a();
                    l.b(a3, "dataHolder.anchorInteractId");
                    rtcManager7.a(a3, false);
                }
                RtcManager rtcManager8 = getRtcManager();
                if (rtcManager8 != null) {
                    String a4 = getDataHolder().a();
                    l.b(a4, "dataHolder.anchorInteractId");
                    rtcManager8.b(a4, false);
                }
                String a5 = getDataHolder().a();
                if (a5 == null || this.anchorSurfaceMap.get(a5) == null || (iWindowManager = this.mWindowManager) == null) {
                    return;
                }
                iWindowManager.onFirstRemoteVideoFrame(a5, (View) ZeusTransformUtils.preCheckCast(this.anchorSurfaceMap.get(a5), View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager.CallBack
    public HashMap<String, Boolean> getVideoState() {
        return this.videoState;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager.CallBack
    public HashMap<String, View> getSurfaceViewMap() {
        return this.surfaceViewMap;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager.CallBack
    public ArrayList<d> getOnlineList() {
        return this.onlineList;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager.CallBack
    public void endCountDown() {
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null) {
            rtcManager.k();
        }
        this.mIsCountDowning = false;
    }

    public boolean isVersionSupported(int ver) {
        if (ver == 9) {
            switchScene$default(this, 12, 0, 2, null);
            return true;
        }
        if (!this.seiVerList.contains(Integer.valueOf(ver))) {
            return false;
        }
        switchScene(8, ver);
        return true;
    }

    public void onTalkStateUpdated(String[] ids, boolean[] talkStates) {
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onTalkStateUpdated(ids, talkStates);
        }
    }

    public void onSeiUpdated(SeiAppData sei) {
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager != null) {
            iWindowManager.onSeiUpdated(sei);
        }
    }

    /* renamed from: guestLinkView, reason: from getter */
    public f getMLinkView() {
        return this.mLinkView;
    }
}
