package com.bytedance.ies.xelement.audiott;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.audiott.bean.PlayModel;
import com.bytedance.ies.xelement.audiott.bean.PlayerModel;
import com.bytedance.ies.xelement.audiott.bean.XAudioSrc;
import com.bytedance.ies.xelement.audiott.transform.ITransformer;
import com.bytedance.ies.xelement.audiott.transform.LynxContextTransformer;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.lynx.tasm.base.LLog;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: AudioEnginePlayer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001lB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u000eH\u0002J\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u00020\u000eJ\u0006\u00105\u001a\u00020$J\u0006\u00106\u001a\u00020$J\u0006\u00107\u001a\u00020\u000eJ\u0006\u00108\u001a\u000203J\u0006\u00109\u001a\u00020$J\u0012\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u000bH\u0002J\u000e\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020\u0012J\u001a\u0010?\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u00192\u0006\u0010A\u001a\u00020$H\u0016J\u0012\u0010B\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010C\u001a\u00020;2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u001a\u0010F\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u00192\u0006\u0010G\u001a\u00020$H\u0016J\u001a\u0010H\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u00192\u0006\u0010I\u001a\u00020$H\u0016J\u0012\u0010J\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010K\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010L\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010M\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u00192\u0006\u00101\u001a\u00020$H\u0016J\b\u0010N\u001a\u00020;H\u0002J\u0012\u0010O\u001a\u00020;2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\"\u0010R\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010\u00192\u0006\u0010S\u001a\u00020$2\u0006\u0010T\u001a\u00020$H\u0016J\u0010\u0010U\u001a\u00020;2\u0006\u0010V\u001a\u00020$H\u0016J\u0006\u0010W\u001a\u00020;J\u0006\u0010X\u001a\u00020;J\u0006\u0010Y\u001a\u00020;J\u000e\u0010Z\u001a\u00020;2\u0006\u0010[\u001a\u00020\u0007J\"\u0010\\\u001a\u00020;2\u0006\u0010]\u001a\u00020$2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020;0_J\u000e\u0010`\u001a\u00020;2\u0006\u0010a\u001a\u00020\u0012J\u000e\u0010b\u001a\u00020;2\u0006\u0010c\u001a\u00020\u000eJ\u001a\u0010d\u001a\u00020;2\u0012\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0010J\u000e\u0010f\u001a\u00020;2\u0006\u0010g\u001a\u00020\u0012J\u000e\u0010h\u001a\u00020;2\u0006\u0010[\u001a\u00020\u0007J\u000e\u0010i\u001a\u00020;2\u0006\u00101\u001a\u00020\u000eJ\u000e\u0010j\u001a\u00020;2\u0006\u0010c\u001a\u00020\u000eJ\u0006\u0010k\u001a\u00020;R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010 \u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020$X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\u000e\u0010-\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/AudioEnginePlayer;", "Lcom/ss/ttvideoengine/VideoEngineListener;", "Lcom/ss/ttvideoengine/VideoEngineInfoListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mAudioPlayerCallback", "Lcom/bytedance/ies/xelement/audiott/IAudioPlayerCallback;", "mCurrentDataSource", "Lcom/bytedance/ies/xelement/audiott/bean/XAudioSrc;", "mCurrentPlayable", "Lcom/bytedance/ies/xelement/audiott/bean/Playable;", "mCustomHeaders", "", "", "mDataTransformer", "Lcom/bytedance/ies/xelement/audiott/transform/ITransformer;", "mEnableAsync", "", "mEnableEngineAsync", "getMEnableEngineAsync$x_element_audio_tt_newelement", "()Z", "setMEnableEngineAsync$x_element_audio_tt_newelement", "(Z)V", "mEnginePlayer", "Lcom/ss/ttvideoengine/TTVideoEngine;", "mGson", "Lcom/google/gson/Gson;", "getMGson", "()Lcom/google/gson/Gson;", "mGson$delegate", "Lkotlin/Lazy;", "mIsAutoPlay", "mIsLoop", "mLoadingDataSource", "mPlayerStatus", "", "getMPlayerStatus$x_element_audio_tt_newelement", "()I", "setMPlayerStatus$x_element_audio_tt_newelement", "(I)V", "mPlayerType", "mUpdateTimeInterval", "getMUpdateTimeInterval$x_element_audio_tt_newelement", "setMUpdateTimeInterval$x_element_audio_tt_newelement", "mUserOperation", "mainThreadHandler", "Landroid/os/Handler;", "createTypedPlayer", "type", "getCacheDuration", "", "getCurrentSrcId", "getCurrentTime", "getDuration", "getLoadingSrcId", "getPlayBitrate", "getPlaybackState", "handleResourceLoad", "", "playable", "mute", "isMute", "onBufferingUpdate", "engine", "percent", "onCompletion", LynxVideoManagerLite.EVENT_ON_ERROR, PlayerMonitorEvent.LEVEL_ERROR, "Lcom/ss/ttvideoengine/utils/Error;", "onLoadStateChanged", "loadState", "onPlaybackStateChanged", "playbackState", "onPrepare", "onPrepared", "onRenderStart", "onStreamChanged", "onTimeUpdated", "onVideoEngineInfos", "videoEngineInfos", "Lcom/ss/ttvideoengine/VideoEngineInfos;", "onVideoSizeChanged", "width", "height", "onVideoStatusException", "status", "pause", "play", "release", "removeAudioPlayerCallbacks", "audioPlayerCallback", "seek", "msec", "action", "Lkotlin/Function1;", "setAudioPlay", "autoPlay", "setCustomHeaders", "jsonStr", "setDataTransformer", "trans", "setLoop", "loop", "setPlaybackListener", "setPlayerType", "setSrc", "stop", "Companion", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.audiott.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AudioEnginePlayer implements VideoEngineInfoListener, VideoEngineListener {
    public static final a a = new a(null);
    private final Handler b;
    private String c;
    private boolean d;
    private TTVideoEngine e;
    private IAudioPlayerCallback f;
    private XAudioSrc g;
    private XAudioSrc h;
    private PlayerModel i;
    private final g j;
    private ITransformer<XAudioSrc, PlayerModel> k;
    private boolean l;
    private boolean m;
    private Map<String, String> n;
    private volatile int o;
    private int p;
    private int q;
    private boolean r;
    private final Context s;

    /* compiled from: AudioEnginePlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "onCompletion"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.audiott.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c {
        final /* synthetic */ Function1 a;

        c(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Gson l() {
        return (Gson) ZeusTransformUtils.preCheckCast(this.j.a(), Gson.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudioEnginePlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.audiott.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Runnable {
        final /* synthetic */ String b;

        d(String str) {
            this.b = str;
        }

        /* compiled from: AudioEnginePlayer.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "playable", "Lcom/bytedance/ies/xelement/audiott/bean/Playable;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.ies.xelement.audiott.a$d$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class AnonymousClass1 extends m implements Function1<PlayerModel, ab> {
            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((PlayerModel) ZeusTransformUtils.preCheckCast(obj, PlayerModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return ab.a;
            }

            public final void a(PlayerModel playerModel) {
                AudioEnginePlayer.this.a(playerModel);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            LLog.c("AudioEnginePlayer", "setSrc: " + this.b);
            if (AudioEnginePlayer.this.e == null) {
                AudioEnginePlayer audioEnginePlayer = AudioEnginePlayer.this;
                AudioEnginePlayer.a(audioEnginePlayer, audioEnginePlayer.d(audioEnginePlayer.c));
            }
            try {
                AudioEnginePlayer audioEnginePlayer2 = AudioEnginePlayer.this;
                audioEnginePlayer2.g = (XAudioSrc) ZeusTransformUtils.preCheckCast(audioEnginePlayer2.l().fromJson(this.b, XAudioSrc.class), XAudioSrc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                IAudioPlayerCallback iAudioPlayerCallback = AudioEnginePlayer.this.f;
                if (iAudioPlayerCallback != null) {
                    iAudioPlayerCallback.a(0);
                }
            } catch (JsonSyntaxException unused) {
                IAudioPlayerCallback iAudioPlayerCallback2 = AudioEnginePlayer.this.f;
                if (iAudioPlayerCallback2 != null) {
                    iAudioPlayerCallback2.a("resource-loader", -2, "src json format error");
                }
            }
            AudioEnginePlayer.this.k.a(AudioEnginePlayer.this.g, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public AudioEnginePlayer(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.s = wrapperContext;
        this.b = new Handler(Looper.getMainLooper());
        this.c = Constants.DEFAULT_GROUP;
        this.d = true;
        this.j = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.k = (ITransformer) ZeusTransformUtils.preCheckCast(new LynxContextTransformer(wrapperContext), ITransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.q = 500;
        this.r = true;
    }

    public static final /* synthetic */ void a(AudioEnginePlayer audioEnginePlayer, TTVideoEngine tTVideoEngine) {
        audioEnginePlayer.e = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: AudioEnginePlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/google/gson/Gson;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.audiott.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<Gson> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Gson invoke() {
            return new Gson();
        }
    }

    public final void a(int i) {
        this.q = i;
    }

    public final void a(boolean z) {
        this.r = z;
    }

    public final void a(String str) {
        l.d(str, "type");
        LLog.c("AudioEnginePlayer", "setPlayerType: " + str);
        this.c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ttvideoengine.TTVideoEngine d(java.lang.String r8) {
        /*
            r7 = this;
            int r0 = r8.hashCode()
            r1 = 102970646(0x6233516, float:3.0695894E-35)
            r2 = 0
            if (r0 == r1) goto L17
            r1 = 1544803905(0x5c13d641, float:1.66449585E17)
            if (r0 == r1) goto L10
            goto L21
        L10:
            java.lang.String r0 = "default"
            boolean r0 = r8.equals(r0)
            goto L21
        L17:
            java.lang.String r0 = "light"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L21
            r0 = 2
            goto L22
        L21:
            r0 = 0
        L22:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "createTypedPlayer: "
            r1.append(r3)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            java.lang.String r1 = "AudioEnginePlayer"
            com.lynx.tasm.base.LLog.c(r1, r8)
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            boolean r3 = r7.r
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r4 = "enable_looper"
            r8.put(r4, r3)
            com.ss.ttvideoengine.TTVideoEngine r3 = new com.ss.ttvideoengine.TTVideoEngine
            android.content.Context r4 = r7.s
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r5 = "com.byted.broadcast.lite"
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r5)
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r6, r5)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<java.util.Map> r6 = java.util.Map.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r6, r5)
            java.util.Map r8 = (java.util.Map) r8
            r3.<init>(r4, r0, r8)
            java.lang.Class<com.ss.ttvideoengine.VideoEngineInfoListener> r8 = com.ss.ttvideoengine.VideoEngineInfoListener.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r5)
            com.ss.ttvideoengine.VideoEngineInfoListener r8 = (com.ss.ttvideoengine.VideoEngineInfoListener) r8
            r3.setVideoEngineInfoListener(r8)
            java.lang.Class<com.ss.ttvideoengine.VideoEngineListener> r8 = com.ss.ttvideoengine.VideoEngineListener.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r5)
            com.ss.ttvideoengine.VideoEngineListener r8 = (com.ss.ttvideoengine.VideoEngineListener) r8
            r3.setListener(r8)
            r3.setTag(r1)
            boolean r8 = r7.m
            r3.setLooping(r8)
            r8 = 160(0xa0, float:2.24E-43)
            r0 = 1
            r3.setIntOption(r8, r0)
            r8 = 480(0x1e0, float:6.73E-43)
            r3.setIntOption(r8, r0)
            r1 = 402(0x192, float:5.63E-43)
            r3.setIntOption(r1, r0)
            r1 = 27
            r3.setIntOption(r1, r0)
            r1 = 416(0x1a0, float:5.83E-43)
            r3.setIntOption(r1, r2)
            r1 = 314(0x13a, float:4.4E-43)
            r3.setIntOption(r1, r0)
            r1 = 28
            r4 = 6
            r3.setIntOption(r1, r4)
            r1 = 18
            r3.setIntOption(r1, r0)
            r1 = 415(0x19f, float:5.82E-43)
            r3.setIntOption(r1, r0)
            r1 = 10
            r3.setIntOption(r2, r1)
            r3.setIntOption(r8, r0)
            r3.setCacheControlEnabled(r0)
            java.util.Map<java.lang.String, java.lang.String> r8 = r7.n
            if (r8 == 0) goto L100
            if (r8 != 0) goto Lca
            kotlin.jvm.internal.l.a()
        Lca:
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        Ld2:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L100
            java.lang.Object r0 = r8.next()
            java.lang.Class<java.util.Map$Entry> r1 = java.util.Map.Entry.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r5)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r5)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r5)
            java.lang.String r0 = (java.lang.String) r0
            r3.setCustomHeader(r1, r0)
            goto Ld2
        L100:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.audiott.AudioEnginePlayer.d(java.lang.String):com.ss.ttvideoengine.TTVideoEngine");
    }

    public final void a(IAudioPlayerCallback iAudioPlayerCallback) {
        IAudioPlayerCallback iAudioPlayerCallback2 = (IAudioPlayerCallback) ZeusTransformUtils.wrapperContextForParams(iAudioPlayerCallback, IAudioPlayerCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iAudioPlayerCallback2, "audioPlayerCallback");
        this.f = iAudioPlayerCallback2;
    }

    public final void b(IAudioPlayerCallback iAudioPlayerCallback) {
        l.d((IAudioPlayerCallback) ZeusTransformUtils.wrapperContextForParams(iAudioPlayerCallback, IAudioPlayerCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "audioPlayerCallback");
        this.f = (IAudioPlayerCallback) ZeusTransformUtils.preCheckCast((Object) null, IAudioPlayerCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void b(boolean z) {
        LLog.c("AudioEnginePlayer", "setLoop: " + z);
        if (this.m != z) {
            this.m = z;
            TTVideoEngine tTVideoEngine = this.e;
            if (tTVideoEngine != null) {
                tTVideoEngine.setLooping(z);
            }
        }
    }

    public final void b(String str) {
        l.d(str, "jsonStr");
        new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new d(str), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void c(String str) {
        l.d(str, "jsonStr");
        try {
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(l().fromJson(str, (Type) ZeusTransformUtils.preCheckCast(Map.class, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.n = map;
            if (map != null) {
                if (map == null) {
                    l.a();
                }
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    TTVideoEngine tTVideoEngine = this.e;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setCustomHeader(str2, str3);
                    }
                }
            }
        } catch (JsonSyntaxException unused) {
        }
    }

    public final String a() {
        String songId;
        XAudioSrc xAudioSrc = this.g;
        return (xAudioSrc == null || (songId = xAudioSrc.getSongId()) == null) ? "" : songId;
    }

    public final String b() {
        String songId;
        XAudioSrc xAudioSrc = this.h;
        return (xAudioSrc == null || (songId = xAudioSrc.getSongId()) == null) ? "" : songId;
    }

    public final int c() {
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getPlaybackState();
        }
        return -1;
    }

    public final int d() {
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getDuration();
        }
        return 0;
    }

    public final int e() {
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getCurrentPlaybackTime();
        }
        return 0;
    }

    public final long f() {
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getLongOption(60);
        }
        return 0L;
    }

    public final long g() {
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getLongOption(61);
        }
        return 0L;
    }

    public final void c(boolean z) {
        if (this.l != z) {
            this.l = z;
            if (!z || this.i == null || this.p == 1) {
                return;
            }
            h();
        }
    }

    public final void h() {
        TTVideoEngine tTVideoEngine;
        this.o = 1;
        if (this.i == null || (tTVideoEngine = this.e) == null) {
            return;
        }
        tTVideoEngine.play();
    }

    public final void i() {
        this.o = 2;
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            tTVideoEngine.pause();
        }
    }

    public final void a(int i, Function1<? super Boolean, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function12, "action");
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            tTVideoEngine.seekTo(i, (SeekCompletionListener) ZeusTransformUtils.preCheckCast(new c(function12), SeekCompletionListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final void d(boolean z) {
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIsMute(z);
        }
    }

    public final void j() {
        this.o = 3;
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
        }
    }

    public final void k() {
        this.o = 4;
        TTVideoEngine tTVideoEngine = this.e;
        if (tTVideoEngine != null) {
            tTVideoEngine.release();
        }
        TTVideoEngine tTVideoEngine2 = this.e;
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.setVideoEngineInfoListener((VideoEngineInfoListener) null);
        }
        TTVideoEngine tTVideoEngine3 = this.e;
        if (tTVideoEngine3 != null) {
            tTVideoEngine3.setListener((VideoEngineListener) null);
        }
        this.e = (TTVideoEngine) ZeusTransformUtils.preCheckCast((Object) null, TTVideoEngine.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PlayerModel playerModel) {
        if (this.e == null || playerModel == null) {
            return;
        }
        if (playerModel.a()) {
            AssetFileDescriptor assetFd = playerModel.getAssetFd();
            if (assetFd != null) {
                TTVideoEngine tTVideoEngine = this.e;
                if (tTVideoEngine == null) {
                    l.a();
                }
                tTVideoEngine.setDataSource(assetFd.getFileDescriptor(), assetFd.getStartOffset(), assetFd.getDeclaredLength());
            }
        } else if (playerModel.b()) {
            TTVideoEngine tTVideoEngine2 = this.e;
            if (tTVideoEngine2 == null) {
                l.a();
            }
            tTVideoEngine2.setLocalURL(playerModel.getLocalFilePath());
        } else if (playerModel.c()) {
            TTVideoEngine tTVideoEngine3 = this.e;
            if (tTVideoEngine3 == null) {
                l.a();
            }
            tTVideoEngine3.setDirectUrlUseDataLoader(playerModel.getPlayUrl(), playerModel.getCacheKey());
        } else if (playerModel.e()) {
            PlayModel e = playerModel.getE();
            if (e != null) {
                TTVideoEngine tTVideoEngine4 = this.e;
                if (tTVideoEngine4 == null) {
                    l.a();
                }
                tTVideoEngine4.configResolution(e.getResolution());
                TTVideoEngine tTVideoEngine5 = this.e;
                if (tTVideoEngine5 == null) {
                    l.a();
                }
                tTVideoEngine5.setVideoModel(e.getVideoModel());
            }
        } else if (playerModel.d()) {
            TTVideoEngine tTVideoEngine6 = this.e;
            if (tTVideoEngine6 == null) {
                l.a();
            }
            tTVideoEngine6.setDirectURL(playerModel.getPlayUrl());
        } else {
            this.h = (XAudioSrc) ZeusTransformUtils.preCheckCast((Object) null, XAudioSrc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.i = (PlayerModel) ZeusTransformUtils.preCheckCast((Object) null, PlayerModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IAudioPlayerCallback iAudioPlayerCallback = this.f;
            if (iAudioPlayerCallback != null) {
                iAudioPlayerCallback.a("resource-loader", -3, "src load error");
                return;
            }
            return;
        }
        this.i = playerModel;
        this.h = this.g;
        IAudioPlayerCallback iAudioPlayerCallback2 = this.f;
        boolean z = true;
        if (iAudioPlayerCallback2 != null) {
            iAudioPlayerCallback2.a(1);
        }
        if (this.o != 1 && (this.o != 0 || !this.l)) {
            z = false;
        }
        if (z) {
            h();
        }
    }

    /* compiled from: AudioEnginePlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/AudioEnginePlayer$Companion;", "", "()V", "Default", "", "ERROR_PLAYER", "", "ERROR_SRC_LOAD", "ERROR_SRC_PARAM", "INIT_OP", "Light", "MAX_AUDIO_CACHE_SECONDS", "OTHER", "PAUSE_OP", "PLAYER", "PLAY_OP", "RELEASE_OP", "RESOURCE_LOADER", "STOP_OP", "TAG", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.audiott.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
