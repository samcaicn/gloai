package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.audiencerecord.ILiveBacktrackService;
import com.bytedance.android.livesdk.chatroom.event.bb;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.ui.PkStreamManager;
import com.bytedance.android.livesdk.chatroom.utils.LivePlayerSeiHelper;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.LiveToBFeatureConfig;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.bytedance.android.livesdk.floatview.VideoInnerFloatManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdkapi.ILiveParentLoadingView;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.model.CropSeiData;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerStatusController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEngine;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.IVideoViewCropper;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.w;

/* compiled from: LivePlayerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010f\u001a\u00020gH\u0002J \u0010h\u001a\u00020g2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020j2\u0006\u0010l\u001a\u00020mH\u0002J\u0018\u0010n\u001a\u00020g2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020jH\u0002J \u0010o\u001a\u00020g2\u0006\u0010p\u001a\u00020q2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020jH\u0002J\u0006\u0010r\u001a\u00020gJ\u0006\u0010s\u001a\u00020gJ\b\u0010t\u001a\u00020gH\u0002J\u0019\u0010u\u001a\u00020\u00072\n\b\u0002\u0010v\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0002\u0010wJ\u0018\u0010x\u001a\u00020g2\u0006\u0010y\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020]H\u0002J\b\u0010z\u001a\u00020\u0007H\u0002J\b\u0010{\u001a\u00020\u0007H\u0002J\u0014\u0010|\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020j0}H\u0002J\u0017\u0010~\u001a\u00020g2\u0006\u0010\u007f\u001a\u00020]2\u0007\u0010\u0080\u0001\u001a\u00020\u0007J\u0011\u0010\u0081\u0001\u001a\u00020g2\u0006\u0010\u007f\u001a\u00020]H\u0002J\t\u0010\u0082\u0001\u001a\u00020gH\u0002J\t\u0010\u0083\u0001\u001a\u00020gH\u0002J#\u0010\u0084\u0001\u001a\u00020g2\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020]0\u0088\u0001H\u0002J\t\u0010\u0089\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u008a\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u008b\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u008c\u0001\u001a\u00020gH\u0002J!\u0010\u008d\u0001\u001a\u00020g2\u0006\u0010\u007f\u001a\u00020]2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020jH\u0002J,\u0010\u008e\u0001\u001a\u00020g2\b\u0010\u008f\u0001\u001a\u00030\u0090\u00012\u0006\u0010k\u001a\u00020j2\u0006\u0010i\u001a\u00020j2\u0007\u0010\u0091\u0001\u001a\u00020jH\u0002J\u0011\u0010\u0092\u0001\u001a\u00020\u00072\u0006\u0010y\u001a\u00020\u0007H\u0002J\t\u0010\u0093\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u0094\u0001\u001a\u00020gH\u0002J\t\u0010\u0095\u0001\u001a\u00020gH\u0002J\u0014\u0010\u0096\u0001\u001a\u00020g2\t\u0010\u0097\u0001\u001a\u0004\u0018\u000100H\u0016J\t\u0010\u0098\u0001\u001a\u00020gH\u0016J$\u0010\u0099\u0001\u001a\u00020g2\u0013\u0010\u009a\u0001\u001a\u000e\u0012\u0007\b\u0001\u0012\u00030\u009c\u0001\u0018\u00010\u009b\u0001H\u0016¢\u0006\u0003\u0010\u009d\u0001J\u0007\u0010\u009e\u0001\u001a\u00020gJ$\u0010\u009f\u0001\u001a\u00020g2\u0013\u0010\u009a\u0001\u001a\u000e\u0012\u0007\b\u0001\u0012\u00030\u009c\u0001\u0018\u00010\u009b\u0001H\u0016¢\u0006\u0003\u0010\u009d\u0001J\t\u0010 \u0001\u001a\u00020gH\u0002J\t\u0010¡\u0001\u001a\u00020gH\u0016J\t\u0010¢\u0001\u001a\u00020gH\u0002J\t\u0010£\u0001\u001a\u00020gH\u0016J\u0010\u0010¤\u0001\u001a\u00020g2\u0007\u0010¥\u0001\u001a\u00020\u0007J\t\u0010¦\u0001\u001a\u00020gH\u0016J\t\u0010§\u0001\u001a\u00020gH\u0016J\u0007\u0010¨\u0001\u001a\u00020gJ\u0007\u0010©\u0001\u001a\u00020gJ\u001e\u0010ª\u0001\u001a\u00020g2\t\u0010«\u0001\u001a\u0004\u0018\u00010M2\b\u0010p\u001a\u0004\u0018\u00010qH\u0002J\u0015\u0010¬\u0001\u001a\u00020g2\n\u0010\u00ad\u0001\u001a\u0005\u0018\u00010®\u0001H\u0002J\t\u0010¯\u0001\u001a\u00020gH\u0002J\u0012\u0010°\u0001\u001a\u00020g2\u0007\u0010±\u0001\u001a\u00020\u0007H\u0002J\u0007\u0010²\u0001\u001a\u00020gJ\t\u0010³\u0001\u001a\u00020gH\u0016J\u0018\u0010³\u0001\u001a\u00020g2\u0007\u0010\u0091\u0001\u001a\u00020j2\u0006\u0010\u007f\u001a\u00020]J \u0010´\u0001\u001a\u00020g2\u0007\u0010µ\u0001\u001a\u00020\u00072\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020jJ\u0014\u0010¶\u0001\u001a\u00020g2\t\b\u0002\u0010·\u0001\u001a\u00020\u0007H\u0007J\u001a\u0010¸\u0001\u001a\u00020g2\u0006\u0010\u007f\u001a\u00020]2\u0007\u0010¹\u0001\u001a\u00020\u0007H\u0002J\u001a\u0010º\u0001\u001a\u00020g2\u0007\u0010»\u0001\u001a\u00020\u00072\u0006\u0010\u007f\u001a\u00020]H\u0002J\t\u0010¼\u0001\u001a\u00020gH\u0002J\t\u0010½\u0001\u001a\u00020gH\u0002J\t\u0010¾\u0001\u001a\u00020\u0007H\u0002J\u000f\u0010¿\u0001\u001a\u00020g2\u0006\u0010\u007f\u001a\u00020]J\t\u0010À\u0001\u001a\u00020gH\u0002J\t\u0010Á\u0001\u001a\u00020gH\u0002J\u0007\u0010Â\u0001\u001a\u00020gJ\u0011\u0010Ã\u0001\u001a\u00020g2\b\u0010Ä\u0001\u001a\u00030Å\u0001R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010$\"\u0004\b.\u0010&R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u000204X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u00109\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010A\u001a\n C*\u0004\u0018\u00010B0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bD\u0010ER\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010L\u001a\u0004\u0018\u00010M8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u001a\u0010P\u001a\u00020QX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00070WX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u001f\"\u0004\b[\u0010!R\u0010\u0010\\\u001a\u0004\u0018\u00010]X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u000e\u0010`\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00070WX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Æ\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LivePlayerWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/chatroom/ui/PkStreamManager$Callback;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "adapterMarginTop", "", "backgroundBelowVideoView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getBackgroundBelowVideoView", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "setBackgroundBelowVideoView", "(Lcom/bytedance/android/live/core/widget/HSImageView;)V", "backgroundCover", "Landroid/view/View;", "getBackgroundCover", "()Landroid/view/View;", "setBackgroundCover", "(Landroid/view/View;)V", "backgroundView", "getBackgroundView", "setBackgroundView", "frameBitmap", "Landroid/graphics/Bitmap;", "frameView", "Landroid/widget/ImageView;", "getFragment", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "getGetFragment", "()Lkotlin/jvm/functions/Function0;", "setGetFragment", "(Lkotlin/jvm/functions/Function0;)V", "inPkMode", "getInPkMode", "()Z", "setInPkMode", "(Z)V", "interactionFragment", "Lcom/bytedance/android/live/room/IInteractionFragment;", "getInteractionFragment", "()Lcom/bytedance/android/live/room/IInteractionFragment;", "setInteractionFragment", "(Lcom/bytedance/android/live/room/IInteractionFragment;)V", "isInteracting", "setInteracting", "latestConfig", "Landroid/content/res/Configuration;", "livePlayerSeiHelper", "Lcom/bytedance/android/livesdk/chatroom/utils/LivePlayerSeiHelper;", "loadingViewContainer", "Landroid/view/ViewGroup;", "getLoadingViewContainer", "()Landroid/view/ViewGroup;", "setLoadingViewContainer", "(Landroid/view/ViewGroup;)V", "mInteractPlayViewManager", "Lcom/bytedance/android/livesdk/chatroom/ui/InteractPlayViewManager;", "getMInteractPlayViewManager", "()Lcom/bytedance/android/livesdk/chatroom/ui/InteractPlayViewManager;", "setMInteractPlayViewManager", "(Lcom/bytedance/android/livesdk/chatroom/ui/InteractPlayViewManager;)V", "mPkStreamManager", "Lcom/bytedance/android/livesdk/chatroom/ui/PkStreamManager;", "multiHandler", "Lcom/bytedance/android/live/liveinteract/multianchor/IMultiPlayerProxy;", "kotlin.jvm.PlatformType", "getMultiHandler", "()Lcom/bytedance/android/live/liveinteract/multianchor/IMultiPlayerProxy;", "multiHandler$delegate", "Lkotlin/Lazy;", "networkToastHelper", "Lcom/bytedance/android/livesdk/chatroom/detail/RoomNetworkToastHelper;", "parentLoadingView", "Lcom/bytedance/android/livesdkapi/ILiveParentLoadingView;", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "getPlayerClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "getPlayerView", "()Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "setPlayerView", "(Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;)V", "resetPlayerObserver", "Landroidx/lifecycle/Observer;", "roomEngine", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEngine;", "getRoomEngine", "setRoomEngine", "seiRaw", "", "getSession", "()Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "showSwitchResolutionToast", "startPullObserver", "uiHandler", "Landroid/os/Handler;", "videoViewCropper", "Lcom/bytedance/android/livesdkapi/view/IVideoViewCropper;", "adaptSplitScreen", "", "adaptStatusBar", "width", "", "height", "layoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "addFrameView", "addRenderViewToCurPlayerView", "renderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "cancelNetworkToast", "checkRoomAndPlayDecodeState", "configAfterSmooth", "curOrientationIsPortrait", "newOrientation", "(Ljava/lang/Integer;)Z", "dispatchToMultiTransfer", "isPortrait", "enableBackgroundStop", "getLocalBgStopSwitch", "getVideoSize", "Lkotlin/Pair;", "hideBackground", "reason", "needCheck", "hideBackgroundFailed", "hideParentBackground", "hideVideoBackground", "initBackground", "streamType", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "bgUrls", "", "isCropStreamInteract", "isOpenVideoFloatWindowOrPipMode", "isSeiCropVideoEnable", "loadSharedPlayer", "logResizeVideoView", "movePlayerPosition", "params", "Landroid/view/ViewGroup$MarginLayoutParams;", "screenWidth", "needDispatchToMultiTransfer", "needToastQualityChange", "notifyVideoOrientationEventIfDiff", "observeRoomEvent", "onConfigurationChanged", "newConfig", "onDestroy", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onInvisible", "onLoad", "onMultiHandleExit", "onPause", "onPlaying", "onResume", "onScrollStateChange", "isScroll", "onStop", "onUnload", "onVisible", "pauseStream", "realLoadShareView", "previewClient", "registerPlayerEvent", "owner", "Landroidx/lifecycle/LifecycleOwner;", "removeFrameView", "resetPlayer", "needRelease", "resetSizeAndPositionFromPkMode", "resizeVideoView", "resizeViewWhenCrop", "useCrop", "resumeStream", "isBackground", "sendBackgroundCheckLog", "bgViewIsVisible", "sendBackgroundLog", "isShow", "setSmoothBackground", "setupVideoBackgroundShow", "shouldShowStallToast", "showBackground", "showVideoBackground", "startPlayStatusCheck", "stopRoomWithoutReleasePlayer", "switchQuality", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LiveSwitchVideoQualityEvent;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LivePlayerWidget extends LiveRecyclableWidget implements PkStreamManager.a {
    private final RoomSession A;
    public AbsLivePlayerView a;
    public HSImageView b;
    public View c;
    public HSImageView d;
    public ViewGroup e;
    public Function0<? extends IRoomEngine> f;
    public Function0<? extends Fragment> g;
    private com.bytedance.android.live.room.e h;
    private IVideoViewCropper i;
    private ILiveParentLoadingView j;
    private final com.bytedance.android.livesdk.chatroom.detail.f k;
    private final PkStreamManager l;
    private InteractPlayViewManager m;
    private boolean n;
    private boolean o;
    private Configuration p;
    private ImageView q;
    private Bitmap r;
    private boolean s;
    private String t;
    private final LivePlayerSeiHelper u;
    private final kotlin.g v;
    private boolean w;
    private final Handler x;
    private final Observer<Boolean> y;
    private final Observer<Boolean> z;

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean F() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.bytedance.android.live.liveinteract.multianchor.b y() {
        return (com.bytedance.android.live.liveinteract.multianchor.b) ZeusTransformUtils.preCheckCast(this.v.a(), com.bytedance.android.live.liveinteract.multianchor.b.class, "com.byted.broadcast.lite");
    }

    public void a(Object[] objArr) {
    }

    public final void n() {
        a(this, false, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Observer<Boolean> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LiveRoomPlayer.setCurInfo(LivePlayerWidget.this.getA().getAl(), LivePlayerWidget.this.getA().getT());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Observer<Boolean> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            IRoomEventHub eventHub;
            MutableLiveData playing;
            if (bool == null || bool.booleanValue()) {
                return;
            }
            ILivePlayerClient x = LivePlayerWidget.this.x();
            if (kotlin.jvm.internal.l.a((x == null || (eventHub = x.getEventHub()) == null || (playing = eventHub.getPlaying()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(playing.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                LivePlayerWidget.this.a("recover from illegal status", false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Observer<Boolean> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LivePlayerWidget.this.a("show replay generating", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Observer<Boolean> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LivePlayerWidget.this.a("media first frame", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Observer<Boolean> {
        i() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LivePlayerWidget.this.O();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Observer<Boolean> {
        k() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LivePlayerWidget.this.H();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Observer<Boolean> {
        l() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LivePlayerWidget.this.getA().getJ().t().setValue(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m<T> implements Observer<String> {
        final /* synthetic */ w.a b;

        m(w.a aVar) {
            this.b = aVar;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            IVideoViewCropper iVideoViewCropper;
            InteractPlayViewManager m;
            if (LivePlayerWidget.this.isViewValid) {
                if (LivePlayerWidget.this.getA().getZ() != LiveMode.THIRD_PARTY && str != null) {
                    PkStreamManager pkStreamManager = LivePlayerWidget.this.l;
                    kotlin.jvm.internal.l.b(str, "sei");
                    pkStreamManager.a(str, LivePlayerWidget.this.c(), LivePlayerWidget.this.getA());
                }
                if (str != null && (m = LivePlayerWidget.this.getM()) != null) {
                    kotlin.jvm.internal.l.b(str, "sei");
                    m.a(str, LivePlayerWidget.this.c());
                }
                String a = LivePlayerWidget.this.u.a(LivePlayerWidget.this.t, str);
                LivePlayerWidget.this.t = a;
                LivePlayerWidget livePlayerWidget = LivePlayerWidget.this;
                Configuration configuration = livePlayerWidget.p;
                boolean a2 = livePlayerWidget.a(configuration != null ? Integer.valueOf(configuration.orientation) : null);
                boolean e = LivePlayerWidget.this.e(a2);
                if (!e && LivePlayerWidget.this.y().b()) {
                    LivePlayerWidget.this.G();
                    LivePlayerWidget.this.a(com.bytedance.android.live.core.utils.an.b(), "onMultiHandleReset");
                }
                if (a != null && e) {
                    LivePlayerWidget.this.a(a2, a);
                }
                if (this.b.a) {
                    com.bytedance.ies.sdk.widgets.a aVar = LivePlayerWidget.this.dataCenter;
                    if (aVar != null) {
                        aVar.a("data_first_frame_sei", str);
                    }
                    this.b.a = false;
                }
                if (LivePlayerWidget.this.getH() == null) {
                    return;
                }
                if (LivePlayerWidget.this.L() && (iVideoViewCropper = LivePlayerWidget.this.i) != null) {
                    iVideoViewCropper.onSeiUpdate(0L, str);
                }
                com.bytedance.android.live.room.e h = LivePlayerWidget.this.getH();
                if (h != null) {
                    h.a(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n<T> implements Observer<kotlin.n<? extends Integer, ? extends Integer>> {
        n() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((kotlin.n) ZeusTransformUtils.preCheckCast(obj, kotlin.n.class, "com.byted.broadcast.lite"));
        }

        public final void a(kotlin.n<Integer, Integer> nVar) {
            com.bytedance.ies.sdk.widgets.a aVar;
            MutableLiveData isPortrait;
            if (nVar == null || !LivePlayerWidget.this.isViewValid) {
                return;
            }
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(nVar.c(), Number.class, "com.byted.broadcast.lite")).intValue();
            int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(nVar.d(), Number.class, "com.byted.broadcast.lite")).intValue();
            LivePlayerWidget.this.getA().j(intValue > intValue2);
            if (!LivePlayerWidget.this.getA().getX() && LivePlayerWidget.this.getA().getW() == 0) {
                if (LivePlayerWidget.this.getH() != null) {
                    com.bytedance.android.livesdk.u.j.b().b("ttlive_room_exit", "onVideoSizeChanged cause to hide interaction; id" + LivePlayerWidget.this.getA().getAl());
                    com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(1));
                    return;
                }
                Context context = LivePlayerWidget.this.context;
                if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                    context = null;
                }
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
                if (activity != null) {
                    activity.setRequestedOrientation(1);
                }
                LivePlayerWidget.this.getA().a(1);
                LiveRequest ai = LivePlayerWidget.this.getA().getAi();
                if (ai == null || (isPortrait = ai.isPortrait()) == null) {
                    return;
                }
                isPortrait.setValue(true);
                return;
            }
            if (intValue != 0 && intValue2 != 0) {
                LivePlayerWidget.this.a(com.bytedance.android.live.core.utils.an.b(), "onVideoSizeChanged");
            }
            if (LivePlayerWidget.this.getH() == null || (aVar = LivePlayerWidget.this.dataCenter) == null) {
                return;
            }
            aVar.a("cmd_video_orientation_changed", new bb(LivePlayerWidget.this.getA().getX(), LivePlayerWidget.this.getA().getY()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o<T> implements Observer<String> {
        o() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            LivePlayerWidget.this.getA().getJ().t().setValue(false);
            if (LivePlayerWidget.this.getA().getF()) {
                LivePlayerWidget.this.getA().m(false);
                if (LivePlayerWidget.this.n) {
                    au.a(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_switch_quality_failed_tip, "string", "ttlive_live_switch_quality_failed_tip")));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p<T> implements Observer<Boolean> {
        p() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (bool == null || LivePlayerWidget.this.getA().getN() || !bool.booleanValue()) {
                return;
            }
            LivePlayerWidget.this.getA().getJ().r().setValue(true);
            LivePlayerWidget.this.k.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q<T> implements Observer<Boolean> {
        q() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            LivePlayerWidget.this.getA().getJ().s().setValue(true);
            LivePlayerWidget.this.k();
            if (LivePlayerWidget.this.getA().getF()) {
                LivePlayerWidget.this.getA().m(false);
                if (LivePlayerWidget.this.n) {
                    au.a(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_switch_quality_success_tip, "string", "ttlive_live_switch_quality_success_tip")));
                }
            }
            InteractPlayViewManager m = LivePlayerWidget.this.getM();
            if (m != null) {
                m.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r<T> implements Observer<Boolean> {
        final /* synthetic */ w.c b;

        r(w.c cVar) {
            this.b = cVar;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            this.b.a = SystemClock.elapsedRealtime();
            if (!LivePlayerWidget.this.I()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class s<T> implements Observer<Boolean> {
        final /* synthetic */ LivePlayerWidget a;
        final /* synthetic */ w.c b;
        final /* synthetic */ List c;

        s(LivePlayerWidget livePlayerWidget, w.c cVar, List list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = livePlayerWidget;
            this.b = cVar;
            this.c = list2;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (this.b.a == 0) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - this.b.a > 3000) {
                if (this.a.F()) {
                    au.a(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_quality_low_tip, "string", "ttlive_live_quality_low_tip")));
                }
                this.c.clear();
            } else if (elapsedRealtime - this.b.a > 1000) {
                this.c.add(Long.valueOf(elapsedRealtime));
                if (this.c.size() < 3 || elapsedRealtime - ((Number) ZeusTransformUtils.preCheckCast(this.c.remove(0), Number.class, "com.byted.broadcast.lite")).longValue() >= 10000 || !this.a.F()) {
                    return;
                }
                au.a(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_quality_low_tip, "string", "ttlive_live_quality_low_tip")));
            }
        }
    }

    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class u<T> implements Observer<Boolean> {
        u() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (bool != null) {
                LivePlayerWidget.this.f(bool.booleanValue());
            }
        }
    }

    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "pull", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class x<T> implements Observer<Boolean> {
        x() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            IRoomEventHub eventHub;
            MutableLiveData playing;
            if (!kotlin.jvm.internal.l.a(bool, true)) {
                return;
            }
            LivePlayerWidget livePlayerWidget = LivePlayerWidget.this;
            ILivePlayerClient x = livePlayerWidget.x();
            Boolean bool2 = null;
            LivePlayerWidget.a(livePlayerWidget, x != null ? x.getLifecycleOwner() : null);
            LivePlayerWidget.this.c().setVisibility(0);
            ILivePlayerClient x2 = LivePlayerWidget.this.x();
            if (x2 != null && (eventHub = x2.getEventHub()) != null && (playing = eventHub.getPlaying()) != null) {
                bool2 = (Boolean) ZeusTransformUtils.preCheckCast(playing.getValue(), Boolean.class, "com.byted.broadcast.lite");
            }
            if (!kotlin.jvm.internal.l.a(bool2, true)) {
                LivePlayerWidget.this.getA().getJ().r().setValue(true);
                if (!LivePlayerWidget.this.getA().getF() && !LivePlayerWidget.this.getA().getI()) {
                    LivePlayerWidget.this.a("start player");
                }
            }
            LivePlayerWidget.this.k.a();
        }
    }

    public LivePlayerWidget(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.A = roomSession;
        this.k = new com.bytedance.android.livesdk.chatroom.detail.f();
        this.l = new PkStreamManager((PkStreamManager.a) ZeusTransformUtils.preCheckCast(this, PkStreamManager.a.class, "com.byted.broadcast.lite"));
        this.n = true;
        this.o = true;
        this.u = new LivePlayerSeiHelper();
        this.v = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
        this.x = (Handler) ZeusTransformUtils.preCheckCast(new y(Looper.getMainLooper()), Handler.class, "com.byted.broadcast.lite");
        this.y = (Observer) ZeusTransformUtils.preCheckCast(new u(), Observer.class, "com.byted.broadcast.lite");
        this.z = (Observer) ZeusTransformUtils.preCheckCast(new x(), Observer.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(LivePlayerWidget livePlayerWidget, LifecycleOwner lifecycleOwner) {
        livePlayerWidget.a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void a(LivePlayerWidget livePlayerWidget, ILivePlayerClient iLivePlayerClient, IRenderView iRenderView) {
        livePlayerWidget.a((ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, "com.byted.broadcast.lite"), (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: q, reason: from getter */
    public final RoomSession getA() {
        return this.A;
    }

    public final void a(com.bytedance.android.live.room.e eVar) {
        this.h = (com.bytedance.android.live.room.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.live.room.e.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.android.live.room.e getH() {
        return this.h;
    }

    public final AbsLivePlayerView c() {
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        return absLivePlayerView;
    }

    public final Function0<IRoomEngine> d() {
        Function0<? extends IRoomEngine> function0 = this.f;
        if (function0 == null) {
            kotlin.jvm.internal.l.c("roomEngine");
        }
        return function0;
    }

    /* renamed from: e, reason: from getter */
    public final InteractPlayViewManager getM() {
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ILivePlayerClient x() {
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        return absLivePlayerView.getClient();
    }

    public final void a(boolean z) {
        this.s = z;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getS() {
        return this.s;
    }

    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/multianchor/IMultiPlayerProxy;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.live.liveinteract.multianchor.b> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.liveinteract.multianchor.b invoke() {
            return ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createMultiPlayerProxy(LivePlayerWidget.this.dataCenter, false, false);
        }
    }

    public final void b(boolean z) {
        this.w = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.PkStreamManager.a
    public void j() {
        kotlin.n a2;
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        ILivePlayerClient client = absLivePlayerView.getClient();
        if (client == null || (a2 = client.getVideoSize()) == null) {
            a2 = kotlin.t.a(0, 0);
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(a2.c(), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(a2.d(), Number.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 0 || intValue2 == 0) {
            return;
        }
        a(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "onPkStateChanged");
    }

    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/LivePlayerWidget$uiHandler$1", "Landroid/os/Handler;", "handleMessage", "", "msg", "Landroid/os/Message;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class y extends Handler {
        y(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            kotlin.jvm.internal.l.d(msg, "msg");
            super.handleMessage(msg);
            int i = msg.what;
            if (i == 28) {
                ((IRoomEngine) ZeusTransformUtils.preCheckCast(LivePlayerWidget.this.d().invoke(), IRoomEngine.class, "com.byted.broadcast.lite")).startInteraction();
                return;
            }
            if (i != 38) {
                return;
            }
            ((IRoomEngine) ZeusTransformUtils.preCheckCast(LivePlayerWidget.this.d().invoke(), IRoomEngine.class, "com.byted.broadcast.lite")).endRoom((EndReason) ZeusTransformUtils.preCheckCast(EndReason.BACKGROUND_TIMEOUT.INSTANCE, EndReason.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.u.h a = com.bytedance.android.livesdk.u.h.a();
            HashMap hashMap = new HashMap();
            hashMap.put("network_type", com.bytedance.android.livesdk.u.h.c());
            hashMap.put("timeout", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom != null) {
                hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.ar.a.a(currentRoom), Map.class, "com.byted.broadcast.lite"));
            }
            a.a("livesdk_backgroud_cut", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, com.bytedance.android.livesdk.u.c.s.class});
        }
    }

    public void b(Object[] objArr) {
        Resources resources = com.bytedance.android.live.core.utils.an.getResources();
        kotlin.jvm.internal.l.b(resources, "ResUtil.getResources()");
        this.p = resources.getConfiguration();
        ViewGroup viewGroup = this.containerView;
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.live_background_view, "id", "live_background_view")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView, "live_background_view");
        this.b = hSImageView;
        View findViewById = ((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.live_background_cover, "id", "live_background_cover"));
        kotlin.jvm.internal.l.b(findViewById, "live_background_cover");
        this.c = findViewById;
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.live_background_view_below_video, "id", "live_background_view_below_video")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView2, "live_background_view_below_video");
        this.d = hSImageView2;
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.live_loading_view_container, "id", "live_loading_view_container")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "live_loading_view_container");
        this.e = (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById2 = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_player_render_view, "id", "ttlive_player_render_view"));
        if (findViewById2 == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.view.View");
        }
        ViewParent parent = findViewById2.getParent();
        if (parent == null) {
            throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.roomplayer.LivePlayerView");
        }
        this.a = (AbsLivePlayerView) ZeusTransformUtils.preCheckCast((LivePlayerView) ZeusTransformUtils.preCheckCast(parent, LivePlayerView.class, "com.byted.broadcast.lite"), AbsLivePlayerView.class, "com.byted.broadcast.lite");
        IVideoViewCropper.CropCallback cropCallback = (IVideoViewCropper.CropCallback) ZeusTransformUtils.preCheckCast(new j(), IVideoViewCropper.CropCallback.class, "com.byted.broadcast.lite");
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        this.i = (IVideoViewCropper) ZeusTransformUtils.preCheckCast(new VideoViewCropper(cropCallback, true, absLivePlayerView.getRenderView()), IVideoViewCropper.class, "com.byted.broadcast.lite");
        E();
        D();
        Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(this.A.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
        FragmentActivity fragmentActivity = fragment != null ? (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite") : null;
        this.j = (ILiveParentLoadingView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(fragmentActivity, ILiveParentLoadingView.class) ? fragmentActivity : null, ILiveParentLoadingView.class, "com.byted.broadcast.lite");
        LiveMode z = this.A.getZ();
        kotlin.jvm.internal.l.b(z, "session.streamType");
        a(z, this.A.u());
        if (!this.A.getI() || this.A.getZ() == LiveMode.AUDIO) {
            a("init");
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        this.m = new InteractPlayViewManager(aVar, context);
    }

    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/LivePlayerWidget$onLoad$2", "Lcom/bytedance/android/livesdkapi/view/IVideoViewCropper$CropCallback;", "resizeViewByCropper", "", "useCrop", "", "width", "", "height", "supportCrop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements IVideoViewCropper.CropCallback {
        j() {
        }

        public void resizeViewByCropper(boolean useCrop, int width, int height) {
            LivePlayerWidget.this.a(useCrop, width, height);
        }

        public boolean supportCrop() {
            LivePlayerWidget livePlayerWidget = LivePlayerWidget.this;
            return !livePlayerWidget.e(LivePlayerWidget.a(livePlayerWidget, (Integer) null, 1, (Object) null));
        }
    }

    public void a_() {
        if (y().b()) {
            G();
        }
        this.k.d();
        this.x.removeCallbacksAndMessages(null);
    }

    public void onConfigurationChanged(Configuration newConfig) {
        MutableLiveData isPortrait;
        if (newConfig != null) {
            this.p = newConfig;
            Context context = this.context;
            if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                context = null;
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
            if (activity != null) {
                int requestedOrientation = activity.getRequestedOrientation();
                boolean z = ay.a(Integer.valueOf(requestedOrientation), new Object[]{0, 1}) && requestedOrientation != this.A.getW();
                if (z && this.A.getA()) {
                    this.A.a(requestedOrientation);
                }
                LiveRequest ai = this.A.getAi();
                if (ai != null && (isPortrait = ai.isPortrait()) != null) {
                    isPortrait.setValue(Boolean.valueOf(requestedOrientation == 1));
                }
                IVideoViewCropper iVideoViewCropper = this.i;
                if (iVideoViewCropper != null) {
                    iVideoViewCropper.onOrientationChanged(requestedOrientation == 1);
                }
                a(ay.b(newConfig.screenWidthDp), "onConfigurationChanged");
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                if (aVar != null) {
                    aVar.a("cmd_video_orientation_changed", new bb(this.A.getX(), this.A.getY()));
                }
                com.bytedance.android.livesdk.u.j.b().b("ttlive_room_exit", "onConfigurationChanged cause show interaction; id" + this.A.getAl());
                if (this.A.getA()) {
                    if (z) {
                        this.A.k(false);
                        Room m2 = this.A.getM();
                        if (m2 != null) {
                            com.bytedance.android.livesdk.u.j.b().b("ttlive_room_exit", "onConfigurationChanged real cause show interaction; id$" + m2.getId());
                            this.A.getJ().h().setValue(m2);
                        }
                    }
                    super.onConfigurationChanged(newConfig);
                }
            }
        }
    }

    static /* synthetic */ boolean a(LivePlayerWidget livePlayerWidget, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite");
        }
        return livePlayerWidget.a(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Integer num) {
        if (num == null) {
            if (!com.bytedance.android.live.core.utils.al.b(this.A.getW())) {
                return true;
            }
        } else if (!com.bytedance.android.live.core.utils.al.c(num.intValue())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(boolean z) {
        String str = this.t;
        if (str == null || !kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("\\\"ver\\\":6", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
            return false;
        }
        com.bytedance.android.live.liveinteract.multianchor.b y2 = y();
        LiveMode z2 = this.A.getZ();
        kotlin.jvm.internal.l.b(z2, "session.streamType");
        return y2.a(z2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, String str) {
        com.bytedance.android.live.liveinteract.multianchor.b y2 = y();
        int b2 = com.bytedance.android.live.core.utils.an.b();
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        int a2 = com.bytedance.android.live.liveinteract.multianchor.j.i.a(context, z, true);
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        View view = (View) ZeusTransformUtils.preCheckCast(absLivePlayerView, View.class, "com.byted.broadcast.lite");
        LiveMode z2 = this.A.getZ();
        kotlin.jvm.internal.l.b(z2, "session.streamType");
        Context context2 = this.context;
        kotlin.jvm.internal.l.b(context2, "context");
        y2.a(new com.bytedance.android.live.liveinteract.multianchor.h(b2, a2, true, view, z, z2, str, new com.bytedance.android.live.liveinteract.multianchor.g(com.bytedance.android.live.liveinteract.multianchor.j.i.a(z, com.bytedance.android.live.liveinteract.multianchor.j.i.a(context2), true), com.bytedance.android.live.core.utils.an.c()), new com.bytedance.android.live.liveinteract.multianchor.a(new com.bytedance.android.live.liveinteract.multianchor.f(this.A.getB(), this.A.getC()))));
        if (z) {
            com.bytedance.android.live.liveinteract.multianchor.b.a a3 = y().a();
            this.A.c(a3 != null ? a3.b() : 0);
            this.A.b(a3 != null ? a3.b() + a3.a() : 0);
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            if (aVar != null) {
                aVar.a("data_stream_to_avoid_bottom_position", Integer.valueOf(this.A.getY()));
            }
            z();
        }
    }

    private final void z() {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            bb bbVar = (bb) ZeusTransformUtils.preCheckCast(aVar.e("cmd_video_orientation_changed"), bb.class, "com.byted.broadcast.lite");
            if (bbVar != null && bbVar.a() == this.A.getX() && bbVar.b() == this.A.getY()) {
                return;
            }
            aVar.a("cmd_video_orientation_changed", new bb(this.A.getX(), this.A.getY()));
        }
    }

    private final void a(int i2, int i3) {
        ImageView imageView;
        ImageView imageView2;
        Integer num;
        this.q = new ImageView(this.context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3);
        int i4 = 0;
        if (i2 > i3) {
            layoutParams.gravity = 48;
            int b2 = ay.b(124);
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            if (aVar != null && (num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("interaction_layer_margin_top", 0), Integer.class, "com.byted.broadcast.lite")) != null) {
                i4 = num.intValue();
            }
            layoutParams.topMargin = b2 + i4;
        } else {
            layoutParams.gravity = 17;
            layoutParams.topMargin = 0;
            if (this.A.getM()) {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            if (this.A.getN() > 0.0f && (imageView2 = this.q) != null) {
                imageView2.setScaleX(this.A.getN());
            }
            if (this.A.getO() > 0.0f && (imageView = this.q) != null) {
                imageView.setScaleY(this.A.getO());
            }
        }
        ImageView imageView3 = this.q;
        if (imageView3 != null) {
            imageView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView4 = this.q;
        if (imageView4 != null) {
            imageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        ImageView imageView5 = this.q;
        if (imageView5 != null) {
            imageView5.setImageBitmap(this.r);
        }
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView.addView((View) ZeusTransformUtils.preCheckCast(this.q, View.class, "com.byted.broadcast.lite"));
    }

    private final void A() {
        if (!this.A.getI() || this.q == null) {
            return;
        }
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView.getRenderView().getSelfView().post((Runnable) ZeusTransformUtils.preCheckCast(new t(), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImageView imageView = LivePlayerWidget.this.q;
            if (imageView != null) {
                ViewParent parent = imageView.getParent();
                if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    parent = null;
                }
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                if (viewGroup != null) {
                    viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
                }
                LivePlayerWidget.this.q = (ImageView) ZeusTransformUtils.preCheckCast((Object) null, ImageView.class, "com.byted.broadcast.lite");
                Bitmap bitmap = LivePlayerWidget.this.r;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                LivePlayerWidget.this.r = (Bitmap) ZeusTransformUtils.preCheckCast((Object) null, Bitmap.class, "com.byted.broadcast.lite");
            }
        }
    }

    private final void B() {
        Logger.d("bg-view", "setSmoothBackground");
        ViewGroup viewGroup = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup, "containerView");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background")), HSImageView.class, "com.byted.broadcast.lite");
        if (this.A.getJ() > 0 && this.A.getK() > 0) {
            kotlin.jvm.internal.l.b(hSImageView, "videoBgView");
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.A.getK();
                layoutParams.height = this.A.getJ();
            }
        }
        List<String> u2 = this.A.u();
        if (u2 != null) {
            if (this.A.getL()) {
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(hSImageView, ImageView.class, "com.byted.broadcast.lite"), new ImageModel((String) null, u2));
            } else {
                com.bytedance.android.live.core.utils.x.a(new ImageModel((String) null, u2)).a((com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.utils.aj(5, this.A.getK() / this.A.getJ(), (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite")).a(this.A.getK(), this.A.getJ()).a((z.a) ZeusTransformUtils.preCheckCast(new v(hSImageView), z.a.class, "com.byted.broadcast.lite")).a(hSImageView);
            }
        }
    }

    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/LivePlayerWidget$setSmoothBackground$2$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class v implements z.a {
        final /* synthetic */ HSImageView b;

        public void a(ImageModel imageModel) {
        }

        v(HSImageView hSImageView) {
            this.b = hSImageView;
        }

        public void a(ImageModel imageModel, Exception exc) {
            LivePlayerWidget.this.C();
            this.b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_default_bg, "drawable", "ttlive_ic_live_default_bg"));
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            LivePlayerWidget.this.C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        ViewGroup viewGroup = this.containerView;
        HSImageView hSImageView = viewGroup != null ? (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background")), HSImageView.class, "com.byted.broadcast.lite") : null;
        if (Build.VERSION.SDK_INT >= 23) {
            if (hSImageView != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hSImageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                hSImageView.setForeground(context != null ? context.getDrawable(ZeusTransformUtils.mapRes(R.color.ttlive_play_foreground_20, "color", "ttlive_play_foreground_20")) : null);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        View findViewById = viewGroup2 != null ? ((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.video_background_foreground, "id", "video_background_foreground")) : null;
        UIUtils.setViewVisibility(findViewById, 0);
        if (findViewById != null) {
            findViewById.setBackgroundResource(ZeusTransformUtils.mapRes(R.color.ttlive_play_foreground_20, "color", "ttlive_play_foreground_20"));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ff, code lost:
    
        if (r4 != null) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void D() {
        Boolean bool;
        if (this.r != null || this.q != null) {
            A();
        }
        if (this.A.getB()) {
            ILivePlayerClient curPlayer = LiveRoomPlayer.curPlayer(this.A.getAl(), this.A.getT());
            if (curPlayer == null) {
                return;
            }
            IRenderView renderView = curPlayer.getRenderView();
            if (renderView != null) {
                int width = renderView.getWidth();
                int height = renderView.getHeight();
                curPlayer.unmute();
                Boolean bool2 = null;
                if (this.A.getI() && this.A.getZ() != LiveMode.AUDIO) {
                    View selfView = renderView != null ? renderView.getSelfView() : null;
                    if (!ZeusTransformUtils.instanceOf(selfView, TextureView.class)) {
                        selfView = null;
                    }
                    TextureView textureView = (TextureView) ZeusTransformUtils.preCheckCast(selfView, TextureView.class, "com.byted.broadcast.lite");
                    if (textureView != null) {
                        int width2 = textureView.getWidth();
                        int height2 = textureView.getHeight();
                        if (width2 > 0 && height2 > 0 && textureView.isAvailable()) {
                            AbsLivePlayerView absLivePlayerView = this.a;
                            if (absLivePlayerView == null) {
                                kotlin.jvm.internal.l.c("playerView");
                            }
                            if (!ZeusTransformUtils.instanceOf(absLivePlayerView, LivePlayerView.class)) {
                                absLivePlayerView = null;
                            }
                            LivePlayerView livePlayerView = (LivePlayerView) ZeusTransformUtils.preCheckCast(absLivePlayerView, LivePlayerView.class, "com.byted.broadcast.lite");
                            Bitmap preSceneRenderBitmap = livePlayerView != null ? livePlayerView.getPreSceneRenderBitmap() : null;
                            this.r = preSceneRenderBitmap;
                            if (preSceneRenderBitmap == null) {
                                if (Build.VERSION.SDK_INT > 17) {
                                    Context context = this.context;
                                    kotlin.jvm.internal.l.b(context, "context");
                                    Resources resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite");
                                    kotlin.jvm.internal.l.b(resources, "context.resources");
                                    this.r = Bitmap.createBitmap(resources.getDisplayMetrics(), width2, height2, Bitmap.Config.RGB_565);
                                } else {
                                    this.r = Bitmap.createBitmap(width2, height2, Bitmap.Config.RGB_565);
                                }
                                this.r = textureView.getBitmap(this.r);
                            }
                        }
                        a(width, height);
                        ImageView imageView = this.q;
                        if (imageView == null) {
                            a(curPlayer, renderView);
                            bool = kotlin.ab.a;
                        } else if (imageView != null) {
                            bool = Boolean.valueOf(imageView.post((Runnable) ZeusTransformUtils.preCheckCast(new a(width, height, renderView, this, curPlayer), Runnable.class, "com.byted.broadcast.lite")));
                        }
                        bool2 = bool;
                    }
                } else {
                    a(curPlayer, renderView);
                    bool2 = kotlin.ab.a;
                }
            }
            LivePlayerWidget livePlayerWidget = (LivePlayerWidget) ZeusTransformUtils.preCheckCast(this, LivePlayerWidget.class, "com.byted.broadcast.lite");
            livePlayerWidget.A.l(false);
            AbsLivePlayerView absLivePlayerView2 = livePlayerWidget.a;
            if (absLivePlayerView2 == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            absLivePlayerView2.setScaleType(2);
            kotlin.ab abVar = kotlin.ab.a;
        } else {
            AbsLivePlayerView absLivePlayerView3 = this.a;
            if (absLivePlayerView3 == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            absLivePlayerView3.setScaleType(2);
        }
        AbsLivePlayerView absLivePlayerView4 = this.a;
        if (absLivePlayerView4 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        View selfView2 = absLivePlayerView4.getRenderView().getSelfView();
        kotlin.jvm.internal.l.b(selfView2, "playerView.renderView.selfView");
        selfView2.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(new b(), ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/chatroom/ui/LivePlayerWidget$loadSharedPlayer$1$1$1", "com/bytedance/android/livesdk/chatroom/ui/LivePlayerWidget$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ IRenderView c;
        final /* synthetic */ LivePlayerWidget d;
        final /* synthetic */ ILivePlayerClient e;

        a(int i, int i2, IRenderView iRenderView, LivePlayerWidget livePlayerWidget, ILivePlayerClient iLivePlayerClient) {
            IRenderView iRenderView2 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite");
            ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, "com.byted.broadcast.lite");
            this.a = i;
            this.b = i2;
            this.c = iRenderView2;
            this.d = livePlayerWidget;
            this.e = iLivePlayerClient2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LivePlayerWidget.a(this.d, this.e, this.c);
        }
    }

    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/LivePlayerWidget$loadSharedPlayer$3", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View selfView = LivePlayerWidget.this.c().getRenderView().getSelfView();
            kotlin.jvm.internal.l.b(selfView, "playerView.renderView.selfView");
            selfView.getViewTreeObserver().removeGlobalOnLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this, ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
            com.bytedance.ies.sdk.widgets.a aVar = LivePlayerWidget.this.dataCenter;
            if (aVar != null) {
                Integer valueOf = Integer.valueOf(LivePlayerWidget.this.c().getHeight());
                View selfView2 = LivePlayerWidget.this.c().getRenderView().getSelfView();
                kotlin.jvm.internal.l.b(selfView2, "playerView.renderView.selfView");
                aVar.a("data_video_size", kotlin.t.a(valueOf, Integer.valueOf((int) selfView2.getY())));
            }
        }
    }

    private final void a(ILivePlayerClient iLivePlayerClient, IRenderView iRenderView) {
        Rect clipBounds;
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, "com.byted.broadcast.lite");
        IRenderView iRenderView2 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite");
        if (iLivePlayerClient2 == null || iRenderView2 == null) {
            return;
        }
        int width = iRenderView2.getWidth();
        int height = iRenderView2.getHeight();
        a(iRenderView2, width, height);
        ViewGroup viewGroup = this.e;
        if (viewGroup == null) {
            kotlin.jvm.internal.l.c("loadingViewContainer");
        }
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (this.A.getZ() == LiveMode.THIRD_PARTY) {
            AbsLivePlayerView absLivePlayerView = this.a;
            if (absLivePlayerView == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            absLivePlayerView.setScaleType(0);
        } else if (width < height) {
            AbsLivePlayerView absLivePlayerView2 = this.a;
            if (absLivePlayerView2 == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            absLivePlayerView2.setScaleType(2);
            if (Build.VERSION.SDK_INT >= 18) {
                View view = (View) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(iRenderView2, View.class) ? null : iRenderView2, View.class, "com.byted.broadcast.lite");
                if (view != null && (clipBounds = view.getClipBounds()) != null && clipBounds.top > 0) {
                    this.A.d(true);
                    this.l.a(true);
                    Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(this.A.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
                    View view2 = fragment != null ? fragment.getView() : null;
                    AbsLivePlayerView absLivePlayerView3 = this.a;
                    if (absLivePlayerView3 == null) {
                        kotlin.jvm.internal.l.c("playerView");
                    }
                    absLivePlayerView3.setScaleType((view2 == null || view2.getWidth() <= 0 || view2.getHeight() <= 0 || (view2.getHeight() * width) / view2.getWidth() >= height) ? 3 : 2);
                }
            }
        } else {
            AbsLivePlayerView absLivePlayerView4 = this.a;
            if (absLivePlayerView4 == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            absLivePlayerView4.setScaleType(0);
        }
        iLivePlayerClient2.setShouldDestroy(!this.A.getI());
        iLivePlayerClient2.getEventHub().getPlaying().setValue(true);
        H();
        if (this.A.getI()) {
            A();
        }
        if (this.A.getZ() == LiveMode.AUDIO) {
            iRenderView2.setVisibility(8);
        }
    }

    private final void a(IRenderView iRenderView, int i2, int i3) {
        View currentStatusView;
        IRenderView iRenderView2 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite");
        ViewParent parent = iRenderView2.getParent();
        if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup != null) {
            viewGroup.removeView(iRenderView2.getSelfView());
        }
        if (i2 > i3) {
            AbsLivePlayerView absLivePlayerView = this.a;
            if (absLivePlayerView == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            ViewGroup.LayoutParams layoutParams = absLivePlayerView.getRenderView().getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class) ? layoutParams : null, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams2 != null) {
                layoutParams2.topMargin = ay.b(96.0f);
            }
            View selfView = iRenderView2.getSelfView();
            kotlin.jvm.internal.l.b(selfView, "renderView.selfView");
            com.bytedance.android.live.core.utils.ae.c(selfView, 0);
        }
        AbsLivePlayerView absLivePlayerView2 = this.a;
        if (absLivePlayerView2 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView2.getRenderView().setLayoutParams(iRenderView2.getLayoutParams());
        AbsLivePlayerView absLivePlayerView3 = this.a;
        if (absLivePlayerView3 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        AbsLivePlayerView absLivePlayerView4 = this.a;
        if (absLivePlayerView4 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView3.removeView(absLivePlayerView4.getRenderView().getSelfView());
        AbsLivePlayerView absLivePlayerView5 = this.a;
        if (absLivePlayerView5 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView5.addView(iRenderView2.getSelfView());
        AbsLivePlayerView absLivePlayerView6 = this.a;
        if (absLivePlayerView6 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView6.setRenderView(iRenderView2);
        AbsLivePlayerView absLivePlayerView7 = this.a;
        if (absLivePlayerView7 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        ILivePlayerStatusController liveStatusController = absLivePlayerView7.getLiveStatusController();
        if (liveStatusController == null || (currentStatusView = liveStatusController.getCurrentStatusView()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = currentStatusView.getLayoutParams();
        layoutParams3.width = iRenderView2.getLayoutParams().width;
        layoutParams3.height = iRenderView2.getLayoutParams().height;
        currentStatusView.setLayoutParams(layoutParams3);
    }

    private final void E() {
        IRoomEventHub eventHub;
        MutableLiveData playing;
        LiveZygoteEventHub j2 = this.A.getJ();
        ILivePlayerClient x2 = x();
        if (kotlin.jvm.internal.l.a((x2 == null || (eventHub = x2.getEventHub()) == null || (playing = eventHub.getPlaying()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(playing.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            H();
        }
        j2.a().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"));
        j2.l().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, "com.byted.broadcast.lite"));
        j2.t().a(this.z, true);
        j2.j().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, "com.byted.broadcast.lite"));
        j2.p().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new g(), Observer.class, "com.byted.broadcast.lite"));
        j2.o().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new h(), Observer.class, "com.byted.broadcast.lite"));
        j2.q().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new i(), Observer.class, "com.byted.broadcast.lite"));
        j2.v().observeForever(this.y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Observer<Object> {
        f() {
        }

        public final void onChanged(Object obj) {
            LivePlayerWidget.this.l();
        }
    }

    private final void a(LifecycleOwner lifecycleOwner) {
        ILivePlayerClient x2;
        IRoomEventHub eventHub;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        if (lifecycleOwner2 == null || (x2 = x()) == null || (eventHub = x2.getEventHub()) == null) {
            return;
        }
        if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(eventHub.getPlaying().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            H();
        }
        eventHub.getPlaying().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new k(), Observer.class, "com.byted.broadcast.lite"));
        eventHub.getStopped().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new l(), Observer.class, "com.byted.broadcast.lite"));
        w.a aVar = new w.a();
        aVar.a = true;
        eventHub.getSeiUpdate().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new m(aVar), Observer.class, "com.byted.broadcast.lite"));
        eventHub.getVideoSizeChanged().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new n(), Observer.class, "com.byted.broadcast.lite"));
        eventHub.getPlayerMediaError().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new o(), Observer.class, "com.byted.broadcast.lite"));
        eventHub.getPlayComplete().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new p(), Observer.class, "com.byted.broadcast.lite"));
        eventHub.getPlayResume().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new q(), Observer.class, "com.byted.broadcast.lite"));
        w.c cVar = new w.c();
        cVar.a = 0L;
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        eventHub.getStallStart().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new r(cVar), Observer.class, "com.byted.broadcast.lite"));
        eventHub.getStallEnd().observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new s(this, cVar, list), Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G() {
        com.bytedance.android.live.liveinteract.multianchor.b y2 = y();
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        y2.a((View) ZeusTransformUtils.preCheckCast(absLivePlayerView, View.class, "com.byted.broadcast.lite"));
        AbsLivePlayerView absLivePlayerView2 = this.a;
        if (absLivePlayerView2 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView2.getRenderView().setScaleType(2);
        AbsLivePlayerView absLivePlayerView3 = this.a;
        if (absLivePlayerView3 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView3.getRenderView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H() {
        kotlin.n videoSize;
        com.bytedance.ies.sdk.widgets.a aVar;
        a(com.bytedance.android.live.core.utils.an.b(), "onPlayDisplayed");
        ILivePlayerClient x2 = x();
        if (x2 == null || (videoSize = x2.getVideoSize()) == null) {
            return;
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(videoSize.c(), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(videoSize.d(), Number.class, "com.byted.broadcast.lite")).intValue();
        if (intValue != 0 && intValue2 != 0 && this.h != null && (aVar = this.dataCenter) != null) {
            aVar.a("cmd_video_orientation_changed", new bb(this.A.getX(), this.A.getY()));
        }
        this.A.getJ().s().setValue(true);
        k();
        if (!this.A.getO()) {
            if (this.A.getZ() != LiveMode.AUDIO) {
                a("first frame", false);
                Q();
            } else {
                R();
            }
        } else {
            b("first frame but in illegal status");
            ILivePlayerClient x3 = x();
            if (x3 != null) {
                x3.mute();
            }
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean I() {
        return this.A.getE() && (kotlin.jvm.internal.l.a(this.A.getD(), this.A.getC()) ^ true);
    }

    public final void k() {
        this.k.c();
    }

    public final void a(int i2, String str) {
        kotlin.jvm.internal.l.d(str, "reason");
        kotlin.n<Integer, Integer> K = K();
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(K.c(), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(K.d(), Number.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 0 || intValue2 == 0) {
            return;
        }
        boolean a2 = a(this, (Integer) null, 1, (Object) null);
        String str2 = this.t;
        boolean e2 = e(a2);
        if (!e2 && y().b()) {
            G();
        }
        if (this.p == null) {
            Resources resources = com.bytedance.android.live.core.utils.an.getResources();
            kotlin.jvm.internal.l.b(resources, "ResUtil.getResources()");
            this.p = resources.getConfiguration();
            com.bytedance.android.live.core.b_.a.b("LivePlayer", (Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("resize before #onLoad by " + str), Throwable.class, "com.byted.broadcast.lite"));
        }
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        ViewGroup.LayoutParams layoutParams = absLivePlayerView.getRenderView().getLayoutParams();
        if (layoutParams == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        boolean z = ((double) intValue) / ((double) intValue2) > 0.75d;
        if (!e2) {
            if (z && this.A.getW() == 1) {
                a(marginLayoutParams, intValue2, intValue, i2);
            } else {
                marginLayoutParams.topMargin = 0;
                this.A.c(0);
            }
        }
        N();
        AbsLivePlayerView absLivePlayerView2 = this.a;
        if (absLivePlayerView2 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        absLivePlayerView2.getRenderView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        AbsLivePlayerView absLivePlayerView3 = this.a;
        if (absLivePlayerView3 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        Integer valueOf = Integer.valueOf(absLivePlayerView3.getHeight());
        AbsLivePlayerView absLivePlayerView4 = this.a;
        if (absLivePlayerView4 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        View selfView = absLivePlayerView4.getRenderView().getSelfView();
        kotlin.jvm.internal.l.b(selfView, "playerView.renderView.selfView");
        kotlin.t.a(valueOf, Integer.valueOf((int) selfView.getY()));
        AbsLivePlayerView absLivePlayerView5 = this.a;
        if (absLivePlayerView5 == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        ViewGroup.LayoutParams layoutParams2 = absLivePlayerView5.getRenderView().getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams2, FrameLayout.LayoutParams.class)) {
            layoutParams2 = null;
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (layoutParams3 != null) {
            layoutParams3.gravity = 0;
            if (str2 != null && e2) {
                a(a2, str2);
            } else if (this.A.getW() != 1) {
                AbsLivePlayerView absLivePlayerView6 = this.a;
                if (absLivePlayerView6 == null) {
                    kotlin.jvm.internal.l.c("playerView");
                }
                absLivePlayerView6.setScaleType(0);
                layoutParams3.gravity = 17;
            } else if (intValue > intValue2) {
                AbsLivePlayerView absLivePlayerView7 = this.a;
                if (absLivePlayerView7 == null) {
                    kotlin.jvm.internal.l.c("playerView");
                }
                absLivePlayerView7.setScaleType(0);
            } else if (com.bytedance.android.live.core.utils.b_.b.b() && com.bytedance.android.live.core.utils.b_.b.a(this.context, this.p) == 0) {
                AbsLivePlayerView absLivePlayerView8 = this.a;
                if (absLivePlayerView8 == null) {
                    kotlin.jvm.internal.l.c("playerView");
                }
                absLivePlayerView8.setScaleType(0);
                layoutParams3.gravity = 17;
            } else {
                int i3 = 3;
                if (this.A.getQ()) {
                    ViewGroup viewGroup = this.containerView;
                    AbsLivePlayerView absLivePlayerView9 = this.a;
                    if (absLivePlayerView9 == null) {
                        kotlin.jvm.internal.l.c("playerView");
                    }
                    if (viewGroup != null && viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0 && (viewGroup.getHeight() * intValue) / viewGroup.getWidth() < intValue2) {
                        i3 = 2;
                    }
                    absLivePlayerView9.setScaleType(i3);
                } else if (this.A.getR()) {
                    ViewGroup viewGroup2 = this.containerView;
                    AbsLivePlayerView absLivePlayerView10 = this.a;
                    if (absLivePlayerView10 == null) {
                        kotlin.jvm.internal.l.c("playerView");
                    }
                    if (viewGroup2 != null && viewGroup2.getWidth() > 0 && viewGroup2.getHeight() > 0 && (viewGroup2.getHeight() * intValue) / viewGroup2.getWidth() < intValue2) {
                        i3 = 2;
                    }
                    absLivePlayerView10.setScaleType(i3);
                } else if (this.A.getP() && this.l.getF()) {
                    ViewGroup viewGroup3 = this.containerView;
                    AbsLivePlayerView absLivePlayerView11 = this.a;
                    if (absLivePlayerView11 == null) {
                        kotlin.jvm.internal.l.c("playerView");
                    }
                    if (viewGroup3 != null && viewGroup3.getWidth() > 0 && viewGroup3.getHeight() > 0 && (viewGroup3.getHeight() * intValue) / viewGroup3.getWidth() < intValue2) {
                        i3 = 2;
                    }
                    absLivePlayerView11.setScaleType(i3);
                    this.l.a(layoutParams3);
                } else if (this.A.getS()) {
                    ViewGroup viewGroup4 = this.containerView;
                    AbsLivePlayerView absLivePlayerView12 = this.a;
                    if (absLivePlayerView12 == null) {
                        kotlin.jvm.internal.l.c("playerView");
                    }
                    if (viewGroup4 != null && viewGroup4.getWidth() > 0 && viewGroup4.getHeight() > 0 && (viewGroup4.getHeight() * intValue) / viewGroup4.getWidth() < intValue2) {
                        i3 = 2;
                    }
                    absLivePlayerView12.setScaleType(i3);
                    layoutParams3.gravity = 48;
                } else {
                    AbsLivePlayerView absLivePlayerView13 = this.a;
                    if (absLivePlayerView13 == null) {
                        kotlin.jvm.internal.l.c("playerView");
                    }
                    absLivePlayerView13.setScaleType(this.A.getZ() != LiveMode.SCREEN_RECORD ? 2 : 0);
                    layoutParams3.gravity = 17;
                }
            }
            J();
            ILivePlayerClient x2 = x();
            if (x2 != null) {
                x2.setVideoSize(kotlin.t.a(Integer.valueOf(intValue), Integer.valueOf(intValue2)));
            }
            if (!e(a2)) {
                a(intValue, intValue2, layoutParams3);
            }
            AbsLivePlayerView absLivePlayerView14 = this.a;
            if (absLivePlayerView14 == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            absLivePlayerView14.getRenderView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            if (intValue > intValue2) {
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(marginLayoutParams);
                if (this.A.getW() == 1) {
                    layoutParams4.width = com.bytedance.android.live.core.utils.an.b();
                    layoutParams4.height = (int) (layoutParams4.width * (intValue2 / intValue));
                } else {
                    layoutParams4.height = com.bytedance.android.live.core.utils.an.a();
                    layoutParams4.width = (int) (layoutParams4.height * (intValue / intValue2));
                    layoutParams4.gravity = 17;
                }
                AbsLivePlayerView absLivePlayerView15 = this.a;
                if (absLivePlayerView15 == null) {
                    kotlin.jvm.internal.l.c("playerView");
                }
                absLivePlayerView15.getLiveStatusController().changeLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            a(str, intValue, intValue2);
        }
    }

    private final void a(int i2, int i3, FrameLayout.LayoutParams layoutParams) {
        Integer num;
        Integer num2;
        String b2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        Room m2 = this.A.getM();
        boolean a2 = kotlin.jvm.internal.l.a(b2, m2 != null ? m2.getOwnerUserId() : null);
        boolean z = true;
        int i4 = 0;
        if (this.A.getW() != 1 || (i2 <= i3 && !this.A.getR() && !this.A.getP() && !this.A.getQ())) {
            z = false;
        }
        if (com.bytedance.android.live.core.utils.aq.a && com.bytedance.android.live.core.utils.aq.b && com.bytedance.android.live.core.utils.aq.b() && !a2 && i2 > i3) {
            if (z) {
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                if (aVar != null && (num2 = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("interaction_layer_margin_top", 0), Integer.class, "com.byted.broadcast.lite")) != null) {
                    i4 = num2.intValue();
                }
                layoutParams.topMargin += i4;
                return;
            }
            return;
        }
        if (!(com.bytedance.android.live.core.utils.aq.a && com.bytedance.android.live.core.utils.aq.b && com.bytedance.android.live.core.utils.aq.b() && !a2 && (this.A.getP() || this.A.getQ())) && z && this.o) {
            this.o = false;
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            if (aVar2 != null && (num = (Integer) ZeusTransformUtils.preCheckCast(aVar2.b("interaction_layer_margin_top", 0), Integer.class, "com.byted.broadcast.lite")) != null) {
                i4 = num.intValue();
            }
            layoutParams.topMargin += i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void J() {
        AbsLivePlayerView absLivePlayerView;
        String b2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        Room m2 = this.A.getM();
        boolean a2 = kotlin.jvm.internal.l.a(b2, m2 != null ? m2.getOwnerUserId() : null);
        Room m3 = this.A.getM();
        if (com.bytedance.android.livesdk.utils.b.b.a(a2, m3 != null && m3.isMediaRoom())) {
            if (this.A.getW() == 1) {
                AbsLivePlayerView absLivePlayerView2 = this.a;
                if (absLivePlayerView2 == null) {
                    kotlin.jvm.internal.l.c("playerView");
                }
                ViewGroup.LayoutParams layoutParams = absLivePlayerView2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? layoutParams : null, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = 0;
                    marginLayoutParams.leftMargin = 0;
                    AbsLivePlayerView absLivePlayerView3 = this.a;
                    if (absLivePlayerView3 == null) {
                        kotlin.jvm.internal.l.c("playerView");
                    }
                    absLivePlayerView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            boolean a3 = com.bytedance.android.livesdk.utils.b.b.a(this.A.getM());
            int statusBarHeight = UIUtils.getStatusBarHeight(this.context);
            AbsLivePlayerView absLivePlayerView4 = this.a;
            if (absLivePlayerView4 == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            ViewGroup.LayoutParams layoutParams2 = absLivePlayerView4.getLayoutParams();
            if (layoutParams2 == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            if (a3) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    marginLayoutParams2.rightMargin = ay.b(174.0f);
                    if (com.bytedance.android.live.core.utils.n.a(this.context)) {
                        marginLayoutParams2.leftMargin = statusBarHeight;
                    }
                    absLivePlayerView = this.a;
                    if (absLivePlayerView == null) {
                        kotlin.jvm.internal.l.c("playerView");
                    }
                    absLivePlayerView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
            }
            if (com.bytedance.android.live.core.utils.n.a(this.context)) {
                marginLayoutParams2.leftMargin = statusBarHeight;
                marginLayoutParams2.rightMargin = statusBarHeight;
            }
            absLivePlayerView = this.a;
            if (absLivePlayerView == null) {
            }
            absLivePlayerView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    private final kotlin.n<Integer, Integer> K() {
        kotlin.n videoSize;
        CropSeiData currentCropSeiData;
        ILivePlayerClient x2 = x();
        boolean z = false;
        if (x2 == null || (videoSize = x2.getVideoSize()) == null) {
            return kotlin.t.a(0, 0);
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(videoSize.c(), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(videoSize.d(), Number.class, "com.byted.broadcast.lite")).intValue();
        if (intValue <= 0 || intValue2 <= 0) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            if (aVar != null) {
                Object e2 = aVar.e("data_video_size_pair");
                if (e2 == null) {
                    e2 = kotlin.t.a(0, 0);
                }
                kotlin.n nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(e2, kotlin.n.class, "com.byted.broadcast.lite");
                if (nVar != null) {
                    intValue = ((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, "com.byted.broadcast.lite")).intValue();
                    intValue2 = ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue();
                }
            }
            if (intValue <= 0 || intValue2 <= 0) {
                return kotlin.t.a(0, 0);
            }
        }
        IVideoViewCropper iVideoViewCropper = this.i;
        if (iVideoViewCropper != null && (currentCropSeiData = iVideoViewCropper.currentCropSeiData()) != null) {
            if (L() && currentCropSeiData.isLegalCropSei()) {
                z = true;
            }
            if (!z) {
                currentCropSeiData = null;
            }
            if (currentCropSeiData != null) {
                intValue = currentCropSeiData.cropW;
                intValue2 = currentCropSeiData.cropH;
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.a("data_video_size_pair", kotlin.t.a(Integer.valueOf(intValue), Integer.valueOf(intValue2)));
        }
        return kotlin.t.a(Integer.valueOf(intValue), Integer.valueOf(intValue2));
    }

    private final void a(ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3, int i4) {
        int b2;
        if (Build.VERSION.SDK_INT >= 24) {
            Context context = this.context;
            if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                context = null;
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
            if (activity != null && activity.isInPictureInPictureMode()) {
                return;
            }
        }
        if (M()) {
            float a2 = com.bytedance.android.live.core.utils.an.a();
            SettingKey<Float> settingKey = LiveConfigSettingKeys.LIVE_PC_ANCHOR_INTERACT_VIDEO_MARGIN_TOP;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…INTERACT_VIDEO_MARGIN_TOP");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…CT_VIDEO_MARGIN_TOP.value");
            b2 = (int) (a2 * ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).floatValue());
        } else {
            b2 = ay.b(124);
        }
        marginLayoutParams.topMargin = b2;
        this.A.c(b2);
        this.A.b(((i2 * i4) / i3) + marginLayoutParams.topMargin);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("data_stream_to_avoid_bottom_position", Integer.valueOf(this.A.getY()));
        }
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(boolean z) {
        Bundle arguments;
        ILivePlayerClient x2 = x();
        if (x2 != null) {
            if (z) {
                x2.stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.A.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            } else {
                x2.stop();
            }
        }
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        IRenderView renderView = absLivePlayerView.getRenderView();
        if (!(!this.A.getB())) {
            renderView = null;
        }
        if (renderView != null) {
            renderView.reset();
        }
        if (this.A.getB()) {
            Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(this.A.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
            if (fragment != null && (arguments = fragment.getArguments()) != null) {
                arguments.remove("live.intent.extra.PULL_SHARE_URL");
            }
            this.A.p(false);
        }
        this.A.getJ().s().setValue(true);
        a("reset player");
        Context context = this.context;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context, Activity.class) ? context : null, Activity.class, "com.byted.broadcast.lite");
        if (activity != null && !activity.isFinishing()) {
            AbsLivePlayerView absLivePlayerView2 = this.a;
            if (absLivePlayerView2 == null) {
                kotlin.jvm.internal.l.c("playerView");
            }
            absLivePlayerView2.setVisibility(8);
        }
        this.A.m(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L() {
        return this.A.getZ() == LiveMode.THIRD_PARTY;
    }

    private final boolean M() {
        CropSeiData currentCropSeiData;
        IVideoViewCropper iVideoViewCropper = this.i;
        return iVideoViewCropper != null && L() && (currentCropSeiData = iVideoViewCropper.currentCropSeiData()) != null && currentCropSeiData.isLegalCropSei() && iVideoViewCropper.isInteract();
    }

    private final void N() {
        if (this.A.getW() == 0) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
            if (room == null || !room.isD3Room()) {
                P();
                return;
            }
            return;
        }
        if (this.A.getI()) {
            return;
        }
        O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        HSImageView hSImageView;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null || (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        hSImageView.setVisibility(0);
    }

    private final void P() {
        HSImageView hSImageView;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null || (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        hSImageView.setVisibility(8);
    }

    private final void Q() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_CHECK_PLAYER_STATUS_COUNT;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_CHECK_PLAYER_STATUS_COUNT");
        if (kotlin.jvm.internal.l.a(((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 0) > 0) {
            ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.g.a.a(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new w(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LivePlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0002H\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\fH\u0016R$\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/LivePlayerWidget$startPlayStatusCheck$1", "Lio/reactivex/Observer;", "", "count", "", "kotlin.jvm.PlatformType", "getCount", "()Ljava/lang/Integer;", "setCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "disposable", "Lio/reactivex/disposables/Disposable;", "getDisposable", "()Lio/reactivex/disposables/Disposable;", "setDisposable", "(Lio/reactivex/disposables/Disposable;)V", "onComplete", "", "onError", "e", "", "onNext", "aLong", "onSubscribe", "d", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class w implements io.reactivex.Observer<Long> {
        private Disposable b;
        private Integer c;

        public void onComplete() {
        }

        public void onError(Throwable e) {
            kotlin.jvm.internal.l.d(e, "e");
        }

        w() {
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_CHECK_PLAYER_STATUS_COUNT;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_CHECK_PLAYER_STATUS_COUNT");
            this.c = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void onNext(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
        }

        public void onSubscribe(Disposable d) {
            Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(disposable, "d");
            this.b = disposable;
        }

        public void a(long j) {
            IRoomEventHub eventHub;
            MutableLiveData playing;
            this.c = Integer.valueOf(this.c.intValue() - 1);
            ILivePlayerClient x = LivePlayerWidget.this.x();
            if (kotlin.jvm.internal.l.a((x == null || (eventHub = x.getEventHub()) == null || (playing = eventHub.getPlaying()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(playing.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                LivePlayerWidget.this.a("check player status", true);
            }
            Disposable disposable = this.b;
            if (disposable != null) {
                Disposable disposable2 = !disposable.isDisposed() && kotlin.jvm.internal.l.a(this.c.intValue(), 0) <= 0 ? disposable : null;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            }
        }
    }

    public final void l() {
        IRoomEventHub eventHub;
        MutableLiveData playing;
        boolean z = this.A.getM() != null;
        ILivePlayerClient x2 = x();
        kotlin.jvm.internal.l.a((x2 == null || (eventHub = x2.getEventHub()) == null || (playing = eventHub.getPlaying()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(playing.getValue(), Boolean.class, "com.byted.broadcast.lite"), true);
        if (z && this.h == null && !this.x.hasMessages(28)) {
            this.x.removeMessages(28);
            Handler handler = this.x;
            handler.sendMessage(Message.obtain(handler, 28, this.A.getM()));
        }
    }

    public final void m() {
        ILiveBacktrackService iLiveBacktrackService;
        this.x.removeCallbacksAndMessages(null);
        k();
        Function0<? extends IRoomEngine> function0 = this.f;
        if (function0 == null) {
            kotlin.jvm.internal.l.c("roomEngine");
        }
        ((IRoomEngine) ZeusTransformUtils.preCheckCast(function0.invoke(), IRoomEngine.class, "com.byted.broadcast.lite")).endRoom((EndReason) ZeusTransformUtils.preCheckCast(EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE, EndReason.class, "com.byted.broadcast.lite"));
        if (this.A.getAl() > 0) {
            String.valueOf(this.A.getAl());
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar == null || (iLiveBacktrackService = (ILiveBacktrackService) ZeusTransformUtils.preCheckCast(aVar.e("data_audience_backtrace_service"), ILiveBacktrackService.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        iLiveBacktrackService.a();
    }

    private final void a(LiveMode liveMode, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!this.A.getI()) {
            O();
        }
        ViewGroup viewGroup = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup, "containerView");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background")), HSImageView.class, "com.byted.broadcast.lite");
        float b2 = com.bytedance.android.live.core.utils.an.b() / com.bytedance.android.live.core.utils.an.a();
        if (liveMode == LiveMode.AUDIO) {
            if (this.A.getI()) {
                return;
            }
            HSImageView hSImageView2 = this.b;
            if (hSImageView2 == null) {
                kotlin.jvm.internal.l.c("backgroundView");
            }
            SettingKey<com.bytedance.android.livesdk.model.e> settingKey = LiveSettingKeys.LIVE_AUDIO_LIVE_BG;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_AUDIO_LIVE_BG");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, com.bytedance.android.livesdk.model.e.a((com.bytedance.android.livesdk.model.e) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.model.e.class, "com.byted.broadcast.lite"), this.A.getAm()), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_live_placeholder, "drawable", "ttlive_bg_audio_live_placeholder"));
            return;
        }
        if (!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            if (this.A.getI()) {
                B();
            } else {
                HSImageView hSImageView3 = this.b;
                if (hSImageView3 == null) {
                    kotlin.jvm.internal.l.c("backgroundView");
                }
                com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView3, new ImageModel((String) null, list2), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.utils.aj(2, b2, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
                com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, new ImageModel((String) null, list2), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.utils.aj(2, b2, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
            }
            this.A.i(true);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("res://");
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        sb.append(context.getPackageName());
        sb.append("/");
        sb.append(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_default_bg, "drawable", "ttlive_ic_live_default_bg"));
        String sb2 = sb.toString();
        HSImageView hSImageView4 = this.b;
        if (hSImageView4 == null) {
            kotlin.jvm.internal.l.c("backgroundView");
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView4, sb2, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.utils.aj(5, b2, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, sb2, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.utils.aj(5, b2, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "reason");
        if (this.A.getG()) {
            return;
        }
        HSImageView hSImageView = this.b;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("backgroundView");
        }
        if (hSImageView.getVisibility() != 0) {
            HSImageView hSImageView2 = this.b;
            if (hSImageView2 == null) {
                kotlin.jvm.internal.l.c("backgroundView");
            }
            hSImageView2.setVisibility(0);
            View view = this.c;
            if (view == null) {
                kotlin.jvm.internal.l.c("backgroundCover");
            }
            view.setVisibility(0);
        }
        b(true, str);
    }

    public final void a(String str, boolean z) {
        kotlin.jvm.internal.l.d(str, "reason");
        if (z) {
            HSImageView hSImageView = this.b;
            if (hSImageView == null) {
                kotlin.jvm.internal.l.c("backgroundView");
            }
            b(str, hSImageView.getVisibility() == 0);
        }
        HSImageView hSImageView2 = this.b;
        if (hSImageView2 == null) {
            kotlin.jvm.internal.l.c("backgroundView");
        }
        if (!(hSImageView2.getVisibility() != 8)) {
            hSImageView2 = null;
        }
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(8);
            View view = this.c;
            if (view == null) {
                kotlin.jvm.internal.l.c("backgroundCover");
            }
            view.setVisibility(8);
        }
        HSImageView hSImageView3 = this.b;
        if (hSImageView3 == null) {
            kotlin.jvm.internal.l.c("backgroundView");
        }
        if (hSImageView3.getVisibility() != 8) {
            HSImageView hSImageView4 = this.b;
            if (hSImageView4 == null) {
                kotlin.jvm.internal.l.c("backgroundView");
            }
            hSImageView4.setVisibility(8);
            View view2 = this.c;
            if (view2 == null) {
                kotlin.jvm.internal.l.c("backgroundCover");
            }
            view2.setVisibility(8);
        }
        HSImageView hSImageView5 = this.d;
        if (hSImageView5 == null) {
            kotlin.jvm.internal.l.c("backgroundBelowVideoView");
        }
        if (hSImageView5.getVisibility() != 8) {
            HSImageView hSImageView6 = this.d;
            if (hSImageView6 == null) {
                kotlin.jvm.internal.l.c("backgroundBelowVideoView");
            }
            hSImageView6.setVisibility(8);
        }
        b(false, str);
        ILiveParentLoadingView iLiveParentLoadingView = this.j;
        if (iLiveParentLoadingView != null) {
            iLiveParentLoadingView.hideBackground();
        }
    }

    private final void R() {
        ILiveParentLoadingView iLiveParentLoadingView = this.j;
        if (iLiveParentLoadingView != null) {
            iLiveParentLoadingView.hideBackground();
        }
    }

    private final void b(String str) {
        b(true, str);
    }

    private final void b(String str, boolean z) {
        Function0<? extends Fragment> function0 = this.g;
        if (function0 == null) {
            kotlin.jvm.internal.l.c("getFragment");
        }
        Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(function0.invoke(), Fragment.class, "com.byted.broadcast.lite");
        if (fragment.getUserVisibleHint() || !fragment.isHidden()) {
            kotlin.n[] nVarArr = new kotlin.n[3];
            nVarArr[0] = kotlin.t.a("event_name", "liveplay_background_status_check");
            nVarArr[1] = kotlin.t.a("view_bg_reason", str);
            nVarArr[2] = kotlin.t.a("view_bg_status", z ? "show" : "hide");
            com.bytedance.android.livesdk.u.j.b().b("ttlive_room", kotlin.collections.ak.a(nVarArr));
            if (z) {
                com.bytedance.android.livesdk.chatroom.helper.f.a(str, true);
            }
        }
    }

    private final void b(boolean z, String str) {
        Function0<? extends Fragment> function0 = this.g;
        if (function0 == null) {
            kotlin.jvm.internal.l.c("getFragment");
        }
        Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(function0.invoke(), Fragment.class, "com.byted.broadcast.lite");
        if (fragment.getUserVisibleHint() || !fragment.isHidden()) {
            kotlin.n[] nVarArr = new kotlin.n[3];
            nVarArr[0] = kotlin.t.a("event_name", "liveplay_background_status");
            nVarArr[1] = kotlin.t.a("view_bg_reason", str);
            nVarArr[2] = kotlin.t.a("view_status", z ? "show" : "hide");
            com.bytedance.android.livesdk.u.j.b().b("ttlive_room", kotlin.collections.ak.a(nVarArr));
        }
        kotlin.n[] nVarArr2 = new kotlin.n[3];
        nVarArr2[0] = kotlin.t.a("bg_status", z ? "show" : "hide");
        nVarArr2[1] = kotlin.t.a("bg_reason", str);
        nVarArr2[2] = kotlin.t.a("bg_illegal", String.valueOf(this.A.getO()));
        com.bytedance.android.livesdk.u.h.a().a("liveplay_background_monitor", kotlin.collections.ak.a(nVarArr2), new Object[0]);
    }

    public final void a(boolean z, int i2, int i3) {
        com.bytedance.ies.sdk.widgets.a aVar;
        a(com.bytedance.android.live.core.utils.an.b(), "cropBySEI");
        if (this.h == null || (aVar = this.dataCenter) == null) {
            return;
        }
        aVar.a("cmd_video_orientation_changed", new bb(this.A.getX(), this.A.getY()));
    }

    public final void a(com.bytedance.android.livesdk.chatroom.event.ac acVar) {
        kotlin.jvm.internal.l.d(acVar, "event");
        this.n = acVar.g;
        if (acVar.d != null) {
            if (this.A.getD() != LiveRoomState.LIVE_STARTED) {
                return;
            }
            RoomSession roomSession = this.A;
            String str = acVar.d.name;
            kotlin.jvm.internal.l.b(str, "event.quality.name");
            roomSession.a(str);
            this.A.m(true);
            ILivePlayerClient x2 = x();
            if (x2 != null) {
                String str2 = acVar.d.sdkKey;
                kotlin.jvm.internal.l.b(str2, "event.quality.sdkKey");
                x2.switchResolution(str2);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(acVar.b, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        RoomSession roomSession2 = this.A;
        String str3 = acVar.a;
        kotlin.jvm.internal.l.b(str3, "event.qualityName");
        roomSession2.a(str3);
        this.A.m(true);
        ILivePlayerClient x3 = x();
        if (x3 != null) {
            x3.stop();
        }
        if (acVar.e) {
            RoomSession roomSession3 = this.A;
            String str4 = acVar.b;
            kotlin.jvm.internal.l.b(str4, "event.pullUrl");
            roomSession3.d(str4);
            this.A.e(acVar.f);
        } else {
            this.A.b(acVar.b);
            this.A.c(acVar.c);
        }
        Function0<? extends IRoomEngine> function0 = this.f;
        if (function0 == null) {
            kotlin.jvm.internal.l.c("roomEngine");
        }
        IRoomEngine.DefaultImpls.startPullStream$default((IRoomEngine) ZeusTransformUtils.preCheckCast(function0.invoke(), IRoomEngine.class, "com.byted.broadcast.lite"), false, 1, (Object) null);
    }

    public final void c(boolean z) {
        this.A.getJ().k().setValue(Boolean.valueOf(z));
    }

    public static /* synthetic */ void a(LivePlayerWidget livePlayerWidget, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        livePlayerWidget.d(z);
    }

    public final void d(boolean z) {
        if (this.s) {
            kotlin.collections.ak.a(kotlin.t.a("event", "resumeWhenInteract"));
            com.bytedance.android.live.core.b_.a.a("ttlive_link", "room player resume", (Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(), Throwable.class, "com.byted.broadcast.lite"));
        }
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        if (!(!kotlin.jvm.internal.l.a(absLivePlayerView.getRenderView().getParent(), absLivePlayerView))) {
            absLivePlayerView = null;
        }
        if (absLivePlayerView != null) {
            ViewGroup viewGroup = this.containerView;
            View findViewById = viewGroup != null ? viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.render_view, "id", "render_view")) : null;
            IRenderView iRenderView = (IRenderView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(findViewById, IRenderView.class) ? findViewById : null, IRenderView.class, "com.byted.broadcast.lite");
            if (iRenderView != null) {
                absLivePlayerView.setRenderView(iRenderView);
                ILivePlayerClient x2 = x();
                if (x2 != null) {
                    x2.bindRenderView(absLivePlayerView.getRenderView());
                }
            }
        }
        Function0<? extends IRoomEngine> function0 = this.f;
        if (function0 == null) {
            kotlin.jvm.internal.l.c("roomEngine");
        }
        ((IRoomEngine) ZeusTransformUtils.preCheckCast(function0.invoke(), IRoomEngine.class, "com.byted.broadcast.lite")).startPullStream(z);
    }

    public final void o() {
        ILivePlayerClient x2 = x();
        if (x2 != null) {
            x2.stop();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cb, code lost:
    
        if (r2.intValue() != 2) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPause() {
        ILivePlayerClient x2;
        super.onPause();
        boolean z = true;
        if (!kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.A.getJ().d().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            LiveMode z2 = this.A.getZ();
            kotlin.jvm.internal.l.b(z2, "session.streamType");
            if (com.bytedance.android.livesdk.utils.a.a.b(z2) && !U()) {
                com.bytedance.android.live.liveinteract.api.a.a.a a2 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
                kotlin.jvm.internal.l.b(a2, "LinkPlayerState.inst()");
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
                if ((num == null || num.intValue() != 2) && (x2 = x()) != null && x2.isPlaying()) {
                    this.x.removeCallbacksAndMessages(null);
                    Message obtainMessage = this.x.obtainMessage(38);
                    kotlin.jvm.internal.l.b(obtainMessage, "uiHandler.obtainMessage(…_BACKGROUND_STATUE_TIMER)");
                    this.x.sendMessageDelayed(obtainMessage, com.bytedance.android.livesdk.utils.a.a.a());
                }
            }
            if (S()) {
                ILivePlayerClient x3 = x();
                if (x3 != null) {
                    x3.setEnableBackgroundStop(true);
                }
            } else {
                ILivePlayerClient x4 = x();
                if (x4 != null) {
                    LiveMode z3 = this.A.getZ();
                    kotlin.jvm.internal.l.b(z3, "session.streamType");
                    if (com.bytedance.android.livesdk.utils.a.a.a(z3) && !U()) {
                        com.bytedance.android.live.liveinteract.api.a.a.a a3 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
                        kotlin.jvm.internal.l.b(a3, "LinkPlayerState.inst()");
                        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
                        if (num2 != null) {
                        }
                        x4.setEnableBackgroundStop(z);
                    }
                    z = false;
                    x4.setEnableBackgroundStop(z);
                }
            }
            ILivePlayerClient x5 = x();
            if (x5 != null) {
                x5.onBackground();
            }
        }
    }

    public void onStop() {
        ILivePlayerClient x2;
        super.onStop();
        if (!S() || (x2 = x()) == null) {
            return;
        }
        x2.stop();
    }

    private final boolean S() {
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog != null && appLog.isTob()) {
            return true;
        }
        SettingKey<LiveToBFeatureConfig> settingKey = LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH");
        if (((LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveToBFeatureConfig.class, "com.byted.broadcast.lite")).getA() || T()) {
            return true;
        }
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        return kotlin.jvm.internal.l.a("csj_channel", ((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).getChannel());
    }

    private final boolean T() {
        try {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "appContext");
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getInt("LIVE_TOB_ENABLE_BACKGROUND_STOP", 0) == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    private final boolean U() {
        return VideoFloatWindowHelper.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) || VideoFloatWindowHelper.a.i();
    }

    public void onResume() {
        ILivePlayerClient x2;
        super.onResume();
        Function0<? extends Fragment> function0 = this.g;
        if (function0 == null) {
            kotlin.jvm.internal.l.c("getFragment");
        }
        if (((Fragment) ZeusTransformUtils.preCheckCast(function0.invoke(), Fragment.class, "com.byted.broadcast.lite")).getUserVisibleHint()) {
            this.x.removeMessages(38);
            com.bytedance.android.livesdk.utils.a.a.a("resume remove MSG_WHAT_BACKGROUND_STATUE_TIMER");
            Log.i("LivePlayer", "onResume " + this);
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.A.getJ().f().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                com.bytedance.android.live.core.b_.a.b("ttlive_room", "Room is end when resume roomId=" + this.A.getAl() + ", userId=" + this.A.getAm() + ", mAutoStartWhenResume=" + this.A.getH());
                return;
            }
            boolean a2 = VideoInnerFloatManager.a.c().a();
            if (!this.A.getO()) {
                ILivePlayerClient x3 = x();
                if (x3 != null) {
                    x3.onForeground();
                }
                ILivePlayerClient x4 = x();
                if (x4 != null) {
                    x4.unmute();
                }
            }
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.A.getJ().t().getValue(), Boolean.class, "com.byted.broadcast.lite"), false) && (x2 = x()) != null && !x2.isPlaying() && !a2) {
                a(this, false, 1, (Object) null);
            }
            if (this.A.getH()) {
                this.A.getJ().d().setValue(false);
                com.bytedance.android.live.core.b_.a.b("ttlive_room", "LivePlayFragment#onResume, roomId=" + this.A.getAl() + ", userId=" + this.A.getAm() + ", resumePlay=false, mAutoStartWhenResume=" + this.A.getH());
                this.A.o(false);
                if (this.A.getD() == LiveRoomState.PREPARED) {
                    Function0<? extends IRoomEngine> function02 = this.f;
                    if (function02 == null) {
                        kotlin.jvm.internal.l.c("roomEngine");
                    }
                    IRoomEngine.DefaultImpls.startPullStream$default((IRoomEngine) ZeusTransformUtils.preCheckCast(function02.invoke(), IRoomEngine.class, "com.byted.broadcast.lite"), false, 1, (Object) null);
                }
            }
        }
    }

    private final void a(String str, int i2, int i3) {
        Map b2 = kotlin.collections.ak.b(new kotlin.n[]{kotlin.t.a("event_name", "liveplay_resizeVideoView"), kotlin.t.a("reason", str), kotlin.t.a("orientation", Integer.valueOf(this.A.getW())), kotlin.t.a("videoWidth", Integer.valueOf(i2)), kotlin.t.a("videoHeight", Integer.valueOf(i3))});
        AbsLivePlayerView absLivePlayerView = this.a;
        if (absLivePlayerView == null) {
            kotlin.jvm.internal.l.c("playerView");
        }
        b2.put("scaleType", Integer.valueOf(absLivePlayerView.getScaleType()));
        com.bytedance.android.livesdk.u.j.b().b("ttlive_room", b2);
    }

    public void onDestroy() {
        LiveZygoteEventHub j2 = this.A.getJ();
        j2.t().removeObserver(this.z);
        j2.v().removeObserver(this.y);
        super.onDestroy();
    }

    public final void p() {
        this.l.b();
    }
}
