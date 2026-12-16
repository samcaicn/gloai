package com.bytedance.ies.xelement;

import android.widget.RelativeLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.l;

/* compiled from: DeclarativeVideoPlayBoxView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\b&\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000bH&J\b\u0010\u000e\u001a\u00020\u000bH&J\u001a\u0010\u000f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011H&J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0015H&J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0015H&J\u0012\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0015H&J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0007H&J,\u0010!\u001a\u00020\u000b2\"\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#j\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`&H\u0016J\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0015H&J\u0010\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u0015H&J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020$H&J\u0010\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020$H\u0017J\u0010\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020$H&J\u0010\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u0015H&J\u0010\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u0007H&J\u0010\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u0015H&J\u0010\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020$H&Jc\u00109\u001a\u00020\u000b2Y\u0010:\u001aU\u0012\u0013\u0012\u00110$¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0?¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(@\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(A\u0012\u0004\u0012\u00020\u000b\u0018\u00010;H&J\u0010\u0010B\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020DH&¨\u0006E"}, d2 = {"Lcom/bytedance/ies/xelement/DeclarativeVideoPlayBoxView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDuration", "onPropsUpdateOnce", "", "pause", "performZoom", "performZoomOut", "playReal", "playCB", "Lkotlin/Function0;", "seek", "optInt", "optBoolean", "", "setAutoLifecycle", "autoLifecycle", "setAutoPlay", "autoPlay", "setBorderRadius", "borderRadius", "", "setDeviceChangeAware", "deviceChangeAware", "setInitTime", "initTime", "setLogExtra", "logExtra", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "setLoop", "loop", "setMuted", "muted", "setObjectFit", "objectFit", "setPerformanceLog", "performanceLog", "setPoster", "poster", "setPreload", "preload", "setRate", "rate", "setSinglePlayer", "singlePlayer", "setSrc", "src", "setStateChangeReporter", "reporter", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "state", "", "data", "viewBox", "setVolume", "volume", "", "x-element-video_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class DeclarativeVideoPlayBoxView extends RelativeLayout {
    public abstract void a();

    public abstract void a(int i, boolean z);

    public abstract void a(Function0<ab> function0);

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public int getDuration() {
        return 0;
    }

    public abstract void setAutoLifecycle(boolean autoLifecycle);

    public abstract void setAutoPlay(boolean autoPlay);

    public void setBorderRadius(float[] borderRadius) {
    }

    public abstract void setDeviceChangeAware(boolean deviceChangeAware);

    public abstract void setInitTime(int initTime);

    public void setLogExtra(HashMap<String, Object> logExtra) {
        l.d(logExtra, "logExtra");
    }

    public abstract void setLoop(boolean loop);

    public abstract void setMuted(boolean muted);

    public abstract void setObjectFit(String objectFit);

    @Deprecated(message = "use setLogExtra")
    public void setPerformanceLog(String performanceLog) {
        l.d(performanceLog, "performanceLog");
    }

    public abstract void setPoster(String poster);

    public abstract void setPreload(boolean preload);

    public abstract void setRate(int rate);

    public abstract void setSinglePlayer(boolean singlePlayer);

    public abstract void setSrc(String src);

    public abstract void setStateChangeReporter(Function3<? super String, ? super Map<String, ? extends Object>, ? super DeclarativeVideoPlayBoxView, ab> reporter);

    public abstract void setVolume(float volume);

    public static /* synthetic */ void a(DeclarativeVideoPlayBoxView declarativeVideoPlayBoxView, Function0 function0, int i, Object obj) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: playReal");
        }
        if ((i & 1) != 0) {
            function02 = (Function0) ZeusTransformUtils.preCheckCast((Object) null, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        declarativeVideoPlayBoxView.a(function02);
    }
}
