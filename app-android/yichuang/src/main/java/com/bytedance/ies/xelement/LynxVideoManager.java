package com.bytedance.ies.xelement;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: LynxVideoManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\b\u0010\f\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000fH\u0007J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0007J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000fH\u0007J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0014H\u0007J\u0012\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007J\u0010\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u000fH\u0007J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u000fH\u0007J\u0010\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0016H\u0007J\u0012\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0016H\u0007J\u0010\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*H\u0007J\u0010\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u000fH\u0007J\u0010\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0014H\u0007J\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\u000fH\u0007J\u0010\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020*H\u0007J\u0010\u00103\u001a\u00020\t2\u0006\u00104\u001a\u000205H\u0007¨\u00067"}, d2 = {"Lcom/bytedance/ies/xelement/LynxVideoManager;", "Lcom/lynx/tasm/behavior/ui/view/UISimpleView;", "Lcom/bytedance/ies/xelement/DeclarativeVideoPlayBoxView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "createView", "Landroid/content/Context;", "getDuration", "", "callback", "Lcom/lynx/react/bridge/Callback;", "onPropsUpdated", "setAutoLifecycle", "autoLifecycle", "", "setAutoPlay", "autoPlay", "setBorderRadius", "index", "", "borderRadius", "", "setControl", "control", "setDeviceChangeAware", "deviceChangeAware", "setInitTime", "initTime", "setLogExtra", "logExtra", "Lcom/lynx/react/bridge/ReadableMap;", "setLoop", "loop", "setMuted", "muted", "setObjectFit", "objectFit", "setPerformanceLog", "performanceLog", "setPoster", "poster", "Lcom/lynx/react/bridge/Dynamic;", "setPreload", "preload", "setRate", "rate", "setSinglePlayer", "singlePlayer", "setSrc", "awemeStr", "setVolume", "volume", "", "Companion", "x-element-video_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxVideoManager extends UISimpleView<DeclarativeVideoPlayBoxView> {
    public static final a a = new a(null);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxVideoManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"<anonymous>", "", "state", "", "data", "", "", "<anonymous parameter 2>", "Lcom/bytedance/ies/xelement/DeclarativeVideoPlayBoxView;", "invoke", "com/bytedance/ies/xelement/LynxVideoManager$createView$1$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends m implements Function3<String, Map<String, ? extends Object>, DeclarativeVideoPlayBoxView, ab> {
        b() {
            super(3);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map) ZeusTransformUtils.preCheckCast(obj2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(obj3, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x004f, code lost:
        
            if (r5.equals(com.bytedance.ies.xelement.LynxVideoManagerLite.EVENT_ON_PLAY_FAILED) != false) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0084, code lost:
        
            if (r5.equals(com.bytedance.ies.xelement.LynxVideoManagerLite.EVENT_ON_ERROR) != false) goto L39;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(java.lang.String r5, java.util.Map<java.lang.String, ? extends java.lang.Object> r6, com.bytedance.ies.xelement.DeclarativeVideoPlayBoxView r7) {
            /*
                Method dump skipped, instructions count: 336
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxVideoManager.b.a(java.lang.String, java.util.Map, com.bytedance.ies.xelement.c):void");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public DeclarativeVideoPlayBoxView a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function1<Context, DeclarativeVideoPlayBoxView> a2 = XElementInitializer.a.a().a().a();
        if (a2 == null) {
            l.a();
        }
        if (context2 == null) {
            l.a();
        }
        Object invoke = a2.invoke(context2);
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(invoke, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setStateChangeReporter((Function3) ZeusTransformUtils.preCheckCast(new b(), Function3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return (DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(invoke, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @LynxProp(name = "src")
    public final void setSrc(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "awemeStr");
        ReadableType type = aVar2.getType();
        if (type != null) {
            if (d.a[type.ordinal()] == 1) {
                System.out.println((Object) ("LynxVideoManager- src -> " + aVar2.f()));
                String f = aVar2.f();
                l.b(f, "awemeStr.asString()");
                if (((CharSequence) ZeusTransformUtils.preCheckCast(f, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    DeclarativeVideoPlayBoxView declarativeVideoPlayBoxView = (DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String f2 = aVar2.f();
                    l.b(f2, "awemeStr.asString()");
                    declarativeVideoPlayBoxView.setSrc(f2);
                    return;
                }
                return;
            }
        }
        Log.w("LynxVideoManager", "Not supported src type: " + aVar2.getType().name());
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean muted) {
        System.out.println((Object) ("LynxVideoManager- muted -> " + muted));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setMuted(muted);
    }

    @LynxProp(name = "inittime")
    public final void setInitTime(int initTime) {
        System.out.println((Object) ("LynxVideoManager- inittime -> " + initTime));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setInitTime(initTime);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean autoPlay) {
        System.out.println((Object) ("LynxVideoManager- autoplay -> " + autoPlay));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setAutoPlay(autoPlay);
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean loop) {
        System.out.println((Object) ("LynxVideoManager- loop -> " + loop));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLoop(loop);
    }

    @LynxProp(name = "poster")
    public final void setPoster(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "poster");
        ReadableType type = aVar2.getType();
        if (type != null) {
            if (d.b[type.ordinal()] == 1) {
                System.out.println((Object) ("LynxVideoManager- poster -> " + aVar2.f()));
                String f = aVar2.f();
                l.b(f, "poster.asString()");
                if (((CharSequence) ZeusTransformUtils.preCheckCast(f, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    DeclarativeVideoPlayBoxView declarativeVideoPlayBoxView = (DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String f2 = aVar2.f();
                    l.b(f2, "poster.asString()");
                    declarativeVideoPlayBoxView.setPoster(f2);
                    return;
                }
                return;
            }
        }
        Log.w("LynxVideoManager", "Not supported poster type: " + aVar2.getType().name());
    }

    @LynxProp(name = "autolifecycle")
    public final void setAutoLifecycle(boolean autoLifecycle) {
        System.out.println((Object) ("LynxVideoManager- autolifecycle -> " + autoLifecycle));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setAutoLifecycle(autoLifecycle);
    }

    @LynxProp(name = "rate")
    public final void setRate(int rate) {
        System.out.println((Object) ("LynxVideoManager- rate -> " + rate));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setRate(rate);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        l.d(objectFit, "objectFit");
        System.out.println((Object) ("LynxVideoManager- objectfit -> " + objectFit));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setObjectFit(objectFit);
    }

    @LynxProp(name = "singleplayer")
    public final void setSinglePlayer(boolean singlePlayer) {
        System.out.println((Object) ("LynxVideoManager- singleplayer -> " + singlePlayer));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setSinglePlayer(singlePlayer);
    }

    @LynxProp(name = "devicechangeaware")
    public final void setDeviceChangeAware(boolean deviceChangeAware) {
        System.out.println((Object) ("LynxVideoManager- devicechangeaware -> " + deviceChangeAware));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setDeviceChangeAware(deviceChangeAware);
    }

    @LynxProp(name = "preload")
    public final void setPreload(boolean preload) {
        System.out.println((Object) ("LynxVideoManager- preload -> " + preload));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setPreload(preload);
    }

    @LynxProp(name = "volume")
    public final void setVolume(float volume) {
        System.out.println((Object) ("LynxVideoManager- preload -> " + volume));
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setVolume(volume);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        super.onPropsUpdated();
        System.out.println((Object) "LynxVideoManager- onPropsUpdated");
    }

    @LynxProp(name = "__control")
    public final void setControl(String control) {
        DeclarativeVideoPlayBoxView declarativeVideoPlayBoxView;
        JSONObject jSONObject;
        DeclarativeVideoPlayBoxView declarativeVideoPlayBoxView2;
        System.out.println((Object) ("LynxVideoManager- __control -> " + control));
        if (control != null) {
            if ((a.a(control) ? control : null) != null) {
                List b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(control, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"_*_"}, false, 0, 6, (Object) null);
                String str = (String) ZeusTransformUtils.preCheckCast(b2.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                switch (str.hashCode()) {
                    case -1879513255:
                        if (str.equals("exitfullscreen")) {
                            ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
                            return;
                        }
                        return;
                    case -619198582:
                        if (str.equals("requestfullscreen")) {
                            ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
                            return;
                        }
                        return;
                    case 3443508:
                        if (!str.equals("play") || (declarativeVideoPlayBoxView = (DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                            return;
                        }
                        DeclarativeVideoPlayBoxView.a(declarativeVideoPlayBoxView, null, 1, null);
                        return;
                    case 3526264:
                        if (str.equals("seek")) {
                            try {
                                jSONObject = new JSONObject((String) ZeusTransformUtils.preCheckCast(b2.get(1), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            } catch (Exception unused) {
                                jSONObject = new JSONObject();
                            }
                            DeclarativeVideoPlayBoxView declarativeVideoPlayBoxView3 = (DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (declarativeVideoPlayBoxView3 != null) {
                                declarativeVideoPlayBoxView3.a(jSONObject.optInt("position", 0), jSONObject.optInt("play") == 1);
                                return;
                            }
                            return;
                        }
                        return;
                    case 106440182:
                        if (!str.equals("pause") || (declarativeVideoPlayBoxView2 = (DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                            return;
                        }
                        declarativeVideoPlayBoxView2.b();
                        return;
                    default:
                        return;
                }
            }
        }
    }

    @LynxProp(name = "log-extra")
    public final void setLogExtra(ReadableMap logExtra) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(logExtra, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        System.out.println((Object) ("LynxVideoManager- log-extra -> " + readableMap));
        if (readableMap != null) {
            DeclarativeVideoPlayBoxView declarativeVideoPlayBoxView = (DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            l.b(hashMap, "it.toHashMap()");
            declarativeVideoPlayBoxView.setLogExtra(hashMap);
        }
    }

    @LynxProp(name = "performanceLog")
    @Deprecated(message = "use setLogExtra")
    public final void setPerformanceLog(String performanceLog) {
        System.out.println((Object) ("LynxVideoManager- performanceLog -> " + performanceLog));
        if (performanceLog != null) {
            ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setPerformanceLog(performanceLog);
        }
    }

    @LynxUIMethod
    public final void getDuration(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int duration = ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDuration();
        if (callback2 != null) {
            callback2.invoke(0, Integer.valueOf(duration));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setBorderRadius(int index, String borderRadius) {
        com.lynx.tasm.behavior.ui.utils.b e;
        super.setBorderRadius(index, borderRadius);
        float[] fArr = null;
        float[] fArr2 = (float[]) null;
        com.lynx.tasm.behavior.ui.utils.f lynxBackground = getLynxBackground();
        if (lynxBackground != null && (e = lynxBackground.e()) != null) {
            T t = this.mView;
            l.b(t, "mView");
            int paddingLeft = ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(t, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPaddingLeft();
            T t2 = this.mView;
            l.b(t2, "mView");
            int paddingRight = ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(t2, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPaddingRight();
            T t3 = this.mView;
            l.b(t3, "mView");
            int paddingTop = ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(t3, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPaddingTop();
            T t4 = this.mView;
            l.b(t4, "mView");
            int paddingBottom = ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(t4, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPaddingBottom();
            T t5 = this.mView;
            l.b(t5, "mView");
            float width = ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(t5, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getWidth() + paddingLeft + paddingRight;
            l.b(this.mView, "mView");
            e.a(width, ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(r7, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHeight() + paddingTop + paddingBottom);
            float[] c = e.c();
            if (c != null) {
                if (!(c.length == 8)) {
                    c = null;
                }
                if (c != null) {
                    float f = paddingLeft;
                    float f2 = paddingTop;
                    float f3 = paddingRight;
                    float f4 = paddingBottom;
                    float[] fArr3 = {f, f2, f3, f2, f3, f4, f, f4};
                    for (int i = 0; i < 8; i++) {
                        c[i] = Math.max(0.0f, c[i] - fArr3[i]);
                    }
                    fArr = c;
                }
            }
            fArr2 = fArr;
        }
        ((DeclarativeVideoPlayBoxView) ZeusTransformUtils.preCheckCast(this.mView, DeclarativeVideoPlayBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setBorderRadius(fArr2);
    }

    /* compiled from: LynxVideoManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/ies/xelement/LynxVideoManager$Companion;", "", "()V", "COMMAND_EXIT_FULLSCREEN", "", "COMMAND_PAUSE", "COMMAND_PLAY", "COMMAND_REQUEST_FULLSCREEN", "COMMAND_SEEK", "CONTAIN", "COVER", "DELIMITER", "EVENT_ON_BUFFER", "EVENT_ON_DEVICE_CHANGE", "EVENT_ON_ERROR", "EVENT_ON_FIRST_FRAME", "EVENT_ON_PAUSE", "EVENT_ON_PLAY", "EVENT_ON_PLAY_COMPLETED", "EVENT_ON_PLAY_FAILED", "EVENT_ON_PROGRESS_CHANGE", "EVENT_ON_SEEKED", "EVENT_ON_ZOOM_CHANGE", "FILL", "PROP_AUTO_LIFECYCLE", "PROP_AUTO_PLAY", "PROP_CONTROL", "PROP_DEVICE_CHANGE_AWARE", "PROP_INIT_TIME", "PROP_LOG_EXTRA", "PROP_LOOP", "PROP_MUTED", "PROP_OBJECT_FIT", "PROP_PERFORMANCE_LOG", "PROP_POSTER", "PROP_PRELOAD", "PROP_RATE", "PROP_SINGLE_PLAYER", "PROP_SRC", "PROP_VOLUME", "TAG", "verifyControl", "", "control", "x-element-video_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a(String str) {
            List b;
            return e.a(str) && str != null && (b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"_*_"}, false, 0, 6, (Object) null)) != null && b.size() == 3;
        }
    }
}
