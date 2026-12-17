package com.bytedance.android.livesdk.player;

import android.content.Context;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LivePlayerStateMachine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/player/SideEffect;", "", "()V", "isReEntry", "", "()Z", "setReEntry", "(Z)V", "Background", "BindRenderView", "Paused", "Playing", "Preparing", "Released", "Stopped", "Lcom/bytedance/android/livesdk/player/SideEffect$Preparing;", "Lcom/bytedance/android/livesdk/player/SideEffect$Playing;", "Lcom/bytedance/android/livesdk/player/SideEffect$Background;", "Lcom/bytedance/android/livesdk/player/SideEffect$Paused;", "Lcom/bytedance/android/livesdk/player/SideEffect$Stopped;", "Lcom/bytedance/android/livesdk/player/SideEffect$Released;", "Lcom/bytedance/android/livesdk/player/SideEffect$BindRenderView;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.ak, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class SideEffect {
    private boolean a;

    private SideEffect() {
    }

    public /* synthetic */ SideEffect(kotlin.jvm.internal.g gVar) {
        this();
    }

    public final void a(boolean z) {
        this.a = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/player/SideEffect$Preparing;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "renderViewBound", "", "surfaceReady", "playerPrepared", "firstFrame", "reset", "preCreateSurface", "activity", "Landroid/content/Context;", "(ZZZZZZLandroid/content/Context;)V", "getActivity", "()Landroid/content/Context;", "setActivity", "(Landroid/content/Context;)V", "getFirstFrame", "()Z", "getPlayerPrepared", "getPreCreateSurface", "getRenderViewBound", "getReset", "getSurfaceReady", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.ak$e, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Preparing extends SideEffect {

        /* renamed from: a, reason: from toString */
        private final boolean renderViewBound;

        /* renamed from: b, reason: from toString */
        private final boolean surfaceReady;

        /* renamed from: c, reason: from toString */
        private final boolean playerPrepared;

        /* renamed from: d, reason: from toString */
        private final boolean firstFrame;

        /* renamed from: e, reason: from toString */
        private final boolean reset;

        /* renamed from: f, reason: from toString */
        private final boolean preCreateSurface;

        /* renamed from: g, reason: from toString */
        private Context activity;

        public Preparing() {
            this(false, false, false, false, false, false, null, RoomErrorKt.ERROR_CODE_SECRET_USER, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Preparing.class)) {
                return false;
            }
            Preparing preparing = (Preparing) ZeusTransformUtils.preCheckCast(other, Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this.renderViewBound == preparing.renderViewBound && this.surfaceReady == preparing.surfaceReady && this.playerPrepared == preparing.playerPrepared && this.firstFrame == preparing.firstFrame && this.reset == preparing.reset && this.preCreateSurface == preparing.preCreateSurface && kotlin.jvm.internal.l.a(this.activity, preparing.activity);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
        public int hashCode() {
            boolean z = this.renderViewBound;
            var r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            var r2 = this.surfaceReady;
            int i2 = r2;
            if (r2 != 0) {
                i2 = 1;
            }
            int i3 = (i + i2) * 31;
            var r22 = this.playerPrepared;
            int i4 = r22;
            if (r22 != 0) {
                i4 = 1;
            }
            int i5 = (i3 + i4) * 31;
            var r23 = this.firstFrame;
            int i6 = r23;
            if (r23 != 0) {
                i6 = 1;
            }
            int i7 = (i5 + i6) * 31;
            var r24 = this.reset;
            int i8 = r24;
            if (r24 != 0) {
                i8 = 1;
            }
            int i9 = (i7 + i8) * 31;
            boolean z2 = this.preCreateSurface;
            int i10 = (i9 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
            Context context = this.activity;
            return i10 + (context != null ? context.hashCode() : 0);
        }

        public String toString() {
            return "Preparing(renderViewBound=" + this.renderViewBound + ", surfaceReady=" + this.surfaceReady + ", playerPrepared=" + this.playerPrepared + ", firstFrame=" + this.firstFrame + ", reset=" + this.reset + ", preCreateSurface=" + this.preCreateSurface + ", activity=" + this.activity + ")";
        }

        /* renamed from: b, reason: from getter */
        public final boolean getRenderViewBound() {
            return this.renderViewBound;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getSurfaceReady() {
            return this.surfaceReady;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getPlayerPrepared() {
            return this.playerPrepared;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getFirstFrame() {
            return this.firstFrame;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getReset() {
            return this.reset;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getPreCreateSurface() {
            return this.preCreateSurface;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Preparing(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Context context) {
            super(null);
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.renderViewBound = z;
            this.surfaceReady = z2;
            this.playerPrepared = z3;
            this.firstFrame = z4;
            this.reset = z5;
            this.preCreateSurface = z6;
            this.activity = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Preparing(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Context context, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) == 0 ? z6 : false, (i & 64) != 0 ? (Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Context context) {
            this.activity = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Context getActivity() {
            return this.activity;
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/player/SideEffect$Playing;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "muted", "", "(Z)V", "getMuted", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.ak$d, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Playing extends SideEffect {

        /* renamed from: a, reason: from toString */
        private final boolean muted;

        public Playing() {
            this(false, 1, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Playing.class)) {
                return this.muted == ((Playing) ZeusTransformUtils.preCheckCast(other, Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).muted;
            }
            return false;
        }

        public int hashCode() {
            boolean z = this.muted;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "Playing(muted=" + this.muted + ")";
        }

        public Playing(boolean z) {
            super(null);
            this.muted = z;
        }

        public /* synthetic */ Playing(boolean z, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? false : z);
        }

        /* renamed from: b, reason: from getter */
        public final boolean getMuted() {
            return this.muted;
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/player/SideEffect$Background;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "muted", "", "(Z)V", "getMuted", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.ak$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Background extends SideEffect {

        /* renamed from: a, reason: from toString */
        private final boolean muted;

        public Background() {
            this(false, 1, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Background.class)) {
                return this.muted == ((Background) ZeusTransformUtils.preCheckCast(other, Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).muted;
            }
            return false;
        }

        public int hashCode() {
            boolean z = this.muted;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "Background(muted=" + this.muted + ")";
        }

        public Background(boolean z) {
            super(null);
            this.muted = z;
        }

        public /* synthetic */ Background(boolean z, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? false : z);
        }

        /* renamed from: b, reason: from getter */
        public final boolean getMuted() {
            return this.muted;
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/player/SideEffect$Paused;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "()V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.ak$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends SideEffect {
        public c() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/player/SideEffect$Stopped;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "()V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.ak$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g extends SideEffect {
        public g() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/player/SideEffect$Released;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "()V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.ak$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f extends SideEffect {
        public f() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/player/SideEffect$BindRenderView;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "()V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.ak$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends SideEffect {
        public b() {
            super(null);
        }
    }
}
