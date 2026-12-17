package com.bytedance.android.livesdk.player;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PlayerStates.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\nB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/player/State;", "", "()V", "getName", "", "Background", "Paused", "Playing", "Preparing", "Released", "Stopped", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "Lcom/bytedance/android/livesdk/player/State$Background;", "Lcom/bytedance/android/livesdk/player/State$Paused;", "Lcom/bytedance/android/livesdk/player/State$Stopped;", "Lcom/bytedance/android/livesdk/player/State$Released;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class State {
    public abstract String getName();

    private State() {
    }

    public /* synthetic */ State(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: PlayerStates.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/player/State$Preparing;", "Lcom/bytedance/android/livesdk/player/State;", "renderViewBound", "", "surfaceReady", "playerPrepared", "firstFrame", "(ZZZZ)V", "getFirstFrame", "()Z", "getPlayerPrepared", "getRenderViewBound", "getSurfaceReady", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "getName", "", "hashCode", "", "toString", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Preparing extends State {
        private final boolean firstFrame;
        private final boolean playerPrepared;
        private final boolean renderViewBound;
        private final boolean surfaceReady;

        public Preparing() {
            this(false, false, false, false, 15, null);
        }

        public static /* synthetic */ Preparing copy$default(Preparing preparing, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
            if ((i & 1) != 0) {
                z = preparing.renderViewBound;
            }
            if ((i & 2) != 0) {
                z2 = preparing.surfaceReady;
            }
            if ((i & 4) != 0) {
                z3 = preparing.playerPrepared;
            }
            if ((i & 8) != 0) {
                z4 = preparing.firstFrame;
            }
            return preparing.copy(z, z2, z3, z4);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getRenderViewBound() {
            return this.renderViewBound;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getSurfaceReady() {
            return this.surfaceReady;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getPlayerPrepared() {
            return this.playerPrepared;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getFirstFrame() {
            return this.firstFrame;
        }

        public final Preparing copy(boolean renderViewBound, boolean surfaceReady, boolean playerPrepared, boolean firstFrame) {
            return new Preparing(renderViewBound, surfaceReady, playerPrepared, firstFrame);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Preparing.class)) {
                return false;
            }
            Preparing preparing = (Preparing) ZeusTransformUtils.preCheckCast(other, Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this.renderViewBound == preparing.renderViewBound && this.surfaceReady == preparing.surfaceReady && this.playerPrepared == preparing.playerPrepared && this.firstFrame == preparing.firstFrame;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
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
            boolean z2 = this.firstFrame;
            return i5 + (z2 ? 1 : z2 ? 1 : 0);
        }

        public String toString() {
            return "Preparing(renderViewBound=" + this.renderViewBound + ", surfaceReady=" + this.surfaceReady + ", playerPrepared=" + this.playerPrepared + ", firstFrame=" + this.firstFrame + ")";
        }

        public final boolean getRenderViewBound() {
            return this.renderViewBound;
        }

        public final boolean getSurfaceReady() {
            return this.surfaceReady;
        }

        public final boolean getPlayerPrepared() {
            return this.playerPrepared;
        }

        public Preparing(boolean z, boolean z2, boolean z3, boolean z4) {
            super(null);
            this.renderViewBound = z;
            this.surfaceReady = z2;
            this.playerPrepared = z3;
            this.firstFrame = z4;
        }

        public /* synthetic */ Preparing(boolean z, boolean z2, boolean z3, boolean z4, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4);
        }

        public final boolean getFirstFrame() {
            return this.firstFrame;
        }

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Prepare[renderViewBound:" + this.renderViewBound + ", surfaceReady:" + this.surfaceReady + ", playerPrepared:" + this.playerPrepared + ", firstFrame:" + this.firstFrame + ']';
        }
    }

    /* compiled from: PlayerStates.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/player/State$Playing;", "Lcom/bytedance/android/livesdk/player/State;", "muted", "", "(Z)V", "getMuted", "()Z", "component1", "copy", "equals", "other", "", "getName", "", "hashCode", "", "toString", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Playing extends State {
        private final boolean muted;

        public Playing() {
            this(false, 1, null);
        }

        public static /* synthetic */ Playing copy$default(Playing playing, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = playing.muted;
            }
            return playing.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getMuted() {
            return this.muted;
        }

        public final Playing copy(boolean muted) {
            return new Playing(muted);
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

        public final boolean getMuted() {
            return this.muted;
        }

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Playing[muted:" + this.muted + ']';
        }
    }

    /* compiled from: PlayerStates.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/player/State$Background;", "Lcom/bytedance/android/livesdk/player/State;", "muted", "", "(Z)V", "getMuted", "()Z", "component1", "copy", "equals", "other", "", "getName", "", "hashCode", "", "toString", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Background extends State {
        private final boolean muted;

        public Background() {
            this(false, 1, null);
        }

        public static /* synthetic */ Background copy$default(Background background, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = background.muted;
            }
            return background.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getMuted() {
            return this.muted;
        }

        public final Background copy(boolean muted) {
            return new Background(muted);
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

        public final boolean getMuted() {
            return this.muted;
        }

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Background[muted:" + this.muted + ']';
        }
    }

    /* compiled from: PlayerStates.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/State$Paused;", "Lcom/bytedance/android/livesdk/player/State;", "()V", "getName", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Paused extends State {
        public static final Paused INSTANCE = new Paused();

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Paused";
        }

        private Paused() {
            super(null);
        }
    }

    /* compiled from: PlayerStates.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/State$Stopped;", "Lcom/bytedance/android/livesdk/player/State;", "()V", "getName", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Stopped extends State {
        public static final Stopped INSTANCE = new Stopped();

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Stopped";
        }

        private Stopped() {
            super(null);
        }
    }

    /* compiled from: PlayerStates.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/State$Released;", "Lcom/bytedance/android/livesdk/player/State;", "()V", "getName", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Released extends State {
        public static final Released INSTANCE = new Released();

        @Override // com.bytedance.android.livesdk.player.State
        public String getName() {
            return "Released";
        }

        private Released() {
            super(null);
        }
    }
}
