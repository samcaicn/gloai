package com.bytedance.android.live.liveinteract.plantform.core;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.WeakReferenceWrapper;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.avframework.livestreamv2.c_.j;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.e_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AnchorRtcManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u0002:\u0002\u0088\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020/J\u0016\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u00020*2\u0006\u0010C\u001a\u00020DJ\u0010\u0010E\u001a\u00020?2\u0006\u0010F\u001a\u00020*H\u0016J\u000e\u0010G\u001a\u00020?2\u0006\u0010H\u001a\u00020\nJ\b\u0010I\u001a\u0004\u0018\u00010JJ\b\u0010K\u001a\u0004\u0018\u00010LJ\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0NJ\b\u0010O\u001a\u0004\u0018\u00010PJ\u001c\u0010Q\u001a\u0004\u0018\u00010\u001a2\b\u0010R\u001a\u0004\u0018\u00010\u001c2\u0006\u0010S\u001a\u00020TH\u0002J\u0006\u0010U\u001a\u00020?J\u0006\u0010\u0017\u001a\u00020\nJ(\u0010V\u001a\u00020*2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020X2\u000e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\\u0018\u00010[H\u0016J\u0018\u0010]\u001a\u00020?2\u0006\u0010^\u001a\u00020\n2\b\b\u0002\u0010_\u001a\u00020*J\u0018\u0010`\u001a\u00020?2\u0006\u0010^\u001a\u00020\n2\b\b\u0002\u0010_\u001a\u00020*J\u000e\u0010a\u001a\u00020?2\u0006\u0010^\u001a\u00020\nJ\u0016\u0010b\u001a\u00020?2\u0006\u0010c\u001a\u00020*2\u0006\u0010^\u001a\u00020\nJ\u0016\u0010d\u001a\u00020?2\u0006\u0010c\u001a\u00020*2\u0006\u0010^\u001a\u00020\nJ\u0016\u0010e\u001a\u00020?2\u0006\u0010c\u001a\u00020*2\u0006\u0010^\u001a\u00020\nJ\u0006\u0010f\u001a\u00020?J2\u0010g\u001a\u00020?2\b\u0010h\u001a\u0004\u0018\u00010\u001a2\u0006\u0010i\u001a\u00020X2\u0006\u0010j\u001a\u00020<2\u000e\u0010k\u001a\n\u0018\u00010lj\u0004\u0018\u0001`mH\u0016J?\u0010n\u001a\u00020?2\b\u0010h\u001a\u0004\u0018\u00010\u001a2\u0006\u0010i\u001a\u00020X2\u0006\u0010j\u001a\u00020<2\u0016\u0010o\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010q0p\"\u0004\u0018\u00010qH\u0016¢\u0006\u0002\u0010rJ\u0006\u0010s\u001a\u00020?J\u0006\u0010t\u001a\u00020?J\u000e\u0010u\u001a\u00020?2\u0006\u0010@\u001a\u00020/J\u0006\u0010v\u001a\u00020?J\u000e\u0010w\u001a\u00020?2\u0006\u0010x\u001a\u00020\u0001J,\u0010y\u001a\u00020?2\b\u0010R\u001a\u0004\u0018\u00010\u001c2\u0006\u0010S\u001a\u00020T2\b\b\u0002\u0010z\u001a\u00020\n2\b\b\u0002\u0010G\u001a\u00020\nJ\u0006\u0010{\u001a\u00020?J\u0006\u0010|\u001a\u00020?J\u0006\u0010}\u001a\u00020?J\u0006\u0010~\u001a\u00020?J\u000f\u0010\u007f\u001a\u00020?2\u0007\u0010\u0080\u0001\u001a\u00020\nJ\u0011\u0010\u0081\u0001\u001a\u00020?2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001J\u0012\u0010\u0084\u0001\u001a\u00020?2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010*J\u0012\u0010\u0086\u0001\u001a\u00020?2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010*R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010(\u001a\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)j\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+`,X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010-\u001a\u0012\u0012\u0004\u0012\u00020/0.j\b\u0012\u0004\u0012\u00020/`0X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0089\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "Lcom/ss/avframework/livestreamv2/core/Client$StreamMixer;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "invocation", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;", "isAnchor", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;Z)V", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "setDataHolder", "(Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "getInvocation", "()Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;", "setInvocation", "(Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;)V", "()Z", "setAnchor", "(Z)V", "isEngineOn", "isEngineStopping", "mClient", "Lcom/ss/avframework/livestreamv2/core/Client;", "mClientFactory", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "mClientListener", "Lcom/ss/avframework/livestreamv2/core/Client$Listener;", "kotlin.jvm.PlatformType", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mConfig", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "mLinkPhoneStateUtils", "Lcom/bytedance/android/live/liveinteract/api/utils/LinkPhoneStateUtils;", "mLiveCore", "Lcom/ss/avframework/livestreamv2/core/LiveCore;", "mRemoteViewMap", "Ljava/util/HashMap;", "", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "mRtcListeners", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcListener;", "Lkotlin/collections/ArrayList;", "mStopTimeOutDisposable", "Lio/reactivex/disposables/Disposable;", "mStreamMixer", "mTimeOutDisposable", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "rtcHandler", "Landroid/os/Handler;", "startTs", "", "stopTs", "addRtcListener", "", "listener", "addSeiField", "key", "jsonObject", "Lorg/json/JSONObject;", "changeAnchorParam", "message", "enableAllRemoteRender", "enableRemoteRender", "getConfig", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config;", "getMixStreamType", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$MixStreamType;", "getRemoteViewMap", "", "getVendor", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$Vendor;", "initEngine", "clientFactory", "configInvocation", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcConfigInvocation;", "invalidateSei", "mixStream", "width", "", "height", "regions", "", "Lcom/ss/avframework/livestreamv2/core/interact/model/Region;", "muteAllRemoteAudioStreams", "mute", "reason", "muteAllRemoteVideoStreams", "muteLocalVideo", "muteRemoteAudio", "interactId", "muteRemoteAudioStream", "muteRemoteVideo", "onDestroy", "onError", "client", "type", "code", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onInfo", "params", "", "", "(Lcom/ss/avframework/livestreamv2/core/Client;IJ[Ljava/lang/Object;)V", "onPause", "onResume", "removeRtcListener", "removeRtcListenerCallbacks", "setStreamMixer", "streamMixer", "startEngine", "needPushStream", "startInteract", "startPushData", "startPushStream", "stopEngine", "switchAudio", "enable", "switchInteractMode", "interactMode", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$InteractMode;", "updateLiveCoreParams", "liveCoreExtInfo", "updateRtcExtInfo", "rtcExtInfo", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorRtcManager implements IRtcManager, b.g {
    private com.ss.avframework.livestreamv2.c_.b b;
    private j c;
    private ArrayList<IRtcListener> d;
    private CompositeDisposable e;
    private Disposable f;
    private Disposable g;
    private final Handler h;
    private boolean i;
    private com.bytedance.android.live.liveinteract.api.c_.b j;
    private boolean k;
    private long l;
    private long m;
    private final b.e n;
    private com.bytedance.android.livesdk.chatroom.g_.e o;
    private com.ss.avframework.livestreamv2.c_.b_.e_.b p;
    private b.g q;
    private HashMap<String, View> r;
    private Room s;
    private com.bytedance.android.live.linkpk.a t;
    private IRtcInvocation u;
    private boolean v;
    public static final a a = new a(null);
    private static final String w = w;
    private static final String w = w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LinkSlardarMonitor.b(AnchorRtcManager.this.getT());
            Iterator it = AnchorRtcManager.this.d.iterator();
            while (it.hasNext()) {
                IRtcListener iRtcListener = (IRtcListener) ZeusTransformUtils.preCheckCast(it.next(), IRtcListener.class, "com.byted.broadcast.lite");
                if (iRtcListener != null) {
                    iRtcListener.onStartFailed(10001L, (Exception) ZeusTransformUtils.preCheckCast(new IllegalStateException("start time out"), Exception.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* compiled from: AnchorRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<Long> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
            l.b(h, "LinkInRoomDataHolder.inst()");
            LinkSlardarMonitor.d((com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(h, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite"));
        }
    }

    public AnchorRtcManager(Room room, com.bytedance.android.live.linkpk.a aVar, IRtcInvocation iRtcInvocation, boolean z) {
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        IRtcInvocation iRtcInvocation2 = (IRtcInvocation) ZeusTransformUtils.wrapperContextForParams(iRtcInvocation, IRtcInvocation.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        l.d(aVar2, "dataHolder");
        this.s = room;
        this.t = aVar2;
        this.u = iRtcInvocation2;
        this.v = z;
        this.d = new ArrayList<>();
        this.e = new CompositeDisposable();
        this.h = new Handler();
        this.j = new com.bytedance.android.live.liveinteract.api.c_.b();
        this.n = (b.e) ZeusTransformUtils.preCheckCast(WeakReferenceWrapper.wrap((b.e) ZeusTransformUtils.preCheckCast(this, b.e.class, "com.byted.broadcast.lite")), b.e.class, "com.byted.broadcast.lite");
        this.r = new HashMap<>();
    }

    public static final /* synthetic */ void a(AnchorRtcManager anchorRtcManager, com.ss.avframework.livestreamv2.c_.b bVar) {
        anchorRtcManager.b = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
    }

    /* renamed from: j, reason: from getter */
    public final com.bytedance.android.live.linkpk.a getT() {
        return this.t;
    }

    /* compiled from: AnchorRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager$Companion;", "", "()V", "START_CRASH_ERROR", "", "TAG", "", "TIMEOUT_ERROR", "logGuest", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a() {
            if (AVLog.c() != null) {
                return;
            }
            AVLog.b((AVLog.a) ZeusTransformUtils.preCheckCast(new C0004a(com.bytedance.android.livesdk.log.j.b(), com.bytedance.android.livesdk.u.a.b.c.n), AVLog.a.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: AnchorRtcManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager$Companion$logGuest$1", "Lcom/ss/avframework/utils/AVLog$ILogFilter;", "print", "", "level", "", "sdktag", "", "event", "sdkmsg", "throwable", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.d$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0004a implements AVLog.a {
            final /* synthetic */ com.bytedance.android.livesdk.log.j a;
            final /* synthetic */ String b;

            C0004a(com.bytedance.android.livesdk.log.j jVar, String str) {
                this.a = jVar;
                this.b = str;
            }

            public void a(int i, String str, String str2, Throwable th) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("sdktag", str);
                    jSONObject.put("sdkmsg", str2);
                    if (th != null) {
                        jSONObject.put("throwable", th);
                    }
                    switch (i) {
                        case 2:
                        case 3:
                            this.a.b(this.b, jSONObject);
                            return;
                        case 4:
                            this.a.a(this.b, jSONObject);
                            return;
                        case 5:
                            this.a.d(this.b, jSONObject);
                            return;
                        case 6:
                        case 7:
                            this.a.c(this.b, jSONObject);
                            return;
                        default:
                            return;
                    }
                } catch (JSONException e) {
                    Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                    map.put("errtag", e.getClass());
                    map.put("AVLog.ILogFilter", e.getMessage());
                    this.a.c(AnchorRtcManager.w, map);
                }
            }
        }
    }

    public static /* synthetic */ void a(AnchorRtcManager anchorRtcManager, com.bytedance.android.livesdk.chatroom.g_.e eVar, IRtcConfigInvocation iRtcConfigInvocation, boolean z, boolean z2, int i, Object obj) {
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        IRtcConfigInvocation iRtcConfigInvocation2 = (IRtcConfigInvocation) ZeusTransformUtils.wrapperContextForParams(iRtcConfigInvocation, IRtcConfigInvocation.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        anchorRtcManager.a(eVar2, iRtcConfigInvocation2, z, z2);
    }

    public final void a(com.bytedance.android.livesdk.chatroom.g_.e eVar, IRtcConfigInvocation iRtcConfigInvocation, boolean z, boolean z2) {
        com.ss.avframework.livestreamv2.c_.b bVar;
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        IRtcConfigInvocation iRtcConfigInvocation2 = (IRtcConfigInvocation) ZeusTransformUtils.wrapperContextForParams(iRtcConfigInvocation, IRtcConfigInvocation.class, "com.byted.broadcast.lite");
        l.d(iRtcConfigInvocation2, "configInvocation");
        if (getI()) {
            com.bytedance.android.live.core.b_.a.e("ttlive_interact", "rtc already start.");
            return;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.t.d(), CharSequence.class, "com.byted.broadcast.lite"))) {
            Iterator<IRtcListener> it = this.d.iterator();
            while (it.hasNext()) {
                IRtcListener iRtcListener = (IRtcListener) ZeusTransformUtils.preCheckCast(it.next(), IRtcListener.class, "com.byted.broadcast.lite");
                if (iRtcListener != null) {
                    iRtcListener.onStartFailed(-1L, (Exception) ZeusTransformUtils.preCheckCast(new IllegalStateException("rtc_ext_info is empty"), Exception.class, "com.byted.broadcast.lite"));
                }
            }
            return;
        }
        LinkSlardarMonitor.a(this.t);
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_TURN_ON_OPT_ENABLE;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_TURN_ON_OPT_ENABLE");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…_TURN_ON_OPT_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.f = Observable.timer(15L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        }
        this.l = System.currentTimeMillis();
        try {
            if (!this.v) {
                a.a();
            }
            this.c = eVar2 != null ? eVar2.d() : null;
            com.ss.avframework.livestreamv2.c_.b a2 = a(eVar2, iRtcConfigInvocation2);
            this.b = a2;
            if (a2 != null) {
                a2.a(this.n);
            }
            IRtcInvocation iRtcInvocation = this.u;
            if (iRtcInvocation != null) {
                iRtcInvocation.beforeStartEngine();
            }
            if (!z2 && (bVar = this.b) != null) {
                bVar.d(z2);
            }
            if (z) {
                com.ss.avframework.livestreamv2.c_.b bVar2 = this.b;
                if (bVar2 != null) {
                    bVar2.a();
                }
            } else {
                com.ss.avframework.livestreamv2.c_.b bVar3 = this.b;
                if (bVar3 != null) {
                    bVar3.b();
                }
            }
            this.j.a(this.b);
            this.i = true;
        } catch (Exception e2) {
            Disposable disposable2 = this.f;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            com.bytedance.android.live.liveinteract.api.c_.c.a("start_crash", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            Iterator<IRtcListener> it2 = this.d.iterator();
            while (it2.hasNext()) {
                IRtcListener iRtcListener2 = (IRtcListener) ZeusTransformUtils.preCheckCast(it2.next(), IRtcListener.class, "com.byted.broadcast.lite");
                if (iRtcListener2 != null) {
                    iRtcListener2.onStartFailed(10002L, e2);
                }
            }
        }
    }

    public final void a(IRtcListener iRtcListener) {
        IRtcListener iRtcListener2 = (IRtcListener) ZeusTransformUtils.wrapperContextForParams(iRtcListener, IRtcListener.class, "com.byted.broadcast.lite");
        l.d(iRtcListener2, "listener");
        if (this.d.contains(iRtcListener2)) {
            return;
        }
        this.d.add(iRtcListener2);
    }

    public final void b(IRtcListener iRtcListener) {
        IRtcListener iRtcListener2 = (IRtcListener) ZeusTransformUtils.wrapperContextForParams(iRtcListener, IRtcListener.class, "com.byted.broadcast.lite");
        l.d(iRtcListener2, "listener");
        this.d.remove(iRtcListener2);
    }

    public final Map<String, View> a() {
        return (Map) ZeusTransformUtils.preCheckCast(this.r, Map.class, "com.byted.broadcast.lite");
    }

    public final void a(String str) {
        com.ss.avframework.livestreamv2.c_.b bVar;
        if (str != null) {
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? str : null) != null) {
                com.bytedance.android.live.core.b_.a.d(w, "updateLiveCoreExtInfo " + str);
                LinkSlardarMonitor.f(str);
                SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_VOICE_INTERACT_DYNAMIC_RESOLUTION_ENABLE;
                l.b(settingKey, "LiveConfigSettingKeys.LI…DYNAMIC_RESOLUTION_ENABLE");
                Object value = settingKey.getValue();
                l.b(value, "LiveConfigSettingKeys.LI…C_RESOLUTION_ENABLE.value");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (bVar = this.b) == null) {
                    return;
                }
                bVar.b(str);
            }
        }
    }

    public final void b(String str) {
        com.ss.avframework.livestreamv2.c_.b bVar;
        if (str != null) {
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? str : null) != null) {
                com.bytedance.android.live.core.b_.a.d(w, "updateRtcExtInfo " + str);
                LinkSlardarMonitor.g(str);
                SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_VOICE_INTERACT_DYNAMIC_RESOLUTION_ENABLE;
                l.b(settingKey, "LiveConfigSettingKeys.LI…DYNAMIC_RESOLUTION_ENABLE");
                Object value = settingKey.getValue();
                l.b(value, "LiveConfigSettingKeys.LI…C_RESOLUTION_ENABLE.value");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (bVar = this.b) == null) {
                    return;
                }
                bVar.a(str);
            }
        }
    }

    public final void a(a.e eVar) {
        l.d(eVar, "interactMode");
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.a(eVar);
        }
    }

    public final void b() {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.c();
        }
    }

    public final void c() {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.d();
        }
    }

    public final void a(String str, JSONObject jSONObject) {
        l.d(str, "key");
        l.d(jSONObject, "jsonObject");
        j jVar = this.c;
        if (jVar != null) {
            jVar.a(str, jSONObject, 1, false, false);
        }
    }

    public final void d() {
        this.i = false;
        LinkSlardarMonitor.c(this.t);
        IRtcInvocation iRtcInvocation = this.u;
        if (iRtcInvocation != null) {
            iRtcInvocation.beforeEndEngine();
        }
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.e();
        }
        com.ss.avframework.livestreamv2.c_.b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.f();
        }
        this.k = true;
        this.m = System.currentTimeMillis();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = Observable.timer(10L, TimeUnit.SECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite"));
        this.j.a();
        Disposable disposable2 = this.f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void e() {
        if (this.i) {
            a(true);
            LinkSlardarMonitor.a(this.t, true, "onResume");
        }
    }

    public final void f() {
        if (this.i) {
            a(false);
            LinkSlardarMonitor.a(this.t, false, "onPause");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcManager
    public void c(String str) {
        l.d(str, "message");
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.c(str);
        }
    }

    public final void a(String str, boolean z) {
        l.d(str, "interactId");
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.a(str, z);
        }
        com.ss.avframework.livestreamv2.c_.b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.g();
        }
    }

    public final void g() {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.g();
        }
    }

    /* renamed from: h, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    public final void a(boolean z) {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.a(z);
        }
        LinkSlardarMonitor.a(this.t, z, "execute");
    }

    public final void b(boolean z) {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.d(z);
        }
    }

    public final com.ss.avframework.livestreamv2.c_.b_.e_.a i() {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            return bVar.j();
        }
        return null;
    }

    /* compiled from: AnchorRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements Runnable {
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ Object[] d;

        c(int i, long j, Object[] objArr) {
            this.b = i;
            this.c = j;
            this.d = objArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            int i2;
            int i3;
            int i4;
            switch (this.b) {
                case 1:
                    Iterator it = AnchorRtcManager.this.d.iterator();
                    while (it.hasNext()) {
                        IRtcListener iRtcListener = (IRtcListener) ZeusTransformUtils.preCheckCast(it.next(), IRtcListener.class, "com.byted.broadcast.lite");
                        if (iRtcListener != null) {
                            iRtcListener.onStreamDelay(this.c);
                        }
                    }
                    return;
                case 2:
                    Iterator it2 = AnchorRtcManager.this.d.iterator();
                    while (it2.hasNext()) {
                        IRtcListener iRtcListener2 = (IRtcListener) ZeusTransformUtils.preCheckCast(it2.next(), IRtcListener.class, "com.byted.broadcast.lite");
                        if (iRtcListener2 != null) {
                            long j = this.c;
                            if (this.d[0] == null) {
                                throw new u("null cannot be cast to non-null type kotlin.Int");
                            }
                            iRtcListener2.onPushStreamQuality(j, ((Integer) ZeusTransformUtils.preCheckCast(r5, Integer.class, "com.byted.broadcast.lite")).intValue());
                        }
                    }
                    return;
                case 3:
                case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                case 13:
                default:
                    return;
                case 4:
                    LinkSlardarMonitor.a(AnchorRtcManager.this.getT(), AnchorRtcManager.this.l, false, 4, (Object) null);
                    Disposable disposable = AnchorRtcManager.this.f;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    Iterator it3 = AnchorRtcManager.this.d.iterator();
                    while (it3.hasNext()) {
                        IRtcListener iRtcListener3 = (IRtcListener) ZeusTransformUtils.preCheckCast(it3.next(), IRtcListener.class, "com.byted.broadcast.lite");
                        if (iRtcListener3 != null) {
                            iRtcListener3.onStartSuccess();
                        }
                    }
                    return;
                case 5:
                    com.ss.avframework.livestreamv2.c_.b bVar = AnchorRtcManager.this.b;
                    if (bVar != null) {
                        bVar.a((b.e) null);
                    }
                    AnchorRtcManager.a(AnchorRtcManager.this, (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.preCheckCast((Object) null, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite"));
                    AnchorRtcManager.this.k = false;
                    LinkSlardarMonitor.a(AnchorRtcManager.this.getT(), AnchorRtcManager.this.m);
                    AnchorRtcManager.this.m = 0L;
                    Disposable disposable2 = AnchorRtcManager.this.g;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    Iterator it4 = AnchorRtcManager.this.d.iterator();
                    while (it4.hasNext()) {
                        IRtcListener iRtcListener4 = (IRtcListener) ZeusTransformUtils.preCheckCast(it4.next(), IRtcListener.class, "com.byted.broadcast.lite");
                        if (iRtcListener4 != null) {
                            iRtcListener4.onEndSuccess();
                        }
                    }
                    return;
                case 6:
                    Iterator it5 = AnchorRtcManager.this.d.iterator();
                    while (it5.hasNext()) {
                        IRtcListener iRtcListener5 = (IRtcListener) ZeusTransformUtils.preCheckCast(it5.next(), IRtcListener.class, "com.byted.broadcast.lite");
                        if (iRtcListener5 != null) {
                            Object obj = this.d[0];
                            if (obj == null) {
                                throw new u("null cannot be cast to non-null type kotlin.String");
                            }
                            iRtcListener5.onWarn((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
                        }
                    }
                    return;
                case 7:
                    Object obj2 = this.d[0];
                    if (obj2 != null) {
                        LinkSlardarMonitor.b(obj2.toString(), AnchorRtcManager.this.getT());
                    }
                    Iterator it6 = AnchorRtcManager.this.d.iterator();
                    while (it6.hasNext()) {
                        IRtcListener iRtcListener6 = (IRtcListener) ZeusTransformUtils.preCheckCast(it6.next(), IRtcListener.class, "com.byted.broadcast.lite");
                        if (iRtcListener6 != null) {
                            Object obj3 = this.d[0];
                            if (obj3 == null) {
                                throw new u("null cannot be cast to non-null type kotlin.String");
                            }
                            iRtcListener6.onUserJoined((String) ZeusTransformUtils.preCheckCast(obj3, String.class, "com.byted.broadcast.lite"));
                        }
                    }
                    return;
                case 8:
                    Object obj4 = this.d[0];
                    if (obj4 != null) {
                        LinkSlardarMonitor.a(obj4.toString(), AnchorRtcManager.this.getT());
                    }
                    HashMap hashMap = AnchorRtcManager.this.r;
                    Object obj5 = this.d[0];
                    if (obj5 != null) {
                        hashMap.remove((String) ZeusTransformUtils.preCheckCast(obj5, String.class, "com.byted.broadcast.lite"));
                        Iterator it7 = AnchorRtcManager.this.d.iterator();
                        while (it7.hasNext()) {
                            IRtcListener iRtcListener7 = (IRtcListener) ZeusTransformUtils.preCheckCast(it7.next(), IRtcListener.class, "com.byted.broadcast.lite");
                            if (iRtcListener7 != null) {
                                Object obj6 = this.d[0];
                                if (obj6 == null) {
                                    throw new u("null cannot be cast to non-null type kotlin.String");
                                }
                                iRtcListener7.onUserLeaved((String) ZeusTransformUtils.preCheckCast(obj6, String.class, "com.byted.broadcast.lite"), this.c);
                            }
                        }
                        return;
                    }
                    throw new u("null cannot be cast to non-null type kotlin.String");
                case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                    Iterator it8 = AnchorRtcManager.this.d.iterator();
                    while (it8.hasNext()) {
                        IRtcListener iRtcListener8 = (IRtcListener) ZeusTransformUtils.preCheckCast(it8.next(), IRtcListener.class, "com.byted.broadcast.lite");
                        if (iRtcListener8 != null) {
                            Object[] objArr = this.d;
                            Object obj7 = objArr[0];
                            if (!(obj7 instanceof String[])) {
                                obj7 = null;
                            }
                            String[] strArr = (String[]) obj7;
                            Object obj8 = objArr[1];
                            if (!(obj8 instanceof boolean[])) {
                                obj8 = null;
                            }
                            boolean[] zArr = (boolean[]) obj8;
                            Object obj9 = objArr[2];
                            if (!(obj9 instanceof int[])) {
                                obj9 = null;
                            }
                            iRtcListener8.onTalkStateUpdated(strArr, zArr, (int[]) obj9);
                        }
                    }
                    return;
                case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                    Object obj10 = this.d[0];
                    String obj11 = obj10 != null ? obj10.toString() : null;
                    if (obj11 != null) {
                        LinkSlardarMonitor.b(obj11, AnchorRtcManager.this.getT(), AnchorRtcManager.this.l);
                        AnchorRtcManager.this.l = 0L;
                        Iterator it9 = AnchorRtcManager.this.d.iterator();
                        while (it9.hasNext()) {
                            IRtcListener iRtcListener9 = (IRtcListener) ZeusTransformUtils.preCheckCast(it9.next(), IRtcListener.class, "com.byted.broadcast.lite");
                            if (iRtcListener9 != null) {
                                iRtcListener9.onFirstRemoteAudioFrame(obj11);
                            }
                        }
                        return;
                    }
                    return;
                case 11:
                    Object obj12 = this.d[0];
                    if (obj12 != null) {
                        LinkSlardarMonitor.a(obj12.toString(), AnchorRtcManager.this.getT(), AnchorRtcManager.this.l);
                        AnchorRtcManager.this.l = 0L;
                    }
                    Object[] objArr2 = this.d;
                    if (objArr2.length > 4) {
                        Object obj13 = objArr2[3];
                        if (obj13 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        i = ((Integer) ZeusTransformUtils.preCheckCast(obj13, Integer.class, "com.byted.broadcast.lite")).intValue();
                        Object obj14 = this.d[4];
                        if (obj14 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        i2 = ((Integer) ZeusTransformUtils.preCheckCast(obj14, Integer.class, "com.byted.broadcast.lite")).intValue();
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    if (ZeusTransformUtils.instanceOf(this.d[1], SurfaceView.class)) {
                        Map map = (Map) ZeusTransformUtils.preCheckCast(AnchorRtcManager.this.r, Map.class, "com.byted.broadcast.lite");
                        Object obj15 = this.d[0];
                        if (obj15 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.String");
                        }
                        String str = (String) ZeusTransformUtils.preCheckCast(obj15, String.class, "com.byted.broadcast.lite");
                        Object obj16 = this.d[1];
                        if (obj16 != null) {
                            map.put(str, (SurfaceView) ZeusTransformUtils.preCheckCast(obj16, SurfaceView.class, "com.byted.broadcast.lite"));
                            Iterator it10 = AnchorRtcManager.this.d.iterator();
                            while (it10.hasNext()) {
                                IRtcListener iRtcListener10 = (IRtcListener) ZeusTransformUtils.preCheckCast(it10.next(), IRtcListener.class, "com.byted.broadcast.lite");
                                if (iRtcListener10 != null) {
                                    Object obj17 = this.d[0];
                                    if (!ZeusTransformUtils.instanceOf(obj17, String.class)) {
                                        obj17 = null;
                                    }
                                    String str2 = (String) ZeusTransformUtils.preCheckCast(obj17, String.class, "com.byted.broadcast.lite");
                                    Object obj18 = this.d[1];
                                    if (!ZeusTransformUtils.instanceOf(obj18, SurfaceView.class)) {
                                        obj18 = null;
                                    }
                                    iRtcListener10.onFirstRemoteVideoFrame(str2, (SurfaceView) ZeusTransformUtils.preCheckCast(obj18, SurfaceView.class, "com.byted.broadcast.lite"), i, i2);
                                }
                            }
                            return;
                        }
                        throw new u("null cannot be cast to non-null type android.view.SurfaceView");
                    }
                    if (ZeusTransformUtils.instanceOf(this.d[1], TextureView.class)) {
                        Map map2 = (Map) ZeusTransformUtils.preCheckCast(AnchorRtcManager.this.r, Map.class, "com.byted.broadcast.lite");
                        Object obj19 = this.d[0];
                        if (obj19 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.String");
                        }
                        String str3 = (String) ZeusTransformUtils.preCheckCast(obj19, String.class, "com.byted.broadcast.lite");
                        Object obj20 = this.d[1];
                        if (obj20 != null) {
                            map2.put(str3, (TextureView) ZeusTransformUtils.preCheckCast(obj20, TextureView.class, "com.byted.broadcast.lite"));
                            Iterator it11 = AnchorRtcManager.this.d.iterator();
                            while (it11.hasNext()) {
                                IRtcListener iRtcListener11 = (IRtcListener) ZeusTransformUtils.preCheckCast(it11.next(), IRtcListener.class, "com.byted.broadcast.lite");
                                if (iRtcListener11 != null) {
                                    Object obj21 = this.d[0];
                                    if (!ZeusTransformUtils.instanceOf(obj21, String.class)) {
                                        obj21 = null;
                                    }
                                    String str4 = (String) ZeusTransformUtils.preCheckCast(obj21, String.class, "com.byted.broadcast.lite");
                                    Object obj22 = this.d[1];
                                    if (!ZeusTransformUtils.instanceOf(obj22, TextureView.class)) {
                                        obj22 = null;
                                    }
                                    iRtcListener11.onFirstRemoteVideoFrame(str4, (TextureView) ZeusTransformUtils.preCheckCast(obj22, TextureView.class, "com.byted.broadcast.lite"), i, i2);
                                }
                            }
                            return;
                        }
                        throw new u("null cannot be cast to non-null type android.view.TextureView");
                    }
                    return;
                case 14:
                    if (this.d[0] != null) {
                        AnchorRtcManager.this.l = 0L;
                    }
                    Object[] objArr3 = this.d;
                    if (objArr3.length > 5) {
                        Object obj23 = objArr3[4];
                        if (obj23 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        i3 = ((Integer) ZeusTransformUtils.preCheckCast(obj23, Integer.class, "com.byted.broadcast.lite")).intValue();
                        Object obj24 = this.d[5];
                        if (obj24 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        i4 = ((Integer) ZeusTransformUtils.preCheckCast(obj24, Integer.class, "com.byted.broadcast.lite")).intValue();
                    } else {
                        i3 = 0;
                        i4 = 0;
                    }
                    if (ZeusTransformUtils.instanceOf(this.d[1], SurfaceView.class)) {
                        Iterator it12 = AnchorRtcManager.this.d.iterator();
                        while (it12.hasNext()) {
                            IRtcListener iRtcListener12 = (IRtcListener) ZeusTransformUtils.preCheckCast(it12.next(), IRtcListener.class, "com.byted.broadcast.lite");
                            if (iRtcListener12 != null) {
                                Object obj25 = this.d[0];
                                if (!ZeusTransformUtils.instanceOf(obj25, String.class)) {
                                    obj25 = null;
                                }
                                String str5 = (String) ZeusTransformUtils.preCheckCast(obj25, String.class, "com.byted.broadcast.lite");
                                Object obj26 = this.d[1];
                                if (!ZeusTransformUtils.instanceOf(obj26, SurfaceView.class)) {
                                    obj26 = null;
                                }
                                iRtcListener12.onFirstRemoteVideoFrameRender(str5, (SurfaceView) ZeusTransformUtils.preCheckCast(obj26, SurfaceView.class, "com.byted.broadcast.lite"), i3, i4);
                            }
                        }
                        return;
                    }
                    if (ZeusTransformUtils.instanceOf(this.d[1], TextureView.class)) {
                        Iterator it13 = AnchorRtcManager.this.d.iterator();
                        while (it13.hasNext()) {
                            IRtcListener iRtcListener13 = (IRtcListener) ZeusTransformUtils.preCheckCast(it13.next(), IRtcListener.class, "com.byted.broadcast.lite");
                            if (iRtcListener13 != null) {
                                Object obj27 = this.d[0];
                                if (!ZeusTransformUtils.instanceOf(obj27, String.class)) {
                                    obj27 = null;
                                }
                                String str6 = (String) ZeusTransformUtils.preCheckCast(obj27, String.class, "com.byted.broadcast.lite");
                                Object obj28 = this.d[1];
                                if (!ZeusTransformUtils.instanceOf(obj28, TextureView.class)) {
                                    obj28 = null;
                                }
                                iRtcListener13.onFirstRemoteVideoFrameRender(str6, (TextureView) ZeusTransformUtils.preCheckCast(obj28, TextureView.class, "com.byted.broadcast.lite"), i3, i4);
                            }
                        }
                        return;
                    }
                    return;
                case 15:
                    Object obj29 = this.d[0];
                    if (!ZeusTransformUtils.instanceOf(obj29, String.class)) {
                        obj29 = null;
                    }
                    String str7 = (String) ZeusTransformUtils.preCheckCast(obj29, String.class, "com.byted.broadcast.lite");
                    if (str7 != null) {
                        com.bytedance.android.live.linkpk.a t = AnchorRtcManager.this.getT();
                        Object obj30 = this.d[1];
                        if (!ZeusTransformUtils.instanceOf(obj30, Boolean.class)) {
                            obj30 = null;
                        }
                        LinkSlardarMonitor.a(str7, t, (Boolean) ZeusTransformUtils.preCheckCast(obj30, Boolean.class, "com.byted.broadcast.lite"));
                        Iterator it14 = AnchorRtcManager.this.d.iterator();
                        while (it14.hasNext()) {
                            IRtcListener iRtcListener14 = (IRtcListener) ZeusTransformUtils.preCheckCast(it14.next(), IRtcListener.class, "com.byted.broadcast.lite");
                            if (iRtcListener14 != null) {
                                Object obj31 = this.d[1];
                                if (!ZeusTransformUtils.instanceOf(obj31, Boolean.class)) {
                                    obj31 = null;
                                }
                                iRtcListener14.onRemoteVideoMute(str7, (Boolean) ZeusTransformUtils.preCheckCast(obj31, Boolean.class, "com.byted.broadcast.lite"));
                            }
                        }
                        return;
                    }
                    return;
                case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                    Object obj32 = this.d[0];
                    if (!ZeusTransformUtils.instanceOf(obj32, String.class)) {
                        obj32 = null;
                    }
                    String str8 = (String) ZeusTransformUtils.preCheckCast(obj32, String.class, "com.byted.broadcast.lite");
                    if (str8 != null) {
                        com.bytedance.android.live.linkpk.a t2 = AnchorRtcManager.this.getT();
                        Object obj33 = this.d[1];
                        if (!ZeusTransformUtils.instanceOf(obj33, Boolean.class)) {
                            obj33 = null;
                        }
                        LinkSlardarMonitor.b(str8, t2, (Boolean) ZeusTransformUtils.preCheckCast(obj33, Boolean.class, "com.byted.broadcast.lite"));
                        Iterator it15 = AnchorRtcManager.this.d.iterator();
                        while (it15.hasNext()) {
                            IRtcListener iRtcListener15 = (IRtcListener) ZeusTransformUtils.preCheckCast(it15.next(), IRtcListener.class, "com.byted.broadcast.lite");
                            if (iRtcListener15 != null) {
                                Object obj34 = this.d[1];
                                if (!ZeusTransformUtils.instanceOf(obj34, Boolean.class)) {
                                    obj34 = null;
                                }
                                iRtcListener15.onRemoteAudioMute(str8, (Boolean) ZeusTransformUtils.preCheckCast(obj34, Boolean.class, "com.byted.broadcast.lite"));
                            }
                        }
                        return;
                    }
                    return;
            }
        }
    }

    public void a(com.ss.avframework.livestreamv2.c_.b bVar, int i, long j, Object... objArr) {
        l.d(objArr, "params");
        this.h.post((Runnable) ZeusTransformUtils.preCheckCast(new c(i, j, objArr), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AnchorRtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements Runnable {
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ Exception d;

        b(int i, long j, Exception exc) {
            this.b = i;
            this.c = j;
            this.d = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.b;
            if (i == -3) {
                long j = this.c;
                Exception exc = this.d;
                LinkSlardarMonitor.c(j, exc != null ? exc.getMessage() : null, AnchorRtcManager.this.getT());
                Iterator it = AnchorRtcManager.this.d.iterator();
                while (it.hasNext()) {
                    IRtcListener iRtcListener = (IRtcListener) ZeusTransformUtils.preCheckCast(it.next(), IRtcListener.class, "com.byted.broadcast.lite");
                    if (iRtcListener != null) {
                        iRtcListener.onError(this.c, this.d);
                    }
                }
                return;
            }
            if (i == -2) {
                Disposable disposable = AnchorRtcManager.this.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                long j2 = this.c;
                Exception exc2 = this.d;
                LinkSlardarMonitor.b(j2, exc2 != null ? exc2.getMessage() : null, AnchorRtcManager.this.getT());
                Iterator it2 = AnchorRtcManager.this.d.iterator();
                while (it2.hasNext()) {
                    IRtcListener iRtcListener2 = (IRtcListener) ZeusTransformUtils.preCheckCast(it2.next(), IRtcListener.class, "com.byted.broadcast.lite");
                    if (iRtcListener2 != null) {
                        iRtcListener2.onEndFailed(this.c, this.d);
                    }
                }
                AnchorRtcManager.this.k = false;
                return;
            }
            if (i != -1) {
                return;
            }
            Disposable disposable2 = AnchorRtcManager.this.f;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            long j3 = this.c;
            Exception exc3 = this.d;
            LinkSlardarMonitor.a(j3, exc3 != null ? exc3.getMessage() : null, AnchorRtcManager.this.getT());
            Iterator it3 = AnchorRtcManager.this.d.iterator();
            while (it3.hasNext()) {
                IRtcListener iRtcListener3 = (IRtcListener) ZeusTransformUtils.preCheckCast(it3.next(), IRtcListener.class, "com.byted.broadcast.lite");
                if (iRtcListener3 != null) {
                    iRtcListener3.onStartFailed(this.c, this.d);
                }
            }
        }
    }

    public void a(com.ss.avframework.livestreamv2.c_.b bVar, int i, long j, Exception exc) {
        this.h.post((Runnable) ZeusTransformUtils.preCheckCast(new b(i, j, exc), Runnable.class, "com.byted.broadcast.lite"));
    }

    private final com.ss.avframework.livestreamv2.c_.b a(com.bytedance.android.livesdk.chatroom.g_.e eVar, IRtcConfigInvocation iRtcConfigInvocation) {
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        IRtcConfigInvocation iRtcConfigInvocation2 = (IRtcConfigInvocation) ZeusTransformUtils.wrapperContextForParams(iRtcConfigInvocation, IRtcConfigInvocation.class, "com.byted.broadcast.lite");
        this.o = eVar2;
        com.ss.avframework.livestreamv2.c_.b_.e_.b bVar = new com.ss.avframework.livestreamv2.c_.b_.e_.b();
        com.ss.avframework.livestreamv2.c_.b_.e_.a e2 = bVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).g(this.t.d()).c(5).e(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_stream_project_key, "string", "ttlive_stream_project_key")));
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        com.ss.avframework.livestreamv2.c_.b_.e_.a a3 = e2.f(((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).getChannel()).a(String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId()));
        IService a4 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a4, "ServiceManager.getServic…IHostContext::class.java)");
        com.ss.avframework.livestreamv2.c_.b_.e_.a b2 = a3.b(((IHostContext) ZeusTransformUtils.preCheckCast(a4, IHostContext.class, "com.byted.broadcast.lite")).getVersionCode());
        IService a5 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a5, "ServiceManager.getServic…IHostContext::class.java)");
        b2.c(String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(a5, IHostContext.class, "com.byted.broadcast.lite")).getUpdateVersionCode()));
        IService a6 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a6, "ServiceManager.getServic…IHostContext::class.java)");
        if (((IHostContext) ZeusTransformUtils.preCheckCast(a6, IHostContext.class, "com.byted.broadcast.lite")).isBoe()) {
            bVar.a(e.d.b);
        }
        if (this.v) {
            bVar.a(a.g.b);
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM;
            l.b(settingKey, "LiveConfigSettingKeys.LI…CONTROL_CLIENT_MIX_STREAM");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…L_CLIENT_MIX_STREAM.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                SettingKey<Boolean> settingKey2 = LiveConfigSettingKeys.LIVE_CONTROL_CLIENT_MIX_STREAM;
                l.b(settingKey2, "LiveConfigSettingKeys.LI…CONTROL_CLIENT_MIX_STREAM");
                Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Boolean.class, "com.byted.broadcast.lite");
                bVar.d(false);
                l.b(bool, "isClientMixStream");
                bVar.a(bool.booleanValue() ? a.g.c : a.g.b);
            }
        }
        if (iRtcConfigInvocation2 != null) {
            iRtcConfigInvocation2.updateConfig(bVar);
        }
        this.q = bVar.E();
        bVar.a((b.g) ZeusTransformUtils.preCheckCast(this, b.g.class, "com.byted.broadcast.lite"));
        this.p = bVar;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.t.d(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            com.bytedance.android.live.core.b_.a.e(w, "dataHolder.rtcInfo is empty");
        }
        if (eVar2 != null) {
            return eVar2.a(bVar);
        }
        return null;
    }

    public final void a(b.g gVar) {
        b.g gVar2 = (b.g) ZeusTransformUtils.wrapperContextForParams(gVar, b.g.class, "com.byted.broadcast.lite");
        l.d(gVar2, "streamMixer");
        this.q = gVar2;
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.g();
        }
    }

    public String a(int i, int i2, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list) {
        String a2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        b.g gVar = this.q;
        return (gVar == null || (a2 = gVar.a(i, i2, list2)) == null) ? "" : a2;
    }
}
