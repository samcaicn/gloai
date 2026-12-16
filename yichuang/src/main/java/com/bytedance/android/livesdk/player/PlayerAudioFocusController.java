package com.bytedance.android.livesdk.player;

import android.content.Context;
import android.media.AudioManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.com.bytedance.android.live.pushstream.AudioFocusChangedEvent;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* compiled from: PlayerAudioFocusController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u000bH\u0016J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020 H\u0002J\b\u0010'\u001a\u00020\u000bH\u0002J\u001a\u0010(\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020\u000bH\u0016J%\u0010*\u001a\u00020\u000b*\u00020+2\u0012\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020+0-\"\u00020+H\u0002¢\u0006\u0002\u0010.R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006/"}, d2 = {"Lcom/bytedance/android/livesdk/player/PlayerAudioFocusController;", "Lcom/bytedance/android/livesdk/player/api/IPlayerAudioFocusController;", "playerClient", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "audioManager", "Landroid/media/AudioManager;", "context", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "hasAudioFocus", "", "lostAudioFocusTime", "", "getLostAudioFocusTime", "()J", "setLostAudioFocusTime", "(J)V", "onFocusChangeListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "getPlayerClient", "()Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "sensitiveWithLossTransient", "getSensitiveWithLossTransient", "()Z", "setSensitiveWithLossTransient", "(Z)V", "abandonAudioFocus", "", "audioLostFocusTime", "doLossAudioFocus", "getFocusName", "", "focus", "", "listenAudioFocusInBackground", "enable", AppConstants.API_HOST_LOG_PREFIX, "msg", "noNeedResponseFocus", "requestAudioFocus", "mute", "isAnyOf", "", "args", "", "(Ljava/lang/Object;[Ljava/lang/Object;)Z", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.y, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerAudioFocusController implements IPlayerAudioFocusController {
    private boolean a;
    private WeakReference<Context> b;
    private long c;
    private final AudioManager d;
    private boolean e;
    private final AudioManager.OnAudioFocusChangeListener f;
    private final LivePlayerClient g;

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(int i) {
        return i != -3 ? i != -2 ? i != -1 ? i != 0 ? i != 1 ? "unknow" : "focus_gain" : "focus_none" : "focus_loss" : "focus_loss_transient" : "focus_transient_can_duck";
    }

    public PlayerAudioFocusController(LivePlayerClient livePlayerClient) {
        Context context;
        kotlin.jvm.internal.l.e(livePlayerClient, "playerClient");
        this.g = livePlayerClient;
        this.c = -1L;
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        Object systemService = (hostService == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : context.getSystemService(LiveMode.SCENE_AUDIO);
        this.d = (AudioManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(systemService, AudioManager.class) ? systemService : null, AudioManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = (AudioManager.OnAudioFocusChangeListener) ZeusTransformUtils.preCheckCast(new a(), AudioManager.OnAudioFocusChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: c, reason: from getter */
    public final LivePlayerClient getG() {
        return this.g;
    }

    public final void a(long j) {
        this.c = j;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    /* compiled from: PlayerAudioFocusController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/player/PlayerAudioFocusController$onFocusChangeListener$1", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "onAudioFocusChange", "", "focusChange", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.y$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements AudioManager.OnAudioFocusChangeListener {
        a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            Lifecycle lifecycle;
            Lifecycle.State currentState;
            PlayerAudioFocusController.this.a("onAudioFocusChange : " + PlayerAudioFocusController.this.a(focusChange));
            if (PlayerAudioFocusController.this.d()) {
                PlayerAudioFocusController.this.a("noNeedResponseFocus");
                return;
            }
            if (PlayerAudioFocusController.this.a(Integer.valueOf(focusChange), -1)) {
                PlayerAudioFocusController.this.a = false;
                PlayerAudioFocusController.this.e();
                return;
            }
            if (PlayerAudioFocusController.this.a(Integer.valueOf(focusChange), -2, -3)) {
                PlayerAudioFocusController.this.a = false;
                if (PlayerAudioFocusController.this.getE()) {
                    PlayerAudioFocusController.this.e();
                    return;
                }
                return;
            }
            if (focusChange == 1) {
                PlayerAudioFocusController.this.a = true;
                WeakReference weakReference = PlayerAudioFocusController.this.b;
                Context context = weakReference != null ? (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context, FragmentActivity.class) ? context : null, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && !currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                    PlayerAudioFocusController.this.a("gain focus failed! lifecycle.currentState not is resumed");
                    return;
                }
                PlayerAudioFocusController.this.a(-1L);
                PlayerAudioFocusController.this.getG().unmute();
                ILivePlayerHostService hostService = LivePlayer.playerService().hostService();
                if (hostService != null) {
                    hostService.postRxBusEvent(new AudioFocusChangedEvent(true));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        Lifecycle lifecycle;
        if (((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFgNotResponseAudioFocus() && !(!kotlin.jvm.internal.l.a(this.g.getOuterPlayerContext().getUseScene(), LivePlayerScene.INSTANCE.getINNER_DRAW()))) {
            WeakReference<Context> weakReference = this.b;
            Lifecycle.State state = null;
            Context context = weakReference != null ? (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (!ZeusTransformUtils.instanceOf(context, FragmentActivity.class)) {
                context = null;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                state = lifecycle.getCurrentState();
            }
            State currentState = this.g.getCurrentState();
            if (state != null && state.isAtLeast(Lifecycle.State.RESUMED) && ZeusTransformUtils.instanceOf(currentState, State.Playing.class)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        if (this.g.isPlaying()) {
            a("loss audio focus, mute player");
            this.c = System.currentTimeMillis();
            this.g.mute();
            ILivePlayerHostService hostService = LivePlayer.playerService().hostService();
            if (hostService != null) {
                hostService.postRxBusEvent(new AudioFocusChangedEvent(false));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController
    public boolean a(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AudioManager audioManager = this.d;
        Integer valueOf = audioManager != null ? Integer.valueOf(audioManager.requestAudioFocus(this.f, 3, 1)) : null;
        boolean z2 = valueOf != null && valueOf.intValue() == 1;
        this.a = z2;
        this.c = z2 ? -1L : System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append("gain audio focus ");
        sb.append(this.a ? "success" : "failed");
        sb.append(", cur context : ");
        sb.append(context2);
        sb.append(", onFocusChangeListener@");
        sb.append(this.f.hashCode());
        a(sb.toString());
        this.b = new WeakReference<>(context2);
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        this.b = new WeakReference<>(hostService != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController
    public void a(Context context) {
        a("unregisterAudioFocusListener@" + this.f.hashCode());
        AudioManager audioManager = this.d;
        Integer valueOf = audioManager != null ? Integer.valueOf(audioManager.abandonAudioFocus(this.f)) : null;
        this.a = valueOf != null && valueOf.intValue() == 1;
    }

    @Override // com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController
    public void a(boolean z) {
        this.e = z;
    }

    @Override // com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController
    /* renamed from: b, reason: from getter */
    public long getC() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        IPlayerLogger livePlayerOuterLogger = this.g.getLivePlayerOuterLogger();
        if (livePlayerOuterLogger != null) {
            ILivePlayerSpmLogger.DefaultImpls.logAudio$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Object obj, Object... objArr) {
        for (Object obj2 : objArr) {
            if (kotlin.jvm.internal.l.a(obj2, obj)) {
                return true;
            }
        }
        return false;
    }
}
