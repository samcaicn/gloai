package com.ss.bytertc.engine.d_;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.bytertc.base.a.a;
import com.ss.bytertc.engine.NativeFunctions;
import com.ss.bytertc.engine.NativePositionAudioRender;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.c_.i;
import com.ss.bytertc.engine.e_;
import com.ss.bytertc.engine.f_;
import com.ss.bytertc.engine.f_.d;
import com.ss.bytertc.engine.g;
import com.ss.bytertc.engine.h;
import com.ss.bytertc.engine.handler.NativeAudioProcessor;
import com.ss.bytertc.engine.handler.RTCASREngineEventHandler;
import com.ss.bytertc.engine.handler.RTCAudioDeviceEventHandler;
import com.ss.bytertc.engine.handler.RTCAudioFrameObserver;
import com.ss.bytertc.engine.handler.RTCEngineEventHandler;
import com.ss.bytertc.engine.handler.RTCEngineInternalEventHandler;
import com.ss.bytertc.engine.handler.RTCExternalVideoEncoderEventHandler;
import com.ss.bytertc.engine.handler.RTCLocalEncodedVideoFrameObserver;
import com.ss.bytertc.engine.handler.RTCMetadataObserver;
import com.ss.bytertc.engine.handler.RTCRemoteEncodedVideoFrameObserver;
import com.ss.bytertc.engine.handler.RTCVideoFrameObserver;
import com.ss.bytertc.engine.handler.RTCVideoProcessor;
import com.ss.bytertc.engine.handler.a;
import com.ss.bytertc.engine.live.LiveTranscodingObserver;
import com.ss.bytertc.engine.live.b;
import com.ss.bytertc.engine.utils.a;
import com.ss.bytertc.engine.utils.c;
import com.ss.bytertc.engine.utils.e;
import com.ss.bytertc.engine.video.d;
import com.ss.ttm.player.MediaFormat;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGLContext;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.EglBase;
import org.webrtc.m;

