package com.bytedance.android.live.liveinteract.videotalk.ui;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.c_.f;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.b.b;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.EmojiAnimationListener;
import com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.utils.MapUtils;
import com.bytedance.android.live.liveinteract.videotalk.utils.VideoTalkAudioMixer;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.bc;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkerUpdatePositionResult;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.common.utility.Lists;
import com.ss.avframework.livestreamv2.c_.j;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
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
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.u;

/* compiled from: VideoCameraRoomWindowManagerV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Á\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0002*\u0001/\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005BI\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\b\u0010b\u001a\u00020cH\u0002J\b\u0010d\u001a\u00020cH\u0002J\u0006\u0010e\u001a\u00020cJ\u0006\u0010f\u001a\u00020cJ\b\u0010g\u001a\u00020cH\u0016J\b\u0010h\u001a\u00020cH\u0016J\u0006\u0010i\u001a\u00020cJ\u0006\u0010j\u001a\u00020$J\n\u0010k\u001a\u0004\u0018\u00010\u0017H\u0016J\u000e\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020oJ\b\u0010p\u001a\u00020qH\u0016J\u000e\u0010r\u001a\u00020o2\u0006\u0010s\u001a\u00020mJ\u0012\u0010t\u001a\u00020$2\b\u0010u\u001a\u0004\u0018\u000103H\u0016J\u0012\u0010v\u001a\u00020\t2\b\u0010u\u001a\u0004\u0018\u000103H\u0016J\u0010\u0010w\u001a\u00020\t2\b\u0010x\u001a\u0004\u0018\u00010QJ\u0010\u0010y\u001a\u00020\t2\u0006\u0010z\u001a\u00020$H\u0016J\u0012\u0010{\u001a\u00020c2\b\u0010x\u001a\u0004\u0018\u00010QH\u0002J\u0010\u0010|\u001a\u00020c2\u0006\u0010}\u001a\u00020oH\u0016J\u0019\u0010~\u001a\u00020c2\u0006\u0010\u007f\u001a\u00020$2\u0007\u0010\u0080\u0001\u001a\u00020\tH\u0016J\u0013\u0010\u0081\u0001\u001a\u00020c2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0002J \u0010\u0084\u0001\u001a\u00020c2\t\u0010\u0085\u0001\u001a\u0004\u0018\u0001032\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0016J\u0013\u0010\u0088\u0001\u001a\u00020c2\b\u0010x\u001a\u0004\u0018\u00010QH\u0016J\u0013\u0010\u0089\u0001\u001a\u00020c2\b\u0010x\u001a\u0004\u0018\u00010QH\u0016J\u001a\u0010\u008a\u0001\u001a\u00020c2\u0006\u0010\u007f\u001a\u00020$2\u0007\u0010\u008b\u0001\u001a\u00020\tH\u0016J\u0014\u0010\u008c\u0001\u001a\u00020c2\t\u0010n\u001a\u0005\u0018\u00010\u008d\u0001H\u0016J\u001c\u0010\u008e\u0001\u001a\u00020c2\b\u0010u\u001a\u0004\u0018\u0001032\u0007\u0010\u008f\u0001\u001a\u00020\tH\u0016J\t\u0010\u0090\u0001\u001a\u00020cH\u0016J\u0014\u0010\u0091\u0001\u001a\u00020c2\t\u0010\u0092\u0001\u001a\u0004\u0018\u000103H\u0016J\u0015\u0010\u0093\u0001\u001a\u00020c2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0016J\t\u0010\u0095\u0001\u001a\u00020cH\u0016J\t\u0010\u0096\u0001\u001a\u00020cH\u0016J-\u0010\u0097\u0001\u001a\u00020c2\u0010\u0010\u0098\u0001\u001a\u000b\u0012\u0004\u0012\u000203\u0018\u00010\u0099\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016¢\u0006\u0003\u0010\u009c\u0001J\u0013\u0010\u009d\u0001\u001a\u00020c2\b\u0010u\u001a\u0004\u0018\u000103H\u0016J\u0013\u0010\u009e\u0001\u001a\u00020c2\b\u0010u\u001a\u0004\u0018\u000103H\u0016J\u0012\u0010\u009f\u0001\u001a\u00020c2\u0007\u0010 \u0001\u001a\u00020\"H\u0002J\t\u0010¡\u0001\u001a\u00020cH\u0016J\u001c\u0010¢\u0001\u001a\u00020c2\u0006\u0010\u007f\u001a\u00020$2\t\b\u0002\u0010£\u0001\u001a\u00020\tH\u0002J\t\u0010¤\u0001\u001a\u00020cH\u0016J\t\u0010¥\u0001\u001a\u00020cH\u0016J\u0014\u0010¦\u0001\u001a\u00020c2\t\u0010 \u0001\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010§\u0001\u001a\u00020c2\u0007\u0010¨\u0001\u001a\u00020\tH\u0002J\u0013\u0010©\u0001\u001a\u00020c2\b\u0010ª\u0001\u001a\u00030«\u0001H\u0002J\u0007\u0010¬\u0001\u001a\u00020cR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100R*\u00101\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020302j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000203`4X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010HX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010M\u001a\b\u0012\u0004\u0012\u00020O0NX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010P\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u000e\u0010V\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010XX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010[\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020$02j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020$`4X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020$02j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020$`4X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010]\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\t02j\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\t`4X\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010^\u001a&\u0012\u0006\u0012\u0004\u0018\u000103\u0012\u0006\u0012\u0004\u0018\u00010\t02j\u0012\u0012\u0006\u0012\u0004\u0018\u000103\u0012\u0006\u0012\u0004\u0018\u00010\t`4X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010_\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u0002030`X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020O0NX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u00ad\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/ui/VideoCameraRoomWindowManagerV2;", "Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$Callback;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mIsAnchor", "", "contentView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mContext", "Landroid/content/Context;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "lifecycleOwner", "callBack", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager$CallBack;", "liveStream", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;ZLandroid/support/constraint/ConstraintLayout;Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/arch/lifecycle/LifecycleOwner;Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager$CallBack;Lcom/bytedance/android/live/pushstream/ILiveStream;)V", "anchorSurfaceView", "Landroid/view/SurfaceView;", "getAnchorSurfaceView", "()Landroid/view/SurfaceView;", "setAnchorSurfaceView", "(Landroid/view/SurfaceView;)V", "audioMixer", "Lcom/bytedance/android/live/liveinteract/videotalk/utils/VideoTalkAudioMixer;", "getCallBack", "()Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager$CallBack;", "cityEffectList", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/CityEffect;", "cityEffectNum", "", "getContentView", "()Landroid/support/constraint/ConstraintLayout;", "cornorView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "dialog", "Landroidx/fragment/app/DialogFragment;", "emojiSoundManager", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/sound/EmojiSoundManager;", "hasStarted", "infoCallback", "com/bytedance/android/live/liveinteract/videotalk/ui/VideoCameraRoomWindowManagerV2$infoCallback$1", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/VideoCameraRoomWindowManagerV2$infoCallback$1;", "interactStateCache", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "isPositionUpdating", "layoutManager", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/config/VideoTalkLayoutManagerV2;", "getLifecycleOwner", "()Landroid/arch/lifecycle/LifecycleOwner;", "getLiveStream", "()Lcom/bytedance/android/live/pushstream/ILiveStream;", "mAnchorContainer", "Landroid/widget/FrameLayout;", "mBackgroundMaskView", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getMContext", "()Landroid/content/Context;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mDynamicEmojiView", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiView;", "mGuestAdapter", "Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2;", "getMIsAnchor", "()Z", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mObserver", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mOnlineList", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mRankRequestDisposable", "Lio/reactivex/disposables/Disposable;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRunning", "mRvGuestWindow", "Landroidx/recyclerview/widget/RecyclerView;", "mSeiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "mediaTypesSEI", "positionTypeSEI", "talkStateMap", "videoState", "zhufenIconsMap", "", "zhufenObserver", "addBackgroudView", "", "adjustWindowUI", "anchorPause", "anchorResume", "cityAnimationFinished", "end", "findAndStartInviteGuideEffect", "findGuideEffectPosition", "getAnchorView", "getDynamicEmojiCoreMsg", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicDynamicEmojiMessage;", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "getLinkMicDynamicEmojiMessage", "coreInfo", "getPosition", "interactId", "isCameraOpen", "isSelf", "userInfo", "isVersionSupported", "version", "logClickSeatHead", "onDynamicEmojiPlayEnd", "emojiMessage", "onEmptyStubClick", "position", "isGuideAnimating", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "onFirstRemoteVideoFrame", "linkId", "surfaceView", "Landroid/view/View;", "onGuestRankClick", "onGuestStubClick", "onGuestTalkStateChanged", "isTalking", "onMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onRemoteVideoMute", "mute", "onResume", "onSei", "sei", "onSeiUpdated", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onStart", "onStopSuccess", "onTalkStateUpdated", "ids", "", "talkStates", "", "([Ljava/lang/String;[Z)V", "onUserJoin", "onUserLeaved", "realStartCityAnimation", "cityEffect", "resetStateToNormal", "showMatchOrCancelDialog", "fromApplyReason", "start", "startInviteGuideEffect", "startOrEnqueueCityAnimation", "updateDynamicEmojiViewLayout", "isSupportSendGift", "updateLinkerPosition", "targetPosition", "", "updateWindowUI", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoCameraRoomWindowManagerV2 implements LifecycleOwner, a.a, VideoCameraRoomWindowAdapterV2.Callback, IWindowManager, g {
    private SurfaceView anchorSurfaceView;
    private VideoTalkAudioMixer audioMixer;
    private final IWindowManager.CallBack callBack;
    private final List<CityEffect> cityEffectList;
    private int cityEffectNum;
    private final ConstraintLayout contentView;
    private HSImageView cornorView;
    private DialogFragment dialog;
    private final EmojiSoundManager emojiSoundManager;
    private boolean hasStarted;
    private final VideoCameraRoomWindowManagerV2$infoCallback$1 infoCallback;
    private HashMap<String, String> interactStateCache;
    private boolean isPositionUpdating;
    private b layoutManager;
    private final LifecycleOwner lifecycleOwner;
    private final com.bytedance.android.live.pushstream.b liveStream;
    private FrameLayout mAnchorContainer;
    private HSImageView mBackgroundMaskView;
    private CompositeDisposable mCompositeDisposable;
    private final Context mContext;
    private final com.bytedance.ies.sdk.widgets.a mDataCenter;
    private DynamicEmojiView mDynamicEmojiView;
    private VideoCameraRoomWindowAdapterV2 mGuestAdapter;
    private final boolean mIsAnchor;
    private d mMessageManager;
    private final Observer<com.bytedance.ies.sdk.widgets.d> mObserver;
    private List<com.bytedance.android.live.liveinteract.plantform.model.d> mOnlineList;
    private Disposable mRankRequestDisposable;
    private final Room mRoom;
    private boolean mRunning;
    private RecyclerView mRvGuestWindow;
    private f mSeiHelper;
    private final HashMap<String, Integer> mediaTypesSEI;
    private final HashMap<String, Integer> positionTypeSEI;
    private HashMap<String, Boolean> talkStateMap;
    private final HashMap<String, Boolean> videoState;
    private final Map<String, String> zhufenIconsMap;
    private Observer<com.bytedance.ies.sdk.widgets.d> zhufenObserver;

    public boolean isVersionSupported(int version) {
        return version == 8 || version == 5;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onStart() {
    }

    public VideoCameraRoomWindowManagerV2(Room room, boolean z, ConstraintLayout constraintLayout, Context context, com.bytedance.ies.sdk.widgets.a aVar, LifecycleOwner lifecycleOwner, IWindowManager.CallBack callBack, com.bytedance.android.live.pushstream.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        IWindowManager.CallBack callBack2 = (IWindowManager.CallBack) ZeusTransformUtils.wrapperContextForParams(callBack, IWindowManager.CallBack.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.pushstream.b bVar2 = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
        l.d(room, "mRoom");
        l.d(constraintLayout, "contentView");
        l.d(context2, "mContext");
        l.d(aVar, "mDataCenter");
        l.d(lifecycleOwner2, "lifecycleOwner");
        l.d(callBack2, "callBack");
        this.mRoom = room;
        this.mIsAnchor = z;
        this.contentView = constraintLayout;
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.mContext = wrapperContext;
        this.mDataCenter = aVar;
        this.lifecycleOwner = lifecycleOwner2;
        this.callBack = callBack2;
        this.liveStream = bVar2;
        this.mSeiHelper = new f((a.a) ZeusTransformUtils.preCheckCast(this, a.a.class, "com.byted.broadcast.lite"));
        this.mCompositeDisposable = new CompositeDisposable();
        this.emojiSoundManager = new EmojiSoundManager(wrapperContext, z, bVar2);
        this.videoState = new HashMap<>();
        this.mediaTypesSEI = new HashMap<>();
        this.positionTypeSEI = new HashMap<>();
        this.cityEffectList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.interactStateCache = new HashMap<>();
        Observer<com.bytedance.ies.sdk.widgets.d> observer = (Observer) ZeusTransformUtils.preCheckCast(new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$mObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
                boolean z2;
                VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2;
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
                    VideoCameraRoomWindowManagerV2.this.updateDynamicEmojiViewLayout(z2);
                    videoCameraRoomWindowAdapterV2 = VideoCameraRoomWindowManagerV2.this.mGuestAdapter;
                    if (videoCameraRoomWindowAdapterV2 != null) {
                        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = videoCameraRoomWindowAdapterV2.getGuestList().iterator();
                        while (it.hasNext()) {
                            ((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).B = z2;
                        }
                        videoCameraRoomWindowAdapterV2.notifyDataSetChanged();
                    }
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
        this.mObserver = observer;
        this.infoCallback = new VideoCameraRoomWindowManagerV2$infoCallback$1(this);
        this.zhufenIconsMap = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.zhufenObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$zhufenObserver$1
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

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final IWindowManager.CallBack getCallBack() {
        return this.callBack;
    }

    public /* synthetic */ VideoCameraRoomWindowManagerV2(Room room, boolean z, ConstraintLayout constraintLayout, Context context, com.bytedance.ies.sdk.widgets.a aVar, LifecycleOwner lifecycleOwner, IWindowManager.CallBack callBack, com.bytedance.android.live.pushstream.b bVar, int i, kotlin.jvm.internal.g gVar) {
        this(room, z, constraintLayout, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar, (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"), (IWindowManager.CallBack) ZeusTransformUtils.wrapperContextForParams(callBack, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), (i & 128) != 0 ? (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite") : (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite"));
    }

    public final com.bytedance.android.live.pushstream.b getLiveStream() {
        return this.liveStream;
    }

    public final SurfaceView getAnchorSurfaceView() {
        return this.anchorSurfaceView;
    }

    public final void setAnchorSurfaceView(SurfaceView surfaceView) {
        this.anchorSurfaceView = surfaceView;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void start() {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter2;
        this.mRunning = true;
        this.mRvGuestWindow = (RecyclerView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.rv_video_talkroom_guest_window, "id", "rv_video_talkroom_guest_window")), RecyclerView.class, "com.byted.broadcast.lite");
        this.mAnchorContainer = (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_container, "id", "anchor_container")), FrameLayout.class, "com.byted.broadcast.lite");
        this.mDynamicEmojiView = (DynamicEmojiView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.dynamic_emoji_view, "id", "dynamic_emoji_view")), DynamicEmojiView.class, "com.byted.broadcast.lite");
        this.cornorView = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_identity, "id", "iv_identity")), HSImageView.class, "com.byted.broadcast.lite");
        updateWindowUI();
        if (this.mIsAnchor) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            if (a != null && (linkUserInfoCenter2 = a.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter2.a((h.b<com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(this.infoCallback, h.b.class, "com.byted.broadcast.lite"));
            }
        } else {
            IVideoTalkGuestService a2 = IVideoTalkGuestService.b.a();
            if (a2 != null && (linkUserInfoCenter = a2.getLinkUserInfoCenter()) != null) {
                linkUserInfoCenter.a((h.b<com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(this.infoCallback, h.b.class, "com.byted.broadcast.lite"));
            }
        }
        DynamicEmojiView dynamicEmojiView = this.mDynamicEmojiView;
        if (dynamicEmojiView != null) {
            dynamicEmojiView.setOnEmojiAnimationListener((EmojiAnimationListener) ZeusTransformUtils.preCheckCast(new EmojiAnimationListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$start$1
                @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.widget.EmojiAnimationListener
                public void onEnd(DynamicEmojiCoreInfo coreInfo) {
                    if (coreInfo == null || !coreInfo.getDynamicEmoji().isRandomEmoji) {
                        return;
                    }
                    VideoCameraRoomWindowManagerV2.this.getMDataCenter().a("cmd_show_dynamic_emoji_in_comment", VideoCameraRoomWindowManagerV2.this.getLinkMicDynamicEmojiMessage(coreInfo));
                }
            }, EmojiAnimationListener.class, "com.byted.broadcast.lite"));
        }
        d dVar = (d) ZeusTransformUtils.preCheckCast(this.mDataCenter.b("data_message_manager", (Object) null), d.class, "com.byted.broadcast.lite");
        this.mMessageManager = dVar;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        this.mCompositeDisposable.add(com.bytedance.android.livesdk.ak.a.a().a(y.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<y>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$start$2
            public /* synthetic */ void accept(Object obj) {
                accept((y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite"));
            }

            public final void accept(y yVar) {
                VideoCameraRoomWindowManagerV2 videoCameraRoomWindowManagerV2 = VideoCameraRoomWindowManagerV2.this;
                l.b(yVar, "t");
                videoCameraRoomWindowManagerV2.onEvent(yVar);
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
        com.bytedance.android.live.pushstream.b bVar = this.liveStream;
        if (bVar == null || bVar.getF() == null) {
            return;
        }
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.VIDEO_TALK_AUDIO_STREAM_ENABLE;
        l.b(settingKey, "LiveConfigSettingKeys.VI…_TALK_AUDIO_STREAM_ENABLE");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.VI…AUDIO_STREAM_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.mIsAnchor) {
            j f = this.liveStream.getF();
            l.b(f, "liveStream.liveCore");
            this.audioMixer = new VideoTalkAudioMixer(f, 10);
        }
    }

    public final void updateWindowUI() {
        this.contentView.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$updateWindowUI$1
            @Override // java.lang.Runnable
            public final void run() {
                VideoCameraRoomWindowManagerV2$infoCallback$1 videoCameraRoomWindowManagerV2$infoCallback$1;
                VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2;
                VideoCameraRoomWindowManagerV2.this.adjustWindowUI();
                videoCameraRoomWindowManagerV2$infoCallback$1 = VideoCameraRoomWindowManagerV2.this.infoCallback;
                videoCameraRoomWindowManagerV2$infoCallback$1.onOnlineListChanged((List) ZeusTransformUtils.preCheckCast(VideoCameraRoomWindowManagerV2.this.getCallBack().getOnlineList(), List.class, "com.byted.broadcast.lite"));
                videoCameraRoomWindowAdapterV2 = VideoCameraRoomWindowManagerV2.this.mGuestAdapter;
                if (videoCameraRoomWindowAdapterV2 != null) {
                    videoCameraRoomWindowAdapterV2.notifyDataSetChanged();
                }
                VideoCameraRoomWindowManagerV2.this.hasStarted = true;
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDynamicEmojiViewLayout(boolean isSupportSendGift) {
        DynamicEmojiView dynamicEmojiView = this.mDynamicEmojiView;
        if (dynamicEmojiView != null) {
            ViewGroup.LayoutParams layoutParams = dynamicEmojiView.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams2.topMargin = an.a(isSupportSendGift ? 30.0f : 0.0f);
            dynamicEmojiView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustWindowUI() {
        View findViewById;
        int height = this.contentView.getHeight();
        StreamUrlExtra streamUrlExtraSafely = this.mRoom.getStreamUrlExtraSafely();
        l.b(streamUrlExtraSafely, "mRoom.streamUrlExtraSafely");
        int width = streamUrlExtraSafely.getWidth();
        StreamUrlExtra streamUrlExtraSafely2 = this.mRoom.getStreamUrlExtraSafely();
        l.b(streamUrlExtraSafely2, "mRoom.streamUrlExtraSafely");
        b bVar = new b(height, width, streamUrlExtraSafely2.getHeight(), this.mIsAnchor);
        this.layoutManager = bVar;
        if (bVar != null) {
            int a = bVar.a();
            bVar.b();
            RecyclerView recyclerView = this.mRvGuestWindow;
            ViewGroup.LayoutParams layoutParams = recyclerView != null ? recyclerView.getLayoutParams() : null;
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams2.height = bVar.c();
            layoutParams2.width = a;
            layoutParams2.rightMargin = bVar.f();
            layoutParams2.bottomMargin = bVar.g();
            RecyclerView recyclerView2 = this.mRvGuestWindow;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            final int i = 1;
            this.mDataCenter.a("cmd_interact_player_view_change", new com.bytedance.android.live.liveinteract.api.b.b.a(true, layoutParams2.width + layoutParams2.rightMargin + ay.b(8)));
            List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(6), List.class, "com.byted.broadcast.lite");
            final boolean z = false;
            for (int i2 = 0; i2 <= 5; i2++) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = new com.bytedance.android.live.liveinteract.plantform.model.d();
                dVar.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
                list.add(dVar);
            }
            VideoCameraRoomWindowAdapterV2.Callback callback = (VideoCameraRoomWindowAdapterV2.Callback) ZeusTransformUtils.preCheckCast(this, VideoCameraRoomWindowAdapterV2.Callback.class, "com.byted.broadcast.lite");
            HashMap<String, View> surfaceViewMap = this.callBack.getSurfaceViewMap();
            l.b(surfaceViewMap, "callBack.surfaceViewMap");
            VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = new VideoCameraRoomWindowAdapterV2(list, callback, (Map) ZeusTransformUtils.preCheckCast(surfaceViewMap, Map.class, "com.byted.broadcast.lite"), this.mIsAnchor, bVar);
            this.mGuestAdapter = videoCameraRoomWindowAdapterV2;
            RecyclerView recyclerView3 = this.mRvGuestWindow;
            if (recyclerView3 != null) {
                recyclerView3.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(videoCameraRoomWindowAdapterV2, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
            }
            RecyclerView recyclerView4 = this.mRvGuestWindow;
            if (recyclerView4 != null) {
                recyclerView4.setItemAnimator((RecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, RecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
            }
            RecyclerView recyclerView5 = this.mRvGuestWindow;
            if (recyclerView5 != null) {
                final Context context = this.mContext;
                recyclerView5.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager(context, i, z, this) { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$adjustWindowUI$$inlined$let$lambda$1
                    final /* synthetic */ VideoCameraRoomWindowManagerV2 this$0;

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
                            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                            android.content.Context r3 = (android.content.Context) r3
                            r2.this$0 = r6
                            r2.<init>(r3, r4, r5)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$adjustWindowUI$$inlined$let$lambda$1.<init>(android.content.Context, int, boolean, com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2):void");
                    }
                }, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
            }
            bc bcVar = new bc(0);
            bcVar.f = bVar.e();
            bcVar.g = bVar.d();
            if (this.mIsAnchor) {
                bcVar.h = bVar.a() + bVar.f();
            } else {
                bcVar.h = bVar.f();
            }
            bcVar.i = bVar.g();
            bcVar.d = (int) (an.e(layoutParams2.rightMargin + layoutParams2.width) + 4);
            bcVar.e = (int) (an.e(layoutParams2.height + layoutParams2.bottomMargin) - 8);
            this.mDataCenter.a("cmd_video_talkroom_state_change", bcVar);
            ConstraintLayout constraintLayout = this.contentView;
            if (constraintLayout != null && (findViewById = ((View) ZeusTransformUtils.preCheckCast(constraintLayout, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.talk_room_top_bg, "id", "talk_room_top_bg"))) != null) {
                findViewById.setVisibility(0);
            }
            HashMap<String, View> surfaceViewMap2 = this.callBack.getSurfaceViewMap();
            com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
            l.b(h, "LinkInRoomDataHolder.inst()");
            View view = surfaceViewMap2.get(h.i());
            SurfaceView surfaceView = (SurfaceView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(view, SurfaceView.class) ? view : null, SurfaceView.class, "com.byted.broadcast.lite");
            if (surfaceView != null) {
                com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
                l.b(h2, "LinkInRoomDataHolder.inst()");
                onFirstRemoteVideoFrame(h2.i(), (View) ZeusTransformUtils.preCheckCast(surfaceView, View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void end() {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        Dialog dialog;
        DialogFragment dialogFragment;
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter2;
        this.mDataCenter.a("cmd_video_talkroom_state_change", new bc(1));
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
        VideoTalkAudioMixer videoTalkAudioMixer = this.audioMixer;
        if (videoTalkAudioMixer != null) {
            videoTalkAudioMixer.releaseAll();
        }
        this.audioMixer = (VideoTalkAudioMixer) ZeusTransformUtils.preCheckCast((Object) null, VideoTalkAudioMixer.class, "com.byted.broadcast.lite");
    }

    public final DynamicEmojiCoreInfo getDynamicEmojiCoreMsg(by byVar) {
        l.d(byVar, "message");
        User user = byVar.a;
        l.b(user, "message.fromUser");
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = byVar.c;
        l.b(talkRoomDynamicEmoji, "message.dynamicEmoji");
        ImageModel imageModel = byVar.d;
        l.b(imageModel, "message.randomEmojiImage");
        CommonMessageData commonMessageData = byVar.baseMessage;
        l.b(commonMessageData, "message.baseMessage");
        return new DynamicEmojiCoreInfo(user, talkRoomDynamicEmoji, imageModel, commonMessageData);
    }

    public final by getLinkMicDynamicEmojiMessage(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
        l.d(dynamicEmojiCoreInfo, "coreInfo");
        by byVar = new by();
        byVar.a = dynamicEmojiCoreInfo.getFromUser();
        byVar.c = dynamicEmojiCoreInfo.getDynamicEmoji();
        byVar.d = dynamicEmojiCoreInfo.getRandomEmojiImage();
        byVar.baseMessage = dynamicEmojiCoreInfo.getBaseMessage();
        return byVar;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onSei(String sei) {
        if (this.mRunning) {
            this.mSeiHelper.a(sei);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public SurfaceView getAnchorView() {
        return this.anchorSurfaceView;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback
    public void onEmptyStubClick(int position, boolean isGuideAnimating) {
        if (this.mIsAnchor) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            if (a != null) {
                IVideoTalkAnchorService.b.a(a, 0, "seat", 0, 4, null);
                return;
            }
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a2, "LinkPlayerState.inst()");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            IVideoTalkGuestService a3 = IVideoTalkGuestService.b.a();
            if (a3 != null) {
                a3.apply(1 + position, com.bytedance.android.live.liveinteract.plantform.c.a.b, "video_empty_stub_click");
                return;
            }
            return;
        }
        if (num != null && num.intValue() == 1) {
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a(this.mRoom)) {
                return;
            }
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a()) {
                showMatchOrCancelDialog$default(this, position, false, 2, null);
                return;
            } else {
                new com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.d(this.mContext, this.mDataCenter, 1 + position, false).show();
                return;
            }
        }
        if (num != null && num.intValue() == 2) {
            if (isGuideAnimating) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.g.b.a();
            } else if (com.bytedance.android.live.liveinteract.chatroom.chatroom.g.b.a(this.mIsAnchor)) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.g.b.a(this.mContext, true, this.mRoom, position, this.mCompositeDisposable, true, false, isGuideAnimating, (Boolean) null, (Boolean) null, (Function1) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManagerV2$onEmptyStubClick$1(this), Function1.class, "com.byted.broadcast.lite"), 768, (Object) null);
            } else {
                updateLinkerPosition(position + 1);
            }
        }
    }

    static /* synthetic */ void showMatchOrCancelDialog$default(VideoCameraRoomWindowManagerV2 videoCameraRoomWindowManagerV2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        videoCameraRoomWindowManagerV2.showMatchOrCancelDialog(i, z);
    }

    private final void showMatchOrCancelDialog(int position, boolean fromApplyReason) {
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(ChatMatchWidget.a, ChatMatchViewModel.class), ChatMatchViewModel.class, "com.byted.broadcast.lite");
        if (chatMatchViewModel != null) {
            chatMatchViewModel.c(fromApplyReason);
        } else {
            new com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.d(this.mContext, this.mDataCenter, position + 1, false).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLinkerPosition(long targetPosition) {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        if (this.isPositionUpdating) {
            return;
        }
        this.isPositionUpdating = true;
        System.currentTimeMillis();
        this.mCompositeDisposable.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateLinkerPosition(this.mRoom.getId(), this.mRoom.getId(), targetPosition, 8).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<LinkerUpdatePositionResult>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$updateLinkerPosition$1
            public /* synthetic */ void accept(Object obj) {
                accept((com.bytedance.android.live.network.response.d<LinkerUpdatePositionResult>) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            /* JADX WARN: Code restructure failed: missing block: B:3:0x0014, code lost:
            
                r0 = r5.this$0.infoCallback;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.LinkerUpdatePositionResult> r6) {
                /*
                    r5 = this;
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    r1 = 0
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.access$setPositionUpdating$p(r0, r1)
                    T r6 = r6.data
                    java.lang.Class<com.bytedance.android.livesdk.chatroom.model.interact.h> r0 = com.bytedance.android.livesdk.chatroom.model.interact.LinkerUpdatePositionResult.class
                    java.lang.String r2 = "com.byted.broadcast.lite"
                    java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r2)
                    com.bytedance.android.livesdk.chatroom.model.interact.h r6 = (com.bytedance.android.livesdk.chatroom.model.interact.LinkerUpdatePositionResult) r6
                    if (r6 == 0) goto L31
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$infoCallback$1 r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.access$getInfoCallback$p(r0)
                    if (r0 == 0) goto L31
                    java.util.List r6 = r6.a()
                    r3 = 1
                    r4 = 0
                    java.util.ArrayList r6 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(r6, r1, r3, r4)
                    java.lang.Class<java.util.List> r1 = java.util.List.class
                    java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r1, r2)
                    java.util.List r6 = (java.util.List) r6
                    r0.onOnlineAndWaitingListChanged(r6)
                L31:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$updateLinkerPosition$1.accept(com.bytedance.android.live.network.response.d):void");
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$updateLinkerPosition$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                VideoCameraRoomWindowManagerV2.this.isPositionUpdating = false;
                o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCameraRoomWindowManagerV2.this.getMContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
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
            User user = ((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite")).a;
            l.b(user, "message.fromUser");
            if (l.a(user.getId(), this.mRoom.getOwnerUserId())) {
                DynamicEmojiView dynamicEmojiView = this.mDynamicEmojiView;
                if (dynamicEmojiView != null) {
                    dynamicEmojiView.consumeDynamicEmojiMessage(getDynamicEmojiCoreMsg((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite")));
                    return;
                }
                return;
            }
            VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
            if (videoCameraRoomWindowAdapterV2 != null) {
                User user2 = ((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite")).a;
                l.b(user2, "message.fromUser");
                String id = user2.getId();
                l.b(id, "message.fromUser.id");
                i = videoCameraRoomWindowAdapterV2.findLinkMicUserPosition(id, "");
            } else {
                i = -1;
            }
            if (i < 0) {
                return;
            }
            RecyclerView recyclerView = this.mRvGuestWindow;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
            if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class)) {
                ((VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).onReceiveDynamicEmojiMessage((by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite"));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback
    public void onGuestTalkStateChanged(int position, boolean isTalking) {
        RecyclerView recyclerView = this.mRvGuestWindow;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(position) : null;
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class)) {
            ((VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).onTalkStateChanged(isTalking);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback
    public void onGuestStubClick(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        logClickSeatHead(dVar);
        if (isSelf(dVar)) {
            IService a = e.a(IInteractService.class);
            l.b(a, "ServiceManager.getServic…eractService::class.java)");
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).isEnableTalkRoomEmoji()) {
                this.mDataCenter.a("data_self_is_silenced", Boolean.valueOf(dVar == null || dVar.d != 0));
                DynamicEmojiDialog.INSTANCE.newInstance(this.mContext, this.mDataCenter, true, "seat").show();
                return;
            }
        }
        if (this.mIsAnchor) {
            new VideoTalkRoomManageDialog(this.mContext, dVar, true, "").setParams("seat").show();
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h() && !isSelf(dVar)) {
            new VideoTalkRoomManageDialog(this.mContext, dVar, false, "").setParams("seat").show();
        } else if (isSelf(dVar)) {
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

    @Override // com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback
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
        this.mRankRequestDisposable = linkApi.getLinkerRankList(id, secUid, a.getSecUid(), 8).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$onGuestRankClick$1
            public /* synthetic */ void accept(Object obj) {
                accept((com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
            
                r0 = r7.this$0.dialog;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e> r8) {
                /*
                    r7 = this;
                    if (r8 == 0) goto Lc1
                    T r0 = r8.data
                    java.lang.Class<com.bytedance.android.livesdk.rank.model.e> r1 = com.bytedance.android.livesdk.rank.model.e.class
                    java.lang.String r2 = "com.byted.broadcast.lite"
                    java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                    com.bytedance.android.livesdk.rank.model.e r0 = (com.bytedance.android.livesdk.rank.model.e) r0
                    if (r0 == 0) goto Lc1
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    androidx.fragment.app.DialogFragment r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.access$getDialog$p(r0)
                    if (r0 == 0) goto L1d
                    android.app.Dialog r0 = r0.getDialog()
                    goto L1e
                L1d:
                    r0 = 0
                L1e:
                    if (r0 == 0) goto L34
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    androidx.fragment.app.DialogFragment r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.access$getDialog$p(r0)
                    if (r0 == 0) goto Lc1
                    android.app.Dialog r0 = r0.getDialog()
                    if (r0 == 0) goto Lc1
                    boolean r0 = r0.isShowing()
                    if (r0 != 0) goto Lc1
                L34:
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    java.lang.Class<com.bytedance.android.livesdk.rank.IRankService> r1 = com.bytedance.android.livesdk.rank.IRankService.class
                    com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.m.e.a(r1)
                    java.lang.Class<com.bytedance.android.livesdk.rank.IRankService> r3 = com.bytedance.android.livesdk.rank.IRankService.class
                    java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
                    com.bytedance.android.livesdk.rank.IRankService r1 = (com.bytedance.android.livesdk.rank.IRankService) r1
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r3 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    android.content.Context r3 = r3.getMContext()
                    android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r2)
                    java.lang.Class<android.content.Context> r4 = android.content.Context.class
                    java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
                    android.content.Context r3 = (android.content.Context) r3
                    java.lang.String r4 = "null cannot be cast to non-null type android.support.v4.app.FragmentActivity"
                    if (r3 == 0) goto Lbb
                    java.lang.Class<androidx.fragment.app.FragmentActivity> r5 = androidx.fragment.app.FragmentActivity.class
                    java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r2)
                    androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
                    java.lang.Class<android.app.Activity> r5 = android.app.Activity.class
                    java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r2)
                    android.app.Activity r3 = (android.app.Activity) r3
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r5 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    com.bytedance.ies.sdk.widgets.a r5 = r5.getMDataCenter()
                    T r8 = r8.data
                    java.lang.Class<com.bytedance.android.livesdk.rank.model.e> r6 = com.bytedance.android.livesdk.rank.model.e.class
                    java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r6, r2)
                    com.bytedance.android.livesdk.rank.model.e r8 = (com.bytedance.android.livesdk.rank.model.e) r8
                    com.bytedance.android.live.liveinteract.plantform.model.d r6 = r2
                    com.bytedance.android.live.base.model.user.User r6 = r6.a()
                    androidx.fragment.app.DialogFragment r8 = r1.getLinkerRankDialog(r3, r5, r8, r6)
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.access$setDialog$p(r0, r8)
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r8 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    androidx.fragment.app.DialogFragment r8 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.access$getDialog$p(r8)
                    if (r8 == 0) goto Lc1
                    com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2 r0 = com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2.this
                    android.content.Context r0 = r0.getMContext()
                    android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r2)
                    java.lang.Class<android.content.Context> r1 = android.content.Context.class
                    java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                    android.content.Context r0 = (android.content.Context) r0
                    if (r0 == 0) goto Lb5
                    java.lang.Class<androidx.fragment.app.FragmentActivity> r1 = androidx.fragment.app.FragmentActivity.class
                    java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                    androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
                    androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
                    java.lang.String r1 = "LinerRankDialog"
                    r8.show(r0, r1)
                    goto Lc1
                Lb5:
                    kotlin.u r8 = new kotlin.u
                    r8.<init>(r4)
                    throw r8
                Lbb:
                    kotlin.u r8 = new kotlin.u
                    r8.<init>(r4)
                    throw r8
                Lc1:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$onGuestRankClick$1.accept(com.bytedance.android.live.network.response.d):void");
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$onGuestRankClick$2
            public final void accept(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback
    public void onDynamicEmojiPlayEnd(by byVar) {
        l.d(byVar, "emojiMessage");
        this.mDataCenter.a("cmd_show_dynamic_emoji_in_comment", byVar);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback
    public void startOrEnqueueCityAnimation(CityEffect cityEffect) {
        if (cityEffect == null) {
            return;
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a, "LinkPlayerState.inst()");
        if (a.f()) {
            this.cityEffectList.add(cityEffect);
        } else {
            realStartCityAnimation(cityEffect);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.Callback
    public void cityAnimationFinished() {
        int i = this.cityEffectNum - 1;
        this.cityEffectNum = i;
        if (i == 0) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(false);
            if (this.cityEffectList.size() > 0) {
                realStartCityAnimation((CityEffect) ZeusTransformUtils.preCheckCast(this.cityEffectList.remove(0), CityEffect.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void realStartCityAnimation(CityEffect cityEffect) {
        Integer num;
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(true);
        this.cityEffectNum = 0;
        List list = cityEffect.showEffectUserIdList;
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
                if (videoCameraRoomWindowAdapterV2 != null) {
                    l.b(str, "it");
                    num = Integer.valueOf(videoCameraRoomWindowAdapterV2.findLinkMicUserPosition(str));
                } else {
                    num = null;
                }
                if (num == null) {
                    l.a();
                }
                if (num.intValue() >= 0) {
                    RecyclerView recyclerView = this.mRvGuestWindow;
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(num.intValue()) : null;
                    if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class)) {
                        ((VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).startCityAnimation(cityEffect);
                        this.cityEffectNum++;
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onResume() {
        updateWindowUI();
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
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
        if (videoCameraRoomWindowAdapterV2 != null) {
            videoCameraRoomWindowAdapterV2.updateTalkState(this.talkStateMap);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onSeiUpdated(SeiAppData sei) {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        String str;
        User a;
        if (sei == null || Lists.isEmpty(sei.getGrids())) {
            return;
        }
        this.mediaTypesSEI.clear();
        this.positionTypeSEI.clear();
        HashMap hashMap = new HashMap();
        int size = sei.getGrids().size();
        String[] strArr = new String[size];
        boolean z = false;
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
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.mediaTypesSEI, Map.class, "com.byted.broadcast.lite");
            String interactId = seiRegion.getInteractId();
            l.b(interactId, "region.interactId");
            map.put(interactId, Integer.valueOf(seiRegion.getType() == 0 ? 2 : seiRegion.getType()));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(this.positionTypeSEI, Map.class, "com.byted.broadcast.lite");
            String interactId2 = seiRegion.getInteractId();
            l.b(interactId2, "region.interactId");
            map2.put(interactId2, Integer.valueOf(seiRegion.position));
            IVideoTalkGuestService a2 = IVideoTalkGuestService.b.a();
            if (a2 != null && (linkUserInfoCenter = a2.getLinkUserInfoCenter()) != null) {
                Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String interactId3 = seiRegion.getInteractId();
                l.b(interactId3, "region.interactId");
                StringBuilder sb = new StringBuilder();
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(linkUserInfoCenter.b("", seiRegion.getInteractId()), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                if (dVar == null || (a = dVar.a()) == null || (str = a.getIdStr()) == null) {
                    str = "";
                }
                sb.append(str);
                sb.append(seiRegion.getType());
                sb.append(seiRegion.position);
                map3.put(interactId3, sb.toString());
            }
        }
        onTalkStateUpdated(strArr, zArr);
        if (!MapUtils.isSameMap((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(this.interactStateCache, Map.class, "com.byted.broadcast.lite"))) {
            this.interactStateCache.clear();
            this.interactStateCache.putAll((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            z = true;
        }
        if (z && this.hasStarted) {
            this.infoCallback.onOnlineListChanged(this.mOnlineList);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onFirstRemoteVideoFrame(String linkId, View surfaceView) {
        FrameLayout.LayoutParams layoutParams;
        this.callBack.getSurfaceViewMap().put(linkId, surfaceView);
        if (!this.callBack.getVideoState().containsKey(linkId)) {
            HashMap<String, Boolean> videoState = this.callBack.getVideoState();
            l.b(videoState, "callBack.videoState");
            ((Map) ZeusTransformUtils.preCheckCast(videoState, Map.class, "com.byted.broadcast.lite")).put(linkId, false);
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(linkId, CharSequence.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        if (TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(h.p(), CharSequence.class, "com.byted.broadcast.lite"))) {
            if (ZeusTransformUtils.instanceOf(surfaceView, SurfaceView.class)) {
                ((SurfaceView) ZeusTransformUtils.preCheckCast(surfaceView, SurfaceView.class, "com.byted.broadcast.lite")).setZOrderMediaOverlay(false);
                this.anchorSurfaceView = (SurfaceView) ZeusTransformUtils.preCheckCast(surfaceView, SurfaceView.class, "com.byted.broadcast.lite");
            }
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            Object tag = surfaceView != null ? surfaceView.getTag() : null;
            if (!ZeusTransformUtils.instanceOf(tag, n.class)) {
                tag = null;
            }
            n nVar = (n) ZeusTransformUtils.preCheckCast(tag, n.class, "com.byted.broadcast.lite");
            if (nVar != null && this.mAnchorContainer != null && ((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() > 0 && ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue() > 0) {
                b bVar = this.layoutManager;
                int c = bVar != null ? bVar.c() : an.a() - ay.b(160);
                if (((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() == ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue()) {
                    layoutParams = new FrameLayout.LayoutParams((c * 9) / 16, c);
                } else {
                    layoutParams = new FrameLayout.LayoutParams((((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() * c) / ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue(), c);
                }
                layoutParams2 = layoutParams;
            }
            layoutParams2.gravity = 8388613;
            if (surfaceView != null) {
                surfaceView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            FrameLayout frameLayout = this.mAnchorContainer;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            r4 = surfaceView != null ? surfaceView.getParent() : null;
            if (ZeusTransformUtils.instanceOf(r4, ViewGroup.class)) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(r4, ViewGroup.class, "com.byted.broadcast.lite")).removeView(surfaceView);
            }
            FrameLayout frameLayout2 = this.mAnchorContainer;
            if (frameLayout2 != null) {
                frameLayout2.addView(surfaceView);
            }
            FrameLayout frameLayout3 = this.mAnchorContainer;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(0);
            }
            addBackgroudView();
            return;
        }
        if (ZeusTransformUtils.instanceOf(surfaceView, SurfaceView.class)) {
            ((SurfaceView) ZeusTransformUtils.preCheckCast(surfaceView, SurfaceView.class, "com.byted.broadcast.lite")).setZOrderMediaOverlay(true);
        }
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
        Integer valueOf = videoCameraRoomWindowAdapterV2 != null ? Integer.valueOf(videoCameraRoomWindowAdapterV2.findLinkMicUserPosition("", linkId)) : null;
        RecyclerView recyclerView = this.mRvGuestWindow;
        if (recyclerView != null) {
            r4 = recyclerView.findViewHolderForAdapterPosition(valueOf != null ? valueOf.intValue() : -1);
        }
        if (ZeusTransformUtils.instanceOf(r4, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class)) {
            ((VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(r4, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).onMediaTypeChanged(1);
        } else {
            this.infoCallback.onOnlineListChanged(this.mOnlineList);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void startInviteGuideEffect() {
        if (this.mIsAnchor || !com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g()) {
            l.b(LiveConfigSettingKeys.LIVE_INVITE_GUIDE_ANIM_REPEAT_COUNT, "LiveConfigSettingKeys.LI…E_GUIDE_ANIM_REPEAT_COUNT");
            ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(((Number) ZeusTransformUtils.preCheckCast(r0.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.lifecycleOwner), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$startInviteGuideEffect$1
                public /* synthetic */ void accept(Object obj) {
                    accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void accept(Long l) {
                    VideoCameraRoomWindowManagerV2.this.findAndStartInviteGuideEffect();
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public final void findAndStartInviteGuideEffect() {
        int findGuideEffectPosition = findGuideEffectPosition();
        if (findGuideEffectPosition < 0) {
            return;
        }
        RecyclerView recyclerView = this.mRvGuestWindow;
        final RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(findGuideEffectPosition) : null;
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.EmptyStubViewHolder.class)) {
            ((VideoCameraRoomWindowAdapterV2.EmptyStubViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.EmptyStubViewHolder.class, "com.byted.broadcast.lite")).startInviteGuideEffect();
            SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_INVITE_GUIDE_ANIM_REPEAT_COUNT;
            l.b(settingKey, "LiveConfigSettingKeys.LI…E_GUIDE_ANIM_REPEAT_COUNT");
            ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).longValue() * 1240, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.lifecycleOwner), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2$findAndStartInviteGuideEffect$1
                public /* synthetic */ void accept(Object obj) {
                    accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void accept(Long l) {
                    ((VideoCameraRoomWindowAdapterV2.EmptyStubViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.EmptyStubViewHolder.class, "com.byted.broadcast.lite")).stopInviteGuideEffect();
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public final int findGuideEffectPosition() {
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
        int i = 0;
        int itemCount = videoCameraRoomWindowAdapterV2 != null ? videoCameraRoomWindowAdapterV2.getItemCount() : 0;
        if (itemCount <= 0 || itemCount < 0) {
            return -1;
        }
        while (true) {
            RecyclerView recyclerView = this.mRvGuestWindow;
            if (ZeusTransformUtils.instanceOf(recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null, VideoCameraRoomWindowAdapterV2.EmptyStubViewHolder.class)) {
                return i;
            }
            if (i == itemCount) {
                return -1;
            }
            i++;
        }
    }

    private final void addBackgroudView() {
        HSImageView hSImageView = new HSImageView(this.mContext);
        this.mBackgroundMaskView = hSImageView;
        if (hSImageView != null) {
            hSImageView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            FrameLayout frameLayout = this.mAnchorContainer;
            if (frameLayout != null) {
                frameLayout.addView((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
            }
            hSImageView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEvent(y yVar) {
        int b = yVar.b();
        if (b == 30) {
            anchorPause();
        } else {
            if (b != 31) {
                return;
            }
            anchorResume();
        }
    }

    public final void anchorPause() {
        User owner;
        ImageModel avatarThumb;
        HSImageView hSImageView = this.mBackgroundMaskView;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
            int b = an.b() / an.a();
            Room room = this.mRoom;
            if (room != null && (owner = room.getOwner()) != null && (avatarThumb = owner.getAvatarThumb()) != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, avatarThumb, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(2, b, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("res://");
            FrameLayout frameLayout = this.mAnchorContainer;
            if (frameLayout == null) {
                l.a();
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(frameLayout.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "mAnchorContainer!!.context");
            sb.append(context.getPackageName());
            sb.append("/");
            sb.append(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_default_bg, "drawable", "ttlive_ic_live_default_bg"));
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, sb.toString(), (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, b, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
        }
    }

    public final void anchorResume() {
        HSImageView hSImageView = this.mBackgroundMaskView;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onUserLeaved(String interactId) {
        this.callBack.getVideoState().remove(interactId);
        this.infoCallback.onOnlineListChanged(this.mOnlineList);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onUserJoin(String interactId) {
        if (this.videoState.containsKey(interactId)) {
            return;
        }
        ((Map) ZeusTransformUtils.preCheckCast(this.videoState, Map.class, "com.byted.broadcast.lite")).put(interactId, true);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void resetStateToNormal() {
        FrameLayout frameLayout = this.mAnchorContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = this.mAnchorContainer;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
        if (videoCameraRoomWindowAdapterV2 != null) {
            videoCameraRoomWindowAdapterV2.tryFilterSelfFromGuestList();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onRemoteVideoMute(String interactId, boolean mute) {
        HashMap<String, Boolean> videoState = this.callBack.getVideoState();
        l.b(videoState, "callBack.videoState");
        ((Map) ZeusTransformUtils.preCheckCast(videoState, Map.class, "com.byted.broadcast.lite")).put(interactId, Boolean.valueOf(mute));
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
        RecyclerView.ViewHolder viewHolder = null;
        Integer valueOf = videoCameraRoomWindowAdapterV2 != null ? Integer.valueOf(videoCameraRoomWindowAdapterV2.findLinkMicUserPosition("", interactId)) : null;
        RecyclerView recyclerView = this.mRvGuestWindow;
        if (recyclerView != null) {
            viewHolder = recyclerView.findViewHolderForAdapterPosition(valueOf != null ? valueOf.intValue() : -1);
        }
        if (ZeusTransformUtils.instanceOf(viewHolder, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class)) {
            ((VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).onMediaTypeChanged(mute ? 2 : 1);
            return;
        }
        VideoCameraRoomWindowManagerV2$infoCallback$1 videoCameraRoomWindowManagerV2$infoCallback$1 = this.infoCallback;
        if (videoCameraRoomWindowManagerV2$infoCallback$1 != null) {
            videoCameraRoomWindowManagerV2$infoCallback$1.onOnlineListChanged(this.mOnlineList);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public boolean isCameraOpen(String interactId) {
        return l.a((Boolean) ZeusTransformUtils.preCheckCast(this.callBack.getVideoState().get(interactId), Boolean.class, "com.byted.broadcast.lite"), false);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public int getPosition(String interactId) {
        VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
        if (videoCameraRoomWindowAdapterV2 != null) {
            return videoCameraRoomWindowAdapterV2.findLinkMicUserPosition("", interactId);
        }
        return -1;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager
    public void onStopSuccess() {
        Iterator<String> it = this.callBack.getSurfaceViewMap().keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2 = this.mGuestAdapter;
            int findLinkMicUserPosition = videoCameraRoomWindowAdapterV2 != null ? videoCameraRoomWindowAdapterV2.findLinkMicUserPosition("", str) : -1;
            if (findLinkMicUserPosition >= 0) {
                RecyclerView recyclerView = this.mRvGuestWindow;
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(findLinkMicUserPosition) : null;
                if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class)) {
                    ((VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).removeSurfaceView();
                }
            }
        }
        this.callBack.getSurfaceViewMap().clear();
        this.callBack.getVideoState().clear();
    }

    public Lifecycle getLifecycle() {
        return getLifecycle();
    }
}
