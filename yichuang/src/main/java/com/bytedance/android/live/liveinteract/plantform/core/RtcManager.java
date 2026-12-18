package com.bytedance.android.live.liveinteract.plantform.core;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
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
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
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
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RtcManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 m2\u00020\u0001:\u0001mB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J\u000e\u00109\u001a\u0002062\u0006\u0010:\u001a\u00020\tJ\b\u0010;\u001a\u0004\u0018\u00010<J\b\u0010=\u001a\u0004\u0018\u00010>J\u0014\u0010?\u001a\u0004\u0018\u00010\u00192\b\u0010@\u001a\u0004\u0018\u00010\u001bH\u0002J\u0006\u0010A\u001a\u000206J\u0006\u0010\u0016\u001a\u00020\tJ\u0018\u0010B\u001a\u0002062\u0006\u0010C\u001a\u00020\t2\b\b\u0002\u0010D\u001a\u000208J\u0018\u0010E\u001a\u0002062\u0006\u0010C\u001a\u00020\t2\b\b\u0002\u0010D\u001a\u000208J\u000e\u0010F\u001a\u0002062\u0006\u0010C\u001a\u00020\tJ\u0016\u0010G\u001a\u0002062\u0006\u0010H\u001a\u0002082\u0006\u0010C\u001a\u00020\tJ\u0016\u0010I\u001a\u0002062\u0006\u0010H\u001a\u0002082\u0006\u0010C\u001a\u00020\tJ\u0016\u0010J\u001a\u0002062\u0006\u0010H\u001a\u0002082\u0006\u0010C\u001a\u00020\tJ\u0006\u0010K\u001a\u000206J2\u0010L\u001a\u0002062\b\u0010M\u001a\u0004\u0018\u00010\u00192\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u0002032\u000e\u0010Q\u001a\n\u0018\u00010Rj\u0004\u0018\u0001`SH\u0016J?\u0010T\u001a\u0002062\b\u0010M\u001a\u0004\u0018\u00010\u00192\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u0002032\u0016\u0010U\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010WH\u0016¢\u0006\u0002\u0010XJ\u0006\u0010Y\u001a\u000206J\u0006\u0010Z\u001a\u000206J\u0006\u0010[\u001a\u000206J,\u0010\\\u001a\u0002062\b\u0010@\u001a\u0004\u0018\u00010\u001b2\u0006\u0010]\u001a\u00020(2\b\b\u0002\u0010^\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\tJ\u0006\u0010_\u001a\u000206J\u0006\u0010`\u001a\u000206J\u0006\u0010a\u001a\u000206J\u0006\u0010b\u001a\u000206J\u000e\u0010c\u001a\u0002062\u0006\u0010d\u001a\u00020\tJ\u000e\u0010e\u001a\u0002062\u0006\u0010f\u001a\u00020gJ\u0010\u0010h\u001a\u0002062\b\u0010i\u001a\u0004\u0018\u000108J\u0010\u0010j\u001a\u0002062\b\u0010k\u001a\u0004\u0018\u000108J\u0006\u0010l\u001a\u00020\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/RtcManager;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "invocation", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;", "isAnchor", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;Z)V", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "setDataHolder", "(Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "getInvocation", "()Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;", "setInvocation", "(Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;)V", "()Z", "setAnchor", "(Z)V", "isEngineOn", "isEngineStopping", "mClient", "Lcom/ss/avframework/livestreamv2/core/Client;", "mClientFactory", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "mClientListener", "Lcom/ss/avframework/livestreamv2/core/Client$Listener;", "kotlin.jvm.PlatformType", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mConfig", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config;", "mLinkPhoneStateUtils", "Lcom/bytedance/android/live/liveinteract/api/utils/LinkPhoneStateUtils;", "mLiveCore", "Lcom/ss/avframework/livestreamv2/core/LiveCore;", "mRtcListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcListener;", "mStopTimeOutDisposable", "Lio/reactivex/disposables/Disposable;", "mTimeOutDisposable", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "rtcHandler", "Landroid/os/Handler;", "startTs", "", "stopTs", "changeAnchorParam", "", "message", "", "enableAllRemoteRender", "enableRemoteRender", "getMixStreamType", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$MixStreamType;", "getVendor", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$Vendor;", "initEngine", "clientFactory", "invalidateSei", "muteAllRemoteAudioStreams", "mute", "reason", "muteAllRemoteVideoStreams", "muteLocalVideo", "muteRemoteAudio", "interactId", "muteRemoteAudioStream", "muteRemoteVideo", "onDestroy", "onError", "client", "type", "", "code", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onInfo", "params", "", "", "(Lcom/ss/avframework/livestreamv2/core/Client;IJ[Ljava/lang/Object;)V", "onPause", "onResume", "removeRtcListenerCallbacks", "startEngine", "rtcListener", "needPushStream", "startInteract", "startPushData", "startPushStream", "stopEngine", "switchAudio", "enable", "switchInteractMode", "interactMode", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$InteractMode;", "updateLiveCoreParams", "liveCoreExtInfo", "updateRtcExtInfo", "rtcExtInfo", "useHighQuality", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.d.w, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RtcManager implements IRtcManager {
    private com.ss.avframework.livestreamv2.c_.b b;
    private j c;
    private IRtcListener d;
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
    private com.ss.avframework.livestreamv2.c_.b_.e_.a p;
    private Room q;
    private com.bytedance.android.live.linkpk.a r;
    private IRtcInvocation s;
    private boolean t;
    public static final a a = new a(null);
    private static final String u = u;
    private static final String u = u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.w$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LinkSlardarMonitor.b(RtcManager.this.getR());
            IRtcListener iRtcListener = RtcManager.this.d;
            if (iRtcListener != null) {
                iRtcListener.onStartFailed(10001L, (Exception) ZeusTransformUtils.preCheckCast(new IllegalStateException("start time out"), Exception.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: RtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.w$e */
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

    public RtcManager(Room room, com.bytedance.android.live.linkpk.a aVar, IRtcInvocation iRtcInvocation, boolean z) {
        com.bytedance.android.live.linkpk.a aVar2 = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        IRtcInvocation iRtcInvocation2 = (IRtcInvocation) ZeusTransformUtils.wrapperContextForParams(iRtcInvocation, IRtcInvocation.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        l.d(aVar2, "dataHolder");
        this.q = room;
        this.r = aVar2;
        this.s = iRtcInvocation2;
        this.t = z;
        this.e = new CompositeDisposable();
        this.h = new Handler();
        this.j = new com.bytedance.android.live.liveinteract.api.c_.b();
        this.n = (b.e) ZeusTransformUtils.preCheckCast(WeakReferenceWrapper.wrap((b.e) ZeusTransformUtils.preCheckCast(this, b.e.class, "com.byted.broadcast.lite")), b.e.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(RtcManager rtcManager, com.ss.avframework.livestreamv2.c_.b bVar) {
        rtcManager.b = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
    }

    /* renamed from: l, reason: from getter */
    public final com.bytedance.android.live.linkpk.a getR() {
        return this.r;
    }

    /* compiled from: RtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/RtcManager$Companion;", "", "()V", "START_CRASH_ERROR", "", "TAG", "", "TIMEOUT_ERROR", "logGuest", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.w$a */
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
            AVLog.b((AVLog.a) ZeusTransformUtils.preCheckCast(new C0006a(com.bytedance.android.livesdk.u.j.b(), com.bytedance.android.livesdk.u.a.b.c.n), AVLog.a.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: RtcManager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/core/RtcManager$Companion$logGuest$1", "Lcom/ss/avframework/utils/AVLog$ILogFilter;", "print", "", "level", "", "sdktag", "", "event", "sdkmsg", "throwable", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.w$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0006a implements AVLog.a {
            final /* synthetic */ com.bytedance.android.livesdk.u.j a;
            final /* synthetic */ String b;

            C0006a(com.bytedance.android.livesdk.u.j jVar, String str) {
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
                    this.a.c(RtcManager.u, map);
                }
            }
        }
    }

    public static /* synthetic */ void a(RtcManager rtcManager, com.bytedance.android.livesdk.chatroom.g_.e eVar, IRtcListener iRtcListener, boolean z, boolean z2, int i, Object obj) {
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        IRtcListener iRtcListener2 = (IRtcListener) ZeusTransformUtils.wrapperContextForParams(iRtcListener, IRtcListener.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        rtcManager.a(eVar2, iRtcListener2, z, z2);
    }

    public final void a(com.bytedance.android.livesdk.chatroom.g_.e eVar, IRtcListener iRtcListener, boolean z, boolean z2) {
        com.ss.avframework.livestreamv2.c_.b bVar;
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        IRtcListener iRtcListener2 = (IRtcListener) ZeusTransformUtils.wrapperContextForParams(iRtcListener, IRtcListener.class, "com.byted.broadcast.lite");
        l.d(iRtcListener2, "rtcListener");
        if (getI()) {
            com.bytedance.android.live.core.b_.a.e("ttlive_interact", "rtc already start.");
            return;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.r.d(), CharSequence.class, "com.byted.broadcast.lite"))) {
            LinkSlardarMonitor.a(-20L, "rtc_ext_info is empty", this.r);
            IRtcListener iRtcListener3 = this.d;
            if (iRtcListener3 != null) {
                iRtcListener3.onStartFailed(-1L, (Exception) ZeusTransformUtils.preCheckCast(new IllegalStateException("rtc_ext_info is empty"), Exception.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        LinkSlardarMonitor.a(this.r);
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
            if (!this.t) {
                a.a();
            }
            this.d = iRtcListener2;
            this.b = a(eVar2);
            this.c = eVar2 != null ? eVar2.d() : null;
            com.ss.avframework.livestreamv2.c_.b bVar2 = this.b;
            if (bVar2 != null) {
                bVar2.a(this.n);
            }
            IRtcInvocation iRtcInvocation = this.s;
            if (iRtcInvocation != null) {
                iRtcInvocation.beforeStartEngine();
            }
            if (!z2 && (bVar = this.b) != null) {
                bVar.d(z2);
            }
            if (z) {
                com.ss.avframework.livestreamv2.c_.b bVar3 = this.b;
                if (bVar3 != null) {
                    bVar3.a();
                }
            } else {
                com.ss.avframework.livestreamv2.c_.b bVar4 = this.b;
                if (bVar4 != null) {
                    bVar4.b();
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
            IRtcListener iRtcListener4 = this.d;
            if (iRtcListener4 != null) {
                iRtcListener4.onStartFailed(10002L, e2);
            }
        }
    }

    public final void a(String str) {
        j d2;
        if (str != null) {
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? str : null) != null) {
                com.bytedance.android.live.core.b_.a.d(u, "updateLiveCoreExtInfo " + str);
                LinkSlardarMonitor.f(str);
                SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_VOICE_INTERACT_DYNAMIC_RESOLUTION_ENABLE;
                l.b(settingKey, "LiveConfigSettingKeys.LI…DYNAMIC_RESOLUTION_ENABLE");
                Object value = settingKey.getValue();
                l.b(value, "LiveConfigSettingKeys.LI…C_RESOLUTION_ENABLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    com.ss.avframework.livestreamv2.c_.b bVar = this.b;
                    if (bVar != null) {
                        bVar.b(str);
                    }
                    com.bytedance.android.livesdk.chatroom.g_.e eVar = this.o;
                    if (eVar == null || (d2 = eVar.d()) == null) {
                        return;
                    }
                    d2.c(str);
                }
            }
        }
    }

    public final void b(String str) {
        com.ss.avframework.livestreamv2.c_.b bVar;
        if (str != null) {
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? str : null) != null) {
                com.bytedance.android.live.core.b_.a.d(u, "updateRtcExtInfo " + str);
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

    public final void a() {
        this.i = false;
        LinkSlardarMonitor.c(this.r);
        IRtcInvocation iRtcInvocation = this.s;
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

    public final void b() {
        if (this.i) {
            b(true);
            LinkSlardarMonitor.a(this.r, true, "onResume");
        }
    }

    public final void c() {
        if (this.i) {
            b(false);
            LinkSlardarMonitor.a(this.r, false, "onPause");
        }
    }

    public final void a(boolean z) {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.b(z);
        }
        LinkSlardarMonitor.a(this.r, false);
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
            bVar.b(str, z);
        }
    }

    public final void b(String str, boolean z) {
        l.d(str, "interactId");
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.a(str, z);
        }
    }

    public final void d() {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.e();
        }
        com.ss.avframework.livestreamv2.c_.b bVar2 = this.b;
        if (bVar2 != null) {
            bVar2.f();
        }
        this.e.dispose();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        e();
    }

    public final void e() {
        this.h.removeCallbacksAndMessages(null);
    }

    public final void f() {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.g();
        }
    }

    /* renamed from: g, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    public final void b(boolean z) {
        j jVar;
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.a(z);
        }
        if (!this.t && (jVar = this.c) != null) {
            jVar.a(!z);
        }
        LinkSlardarMonitor.a(this.r, z, "execute");
    }

    public final void a(boolean z, String str) {
        l.d(str, "reason");
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.c(z);
        }
        LinkSlardarMonitor.b(this.r, z, str);
    }

    /* compiled from: RtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.w$c */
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r3v8 */
        @Override // java.lang.Runnable
        public final void run() {
            int i;
            int i2;
            IRtcListener iRtcListener;
            int i3;
            int i4;
            IRtcListener iRtcListener2;
            switch (this.b) {
                case 1:
                    IRtcListener iRtcListener3 = RtcManager.this.d;
                    if (iRtcListener3 != null) {
                        iRtcListener3.onStreamDelay(this.c);
                        return;
                    }
                    return;
                case 2:
                    IRtcListener iRtcListener4 = RtcManager.this.d;
                    if (iRtcListener4 != null) {
                        long j = this.c;
                        if (this.d[0] == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        iRtcListener4.onPushStreamQuality(j, ((Integer) ZeusTransformUtils.preCheckCast(r3, Integer.class, "com.byted.broadcast.lite")).intValue());
                        return;
                    }
                    return;
                case 3:
                case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                case 13:
                default:
                    return;
                case 4:
                    LinkSlardarMonitor.a(RtcManager.this.getR(), RtcManager.this.l, false, 4, (Object) null);
                    Disposable disposable = RtcManager.this.f;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    IRtcListener iRtcListener5 = RtcManager.this.d;
                    if (iRtcListener5 != null) {
                        iRtcListener5.onStartSuccess();
                        return;
                    }
                    return;
                case 5:
                    com.ss.avframework.livestreamv2.c_.b bVar = RtcManager.this.b;
                    if (bVar != null) {
                        bVar.a((b.e) null);
                    }
                    RtcManager.a(RtcManager.this, (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.preCheckCast((Object) null, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite"));
                    RtcManager.this.k = false;
                    LinkSlardarMonitor.a(RtcManager.this.getR(), RtcManager.this.m);
                    RtcManager.this.m = 0L;
                    Disposable disposable2 = RtcManager.this.g;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    IRtcListener iRtcListener6 = RtcManager.this.d;
                    if (iRtcListener6 != null) {
                        iRtcListener6.onEndSuccess();
                        return;
                    }
                    return;
                case 6:
                    IRtcListener iRtcListener7 = RtcManager.this.d;
                    if (iRtcListener7 != null) {
                        Object obj = this.d[0];
                        if (obj == null) {
                            throw new u("null cannot be cast to non-null type kotlin.String");
                        }
                        iRtcListener7.onWarn((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                case 7:
                    Object obj2 = this.d[0];
                    if (obj2 != null) {
                        LinkSlardarMonitor.b(obj2.toString(), RtcManager.this.getR());
                    }
                    IRtcListener iRtcListener8 = RtcManager.this.d;
                    if (iRtcListener8 != null) {
                        Object obj3 = this.d[0];
                        if (obj3 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.String");
                        }
                        iRtcListener8.onUserJoined((String) ZeusTransformUtils.preCheckCast(obj3, String.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                case 8:
                    Object obj4 = this.d[0];
                    if (obj4 != null) {
                        LinkSlardarMonitor.a(obj4.toString(), RtcManager.this.getR());
                    }
                    IRtcListener iRtcListener9 = RtcManager.this.d;
                    if (iRtcListener9 != null) {
                        Object obj5 = this.d[0];
                        if (obj5 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.String");
                        }
                        iRtcListener9.onUserLeaved((String) ZeusTransformUtils.preCheckCast(obj5, String.class, "com.byted.broadcast.lite"), this.c);
                        return;
                    }
                    return;
                case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                    IRtcListener iRtcListener10 = RtcManager.this.d;
                    if (iRtcListener10 != null) {
                        r1 = this.d;
                        r2 = r1[0];
                        boolean z = r2 instanceof String[];
                        String[] strArr = r2;
                        if (!z) {
                            strArr = null;
                        }
                        String[] strArr2 = strArr;
                        r3 = r1[1];
                        boolean z2 = r3 instanceof boolean[];
                        boolean[] zArr = r3;
                        if (!z2) {
                            zArr = null;
                        }
                        boolean[] zArr2 = zArr;
                        r12 = r1[2];
                        iRtcListener10.onTalkStateUpdated(strArr2, zArr2, r12 instanceof int[] ? r12 : null);
                        return;
                    }
                    return;
                case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                    Object obj6 = this.d[0];
                    String obj7 = obj6 != null ? obj6.toString() : null;
                    if (obj7 != null) {
                        LinkSlardarMonitor.b(obj7, RtcManager.this.getR(), RtcManager.this.l);
                        RtcManager.this.l = 0L;
                        IRtcListener iRtcListener11 = RtcManager.this.d;
                        if (iRtcListener11 != null) {
                            iRtcListener11.onFirstRemoteAudioFrame(obj7);
                            return;
                        }
                        return;
                    }
                    return;
                case 11:
                    Object obj8 = this.d[0];
                    if (obj8 != null) {
                        LinkSlardarMonitor.a(obj8.toString(), RtcManager.this.getR(), RtcManager.this.l);
                        RtcManager.this.l = 0L;
                    }
                    Object[] objArr = this.d;
                    if (objArr.length > 4) {
                        Object obj9 = objArr[3];
                        if (obj9 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        i = ((Integer) ZeusTransformUtils.preCheckCast(obj9, Integer.class, "com.byted.broadcast.lite")).intValue();
                        Object obj10 = this.d[4];
                        if (obj10 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        i2 = ((Integer) ZeusTransformUtils.preCheckCast(obj10, Integer.class, "com.byted.broadcast.lite")).intValue();
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    if (ZeusTransformUtils.instanceOf(this.d[1], SurfaceView.class)) {
                        IRtcListener iRtcListener12 = RtcManager.this.d;
                        if (iRtcListener12 != null) {
                            Object obj11 = this.d[0];
                            if (!ZeusTransformUtils.instanceOf(obj11, String.class)) {
                                obj11 = null;
                            }
                            String str = (String) ZeusTransformUtils.preCheckCast(obj11, String.class, "com.byted.broadcast.lite");
                            Object obj12 = this.d[1];
                            iRtcListener12.onFirstRemoteVideoFrame(str, (SurfaceView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj12, SurfaceView.class) ? obj12 : null, SurfaceView.class, "com.byted.broadcast.lite"), i, i2);
                            return;
                        }
                        return;
                    }
                    if (!ZeusTransformUtils.instanceOf(this.d[1], TextureView.class) || (iRtcListener = RtcManager.this.d) == null) {
                        return;
                    }
                    Object obj13 = this.d[0];
                    if (!ZeusTransformUtils.instanceOf(obj13, String.class)) {
                        obj13 = null;
                    }
                    String str2 = (String) ZeusTransformUtils.preCheckCast(obj13, String.class, "com.byted.broadcast.lite");
                    Object obj14 = this.d[1];
                    iRtcListener.onFirstRemoteVideoFrame(str2, (TextureView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj14, TextureView.class) ? obj14 : null, TextureView.class, "com.byted.broadcast.lite"), i, i2);
                    return;
                case 14:
                    if (this.d[0] != null) {
                        RtcManager.this.l = 0L;
                    }
                    Object[] objArr2 = this.d;
                    if (objArr2.length > 5) {
                        Object obj15 = objArr2[4];
                        if (obj15 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        i3 = ((Integer) ZeusTransformUtils.preCheckCast(obj15, Integer.class, "com.byted.broadcast.lite")).intValue();
                        Object obj16 = this.d[5];
                        if (obj16 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        i4 = ((Integer) ZeusTransformUtils.preCheckCast(obj16, Integer.class, "com.byted.broadcast.lite")).intValue();
                    } else {
                        i3 = 0;
                        i4 = 0;
                    }
                    if (ZeusTransformUtils.instanceOf(this.d[1], SurfaceView.class)) {
                        IRtcListener iRtcListener13 = RtcManager.this.d;
                        if (iRtcListener13 != null) {
                            Object obj17 = this.d[0];
                            if (!ZeusTransformUtils.instanceOf(obj17, String.class)) {
                                obj17 = null;
                            }
                            String str3 = (String) ZeusTransformUtils.preCheckCast(obj17, String.class, "com.byted.broadcast.lite");
                            Object obj18 = this.d[1];
                            iRtcListener13.onFirstRemoteVideoFrameRender(str3, (SurfaceView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj18, SurfaceView.class) ? obj18 : null, SurfaceView.class, "com.byted.broadcast.lite"), i3, i4);
                            return;
                        }
                        return;
                    }
                    if (!ZeusTransformUtils.instanceOf(this.d[1], TextureView.class) || (iRtcListener2 = RtcManager.this.d) == null) {
                        return;
                    }
                    Object obj19 = this.d[0];
                    if (!ZeusTransformUtils.instanceOf(obj19, String.class)) {
                        obj19 = null;
                    }
                    String str4 = (String) ZeusTransformUtils.preCheckCast(obj19, String.class, "com.byted.broadcast.lite");
                    Object obj20 = this.d[1];
                    iRtcListener2.onFirstRemoteVideoFrameRender(str4, (TextureView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj20, TextureView.class) ? obj20 : null, TextureView.class, "com.byted.broadcast.lite"), i3, i4);
                    return;
                case 15:
                    Object obj21 = this.d[0];
                    if (!ZeusTransformUtils.instanceOf(obj21, String.class)) {
                        obj21 = null;
                    }
                    String str5 = (String) ZeusTransformUtils.preCheckCast(obj21, String.class, "com.byted.broadcast.lite");
                    if (str5 != null) {
                        com.bytedance.android.live.linkpk.a r = RtcManager.this.getR();
                        Object obj22 = this.d[1];
                        if (!ZeusTransformUtils.instanceOf(obj22, Boolean.class)) {
                            obj22 = null;
                        }
                        LinkSlardarMonitor.a(str5, r, (Boolean) ZeusTransformUtils.preCheckCast(obj22, Boolean.class, "com.byted.broadcast.lite"));
                        IRtcListener iRtcListener14 = RtcManager.this.d;
                        if (iRtcListener14 != null) {
                            Object obj23 = this.d[1];
                            iRtcListener14.onRemoteVideoMute(str5, (Boolean) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj23, Boolean.class) ? obj23 : null, Boolean.class, "com.byted.broadcast.lite"));
                            return;
                        }
                        return;
                    }
                    return;
                case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                    Object obj24 = this.d[0];
                    if (!ZeusTransformUtils.instanceOf(obj24, String.class)) {
                        obj24 = null;
                    }
                    String str6 = (String) ZeusTransformUtils.preCheckCast(obj24, String.class, "com.byted.broadcast.lite");
                    if (str6 != null) {
                        com.bytedance.android.live.linkpk.a r4 = RtcManager.this.getR();
                        Object obj25 = this.d[1];
                        if (!ZeusTransformUtils.instanceOf(obj25, Boolean.class)) {
                            obj25 = null;
                        }
                        LinkSlardarMonitor.b(str6, r4, (Boolean) ZeusTransformUtils.preCheckCast(obj25, Boolean.class, "com.byted.broadcast.lite"));
                        IRtcListener iRtcListener15 = RtcManager.this.d;
                        if (iRtcListener15 != null) {
                            Object obj26 = this.d[1];
                            iRtcListener15.onRemoteAudioMute(str6, (Boolean) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj26, Boolean.class) ? obj26 : null, Boolean.class, "com.byted.broadcast.lite"));
                            return;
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

    /* compiled from: RtcManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.w$b */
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
                LinkSlardarMonitor.c(j, exc != null ? exc.getMessage() : null, RtcManager.this.getR());
                IRtcListener iRtcListener = RtcManager.this.d;
                if (iRtcListener != null) {
                    iRtcListener.onError(this.c, this.d);
                    return;
                }
                return;
            }
            if (i == -2) {
                Disposable disposable = RtcManager.this.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                long j2 = this.c;
                Exception exc2 = this.d;
                LinkSlardarMonitor.b(j2, exc2 != null ? exc2.getMessage() : null, RtcManager.this.getR());
                IRtcListener iRtcListener2 = RtcManager.this.d;
                if (iRtcListener2 != null) {
                    iRtcListener2.onEndFailed(this.c, this.d);
                }
                RtcManager.this.k = false;
                return;
            }
            if (i != -1) {
                return;
            }
            Disposable disposable2 = RtcManager.this.f;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            long j3 = this.c;
            Exception exc3 = this.d;
            LinkSlardarMonitor.a(j3, exc3 != null ? exc3.getMessage() : null, RtcManager.this.getR());
            IRtcListener iRtcListener3 = RtcManager.this.d;
            if (iRtcListener3 != null) {
                iRtcListener3.onStartFailed(this.c, this.d);
            }
        }
    }

    public void a(com.ss.avframework.livestreamv2.c_.b bVar, int i, long j, Exception exc) {
        this.h.post((Runnable) ZeusTransformUtils.preCheckCast(new b(i, j, exc), Runnable.class, "com.byted.broadcast.lite"));
    }

    private final com.ss.avframework.livestreamv2.c_.b a(com.bytedance.android.livesdk.chatroom.g_.e eVar) {
        com.bytedance.android.livesdk.chatroom.g_.e eVar2 = (com.bytedance.android.livesdk.chatroom.g_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g_.e.class, "com.byted.broadcast.lite");
        this.o = eVar2;
        com.ss.avframework.livestreamv2.c_.b_.e_.b bVar = new com.ss.avframework.livestreamv2.c_.b_.e_.b();
        bVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).g(this.r.d()).c(5).e(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_stream_project_key, "string", "ttlive_stream_project_key")));
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            com.bytedance.realx.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        if (((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isBoe()) {
            bVar.a(e.d.b);
        }
        if (this.t) {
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
        IRtcListener iRtcListener = this.d;
        if (iRtcListener != null) {
            iRtcListener.updateConfig(bVar);
        }
        this.p = (com.ss.avframework.livestreamv2.c_.b_.e_.a) ZeusTransformUtils.preCheckCast(bVar, com.ss.avframework.livestreamv2.c_.b_.e_.a.class, "com.byted.broadcast.lite");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.r.d(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            com.bytedance.android.live.core.b_.a.e(u, "dataHolder.rtcInfo is empty");
        }
        if (eVar2 != null) {
            return eVar2.a(bVar);
        }
        return null;
    }

    public final a.g h() {
        com.ss.avframework.livestreamv2.c_.b_.e_.a aVar = this.p;
        if (aVar != null) {
            return aVar.q();
        }
        return null;
    }

    public final a.i i() {
        Integer num;
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.INTERACT_VENDOR;
        l.b(settingKey, "LiveConfigSettingKeys.INTERACT_VENDOR");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num2 != null && num2.intValue() == 0) {
            num = Integer.valueOf(this.r.c());
        } else {
            SettingKey<Integer> settingKey2 = LiveConfigSettingKeys.INTERACT_VENDOR;
            l.b(settingKey2, "LiveConfigSettingKeys.INTERACT_VENDOR");
            num = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
        }
        return (num != null && num.intValue() == 1) ? a.i.b : (num != null && num.intValue() == 2) ? a.i.c : (num != null && num.intValue() == 4) ? a.i.d : a.i.b;
    }

    public final boolean j() {
        StreamUrlExtra streamUrlExtraSafely = this.q.getStreamUrlExtraSafely();
        l.b(streamUrlExtraSafely, "room.getStreamUrlExtraSafely()");
        return streamUrlExtraSafely.getAnchorInteractProfile() > 0;
    }

    public final void k() {
        com.ss.avframework.livestreamv2.c_.b bVar = this.b;
        if (bVar != null) {
            bVar.c();
        }
    }
}
