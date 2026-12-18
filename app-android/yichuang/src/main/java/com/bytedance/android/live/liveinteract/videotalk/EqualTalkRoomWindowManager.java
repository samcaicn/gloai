package com.bytedance.android.live.liveinteract.videotalk;

import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.c_.f;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.live.liveinteract.multianchor.g.g;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.utils.MapUtils;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.pushstream.b;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.k;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkerUpdatePositionResult;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiCanvas;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.common.utility.Lists;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: EqualTalkRoomWindowManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¥\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003*\u0001$\u0018\u0000 §\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002§\u0001BA\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\u000e\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020\u0016J\b\u0010h\u001a\u00020fH\u0002J\b\u0010i\u001a\u00020fH\u0016J\b\u0010j\u001a\u00020fH\u0016J\b\u0010k\u001a\u00020fH\u0016J\n\u0010l\u001a\u0004\u0018\u00010mH\u0016J\b\u0010n\u001a\u00020oH\u0016J\u0012\u0010p\u001a\u0002022\b\u0010q\u001a\u0004\u0018\u00010[H\u0016J\u0012\u0010r\u001a\u00020\t2\b\u0010q\u001a\u0004\u0018\u00010[H\u0016J\u0010\u0010s\u001a\u00020\t2\b\u0010t\u001a\u0004\u0018\u00010IJ\u0010\u0010u\u001a\u00020\t2\u0006\u0010v\u001a\u000202H\u0016J\u0012\u0010w\u001a\u00020f2\b\u0010t\u001a\u0004\u0018\u00010IH\u0002J\b\u0010^\u001a\u00020\tH\u0016J\u0010\u0010x\u001a\u00020f2\u0006\u0010y\u001a\u00020zH\u0016J\u001a\u0010{\u001a\u00020f2\u0006\u0010|\u001a\u0002022\b\u0010t\u001a\u0004\u0018\u00010IH\u0016J\u001c\u0010}\u001a\u00020f2\b\u0010~\u001a\u0004\u0018\u00010[2\b\u0010\u007f\u001a\u0004\u0018\u00010\u0016H\u0016J\u0013\u0010\u0080\u0001\u001a\u00020f2\b\u0010t\u001a\u0004\u0018\u00010IH\u0016J\u0013\u0010\u0081\u0001\u001a\u00020f2\b\u0010t\u001a\u0004\u0018\u00010IH\u0016J\u001a\u0010\u0082\u0001\u001a\u00020f2\u0006\u0010|\u001a\u0002022\u0007\u0010\u0083\u0001\u001a\u00020\tH\u0016J\u0015\u0010\u0084\u0001\u001a\u00020f2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016J\u001c\u0010\u0087\u0001\u001a\u00020f2\b\u0010q\u001a\u0004\u0018\u00010[2\u0007\u0010\u0088\u0001\u001a\u00020\tH\u0016J\t\u0010\u0089\u0001\u001a\u00020fH\u0016J\u0014\u0010\u008a\u0001\u001a\u00020f2\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010[H\u0016J\u0015\u0010\u008c\u0001\u001a\u00020f2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0016J\t\u0010\u008e\u0001\u001a\u00020fH\u0016J\t\u0010\u008f\u0001\u001a\u00020fH\u0016J-\u0010\u0090\u0001\u001a\u00020f2\u0010\u0010\u0091\u0001\u001a\u000b\u0012\u0004\u0012\u00020[\u0018\u00010\u0092\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0016¢\u0006\u0003\u0010\u0095\u0001J\u0013\u0010\u0096\u0001\u001a\u00020f2\b\u0010q\u001a\u0004\u0018\u00010[H\u0016J\u0013\u0010\u0097\u0001\u001a\u00020f2\b\u0010q\u001a\u0004\u0018\u00010[H\u0016J\u0012\u0010\u0098\u0001\u001a\u00020f2\u0007\u0010\u0099\u0001\u001a\u000200H\u0002J\t\u0010\u009a\u0001\u001a\u00020fH\u0016J\u0014\u0010\u009b\u0001\u001a\u00020f2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010[H\u0002J\u0007\u0010\u009d\u0001\u001a\u00020fJ\u001c\u0010\u009e\u0001\u001a\u00020f2\u0006\u0010|\u001a\u0002022\t\b\u0002\u0010\u009f\u0001\u001a\u00020\tH\u0002J\t\u0010 \u0001\u001a\u00020fH\u0016J\t\u0010¡\u0001\u001a\u00020fH\u0016J\u0014\u0010¢\u0001\u001a\u00020f2\t\u0010\u0099\u0001\u001a\u0004\u0018\u000100H\u0016J\u0011\u0010£\u0001\u001a\u00020f2\b\u0010¤\u0001\u001a\u00030¥\u0001J\u0007\u0010¦\u0001\u001a\u00020fR\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u000e\u0010&\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b<\u0010+R\u001a\u0010=\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010+\"\u0004\b?\u0010-R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020B0AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020G0FX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010H\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u000e\u0010O\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010QX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010T\u001a\n V*\u0004\u0018\u00010U0UX\u0082\u0004¢\u0006\u0004\n\u0002\u0010WR\u000e\u0010X\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010Y\u001a\u001e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u0002020Zj\u000e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u000202`\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010_\u001a\u001e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u0002020Zj\u000e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u000202`\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010a\u001a\u001e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020\t0Zj\u000e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020\t`\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010b\u001a\u000e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020[0cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020G0FX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¨\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomWindowManager;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter$Callback;", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mIsAnchor", "", "contentView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mContext", "Landroid/content/Context;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "callBack", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager$CallBack;", "liveStream", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;ZLandroid/support/constraint/ConstraintLayout;Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager$CallBack;Lcom/bytedance/android/live/pushstream/ILiveStream;)V", "anchorSurfaceView", "Landroid/view/View;", "getCallBack", "()Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager$CallBack;", "getContentView", "()Landroid/support/constraint/ConstraintLayout;", "cornorView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "dialog", "Landroidx/fragment/app/DialogFragment;", "emojiSoundManager", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/sound/EmojiSoundManager;", "hideGuestBattleAnimator", "Landroid/animation/Animator;", "infoCallback", "com/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomWindowManager$infoCallback$1", "Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomWindowManager$infoCallback$1;", "isPositionUpdating", "getLiveStream", "()Lcom/bytedance/android/live/pushstream/ILiveStream;", "loadFromGuestSwitchScene", "getLoadFromGuestSwitchScene", "()Z", "setLoadFromGuestSwitchScene", "(Z)V", "mCityEffectList", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/CityEffect;", "mCityEffectNum", "", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getMContext", "()Landroid/content/Context;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mGuestAdapter", "Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter;", "mHasAdjustUIBySei", "getMIsAnchor", "mIsAnchorInitVideoState", "getMIsAnchorInitVideoState", "setMIsAnchorInitVideoState", "mLockList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/LinkmicPositionItem;", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mObserver", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mOnlineList", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mPreviewTimeDownSubscribe", "Lio/reactivex/disposables/Disposable;", "mRankRequestDisposable", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRunning", "mRvLinkUserWindow", "Landroidx/recyclerview/widget/RecyclerView;", "mSeiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "mTopMarginRatio", "", "kotlin.jvm.PlatformType", "Ljava/lang/Float;", "mWindowTopMargin", "mediaTypesSEI", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "needAdjustBattleUI", "needCountDown", "positionTypeSEI", "seiTopBgHeight", "talkStateMap", "zhufenIconsMap", "", "zhufenObserver", "addAnchorPreview", "", "view", "adjustWindowUI", "cityAnimationFinished", "end", "endCountDown", "getAnchorView", "Landroid/view/SurfaceView;", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "getPosition", "interactId", "isCameraOpen", "isSelf", "userInfo", "isVersionSupported", "version", "logClickSeatHead", "onDynamicEmojiPlayEnd", "emojiMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicDynamicEmojiMessage;", "onEmptyStubClick", "position", "onFirstRemoteVideoFrame", "linkId", "surfaceView", "onGuestRankClick", "onGuestStubClick", "onGuestTalkStateChanged", "isTalking", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onRemoteVideoMute", "mute", "onResume", "onSei", "sei", "onSeiUpdated", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onStart", "onStopSuccess", "onTalkStateUpdated", "ids", "", "talkStates", "", "([Ljava/lang/String;[Z)V", "onUserJoin", "onUserLeaved", "realStartCityAnimation", "cityEffect", "resetStateToNormal", "setCornerMarkUrl", IHostAction.BUNDLE_URL, "setNeedCountDown", "showMatchOrCancelDialog", "fromApplyReason", "start", "startInviteGuideEffect", "startOrEnqueueCityAnimation", "updateLinkerPosition", "targetPosition", "", "updateWindowUI", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EqualTalkRoomWindowManager implements LifecycleOwner, a.a, EqualTalkRoomAdapter.Callback, IWindowManager, g {
    public static final float BASE_WINDOW_HEIGHT = 106.0f;
    public static final double BASE_WINDOW_HEIGHT_RATIO = 0.8833333333333333d;
    public static final float BASE_WINDOW_WIDTH = 120.0f;
    public static final float STREAM_HEIGHT_PARAM = 640.0f;
    public static final float STREAM_WIDTH_PARAM = 360.0f;
    public static final String TAG = "equal_wm";
    public static final float mEqualWindowRelativeHeight = 0.165625f;
    public static final float mEqualWindowRelativeWidth = 0.33333334f;
    private View anchorSurfaceView;
    private final IWindowManager.CallBack callBack;
    private final ConstraintLayout contentView;
    private HSImageView cornorView;
    private DialogFragment dialog;
    private final EmojiSoundManager emojiSoundManager;
    private Animator hideGuestBattleAnimator;
    private final EqualTalkRoomWindowManager$infoCallback$1 infoCallback;
    private boolean isPositionUpdating;
    private final b liveStream;
    private boolean loadFromGuestSwitchScene;
    private final List<CityEffect> mCityEffectList;
    private int mCityEffectNum;
    private CompositeDisposable mCompositeDisposable;
    private final Context mContext;
    private final com.bytedance.ies.sdk.widgets.a mDataCenter;
    private EqualTalkRoomAdapter mGuestAdapter;
    private boolean mHasAdjustUIBySei;
    private final boolean mIsAnchor;
    private boolean mIsAnchorInitVideoState;
    private final ArrayList<com.bytedance.android.live.liveinteract.multianchor.g.g> mLockList;
    private d mMessageManager;
    private final Observer<com.bytedance.ies.sdk.widgets.d> mObserver;
    private List<com.bytedance.android.live.liveinteract.plantform.model.d> mOnlineList;
    private Disposable mPreviewTimeDownSubscribe;
    private Disposable mRankRequestDisposable;
    private final Room mRoom;
    private boolean mRunning;
    private RecyclerView mRvLinkUserWindow;
    private f mSeiHelper;
    private final Float mTopMarginRatio;
    private float mWindowTopMargin;
    private final HashMap<String, Integer> mediaTypesSEI;
    private boolean needAdjustBattleUI;
    private boolean needCountDown;
    private final HashMap<String, Integer> positionTypeSEI;
    private int seiTopBgHeight;
    private HashMap<String, Boolean> talkStateMap;
    private final Map<String, String> zhufenIconsMap;
    private Observer<com.bytedance.ies.sdk.widgets.d> zhufenObserver;

    public boolean isVersionSupported(int version) {
        return version == 6;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onResume() {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onUserJoin(String interactId) {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void startInviteGuideEffect() {
    }

    public EqualTalkRoomWindowManager(Room room, boolean z, ConstraintLayout constraintLayout, Context context, com.bytedance.ies.sdk.widgets.a aVar, IWindowManager.CallBack callBack, b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IWindowManager.CallBack callBack2 = (IWindowManager.CallBack) ZeusTransformUtils.wrapperContextForParams(callBack, IWindowManager.CallBack.class, "com.byted.broadcast.lite");
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(room, "mRoom");
        l.d(constraintLayout, "contentView");
        l.d(context2, "mContext");
        l.d(aVar, "mDataCenter");
        l.d(callBack2, "callBack");
        this.mRoom = room;
        this.mIsAnchor = z;
        this.contentView = constraintLayout;
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.mContext = wrapperContext;
        this.mDataCenter = aVar;
        this.callBack = callBack2;
        this.liveStream = bVar2;
        SettingKey<Float> settingKey = LiveSettingKeys.LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO;
        l.b(settingKey, "LiveSettingKeys.LIVE_EQU…ALK_ROOM_TOP_MARGIN_RATIO");
        Float f = (Float) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Float.class, "com.byted.broadcast.lite");
        this.mTopMarginRatio = f;
        l.b(f, "mTopMarginRatio");
        this.mWindowTopMargin = (an.b() / 360.0f) * 640.0f * glide.floatValue();
        this.mSeiHelper = new f((a.a) ZeusTransformUtils.preCheckCast(this, a.a.class, "com.byted.broadcast.lite"));
        this.mCompositeDisposable = new CompositeDisposable();
        this.emojiSoundManager = new EmojiSoundManager(wrapperContext, z, bVar2);
        this.mediaTypesSEI = new HashMap<>();
        this.positionTypeSEI = new HashMap<>();
        this.mLockList = new ArrayList<>();
        this.mCityEffectList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Observer<com.bytedance.ies.sdk.widgets.d> observer = (Observer) ZeusTransformUtils.preCheckCast(new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$mObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
                boolean z2;
                EqualTalkRoomAdapter equalTalkRoomAdapter;
                if (dVar != null && l.a("data_big_party_support_send_gift_to_linker", dVar.a())) {
                    if (dVar.b() != null) {
                        Object b = dVar.b();
                        if (b == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Boolean");
                        }
                        z2 = ((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    } else {
                        z2 = false;
                    }
                    equalTalkRoomAdapter = EqualTalkRoomWindowManager.this.mGuestAdapter;
                    if (equalTalkRoomAdapter != null) {
                        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = equalTalkRoomAdapter.getGuestList().iterator();
                        while (it.hasNext()) {
                            ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).B = z2;
                        }
                        equalTalkRoomAdapter.notifyDataSetChanged();
                    }
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
        this.mObserver = observer;
        this.infoCallback = new EqualTalkRoomWindowManager$infoCallback$1(this);
        this.zhufenIconsMap = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.zhufenObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$zhufenObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
                if (dVar != null) {
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
        aVar.a("data_big_party_support_send_gift_to_linker", observer).a("cmd_show_anchor_pause_tip_view", observer);
        this.talkStateMap = new HashMap<>(9);
    }

    public final Room getMRoom() {
        return this.mRoom;
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final ConstraintLayout getContentView() {
        return this.contentView;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final com.bytedance.ies.sdk.widgets.a getMDataCenter() {
        return this.mDataCenter;
    }

    public final IWindowManager.CallBack getCallBack() {
        return this.callBack;
    }

    public /* synthetic */ EqualTalkRoomWindowManager(Room room, boolean z, ConstraintLayout constraintLayout, Context context, com.bytedance.ies.sdk.widgets.a aVar, IWindowManager.CallBack callBack, b bVar, int i, kotlin.jvm.internal.g gVar) {
        this(room, z, constraintLayout, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar, (IWindowManager.CallBack) ZeusTransformUtils.wrapperContextForParams(callBack, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), (i & 64) != 0 ? (b) ZeusTransformUtils.preCheckCast((Object) null, b.class, "com.byted.broadcast.lite") : (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    public final b getLiveStream() {
        return this.liveStream;
    }

    public final boolean getMIsAnchorInitVideoState() {
        return this.mIsAnchorInitVideoState;
    }

    public final void setMIsAnchorInitVideoState(boolean z) {
        this.mIsAnchorInitVideoState = z;
    }

    public final boolean getLoadFromGuestSwitchScene() {
        return this.loadFromGuestSwitchScene;
    }

    public final void setLoadFromGuestSwitchScene(boolean z) {
        this.loadFromGuestSwitchScene = z;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void start() {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter2;
        IVideoTalkGuestService a;
        this.mRunning = true;
        this.mHasAdjustUIBySei = false;
        if (this.mIsAnchor || ((a = IVideoTalkGuestService.b.a()) != null && a.isEngineOn())) {
            k kVar = new k(0);
            kVar.d = (int) (this.mWindowTopMargin + (an.b() * 0.8833333333333333d));
            this.mDataCenter.a("cmd_equal_talkroom_state_change", kVar);
            this.contentView.setVisibility(0);
        } else {
            this.contentView.setVisibility(8);
        }
        this.mRvLinkUserWindow = (RecyclerView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.rv_blinddate_window, "id", "rv_blinddate_window")), RecyclerView.class, "com.byted.broadcast.lite");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(this.contentView, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.iv_top_bg, "id", "iv_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        SettingKey<String> settingKey = LiveSettingKeys.LIVE_EQUALROOM_TOP_BG_URL;
        l.b(settingKey, "LiveSettingKeys.LIVE_EQUALROOM_TOP_BG_URL");
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(this.contentView, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.iv_bottom_bg, "id", "iv_bottom_bg")), HSImageView.class, "com.byted.broadcast.lite");
        SettingKey<String> settingKey2 = LiveSettingKeys.LIVE_EQUALROOM_BOTTOM_BG_URL;
        l.b(settingKey2, "LiveSettingKeys.LIVE_EQUALROOM_BOTTOM_BG_URL");
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, (String) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), String.class, "com.byted.broadcast.lite"));
        if (this.mIsAnchor) {
            IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
            if (a2 != null && (linkUserInfoCenter2 = a2.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter2.a((h.b<com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(this.infoCallback, h.b.class, "com.byted.broadcast.lite"));
            }
        } else {
            IVideoTalkGuestService a3 = IVideoTalkGuestService.b.a();
            if (a3 != null && (linkUserInfoCenter = a3.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter.a((h.b<com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(this.infoCallback, h.b.class, "com.byted.broadcast.lite"));
            }
        }
        updateWindowUI();
        this.mIsAnchorInitVideoState = false;
        d dVar = (d) ZeusTransformUtils.preCheckCast(this.mDataCenter.b("data_message_manager", (Object) null), d.class, "com.byted.broadcast.lite");
        this.mMessageManager = dVar;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        this.mDataCenter.a("data_interact_audience_video_translation", false);
    }

    public final void updateWindowUI() {
        this.contentView.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$updateWindowUI$1
            @Override // java.lang.Runnable
            public final void run() {
                EqualTalkRoomAdapter equalTalkRoomAdapter;
                EqualTalkRoomWindowManager.this.adjustWindowUI();
                equalTalkRoomAdapter = EqualTalkRoomWindowManager.this.mGuestAdapter;
                if (equalTalkRoomAdapter != null) {
                    equalTalkRoomAdapter.notifyDataSetChanged();
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustWindowUI() {
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView;
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(6), List.class, "com.byted.broadcast.lite");
        for (int i = 0; i <= 8; i++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = new com.bytedance.android.live.liveinteract.plantform.model.d();
            dVar.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
            list.add(dVar);
        }
        double b = (an.b() / 3.0f) * 0.8833333333333333d;
        this.mGuestAdapter = new EqualTalkRoomAdapter(list, (EqualTalkRoomAdapter.Callback) ZeusTransformUtils.preCheckCast(this, EqualTalkRoomAdapter.Callback.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(this.callBack.getSurfaceViewMap(), Map.class, "com.byted.broadcast.lite"), this.mIsAnchor, (int) ((an.b() - (an.a(2.0f) * 2)) / 3.0f), (int) b, 0, 64, null);
        RecyclerView recyclerView2 = this.mRvLinkUserWindow;
        final int i2 = 3;
        if (recyclerView2 != null && recyclerView2.getItemDecorationCount() == 0 && (recyclerView = this.mRvLinkUserWindow) != null) {
            recyclerView.addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new EqualGridItemDecoration(3, an.a(2.0f), (Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_equal_talk_item_decoration, "color", "ttlive_equal_talk_item_decoration"))), Drawable.class, "com.byted.broadcast.lite")), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView3 = this.mRvLinkUserWindow;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.mGuestAdapter, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView4 = this.mRvLinkUserWindow;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator((RecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView5 = this.mRvLinkUserWindow;
        if (recyclerView5 != null) {
            final Context context = this.mContext;
            recyclerView5.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new GridLayoutManager(this, context, i2) { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$adjustWindowUI$1
                final /* synthetic */ EqualTalkRoomWindowManager this$0;

                public boolean canScrollHorizontally() {
                    return false;
                }

                public boolean canScrollVertically() {
                    return false;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<android.content.Context> r0 = android.content.Context.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        android.content.Context r4 = (android.content.Context) r4
                        r2.this$0 = r3
                        r2.<init>(r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$adjustWindowUI$1.<init>(com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager, android.content.Context, int):void");
                }
            }, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        }
        this.seiTopBgHeight = (int) this.mWindowTopMargin;
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(this.contentView, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.iv_top_bg, "id", "iv_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "contentView.iv_top_bg");
        hSImageView.getLayoutParams().height = (int) this.mWindowTopMargin;
        RecyclerView recyclerView6 = this.mRvLinkUserWindow;
        if (recyclerView6 != null && (layoutParams = recyclerView6.getLayoutParams()) != null) {
            layoutParams.height = (int) ((b * 3) + (an.a(2.0f) * 2));
        }
        this.infoCallback.onOnlineListChanged((List) ZeusTransformUtils.preCheckCast(this.callBack.getOnlineList(), List.class, "com.byted.broadcast.lite"));
        this.infoCallback.onLockListChanged((List) ZeusTransformUtils.preCheckCast(this.mLockList, List.class, "com.byted.broadcast.lite"));
        this.callBack.invalidateSei();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void end() {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        Dialog dialog;
        DialogFragment dialogFragment;
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter2;
        this.mDataCenter.a("cmd_equal_talkroom_state_change", new k(1));
        this.mDataCenter.a("cmd_interact_player_view_change", new com.bytedance.android.live.liveinteract.api.b.b.a(false, 0));
        this.mRunning = false;
        this.contentView.setVisibility(8);
        if (this.mIsAnchor) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            if (a != null && (linkUserInfoCenter2 = a.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter2.b((h.b<com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(this.infoCallback, h.b.class, "com.byted.broadcast.lite"));
            }
        } else {
            IVideoTalkGuestService a2 = IVideoTalkGuestService.b.a();
            if (a2 != null && (linkUserInfoCenter = a2.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter.b((h.b<com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(this.infoCallback, h.b.class, "com.byted.broadcast.lite"));
            }
        }
        this.mDataCenter.c("data_big_party_support_send_gift_to_linker", this.mObserver);
        d dVar = this.mMessageManager;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        this.mCompositeDisposable.dispose();
        Disposable disposable = this.mRankRequestDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        DialogFragment dialogFragment2 = this.dialog;
        if (dialogFragment2 != null && (dialog = dialogFragment2.getDialog()) != null && dialog.isShowing() && (dialogFragment = this.dialog) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        this.dialog = (DialogFragment) ZeusTransformUtils.preCheckCast((Object) null, DialogFragment.class, "com.byted.broadcast.lite");
        this.emojiSoundManager.c();
        Disposable disposable2 = this.mPreviewTimeDownSubscribe;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onSei(String sei) {
        if (this.mRunning) {
            this.mSeiHelper.a(sei);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public SurfaceView getAnchorView() {
        HashMap<String, View> surfaceViewMap = this.callBack.getSurfaceViewMap();
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        View view = (View) ZeusTransformUtils.preCheckCast(surfaceViewMap.get(h.p()), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            if (!ZeusTransformUtils.instanceOf(view, SurfaceView.class)) {
                view = null;
            }
            if (view != null) {
                return (SurfaceView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(view, SurfaceView.class) ? view : null, SurfaceView.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public void onEmptyStubClick(int i, com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        if (this.mIsAnchor) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            if (a != null) {
                a.showInviteAndPermitDialog(0, "seat", i);
                return;
            }
            return;
        }
        if (dVar == null || dVar.z != g.a.b.ordinal()) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            l.b(a2, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 0) {
                IVideoTalkGuestService a3 = IVideoTalkGuestService.b.a();
                if (a3 != null) {
                    a3.apply(i, com.bytedance.android.live.liveinteract.plantform.c.a.b, "video_empty_stub_click");
                    return;
                }
                return;
            }
            if (num != null && num.intValue() == 1) {
                if (com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a(this.mRoom)) {
                    return;
                }
                if (com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a()) {
                    showMatchOrCancelDialog$default(this, i, false, 2, null);
                    return;
                } else {
                    new com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.d(this.mContext, this.mDataCenter, i, false).show();
                    return;
                }
            }
            if (num != null && num.intValue() == 2) {
                if (com.bytedance.android.live.liveinteract.chatroom.chatroom.g.b.a(this.mIsAnchor)) {
                    com.bytedance.android.live.liveinteract.chatroom.chatroom.g.b.a(this.mContext, true, this.mRoom, i, this.mCompositeDisposable, true, false, false, true, true, (Function1) ZeusTransformUtils.preCheckCast(new EqualTalkRoomWindowManager$onEmptyStubClick$1(this, i), Function1.class, "com.byted.broadcast.lite"));
                } else {
                    updateLinkerPosition(i);
                }
            }
        }
    }

    static /* synthetic */ void showMatchOrCancelDialog$default(EqualTalkRoomWindowManager equalTalkRoomWindowManager, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        equalTalkRoomWindowManager.showMatchOrCancelDialog(i, z);
    }

    private final void showMatchOrCancelDialog(int position, boolean fromApplyReason) {
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) ZeusTransformUtils.preCheckCast(j.a(ChatMatchWidget.a, ChatMatchViewModel.class), ChatMatchViewModel.class, "com.byted.broadcast.lite");
        if (chatMatchViewModel != null) {
            chatMatchViewModel.c(fromApplyReason);
        } else {
            new com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.d(this.mContext, this.mDataCenter, position, false).show();
        }
    }

    public final void updateLinkerPosition(long targetPosition) {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        if (this.isPositionUpdating) {
            return;
        }
        this.isPositionUpdating = true;
        System.currentTimeMillis();
        this.mCompositeDisposable.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateLinkerPosition(this.mRoom.getId(), this.mRoom.getId(), targetPosition, 8).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<LinkerUpdatePositionResult>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$updateLinkerPosition$1
            public /* synthetic */ void accept(Object obj) {
                accept((com.bytedance.android.live.network.response.d<LinkerUpdatePositionResult>) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(com.bytedance.android.live.network.response.d<LinkerUpdatePositionResult> dVar) {
                EqualTalkRoomWindowManager$infoCallback$1 equalTalkRoomWindowManager$infoCallback$1;
                EqualTalkRoomWindowManager.this.isPositionUpdating = false;
                LinkerUpdatePositionResult linkerUpdatePositionResult = (LinkerUpdatePositionResult) ZeusTransformUtils.preCheckCast(dVar.data, LinkerUpdatePositionResult.class, "com.byted.broadcast.lite");
                if (linkerUpdatePositionResult != null) {
                    equalTalkRoomWindowManager$infoCallback$1 = EqualTalkRoomWindowManager.this.infoCallback;
                    equalTalkRoomWindowManager$infoCallback$1.onOnlineListChanged((List) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(linkerUpdatePositionResult.a(), false, 1, (Object) null), List.class, "com.byted.broadcast.lite"));
                    EqualTalkRoomWindowManager.this.getCallBack().invalidateSei();
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$updateLinkerPosition$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                EqualTalkRoomWindowManager.this.isPositionUpdating = false;
                o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(EqualTalkRoomWindowManager.this.getMContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
        IVideoTalkGuestService a = IVideoTalkGuestService.b.a();
        if (a == null || (linkUserInfoCenter = a.getLinkUserInfoCenter()) == null) {
            return;
        }
        TalkRoomLogUtils.b(linkUserInfoCenter.e(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()) + 1, (int) targetPosition);
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        int i;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, by.class)) {
            if (((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite")).b()) {
                this.emojiSoundManager.a((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite"));
            }
            ((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite")).setCurrUserIsAnchor(this.mIsAnchor);
            EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
            if (equalTalkRoomAdapter != null) {
                User user = ((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite")).a;
                l.b(user, "message.fromUser");
                String id = user.getId();
                l.b(id, "message.fromUser.id");
                i = equalTalkRoomAdapter.findLinkMicUserPosition(id, "");
            } else {
                i = -1;
            }
            if (i < 0) {
                return;
            }
            RecyclerView recyclerView = this.mRvLinkUserWindow;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
            if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class)) {
                ((EqualTalkRoomAdapter.BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class, "com.byted.broadcast.lite")).onReceiveDynamicEmojiMessage((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public void onGuestTalkStateChanged(int position, boolean isTalking) {
        RecyclerView recyclerView = this.mRvLinkUserWindow;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(position) : null;
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class)) {
            ((EqualTalkRoomAdapter.BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class, "com.byted.broadcast.lite")).onTalkStateChanged(isTalking);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public void onGuestStubClick(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        User a;
        logClickSeatHead(dVar);
        if (isSelf(dVar)) {
            IService a2 = e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).isEnableTalkRoomEmoji()) {
                com.bytedance.ies.sdk.widgets.a aVar = this.mDataCenter;
                if (dVar == null) {
                    l.a();
                }
                aVar.a("data_self_is_silenced", Boolean.valueOf(dVar.d != 0));
                DynamicEmojiDialog.INSTANCE.newInstance(this.mContext, this.mDataCenter, true, "seat").show();
                return;
            }
        }
        if (this.mIsAnchor) {
            new VideoTalkRoomManageDialog(this.mContext, dVar, true, "").setParams("seat").show();
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h() && !isSelf(dVar)) {
            if (!l.a(this.mRoom.getOwnerUserId(), (dVar == null || (a = dVar.a()) == null) ? null : a.getId())) {
                new VideoTalkRoomManageDialog(this.mContext, dVar, false, "").setParams("seat").show();
                return;
            }
        }
        if (isSelf(dVar)) {
            new VideoTalkRoomManageDialog(this.mContext, dVar, false, "").setParams("seat").show();
        } else {
            com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(dVar != null ? dVar.a() : null).setClickUserPosition(UserProfileEvent.POSITION_LINKED_AUDIENCE).setReportSource("audience_audio").setReportType(UserProfileEvent.DATA_TYPE_CARD_LINKED_AUDIENCE).setShowSendGift(true));
        }
    }

    private final void logClickSeatHead(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        User a;
        if (dVar == null || (a = dVar.a()) == null) {
            return;
        }
        String str = isSelf(dVar) ? "oneself" : l.a(a.getId(), this.mRoom.getOwnerUserId()) ? "anchor" : "audience";
        String id = a.getId();
        l.b(id, "it.id");
        TalkRoomLogUtils.a(id, str);
    }

    public final boolean isSelf(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        User a;
        return l.a((dVar == null || (a = dVar.a()) == null) ? null : a.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public void onGuestRankClick(final com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        Disposable disposable = this.mRankRequestDisposable;
        if ((disposable != null && !disposable.isDisposed()) || this.mRoom.getOwner() == null || dVar == null || dVar.a() == null) {
            return;
        }
        LinkApi linkApi = (LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite");
        long id = this.mRoom.getId();
        User owner = this.mRoom.getOwner();
        l.b(owner, "mRoom.owner");
        String secUid = owner.getSecUid();
        User a = dVar.a();
        l.b(a, "userInfo.user");
        this.mRankRequestDisposable = linkApi.getLinkerRankList(id, secUid, a.getSecUid(), 8).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$onGuestRankClick$1
            public /* synthetic */ void accept(Object obj) {
                accept((com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
            
                r0 = r6.this$0.dialog;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e> r7) {
                /*
                    r6 = this;
                    r0 = 0
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    if (r7 == 0) goto L10
                    T r2 = r7.data
                    java.lang.Class<com.bytedance.android.livesdk.rank.model.e> r3 = com.bytedance.android.livesdk.rank.model.e.class
                    java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
                    com.bytedance.android.livesdk.rank.model.e r2 = (com.bytedance.android.livesdk.rank.model.e) r2
                    goto L11
                L10:
                    r2 = r0
                L11:
                    if (r2 == 0) goto Lba
                    com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r2 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.this
                    androidx.fragment.app.DialogFragment r2 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getDialog$p(r2)
                    if (r2 == 0) goto L1f
                    android.app.Dialog r0 = r2.getDialog()
                L1f:
                    if (r0 == 0) goto L35
                    com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.this
                    androidx.fragment.app.DialogFragment r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getDialog$p(r0)
                    if (r0 == 0) goto Lba
                    android.app.Dialog r0 = r0.getDialog()
                    if (r0 == 0) goto Lba
                    boolean r0 = r0.isShowing()
                    if (r0 != 0) goto Lba
                L35:
                    com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.this
                    java.lang.Class<com.bytedance.android.livesdk.rank.IRankService> r2 = com.bytedance.android.livesdk.rank.IRankService.class
                    com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.m.e.a(r2)
                    java.lang.Class<com.bytedance.android.livesdk.rank.IRankService> r3 = com.bytedance.android.livesdk.rank.IRankService.class
                    java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
                    com.bytedance.android.livesdk.rank.IRankService r2 = (com.bytedance.android.livesdk.rank.IRankService) r2
                    com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r3 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.this
                    android.content.Context r3 = r3.getMContext()
                    android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
                    java.lang.Class<android.content.Context> r4 = android.content.Context.class
                    java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
                    android.content.Context r3 = (android.content.Context) r3
                    if (r3 == 0) goto Lb2
                    java.lang.Class<androidx.fragment.app.FragmentActivity> r4 = androidx.fragment.app.FragmentActivity.class
                    java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
                    androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
                    java.lang.Class<android.app.Activity> r4 = android.app.Activity.class
                    java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
                    android.app.Activity r3 = (android.app.Activity) r3
                    com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r4 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.this
                    com.bytedance.ies.sdk.widgets.a r4 = r4.getMDataCenter()
                    T r7 = r7.data
                    java.lang.Class<com.bytedance.android.livesdk.rank.model.e> r5 = com.bytedance.android.livesdk.rank.model.e.class
                    java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r5, r1)
                    com.bytedance.android.livesdk.rank.model.e r7 = (com.bytedance.android.livesdk.rank.model.e) r7
                    com.bytedance.android.live.liveinteract.plantform.model.d r5 = r2
                    com.bytedance.android.live.base.model.user.User r5 = r5.a()
                    androidx.fragment.app.DialogFragment r7 = r2.getLinkerRankDialog(r3, r4, r7, r5)
                    com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$setDialog$p(r0, r7)
                    com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r7 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.this
                    androidx.fragment.app.DialogFragment r7 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.access$getDialog$p(r7)
                    if (r7 == 0) goto Lba
                    com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager r0 = com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager.this
                    android.content.Context r0 = r0.getMContext()
                    android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
                    java.lang.Class<android.content.Context> r2 = android.content.Context.class
                    java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
                    android.content.Context r0 = (android.content.Context) r0
                    java.lang.Class<androidx.fragment.app.FragmentActivity> r2 = androidx.fragment.app.FragmentActivity.class
                    java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
                    androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
                    androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
                    java.lang.String r1 = "LinerRankDialog"
                    r7.show(r0, r1)
                    goto Lba
                Lb2:
                    kotlin.u r7 = new kotlin.u
                    java.lang.String r0 = "null cannot be cast to non-null type android.support.v4.app.FragmentActivity"
                    r7.<init>(r0)
                    throw r7
                Lba:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$onGuestRankClick$1.accept(com.bytedance.android.live.network.response.d):void");
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager$onGuestRankClick$2
            public final void accept(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public void onDynamicEmojiPlayEnd(by byVar) {
        l.d(byVar, "emojiMessage");
        this.mDataCenter.a("cmd_show_dynamic_emoji_in_comment", byVar);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public boolean needCountDown() {
        if (this.mIsAnchor || !this.needCountDown) {
            return false;
        }
        this.needCountDown = false;
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public void endCountDown() {
        this.callBack.endCountDown();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public void startOrEnqueueCityAnimation(CityEffect cityEffect) {
        if (cityEffect == null) {
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a, "LinkPlayerState.inst()");
        if (a.f()) {
            this.mCityEffectList.add(cityEffect);
        } else {
            realStartCityAnimation(cityEffect);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.Callback
    public void cityAnimationFinished() {
        int i = this.mCityEffectNum - 1;
        this.mCityEffectNum = i;
        if (i == 0) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(false);
            if (this.mCityEffectList.size() > 0) {
                realStartCityAnimation((CityEffect) ZeusTransformUtils.preCheckCast(this.mCityEffectList.remove(0), CityEffect.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void realStartCityAnimation(CityEffect cityEffect) {
        Integer num;
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(true);
        this.mCityEffectNum = 0;
        List list = cityEffect.showEffectUserIdList;
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
                if (equalTalkRoomAdapter != null) {
                    l.b(str, "it");
                    num = Integer.valueOf(equalTalkRoomAdapter.findLinkMicUserPosition(str));
                } else {
                    num = null;
                }
                if (num == null) {
                    l.a();
                }
                if (num.intValue() >= 0) {
                    RecyclerView recyclerView = this.mRvLinkUserWindow;
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(num.intValue()) : null;
                    if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class)) {
                        ((EqualTalkRoomAdapter.BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class, "com.byted.broadcast.lite")).startCityAnimation(cityEffect);
                        this.mCityEffectNum++;
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onTalkStateUpdated(String[] ids, boolean[] talkStates) {
        if (ids != null) {
            int length = ids.length;
            for (int i = 0; i < length; i++) {
                if (talkStates != null) {
                }
            }
        }
        EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
        if (equalTalkRoomAdapter != null) {
            equalTalkRoomAdapter.updateTalkState(this.talkStateMap);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onSeiUpdated(SeiAppData sei) {
        boolean z;
        this.contentView.setVisibility(0);
        if (sei == null || Lists.isEmpty(sei.getGrids())) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int size = sei.getGrids().size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = "";
        }
        boolean[] zArr = new boolean[sei.getGrids().size()];
        int size2 = sei.getGrids().size();
        for (int i2 = 0; i2 < size2; i2++) {
            SeiRegion seiRegion = (SeiRegion) ZeusTransformUtils.preCheckCast(sei.getGrids().get(i2), SeiRegion.class, "com.byted.broadcast.lite");
            l.b(seiRegion, "region");
            strArr[i2] = seiRegion.getInteractId().toString();
            zArr[i2] = seiRegion.isTalking();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String interactId = seiRegion.getInteractId();
            l.b(interactId, "region.interactId");
            map.put(interactId, Integer.valueOf(seiRegion.getType()));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
            String interactId2 = seiRegion.getInteractId();
            l.b(interactId2, "region.interactId");
            map2.put(interactId2, Integer.valueOf(seiRegion.position));
        }
        onTalkStateUpdated(strArr, zArr);
        if (MapUtils.isSameMap((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(this.mediaTypesSEI, Map.class, "com.byted.broadcast.lite"))) {
            z = false;
        } else {
            this.mediaTypesSEI.clear();
            this.mediaTypesSEI.putAll((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            z = true;
        }
        if (!MapUtils.isSameMap((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(this.positionTypeSEI, Map.class, "com.byted.broadcast.lite"))) {
            this.positionTypeSEI.clear();
            this.positionTypeSEI.putAll((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
            z = true;
        }
        if (z) {
            this.infoCallback.onOnlineListChanged((List) ZeusTransformUtils.preCheckCast(this.callBack.getOnlineList(), List.class, "com.byted.broadcast.lite"));
        }
        if (this.mHasAdjustUIBySei) {
            return;
        }
        SeiCanvas canvas = sei.getCanvas();
        int coerceAtMost = RangesKt.coerceAtMost(an.b(), an.a());
        l.b(canvas, "canvas");
        Float f = this.mTopMarginRatio;
        l.b(f, "mTopMarginRatio");
        int height = (int) (canvas.getHeight() * ((coerceAtMost * 1.0f) / canvas.getWidth()) * glide.floatValue());
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(this.contentView, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.iv_top_bg, "id", "iv_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "contentView.iv_top_bg");
        hSImageView.getLayoutParams().height = height;
        this.seiTopBgHeight = height;
        com.bytedance.android.live.core.b_.a.c(TAG, "onSeiUpdated ivTopBg h=" + height + " hasChange=" + z);
        k kVar = new k(0);
        kVar.d = (int) (((double) height) + (((double) coerceAtMost) * 0.8833333333333333d));
        this.mDataCenter.a("cmd_equal_talkroom_state_change", kVar);
        this.mHasAdjustUIBySei = true;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onFirstRemoteVideoFrame(String linkId, View surfaceView) {
        this.callBack.getSurfaceViewMap().put(linkId, surfaceView);
        if (!this.callBack.getVideoState().containsKey(linkId)) {
            HashMap<String, Boolean> videoState = this.callBack.getVideoState();
            l.b(videoState, "callBack.videoState");
            ((Map) ZeusTransformUtils.preCheckCast(videoState, Map.class, "com.byted.broadcast.lite")).put(linkId, false);
        }
        if (ZeusTransformUtils.instanceOf(surfaceView, SurfaceView.class)) {
            ((SurfaceView) ZeusTransformUtils.preCheckCast(surfaceView, SurfaceView.class, "com.byted.broadcast.lite")).setZOrderMediaOverlay(true);
        }
        EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
        RecyclerView.ViewHolder viewHolder = null;
        Integer valueOf = equalTalkRoomAdapter != null ? Integer.valueOf(equalTalkRoomAdapter.findLinkMicUserPosition("", linkId)) : null;
        RecyclerView recyclerView = this.mRvLinkUserWindow;
        if (recyclerView != null) {
            viewHolder = recyclerView.findViewHolderForAdapterPosition(valueOf != null ? valueOf.intValue() : -1);
        }
        if (ZeusTransformUtils.instanceOf(viewHolder, EqualTalkRoomAdapter.BaseGuestViewHolder.class)) {
            ((EqualTalkRoomAdapter.BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, EqualTalkRoomAdapter.BaseGuestViewHolder.class, "com.byted.broadcast.lite")).onMediaTypeChanged(1);
        } else {
            this.infoCallback.onOnlineListChanged(this.mOnlineList);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onUserLeaved(String interactId) {
        this.callBack.getVideoState().remove(interactId);
        this.infoCallback.onOnlineListChanged(this.mOnlineList);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void resetStateToNormal() {
        EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
        if (equalTalkRoomAdapter != null) {
            equalTalkRoomAdapter.tryFilterSelfFromGuestList();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onStart() {
        this.contentView.setVisibility(0);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onRemoteVideoMute(String interactId, boolean mute) {
        HashMap<String, Boolean> videoState = this.callBack.getVideoState();
        l.b(videoState, "callBack.videoState");
        ((Map) ZeusTransformUtils.preCheckCast(videoState, Map.class, "com.byted.broadcast.lite")).put(interactId, Boolean.valueOf(mute));
        EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
        RecyclerView.ViewHolder viewHolder = null;
        Integer valueOf = equalTalkRoomAdapter != null ? Integer.valueOf(equalTalkRoomAdapter.findLinkMicUserPosition("", interactId)) : null;
        RecyclerView recyclerView = this.mRvLinkUserWindow;
        if (recyclerView != null) {
            viewHolder = recyclerView.findViewHolderForAdapterPosition(valueOf != null ? valueOf.intValue() : -1);
        }
        if (ZeusTransformUtils.instanceOf(viewHolder, EqualTalkRoomAdapter.BaseGuestViewHolder.class)) {
            ((EqualTalkRoomAdapter.BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, EqualTalkRoomAdapter.BaseGuestViewHolder.class, "com.byted.broadcast.lite")).onMediaTypeChanged(mute ? 2 : 1);
            return;
        }
        EqualTalkRoomWindowManager$infoCallback$1 equalTalkRoomWindowManager$infoCallback$1 = this.infoCallback;
        if (equalTalkRoomWindowManager$infoCallback$1 != null) {
            equalTalkRoomWindowManager$infoCallback$1.onOnlineListChanged(this.mOnlineList);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public boolean isCameraOpen(String interactId) {
        return l.a((Boolean) ZeusTransformUtils.preCheckCast(this.callBack.getVideoState().get(interactId), Boolean.class, "com.byted.broadcast.lite"), false);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public int getPosition(String interactId) {
        EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
        if (equalTalkRoomAdapter != null) {
            return equalTalkRoomAdapter.findLinkMicUserPosition("", interactId);
        }
        return -1;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onStopSuccess() {
        Iterator<String> it = this.callBack.getSurfaceViewMap().keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
            int findLinkMicUserPosition = equalTalkRoomAdapter != null ? equalTalkRoomAdapter.findLinkMicUserPosition("", str) : -1;
            if (findLinkMicUserPosition >= 0) {
                RecyclerView recyclerView = this.mRvLinkUserWindow;
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(findLinkMicUserPosition) : null;
                if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class)) {
                    ((EqualTalkRoomAdapter.BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, EqualTalkRoomAdapter.BaseGuestViewHolder.class, "com.byted.broadcast.lite")).removeSurfaceView();
                }
            }
        }
        this.callBack.getSurfaceViewMap().clear();
        this.callBack.getVideoState().clear();
        this.mHasAdjustUIBySei = false;
    }

    private final void setCornerMarkUrl(String url) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || n.a(charSequence))) {
            HSImageView hSImageView = this.cornorView;
            if (hSImageView != null) {
                hSImageView.setImageURI(url);
                return;
            }
            return;
        }
        HSImageView hSImageView2 = this.cornorView;
        if (hSImageView2 != null) {
            hSImageView2.setImageDrawable((Drawable) null);
        }
    }

    public Lifecycle getLifecycle() {
        return getLifecycle();
    }

    public final void addAnchorPreview(View view) {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        l.d(view, "view");
        this.anchorSurfaceView = view;
        IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
        String d = (a == null || (linkUserInfoCenter = a.getLinkUserInfoCenter()) == null) ? null : linkUserInfoCenter.d(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        if (this.callBack.getVideoState().get(d) != null) {
            HashMap<String, View> surfaceViewMap = this.callBack.getSurfaceViewMap();
            l.b(surfaceViewMap, "callBack.surfaceViewMap");
            ((Map) ZeusTransformUtils.preCheckCast(surfaceViewMap, Map.class, "com.byted.broadcast.lite")).put(d, view);
            EqualTalkRoomAdapter equalTalkRoomAdapter = this.mGuestAdapter;
            if (equalTalkRoomAdapter != null) {
                equalTalkRoomAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void setNeedCountDown() {
        this.needCountDown = true;
        this.infoCallback.onOnlineListChanged(this.mOnlineList);
    }
}
