package com.bytedance.ies.xelement.live;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.live.LivePlayerContainer;
import com.facebook.drawee.d.q;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: LynxLiveView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001IB\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010#\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020$H\u0014J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010(\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\bH\u0002J\b\u0010*\u001a\u00020&H\u0016J\u0012\u0010+\u001a\u00020&2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0012\u0010.\u001a\u00020&2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0012\u0010/\u001a\u00020&2\b\u00100\u001a\u0004\u0018\u000101H\u0007J\u0012\u00102\u001a\u00020&2\b\u00100\u001a\u0004\u0018\u000101H\u0007J(\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\u000e2\u0016\b\u0002\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000206\u0018\u000105H\u0002J\u0017\u00107\u001a\u00020&2\b\u00108\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u00109J\u0012\u0010:\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u000eH\u0007J\u0012\u0010;\u001a\u00020&2\b\u0010<\u001a\u0004\u0018\u00010\u000eH\u0007J\u0012\u0010=\u001a\u00020&2\b\u0010>\u001a\u0004\u0018\u00010\u000eH\u0007J\u0012\u0010?\u001a\u00020&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0007J\u0017\u0010@\u001a\u00020&2\b\u0010A\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u00109J\u0012\u0010B\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010\u000eH\u0007J\u0010\u0010D\u001a\u00020&2\u0006\u0010E\u001a\u00020FH\u0007J\u0012\u0010G\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010H\u001a\u00020&2\b\u00100\u001a\u0004\u0018\u000101H\u0007R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u000e\u0010\u001c\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012¨\u0006J"}, d2 = {"Lcom/bytedance/ies/xelement/live/LynxLiveView;", "Lcom/lynx/tasm/behavior/ui/LynxUI;", "Lcom/bytedance/ies/xelement/live/LivePlayerContainer;", "Landroid/view/View$OnAttachStateChangeListener;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "muteTemp", "", "getMuteTemp", "()Z", "setMuteTemp", "(Z)V", "posterTemp", "", "getPosterTemp", "()Ljava/lang/String;", "setPosterTemp", "(Ljava/lang/String;)V", "posterView", "Lcom/lynx/tasm/ui/image/FrescoImageView;", "getPosterView", "()Lcom/lynx/tasm/ui/image/FrescoImageView;", "setPosterView", "(Lcom/lynx/tasm/ui/image/FrescoImageView;)V", "qualitiesTemp", "getQualitiesTemp", "setQualitiesTemp", "roomId", "scaleType", "", "sharePlayer", "streamDataTemp", "getStreamDataTemp", "setStreamDataTemp", "createView", "Landroid/content/Context;", "handleObjectfit", "", "objectfit", "handlePoster", "hidePoster", "onDetach", "onViewAttachedToWindow", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "pause", Api.COL_PARAM, "Lcom/lynx/react/bridge/ReadableMap;", "play", "sendCustomEvents", "type", "", "", "setMute", "mute", "(Ljava/lang/Boolean;)V", "setObjectfit", "setPoster", "poster", "setQualities", "qualities", "setRoomId", "setSharePlayer", "share", "setStreamData", "streamData", "setVolume", "volume", "", "startPlay", "stop", "Companion", "x-element-live_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxLiveView extends LynxUI<LivePlayerContainer> implements View.OnAttachStateChangeListener {
    public static final a a = new a(null);
    private static com.facebook.drawee.b.b<?, ?, ?, ?> j;
    private FrescoImageView b;
    private volatile String c;
    private volatile String d;
    private volatile String e;
    private volatile boolean f;
    private volatile String g;
    private volatile boolean h;
    private int i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/lifecycle/LifecycleOwner;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h extends m implements Function1<LifecycleOwner, ab> {
        h() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LifecycleOwner) ZeusTransformUtils.preCheckCast(obj, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(LifecycleOwner lifecycleOwner) {
            MutableLiveData<String> seiUpdate;
            MutableLiveData<String> playerMediaError;
            MutableLiveData<Boolean> playComplete;
            MutableLiveData<Boolean> playResume;
            MutableLiveData<Boolean> playing;
            AbsLivePlayerView b;
            ILivePlayerClient client;
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(lifecycleOwner2, "it");
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(LynxLiveView.this.getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IRoomEventHub eventHub = (livePlayerContainer == null || (b = livePlayerContainer.getB()) == null || (client = b.getClient()) == null) ? null : client.getEventHub();
            if (eventHub != null && (playing = eventHub.getPlaying()) != null) {
                playing.observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.ies.xelement.live.LynxLiveView.h.1
                    public /* synthetic */ void onChanged(Object obj) {
                        a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public final void a(Boolean bool) {
                        if (l.a(bool, true)) {
                            LynxLiveView.a(LynxLiveView.this, "play", null, 2, null);
                            LynxLiveView.this.a(true);
                        } else {
                            LynxLiveView.a(LynxLiveView.this, "pause", null, 2, null);
                        }
                    }
                }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (eventHub != null && (playResume = eventHub.getPlayResume()) != null) {
                playResume.observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.ies.xelement.live.LynxLiveView.h.2
                    public /* synthetic */ void onChanged(Object obj) {
                        a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public final void a(Boolean bool) {
                        LynxLiveView.a(LynxLiveView.this, "resume", null, 2, null);
                    }
                }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (eventHub != null && (playComplete = eventHub.getPlayComplete()) != null) {
                playComplete.observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.ies.xelement.live.LynxLiveView.h.3
                    public /* synthetic */ void onChanged(Object obj) {
                        a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public final void a(Boolean bool) {
                        LynxLiveView.a(LynxLiveView.this, "ended", null, 2, null);
                    }
                }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (eventHub != null && (playerMediaError = eventHub.getPlayerMediaError()) != null) {
                playerMediaError.observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new Observer<String>() { // from class: com.bytedance.ies.xelement.live.LynxLiveView.h.4
                    public /* synthetic */ void onChanged(Object obj) {
                        a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public final void a(String str) {
                        LynxLiveView lynxLiveView = LynxLiveView.this;
                        n[] nVarArr = new n[1];
                        if (str == null) {
                            str = "";
                        }
                        nVarArr[0] = t.a("msg", str);
                        LynxLiveView.a(lynxLiveView, PlayerMonitorEvent.LEVEL_ERROR, ak.b(nVarArr));
                    }
                }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (eventHub == null || (seiUpdate = eventHub.getSeiUpdate()) == null) {
                return;
            }
            seiUpdate.observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new Observer<String>() { // from class: com.bytedance.ies.xelement.live.LynxLiveView.h.5
                public /* synthetic */ void onChanged(Object obj) {
                    a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public final void a(String str) {
                    LynxLiveView lynxLiveView = LynxLiveView.this;
                    n[] nVarArr = new n[1];
                    if (str == null) {
                        str = "";
                    }
                    nVarArr[0] = t.a("sei", str);
                    LynxLiveView.a(lynxLiveView, "sei", ak.b(nVarArr));
                }
            }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LynxLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R6\u0010\u000b\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\f8\u0004@\u0004X\u0085\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/bytedance/ies/xelement/live/LynxLiveView$Companion;", "", "()V", "EVENT_ENDED", "", "EVENT_ERROR", "EVENT_FROZEN", "EVENT_PAUSE", "EVENT_PLAY", "EVENT_RESUME", "EVENT_SEI", "mDraweeControllerBuilder", "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;", "mDraweeControllerBuilder$annotations", "getMDraweeControllerBuilder", "()Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;", "setMDraweeControllerBuilder", "(Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;)V", "x-element-live_newelement"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public LynxLiveView(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.g = Room.USER_FROM_TIMELINE;
        this.i = 2;
    }

    public static final /* synthetic */ void a(LynxLiveView lynxLiveView, String str, Map map) {
        lynxLiveView.a(str, (Map<String, ? extends Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [com.bytedance.ies.xelement.live.a, android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ LivePlayerContainer createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LivePlayerContainer a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        if (j == null) {
            j = (com.facebook.drawee.b.b) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a(), com.facebook.drawee.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.b = new FrescoImageView(context2, j, (com.lynx.tasm.ui.image.d) null, (Object) null);
        LivePlayerContainer livePlayerContainer = new LivePlayerContainer(context2, null, 0, 6, null);
        livePlayerContainer.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(this, View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        livePlayerContainer.addView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new ViewGroup.LayoutParams(-1, -1));
        return livePlayerContainer;
    }

    @LynxProp(name = "poster")
    public final void setPoster(String poster) {
        this.d = poster;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer != null) {
                livePlayerContainer.post((Runnable) ZeusTransformUtils.preCheckCast(new d(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            return;
        }
        a(this, false, 1, null);
    }

    /* compiled from: LynxLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LynxLiveView.a(LynxLiveView.this, false, 1, null);
        }
    }

    @LynxProp(name = "room-id")
    public final void setRoomId(String roomId) {
        if (roomId == null) {
            LivePlayerContainer.a aVar = LivePlayerContainer.a;
            long a2 = aVar.a();
            aVar.a(1 + a2);
            roomId = String.valueOf(a2);
        }
        this.g = roomId;
    }

    @LynxProp(name = "qualities")
    public final void setQualities(String qualities) {
        AbsLivePlayerView b2;
        ILivePlayerClient client;
        this.e = qualities;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer != null) {
                livePlayerContainer.post((Runnable) ZeusTransformUtils.preCheckCast(new e(qualities), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            return;
        }
        LivePlayerContainer livePlayerContainer2 = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerContainer2 == null || (b2 = livePlayerContainer2.getB()) == null || (client = b2.getClient()) == null) {
            return;
        }
        if (qualities == null) {
            qualities = "";
        }
        client.switchResolution(qualities);
    }

    /* compiled from: LynxLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e implements Runnable {
        final /* synthetic */ String b;

        e(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbsLivePlayerView b;
            ILivePlayerClient client;
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(LynxLiveView.this.getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer == null || (b = livePlayerContainer.getB()) == null || (client = b.getClient()) == null) {
                return;
            }
            String str = this.b;
            if (str == null) {
                str = "";
            }
            client.switchResolution(str);
        }
    }

    @LynxProp(name = "mute")
    public final void setMute(Boolean mute) {
        AbsLivePlayerView b2;
        ILivePlayerClient client;
        AbsLivePlayerView b3;
        ILivePlayerClient client2;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer != null) {
                livePlayerContainer.post((Runnable) ZeusTransformUtils.preCheckCast(new b(mute), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } else if (l.a(mute, true)) {
            LivePlayerContainer livePlayerContainer2 = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer2 != null && (b3 = livePlayerContainer2.getB()) != null && (client2 = b3.getClient()) != null) {
                client2.mute();
            }
        } else {
            LivePlayerContainer livePlayerContainer3 = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer3 != null && (b2 = livePlayerContainer3.getB()) != null && (client = b2.getClient()) != null) {
                client.unmute();
            }
        }
        this.f = mute != null ? mute.booleanValue() : false;
    }

    /* compiled from: LynxLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements Runnable {
        final /* synthetic */ Boolean b;

        b(Boolean bool) {
            this.b = bool;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbsLivePlayerView b;
            ILivePlayerClient client;
            AbsLivePlayerView b2;
            ILivePlayerClient client2;
            if (l.a(this.b, true)) {
                LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(LynxLiveView.this.getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (livePlayerContainer == null || (b2 = livePlayerContainer.getB()) == null || (client2 = b2.getClient()) == null) {
                    return;
                }
                client2.mute();
                return;
            }
            LivePlayerContainer livePlayerContainer2 = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(LynxLiveView.this.getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer2 == null || (b = livePlayerContainer2.getB()) == null || (client = b.getClient()) == null) {
                return;
            }
            client.unmute();
        }
    }

    @LynxProp(defaultDouble = 0.0d, name = "volume")
    public final void setVolume(float volume) {
        AbsLivePlayerView b2;
        ILivePlayerClient client;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer != null) {
                livePlayerContainer.post((Runnable) ZeusTransformUtils.preCheckCast(new g(volume), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            return;
        }
        LivePlayerContainer livePlayerContainer2 = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerContainer2 == null || (b2 = livePlayerContainer2.getB()) == null || (client = b2.getClient()) == null) {
            return;
        }
        client.setPlayerVolume(volume);
    }

    /* compiled from: LynxLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g implements Runnable {
        final /* synthetic */ float b;

        g(float f) {
            this.b = f;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbsLivePlayerView b;
            ILivePlayerClient client;
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(LynxLiveView.this.getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer == null || (b = livePlayerContainer.getB()) == null || (client = b.getClient()) == null) {
                return;
            }
            client.setPlayerVolume(this.b);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectfit(String objectfit) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer != null) {
                livePlayerContainer.post((Runnable) ZeusTransformUtils.preCheckCast(new c(objectfit), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            return;
        }
        a(objectfit);
    }

    /* compiled from: LynxLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements Runnable {
        final /* synthetic */ String b;

        c(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LynxLiveView.this.a(this.b);
        }
    }

    @LynxProp(name = "share-player")
    public final void setSharePlayer(Boolean share) {
        this.h = share != null ? share.booleanValue() : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        if (l.a(str, LynxVideoManagerLite.COVER)) {
            this.i = 2;
            FrescoImageView frescoImageView = this.b;
            if (frescoImageView != null) {
                frescoImageView.setScaleType(q.b.g);
            }
        } else if (l.a(str, LynxVideoManagerLite.CONTAIN)) {
            this.i = 1;
            FrescoImageView frescoImageView2 = this.b;
            if (frescoImageView2 != null) {
                frescoImageView2.setScaleType(q.b.c);
            }
        } else if (l.a(str, "inside")) {
            this.i = 0;
            FrescoImageView frescoImageView3 = this.b;
            if (frescoImageView3 != null) {
                frescoImageView3.setScaleType(q.b.f);
            }
        }
        a(this, false, 1, null);
    }

    @LynxProp(name = "streamData")
    public final void setStreamData(String streamData) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerContainer != null) {
                livePlayerContainer.post((Runnable) ZeusTransformUtils.preCheckCast(new f(streamData), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            return;
        }
        b(streamData);
    }

    /* compiled from: LynxLiveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f implements Runnable {
        final /* synthetic */ String b;

        f(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LynxLiveView.this.b(this.b);
        }
    }

    @LynxUIMethod
    public final void play(ReadableMap params) {
        b(this.c);
    }

    @LynxUIMethod
    public final void pause(ReadableMap params) {
        AbsLivePlayerView b2;
        ILivePlayerClient client;
        LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerContainer != null && (b2 = livePlayerContainer.getB()) != null && (client = b2.getClient()) != null) {
            client.stop();
        }
        a(this, false, 1, null);
    }

    @LynxUIMethod
    public final void stop(ReadableMap params) {
        AbsLivePlayerView b2;
        ILivePlayerClient client;
        LivePlayerContainer livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerContainer != null && (b2 = livePlayerContainer.getB()) != null && (client = b2.getClient()) != null) {
            client.stop();
        }
        a(this, false, 1, null);
    }

    static /* synthetic */ void a(LynxLiveView lynxLiveView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        lynxLiveView.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        LivePlayerContainer livePlayerContainer;
        AbsLivePlayerView b2;
        ILivePlayerClient client;
        if (z) {
            FrescoImageView frescoImageView = this.b;
            if (frescoImageView != null) {
                frescoImageView.setVisibility(8);
                return;
            }
            return;
        }
        FrescoImageView frescoImageView2 = this.b;
        if (frescoImageView2 != null) {
            frescoImageView2.setSrc(this.d);
        }
        int i = TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) ? 8 : 0;
        if (i == 0 && (livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && (b2 = livePlayerContainer.getB()) != null && (client = b2.getClient()) != null && !client.isPlaying()) {
            FrescoImageView frescoImageView3 = this.b;
            if (frescoImageView3 != null) {
                frescoImageView3.setVisibility(i);
                return;
            }
            return;
        }
        FrescoImageView frescoImageView4 = this.b;
        if (frescoImageView4 != null) {
            frescoImageView4.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        AbsLivePlayerView b2;
        IRenderView renderView;
        LivePlayerContainer livePlayerContainer;
        AbsLivePlayerView b3;
        ILivePlayerClient client;
        AbsLivePlayerView b4;
        ILivePlayerClient client2;
        LivePlayerContainer livePlayerContainer2 = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerContainer2 != null) {
            livePlayerContainer2.a(this.g, this.i);
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        this.c = str;
        LiveRequest.Builder mute = new LiveRequest.Builder().mute(this.f);
        if (str == null) {
            str = "";
        }
        LiveRequest.Builder streamData = mute.streamData(str);
        String str2 = this.e;
        LiveRequest build = streamData.resolution(str2 != null ? str2 : "").build();
        LivePlayerContainer livePlayerContainer3 = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerContainer3 != null && (b4 = livePlayerContainer3.getB()) != null && (client2 = b4.getClient()) != null) {
            client2.stream(build, (Function1) ZeusTransformUtils.preCheckCast(new h(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        LivePlayerContainer livePlayerContainer4 = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerContainer4 == null || (b2 = livePlayerContainer4.getB()) == null || (renderView = b2.getRenderView()) == null || (livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (b3 = livePlayerContainer.getB()) == null || (client = b3.getClient()) == null) {
            return;
        }
        client.bindRenderView(renderView);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        LivePlayerContainer livePlayerContainer;
        AbsLivePlayerView b2;
        ILivePlayerClient client;
        super.onDetach();
        this.c = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.h || (livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (b2 = livePlayerContainer.getB()) == null || (client = b2.getClient()) == null) {
            return;
        }
        client.stopAndRelease((Context) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void a(LynxLiveView lynxLiveView, String str, Map map, int i, Object obj) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            map2 = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        lynxLiveView.a(str, map2);
    }

    private final void a(String str, Map<String, ? extends Object> map) {
        com.lynx.tasm.c j2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int sign = getSign();
        if (map2 == null) {
            map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(sign, str, map2);
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null || (j2 = jVar.j()) == null) {
            return;
        }
        j2.a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        if (this.c != null) {
            a(this, false, 1, null);
            b(this.c);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        LivePlayerContainer livePlayerContainer;
        AbsLivePlayerView b2;
        ILivePlayerClient client;
        if (this.h || (livePlayerContainer = (LivePlayerContainer) ZeusTransformUtils.preCheckCast(getView(), LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (b2 = livePlayerContainer.getB()) == null || (client = b2.getClient()) == null) {
            return;
        }
        client.stopAndRelease((Context) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
