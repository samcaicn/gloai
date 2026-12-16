package com.bytedance.android.livesdk.player.api;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.applog.server.Api;
import com.ss.texturerender.VideoSurface;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: ITTLivePlayer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001:\u0006\u0083\u0001\u0084\u0001\u0085\u0001J0\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0003H&J\n\u0010+\u001a\u0004\u0018\u00010,H&J\n\u0010-\u001a\u0004\u0018\u00010.H&J\n\u0010/\u001a\u0004\u0018\u00010\u0018H&J\n\u00100\u001a\u0004\u0018\u00010\u0007H&J\u0016\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u000102H&J\n\u00103\u001a\u0004\u0018\u00010\u0007H&J\b\u00104\u001a\u00020\u0003H&J\u000f\u00105\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u00106J\b\u00107\u001a\u00020\u000bH&J\u0010\u00108\u001a\u00020%2\u0006\u00109\u001a\u00020:H&J\b\u0010;\u001a\u00020%H&J\u0010\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020\u0007H&J\b\u0010>\u001a\u00020%H&J\b\u0010?\u001a\u00020%H&J\b\u0010@\u001a\u00020%H&J\b\u0010A\u001a\u00020%H&J\u0018\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH&J-\u0010G\u001a\u00020%2#\u0010E\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010,¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020%0HH&J\u0010\u0010L\u001a\u00020%2\u0006\u0010M\u001a\u00020\u0003H&J\u0010\u0010N\u001a\u00020%2\u0006\u0010O\u001a\u00020\u000bH&J\u0010\u0010P\u001a\u00020%2\u0006\u0010Q\u001a\u00020\u000bH&J\u0010\u0010R\u001a\u00020%2\u0006\u0010S\u001a\u00020\u0010H&J\u0018\u0010T\u001a\u00020%2\u0006\u0010U\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u0007H&J,\u0010T\u001a\u00020%2\u0006\u0010W\u001a\u00020\u00072\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007022\u0006\u0010Y\u001a\u00020ZH&J\u0010\u0010[\u001a\u00020%2\u0006\u0010\\\u001a\u00020\u000bH&J\u0012\u0010]\u001a\u00020%2\b\u0010^\u001a\u0004\u0018\u00010_H&J\u0010\u0010`\u001a\u00020%2\u0006\u0010a\u001a\u00020\u000bH&J\u0010\u0010b\u001a\u00020%2\u0006\u0010a\u001a\u00020\u000bH&J\u0010\u0010c\u001a\u00020%2\u0006\u0010a\u001a\u00020\u000bH&J\u0012\u0010d\u001a\u00020%2\b\u0010e\u001a\u0004\u0018\u00010.H&J\u0012\u0010f\u001a\u00020%2\b\u0010g\u001a\u0004\u0018\u00010_H&J\u0012\u0010h\u001a\u00020%2\b\b\u0001\u0010i\u001a\u00020\u0003H&J\u001c\u0010j\u001a\u00020%2\b\u0010k\u001a\u0004\u0018\u00010\u00072\b\u0010l\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010m\u001a\u00020%2\u0006\u0010n\u001a\u00020\u000bH&J\u0010\u0010o\u001a\u00020%2\u0006\u0010p\u001a\u00020\u000bH&J\u0010\u0010q\u001a\u00020%2\u0006\u0010r\u001a\u00020sH&J\u0010\u0010t\u001a\u00020%2\u0006\u0010u\u001a\u00020\u0007H&J\u0010\u0010v\u001a\u00020%2\u0006\u0010w\u001a\u00020\u000bH&J \u0010x\u001a\u00020%2\u0006\u0010a\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u000b2\u0006\u0010z\u001a\u00020\u0003H&J\u0012\u0010{\u001a\u00020%2\b\u0010|\u001a\u0004\u0018\u00010.H&J\u0010\u0010}\u001a\u00020%2\u0006\u0010~\u001a\u00020\u0003H&J\b\u0010\u007f\u001a\u00020%H&J\t\u0010\u0080\u0001\u001a\u00020%H&J\u0012\u0010\u0081\u0001\u001a\u00020%2\u0007\u0010\u0082\u0001\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0012\u0010\u000e\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0012\"\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001b\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\tR\u0012\u0010\u001d\u001a\u00020\u001eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0016¨\u0006\u0086\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer;", "", "blurInitResult", "", "getBlurInitResult", "()I", "currentResolution", "", "getCurrentResolution", "()Ljava/lang/String;", "isBufferFull", "", "()Z", "isOSPlayer", "isPlaying", "maxVolume", "", "getMaxVolume", "()F", "playerVolume", "getPlayerVolume", "setPlayerVolume", "(F)V", "staticLog", "Lorg/json/JSONObject;", "getStaticLog", "()Lorg/json/JSONObject;", "streamFormat", "getStreamFormat", "videoSize", "Landroid/graphics/Point;", "getVideoSize", "()Landroid/graphics/Point;", "volume", "getVolume", "setVolume", "cropSurfaceOrSurfaceHolder", "", "x", "y", "width", "height", "type", "getBitmap", "Landroid/graphics/Bitmap;", "getCurrentSurface", "Landroid/view/Surface;", "getFirstFrameBlockInfo", "getLivePlayerState", "getLiveStreamBaseInfo", "", "getPlayerState", "getVoiceDB", "isPreloading", "()Ljava/lang/Boolean;", "isSrUsed", "onTouchEvent", Api.KEY_V1, "Landroid/view/MotionEvent;", "pause", "preload", "streamInfoJson", "prepareAsync", "release", "releaseAsync", "reset", "saveBytebuffer", "bundle", "Landroid/os/Bundle;", "callback", "Lcom/ss/texturerender/VideoSurface$SaveFrameCallback;", "saveFrame", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "bitmap", "seekBy", "shift", "setBackgroundStatus", "isBackground", "setBlur", "blur", "setBlurStrength", "blurStrength", "setDataSource", "pullStreamData", "defaultResolution", "url", "headers", "streamType", "Lcom/bytedance/android/livesdkapi/model/LiveStreamType;", "setDisableVideoRender", "disableVideoRender", "setDisplay", "surfaceHolder", "Landroid/view/SurfaceHolder;", "setEnableDynamicSr", "enabled", "setEnableSharpen", "setEnableSr", "setExtraSurface", "extraSurface", "setExtraSurfaceHolder", "extraSurfaceHolder", "setImageLayout", "layout", "setLiveParams", "enterMethod", "enterAction", "setMute", "mute", "setPreviewFlag", "isPreview", "setProcessAudioAddr", "audioAddr", "", "setProjectKey", Api.KEY_ENCRYPT_RESP_KEY, "setSeiOpen", "openSEI", "setSuperResolutionOptions", "antiAlias", "strength", "setSurfaceDisplay", "surface", "setVrDirectMode", "mode", "start", "stop", "switchResolution", "resolutionKey", "Headers", "ImageLayout", "StreamType", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ITTLivePlayer {

    /* compiled from: ITTLivePlayer.kt */
    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer$ImageLayout;", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface ImageLayout {
    }

    void a();

    void a(float f);

    void a(float f, float f2, float f3, float f4, int i);

    void a(int i);

    void a(long j);

    void a(Bundle bundle, VideoSurface.SaveFrameCallback saveFrameCallback);

    void a(MotionEvent motionEvent);

    void a(Surface surface);

    void a(SurfaceHolder surfaceHolder);

    void a(String str);

    void a(String str, String str2);

    void a(String str, Map<String, String> map, LiveStreamType liveStreamType);

    void a(Function1<? super Bitmap, ab> function1);

    void a(boolean z);

    void a(boolean z, boolean z2, int i);

    void b();

    void b(float f);

    void b(int i);

    void b(Surface surface);

    void b(SurfaceHolder surfaceHolder);

    void b(String str);

    void b(String str, String str2);

    void b(boolean z);

    void c();

    void c(@ImageLayout int i);

    void c(boolean z);

    void d();

    void d(boolean z);

    void e();

    void e(boolean z);

    void f();

    void f(boolean z);

    Boolean g();

    void g(boolean z);

    Bitmap h();

    void h(boolean z);

    float i();

    void i(boolean z);

    boolean j();

    JSONObject k();

    Surface l();

    String m();

    String n();

    JSONObject o();

    Map<String, String> p();

    int q();

    boolean r();

    boolean s();

    String t();

    String u();

    Point v();

    boolean w();

    int x();

    /* compiled from: ITTLivePlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0086\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer$Headers;", "", "Companion", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface Headers {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.a;

        /* compiled from: ITTLivePlayer.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer$Headers$Companion;", "", "()V", "SDK_PARAMS", "", "getSDK_PARAMS", "()Ljava/lang/String;", "setSDK_PARAMS", "(Ljava/lang/String;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.api.ITTLivePlayer$Headers$a, reason: from kotlin metadata */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class Companion {
            static final /* synthetic */ Companion a = new Companion();
            private static String b = "sdk_params";

            private Companion() {
            }

            public final String a() {
                return b;
            }
        }
    }
}
