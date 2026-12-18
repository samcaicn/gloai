package com.bytedance.android.live.pushstream;

import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.pushstream.b;
import com.bytedance.android.live.pushstream.model.StreamErrorExtra;
import com.bytedance.android.live.pushstream.utils.DeviceInfoHelper;
import com.bytedance.android.live.pushstream.utils.PushLogParamsHolder;
import com.bytedance.android.live.pushstream.utils.ScreenRecordSizeUtil;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.Logger;
import com.ss.avframework.livestreamv2.c_.j;
import com.ss.avframework.livestreamv2.e;
import com.ss.avframework.opengl.GLThreadManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTSDKLiveStream.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u008f\u00012\u00020\u0001:\u0002\u008f\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020\u001f2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0016J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0016J\u0018\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u00103\u001a\u00020\nH\u0016J\u0018\u00104\u001a\u00020.2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J\u001c\u00104\u001a\u00020.2\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u000109H\u0016J\u0010\u0010:\u001a\u00020.2\u0006\u0010;\u001a\u00020\u001fH\u0016J \u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020#2\u0006\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020#H\u0016J\u0018\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#H\u0016J\u0010\u0010C\u001a\u00020.2\u0006\u0010D\u001a\u00020#H\u0016J\u0018\u0010E\u001a\u00020.2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#H\u0016J\u0012\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010\u0002\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020.H\u0002J\b\u0010J\u001a\u00020\u001aH\u0002J\b\u0010\t\u001a\u00020.H\u0016J\u0014\u0010K\u001a\u0004\u0018\u00010\u001f2\b\u0010L\u001a\u0004\u0018\u00010\u001fH\u0002J\n\u0010M\u001a\u0004\u0018\u00010NH\u0016J\n\u0010O\u001a\u0004\u0018\u00010PH\u0016J\n\u0010Q\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010R\u001a\u0004\u0018\u00010SH\u0016J\b\u0010T\u001a\u00020!H\u0016J\n\u0010U\u001a\u0004\u0018\u00010VH\u0016J \u0010W\u001a\u00020\u001f2\u0006\u0010X\u001a\u00020#2\u0006\u0010Y\u001a\u00020#2\u0006\u0010Z\u001a\u00020#H\u0002J\u0010\u0010[\u001a\u00020\n2\u0006\u0010\\u001a\u00020\nH\u0016J\u001c\u0010]\u001a\u00020.2\u0006\u0010^\u001a\u00020#2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010`H\u0002J\u0010\u0010a\u001a\u00020.2\u0006\u0010b\u001a\u00020\u001fH\u0016J\b\u0010c\u001a\u00020.H\u0016J\b\u0010d\u001a\u00020.H\u0016J\b\u0010e\u001a\u00020.H\u0016J\u0012\u0010f\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u0010g\u001a\u00020.H\u0016J\u0010\u0010h\u001a\u00020.2\u0006\u0010i\u001a\u00020\nH\u0016J\u0010\u0010j\u001a\u00020.2\u0006\u0010k\u001a\u00020\u001fH\u0016J\u0012\u0010l\u001a\u00020.2\b\u0010m\u001a\u0004\u0018\u00010nH\u0016J\u0012\u0010o\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010p\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010q\u001a\u00020.2\u0006\u0010(\u001a\u00020\nH\u0016J\u0012\u0010r\u001a\u00020.2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010s\u001a\u00020.2\u0006\u0010t\u001a\u00020uH\u0016J\u0012\u0010v\u001a\u00020.2\b\u0010L\u001a\u0004\u0018\u00010\u001fH\u0016J\u0018\u0010v\u001a\u00020.2\u000e\u0010w\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010xH\u0016J\b\u0010y\u001a\u00020.H\u0016J\b\u0010z\u001a\u00020.H\u0016J\b\u0010{\u001a\u00020.H\u0002J\b\u0010|\u001a\u00020.H\u0016J\b\u0010}\u001a\u00020.H\u0016J\b\u0010~\u001a\u00020.H\u0016J\b\u0010\u007f\u001a\u00020.H\u0016J\t\u0010\u0080\u0001\u001a\u00020.H\u0016J\t\u0010\u0081\u0001\u001a\u00020.H\u0016J\u0012\u0010\u0081\u0001\u001a\u00020.2\u0007\u0010\u0082\u0001\u001a\u00020#H\u0016JI\u0010\u0083\u0001\u001a\u00020.2\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0007\u0010\u0086\u0001\u001a\u00020\n2\u0007\u0010\u0087\u0001\u001a\u00020#2\u0007\u0010\u0088\u0001\u001a\u00020#2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#2\u0007\u0010\u0089\u0001\u001a\u00020\u0016H\u0016JJ\u0010\u0083\u0001\u001a\u00020.2\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0007\u0010\u0087\u0001\u001a\u00020#2\u0007\u0010\u0088\u0001\u001a\u00020#2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#2\u0007\u0010\u0089\u0001\u001a\u00020\u00162\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0015\u0010\u008a\u0001\u001a\u00020.2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\u0012\u0010\u008d\u0001\u001a\u00020.2\u0007\u0010\u008e\u0001\u001a\u00020#H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0090\u0001"}, d2 = {"Lcom/bytedance/android/live/pushstream/TTSDKLiveStream;", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "config", "Lcom/bytedance/android/live/pushstream/LiveStreamConfig;", "(Lcom/bytedance/android/live/pushstream/LiveStreamConfig;)V", "backgroundTimeoutRunnable", "Ljava/lang/Runnable;", "getConfig", "()Lcom/bytedance/android/live/pushstream/LiveStreamConfig;", "enableMirror", "", "errorListener", "Lcom/ss/avframework/livestreamv2/ILiveStream$ILiveStreamErrorListener;", "handler", "Landroid/os/Handler;", "hostAudioMute", "infoListener", "Lcom/ss/avframework/livestreamv2/ILiveStream$ILiveStreamInfoListener;", "interactEngine", "Lcom/ss/avframework/livestreamv2/core/InteractEngine;", "isReconnect", "lastNetworkLowTipTimestamp", "", "liveCore", "Lcom/ss/avframework/livestreamv2/core/LiveCore;", "liveCoreBuilder", "Lcom/ss/avframework/livestreamv2/core/LiveCore$Builder;", "liveStreamErrorListener", "liveStreamInfoListener", "liveStreamLogMap", "", "", "status", "Lcom/bytedance/android/live/pushstream/ILiveStream$Status;", "stopStreamErrorCode", "", "streamCallback", "Lcom/bytedance/android/live/pushstream/LiveStreamCallback;", "addSeiField", "key", "value", "", "sendTimes", "keyFrameOnly", "canBeCovered", "addTextureFrameAvailableListener", "", "listener", "Lcom/ss/avframework/livestreamv2/ILiveStream$ITextureFrameAvailableListener;", "adjustSizeToScreen", "builder", "audioMute", "catchVideo", "bundle", "Landroid/os/Bundle;", "callback", "Lcom/ss/avframework/livestreamv2/ILiveStream$CatchMediaDataCallback;", "Lcom/ss/avframework/livestreamv2/ILiveStream$CatchPicCallback;", "changeSdkParams", "sdkParams", "changeVideoBitrate", "defaultBitrate", "minBitrate", "maxBitrate", "changeVideoCaptureResolution", "width", "height", "changeVideoFps", "fps", "changeVideoResolution", "create", "Lcom/ss/avframework/livestreamv2/core/Client;", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "createLiveStream", "createLiveStreamBuilder", "encodeUrl", IHostAction.BUNDLE_URL, "getAudioFilterMgr", "Lcom/ss/avframework/livestreamv2/filter/IAudioFilterManager;", "getDualGameEngine", "Lcom/ss/avframework/livestreamv2/IDualGameEngine;", "getLiveCore", "getRecorderMgr", "Lcom/ss/avframework/livestreamv2/recorder/IRecorderManager;", "getStatus", "getVideoFilterMgr", "Lcom/ss/avframework/livestreamv2/filter/IFilterManager;", "infoToString", "code1", "code2", "code3", "isRoiEnabled", "hardware", "notifyStreamEnd", "error", "streamErrorExtra", "Lcom/bytedance/android/live/pushstream/model/StreamErrorExtra;", "onLiveSdkParamsIssue", "streamControlMessage", "pause", "pushVideoBlackFrame", "release", "removeTextureFrameAvailableListener", "resume", "setAudioMute", "mute", "setAudioRecordPath", "path", "setDns", "iDns", "Lcom/ss/optimizer/live/sdk/dns/IDns;", "setErrorListener", "setInfoListener", "setRenderOffInFMMode", "setStreamCallback", "setSurfaceView", "surfaceView", "Landroid/view/SurfaceView;", "start", "urlList", "", "startAudioCapture", "startAudioRecognize", "startCaptureSource", "startVideoCapture", "stop", "stopAudioCapture", "stopAudioRecognize", "stopVideoCapture", "switchVideoCapture", "videoCaptureDevice", "updateFrame", "eglContext", "Ljavax/microedition/khronos/egl/EGLContext;", "isOES", "textureID", "format", "timestamp", "voluntarilyPause", "bgParam", "Landroid/graphics/Bitmap;", "voluntarilyResume", "bgMode", "Companion", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TTSDKLiveStream implements com.bytedance.android.live.pushstream.b {
    public static final a a = new a(null);
    private static final float[] s = {-1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    private final b.a b;
    private e.d c;
    private e.e d;
    private final Map<String, String> e;
    private com.ss.avframework.livestreamv2.c_.j f;
    private volatile com.ss.avframework.livestreamv2.c_.h g;
    private g h;
    private int i;
    private boolean j;
    private boolean k;
    private long l;
    private j.a m;
    private final Handler n;
    private final Runnable o;
    private final e.d p;
    private final e.e q;
    private final h r;

    /* compiled from: TTSDKLiveStream.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/pushstream/TTSDKLiveStream$Companion;", "", "()V", "NETWORK_LOW_TIP_INTERVAL", "", "TAG", "", "UPDATE_FRAME_MATRIX", "", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public TTSDKLiveStream(h hVar) {
        l.d(hVar, "config");
        this.r = hVar;
        this.b = new b.a();
        this.e = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, "com.byted.broadcast.lite");
        this.i = -1;
        this.n = new Handler(Looper.getMainLooper());
        this.o = (Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite");
        this.p = (e.d) ZeusTransformUtils.preCheckCast(new e(), e.d.class, "com.byted.broadcast.lite");
        this.q = (e.e) ZeusTransformUtils.preCheckCast(new f(), e.e.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(PushLogParamsHolder.a.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            PushLogParamsHolder.a.a(new DeviceInfoHelper().a());
        }
        j();
    }

    /* renamed from: i, reason: from getter */
    public final h getR() {
        return this.r;
    }

    /* compiled from: TTSDKLiveStream.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TTSDKLiveStream.this.i = 2;
            TTSDKLiveStream.this.h();
        }
    }

    /* compiled from: TTSDKLiveStream.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "code1", "", "code2", "e", "Ljava/lang/Exception;", "kotlin.jvm.PlatformType", "onError"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements e.d {
        e() {
        }

        public final void a(final int i, final int i2, final Exception exc) {
            TTSDKLiveStream.this.n.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.pushstream.k.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (TTSDKLiveStream.this.i == -1) {
                        TTSDKLiveStream.this.i = 3;
                    }
                    if (TTSDKLiveStream.this.h != null) {
                        TTSDKLiveStream.this.a(TTSDKLiveStream.this.i, new StreamErrorExtra(i, i2, exc));
                    }
                    TTSDKLiveStream.this.i = -1;
                }
            }, Runnable.class, "com.byted.broadcast.lite"));
            TTSDKLiveStream.this.getR().u.a("code1:" + i + ",code2:" + i2, (Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"));
            e.d dVar = TTSDKLiveStream.this.c;
            if (dVar != null) {
                dVar.a(i, i2, exc);
            }
        }
    }

    /* compiled from: TTSDKLiveStream.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "code1", "", "code2", "code3", "onInfo"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.k$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements e.e {
        f() {
        }

        public final void a(final int i, int i2, int i3) {
            TTSDKLiveStream.this.n.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.pushstream.k.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i;
                    if (i4 == 2) {
                        g gVar = TTSDKLiveStream.this.h;
                        if (gVar != null) {
                            gVar.a();
                            return;
                        }
                        return;
                    }
                    if (i4 == 3) {
                        if (TTSDKLiveStream.this.i == -1) {
                            return;
                        }
                        TTSDKLiveStream.a(TTSDKLiveStream.this, TTSDKLiveStream.this.i, null, 2, null);
                        TTSDKLiveStream.this.i = -1;
                        return;
                    }
                    if (i4 == 11) {
                        if (TTSDKLiveStream.this.k) {
                            TTSDKLiveStream.this.k = false;
                            g gVar2 = TTSDKLiveStream.this.h;
                            if (gVar2 != null) {
                                gVar2.c();
                            }
                        }
                        if (System.currentTimeMillis() - TTSDKLiveStream.this.l > 5000) {
                            TTSDKLiveStream.this.l = System.currentTimeMillis();
                            g gVar3 = TTSDKLiveStream.this.h;
                            if (gVar3 != null) {
                                gVar3.d();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i4 != 13) {
                        if (i4 != 15) {
                            return;
                        }
                        TTSDKLiveStream.this.k = true;
                        g gVar4 = TTSDKLiveStream.this.h;
                        if (gVar4 != null) {
                            gVar4.b();
                            return;
                        }
                        return;
                    }
                    if (System.currentTimeMillis() - TTSDKLiveStream.this.l > 5000) {
                        TTSDKLiveStream.this.l = System.currentTimeMillis();
                        g gVar5 = TTSDKLiveStream.this.h;
                        if (gVar5 != null) {
                            gVar5.d();
                        }
                    }
                }
            }, Runnable.class, "com.byted.broadcast.lite"));
            TTSDKLiveStream.this.getR().u.a(TTSDKLiveStream.this.a(i, i2, i3));
            e.e eVar = TTSDKLiveStream.this.d;
            if (eVar != null) {
                eVar.a(i, i2, i3);
            }
        }
    }

    @Override // com.bytedance.android.live.pushstream.b
    public com.ss.avframework.livestreamv2.d_.e e() {
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            return jVar.i();
        }
        return null;
    }

    @Override // com.bytedance.android.live.pushstream.b
    public void a(e.d dVar) {
        this.c = (e.d) ZeusTransformUtils.wrapperContextForParams(dVar, e.d.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.pushstream.b
    public void b() {
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.b();
        }
    }

    @Override // com.bytedance.android.live.pushstream.b
    public void c() {
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.c();
        }
    }

    @Override // com.bytedance.android.live.pushstream.b
    public void d() {
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.e();
        }
    }

    @Override // com.bytedance.android.live.pushstream.b
    public void a(SurfaceView surfaceView) {
        l.d(surfaceView, "surfaceView");
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.a((View) ZeusTransformUtils.preCheckCast(surfaceView, View.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.pushstream.b
    public void a(e.f fVar) {
        e.f fVar2 = (e.f) ZeusTransformUtils.wrapperContextForParams(fVar, e.f.class, "com.byted.broadcast.lite");
        l.d(fVar2, "listener");
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.a(fVar2);
        }
    }

    @Override // com.bytedance.android.live.pushstream.b
    public com.ss.avframework.livestreamv2.g_.a f() {
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            return jVar.j();
        }
        return null;
    }

    public void h() {
        if (this.i != 2) {
            this.i = 0;
        }
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.a();
        }
        com.ss.avframework.livestreamv2.c_.j jVar2 = this.f;
        if (jVar2 != null) {
            jVar2.e();
        }
        this.b.a();
    }

    @Override // com.bytedance.android.live.pushstream.b
    public void a() {
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.a(true, false);
        }
        com.ss.avframework.livestreamv2.c_.j jVar2 = this.f;
        if (jVar2 != null) {
            jVar2.a(false, false);
        }
        com.ss.avframework.livestreamv2.c_.j jVar3 = this.f;
        if (jVar3 != null) {
            jVar3.a();
        }
        com.ss.avframework.livestreamv2.c_.j jVar4 = this.f;
        if (jVar4 != null) {
            jVar4.f();
        }
        this.f = (com.ss.avframework.livestreamv2.c_.j) ZeusTransformUtils.preCheckCast((Object) null, com.ss.avframework.livestreamv2.c_.j.class, "com.byted.broadcast.lite");
        this.n.removeCallbacksAndMessages(null);
        this.h = (g) ZeusTransformUtils.preCheckCast((Object) null, g.class, "com.byted.broadcast.lite");
        this.d = (e.e) ZeusTransformUtils.preCheckCast((Object) null, e.e.class, "com.byted.broadcast.lite");
        this.b.b();
    }

    @Override // com.bytedance.android.live.pushstream.b
    public void a(boolean z) {
        this.j = z;
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.a(z);
        }
    }

    @Override // com.bytedance.android.live.pushstream.b
    public com.ss.avframework.livestreamv2.c_.b a(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        l.d(bVar, "config");
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        bVar.f(((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).getChannel());
        IService a3 = com.bytedance.android.live.m.e.a(IHostContext.class);
        l.b(a3, "ServiceManager.getServic…IHostContext::class.java)");
        bVar.d(((IHostContext) ZeusTransformUtils.preCheckCast(a3, IHostContext.class, "com.byted.broadcast.lite")).getServerDeviceId());
        if (this.g == null) {
            synchronized (TTSDKLiveStream.class) {
                if (this.g == null) {
                    this.g = (com.ss.avframework.livestreamv2.c_.h) ZeusTransformUtils.preCheckCast(new com.ss.avframework.livestreamv2.c_.b_.g(this.f), com.ss.avframework.livestreamv2.c_.h.class, "com.byted.broadcast.lite");
                }
                ab abVar = ab.a;
            }
        }
        com.ss.avframework.livestreamv2.c_.h hVar = this.g;
        if (hVar != null) {
            return hVar.a(bVar);
        }
        return null;
    }

    @Override // com.bytedance.android.live.pushstream.b
    /* renamed from: g, reason: from getter */
    public com.ss.avframework.livestreamv2.c_.j getF() {
        return this.f;
    }

    private final void j() {
        com.ss.avframework.livestreamv2.d_.e i;
        com.ss.avframework.livestreamv2.d_.e i2;
        j.a k = k();
        this.m = k;
        com.ss.avframework.livestreamv2.c_.j ca = k != null ? k.ca() : null;
        this.f = ca;
        if (ca != null) {
            ca.a(this.p);
        }
        com.ss.avframework.livestreamv2.c_.j jVar = this.f;
        if (jVar != null) {
            jVar.a(this.q);
        }
        com.ss.avframework.livestreamv2.c_.j jVar2 = this.f;
        if (jVar2 != null) {
            jVar2.a(true, true);
        }
        com.ss.avframework.livestreamv2.c_.j jVar3 = this.f;
        if (jVar3 != null) {
            jVar3.a(false, true);
        }
        if (this.r.c == 2) {
            com.ss.avframework.livestreamv2.c_.j jVar4 = this.f;
            if (jVar4 != null) {
                jVar4.a(true, false);
            }
            com.ss.avframework.livestreamv2.c_.j jVar5 = this.f;
            if (jVar5 != null) {
                jVar5.a(false, false);
            }
        }
        com.ss.avframework.livestreamv2.c_.j jVar6 = this.f;
        if (jVar6 != null) {
            jVar6.a((j.f) ZeusTransformUtils.preCheckCast(new c(), j.f.class, "com.byted.broadcast.lite"));
        }
        com.ss.avframework.livestreamv2.c_.j jVar7 = this.f;
        if (jVar7 != null && (i2 = jVar7.i()) != null) {
            i2.b(1L);
        }
        com.ss.avframework.livestreamv2.c_.j jVar8 = this.f;
        if (jVar8 == null || (i = jVar8.i()) == null) {
            return;
        }
        i.a(0.5f);
    }

    /* compiled from: TTSDKLiveStream.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/pushstream/TTSDKLiveStream$createLiveStream$1", "Lcom/ss/avframework/livestreamv2/core/LiveCore$RtcExtraDataListener;", "onRtcData", "", "p0", "", "p1", "Ljava/nio/ByteBuffer;", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements j.f {
        c() {
        }
    }

    private final j.a k() {
        j.a aVar = new j.a();
        aVar.f(this.r.m);
        aVar.s(this.r.n);
        aVar.k(100);
        aVar.a((j.a.a) ZeusTransformUtils.preCheckCast(new d(), j.a.a.class, "com.byted.broadcast.lite"));
        aVar.a(this.r.a);
        aVar.d(this.r.G);
        aVar.a(5000L);
        aVar.t(this.r.g);
        aVar.o(this.r.d * 1000);
        aVar.p(this.r.f * 1000);
        aVar.q(this.r.e * 1000);
        aVar.m(this.r.k);
        aVar.n(this.r.l);
        aVar.e(this.r.w);
        aVar.a(false);
        aVar.x(2);
        aVar.y(this.r.r);
        aVar.B(this.r.r == 1 ? 128000 : 64000);
        aVar.w(this.r.q);
        aVar.i(this.r.x);
        aVar.b(this.r.F);
        aVar.z(this.r.o);
        aVar.C(5);
        aVar.l(this.r.B);
        aVar.c(this.r.A);
        aVar.a(this.r.z);
        aVar.r(this.r.y);
        aVar.a(this.r.C ? 1 : 0, true);
        aVar.a(this.r.D ? 1 : 0, false);
        aVar.c(this.r.E == null ? "" : this.r.E);
        aVar.A(this.r.M);
        aVar.g(this.r.H);
        IStreamBuildLifecycle iStreamBuildLifecycle = this.r.P;
        if (iStreamBuildLifecycle != null) {
            iStreamBuildLifecycle.a(aVar);
        }
        if (this.r.c == 2) {
            a(aVar, this.r);
            aVar.i(1);
            aVar.f(aVar.V());
            aVar.g(aVar.W());
            aVar.j(1);
        } else {
            aVar.f(this.r.i);
            aVar.g(this.r.j);
            aVar.j(2);
            aVar.b(this.r.I);
            aVar.a(this.r.K);
            aVar.a(this.r.J);
            aVar.d(this.r.L);
            aVar.e(false);
            SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_EFFECT_NEW_ENGINE_CONFIG;
            l.b(settingKey, "LiveConfigSettingKeys.LI…_EFFECT_NEW_ENGINE_CONFIG");
            aVar.b((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        }
        aVar.e(this.r.O);
        if (this.r.v != null) {
            aVar.a(this.r.v);
        }
        if (!this.r.N) {
            aVar.h(true);
        }
        if (this.r.h > 0) {
            aVar.h(this.r.h);
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TTSDKLiveStream.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "type", "", "kotlin.jvm.PlatformType", "obj", "Lorg/json/JSONObject;", "onLogMonitor"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements j.a.a {
        d() {
        }

        public final void a(String str, JSONObject jSONObject) {
            com.ss.avframework.livestreamv2.c_.f t;
            com.ss.avframework.livestreamv2.b_.a k;
            TTSDKLiveStream.this.e.put("rtmp_type", String.valueOf(TTSDKLiveStream.this.getR().c));
            Iterator it = TTSDKLiveStream.this.e.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (jSONObject != null) {
                    try {
                        jSONObject.put(str2, TTSDKLiveStream.this.e.get(str2));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(PushLogParamsHolder.a.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
                if (jSONObject != null) {
                    try {
                        jSONObject.put("cpu_soc", PushLogParamsHolder.a.a());
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
                Logger.d("cpu_soc = " + PushLogParamsHolder.a.a());
            }
            String c = GLThreadManager.c();
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c, CharSequence.class, "com.byted.broadcast.lite")) && jSONObject != null) {
                try {
                    jSONObject.put("gpu_name", c);
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
            try {
                TTSDKLiveStream.this.getR().s.a(str, jSONObject);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            com.ss.avframework.livestreamv2.j jVar = new com.ss.avframework.livestreamv2.j();
            com.ss.avframework.livestreamv2.c_.j jVar2 = TTSDKLiveStream.this.f;
            if (jVar2 != null && jVar2.a(jVar)) {
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite");
                com.ss.avframework.livestreamv2.c_.j jVar3 = TTSDKLiveStream.this.f;
                double d = -1.0d;
                double j = (jVar3 == null || (k = jVar3.k()) == null) ? -1.0d : k.j();
                double e5 = jVar.e();
                com.ss.avframework.livestreamv2.c_.j jVar4 = TTSDKLiveStream.this.f;
                if (jVar4 != null && (t = jVar4.t()) != null) {
                    d = t.b();
                }
                iPerformanceManager.setPushStreamInfo(j, e5, d);
                g gVar = TTSDKLiveStream.this.h;
                if (gVar != null) {
                    gVar.a(((float) jVar.f()) / 1000.0f);
                }
            }
            jVar.a();
        }
    }

    private final void a(j.a aVar, h hVar) {
        Point a2 = ScreenRecordSizeUtil.a.a(hVar.i, hVar.j, aVar.V(), aVar.W());
        aVar.m(a2.x);
        aVar.n(a2.y);
    }

    static /* synthetic */ void a(TTSDKLiveStream tTSDKLiveStream, int i, StreamErrorExtra streamErrorExtra, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            streamErrorExtra = (StreamErrorExtra) ZeusTransformUtils.preCheckCast((Object) null, StreamErrorExtra.class, "com.byted.broadcast.lite");
        }
        tTSDKLiveStream.a(i, streamErrorExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, StreamErrorExtra streamErrorExtra) {
        this.n.removeCallbacksAndMessages(null);
        g gVar = this.h;
        if (gVar != null) {
            gVar.a(i, streamErrorExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(int i, int i2, int i3) {
        String str = "INFO (" + i + ',' + i2 + ',' + i3 + ") ";
        switch (i) {
            case 1:
                return str + "starting_publish";
            case 2:
                return str + "started_publish";
            case 3:
                return str + "stoped_publish";
            case 4:
                return str + "video_starting_capture";
            case 5:
                return str + "video_started_capture";
            case 6:
                return str + "video_stoped_capture";
            case 7:
                return str + "audio_starting_capture";
            case 8:
                return str + "audio_started_capture";
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                return str + "audio_stoped_capture";
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                return str + "rtmp_connecting";
            case 11:
                return str + "rtmp_connected";
            case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                return str + "rtmp_connect_fail";
            case 13:
                return str + "network too weak";
            case 14:
                return str + "rtmp_disconnected";
            case 15:
                return str + "rtmp_reconnecting";
            case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                return str + "video_encoder_format_changed";
            default:
                return str + "UNKONW???";
        }
    }
}
