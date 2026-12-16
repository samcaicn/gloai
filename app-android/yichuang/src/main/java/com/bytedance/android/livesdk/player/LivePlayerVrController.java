package com.bytedance.android.livesdk.player;

import android.view.MotionEvent;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.player.vr.EulerAngle;
import com.bytedance.android.livesdk.player.vr.VrViewportAnimExecutor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: LivePlayerVrController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 I2\u00020\u0001:\u0001IB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u0017J\u0006\u00106\u001a\u000202J\u0006\u00107\u001a\u000202J\u000e\u00108\u001a\u0002022\u0006\u00109\u001a\u00020,J\b\u0010:\u001a\u00020\u0006H\u0016J@\u0010;\u001a\u0002022\u0006\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u00172\u0006\u0010?\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u0017H\u0016J\u0010\u0010C\u001a\u0002022\u0006\u0010D\u001a\u00020EH\u0016J\u0010\u0010F\u001a\u0002022\u0006\u00109\u001a\u00020,H\u0016J\u0006\u0010G\u001a\u000202J\u0010\u0010H\u001a\u0002022\u0006\u00109\u001a\u00020,H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\nR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\"\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\b\"\u0004\b$\u0010\nR\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006J"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerVrController;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVRController;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "animCanceled", "", "getAnimCanceled", "()Z", "setAnimCanceled", "(Z)V", "animExecutor", "Lcom/bytedance/android/livesdk/player/vr/VrViewportAnimExecutor;", "getAnimExecutor", "()Lcom/bytedance/android/livesdk/player/vr/VrViewportAnimExecutor;", "setAnimExecutor", "(Lcom/bytedance/android/livesdk/player/vr/VrViewportAnimExecutor;)V", "getClient", "()Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "firstAngle", "getFirstAngle", "setFirstAngle", "initAngleX", "", "getInitAngleX", "()F", "setInitAngleX", "(F)V", "initAngleY", "getInitAngleY", "setInitAngleY", "initAngleZ", "getInitAngleZ", "setInitAngleZ", "observed", "getObserved", "setObserved", "viewportAnimTimer", "Lio/reactivex/disposables/Disposable;", "getViewportAnimTimer", "()Lio/reactivex/disposables/Disposable;", "setViewportAnimTimer", "(Lio/reactivex/disposables/Disposable;)V", "watchMode", "", "getWatchMode", "()I", "setWatchMode", "(I)V", "handleVrAngleChange", "", "angleX", "angleY", "angleZ", "handleVrRelease", "handleVrShow", "handleVrWatchMode", "mode", "isVrLive", "onHeadPoseUpdate", "quatX", "quatY", "quatZ", "quatW", "posX", "posY", "posZ", "onTouchEvent", Api.KEY_V1, "Landroid/view/MotionEvent;", "setVrDirectMode", "viewPortAnim", "vrWatchMode", "Companion", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.t, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerVrController implements ILivePlayerVRController {
    public static final a a = new a(null);
    private Disposable b;
    private int c;
    private VrViewportAnimExecutor d;
    private boolean e;
    private float f;
    private float g;
    private float h;
    private boolean i;
    private final LivePlayerClient j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerVrController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.t$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            VrViewportAnimExecutor d = LivePlayerVrController.this.getD();
            if (d != null) {
                d.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerVrController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.t$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        c() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            VrViewportAnimExecutor d = LivePlayerVrController.this.getD();
            if (d != null) {
                d.a();
            }
        }
    }

    /* compiled from: LivePlayerVrController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerVrController$Companion;", "", "()V", "VIEWPORT_ANIM_ENABLE", "", "VIEWPORT_ANIM_SAMPLE", "", "VIEWPORT_ANIM_TIMEOUT", "", "VIEWPORT_MIN_ANGLE_DIFF", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.t$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public LivePlayerVrController(LivePlayerClient livePlayerClient) {
        kotlin.jvm.internal.l.e(livePlayerClient, "client");
        this.j = livePlayerClient;
        this.e = true;
    }

    /* renamed from: a, reason: from getter */
    public final VrViewportAnimExecutor getD() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public boolean isVrLive() {
        LiveStreamData t = this.j.getPlayerContext().getT();
        return t != null && t.b();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.l.e(event, Api.KEY_V1);
        ITTLivePlayer j = this.j.getPlayerContext().getJ();
        if (j != null) {
            j.a(event);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void setVrDirectMode(int mode) {
        ITTLivePlayer j = this.j.getPlayerContext().getJ();
        if (j != null) {
            j.b(mode);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void vrWatchMode(int mode) {
        a(mode);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void onHeadPoseUpdate(float quatX, float quatY, float quatZ, float quatW, float posX, float posY, float posZ) {
        List<Float> a2 = EulerAngle.a.a(quatW, quatX, quatY, quatZ);
        if (a2.size() < 3) {
            return;
        }
        this.j.getEventHub().getVrViewAngleChange().postValue(a2);
        a(((Number) ZeusTransformUtils.preCheckCast(a2.get(0), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), ((Number) ZeusTransformUtils.preCheckCast(a2.get(1), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), ((Number) ZeusTransformUtils.preCheckCast(a2.get(2), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
    }

    public final void a(int i) {
        this.c = i;
        if (i == ILivePlayerVRController.INSTANCE.getPANORAMA_WATCH_MODE_FULLSCREEN()) {
            this.i = true;
            Disposable disposable = this.b;
            if (disposable != null) {
                disposable.dispose();
            }
            com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        }
    }

    public final void a(float f, float f2, float f3) {
        if (this.i) {
            return;
        }
        if (this.e) {
            this.f = f;
            this.g = f2;
            this.h = f3;
            this.e = false;
            return;
        }
        double d = 2;
        if (Math.abs(f - this.f) > d || Math.abs(f2 - this.g) > d || Math.abs(f3 - this.h) > d) {
            this.i = true;
            Disposable disposable = this.b;
            if (disposable != null) {
                disposable.dispose();
            }
            com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        }
    }
}