/* compiled from: RTCEngineImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends f {
    private static String aa = null;
    private static a b = null;
    private static boolean c = false;
    private boolean A;
    private boolean B;
    private int C;
    private long D;
    private b E;
    private boolean F;
    private Runnable G;
    private RTCVideoFrameObserver H;
    private RTCVideoProcessor I;
    private RTCAudioFrameObserver J;
    private NativeAudioProcessor K;
    private RTCExternalVideoEncoderEventHandler L;
    private RTCLocalEncodedVideoFrameObserver M;
    private RTCRemoteEncodedVideoFrameObserver N;
    private com.ss.bytertc.engine.a_.a O;
    private boolean P;
    private EglBase Q;
    private HandlerThread R;
    private Handler S;
    private RTCMetadataObserver U;
    private LiveTranscodingObserver V;
    private boolean W;
    private PluginBroadcastReceiver ab;
    private RTCASREngineEventHandler ac;
    private com.ss.bytertc.engine.a ad;
    private NativePositionAudioRender ae;
    private c.b af;
    private a.InterfaceC0048a ag;
    private a.InterfaceC0041a ah;

    /* renamed from: f, reason: collision with root package name */
    private WeakReference<com.ss.bytertc.engine.handler.a> f948f;

    /* renamed from: g, reason: collision with root package name */
    private WeakReference<com.ss.bytertc.engine.b> f949g;
    private com.ss.bytertc.engine.live.a h;
    private RTCEngineEventHandler i;
    private RTCEngineInternalEventHandler j;
    private Context k;
    private e l;
    private e m;
    private String n;
    private EnumC0043a o;
    private String p;
    private String q;
    private String r;
    private String s;
    private boolean t;
    private boolean u;
    private int v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* renamed from: d, reason: collision with root package name */
    private static com.ss.bytertc.engine.f_.e f946d = new com.ss.bytertc.engine.f_.a();

    /* renamed from: e, reason: collision with root package name */
    private static d f947e = new d();
    private static g T = null;
    private static RTCAudioDeviceEventHandler X = null;
    private static com.ss.bytertc.engine.d Y = null;
    private static String Z = "";

    /* compiled from: RTCEngineImpl.java */
    /* renamed from: com.ss.bytertc.engine.d_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    enum EnumC0043a {
        IDLE,
        IN_ROOM,
        DESTORY;

    }

    static {
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c.a aVar, String str, Throwable th) {
        com.ss.bytertc.engine.handler.a c2 = c();
        if (c2 != null) {
            try {
                c2.a(aVar, str, th);
            } catch (Exception e2) {
                c.d("RtcEngineImpl", "Exception in App thread when handler onLoggerMessage , e : " + e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(int i) {
        NativeFunctions.nativeSetAppState(this.D, i == 1 ? "active" : "background");
    }

    public com.ss.bytertc.engine.handler.a(Context context, String str, com.ss.bytertc.engine.handler.a aVar, final Object obj, JSONObject jSONObject) throws IllegalStateException {
        int i;
        String str2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.t = false;
        this.u = false;
        this.v = 0;
        this.w = false;
        this.x = true;
        this.y = false;
        this.z = false;
        this.A = true;
        this.B = true;
        this.C = 2;
        this.D = -1L;
        this.E = null;
        this.F = false;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.M = null;
        this.N = null;
        this.P = true;
        this.Q = null;
        this.U = null;
        this.V = null;
        this.W = true;
        this.ab = null;
        this.ad = null;
        this.ae = null;
        this.af = new c.b() { // from class: com.ss.bytertc.engine.d_.-$$Lambda$a$Cl0h8MccZdHV9JS0KVV5-GMUhbw
            @Override // com.ss.bytertc.engine.utils.c.b
            public final void onLoggerMessage(c.a aVar2, String str3, Throwable th) {
                a.this.a(aVar2, str3, th);
            }
        };
        this.ag = new com.ss.bytertc.engine.handler.a.InterfaceC0048a() { // from class: com.ss.bytertc.engine.d_.-$$Lambda$a$ppTJ36V6HLGHIBttabY4wh6y0FQ
            @Override // com.ss.bytertc.engine.utils.a.InterfaceC0048a
            public final void callback(int i2) {
                a.this.c(i2);
            }
        };
        this.ah = new com.ss.bytertc.engine.handler.a.InterfaceC0041a() { // from class: com.ss.bytertc.engine.d_.-$$Lambda$a$a-rWegIy7j_UXQ7lorDuIQ5qOfs
            @Override // com.ss.bytertc.base.a.a.InterfaceC0041a
            public final void call(int i2) {
                a.this.b(i2);
            }
        };
        c.a("RtcEngineImpl", "create RtcEngineImpl with appId: " + str);
        if (c && str != null) {
            b = this;
            HandlerThread handlerThread = new HandlerThread("rtc_egl_thread");
            this.R = handlerThread;
            handlerThread.start();
            com.ss.bytertc.engine.a_.a aVar2 = new com.ss.bytertc.engine.a_.a();
            this.O = aVar2;
            aVar2.a();
            Handler handler = new Handler(this.R.getLooper());
            this.S = handler;
            m.a(handler, new Runnable() { // from class: com.ss.bytertc.engine.d_.-$$Lambda$a$8h5qi7Ctq1VyVycQ1CuI95XO6v4
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.b(obj);
                }
            });
            Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.k = wrapperContext;
            aa = wrapperContext.getPackageName();
            this.n = str;
            this.o = EnumC0043a.IDLE;
            this.f948f = new WeakReference<>(aVar);
            c.a(this.af);
            JSONObject a = a(jSONObject, context2);
            this.i = new RTCEngineEventHandler(this);
            this.j = new RTCEngineInternalEventHandler(this);
            this.l = new e();
            this.m = new e();
            this.H = new RTCVideoFrameObserver();
            this.J = new RTCAudioFrameObserver(this);
            this.K = new NativeAudioProcessor(this);
            this.I = new RTCVideoProcessor(this);
            this.M = new RTCLocalEncodedVideoFrameObserver(this);
            this.N = new RTCRemoteEncodedVideoFrameObserver(this);
            this.U = new RTCMetadataObserver(this);
            this.V = new LiveTranscodingObserver();
            this.ac = new RTCASREngineEventHandler();
            this.L = new RTCExternalVideoEncoderEventHandler(this);
            try {
                long nativeCreateEngine = NativeFunctions.nativeCreateEngine((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.k.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str, this.i, a == null ? "" : a.toString());
                this.D = nativeCreateEngine;
                if (nativeCreateEngine == -1) {
                    c.d("RtcEngineImpl", "create native engine error, native engine is invalid.");
                } else {
                    NativeFunctions.nativeRegisterInternalEventObserver(nativeCreateEngine, this.j);
                }
                com.ss.bytertc.base.a.a aVar3 = new com.ss.bytertc.base.a.a(this.ah);
                this.ab = aVar3;
                com.ss.bytertc.base.a.b.registerReceiver(context2, aVar3);
                com.ss.bytertc.engine.utils.a.a(context2).a(context2, this.ag);
                return;
            } catch (UnsatisfiedLinkError e2) {
                e2.printStackTrace();
                throw new UnsatisfiedLinkError("rtc loader info:" + f947e.toString() + " exception info:" + e2.getStackTrace().toString());
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        if (c) {
            i = -1005;
            str2 = "app id is null";
        } else {
            i = -1072;
            str2 = "rtc sdk load so failed";
        }
        try {
            jSONObject2.put("event_key", "rtc_error");
            jSONObject2.put("rtc_app_id", str);
            jSONObject2.put(MonitorConstants.EXTRA_DEVICE_ID, Z);
            jSONObject2.put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, i);
            jSONObject2.put("message", str2);
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("rtc_timestamp", System.currentTimeMillis());
            jSONObject2.put("os", "android");
            jSONObject2.put("product_line", "rtc");
            jSONObject2.put("report_version", 5);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        if (aVar != null) {
            aVar.a("live_webrtc_monitor_log", jSONObject2);
            aVar.a(i);
        }
        c.d("RtcEngineImpl", str2);
        throw new IllegalStateException("Create engine failed " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Object obj) {
        a(obj);
        this.Q.d();
        this.Q.g();
        NativeFunctions.nativeSetHardWareEncodeContext();
        this.Q.h();
    }

    private JSONObject a(JSONObject jSONObject, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String path = context2.getFilesDir().getPath();
        if (path == null || path.isEmpty()) {
            path = "/data/data/" + context2.getPackageName() + "/files";
        }
        try {
            jSONObject.put("rtc.log_location", path + "/rtc_log");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public com.ss.bytertc.engine.handler.a c() {
        return (com.ss.bytertc.engine.handler.a) ZeusTransformUtils.preCheckCast(this.f948f.get(), com.ss.bytertc.engine.handler.a.class, "com.byted.broadcast.lite");
    }

    public void com.ss.bytertc.engine.handler.a(com.ss.bytertc.engine.handler.a aVar) {
        c.a("RtcEngineImpl", "setRtcEngineEventHandler");
        this.f948f = new WeakReference<>(aVar);
    }

    public void d() {
        c.a("RtcEngineImpl", "destroy RtcEngineImpl.");
        if (this.D == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, no need to destroy now.");
            return;
        }
        this.o = EnumC0043a.DESTORY;
        com.ss.bytertc.base.a.b.unregisterReceiver(this.k, this.ab);
        this.ab = null;
        NativePositionAudioRender nativePositionAudioRender = this.ae;
        if (nativePositionAudioRender != null) {
            nativePositionAudioRender.a();
            this.ae = null;
        }
        NativeFunctions.nativeDestroyEngine(this.D);
        NativeFunctions.nativeClearHardWareEncodeContext();
        this.D = -1L;
        this.W = true;
        this.P = true;
        this.l.a();
        this.l = null;
        this.m.a();
        this.m = null;
        this.I.a();
        this.I = null;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ss.bytertc.engine.d_.-$$Lambda$a$XTcfibb2oKelmIZ6dPHQrf2ew3w
            @Override // java.lang.Runnable
            public final void run() {
                a.this.m();
            }
        });
        com.ss.bytertc.engine.utils.a.a(this.k).a(this.ag).b(this.k);
        m.a(this.S, new Runnable() { // from class: com.ss.bytertc.engine.d_.-$$Lambda$a$IghzeZASiMWRTgHvN0u2y52HVvo
            @Override // java.lang.Runnable
            public final void run() {
                a.this.l();
            }
        });
        HandlerThread handlerThread = this.R;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        com.ss.bytertc.engine.a_.a aVar = this.O;
        if (aVar != null) {
            aVar.b();
        }
        c.a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        Runnable runnable = this.G;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        EglBase eglBase = this.Q;
        if (eglBase != null) {
            eglBase.f();
            this.Q = null;
        }
    }

    public static int a(String str) {
        if (str == null) {
            return -1;
        }
        Z = str;
        if (c) {
            return NativeFunctions.nativeSetDeviceId(str);
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r3 != 3) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int com.ss.bytertc.engine.handler.a(com.ss.bytertc.engine.e_.d r3) {
        /*
            boolean r0 = com.ss.bytertc.engine.d_.a.c
            if (r0 != 0) goto L6
            r3 = -1
            return r3
        L6:
            int[] r0 = com.ss.bytertc.engine.d_.a.AnonymousClass1.a
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 2
            r1 = 1
            r2 = 0
            if (r3 == r1) goto L18
            if (r3 == r0) goto L1a
            r1 = 3
            if (r3 == r1) goto L1b
        L18:
            r0 = 0
            goto L1b
        L1a:
            r0 = 1
        L1b:
            int r3 = com.ss.bytertc.engine.NativeFunctions.nativeSetEnv(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.engine.d_.a.a(com.ss.bytertc.engine.e$d):int");
    }

    public void e() {
        c.a("RtcEngineImpl", "startAudioCapture");
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, startAudioCapture failed.");
        } else {
            NativeFunctions.nativeStartAudioCapture(j);
        }
    }

    public void f() {
        c.a("RtcEngineImpl", "stopAudioCapture");
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, stopAudioCapture failed.");
        } else {
            NativeFunctions.nativeStopAudioCapture(j);
        }
    }

    public static int b(String str) {
        if (!c || str == null || str.isEmpty()) {
            return -1;
        }
        return NativeFunctions.nativeSetParameters(str);
    }

    public int a(boolean z) {
        c.a("RtcEngineImpl", "setUserVisibility. enable : " + z);
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, setUserVisibility failed.");
            return -1;
        }
        NativeFunctions.nativeSetUserVisibility(j, z);
        return 0;
    }

    public boolean a(int i, int i2) {
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, setMixedAudioFrameParameters failed.");
            return false;
        }
        NativeFunctions.nativeSetMixedAudioFrameParameters(j, i, i2);
        return true;
    }

    public int a(com.ss.bytertc.engine.b bVar) {
        com.ss.bytertc.engine.b bVar2 = (com.ss.bytertc.engine.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.bytertc.engine.b_.class, "com.byted.broadcast.lite");
        this.f949g = new WeakReference<>(bVar2);
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, registerAudioFrameObserver failed.");
            return -1;
        }
        if (bVar2 == null) {
            NativeFunctions.nativeSetAudioFrameObserver(j, null);
            return 0;
        }
        NativeFunctions.nativeSetAudioFrameObserver(j, this.J);
        return 0;
    }

    public int a(String str, String str2, UserInfo userInfo, e.b bVar) {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append("joinChannel with token: ");
        sb.append(str);
        sb.append(" , roomId: ");
        sb.append(str2);
        sb.append(" and uid: ");
        sb.append(userInfo == null ? "" : userInfo.a());
        c.a("RtcEngineImpl", sb.toString());
        if (this.o != EnumC0043a.IDLE) {
            return -4;
        }
        if (this.D == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, joinChannel failed.");
            return -3;
        }
        if (userInfo == null) {
            c.d("RtcEngineImpl", "userInfo is null, joinChannel failed");
            return -2;
        }
        if (userInfo.a() == null || userInfo.a().isEmpty()) {
            c.d("RtcEngineImpl", "uid is invalid, joinChannel failed.");
            return -2;
        }
        if (str2 == null || str2.isEmpty()) {
            c.d("RtcEngineImpl", "channel is invalid, joinChannel failed.");
            return -1;
        }
        this.o = EnumC0043a.IN_ROOM;
        this.p = str2;
        this.q = userInfo.a();
        int i2 = AnonymousClass1.f950d[bVar.ordinal()];
        if (i2 == 1) {
            i = 2;
        } else if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    i = 1;
                } else if (i2 == 5) {
                    i = 4;
                }
            }
            i = 0;
        } else {
            i = 3;
        }
        return Math.min(NativeFunctions.nativeJoinRoom(this.D, str, str2, userInfo, i), 0);
    }

    public int g() {
        c.a("RtcEngineImpl", "leaveChannel");
        if (this.D == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, leaveChannel failed.");
            return -1;
        }
        this.o = EnumC0043a.IDLE;
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        WeakReference<com.ss.bytertc.engine.handler.a> weakReference = this.f948f;
        com.ss.bytertc.engine.handler.a aVar = weakReference == null ? null : (com.ss.bytertc.engine.handler.a) ZeusTransformUtils.preCheckCast(weakReference.get(), com.ss.bytertc.engine.handler.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.a((a.C0045a) null);
        }
        NativeFunctions.nativeLeaveRoom(this.D);
        return 0;
    }

    public static String h() {
        if (!c) {
            return "";
        }
        try {
            NativeFunctions.nativeGetSDKVersion();
            return NativeFunctions.nativeGetSDKVersion();
        } catch (UnsatisfiedLinkError e2) {
            e2.printStackTrace();
            throw new UnsatisfiedLinkError("rtc loader info:" + f947e.toString() + " exception info:" + e2.getStackTrace().toString());
        }
    }

    public boolean i() {
        Context context = this.k;
        if (context == null) {
            return false;
        }
        return ((AudioManager) ZeusTransformUtils.preCheckCast(context.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite")).isSpeakerphoneOn();
    }

    public void com.ss.bytertc.engine.handler.a(com.ss.bytertc.engine.c_.f fVar) {
        c.a("RtcEngineImpl", "muteLocalAudio " + fVar.a());
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, muteLocalAudio failed.");
        } else {
            NativeFunctions.nativeMuteLocalAudio(j, fVar.a());
        }
    }

    public void b(com.ss.bytertc.engine.c_.f fVar) {
        c.a("RtcEngineImpl", "muteAllRemoteAudio: " + fVar.a());
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, muteAllRemoteAudio failed.");
        } else {
            NativeFunctions.nativeMuteAllRemoteAudio(j, fVar.a());
        }
    }

    public void com.ss.bytertc.engine.handler.a(String str, com.ss.bytertc.engine.c_.f fVar) {
        c.a("RtcEngineImpl", "muteRemoteAudio, uid: " + str + " , muted: " + fVar.a());
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, muteRemoteAudio failed.");
        } else if (str == null) {
            c.d("RtcEngineImpl", "muteRemoteAudio, uid is null mute failed.");
        } else {
            NativeFunctions.nativeMuteRemoteAudio(j, str, fVar.a());
        }
    }

    public int b(String str, com.ss.bytertc.engine.c_.f fVar) {
        c.a("RtcEngineImpl", "muteRemoteVideoStream, uid: " + str + " , muted: " + (fVar == com.ss.bytertc.engine.c_.f.MUTE_STATE_ON));
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, muteRemoteVideo failed.");
            return -1;
        }
        if (str == null) {
            c.d("RtcEngineImpl", "muteRemoteVideoStream, uid is null mute failed");
            return -2;
        }
        NativeFunctions.nativeMuteRemoteVideo(j, str, fVar.a());
        return 0;
    }

    public void c(com.ss.bytertc.engine.c_.f fVar) {
        c.a("RtcEngineImpl", "muteLocalVideo: " + fVar.toString());
        if (this.D == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, muteLocalVideoStream failed.");
        }
        NativeFunctions.nativeMuteLocalVideo(this.D, fVar.a());
    }

    public int d(com.ss.bytertc.engine.c_.f fVar) {
        c.a("RtcEngineImpl", "muteAllRemoteVideoStreams: " + (fVar == com.ss.bytertc.engine.c_.f.MUTE_STATE_ON));
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, muteAllRemoteVideoStreams failed.");
            return -1;
        }
        NativeFunctions.nativeMuteAllRemoteVideo(j, fVar.a());
        return 0;
    }

    public void a(int i) {
        c.a("RtcEngineImpl", "setAudioVolumeIndicationInterval interval: " + i);
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, setAudioVolumeIndicationInterval failed.");
        } else {
            NativeFunctions.nativeSetAudioVolumeIndicationInterval(j, i);
        }
    }

    public void a(i iVar) {
        this.w = iVar == i.VIDEO_SOURCE_TYPE_EXTERNAL;
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, setVideoInputType failed.");
        } else {
            NativeFunctions.nativeSetVideoSourceType(j, iVar.a());
        }
    }

    @Override // com.ss.bytertc.engine.e
    public void a(b bVar, com.ss.bytertc.engine.live.a aVar) {
        com.ss.bytertc.engine.live.a aVar2 = (com.ss.bytertc.engine.live.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.bytertc.engine.live.a.class, "com.byted.broadcast.lite");
        this.h = aVar2;
        LiveTranscodingObserver liveTranscodingObserver = this.V;
        if (liveTranscodingObserver != null) {
            liveTranscodingObserver.a(aVar2);
        }
        c.a("RtcEngineImpl", "enableLiveTranscoding...");
        if (bVar == null) {
            c.a("RtcEngineImpl", "enableLiveTranscoding...liveTranscode is null, no effect, please check.");
            return;
        }
        if (this.D == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, enableLiveTranscoding failed.");
            return;
        }
        this.F = true;
        this.E = bVar;
        bVar.c("started");
        JSONObject d2 = this.E.d();
        if (d2 == null) {
            return;
        }
        String jSONObject = d2.toString();
        c.a("RtcEngineImpl", "enableLiveTranscoding...liveTranscodeJson: " + jSONObject);
        NativeFunctions.nativeStartLiveTranscoding(this.D, jSONObject, this.V);
    }

    @Override // com.ss.bytertc.engine.e
    public void b() {
        c.a("RtcEngineImpl", "disableLiveTranscoding...");
        this.F = false;
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, disableLiveTranscoding failed.");
        } else {
            NativeFunctions.nativeStopLiveTranscoding(j);
        }
    }

    @Override // com.ss.bytertc.engine.e
    public void a(b bVar) {
        c.a("RtcEngineImpl", "updateLiveTranscoding...");
        if (bVar == null) {
            c.a("RtcEngineImpl", "updateLiveTranscoding...mLiveTranscoding is null, no effect, please check.");
            return;
        }
        if (this.D == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, updateLiveTranscoding failed.");
            return;
        }
        bVar.c("layoutChanged");
        String jSONObject = bVar.d().toString();
        c.a("RtcEngineImpl", "updateLiveTranscoding...liveTranscodeJson: " + jSONObject);
        NativeFunctions.nativeUpdateLiveTranscoding(this.D, jSONObject);
    }

    public int com.ss.bytertc.engine.handler.a(com.ss.bytertc.engine.c_.c cVar) {
        c.a("RtcEngineImpl", "setAudioPlaybackDevice: " + cVar.a());
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, setAudioPlaybackDevice failed.");
            return -1;
        }
        return NativeFunctions.nativeSetAudioPlaybackDevice(j, cVar.a());
    }

    public int a(List<h> list) {
        return com.ss.bytertc.engine.handler.a((List<h>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), d.a_.ORIENTATION_MODE_ADAPTIVE);
    }

    public int a(List<h> list, d.a aVar) {
        List<h> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.D == 0) {
            c.d("RtcEngineImpl", "native engine is invalid, setVideoResolutions failed.");
            return -1;
        }
        com.ss.bytertc.engine.c_.g.a().a(aVar);
        com.ss.bytertc.engine.handler.a(com.ss.bytertc.engine.c_.h.STREAM_INDEX_MAIN, list2);
        return 0;
    }

    public int com.ss.bytertc.engine.handler.a(com.ss.bytertc.engine.c_.h hVar, List<h> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            list2 = new ArrayList();
        }
        if (this.D == 0) {
            c.d("RtcEngineImpl", "native engine is invalid, setVideoResolutions failed.");
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            h hVar2 = (h) ZeusTransformUtils.preCheckCast(it.next(), h.class, "com.byted.broadcast.lite");
            if (hVar == com.ss.bytertc.engine.c_.h.STREAM_INDEX_MAIN && !hVar2.a()) {
                c.d("RtcEngineImpl", "setVideoResolutions with illegal params");
                return -2;
            }
            arrayList.add(new com.ss.bytertc.engine.c(hVar2));
        }
        NativeFunctions.nativeSetVideoEncoderConfig(this.D, hVar.a(), arrayList);
        return 0;
    }

    public void a(e.g gVar, e.g gVar2) {
        c.a("RtcEngineImpl", "enableAutoSubscribe: audio:" + gVar + ", video: " + gVar2);
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, enableAutoSubscribe failed.");
        } else {
            NativeFunctions.nativeEnableAutoSubscribe(j, gVar.a(), gVar2.a());
        }
    }

    /* compiled from: RTCEngineImpl.java */
    /* renamed from: com.ss.bytertc.engine.d_.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        /* renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f950d;

        /* renamed from: e, reason: collision with root package name */
        static final /* synthetic */ int[] f951e;

        /* renamed from: f, reason: collision with root package name */
        static final /* synthetic */ int[] f952f;

        static {
            int[] iArr = new int[e.f.values().length];
            f952f = iArr;
            try {
                iArr[e.f.RTC_SUBSCRIBE_MEDIA_TYPE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f952f[e.f.RTC_SUBSCRIBE_MEDIA_TYPE_AUDIO_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f952f[e.f.RTC_SUBSCRIBE_MEDIA_TYPE_VIDEO_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f952f[e.f.RTC_SUBSCRIBE_MEDIA_TYPE_AUDIO_AND_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.EnumC0044e.values().length];
            f951e = iArr2;
            try {
                iArr2[e.EnumC0044e.RTC_PAUSE_RESUME_CONTROL_AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f951e[e.EnumC0044e.RTC_PAUSE_RESUME_CONTROL_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f951e[e.EnumC0044e.RTC_PAUSE_RESUME_CONTROL_AUDIO_AND_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[e.b.values().length];
            f950d = iArr3;
            try {
                iArr3[e.b.CHANNEL_PROFILE_GAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f950d[e.b.CHANNEL_PROFILE_CLOUD_GAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f950d[e.b.CHANNEL_PROFILE_COMMUNICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f950d[e.b.CHANNEL_PROFILE_LIVE_BROADCASTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f950d[e.b.CHANNEL_PROFILE_LOW_LATENCY.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr4 = new int[e.c.values().length];
            c = iArr4;
            try {
                iArr4[e.c.CLIENT_ROLE_BROADCASTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                c[e.c.CLIENT_ROLE_SILENT_AUDIENCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr5 = new int[e.a.values().length];
            b = iArr5;
            try {
                iArr5[e.a.AUDIO_SCENARIO_MUSIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[e.a.AUDIO_SCENARIO_HIGHQUALITY_COMMUNICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[e.a.AUDIO_SCENARIO_COMMUNICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[e.a.AUDIO_SCENARIO_MEDIA.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                b[e.a.AUDIO_SCENARIO_GAME_STREAMING.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            int[] iArr6 = new int[e.d.values().length];
            a = iArr6;
            try {
                iArr6[e.d.ENV_PRODUCT.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[e.d.ENV_BOE.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[e.d.ENV_TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public void com.ss.bytertc.engine.handler.a(com.ss.bytertc.engine.c_.b bVar, com.ss.bytertc.engine.c_.b bVar2) {
        if (this.D == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, enableExternalAudioDevice failed.");
            return;
        }
        if (bVar.a == null || bVar.b == null || bVar2.a == null || bVar2.b == null) {
            c.d("RtcEngineImpl", "parameter is invalid, EnableExternalAudioDevice failed.");
        } else {
            NativeFunctions.nativeEnableExternalAudioDevice(this.D, bVar.a.a(), bVar.b.a(), bVar2.a.a(), bVar2.b.a());
        }
    }

    public void j() {
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, disableExternalAudioDevice failed.");
        } else {
            NativeFunctions.nativeDisableExternalAudioDevice(j);
        }
    }

    private static void k() {
        if (c) {
            f946d.c("volcenginertc");
        } else {
            if (a != null) {
                c = true;
                boolean a = a.a("bytenn") & true;
                c = a;
                boolean a2 = a & a.a("byteaudio");
                c = a2;
                boolean a3 = a2 & a.a("volcenginertc");
                c = a3;
                if (a3) {
                    f946d.a("volcenginertc");
                } else {
                    f946d.b("volcenginertc");
                }
                f947e.b(a.getClass().getSimpleName());
            } else {
                try {
                    System.loadLibrary("bytenn");
                    System.loadLibrary("byteaudio");
                    System.loadLibrary("volcenginertc");
                    c = true;
                    f946d.a("volcenginertc");
                    f947e.b("System.loader");
                } catch (UnsatisfiedLinkError e2) {
                    c.b("RtcEngineImpl", "Failed to load native library: volcenginertc", e2);
                }
                f946d.b("volcenginertc");
            }
            f947e.a(c);
            f947e.a(System.currentTimeMillis());
            f947e.a(com.ss.bytertc.engine.e_.a());
        }
        f947e.a();
    }

    private void a(Object obj) {
        if (obj == null) {
            this.Q = EglBase.CC.a();
            this.t = false;
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, EGLContext.class)) {
            this.Q = EglBase.CC.a((EGLContext) ZeusTransformUtils.preCheckCast(obj, EGLContext.class, "com.byted.broadcast.lite"), EglBase.b);
        } else if (ZeusTransformUtils.instanceOf(obj, android.opengl.EGLContext.class)) {
            this.Q = EglBase.CC.a((android.opengl.EGLContext) ZeusTransformUtils.preCheckCast(obj, android.opengl.EGLContext.class, "com.byted.broadcast.lite"), EglBase.b);
        } else if (ZeusTransformUtils.instanceOf(obj, EglBase.class)) {
            this.Q = EglBase.CC.a(((EglBase) ZeusTransformUtils.preCheckCast(obj, EglBase.class, "com.byted.broadcast.lite")).e(), EglBase.b);
        } else {
            this.Q = EglBase.CC.a();
        }
        this.t = true;
    }

    public int c(String str) {
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, setBusinessId failed.");
            return -1;
        }
        return NativeFunctions.nativeSetBusinessId(j, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i) {
        long j = this.D;
        if (j == -1) {
            c.d("RtcEngineImpl", "native engine is invalid, SetNetworkType failed.");
        } else {
            NativeFunctions.nativeSetNetworkType(j, i);
        }
    }
}
