package com.bytedance.android.live.liveinteract.videotalk.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.d;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCallback;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCamera;
import com.bytedance.android.live.liveinteract.plantform.camera.SwitchCameraManager;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget;
import com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.VideoTalkAnchorContext;
import com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter;
import com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.ui.VideoCameraRoomWindowManagerV2;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.live.pushstream.b;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.bc;
import com.bytedance.android.livesdk.chatroom.g_.e;
import com.bytedance.android.livesdk.chatroom.model.interact.r;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.model.LinkAudioInviteGuideConfig;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleObserver;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.n;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: VideoTalkRoomAnchorWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ã\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001;\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\b\u0012\u0004\u0012\u00020\u00070\u00062\u00020\b2\u00020\tB\u001d\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0010\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020DH\u0016J\u0006\u0010N\u001a\u00020LJ\b\u0010O\u001a\u00020\u000bH\u0016J\b\u0010P\u001a\u00020LH\u0002J\b\u0010Q\u001a\u00020\u0014H\u0016J\b\u0010R\u001a\u00020LH\u0016J\b\u0010S\u001a\u00020LH\u0016J\n\u0010T\u001a\u0004\u0018\u00010UH\u0016J\b\u0010V\u001a\u00020&H\u0016J\b\u0010W\u001a\u00020!H\u0016J\u000e\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0016J\u0010\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010(H\u0016J\n\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\u0018\u0010\\u001a\u0012\u0012\u0004\u0012\u00020\u00020@j\b\u0012\u0004\u0012\u00020\u0002`AH\u0016J\u0012\u0010]\u001a\u00020!2\b\u0010^\u001a\u0004\u0018\u00010&H\u0016J\b\u0010_\u001a\u00020!H\u0016J\b\u0010`\u001a\u00020!H\u0014J\b\u0010a\u001a\u00020!H\u0016J\b\u0010b\u001a\u00020!H\u0016J\u0018\u0010c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010D0CH\u0016J\u0012\u0010d\u001a\u00020&2\b\u0010^\u001a\u0004\u0018\u00010&H\u0016J\b\u0010e\u001a\u00020fH\u0002J\u0018\u0010g\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010\u00140CH\u0016J\u000e\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016J\b\u0010i\u001a\u00020LH\u0016J\b\u0010j\u001a\u00020\u0014H\u0016J\u0012\u0010k\u001a\u00020\u00142\b\u0010^\u001a\u0004\u0018\u00010&H\u0016J\b\u0010l\u001a\u00020\u0014H\u0016J\u0018\u0010m\u001a\u00020L2\u0006\u0010n\u001a\u00020&2\u0006\u0010o\u001a\u00020&H\u0016J\b\u0010p\u001a\u00020LH\u0002J\b\u0010q\u001a\u00020LH\u0002J\u0018\u0010r\u001a\u00020L2\u0006\u0010s\u001a\u00020!2\u0006\u0010t\u001a\u00020!H\u0016J\b\u0010u\u001a\u00020LH\u0002J\u0010\u0010v\u001a\u00020L2\u0006\u0010w\u001a\u00020!H\u0016J\u0012\u0010x\u001a\u00020L2\b\u0010y\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010z\u001a\u00020LH\u0016J\b\u0010{\u001a\u00020LH\u0016J!\u0010|\u001a\u00020L2\u0006\u0010}\u001a\u0002042\u000f\u0010~\u001a\u000b\u0018\u00010\u007fj\u0005\u0018\u0001`\u0080\u0001H\u0016J\t\u0010\u0081\u0001\u001a\u00020LH\u0016J\"\u0010\u0082\u0001\u001a\u00020L2\u0006\u0010}\u001a\u0002042\u000f\u0010~\u001a\u000b\u0018\u00010\u007fj\u0005\u0018\u0001`\u0080\u0001H\u0016J2\u0010\u0083\u0001\u001a\u00020L2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010&2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020!2\u0007\u0010\u0088\u0001\u001a\u00020!H\u0016J\u001e\u0010\u0089\u0001\u001a\u00020L2\u0007\u0010\u008a\u0001\u001a\u00020&2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\u001c\u0010\u008d\u0001\u001a\u00020L2\u0007\u0010\u008a\u0001\u001a\u00020&2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016J\u0015\u0010\u0090\u0001\u001a\u00020L2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\u001a\u0010\u0091\u0001\u001a\u00020L2\u000f\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u0094\u00010\u0093\u0001H\u0016J\u001e\u0010\u0095\u0001\u001a\u00020L2\u0007\u0010\u008a\u0001\u001a\u00020&2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\u0011\u0010\u0096\u0001\u001a\u00020L2\u0006\u0010n\u001a\u00020&H\u0016J\t\u0010\u0097\u0001\u001a\u00020LH\u0016J\t\u0010\u0098\u0001\u001a\u00020LH\u0016J\t\u0010\u0099\u0001\u001a\u00020LH\u0016J\u001e\u0010\u009a\u0001\u001a\u00020L2\u0007\u0010\u008a\u0001\u001a\u00020&2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\u0012\u0010\u009b\u0001\u001a\u00020L2\u0007\u0010\u008a\u0001\u001a\u00020&H\u0016J\u0013\u0010\u009c\u0001\u001a\u00020L2\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0016J\"\u0010\u009f\u0001\u001a\u00020L2\u0006\u0010^\u001a\u00020&2\t\u0010 \u0001\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0003\u0010¡\u0001J\t\u0010¢\u0001\u001a\u00020LH\u0016J\u001d\u0010£\u0001\u001a\u00020L2\u0006\u0010n\u001a\u00020&2\n\u0010¤\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\u0012\u0010¥\u0001\u001a\u00020L2\u0007\u0010¦\u0001\u001a\u00020&H\u0016J\"\u0010§\u0001\u001a\u00020L2\u0006\u0010}\u001a\u0002042\u000f\u0010~\u001a\u000b\u0018\u00010\u007fj\u0005\u0018\u0001`\u0080\u0001H\u0016J\t\u0010¨\u0001\u001a\u00020LH\u0016J9\u0010©\u0001\u001a\u00020L2\u0010\u0010ª\u0001\u001a\u000b\u0012\u0004\u0012\u00020&\u0018\u00010«\u00012\n\u0010¬\u0001\u001a\u0005\u0018\u00010\u00ad\u00012\n\u0010®\u0001\u001a\u0005\u0018\u00010¯\u0001H\u0016¢\u0006\u0003\u0010°\u0001J\u001d\u0010±\u0001\u001a\u00020L2\u0006\u0010n\u001a\u00020&2\n\u0010¤\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\u0012\u0010²\u0001\u001a\u00020L2\u0007\u0010¦\u0001\u001a\u00020&H\u0016J\u0011\u0010³\u0001\u001a\u00020L2\u0006\u0010^\u001a\u00020&H\u0016J\u001c\u0010´\u0001\u001a\u00020L2\b\u0010^\u001a\u0004\u0018\u00010&2\u0007\u0010µ\u0001\u001a\u000204H\u0016J\u0012\u0010¶\u0001\u001a\u00020L2\u0007\u0010·\u0001\u001a\u00020\u0002H\u0016J\u0019\u0010¸\u0001\u001a\u00020L2\u000e\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020º\u0001H\u0016J\u0012\u0010»\u0001\u001a\u00020L2\u0007\u0010¼\u0001\u001a\u00020!H\u0002J\u0012\u0010½\u0001\u001a\u00020L2\u0007\u0010¦\u0001\u001a\u00020&H\u0016J\t\u0010¾\u0001\u001a\u00020LH\u0016J#\u0010¿\u0001\u001a\u00020L2\u0007\u0010À\u0001\u001a\u00020!2\u0007\u0010Á\u0001\u001a\u00020&2\u0006\u0010s\u001a\u00020!H\u0016J\u001a\u0010Â\u0001\u001a\u00020L2\u0006\u0010n\u001a\u00020&2\u0007\u0010Ã\u0001\u001a\u00020\u0014H\u0016J\u0012\u0010Ä\u0001\u001a\u00020L2\u0007\u0010Å\u0001\u001a\u00020\u0014H\u0016J9\u0010Æ\u0001\u001a\u00020L2\u0007\u0010Ç\u0001\u001a\u00020\u00142\u0007\u0010È\u0001\u001a\u00020\u00142\u0007\u0010É\u0001\u001a\u00020\u00142\u0007\u0010Ê\u0001\u001a\u00020\u00142\n\u0010¹\u0001\u001a\u0005\u0018\u00010Ë\u0001H\u0016J\u0012\u0010Ì\u0001\u001a\u00020L2\u0007\u0010Í\u0001\u001a\u00020!H\u0016J\u0012\u0010Î\u0001\u001a\u00020L2\u0007\u0010Ï\u0001\u001a\u00020\u0014H\u0002J\t\u0010Ð\u0001\u001a\u00020LH\u0002J\u0019\u0010Ñ\u0001\u001a\u00020L2\u000e\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020º\u0001H\u0016J\u001a\u0010Ò\u0001\u001a\u00020L2\u0006\u0010n\u001a\u00020&2\u0007\u0010Ã\u0001\u001a\u00020\u0014H\u0016J\u0015\u0010Ó\u0001\u001a\u00020L2\n\u0010Ô\u0001\u001a\u0005\u0018\u00010Õ\u0001H\u0016J\u0011\u0010Ö\u0001\u001a\u00020L2\u0006\u0010s\u001a\u000204H\u0016J\u0012\u0010×\u0001\u001a\u00020L2\u0007\u0010Ø\u0001\u001a\u000208H\u0002J\t\u0010Ù\u0001\u001a\u00020LH\u0002R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0004\n\u0002\u0010<R\u000e\u0010=\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u00020@j\b\u0012\u0004\u0012\u00020\u0002`AX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010B\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010D0CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u001e\u0010J\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010\u00140CX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Ú\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/widget/VideoTalkRoomAnchorWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseAnchorLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAnchorService;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/mixer/VideoTalkRoomStreamMixer$Querier;", "Lcom/bytedance/android/live/liveinteract/videotalk/presenter/AudioManagerPresenter$IView;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCamera;", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager$CallBack;", "videoClientFactory", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "liveStream", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;Lcom/bytedance/android/live/pushstream/ILiveStream;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "isOnBackground", "", "mAudioManager", "Lcom/bytedance/android/live/liveinteract/videotalk/presenter/AudioManagerPresenter;", "mChatMatchWidget", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchWidget;", "mDiposable", "Lio/reactivex/disposables/Disposable;", "getMDiposable", "()Lio/reactivex/disposables/Disposable;", "setMDiposable", "(Lio/reactivex/disposables/Disposable;)V", "mHasSwitched", "mInitScene", "", "mInviteAndPermitDialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/LinkDialog;", "mIsKickingOut", "mLastKickoutUserId", "", "mLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "getMLinkUserCenter", "()Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "setMLinkUserCenter", "(Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;)V", "mLoadingDialog", "Lcom/bytedance/android/livesdk/widget/LiveDialog;", "mLogDisposable", "mMaxPcu", "mPermitPosition", "mReadWaitingListNum", "mStartTime", "", "mStreamMixer", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/mixer/VideoTalkRoomStreamMixer;", "mSwitchSceneResponse", "Lcom/bytedance/android/livesdk/chatroom/model/interact/SwitchSceneResponse;", "mSwitchToScene", "mUserCallback", "com/bytedance/android/live/liveinteract/videotalk/widget/VideoTalkRoomAnchorWidget$mUserCallback$1", "Lcom/bytedance/android/live/liveinteract/videotalk/widget/VideoTalkRoomAnchorWidget$mUserCallback$1;", "mWindowManager", "Lcom/bytedance/android/live/liveinteract/videotalk/ui/IWindowManager;", "onlineList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "surfaceViewMap", "Ljava/util/HashMap;", "Landroid/view/View;", "switchCameraManager", "Lcom/bytedance/android/live/liveinteract/plantform/camera/SwitchCameraManager;", "switching", "getVideoClientFactory", "()Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "videoState", "addAnchorPreView", "", "preview", "continueAnchorLinkmic", "createLiveClient", "displayEqualRoom", "enableTalk", "endCountDown", "finishVideoTalk", "getAnchorLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorLinkManager;", "getLastKickOutUserId", "getLayoutId", "getLinkUserCenter", "getLinkUserInfoCenter", "getMixStreamType", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$MixStreamType;", "getOnlineList", "getPosition", "interactId", "getReadWaitingListNum", "getScene", "getSceneLayout", "getSeiVer", "getSurfaceViewMap", "getUserId", "getVideoQuality", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$VideoQuality;", "getVideoState", "getVideoTalkRoomAnchorWidget", "invalidateSei", "isCameraOn", "isCameraOpen", "isEngineOn", "kickout", "toUserId", "secToUid", "loadGuestBattleWidget", "loadMatchWidget", "lockPosition", "position", "lockStatus", "logAdminAllowedStatus", "onAudioStatusChange", "linkMicMessageType", "onChanged", "kvData", "onCreate", "onDestroy", "onEndFailed", "code", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onEndSuccess", "onError", "onFirstRemoteVideoFrame", "linkId", "textureView", "Landroid/view/TextureView;", "width", "height", "onInviteFailed", "uid", "throwable", "", "onInviteSuccess", "result", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "onJoinFailed", "onJoinSuccess", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "onKickOutFailed", "onKickOutSuccess", "onLinkTurnOn", "onLiveRoomEnd", "onPause", "onPermitFailed", "onPermitSuccess", "onReceiveAutoJoin", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "onRemoteVideoMute", "mute", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "onResume", "onSilenceFailed", "e", "onSilenceSuccess", "userId", "onStartFailed", "onStartSuccess", "onTalkStateUpdated", "linkIds", "", "talkStates", "", "talkVolumes", "", "([Ljava/lang/String;[Z[I)V", "onUnSilenceFailed", "onUnSilenceSuccess", "onUserJoined", "onUserLeaved", "reason", "permit", "linkPlayerInfo", "registLinkUserCallback", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$Callback;", "sendVideoPositionEvent", "mode", "setLastKickOutUserId", "showBeautyDialog", "showInviteAndPermitDialog", "currentItem", "requestPage", "silence", "isSelf", "switchAudioByClient", "isSilence", "switchCamera", "openCamera", "switchCapture", "skipServer", "skipFrequency", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCallback;", "switchScene", "toScene", "toggleLoading", "show", "unloadGuestBattleWidget", "unregistLinkUserCallback", "unsilence", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "updatePosition", "updateRtcInfo", "switchSceneResponse", "updateVideoInteractSetting", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkRoomAnchorWidget extends BaseAnchorLinkWidget<d> implements Observer<com.bytedance.ies.sdk.widgets.d>, d.a, IVideoTalkAnchorService, ISwitchCamera, AudioManagerPresenter.IView, IWindowManager.CallBack {
    private final CompositeDisposable compositeDisposable;
    private boolean isOnBackground;
    private final b liveStream;
    private AudioManagerPresenter mAudioManager;
    private ChatMatchWidget mChatMatchWidget;
    public Disposable mDiposable;
    private boolean mHasSwitched;
    private int mInitScene;
    private a mInviteAndPermitDialog;
    private boolean mIsKickingOut;
    private String mLastKickoutUserId;
    private h<com.bytedance.android.live.liveinteract.plantform.model.d> mLinkUserCenter;
    private j mLoadingDialog;
    private Disposable mLogDisposable;
    private int mMaxPcu;
    private int mPermitPosition;
    private int mReadWaitingListNum;
    private long mStartTime;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.d mStreamMixer;
    private r mSwitchSceneResponse;
    private int mSwitchToScene;
    private VideoTalkRoomAnchorWidget$mUserCallback$1 mUserCallback;
    private IWindowManager mWindowManager;
    private final ArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> onlineList;
    private final HashMap<String, View> surfaceViewMap;
    private SwitchCameraManager switchCameraManager;
    private boolean switching;
    private final e videoClientFactory;
    private final HashMap<String, Boolean> videoState;

    private final void loadGuestBattleWidget() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unloadGuestBattleWidget() {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager.CallBack
    public void endCountDown() {
    }

    public int getScene() {
        return 8;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public int getSceneLayout() {
        return 16;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCamera
    public boolean isCameraOn() {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onAudioStatusChange(int linkMicMessageType) {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onLiveRoomEnd() {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onSilenceFailed(String toUserId, Throwable e) {
        l.d(toUserId, "toUserId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void showBeautyDialog() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCamera
    public void switchCamera(boolean z, boolean z2, boolean z3, boolean z4, ISwitchCallback iSwitchCallback) {
    }

    public static final /* synthetic */ Disposable access$getMLogDisposable$p(VideoTalkRoomAnchorWidget videoTalkRoomAnchorWidget) {
        Disposable disposable = videoTalkRoomAnchorWidget.mLogDisposable;
        if (disposable == null) {
            l.c("mLogDisposable");
        }
        return disposable;
    }

    public static final /* synthetic */ IWindowManager access$getMWindowManager$p(VideoTalkRoomAnchorWidget videoTalkRoomAnchorWidget) {
        IWindowManager iWindowManager = videoTalkRoomAnchorWidget.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        return iWindowManager;
    }

    public final e getVideoClientFactory() {
        return this.videoClientFactory;
    }

    public /* synthetic */ void onChanged(Object obj) {
        onChanged((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget$mUserCallback$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoTalkRoomAnchorWidget(com.bytedance.android.livesdk.chatroom.g_.e r3, com.bytedance.android.live.pushstream.b r4, com.bytedance.android.live.linkpk.a r5) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.g_.e> r0 = com.bytedance.android.livesdk.chatroom.g_.e.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.chatroom.g_.e r3 = (com.bytedance.android.livesdk.chatroom.g_.e) r3
            java.lang.Class<com.bytedance.android.live.pushstream.b> r0 = com.bytedance.android.live.pushstream.b.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.live.pushstream.b r4 = (com.bytedance.android.live.pushstream.b) r4
            java.lang.Class<com.bytedance.android.live.linkpk.a> r0 = com.bytedance.android.live.linkpk.a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.live.linkpk.a r5 = (com.bytedance.android.live.linkpk.a) r5
            java.lang.String r0 = "videoClientFactory"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "liveStream"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "dataHolder"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r5)
            r2.videoClientFactory = r3
            r2.liveStream = r4
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.compositeDisposable = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.onlineList = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.surfaceViewMap = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.videoState = r3
            com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget$mUserCallback$1 r3 = new com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget$mUserCallback$1
            r3.<init>()
            r2.mUserCallback = r3
            java.lang.String r3 = ""
            r2.mLastKickoutUserId = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget.<init>(com.bytedance.android.livesdk.chatroom.g_.e, com.bytedance.android.live.pushstream.b, com.bytedance.android.live.linkpk.a):void");
    }

    public final h<com.bytedance.android.live.liveinteract.plantform.model.d> getMLinkUserCenter() {
        return this.mLinkUserCenter;
    }

    public final void setMLinkUserCenter(h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar) {
        this.mLinkUserCenter = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
    }

    public final Disposable getMDiposable() {
        Disposable disposable = this.mDiposable;
        if (disposable == null) {
            l.c("mDiposable");
        }
        return disposable;
    }

    public final void setMDiposable(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "<set-?>");
        this.mDiposable = disposable2;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public void onCreate() {
        com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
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
        n a2 = com.bytedance.live.datacontext.DataContexts.a((Function0) ZeusTransformUtils.preCheckCast(VideoTalkRoomAnchorWidget$onCreate$pair$1.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
        ((VideoTalkAnchorContext) ZeusTransformUtils.preCheckCast(a2.a(), VideoTalkAnchorContext.class, "com.byted.broadcast.lite")).getService().b(this);
        com.bytedance.live.datacontext.h.a((g) ZeusTransformUtils.preCheckCast(a2.a(), g.class, "com.byted.broadcast.lite"), "anchor_video_talk");
        this.mDiposable = (Disposable) ZeusTransformUtils.preCheckCast(a2.b(), Disposable.class, "com.byted.broadcast.lite");
        Context context = this.context;
        l.b(context, "context");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        SwitchCameraManager switchCameraManager = new SwitchCameraManager(context, aVar, this.mLinkUserCenter, (ISwitchCamera) ZeusTransformUtils.preCheckCast(this, ISwitchCamera.class, "com.byted.broadcast.lite"));
        this.switchCameraManager = switchCameraManager;
        switchCameraManager.b();
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null) {
            if (a.getA() == 12) {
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
                Room room = getRoom();
                View view3 = this.contentView;
                l.b(view3, "contentView");
                View findViewById8 = view3.findViewById(ZeusTransformUtils.mapRes(R.id.nine_window_layout, "id", "nine_window_layout"));
                if (findViewById8 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById8, ConstraintLayout.class, "com.byted.broadcast.lite");
                    Context context2 = this.context;
                    l.b(context2, "context");
                    com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
                    l.b(aVar2, "dataCenter");
                    this.mWindowManager = (IWindowManager) ZeusTransformUtils.preCheckCast(new EqualTalkRoomWindowManager(room, true, constraintLayout, context2, aVar2, (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), this.liveStream), IWindowManager.class, "com.byted.broadcast.lite");
                    if (!getRtcManager().getI()) {
                        getLinkManager().b();
                    } else {
                        displayEqualRoom();
                    }
                } else {
                    throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                }
            } else if (a.getA() == 8) {
                View view4 = this.contentView;
                if (view4 != null && (findViewById5 = view4.findViewById(ZeusTransformUtils.mapRes(R.id.nine_window_layout, "id", "nine_window_layout"))) != null) {
                    findViewById5.setVisibility(8);
                }
                this.mInitScene = 8;
                List<Integer> b = a.b();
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
                    getLinkManager().b();
                    Room room2 = getRoom();
                    View view7 = this.contentView;
                    l.b(view7, "contentView");
                    View findViewById9 = view7.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"));
                    if (findViewById9 != null) {
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById9, ConstraintLayout.class, "com.byted.broadcast.lite");
                        Context context3 = this.context;
                        l.b(context3, "context");
                        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
                        l.b(aVar3, "dataCenter");
                        iWindowManager = (IWindowManager) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManagerV2(room2, true, constraintLayout2, context3, aVar3, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), this.liveStream), IWindowManager.class, "com.byted.broadcast.lite");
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
                        Context context4 = this.context;
                        l.b(context4, "context");
                        com.bytedance.ies.sdk.widgets.a aVar4 = this.dataCenter;
                        l.b(aVar4, "dataCenter");
                        iWindowManager = (IWindowManager) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManager(room3, true, constraintLayout3, context4, aVar4, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), this.liveStream), IWindowManager.class, "com.byted.broadcast.lite");
                    } else {
                        throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                    }
                }
                this.mWindowManager = iWindowManager;
            }
        }
        IWindowManager iWindowManager2 = this.mWindowManager;
        if (iWindowManager2 == null) {
            l.c("mWindowManager");
        }
        iWindowManager2.start();
        AudioManagerPresenter audioManagerPresenter = new AudioManagerPresenter(getRoom(), true, this.dataCenter);
        this.mAudioManager = audioManagerPresenter;
        audioManagerPresenter.attachView((AudioManagerPresenter.IView) ZeusTransformUtils.preCheckCast(this, AudioManagerPresenter.IView.class, "com.byted.broadcast.lite"));
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_anchor_turn_on, "string", "ttlive_live_interact_anchor_turn_on"));
        getLinkUserCenter().a((h.b<com.bytedance.android.live.liveinteract.plantform.model.d>) ZeusTransformUtils.preCheckCast(this.mUserCallback, h.b.class, "com.byted.broadcast.lite"));
        this.mStartTime = System.currentTimeMillis();
        this.dataCenter.a("cmd_video_talk_invite", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("cmd_video_talk_guest_battle_open_panel", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        Disposable subscribe = com.bytedance.android.live.core.rxutils.ObservableCompat.a.a(1L, 1L, TimeUnit.MINUTES).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget$onCreate$2
            public /* synthetic */ void accept(Object obj) {
                accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Long l) {
                List<com.bytedance.android.live.liveinteract.plantform.model.d> c = VideoTalkRoomAnchorWidget.this.getLinkUserCenter().c();
                if (!VideoTalkRoomAnchorWidget.this.isViewValid || VideoTalkRoomAnchorWidget.access$getMLogDisposable$p(VideoTalkRoomAnchorWidget.this).isDisposed()) {
                    return;
                }
                l.b(c, "onlineList");
                if (!(!((Collection) ZeusTransformUtils.preCheckCast(c, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                    return;
                }
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                Iterator<T> it = iterable.iterator();
                while (true) {
                    if (it.hasNext()) {
                        T next = it.next();
                        com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                        l.b(dVar, "it");
                        if (dVar.h() != 1) {
                            collection.add(next);
                        }
                    } else {
                        int size = ((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite")).size();
                        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                        map.put("connect_acu", String.valueOf(size));
                        map.put("room_type", FileUtils.VIDEO);
                        com.bytedance.android.livesdk.log.h.a().a("anchor_audience_connection_onemin", map, new Object[]{Room.class});
                        return;
                    }
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "ObservableCompat.interva…)\n            }\n        }");
        this.mLogDisposable = subscribe;
        loadMatchWidget();
        updateVideoInteractSetting();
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

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinFailed(Throwable throwable) {
        super.onJoinFailed(throwable);
        if (this.mInitScene == 12) {
            finishVideoTalk();
            this.mInitScene = 0;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartFailed(long code, Exception exception) {
        super.onStartFailed(code, exception);
        if (this.mInitScene == 12) {
            finishVideoTalk();
            this.mInitScene = 0;
        }
        if (this.mSwitchToScene == 12) {
            switchScene(8);
            this.mSwitchToScene = 0;
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_video_talkroom_with_play, "layout", "ttlive_video_talkroom_with_play");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public h<com.bytedance.android.live.liveinteract.plantform.model.d> getLinkUserCenter() {
        if (this.mLinkUserCenter == null) {
            Room room = getRoom();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            this.mLinkUserCenter = (h) ZeusTransformUtils.preCheckCast(new LinkUserInfoCenterV2(room, aVar, 8), h.class, "com.byted.broadcast.lite");
        }
        h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar = this.mLinkUserCenter;
        if (hVar != null) {
            return hVar;
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo>");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    /* renamed from: createLiveClient, reason: from getter */
    public e getVideoClientFactory() {
        return this.videoClientFactory;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcConfigInvocation
    public void updateConfig(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        com.ss.avframework.livestreamv2.c_.b_.e_.b a;
        com.ss.avframework.livestreamv2.c_.b_.e_.b i;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a2;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a3;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a4;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a5;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a6;
        com.ss.avframework.livestreamv2.c_.b_.e_.a d;
        com.ss.avframework.livestreamv2.c_.b_.e_.a e;
        com.ss.avframework.livestreamv2.c_.b_.e_.a a7;
        com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a8;
        this.mStreamMixer = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.d((d.a) ZeusTransformUtils.preCheckCast(this, d.a_.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        a.e eVar = com.bytedance.android.livesdk.config.link.b.a(true, h.j()) ? a.e.e : a.e.d;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a8 = iVideoTalkRoomSubScene.a()) != null && a8.getA() == 12) {
            eVar = a.e.l;
        }
        if (bVar != null && (a = bVar.a((b.g) ZeusTransformUtils.preCheckCast(this.mStreamMixer, b.g.class, "com.byted.broadcast.lite"))) != null) {
            StreamUrl streamUrl = getRoom().getStreamUrl();
            l.b(streamUrl, "room.streamUrl");
            com.ss.avframework.livestreamv2.c_.b_.e_.b h2 = a.h(streamUrl.getRtmpPushUrl());
            if (h2 != null && (i = h2.i("#1F212C")) != null && (a2 = i.a(eVar)) != null && (a3 = a2.a(a.m.b)) != null && (a4 = a3.a(300)) != null && (a5 = a4.a(a.d.a)) != null && (a6 = a5.a(a.h.b)) != null && (d = a6.d(getSeiVer())) != null && (e = d.e(true)) != null && (a7 = e.a(getVideoQuality())) != null) {
                a7.a(a.h.b);
            }
        }
        if (bVar != null) {
            SettingKey<Long> settingKey = LiveConfigSettingKeys.LIVE_SEI_UPDATE_INTERVAL;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_SEI_UPDATE_INTERVAL");
            bVar.b((int) ((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).longValue());
        }
        if (bVar != null) {
            SettingKey<Boolean> settingKey2 = LiveConfigSettingKeys.TALK_ROOM_RTC_SEI_ENABLE;
            l.b(settingKey2, "LiveConfigSettingKeys.TALK_ROOM_RTC_SEI_ENABLE");
            Object value = settingKey2.getValue();
            l.b(value, "LiveConfigSettingKeys.TA…ROOM_RTC_SEI_ENABLE.value");
            bVar.a(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.d dVar = this.mStreamMixer;
        if (dVar != null) {
            dVar.a((com.ss.avframework.livestreamv2.c_.b_.e_.a) ZeusTransformUtils.preCheckCast(bVar, com.ss.avframework.livestreamv2.c_.b_.e_.a.class, "com.byted.broadcast.lite"));
        }
    }

    private final a.l getVideoQuality() {
        StreamUrlExtra streamUrlExtraSafely = getRoom().getStreamUrlExtraSafely();
        l.b(streamUrlExtraSafely, "room.getStreamUrlExtraSafely()");
        if (streamUrlExtraSafely.getAnchorInteractProfile() > 0) {
            a.l lVar = a.l.e;
            l.b(lVar, "Config.VideoQuality.ANCHOR_HIGH");
            return lVar;
        }
        a.l lVar2 = a.l.d;
        l.b(lVar2, "Config.VideoQuality.ANCHOR_NORMAL");
        return lVar2;
    }

    public int getSeiVer() {
        com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null) {
            if (a.getA() == 12) {
                return 9;
            }
            if (a.getA() == 8) {
                List<Integer> b = a.b();
                if (b == null) {
                    b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                return b.contains(2) ? 10 : 8;
            }
        }
        return 10;
    }

    public void registLinkUserCallback(h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar) {
        h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar2 = (h.b) ZeusTransformUtils.wrapperContextForParams(bVar, h.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "callback");
        getLinkUserCenter().a(bVar2);
    }

    public void unregistLinkUserCallback(h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar) {
        h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar2 = (h.b) ZeusTransformUtils.wrapperContextForParams(bVar, h.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "callback");
        getLinkUserCenter().b(bVar2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public AnchorLinkManager getAnchorLinkManager() {
        return getLinkManager();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void finishVideoTalk() {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("data_video_talk_dot_with_number_show", "");
        }
        finish(getLayout(), "stop_normally");
        logAdminAllowedStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logAdminAllowedStatus() {
        Object b = this.dataCenter.b("data_talk_room_admin_allowed_flag", false);
        l.b(b, "dataCenter.get(WidgetCon…DMIN_ALLOWED_FLAG, false)");
        if (((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ev;
            l.b(cVar, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
            Boolean value = cVar.getValue();
            l.b(value, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
            TalkRoomLogUtils.a("live_chat", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            this.dataCenter.a("data_talk_room_admin_allowed_flag", false);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void permit(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        l.d(dVar, "linkPlayerInfo");
        User a = dVar.a();
        l.b(a, "linkPlayerInfo.user");
        super.permit(a);
        toggleLoading(true);
        this.mPermitPosition = dVar.c;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onPermitSuccess(String uid) {
        l.d(uid, "uid");
        super.onPermitSuccess(uid);
        toggleLoading(false);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onPermitFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
        super.onPermitFailed(uid, throwable);
        toggleLoading(false);
        o.a(this.context, throwable, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_permit_error, "string", "ttlive_live_interact_list_permit_error"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener
    public void onJoinSuccess(com.bytedance.android.live.network.response.d<w> dVar) {
        l.d(dVar, "response");
        super.onJoinSuccess(dVar);
        toggleLoading(false);
    }

    public BaseAnchorLinkWidget<com.bytedance.android.live.liveinteract.plantform.model.d> getVideoTalkRoomAnchorWidget() {
        return (BaseAnchorLinkWidget) ZeusTransformUtils.preCheckCast(this, BaseAnchorLinkWidget.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public h<com.bytedance.android.live.liveinteract.plantform.model.d> getLinkUserInfoCenter() {
        return this.mLinkUserCenter;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onInviteSuccess(String str, com.bytedance.android.livesdk.chatroom.g_.a_.o oVar) {
        l.d(str, "uid");
        l.d(oVar, "result");
        super.onInviteSuccess(str, oVar);
        h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar = this.mLinkUserCenter;
        if (hVar != null) {
            hVar.g(str);
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_invite_toast, "string", "ttlive_interact_video_talk_invite_toast"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onInviteFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
        super.onInviteFailed(uid, throwable);
        if (((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(throwable, com.bytedance.android.live.base.c_.b.class) ? null : throwable, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")) != null) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(throwable, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onFirstRemoteVideoFrame(String linkId, TextureView textureView, int width, int height) {
        super.onFirstRemoteVideoFrame(linkId, textureView, width, height);
        ((Map) ZeusTransformUtils.preCheckCast(this.surfaceViewMap, Map.class, "com.byted.broadcast.lite")).put(linkId, textureView);
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        iWindowManager.onFirstRemoteVideoFrame(linkId, (View) ZeusTransformUtils.preCheckCast(textureView, View.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onRemoteVideoMute(String interactId, Boolean mute) {
        l.d(interactId, "interactId");
        super.onRemoteVideoMute(interactId, mute);
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        iWindowManager.onRemoteVideoMute(interactId, l.a(mute, true));
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null) {
            rtcManager.f();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void silence(String toUserId, boolean isSelf) {
        l.d(toUserId, "toUserId");
        if (isSelf) {
            if (getRtcManager().getI()) {
                AudioManagerPresenter audioManagerPresenter = this.mAudioManager;
                if (audioManagerPresenter == null || !audioManagerPresenter.canPerformAudioAction(false)) {
                    return;
                }
                getRtcManager().b(false);
                AudioManagerPresenter audioManagerPresenter2 = this.mAudioManager;
                if (audioManagerPresenter2 != null) {
                    String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                    l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                    audioManagerPresenter2.silence(b);
                    return;
                }
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_anchor_no_guest_link, "string", "ttlive_live_interact_anchor_no_guest_link"));
            return;
        }
        AudioManagerPresenter audioManagerPresenter3 = this.mAudioManager;
        if (audioManagerPresenter3 != null) {
            audioManagerPresenter3.silence(toUserId);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void unsilence(String toUserId, boolean isSelf) {
        l.d(toUserId, "toUserId");
        if (isSelf) {
            AudioManagerPresenter audioManagerPresenter = this.mAudioManager;
            if (audioManagerPresenter == null || !audioManagerPresenter.canPerformAudioAction(true)) {
                return;
            }
            getRtcManager().b(true);
            AudioManagerPresenter audioManagerPresenter2 = this.mAudioManager;
            if (audioManagerPresenter2 != null) {
                String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                audioManagerPresenter2.unSilence(b);
                return;
            }
            return;
        }
        AudioManagerPresenter audioManagerPresenter3 = this.mAudioManager;
        if (audioManagerPresenter3 != null) {
            audioManagerPresenter3.unSilence(toUserId);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void switchAudioByClient(boolean isSilence) {
        getRtcManager().b(!isSilence);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void kickout(String toUserId, String secToUid) {
        l.d(toUserId, "toUserId");
        l.d(secToUid, "secToUid");
        if (this.mIsKickingOut) {
            return;
        }
        this.mIsKickingOut = true;
        getLinkManager().a(toUserId, secToUid, "anchor_stop_normal");
    }

    /* renamed from: getReadWaitingListNum, reason: from getter */
    public int getMReadWaitingListNum() {
        return this.mReadWaitingListNum;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public String getLastKickOutUserId() {
        return this.mIsKickingOut ? "" : this.mLastKickoutUserId;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void setLastKickOutUserId(String userId) {
        l.d(userId, "userId");
        this.mLastKickoutUserId = userId;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void showInviteAndPermitDialog(int currentItem, String requestPage, int position) {
        l.d(requestPage, "requestPage");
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

    public boolean enableTalk() {
        AudioManagerPresenter audioManagerPresenter;
        return isEngineOn() && (audioManagerPresenter = this.mAudioManager) != null && audioManagerPresenter.getCurrentSilenceState() == 0;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void switchScene(final int toScene) {
        com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r2;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
        SwitchSceneWithPlayModeEvent a2;
        final w.b bVar = new w.b();
        bVar.a = 8;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (r2 = roomContext.r()) != null && (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a2 = iVideoTalkRoomSubScene2.a()) != null) {
            bVar.a = a2.getA();
        }
        if (toScene == bVar.a) {
            return;
        }
        if (toScene == 8 && this.onlineList.size() > 7) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_cannot_switch_to_camera_tips, "string", "ttlive_cannot_switch_to_camera_tips"));
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            RoomContext roomContext2 = getRoomContext();
            map.put("function_type", (roomContext2 == null || (r = roomContext2.r()) == null || (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null || (a = iVideoTalkRoomSubScene.a()) == null || a.getA() != 12) ? "radio" : "party");
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_layout_change_toast_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
            return;
        }
        if (this.switching) {
            return;
        }
        this.switching = true;
        this.compositeDisposable.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).switchScene(getRoom().getId(), getRoom().getId(), bVar.a, toScene).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<r>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget$switchScene$2
            public /* synthetic */ void accept(Object obj) {
                accept((com.bytedance.android.live.network.response.d<r>) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(com.bytedance.android.live.network.response.d<r> dVar) {
                r rVar;
                r rVar2;
                List<Integer> list;
                com.bytedance.android.live.pushstream.b bVar2;
                View findViewById;
                View findViewById2;
                List<Integer> list2;
                com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r3;
                IVideoTalkRoomSubScene iVideoTalkRoomSubScene3;
                com.bytedance.android.live.pushstream.b bVar3;
                View findViewById3;
                View findViewById4;
                View findViewById5;
                long j;
                int i;
                int i2;
                boolean z;
                String str;
                int i3;
                List<com.bytedance.android.live.liveinteract.multianchor.g.e> list3;
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                T t;
                VideoTalkRoomAnchorWidget.this.switching = false;
                VideoTalkRoomAnchorWidget.this.mSwitchSceneResponse = (r) ZeusTransformUtils.preCheckCast(dVar.data, r.class, "com.byted.broadcast.lite");
                rVar = VideoTalkRoomAnchorWidget.this.mSwitchSceneResponse;
                if (rVar != null && (list3 = rVar.e) != null) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                        arrayList3 = VideoTalkRoomAnchorWidget.this.onlineList;
                        Iterator<T> it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                t = null;
                                break;
                            }
                            t = it2.next();
                            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                            User user = eVar.a;
                            String id = user != null ? user.getId() : null;
                            User a3 = dVar2.a();
                            if (l.a(id, a3 != null ? a3.getId() : null)) {
                                break;
                            }
                        }
                        com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                        if (dVar3 == null) {
                            l.b(eVar, "linkUser");
                            arrayList4.add(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(eVar, true));
                        } else {
                            com.bytedance.android.live.liveinteract.plantform.model.d j2 = dVar3.j();
                            l.b(j2, "newPlayerInfo");
                            l.b(eVar, "linkUser");
                            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(j2, eVar, true);
                            arrayList4.add(j2);
                        }
                    }
                    arrayList = VideoTalkRoomAnchorWidget.this.onlineList;
                    arrayList.clear();
                    arrayList2 = VideoTalkRoomAnchorWidget.this.onlineList;
                    arrayList2.addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList4, Collection.class, "com.byted.broadcast.lite"));
                }
                VideoTalkRoomAnchorWidget.this.getLinkUserCenter().a((List<com.bytedance.android.live.liveinteract.multianchor.g.g>) null);
                VideoTalkRoomAnchorWidget.this.mSwitchToScene = toScene;
                VideoTalkRoomAnchorWidget videoTalkRoomAnchorWidget = VideoTalkRoomAnchorWidget.this;
                r rVar3 = dVar.data;
                l.b(rVar3, "it.data");
                videoTalkRoomAnchorWidget.updateRtcInfo((r) ZeusTransformUtils.preCheckCast(rVar3, r.class, "com.byted.broadcast.lite"));
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite"));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("function_type", bVar.a == 12 ? "party" : "radio");
                TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite"));
                int i4 = toScene;
                if (i4 == 8) {
                    VideoTalkRoomAnchorWidget.access$getMWindowManager$p(VideoTalkRoomAnchorWidget.this).end();
                    View view = VideoTalkRoomAnchorWidget.this.contentView;
                    if (view != null && (findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.nine_window_layout, "id", "nine_window_layout"))) != null) {
                        findViewById5.setVisibility(8);
                    }
                    rVar2 = VideoTalkRoomAnchorWidget.this.mSwitchSceneResponse;
                    if (rVar2 == null || (list = rVar2.d) == null) {
                        list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                    }
                    if (list.contains(2)) {
                        View view2 = VideoTalkRoomAnchorWidget.this.contentView;
                        if (view2 != null && (findViewById4 = view2.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
                            findViewById4.setVisibility(8);
                        }
                        View view3 = VideoTalkRoomAnchorWidget.this.contentView;
                        if (view3 != null && (findViewById3 = view3.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"))) != null) {
                            findViewById3.setVisibility(0);
                        }
                        VideoTalkRoomAnchorWidget videoTalkRoomAnchorWidget2 = VideoTalkRoomAnchorWidget.this;
                        Room room = videoTalkRoomAnchorWidget2.getRoom();
                        View view4 = VideoTalkRoomAnchorWidget.this.contentView;
                        l.b(view4, "contentView");
                        View findViewById6 = view4.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"));
                        if (findViewById6 != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById6, ConstraintLayout.class, "com.byted.broadcast.lite");
                            Context context = VideoTalkRoomAnchorWidget.this.context;
                            l.b(context, "context");
                            com.bytedance.ies.sdk.widgets.a aVar = VideoTalkRoomAnchorWidget.this.dataCenter;
                            l.b(aVar, "dataCenter");
                            LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(VideoTalkRoomAnchorWidget.this, LifecycleOwner.class, "com.byted.broadcast.lite");
                            IWindowManager.CallBack callBack = (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(VideoTalkRoomAnchorWidget.this, IWindowManager.CallBack.class, "com.byted.broadcast.lite");
                            bVar3 = VideoTalkRoomAnchorWidget.this.liveStream;
                            videoTalkRoomAnchorWidget2.mWindowManager = (IWindowManager) ZeusTransformUtils.wrapperContextForParams((IWindowManager) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManagerV2(room, true, constraintLayout, context, aVar, lifecycleOwner, callBack, bVar3), IWindowManager.class, "com.byted.broadcast.lite"), IWindowManager.class, "com.byted.broadcast.lite");
                            if (!VideoTalkRoomAnchorWidget.this.getRtcManager().getI()) {
                                VideoTalkRoomAnchorWidget.this.getLinkManager().b();
                            }
                        } else {
                            throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                        }
                    } else {
                        View view5 = VideoTalkRoomAnchorWidget.this.contentView;
                        if (view5 != null && (findViewById2 = view5.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
                            findViewById2.setVisibility(0);
                        }
                        View view6 = VideoTalkRoomAnchorWidget.this.contentView;
                        if (view6 != null && (findViewById = view6.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_new, "id", "cameraroom_new"))) != null) {
                            findViewById.setVisibility(8);
                        }
                        VideoTalkRoomAnchorWidget videoTalkRoomAnchorWidget3 = VideoTalkRoomAnchorWidget.this;
                        Room room2 = videoTalkRoomAnchorWidget3.getRoom();
                        View view7 = VideoTalkRoomAnchorWidget.this.contentView;
                        l.b(view7, "contentView");
                        View findViewById7 = view7.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"));
                        if (findViewById7 != null) {
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById7, ConstraintLayout.class, "com.byted.broadcast.lite");
                            Context context2 = VideoTalkRoomAnchorWidget.this.context;
                            l.b(context2, "context");
                            com.bytedance.ies.sdk.widgets.a aVar2 = VideoTalkRoomAnchorWidget.this.dataCenter;
                            l.b(aVar2, "dataCenter");
                            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.preCheckCast(VideoTalkRoomAnchorWidget.this, LifecycleOwner.class, "com.byted.broadcast.lite");
                            IWindowManager.CallBack callBack2 = (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(VideoTalkRoomAnchorWidget.this, IWindowManager.CallBack.class, "com.byted.broadcast.lite");
                            bVar2 = VideoTalkRoomAnchorWidget.this.liveStream;
                            videoTalkRoomAnchorWidget3.mWindowManager = (IWindowManager) ZeusTransformUtils.wrapperContextForParams((IWindowManager) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowManager(room2, true, constraintLayout2, context2, aVar2, lifecycleOwner2, callBack2, bVar2), IWindowManager.class, "com.byted.broadcast.lite"), IWindowManager.class, "com.byted.broadcast.lite");
                        } else {
                            throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
                        }
                    }
                    VideoTalkRoomAnchorWidget.access$getMWindowManager$p(VideoTalkRoomAnchorWidget.this).start();
                    c<Integer> cVar = com.bytedance.android.livesdk.ao.b.gg;
                    l.b(cVar, "LivePluginProperties.VID…_TALK_ROOM_SCENE_SELECTED");
                    cVar.setValue(Integer.valueOf(toScene));
                    RoomContext roomContext3 = VideoTalkRoomAnchorWidget.this.getRoomContext();
                    if (roomContext3 != null && (r3 = roomContext3.r()) != null && (iVideoTalkRoomSubScene3 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r3.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null) {
                        r rVar4 = (r) ZeusTransformUtils.preCheckCast(dVar.data, r.class, "com.byted.broadcast.lite");
                        iVideoTalkRoomSubScene3.a(new SwitchSceneWithPlayModeEvent(8, rVar4 != null ? rVar4.d : null));
                    }
                    r rVar5 = (r) ZeusTransformUtils.preCheckCast(dVar.data, r.class, "com.byted.broadcast.lite");
                    if (rVar5 != null && (list2 = rVar5.d) != null) {
                        if (!list2.contains(1)) {
                            list2 = null;
                        }
                        if (list2 != null) {
                            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("play_type", "date");
                        }
                    }
                    VideoTalkRoomAnchorWidget.this.getRtcManager().a(a.e.e);
                    VideoTalkRoomAnchorWidget.this.getRtcManager().f();
                    VideoTalkRoomAnchorWidget.this.unloadGuestBattleWidget();
                } else if (i4 == 12) {
                    if (VideoTalkRoomAnchorWidget.this.getRtcManager().getI()) {
                        VideoTalkRoomAnchorWidget.this.displayEqualRoom();
                    } else {
                        VideoTalkRoomAnchorWidget.this.getLinkManager().b();
                    }
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite");
                c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.gf;
                l.b(cVar2, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA");
                Boolean value = cVar2.getValue();
                l.b(value, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA.value");
                map2.put("is_camera_allow", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
                long currentTimeMillis = System.currentTimeMillis();
                j = VideoTalkRoomAnchorWidget.this.mStartTime;
                VideoTalkRoomAnchorWidget.this.mStartTime = System.currentTimeMillis();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf((currentTimeMillis - j) / 1000));
                i = VideoTalkRoomAnchorWidget.this.mMaxPcu;
                if (i != 0) {
                    i3 = VideoTalkRoomAnchorWidget.this.mMaxPcu;
                    i2 = i3 - 1;
                } else {
                    i2 = 0;
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("connect_pcu", String.valueOf(i2));
                Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite");
                Object b = VideoTalkRoomAnchorWidget.this.dataCenter.b("data_big_party_support_send_gift_to_linker", false);
                l.b(b, "dataCenter.get(WidgetCon…ND_GIFT_TO_LINKER, false)");
                map3.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("send_gift_scene", "video_audience_multi");
                TalkRoomLogUtils.a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite"), true);
                VideoTalkRoomAnchorWidget.this.logAdminAllowedStatus();
                i a4 = com.bytedance.android.livesdk.log.h.a().a(s.class);
                if (ZeusTransformUtils.instanceOf(a4, t.class) && ((t) ZeusTransformUtils.preCheckCast(a4, t.class, "com.byted.broadcast.lite")).g()) {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("is_continue", "continue");
                }
                z = VideoTalkRoomAnchorWidget.this.mHasSwitched;
                if (z) {
                    str = "null";
                } else {
                    Object b2 = VideoTalkRoomAnchorWidget.this.dataCenter.b("data_room_shoot_way_exact", "null");
                    l.b(b2, "dataCenter.get(\n        …                        )");
                    str = (String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite");
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("shoot_way", str);
                com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_over", (Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(bVar.a), (Integer) null, 4, (Object) null);
                TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
                Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                c<Boolean> cVar3 = com.bytedance.android.livesdk.ao.b.gf;
                l.b(cVar3, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA");
                Boolean value2 = cVar3.getValue();
                l.b(value2, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA.value");
                map4.put("is_camera_allow", ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("shoot_way", "null");
                com.bytedance.android.livesdk.log.h.a().a("anchor_audience_connection_open_success", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
                TalkRoomLogUtils.a(bVar.a, toScene);
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget$switchScene$3
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                LinkSlardarMonitor.a(bVar.a, toScene, th);
                o.a(VideoTalkRoomAnchorWidget.this.context, th);
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateRtcInfo(r rVar) {
        getRtcManager().a(rVar.b);
        getRtcManager().b(rVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayEqualRoom() {
        RoomContext roomContext;
        com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        View findViewById;
        loadGuestBattleWidget();
        View view = this.contentView;
        if (view != null && (findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.cameraroom_layout, "id", "cameraroom_layout"))) != null) {
            findViewById.setVisibility(8);
        }
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        iWindowManager.end();
        Room room = getRoom();
        View view2 = this.contentView;
        l.b(view2, "contentView");
        View findViewById2 = view2.findViewById(ZeusTransformUtils.mapRes(R.id.nine_window_layout, "id", "nine_window_layout"));
        if (findViewById2 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById2, ConstraintLayout.class, "com.byted.broadcast.lite");
            Context context = this.context;
            l.b(context, "context");
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            IWindowManager iWindowManager2 = (IWindowManager) ZeusTransformUtils.preCheckCast(new EqualTalkRoomWindowManager(room, true, constraintLayout, context, aVar, (IWindowManager.CallBack) ZeusTransformUtils.preCheckCast(this, IWindowManager.CallBack.class, "com.byted.broadcast.lite"), this.liveStream), IWindowManager.class, "com.byted.broadcast.lite");
            this.mWindowManager = iWindowManager2;
            if (iWindowManager2 == null) {
                l.c("mWindowManager");
            }
            iWindowManager2.start();
            c<Integer> cVar = com.bytedance.android.livesdk.ao.b.gg;
            l.b(cVar, "LivePluginProperties.VID…_TALK_ROOM_SCENE_SELECTED");
            cVar.setValue(12);
            if (this.mSwitchSceneResponse != null && (roomContext = getRoomContext()) != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null) {
                r rVar = this.mSwitchSceneResponse;
                iVideoTalkRoomSubScene.a(new SwitchSceneWithPlayModeEvent(12, rVar != null ? rVar.d : null));
            }
            getRtcManager().a(a.e.l);
            getRtcManager().f();
            return;
        }
        throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void addAnchorPreView(View preview) {
        l.d(preview, "preview");
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        if (ZeusTransformUtils.instanceOf(iWindowManager, EqualTalkRoomWindowManager.class)) {
            IWindowManager iWindowManager2 = this.mWindowManager;
            if (iWindowManager2 == null) {
                l.c("mWindowManager");
            }
            if (iWindowManager2 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager");
            }
            ((EqualTalkRoomWindowManager) ZeusTransformUtils.preCheckCast(iWindowManager2, EqualTalkRoomWindowManager.class, "com.byted.broadcast.lite")).addAnchorPreview(preview);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void updatePosition(long position) {
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        if (ZeusTransformUtils.instanceOf(iWindowManager, EqualTalkRoomWindowManager.class)) {
            IWindowManager iWindowManager2 = this.mWindowManager;
            if (iWindowManager2 == null) {
                l.c("mWindowManager");
            }
            if (iWindowManager2 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomWindowManager");
            }
            ((EqualTalkRoomWindowManager) ZeusTransformUtils.preCheckCast(iWindowManager2, EqualTalkRoomWindowManager.class, "com.byted.broadcast.lite")).updateLinkerPosition(position);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public void lockPosition(int position, int lockStatus) {
        AnchorLinkManager linkManager = getLinkManager();
        Context context = this.context;
        l.b(context, "context");
        linkManager.a(context, position, lockStatus);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onKickOutSuccess(String toUserId) {
        User a;
        l.d(toUserId, "toUserId");
        super.onKickOutSuccess(toUserId);
        this.mIsKickingOut = false;
        this.mLastKickoutUserId = toUserId;
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_disconnect, "string", "ttlive_live_interact_guest_disconnect");
        Object[] objArr = new Object[1];
        h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar = this.mLinkUserCenter;
        String str = null;
        if (hVar != null) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(hVar.a(toUserId, hVar != null ? hVar.d(toUserId) : null), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && (a = dVar.a()) != null) {
                str = a.getNickName();
            }
        }
        objArr[0] = com.bytedance.android.live.liveinteract.plantform.model.d.b(str);
        au.a(an.a(mapRes, objArr));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onKickOutFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
        super.onKickOutFailed(uid, throwable);
        this.mIsKickingOut = false;
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), throwable, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_kick_out_error, "string", "ttlive_live_interact_list_kick_out_error"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public boolean isEngineOn() {
        return getRtcManager().getI();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onStartSuccess() {
        super.onStartSuccess();
        if (this.mSwitchToScene == 12 || this.mInitScene == 12) {
            displayEqualRoom();
            r rVar = this.mSwitchSceneResponse;
            if (rVar != null) {
                updateRtcInfo(rVar);
            }
            this.mInitScene = 0;
            this.mSwitchToScene = 0;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onLinkTurnOn() {
        SettingKey<LinkAudioInviteGuideConfig> settingKey = LiveConfigSettingKeys.LIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_ANCHOR;
        l.b(settingKey, "LiveConfigSettingKeys.LI…NVITE_GUIDE_CONFIG_ANCHOR");
        if (((LinkAudioInviteGuideConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LinkAudioInviteGuideConfig.class, "com.byted.broadcast.lite")).enabled == 1) {
            IWindowManager iWindowManager = this.mWindowManager;
            if (iWindowManager == null) {
                l.c("mWindowManager");
            }
            iWindowManager.startInviteGuideEffect();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndSuccess() {
        super.onEndSuccess();
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.d dVar = this.mStreamMixer;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onEndFailed(long code, Exception exception) {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("cmd_audience_turn_off_engine", false);
        }
        super.onEndFailed(code, exception);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.d dVar = this.mStreamMixer;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onTalkStateUpdated(String[] linkIds, boolean[] talkStates, int[] talkVolumes) {
        super.onTalkStateUpdated(linkIds, talkStates, talkVolumes);
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        iWindowManager.onTalkStateUpdated(linkIds, talkStates);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onUserJoined(String interactId) {
        l.d(interactId, "interactId");
        super.onUserJoined(interactId);
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        if (iWindowManager != null) {
            iWindowManager.onUserJoin(interactId);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onUserLeaved(String interactId, long reason) {
        super.onUserLeaved(interactId, reason);
        if (interactId != null) {
            this.surfaceViewMap.remove(interactId);
            IWindowManager iWindowManager = this.mWindowManager;
            if (iWindowManager == null) {
                l.c("mWindowManager");
            }
            iWindowManager.onUserLeaved(interactId);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IRtcListener
    public void onError(long code, Exception exception) {
        super.onError(code, exception);
        Logger.e("ttlive_link", "onError: " + exception);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_unrecoverable_error_happened, "string", "ttlive_live_interact_unrecoverable_error_happened"));
    }

    public void onResume() {
        AudioManagerPresenter audioManagerPresenter;
        super.onResume();
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        if (iWindowManager != null) {
            iWindowManager.onResume();
        }
        this.isOnBackground = false;
        if (getRtcManager().getI()) {
            getRtcManager().b();
            getRtcManager().a(false, "onResume");
            this.videoClientFactory.b(false);
            AudioManagerPresenter audioManagerPresenter2 = this.mAudioManager;
            if (audioManagerPresenter2 != null && audioManagerPresenter2.getCurrentSilenceState() == 3 && (audioManagerPresenter = this.mAudioManager) != null) {
                String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                audioManagerPresenter.unSilence(b);
            }
            getLinkUserCenter().h();
        }
    }

    public void onPause() {
        AudioManagerPresenter audioManagerPresenter;
        this.isOnBackground = true;
        if (getRtcManager().getI()) {
            if (!((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).enableCaptureAudioOnBackground(true)) {
                AudioManagerPresenter audioManagerPresenter2 = this.mAudioManager;
                if (audioManagerPresenter2 != null && audioManagerPresenter2.getCurrentSilenceState() == 0 && (audioManagerPresenter = this.mAudioManager) != null) {
                    String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                    l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                    audioManagerPresenter.silence(b, 1);
                }
                getRtcManager().c();
            }
            getLinkUserCenter().g();
        }
        super.onPause();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget
    public void onDestroy() {
        com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        com.bytedance.live.datacontext.IConstantNullable<IVideoTalkRoomSubScene> r2;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
        SwitchSceneWithPlayModeEvent a;
        super.onDestroy();
        this.onlineList.clear();
        this.surfaceViewMap.clear();
        SwitchCameraManager switchCameraManager = this.switchCameraManager;
        if (switchCameraManager != null) {
            switchCameraManager.d();
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.d dVar = this.mStreamMixer;
        if (dVar != null) {
            dVar.a();
        }
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        iWindowManager.end();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        Disposable disposable = this.mDiposable;
        if (disposable == null) {
            l.c("mDiposable");
        }
        disposable.dispose();
        Disposable disposable2 = this.mLogDisposable;
        if (disposable2 == null) {
            l.c("mLogDisposable");
        }
        disposable2.dispose();
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar = this.mInviteAndPermitDialog;
        if (aVar != null && aVar.isShowing()) {
            aVar.dismiss();
        }
        this.dataCenter.a("data_self_is_silenced", false);
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        sendVideoPositionEvent(1);
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("live_type", "video_live");
        RoomContext roomContext = getRoomContext();
        map.put("function_type", (roomContext == null || (r2 = roomContext.r()) == null || (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null || (a = iVideoTalkRoomSubScene2.a()) == null || a.getA() != 12) ? "radio" : "party");
        TalkRoomLogUtils.a(map);
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gf;
        l.b(cVar, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA.value");
        map.put("is_camera_allow", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        map.put("duration", String.valueOf((System.currentTimeMillis() - this.mStartTime) / 1000));
        int i = this.mMaxPcu;
        map.put("connect_pcu", String.valueOf(i != 0 ? i - 1 : 0));
        Object b = this.dataCenter.b("data_big_party_support_send_gift_to_linker", false);
        l.b(b, "dataCenter.get(WidgetCon…ND_GIFT_TO_LINKER, false)");
        map.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        map.put("send_gift_scene", "video_audience_multi");
        TalkRoomLogUtils.a((Map<String, String>) map, true);
        logAdminAllowedStatus();
        i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a2, t.class) && ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).g()) {
            map.put("is_continue", "continue");
        }
        String str = "null";
        if (!this.mHasSwitched) {
            Object b2 = this.dataCenter.b("data_room_shoot_way_exact", "null");
            l.b(b2, "dataCenter.get(\n        …     \"null\"\n            )");
            str = (String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite");
        }
        map.put("shoot_way", str);
        TalkRoomLogUtils.b((Map<String, String>) map, Integer.valueOf(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d()));
        com.bytedance.android.livesdk.log.h.a().a("anchor_audience_connection_over", map, new Object[]{Room.class, s.class});
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(0);
        this.compositeDisposable.dispose();
        RoomContext roomContext2 = getRoomContext();
        if (roomContext2 == null || (r = roomContext2.r()) == null || (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        iVideoTalkRoomSubScene.c();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onSilenceSuccess(String userId) {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        User c;
        l.d(userId, "userId");
        if (l.a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), userId) || (linkUserInfoCenter = getLinkUserInfoCenter()) == null || (c = linkUserInfoCenter.c(userId)) == null) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c.getNickName(), CharSequence.class, "com.byted.broadcast.lite")) || c.getNickName().length() <= 10) {
            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_silence_anchor_tips, "string", "ttlive_video_talk_silence_anchor_tips"), new Object[]{c.getNickName()}));
            return;
        }
        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_silence_anchor_tips, "string", "ttlive_video_talk_silence_anchor_tips"), new Object[]{c.getNickName().subSequence(0, 10).toString() + "..."}));
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onUnSilenceFailed(String toUserId, Throwable e) {
        l.d(toUserId, "toUserId");
        if (ZeusTransformUtils.instanceOf(e, com.bytedance.android.live.base.c_.b.class)) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(e, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter.IView
    public void onUnSilenceSuccess(String userId) {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> linkUserInfoCenter;
        User c;
        l.d(userId, "userId");
        if (l.a(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), userId) || (linkUserInfoCenter = getLinkUserInfoCenter()) == null || (c = linkUserInfoCenter.c(userId)) == null) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c.getNickName(), CharSequence.class, "com.byted.broadcast.lite")) || c.getNickName().length() <= 10) {
            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_unsilence_anchor_tips, "string", "ttlive_video_talk_unsilence_anchor_tips"), new Object[]{c.getNickName()}));
            return;
        }
        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_unsilence_anchor_tips, "string", "ttlive_video_talk_unsilence_anchor_tips"), new Object[]{c.getNickName().subSequence(0, 10).toString() + "..."}));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseAnchorLinkWidget, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveAutoJoin(ca caVar) {
        l.d(caVar, "message");
        super.onReceiveAutoJoin(caVar);
        User user = new User();
        user.setId(caVar.x);
        user.setSecUid(caVar.x);
        com.bytedance.android.live.liveinteract.plantform.model.d dVar = new com.bytedance.android.live.liveinteract.plantform.model.d();
        dVar.a(user);
        permit(dVar);
    }

    public String getUserId(String interactId) {
        User b = getLinkUserCenter().b(interactId);
        if (b == null) {
            return "";
        }
        String id = b.getId();
        l.b(id, "user.id");
        return id;
    }

    public boolean isCameraOpen(String interactId) {
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        return iWindowManager.isCameraOpen(interactId);
    }

    public int getPosition(String interactId) {
        IWindowManager iWindowManager = this.mWindowManager;
        if (iWindowManager == null) {
            l.c("mWindowManager");
        }
        return iWindowManager.getPosition(interactId);
    }

    private final void sendVideoPositionEvent(int mode) {
        this.dataCenter.a("cmd_video_talkroom_state_change", new bc(mode));
    }

    private final void toggleLoading(boolean show) {
        if (show) {
            if (this.mLoadingDialog == null) {
                this.mLoadingDialog = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2).c(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_applying, "string", "ttlive_live_interact_applying")).a();
            }
            j jVar = this.mLoadingDialog;
            if (jVar == null || jVar.isShowing()) {
                return;
            }
            jVar.show();
            return;
        }
        j jVar2 = this.mLoadingDialog;
        if (jVar2 == null || !jVar2.isShowing()) {
            return;
        }
        jVar2.dismiss();
    }

    public void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        if (l.a(dVar != null ? dVar.a() : null, "cmd_video_talk_invite")) {
            User user = (User) ZeusTransformUtils.preCheckCast(dVar.b(), User.class, "com.byted.broadcast.lite");
            if (user != null) {
                AnchorLinkManager linkManager = getLinkManager();
                long id = getRoom().getId();
                l.b(user, "it");
                String id2 = user.getId();
                l.b(id2, "it.id");
                String secUid = user.getSecUid();
                l.b(secUid, "it.secUid");
                linkManager.a(id, id2, secUid, 16);
                String id3 = user.getId();
                l.b(id3, "it.id");
                TalkRoomLogUtils.a("anchor", id3, "card", (Boolean) null, 8, (Object) null);
                return;
            }
            return;
        }
        l.a(dVar != null ? dVar.a() : null, "cmd_video_talk_guest_battle_open_panel");
    }

    public final void continueAnchorLinkmic() {
        getLinkManager().b();
    }

    private final void updateVideoInteractSetting() {
        Boolean bool;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        boolean z = false;
        if (aVar != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_need_restore_video_interact", false), Boolean.class, "com.byted.broadcast.lite")) != null) {
            z = bool.booleanValue();
        }
        if (z) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_INTIMATE_CHAT_USE_NEW_PANEL;
            l.b(settingKey, "LiveSettingKeys.LIVE_INTIMATE_CHAT_USE_NEW_PANEL");
            Object value = settingKey.getValue();
            l.b(value, "LiveSettingKeys.LIVE_INT…_CHAT_USE_NEW_PANEL.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", 4);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", 8);
                jSONObject.put("value", 1);
                jSONArray.put(jSONObject);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("incremental_update", jSONArray);
                ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateSetting(getRoom().getId(), (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((SingleObserver) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), SingleObserver.class, "com.byted.broadcast.lite"));
                com.bytedance.android.live.core.b_.a.c("ttlive_link", "update setting when finish");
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
    public void invalidateSei() {
        getRtcManager().f();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.ui.IWindowManager.CallBack
    public ArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> getOnlineList() {
        return this.onlineList;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService
    public a.g getMixStreamType() {
        RtcManager rtcManager = getRtcManager();
        if (rtcManager != null) {
            return rtcManager.h();
        }
        return null;
    }
}
