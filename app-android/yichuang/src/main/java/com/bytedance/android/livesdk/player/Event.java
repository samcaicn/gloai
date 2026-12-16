package com.bytedance.android.livesdk.player;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LivePlayerStateMachine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event;", "", "()V", "getName", "", "Background", "ChangeRenderView", "Foreground", "Mute", "Pause", "Prepare", "Release", "Start", "Stop", "UnMute", "Lcom/bytedance/android/livesdk/player/Event$Prepare;", "Lcom/bytedance/android/livesdk/player/Event$Start;", "Lcom/bytedance/android/livesdk/player/Event$ChangeRenderView;", "Lcom/bytedance/android/livesdk/player/Event$Pause;", "Lcom/bytedance/android/livesdk/player/Event$Stop;", "Lcom/bytedance/android/livesdk/player/Event$Release;", "Lcom/bytedance/android/livesdk/player/Event$Mute;", "Lcom/bytedance/android/livesdk/player/Event$UnMute;", "Lcom/bytedance/android/livesdk/player/Event$Foreground;", "Lcom/bytedance/android/livesdk/player/Event$Background;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class Event {
    public abstract String getName();

    private Event() {
    }

    public /* synthetic */ Event(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Prepare;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "FirstFrame", "PlayerPrepared", "PreCreateSurface", "RenderViewBound", "Reset", "SurfaceReady", "Lcom/bytedance/android/livesdk/player/Event$Prepare$Reset;", "Lcom/bytedance/android/livesdk/player/Event$Prepare$PlayerPrepared;", "Lcom/bytedance/android/livesdk/player/Event$Prepare$PreCreateSurface;", "Lcom/bytedance/android/livesdk/player/Event$Prepare$RenderViewBound;", "Lcom/bytedance/android/livesdk/player/Event$Prepare$SurfaceReady;", "Lcom/bytedance/android/livesdk/player/Event$Prepare$FirstFrame;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class Prepare extends Event {
        private Prepare() {
            super(null);
        }

        public /* synthetic */ Prepare(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Prepare$Reset;", "Lcom/bytedance/android/livesdk/player/Event$Prepare;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class Reset extends Prepare {
            public static final Reset INSTANCE = new Reset();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.Reset";
            }

            private Reset() {
                super(null);
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Prepare$PlayerPrepared;", "Lcom/bytedance/android/livesdk/player/Event$Prepare;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class PlayerPrepared extends Prepare {
            public static final PlayerPrepared INSTANCE = new PlayerPrepared();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.PlayerPrepared";
            }

            private PlayerPrepared() {
                super(null);
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Prepare$PreCreateSurface;", "Lcom/bytedance/android/livesdk/player/Event$Prepare;", "activity", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getActivity", "()Landroid/content/Context;", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class PreCreateSurface extends Prepare {
            private final Context activity;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PreCreateSurface(Context context) {
                super(null);
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.e(context2, "activity");
                this.activity = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            public final Context getActivity() {
                return this.activity;
            }

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.PreCreateSurface[activity:" + this.activity + ']';
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Prepare$RenderViewBound;", "Lcom/bytedance/android/livesdk/player/Event$Prepare;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class RenderViewBound extends Prepare {
            public static final RenderViewBound INSTANCE = new RenderViewBound();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.RenderViewBound";
            }

            private RenderViewBound() {
                super(null);
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Prepare$SurfaceReady;", "Lcom/bytedance/android/livesdk/player/Event$Prepare;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class SurfaceReady extends Prepare {
            public static final SurfaceReady INSTANCE = new SurfaceReady();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.SurfaceReady";
            }

            private SurfaceReady() {
                super(null);
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Prepare$FirstFrame;", "Lcom/bytedance/android/livesdk/player/Event$Prepare;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class FirstFrame extends Prepare {
            public static final FirstFrame INSTANCE = new FirstFrame();

            @Override // com.bytedance.android.livesdk.player.Event
            public String getName() {
                return "Prepare.FirstFrame";
            }

            private FirstFrame() {
                super(null);
            }
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Start;", "Lcom/bytedance/android/livesdk/player/Event;", "muted", "", "(Z)V", "getMuted", "()Z", "component1", "copy", "equals", "other", "", "getName", "", "hashCode", "", "toString", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Start extends Event {
        private final boolean muted;

        public Start() {
            this(false, 1, null);
        }

        public static /* synthetic */ Start copy$default(Start start, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = start.muted;
            }
            return start.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getMuted() {
            return this.muted;
        }

        public final Start copy(boolean muted) {
            return new Start(muted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Start.class)) {
                return this.muted == ((Start) ZeusTransformUtils.preCheckCast(other, Start.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).muted;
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
            return "Start(muted=" + this.muted + ")";
        }

        public Start(boolean z) {
            super(null);
            this.muted = z;
        }

        public /* synthetic */ Start(boolean z, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getMuted() {
            return this.muted;
        }

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Start[muted:" + this.muted + ']';
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$ChangeRenderView;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ChangeRenderView extends Event {
        public static final ChangeRenderView INSTANCE = new ChangeRenderView();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "ChangeRenderView";
        }

        private ChangeRenderView() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Pause;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Pause extends Event {
        public static final Pause INSTANCE = new Pause();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Pause";
        }

        private Pause() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Stop;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Stop extends Event {
        public static final Stop INSTANCE = new Stop();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Stop";
        }

        private Stop() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Release;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Release extends Event {
        public static final Release INSTANCE = new Release();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Release";
        }

        private Release() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Mute;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Mute extends Event {
        public static final Mute INSTANCE = new Mute();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Mute";
        }

        private Mute() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$UnMute;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class UnMute extends Event {
        public static final UnMute INSTANCE = new UnMute();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "UnMute";
        }

        private UnMute() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Foreground;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Foreground extends Event {
        public static final Foreground INSTANCE = new Foreground();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Foreground";
        }

        private Foreground() {
            super(null);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/player/Event$Background;", "Lcom/bytedance/android/livesdk/player/Event;", "()V", "getName", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Background extends Event {
        public static final Background INSTANCE = new Background();

        @Override // com.bytedance.android.livesdk.player.Event
        public String getName() {
            return "Background";
        }

        private Background() {
            super(null);
        }
    }
}
