package com.bytedance.ies.xelement.audiott;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LynxAudioTTView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00019B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J \u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J\u0012\u0010#\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u0012\u0010$\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u0012\u0010%\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u0012\u0010&\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010'\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010(\u001a\u00020\f2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*J\u0010\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u000eH\u0007J\u0012\u0010/\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\u0016H\u0007J\u0010\u00101\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u000eH\u0007J\u0010\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\u0016H\u0007J\u0012\u00104\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010\u0016H\u0007J\u0010\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0018H\u0007J\u0012\u00108\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/LynxAudioTTView;", "Lcom/lynx/tasm/behavior/ui/view/UISimpleView;", "Lcom/bytedance/ies/xelement/audiott/AudioTTLayout;", "Lcom/bytedance/ies/xelement/audiott/IAudioPlayerCallback;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mAudioEnginePlayer", "Lcom/bytedance/ies/xelement/audiott/AudioEnginePlayer;", "createView", "Landroid/content/Context;", "destroy", "", "isAutoPlay", "", "mute", Api.COL_PARAM, "Lcom/lynx/react/bridge/ReadableMap;", "callback", "Lcom/lynx/react/bridge/Callback;", LynxVideoManagerLite.EVENT_ON_ERROR, "from", "", "code", "", "errMsg", "onFinished", "loop", "onLoadingStateChanged", "state", "onPlaybackStateChanged", "onPlaybackTimeChanged", "currentTime", "", "onSrcLoadingStateChanged", "pause", "play", "playerInfo", "resume", "seek", "setDataTransformer", "trans", "Lcom/bytedance/ies/xelement/audiott/transform/ITransformer;", "Lcom/bytedance/ies/xelement/audiott/bean/XAudioSrc;", "Lcom/bytedance/ies/xelement/audiott/bean/Playable;", "setEnableAsync", "async", "setHeaders", "headers", "setLoop", "setPlayerType", "mode", "setSrc", "src", "setUpdateInterval", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "stop", "Companion", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxAudioTTView extends UISimpleView<AudioTTLayout> implements IAudioPlayerCallback {
    public static final a a = new a(null);
    private AudioEnginePlayer b;

    /* compiled from: LynxAudioTTView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "seekResult", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function1<Boolean, ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
            return ab.a;
        }

        public final void a(boolean z) {
            com.lynx.tasm.c j;
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxAudioTTView.this.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(LynxAudioTTView.this.getSign(), "seek");
            AudioEnginePlayer audioEnginePlayer = LynxAudioTTView.this.b;
            if (audioEnginePlayer == null) {
                l.a();
            }
            cVar.a("currentSrcID", audioEnginePlayer.b());
            cVar.a("seekresult", Integer.valueOf(z ? 1 : 0));
            j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxAudioTTView(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.audiott.LynxAudioTTView.<init>(com.lynx.tasm.behavior.j):void");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public AudioTTLayout a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        AudioEnginePlayer audioEnginePlayer = new AudioEnginePlayer(context2);
        this.b = audioEnginePlayer;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.a((IAudioPlayerCallback) ZeusTransformUtils.preCheckCast(this, IAudioPlayerCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return new AudioTTLayout(context2);
    }

    @LynxProp(name = "src")
    public final void setSrc(String src) {
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", setSrc -> " + src);
        if (src != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(src, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                AudioEnginePlayer audioEnginePlayer = this.b;
                if (audioEnginePlayer == null) {
                    l.a();
                }
                audioEnginePlayer.b(src);
            }
        }
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean loop) {
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", setLoop -> " + loop);
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.b(loop);
    }

    @LynxProp(name = "playertype")
    public final void setPlayerType(String mode) {
        l.d(mode, "mode");
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", setPlayerType -> " + mode);
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.a(mode);
    }

    @LynxProp(name = "autoplay")
    public final void isAutoPlay(boolean isAutoPlay) {
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", isAutoPlay -> " + isAutoPlay);
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.c(isAutoPlay);
    }

    @LynxProp(name = "headers")
    public final void setHeaders(String headers) {
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", headers -> " + headers);
        if (headers != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(headers, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                AudioEnginePlayer audioEnginePlayer = this.b;
                if (audioEnginePlayer == null) {
                    l.a();
                }
                audioEnginePlayer.c(headers);
            }
        }
    }

    @LynxProp(name = EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)
    public final void setUpdateInterval(int interval) {
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", update interval -> " + interval);
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.a(interval);
    }

    @LynxProp(name = "enableasync")
    public final void setEnableAsync(boolean async) {
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", setEnableAsync -> " + async);
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.a(async);
    }

    @LynxUIMethod
    public final void play(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", Control method: --> play()");
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.j();
        AudioEnginePlayer audioEnginePlayer2 = this.b;
        if (audioEnginePlayer2 == null) {
            l.a();
        }
        audioEnginePlayer2.h();
        if (callback2 != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer3 = this.b;
            if (audioEnginePlayer3 == null) {
                l.a();
            }
            map.put("currentSrcID", audioEnginePlayer3.b());
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer4 = this.b;
            if (audioEnginePlayer4 == null) {
                l.a();
            }
            map2.put("loadingSrcID", audioEnginePlayer4.a());
            objArr[1] = javaOnlyMap;
            callback2.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void resume(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", Control method: --> resume()");
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.h();
        if (callback2 != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer2 = this.b;
            if (audioEnginePlayer2 == null) {
                l.a();
            }
            map.put("currentSrcID", audioEnginePlayer2.b());
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer3 = this.b;
            if (audioEnginePlayer3 == null) {
                l.a();
            }
            map2.put("loadingSrcID", audioEnginePlayer3.a());
            objArr[1] = javaOnlyMap;
            callback2.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void pause(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", Control method: --> pause()");
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.i();
        if (callback2 != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer2 = this.b;
            if (audioEnginePlayer2 == null) {
                l.a();
            }
            map.put("currentSrcID", audioEnginePlayer2.b());
            objArr[1] = javaOnlyMap;
            callback2.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void stop(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", Control method: --> stop()");
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.j();
        if (callback2 != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer2 = this.b;
            if (audioEnginePlayer2 == null) {
                l.a();
            }
            map.put("currentSrcID", audioEnginePlayer2.b());
            objArr[1] = javaOnlyMap;
            callback2.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, Api.COL_PARAM);
        int i = readableMap.getInt("currentTime", 0);
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", Control method: --> seek(), param is: " + i);
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.a(i, (Function1<? super Boolean, ab>) ZeusTransformUtils.preCheckCast(new b(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (callback2 != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer2 = this.b;
            if (audioEnginePlayer2 == null) {
                l.a();
            }
            map.put("currentSrcID", audioEnginePlayer2.b());
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer3 = this.b;
            if (audioEnginePlayer3 == null) {
                l.a();
            }
            map2.put("loadingSrcID", audioEnginePlayer3.a());
            objArr[1] = javaOnlyMap;
            callback2.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void mute(ReadableMap params, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(readableMap, Api.COL_PARAM);
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", Control method: --> mute()");
        boolean z = readableMap.getBoolean("mute", false);
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.d(z);
        if (callback2 != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer2 = this.b;
            if (audioEnginePlayer2 == null) {
                l.a();
            }
            map.put("currentSrcID", audioEnginePlayer2.b());
            objArr[1] = javaOnlyMap;
            callback2.invoke(objArr);
        }
    }

    @LynxUIMethod
    public final void playerInfo(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", Getter method: -> playerInfo");
        if (callback2 != null) {
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer = this.b;
            if (audioEnginePlayer == null) {
                l.a();
            }
            map.put("currentSrcID", audioEnginePlayer.b());
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer2 = this.b;
            if (audioEnginePlayer2 == null) {
                l.a();
            }
            map2.put(Api.KEY_DURATION, Integer.valueOf(audioEnginePlayer2.d()));
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer3 = this.b;
            if (audioEnginePlayer3 == null) {
                l.a();
            }
            map3.put("playbackstate", Integer.valueOf(audioEnginePlayer3.c()));
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer4 = this.b;
            if (audioEnginePlayer4 == null) {
                l.a();
            }
            map4.put("playBitrate", Long.valueOf(audioEnginePlayer4.f()));
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer5 = this.b;
            if (audioEnginePlayer5 == null) {
                l.a();
            }
            map5.put("currentTime", Integer.valueOf(audioEnginePlayer5.e()));
            Map map6 = (Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            AudioEnginePlayer audioEnginePlayer6 = this.b;
            if (audioEnginePlayer6 == null) {
                l.a();
            }
            map6.put("cacheTime", Long.valueOf(audioEnginePlayer6.g()));
            objArr[1] = javaOnlyMap;
            callback2.invoke(objArr);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        audioEnginePlayer.k();
        AudioEnginePlayer audioEnginePlayer2 = this.b;
        if (audioEnginePlayer2 == null) {
            l.a();
        }
        audioEnginePlayer2.b((IAudioPlayerCallback) ZeusTransformUtils.preCheckCast(this, IAudioPlayerCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.xelement.audiott.IAudioPlayerCallback
    public void a(int i) {
        com.lynx.tasm.c j;
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null || (j = jVar.j()) == null) {
            return;
        }
        String str = "loading";
        if (i != 0 && i == 1) {
            str = "success";
        }
        com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(getSign(), "srcloadingstatechanged");
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        cVar.a("currentSrcID", audioEnginePlayer.a());
        cVar.a("code", Integer.valueOf(i));
        cVar.a("msg", str);
        j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.xelement.audiott.IAudioPlayerCallback
    public void a(String str, int i, String str2) {
        com.lynx.tasm.c j;
        l.d(str, "from");
        l.d(str2, "errMsg");
        LLog.c("LynxAudioTTView", "sign: " + String.valueOf(getSign()) + ", onError -> code=" + i + ", errMsg=" + str2);
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null || (j = jVar.j()) == null) {
            return;
        }
        com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(getSign(), PlayerMonitorEvent.LEVEL_ERROR);
        AudioEnginePlayer audioEnginePlayer = this.b;
        if (audioEnginePlayer == null) {
            l.a();
        }
        String b2 = audioEnginePlayer.b();
        if (b2 == null) {
            b2 = "";
        }
        cVar.a("currentSrcID", b2);
        cVar.a("code", Integer.valueOf(i));
        cVar.a("msg", str2);
        j.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LynxAudioTTView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020 X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020 X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020 X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020 X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/LynxAudioTTView$Companion;", "", "()V", "CALLBACK_PARAMS_KEY_CODE", "", "CALLBACK_PARAMS_KEY_CURRENT_SRC_ID", "CALLBACK_PARAMS_KEY_CURRENT_TIME", "CALLBACK_PARAMS_KEY_LOADING_SRC_ID", "CALLBACK_PARAMS_KEY_LOOP", "CALLBACK_PARAMS_KEY_MSG", "CALLBACK_PARAMS_KEY_SEEK_RESULT", "EVENT_ERROR", "EVENT_PLAYER_FINISHED", "EVENT_PLAYER_LOAD_STATE_CHANGE", "EVENT_PLAYER_SEEK_FINISH", "EVENT_PLAYER_STATE_CHANGE", "EVENT_PLAYER_TIME_UPDATE", "EVENT_SRC_LOAD_STATE_CHANGE", "GET_METHOD_CACHE_TIME", "GET_METHOD_CURRENT_SRC_ID", "GET_METHOD_CURRENT_TIME", "GET_METHOD_DURATION", "GET_METHOD_PLAYBACK_STATE", "GET_METHOD_PLAY_BIT_RATE", "PROP_ASYNC", "PROP_AUTO_PLAY", "PROP_HEADERS", "PROP_INTERVAL", "PROP_LOOP", "PROP_PLAYER_TYPE", "PROP_SRC", "STATE_PLAYER_INIT", "", "STATE_PLAYER_PAUSE", "STATE_PLAYER_PLAY", "STATE_PLAYER_PLAYABLE", "STATE_PLAYER_STALLED", "STATE_PLAYER_STOP", "STATE_SRC_LOADING", "STATE_SRC_LOAD_FINISH", "TAG", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
