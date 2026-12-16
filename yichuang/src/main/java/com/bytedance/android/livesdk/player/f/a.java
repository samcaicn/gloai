package com.bytedance.android.livesdk.player.f;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.n;

/* compiled from: LegacyLivePlayerView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements LifecycleOwner, ILivePlayerView {
    private Context a;
    private LivePlayerView b;
    private ILivePlayerClient c;
    private CompositeDisposable d;
    private String e;
    private String f;
    private String g;
    private String h;
    private LiveMode i;
    private long j;
    private String k;
    private ILivePlayerView.PlayerCallback l;
    private LifecycleRegistry m;

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void onBackground() {
    }

    public a(Context context, long j, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = new CompositeDisposable();
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = j;
        this.k = str;
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void setPlayerCallback(ILivePlayerView.PlayerCallback playerCallback) {
        this.l = (ILivePlayerView.PlayerCallback) ZeusTransformUtils.wrapperContextForParams(playerCallback, ILivePlayerView.PlayerCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void attachParentView(ViewGroup viewGroup) {
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a(viewGroup);
        this.d.clear();
        a(y.class);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.m = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.STARTED);
        if (this.a == null) {
        }
    }

    private <T> void a(Class<T> cls) {
        this.d.add(com.bytedance.android.livesdk.ak.a.a().a(cls).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$2SzFQpEpupFEJkQQEvhCra7O6ic
            public final void accept(Object obj) {
                a.this.a(obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        if (ZeusTransformUtils.instanceOf(obj, y.class)) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void a(y yVar) {
        ILivePlayerView.PlayerCallback playerCallback;
        if (yVar.b() == 7) {
            ILivePlayerView.PlayerCallback playerCallback2 = this.l;
            if (playerCallback2 != null) {
                playerCallback2.onRoomFinish();
                return;
            }
            return;
        }
        if (yVar.b() != 20 || (playerCallback = this.l) == null) {
            return;
        }
        playerCallback.onUserKicked();
    }

    private void a(Context context) {
        LivePlayerView livePlayerView = new LivePlayerView((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LivePlayerConfig.buildWith(LivePlayerScene.INSTANCE.getFLOAT_WINDOW(), this.j + ""));
        this.b = livePlayerView;
        if (livePlayerView.getLayoutParams() == null || this.b.getLayoutParams().width != -1 || this.b.getLayoutParams().height != -1) {
            this.b.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        }
        this.b.setVisibility(0);
        this.b.setScaleType(2);
    }

    private void a(ViewGroup viewGroup) {
        if (viewGroup.indexOfChild(this.b) < 0) {
            a();
            this.b.setVisibility(0);
            viewGroup.addView(this.b);
        }
    }

    private void a() {
        LivePlayerView livePlayerView = this.b;
        if (livePlayerView == null) {
            return;
        }
        livePlayerView.setVisibility(8);
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(this.b.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (viewGroup != null) {
            viewGroup.removeView(this.b);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void detachParentView() {
        this.d.clear();
        a();
        this.m.markState(Lifecycle.State.DESTROYED);
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void setDataSource(String str, String str2, LiveMode liveMode) {
        this.e = str;
        this.f = str2;
        this.i = liveMode;
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void setDefaultDataSource(StreamUrl streamUrl, String str, LiveMode liveMode) {
        if (streamUrl == null) {
            return;
        }
        this.h = str;
        this.i = liveMode;
        if (!TextUtils.isEmpty(streamUrl.getMultiStreamData())) {
            this.e = streamUrl.getMultiStreamData();
            this.f = streamUrl.getMultiStreamDefaultQualitySdkKey();
        } else {
            if (TextUtils.isEmpty(streamUrl.getRtmpPullUrl())) {
                return;
            }
            this.g = streamUrl.getRtmpPullUrl();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public boolean start() {
        if (this.c != null) {
            return true;
        }
        if (TextUtils.isEmpty(this.e) && TextUtils.isEmpty(this.g)) {
            return false;
        }
        this.c = this.b.getClient();
        try {
            b();
            return true;
        } catch (Exception e) {
            if (this.l != null) {
                this.l.onError(e.toString());
            }
            return false;
        }
    }

    private void b() {
        if (!TextUtils.isEmpty(this.e)) {
            this.c.stream(new LiveRequest.Builder().streamData(this.e).resolution(this.f).streamType(this.i).inBackground(true).preview(true).build(), new Function1() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$nLoF0dmt38oFfJ_4Uv1fpcKmFZQ
                public final Object invoke(Object obj) {
                    ab c;
                    c = a.this.c((LifecycleOwner) obj);
                    return c;
                }
            });
        } else {
            if (TextUtils.isEmpty(this.g)) {
                return;
            }
            LiveRequest build = new LiveRequest.Builder().streamType(this.i).inBackground(true).preview(true).build();
            build.setLegacyPullUrl(this.g);
            build.setLegacySdkParams(this.h);
            this.c.stream(build, new Function1() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$0MFp8SheXgK-hTwKdq8DLIdQlok
                public final Object invoke(Object obj) {
                    ab b;
                    b = a.this.b((LifecycleOwner) obj);
                    return b;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab c(LifecycleOwner lifecycleOwner) {
        a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return ab.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab b(LifecycleOwner lifecycleOwner) {
        a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return ab.a;
    }

    private void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient == null) {
            return;
        }
        IRoomEventHub eventHub = iLivePlayerClient.getEventHub();
        eventHub.getFirstFrame().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$0iyzYsKjQuLIqIM7PdruTp-hDps
            public final void onChanged(Object obj) {
                a.this.c((Boolean) obj);
            }
        });
        eventHub.getSeiUpdate().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$XEzCw-DKGNdRi1TAFO2SNcNLVj0
            public final void onChanged(Object obj) {
                a.this.b((String) obj);
            }
        });
        eventHub.getVideoSizeChanged().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$uFvutyX_TALktqwqKFCLlMQPzgQ
            public final void onChanged(Object obj) {
                a.this.a((n) obj);
            }
        });
        eventHub.getPlayerMute().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$PhkyDwGqPyVFXA_2B06k-R672xY
            public final void onChanged(Object obj) {
                a.this.b((Boolean) obj);
            }
        });
        eventHub.getPlayerMediaError().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$4etI6JIKOs3PJn72oyGHhmsnl74
            public final void onChanged(Object obj) {
                a.this.a((String) obj);
            }
        });
        eventHub.getPlayComplete().observe(lifecycleOwner2, new Observer() { // from class: com.bytedance.android.livesdk.player.f.-$$Lambda$a$6CZaVDVHSg7wLI-f-8ycLOgRbrI
            public final void onChanged(Object obj) {
                a.this.a((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Boolean bool) {
        ILivePlayerView.PlayerCallback playerCallback;
        if (bool == null || !bool.booleanValue() || (playerCallback = this.l) == null) {
            return;
        }
        playerCallback.onPlayDisplayed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        ILivePlayerView.PlayerCallback playerCallback = this.l;
        if (playerCallback != null) {
            playerCallback.onInteractSeiUpdate(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(n nVar) {
        ILivePlayerView.PlayerCallback playerCallback;
        if (nVar == null || (playerCallback = this.l) == null) {
            return;
        }
        playerCallback.onVideoSizeChanged(((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Boolean bool) {
        ILivePlayerView.PlayerCallback playerCallback;
        if (bool == null || (playerCallback = this.l) == null) {
            return;
        }
        playerCallback.onMute(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        ILivePlayerView.PlayerCallback playerCallback;
        if (str == null || (playerCallback = this.l) == null) {
            return;
        }
        playerCallback.onError(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        ILivePlayerView.PlayerCallback playerCallback;
        if (bool.booleanValue() && (playerCallback = this.l) != null) {
            playerCallback.onPlayComplete();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void stop(boolean z) {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            if (z) {
                iLivePlayerClient.stopAndRelease(null);
            } else {
                iLivePlayerClient.stop();
            }
            this.c = null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public boolean tryResumePlay() {
        if (TextUtils.isEmpty(this.e) && TextUtils.isEmpty(this.g)) {
            return false;
        }
        try {
            b();
            return true;
        } catch (Exception e) {
            if (this.l != null) {
                this.l.onError(e.toString());
            }
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void setMute(boolean z) {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            if (z) {
                iLivePlayerClient.mute();
            } else {
                iLivePlayerClient.unmute();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void release() {
        this.d.clear();
        this.a = ZeusTransformUtils.wrapperContext((Object) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public void onForeground() {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.unmute();
        }
    }

    public Lifecycle getLifecycle() {
        return this.m;
    }
}
