package com.bytedance.android.livesdk.player;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.PlayerStateMachine;
import com.bytedance.android.livesdk.player.SideEffect;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.statehandler.BackgroundStateHandler;
import com.bytedance.android.livesdk.player.statehandler.BindRenderViewStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PausedStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PlayingStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PreparingStateHandler;
import com.bytedance.android.livesdk.player.statehandler.ReleasedStateHandler;
import com.bytedance.android.livesdk.player.statehandler.StoppedStateHandler;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: LivePlayerStateMachine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0095\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)H\u0002J\u0006\u0010*\u001a\u00020+J\u0012\u0010,\u001a\u00020-2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0018\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u0010H\u0002JD\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020+2(\b\u0002\u00103\u001a\"\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0001\u0018\u000104j\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0001\u0018\u0001`52\b\b\u0002\u00106\u001a\u000207H\u0002J\u000e\u00108\u001a\u0002072\u0006\u00109\u001a\u00020#J2\u0010:\u001a\u00020-\"\b\b\u0000\u0010;*\u00020\u0010*\u001e\u0012\u0004\u0012\u0002H;0<R\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0=H\u0002J2\u0010>\u001a\u00020-\"\b\b\u0000\u0010;*\u00020\u0010*\u001e\u0012\u0004\u0012\u0002H;0<R\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0=H\u0002J\u001e\u0010?\u001a\u00020-*\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0=H\u0002J\u001e\u0010@\u001a\u00020-*\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0=H\u0002J\u001e\u0010A\u001a\u00020-*\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0=H\u0002J\u001e\u0010B\u001a\u00020-*\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0=H\u0002J\u001e\u0010C\u001a\u00020-*\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0=H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;", "", "context", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "(Lcom/bytedance/android/livesdk/player/LivePlayerContext;)V", "applicationBackgroundObserver", "com/bytedance/android/livesdk/player/LivePlayerStateMachine$applicationBackgroundObserver$2$1", "getApplicationBackgroundObserver", "()Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine$applicationBackgroundObserver$2$1;", "applicationBackgroundObserver$delegate", "Lkotlin/Lazy;", "backgroundStateHandler", "Lcom/bytedance/android/livesdk/player/statehandler/BackgroundStateHandler;", "bindRenderViewStateHandler", "Lcom/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler;", "curState", "Lcom/bytedance/android/livesdk/player/State;", "getCurState", "()Lcom/bytedance/android/livesdk/player/State;", "pausedStateHandler", "Lcom/bytedance/android/livesdk/player/statehandler/PausedStateHandler;", "playingStateHandler", "Lcom/bytedance/android/livesdk/player/statehandler/PlayingStateHandler;", "preparingStateHandler", "Lcom/bytedance/android/livesdk/player/statehandler/PreparingStateHandler;", "releasedStateHandler", "Lcom/bytedance/android/livesdk/player/statehandler/ReleasedStateHandler;", "stateChangeListener", "Lcom/bytedance/android/livesdk/player/PlayerMachineStatusChangeListener;", "getStateChangeListener", "()Lcom/bytedance/android/livesdk/player/PlayerMachineStatusChangeListener;", "setStateChangeListener", "(Lcom/bytedance/android/livesdk/player/PlayerMachineStatusChangeListener;)V", "stateMachine", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "stoppedStateHandler", "Lcom/bytedance/android/livesdk/player/statehandler/StoppedStateHandler;", "buildPrepareEffect", "state", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "getStateMachineCode", "", "init", "", "listenerAppBackgroundEvent", "oldState", "newState", AppConstants.API_HOST_LOG_PREFIX, "msg", "extras", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "simpleLog", "", "transition", Api.KEY_V1, "onResetPrepare", "S", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder;", "onStopOrRelease", "stateBackground", "statePaused", "statePlaying", "statePrepare", "stateStopped", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.r */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerStateMachine {
    private PlayerMachineStatusChangeListener a;
    private final BindRenderViewStateHandler b;
    private final PreparingStateHandler c;
    private final PlayingStateHandler d;
    private final BackgroundStateHandler e;
    private final PausedStateHandler f;
    private final StoppedStateHandler g;
    private final ReleasedStateHandler h;
    private final kotlin.g i;
    private final PlayerStateMachine<State, Event, SideEffect> j;
    private final LivePlayerContext k;

    private final LivePlayerStateMachine$applicationBackgroundObserver$2$1 c() {
        return (LivePlayerStateMachine$applicationBackgroundObserver$2$1) ZeusTransformUtils.preCheckCast(this.i.a(), LivePlayerStateMachine$applicationBackgroundObserver$2$1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.c<State, Event, SideEffect>, kotlin.ab> {
        f() {
            super(1);
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/player/State$Released;", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$f$1 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.c<State, Event, SideEffect>.a<State.Released>, kotlin.ab> {
            AnonymousClass1() {
                super(1);
            }

            /* compiled from: LivePlayerStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Released;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$RenderViewBound;", "invoke"}, k = 3, mv = {1, 4, 1})
            /* renamed from: com.bytedance.android.livesdk.player.r$f$1$1 */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
            public static final class C00041 extends kotlin.jvm.internal.m implements Function2<State.Released, Event.Prepare.RenderViewBound, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
                final /* synthetic */ PlayerStateMachine.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00041(PlayerStateMachine.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((State.Released) ZeusTransformUtils.preCheckCast(obj, State.Released.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.RenderViewBound) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.RenderViewBound.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Released released, Event.Prepare.RenderViewBound renderViewBound) {
                    kotlin.jvm.internal.l.e(released, "$receiver");
                    kotlin.jvm.internal.l.e(renderViewBound, "it");
                    State.Preparing preparing = new State.Preparing(true, false, false, false);
                    return this.b.a(released, preparing, LivePlayerStateMachine.this.a(preparing));
                }
            }

            /* compiled from: LivePlayerStateMachine.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Released;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$Reset;", "invoke"}, k = 3, mv = {1, 4, 1})
            /* renamed from: com.bytedance.android.livesdk.player.r$f$1$2 */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
            public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function2<State.Released, Event.Prepare.Reset, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
                final /* synthetic */ PlayerStateMachine.c.a b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(PlayerStateMachine.c.a aVar) {
                    super(2);
                    this.b = aVar;
                }

                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a((State.Released) ZeusTransformUtils.preCheckCast(obj, State.Released.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.Reset) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.Reset.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Released released, Event.Prepare.Reset reset) {
                    kotlin.jvm.internal.l.e(released, "$receiver");
                    kotlin.jvm.internal.l.e(reset, "it");
                    boolean z = LivePlayerStateMachine.this.k.getD().getRenderView() != null;
                    return this.b.a(released, new State.Preparing(z, false, false, false), new SideEffect.Preparing(z, false, false, false, true, false, null, 96, null));
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((PlayerStateMachine.c.a) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return kotlin.ab.a;
            }

            public final void a(PlayerStateMachine.c<State, Event, SideEffect>.a<State.Released> aVar) {
                kotlin.jvm.internal.l.e(aVar, "$receiver");
                aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.RenderViewBound.class), (Function2<? super State.Released, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new C00041(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.Reset.class), (Function2<? super State.Released, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Transition;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$f$2 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.e<? extends State, ? extends Event, ? extends SideEffect>, kotlin.ab> {
            AnonymousClass2() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((PlayerStateMachine.e) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return kotlin.ab.a;
            }

            public final void a(PlayerStateMachine.e<? extends State, ? extends Event, ? extends SideEffect> eVar) {
                SideEffect sideEffect;
                Event event;
                kotlin.jvm.internal.l.e(eVar, "it");
                PlayerStateMachine.e.Valid valid = (PlayerStateMachine.e.Valid) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(eVar, PlayerStateMachine.e.Valid.class) ? null : eVar, PlayerStateMachine.e.Valid.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (valid == null || (sideEffect = (SideEffect) ZeusTransformUtils.preCheckCast(valid.d(), SideEffect.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    return;
                }
                if (!ZeusTransformUtils.instanceOf(eVar, PlayerStateMachine.e.Valid.class)) {
                    eVar = null;
                }
                PlayerStateMachine.e.Valid valid2 = (PlayerStateMachine.e.Valid) ZeusTransformUtils.preCheckCast(eVar, PlayerStateMachine.e.Valid.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (valid2 == null || (event = (Event) ZeusTransformUtils.preCheckCast(valid2.b(), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    return;
                }
                if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.Preparing.class)) {
                    SideEffect.Preparing preparing = (SideEffect.Preparing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!ZeusTransformUtils.instanceOf(event, Event.Prepare.PreCreateSurface.class)) {
                        event = null;
                    }
                    Event.Prepare.PreCreateSurface preCreateSurface = (Event.Prepare.PreCreateSurface) ZeusTransformUtils.preCheckCast(event, Event.Prepare.PreCreateSurface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    preparing.a(preCreateSurface != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(preCreateSurface.getActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
                    LivePlayerStateMachine.this.c.a(sideEffect);
                    return;
                }
                if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.Playing.class)) {
                    LivePlayerStateMachine.this.d.a(sideEffect);
                    return;
                }
                if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.Background.class)) {
                    LivePlayerStateMachine.this.e.a(sideEffect);
                    return;
                }
                if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.c.class)) {
                    LivePlayerStateMachine.this.f.a(sideEffect);
                    return;
                }
                if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.g.class)) {
                    LivePlayerStateMachine.this.g.a(sideEffect);
                } else if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.f.class)) {
                    LivePlayerStateMachine.this.h.a(sideEffect);
                } else if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.b.class)) {
                    LivePlayerStateMachine.this.b.a(sideEffect);
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((PlayerStateMachine.c) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(PlayerStateMachine.c<State, Event, SideEffect> cVar) {
            kotlin.jvm.internal.l.e(cVar, "$receiver");
            cVar.a((PlayerStateMachine.c<State, Event, SideEffect>) new State.Preparing(false, false, false, false, 15, null));
            LivePlayerStateMachine.this.a(cVar);
            LivePlayerStateMachine.this.b(cVar);
            LivePlayerStateMachine.this.d(cVar);
            LivePlayerStateMachine.this.c(cVar);
            LivePlayerStateMachine.this.e(cVar);
            cVar.a(PlayerStateMachine.d.a_.a(State.Released.class), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            cVar.a((Function1<? super PlayerStateMachine.e<? extends State, ? extends Event, ? extends SideEffect>, kotlin.ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/player/State$Background;", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.c<State, Event, SideEffect>.a<State.Background>, kotlin.ab> {
        e() {
            super(1);
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Background;", "it", "Lcom/bytedance/android/livesdk/player/Event$Foreground;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$e$1 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function2<State.Background, Event.Foreground, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Background) ZeusTransformUtils.preCheckCast(obj, State.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Foreground) ZeusTransformUtils.preCheckCast(obj2, Event.Foreground.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Background background, Event.Foreground foreground) {
                kotlin.jvm.internal.l.e(background, "$receiver");
                kotlin.jvm.internal.l.e(foreground, "it");
                return this.a.a(background, new State.Playing(false, 1, null), new SideEffect.Playing(false, 1, null));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Background;", "it", "Lcom/bytedance/android/livesdk/player/Event$Start;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$e$2 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function2<State.Background, Event.Start, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Background) ZeusTransformUtils.preCheckCast(obj, State.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Start) ZeusTransformUtils.preCheckCast(obj2, Event.Start.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Background background, Event.Start start) {
                kotlin.jvm.internal.l.e(background, "$receiver");
                kotlin.jvm.internal.l.e(start, "it");
                return this.a.a(background, new State.Playing(false, 1, null), new SideEffect.Playing(false, 1, null));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Background;", "it", "Lcom/bytedance/android/livesdk/player/Event$Mute;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$e$3 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass3 extends kotlin.jvm.internal.m implements Function2<State.Background, Event.Mute, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Background) ZeusTransformUtils.preCheckCast(obj, State.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Mute) ZeusTransformUtils.preCheckCast(obj2, Event.Mute.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Background background, Event.Mute mute) {
                kotlin.jvm.internal.l.e(background, "$receiver");
                kotlin.jvm.internal.l.e(mute, "it");
                if (background.getMuted()) {
                    return PlayerStateMachine.c.a.a(this.a, background, null, 1, null);
                }
                PlayerStateMachine.c.a aVar = this.a;
                State.Background background2 = new State.Background(true);
                SideEffect.Background background3 = new SideEffect.Background(true);
                background3.a(true);
                kotlin.ab abVar = kotlin.ab.a;
                return aVar.a(background, background2, background3);
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Background;", "it", "Lcom/bytedance/android/livesdk/player/Event$UnMute;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$e$4 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass4 extends kotlin.jvm.internal.m implements Function2<State.Background, Event.UnMute, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Background) ZeusTransformUtils.preCheckCast(obj, State.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.UnMute) ZeusTransformUtils.preCheckCast(obj2, Event.UnMute.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Background background, Event.UnMute unMute) {
                kotlin.jvm.internal.l.e(background, "$receiver");
                kotlin.jvm.internal.l.e(unMute, "it");
                if (!background.getMuted()) {
                    return PlayerStateMachine.c.a.a(this.a, background, null, 1, null);
                }
                PlayerStateMachine.c.a aVar = this.a;
                State.Background background2 = new State.Background(false);
                SideEffect.Background background3 = new SideEffect.Background(false);
                background3.a(true);
                kotlin.ab abVar = kotlin.ab.a;
                return aVar.a(background, background2, background3);
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Background;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$RenderViewBound;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$e$5 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass5 extends kotlin.jvm.internal.m implements Function2<State.Background, Event.Prepare.RenderViewBound, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Background) ZeusTransformUtils.preCheckCast(obj, State.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.RenderViewBound) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.RenderViewBound.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Background background, Event.Prepare.RenderViewBound renderViewBound) {
                kotlin.jvm.internal.l.e(background, "$receiver");
                kotlin.jvm.internal.l.e(renderViewBound, "it");
                return this.a.a(background, background, new SideEffect.b());
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((PlayerStateMachine.c.a) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(PlayerStateMachine.c<State, Event, SideEffect>.a<State.Background> aVar) {
            kotlin.jvm.internal.l.e(aVar, "$receiver");
            aVar.a(PlayerStateMachine.d.a_.a(Event.Foreground.class), (Function2<? super State.Background, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Start.class), (Function2<? super State.Background, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Mute.class), (Function2<? super State.Background, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.UnMute.class), (Function2<? super State.Background, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass4(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2()) {
                aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.RenderViewBound.class), (Function2<? super State.Background, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass5(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            LivePlayerStateMachine.this.a(aVar);
            LivePlayerStateMachine.this.b(aVar);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/player/State$Paused;", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.c<State, Event, SideEffect>.a<State.Paused>, kotlin.ab> {
        g() {
            super(1);
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Paused;", "it", "Lcom/bytedance/android/livesdk/player/Event$Start;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$g$1 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function2<State.Paused, Event.Start, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PlayerStateMachine.c.a aVar) {
                super(2);
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Paused) ZeusTransformUtils.preCheckCast(obj, State.Paused.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Start) ZeusTransformUtils.preCheckCast(obj2, Event.Start.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Paused paused, Event.Start start) {
                kotlin.jvm.internal.l.e(paused, "$receiver");
                kotlin.jvm.internal.l.e(start, "it");
                PlayerStateMachine.c.a aVar = this.b;
                State.Playing playing = new State.Playing(false, 1, null);
                LiveRequest a = LivePlayerStateMachine.this.k.getA();
                return aVar.a(paused, playing, new SideEffect.Playing(a != null ? a.getMute() : false));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((PlayerStateMachine.c.a) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(PlayerStateMachine.c<State, Event, SideEffect>.a<State.Paused> aVar) {
            kotlin.jvm.internal.l.e(aVar, "$receiver");
            aVar.a(PlayerStateMachine.d.a_.a(Event.Start.class), (Function2<? super State.Paused, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LivePlayerStateMachine.this.a(aVar);
            LivePlayerStateMachine.this.b(aVar);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.c<State, Event, SideEffect>.a<State.Playing>, kotlin.ab> {
        h() {
            super(1);
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Start;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$h$1 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function2<State.Playing, Event.Start, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PlayerStateMachine.c.a aVar) {
                super(2);
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Playing) ZeusTransformUtils.preCheckCast(obj, State.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Start) ZeusTransformUtils.preCheckCast(obj2, Event.Start.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Playing playing, Event.Start start) {
                kotlin.jvm.internal.l.e(playing, "$receiver");
                kotlin.jvm.internal.l.e(start, "it");
                PlayerStateMachine.c.a aVar = this.b;
                LiveRequest a = LivePlayerStateMachine.this.k.getA();
                return aVar.a((PlayerStateMachine.c.a) playing, (State.Playing) new SideEffect.Playing(a != null ? a.getMute() : false));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Pause;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$h$2 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function2<State.Playing, Event.Pause, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Playing) ZeusTransformUtils.preCheckCast(obj, State.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Pause) ZeusTransformUtils.preCheckCast(obj2, Event.Pause.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Playing playing, Event.Pause pause) {
                kotlin.jvm.internal.l.e(playing, "$receiver");
                kotlin.jvm.internal.l.e(pause, "it");
                return this.a.a(playing, State.Paused.INSTANCE, new SideEffect.c());
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Mute;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$h$3 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass3 extends kotlin.jvm.internal.m implements Function2<State.Playing, Event.Mute, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Playing) ZeusTransformUtils.preCheckCast(obj, State.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Mute) ZeusTransformUtils.preCheckCast(obj2, Event.Mute.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Playing playing, Event.Mute mute) {
                kotlin.jvm.internal.l.e(playing, "$receiver");
                kotlin.jvm.internal.l.e(mute, "it");
                if (playing.getMuted()) {
                    return PlayerStateMachine.c.a.a(this.a, playing, null, 1, null);
                }
                return this.a.a(playing, new State.Playing(true), new SideEffect.Playing(true));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "it", "Lcom/bytedance/android/livesdk/player/Event$UnMute;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$h$4 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass4 extends kotlin.jvm.internal.m implements Function2<State.Playing, Event.UnMute, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Playing) ZeusTransformUtils.preCheckCast(obj, State.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.UnMute) ZeusTransformUtils.preCheckCast(obj2, Event.UnMute.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Playing playing, Event.UnMute unMute) {
                kotlin.jvm.internal.l.e(playing, "$receiver");
                kotlin.jvm.internal.l.e(unMute, "it");
                if (!playing.getMuted()) {
                    return PlayerStateMachine.c.a.a(this.a, playing, null, 1, null);
                }
                return this.a.a(playing, new State.Playing(false), new SideEffect.Playing(false));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Background;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$h$5 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass5 extends kotlin.jvm.internal.m implements Function2<State.Playing, Event.Background, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(PlayerStateMachine.c.a aVar) {
                super(2);
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Playing) ZeusTransformUtils.preCheckCast(obj, State.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Background) ZeusTransformUtils.preCheckCast(obj2, Event.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Playing playing, Event.Background background) {
                boolean muted;
                kotlin.jvm.internal.l.e(playing, "$receiver");
                kotlin.jvm.internal.l.e(background, "it");
                if (((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFixBackgroundMute()) {
                    LiveRequest a = LivePlayerStateMachine.this.k.getA();
                    muted = a != null ? a.getMute() : false;
                } else {
                    muted = playing.getMuted();
                }
                return this.b.a(playing, new State.Background(muted), new SideEffect.Background(muted));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$RenderViewBound;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$h$6 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass6 extends kotlin.jvm.internal.m implements Function2<State.Playing, Event.Prepare.RenderViewBound, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Playing) ZeusTransformUtils.preCheckCast(obj, State.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.RenderViewBound) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.RenderViewBound.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Playing playing, Event.Prepare.RenderViewBound renderViewBound) {
                kotlin.jvm.internal.l.e(playing, "$receiver");
                kotlin.jvm.internal.l.e(renderViewBound, "it");
                return this.a.a((PlayerStateMachine.c.a) playing, (State.Playing) new SideEffect.b());
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Playing;", "it", "Lcom/bytedance/android/livesdk/player/Event$ChangeRenderView;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$h$7 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass7 extends kotlin.jvm.internal.m implements Function2<State.Playing, Event.ChangeRenderView, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Playing) ZeusTransformUtils.preCheckCast(obj, State.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.ChangeRenderView) ZeusTransformUtils.preCheckCast(obj2, Event.ChangeRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Playing playing, Event.ChangeRenderView changeRenderView) {
                kotlin.jvm.internal.l.e(playing, "$receiver");
                kotlin.jvm.internal.l.e(changeRenderView, "it");
                return this.a.a((PlayerStateMachine.c.a) playing, (State.Playing) new SideEffect.b());
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((PlayerStateMachine.c.a) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(PlayerStateMachine.c<State, Event, SideEffect>.a<State.Playing> aVar) {
            kotlin.jvm.internal.l.e(aVar, "$receiver");
            aVar.a(PlayerStateMachine.d.a_.a(Event.Start.class), (Function2<? super State.Playing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Pause.class), (Function2<? super State.Playing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Mute.class), (Function2<? super State.Playing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.UnMute.class), (Function2<? super State.Playing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass4(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Background.class), (Function2<? super State.Playing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass5(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.RenderViewBound.class), (Function2<? super State.Playing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass6(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.ChangeRenderView.class), (Function2<? super State.Playing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass7(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LivePlayerStateMachine.this.a(aVar);
            LivePlayerStateMachine.this.b(aVar);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.c<State, Event, SideEffect>.a<State.Preparing>, kotlin.ab> {
        i() {
            super(1);
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$Reset;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$i$1 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function2<State.Preparing, Event.Prepare.Reset, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Preparing) ZeusTransformUtils.preCheckCast(obj, State.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.Reset) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.Reset.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Preparing preparing, Event.Prepare.Reset reset) {
                kotlin.jvm.internal.l.e(preparing, "$receiver");
                kotlin.jvm.internal.l.e(reset, "it");
                return this.a.a(preparing, new State.Preparing(preparing.getRenderViewBound(), preparing.getSurfaceReady(), false, false), new SideEffect.Preparing(preparing.getRenderViewBound(), preparing.getSurfaceReady(), false, false, true, false, null, 96, null));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$PreCreateSurface;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$i$2 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function2<State.Preparing, Event.Prepare.PreCreateSurface, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Preparing) ZeusTransformUtils.preCheckCast(obj, State.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.PreCreateSurface) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.PreCreateSurface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Preparing preparing, Event.Prepare.PreCreateSurface preCreateSurface) {
                kotlin.jvm.internal.l.e(preparing, "$receiver");
                kotlin.jvm.internal.l.e(preCreateSurface, "it");
                return this.a.a((PlayerStateMachine.c.a) preparing, (State.Preparing) new SideEffect.Preparing(false, false, false, false, false, true, null, 95, null));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$RenderViewBound;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$i$3 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass3 extends kotlin.jvm.internal.m implements Function2<State.Preparing, Event.Prepare.RenderViewBound, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(PlayerStateMachine.c.a aVar) {
                super(2);
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Preparing) ZeusTransformUtils.preCheckCast(obj, State.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.RenderViewBound) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.RenderViewBound.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Preparing preparing, Event.Prepare.RenderViewBound renderViewBound) {
                kotlin.jvm.internal.l.e(preparing, "$receiver");
                kotlin.jvm.internal.l.e(renderViewBound, "it");
                State.Preparing preparing2 = new State.Preparing(true, preparing.getSurfaceReady(), preparing.getPlayerPrepared(), preparing.getFirstFrame());
                return this.b.a(preparing, preparing2, LivePlayerStateMachine.this.a(preparing2));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$SurfaceReady;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$i$4 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass4 extends kotlin.jvm.internal.m implements Function2<State.Preparing, Event.Prepare.SurfaceReady, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(PlayerStateMachine.c.a aVar) {
                super(2);
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Preparing) ZeusTransformUtils.preCheckCast(obj, State.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.SurfaceReady) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.SurfaceReady.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Preparing preparing, Event.Prepare.SurfaceReady surfaceReady) {
                kotlin.jvm.internal.l.e(preparing, "$receiver");
                kotlin.jvm.internal.l.e(surfaceReady, "it");
                State.Preparing preparing2 = new State.Preparing(preparing.getRenderViewBound(), true, preparing.getPlayerPrepared(), preparing.getFirstFrame());
                return this.b.a(preparing, preparing2, LivePlayerStateMachine.this.a(preparing2));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$PlayerPrepared;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$i$5 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass5 extends kotlin.jvm.internal.m implements Function2<State.Preparing, Event.Prepare.PlayerPrepared, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(PlayerStateMachine.c.a aVar) {
                super(2);
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Preparing) ZeusTransformUtils.preCheckCast(obj, State.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.PlayerPrepared) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.PlayerPrepared.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Preparing preparing, Event.Prepare.PlayerPrepared playerPrepared) {
                kotlin.jvm.internal.l.e(preparing, "$receiver");
                kotlin.jvm.internal.l.e(playerPrepared, "it");
                State.Preparing preparing2 = new State.Preparing(preparing.getRenderViewBound(), preparing.getSurfaceReady(), true, preparing.getFirstFrame());
                return this.b.a(preparing, preparing2, LivePlayerStateMachine.this.a(preparing2));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$FirstFrame;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$i$6 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass6 extends kotlin.jvm.internal.m implements Function2<State.Preparing, Event.Prepare.FirstFrame, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(PlayerStateMachine.c.a aVar) {
                super(2);
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Preparing) ZeusTransformUtils.preCheckCast(obj, State.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.FirstFrame) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.FirstFrame.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Preparing preparing, Event.Prepare.FirstFrame firstFrame) {
                kotlin.jvm.internal.l.e(preparing, "$receiver");
                kotlin.jvm.internal.l.e(firstFrame, "it");
                State.Preparing preparing2 = new State.Preparing(preparing.getRenderViewBound(), preparing.getSurfaceReady(), preparing.getPlayerPrepared(), true);
                return this.b.a(preparing, preparing2, LivePlayerStateMachine.this.a(preparing2));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Preparing;", "it", "Lcom/bytedance/android/livesdk/player/Event$Start;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$i$7 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass7 extends kotlin.jvm.internal.m implements Function2<State.Preparing, Event.Start, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(PlayerStateMachine.c.a aVar) {
                super(2);
                this.b = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Preparing) ZeusTransformUtils.preCheckCast(obj, State.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Start) ZeusTransformUtils.preCheckCast(obj2, Event.Start.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Preparing preparing, Event.Start start) {
                kotlin.jvm.internal.l.e(preparing, "$receiver");
                kotlin.jvm.internal.l.e(start, "it");
                PlayerStateMachine.c.a aVar = this.b;
                State.Playing playing = new State.Playing(false, 1, null);
                LiveRequest a = LivePlayerStateMachine.this.k.getA();
                return aVar.a(preparing, playing, new SideEffect.Playing(a != null ? a.getMute() : false));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((PlayerStateMachine.c.a) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(PlayerStateMachine.c<State, Event, SideEffect>.a<State.Preparing> aVar) {
            kotlin.jvm.internal.l.e(aVar, "$receiver");
            aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.Reset.class), (Function2<? super State.Preparing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.PreCreateSurface.class), (Function2<? super State.Preparing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.RenderViewBound.class), (Function2<? super State.Preparing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass3(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.SurfaceReady.class), (Function2<? super State.Preparing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass4(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.PlayerPrepared.class), (Function2<? super State.Preparing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass5(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Event.Prepare.FirstFrame firstFrame = Event.Prepare.FirstFrame.INSTANCE;
            aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.FirstFrame.class).a((Function1) ZeusTransformUtils.preCheckCast(new PlayerStateMachine.d.a_.C0002a(firstFrame), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), (Function2<? super State.Preparing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass6(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Start.class), (Function2<? super State.Preparing, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass7(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LivePlayerStateMachine.this.b(aVar);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001e\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/bytedance/android/livesdk/player/State$Stopped;", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$GraphBuilder;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.c<State, Event, SideEffect>.a<State.Stopped>, kotlin.ab> {
        j() {
            super(1);
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Stopped;", "it", "Lcom/bytedance/android/livesdk/player/Event$Start;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$j$1 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function2<State.Stopped, Event.Start, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Stopped) ZeusTransformUtils.preCheckCast(obj, State.Stopped.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Start) ZeusTransformUtils.preCheckCast(obj2, Event.Start.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Stopped stopped, Event.Start start) {
                kotlin.jvm.internal.l.e(stopped, "$receiver");
                kotlin.jvm.internal.l.e(start, "it");
                return this.a.a(stopped, new State.Playing(false, 1, null), new SideEffect.Playing(false, 1, null));
            }
        }

        /* compiled from: LivePlayerStateMachine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "Lcom/bytedance/android/livesdk/player/State$Stopped;", "it", "Lcom/bytedance/android/livesdk/player/Event$Release;", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.r$j$2 */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function2<State.Stopped, Event.Release, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
            final /* synthetic */ PlayerStateMachine.c.a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(PlayerStateMachine.c.a aVar) {
                super(2);
                this.a = aVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((State.Stopped) ZeusTransformUtils.preCheckCast(obj, State.Stopped.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Release) ZeusTransformUtils.preCheckCast(obj2, Event.Release.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final PlayerStateMachine.Graph.a.TransitionTo<State, SideEffect> a(State.Stopped stopped, Event.Release release) {
                kotlin.jvm.internal.l.e(stopped, "$receiver");
                kotlin.jvm.internal.l.e(release, "it");
                return this.a.a(stopped, State.Released.INSTANCE, new SideEffect.f());
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((PlayerStateMachine.c.a) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(PlayerStateMachine.c<State, Event, SideEffect>.a<State.Stopped> aVar) {
            kotlin.jvm.internal.l.e(aVar, "$receiver");
            aVar.a(PlayerStateMachine.d.a_.a(Event.Start.class), (Function2<? super State.Stopped, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            aVar.a(PlayerStateMachine.d.a_.a(Event.Release.class), (Function2<? super State.Stopped, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new AnonymousClass2(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            LivePlayerStateMachine.this.a(aVar);
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0002*\u0002H\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "S", "it", "Lcom/bytedance/android/livesdk/player/Event$Prepare$Reset;", "invoke", "(Lcom/bytedance/android/livesdk/player/State;Lcom/bytedance/android/livesdk/player/Event$Prepare$Reset;)Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<S> extends kotlin.jvm.internal.m implements Function2<S, Event.Prepare.Reset, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
        final /* synthetic */ PlayerStateMachine.c.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(PlayerStateMachine.c.a aVar) {
            super(2);
            this.a = aVar;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((State) ZeusTransformUtils.preCheckCast(obj, State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Prepare.Reset) ZeusTransformUtils.preCheckCast(obj2, Event.Prepare.Reset.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final PlayerStateMachine.Graph.a.TransitionTo a(State state, Event.Prepare.Reset reset) {
            kotlin.jvm.internal.l.e(state, "$receiver");
            kotlin.jvm.internal.l.e(reset, "it");
            return this.a.a(state, new State.Preparing(true, true, false, false), new SideEffect.Preparing(true, true, false, false, true, false, null, 96, null));
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0002*\u0002H\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "S", "it", "Lcom/bytedance/android/livesdk/player/Event$Stop;", "invoke", "(Lcom/bytedance/android/livesdk/player/State;Lcom/bytedance/android/livesdk/player/Event$Stop;)Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<S> extends kotlin.jvm.internal.m implements Function2<S, Event.Stop, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
        final /* synthetic */ PlayerStateMachine.c.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PlayerStateMachine.c.a aVar) {
            super(2);
            this.a = aVar;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((State) ZeusTransformUtils.preCheckCast(obj, State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Stop) ZeusTransformUtils.preCheckCast(obj2, Event.Stop.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final PlayerStateMachine.Graph.a.TransitionTo a(State state, Event.Stop stop) {
            kotlin.jvm.internal.l.e(state, "$receiver");
            kotlin.jvm.internal.l.e(stop, "it");
            return this.a.a(state, State.Stopped.INSTANCE, new SideEffect.g());
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0002*\u0002H\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "S", "it", "Lcom/bytedance/android/livesdk/player/Event$Release;", "invoke", "(Lcom/bytedance/android/livesdk/player/State;Lcom/bytedance/android/livesdk/player/Event$Release;)Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Graph$State$TransitionTo;"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<S> extends kotlin.jvm.internal.m implements Function2<S, Event.Release, PlayerStateMachine.Graph.a.TransitionTo<? extends State, ? extends SideEffect>> {
        final /* synthetic */ PlayerStateMachine.c.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(PlayerStateMachine.c.a aVar) {
            super(2);
            this.a = aVar;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((State) ZeusTransformUtils.preCheckCast(obj, State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Event.Release) ZeusTransformUtils.preCheckCast(obj2, Event.Release.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final PlayerStateMachine.Graph.a.TransitionTo a(State state, Event.Release release) {
            kotlin.jvm.internal.l.e(state, "$receiver");
            kotlin.jvm.internal.l.e(release, "it");
            return this.a.a(state, State.Released.INSTANCE, new SideEffect.f());
        }
    }

    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "newTransition", "Lcom/bytedance/android/livesdk/player/PlayerStateMachine$Transition;", "Lcom/bytedance/android/livesdk/player/State;", "Lcom/bytedance/android/livesdk/player/Event;", "Lcom/bytedance/android/livesdk/player/SideEffect;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k extends kotlin.jvm.internal.m implements Function1<PlayerStateMachine.e<? extends State, ? extends Event, ? extends SideEffect>, kotlin.ab> {
        final /* synthetic */ State b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(State state, String str, String str2) {
            super(1);
            this.b = state;
            this.c = str;
            this.d = str2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((PlayerStateMachine.e) ZeusTransformUtils.preCheckCast(obj, PlayerStateMachine.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(PlayerStateMachine.e<? extends State, ? extends Event, ? extends SideEffect> eVar) {
            kotlin.jvm.internal.l.e(eVar, "newTransition");
            if (ZeusTransformUtils.instanceOf(eVar, PlayerStateMachine.e.Valid.class) && (!kotlin.jvm.internal.l.a((State) ZeusTransformUtils.preCheckCast(((PlayerStateMachine.e.Valid) ZeusTransformUtils.preCheckCast(eVar, PlayerStateMachine.e.Valid.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(), State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.b))) {
                String name = ((State) ZeusTransformUtils.preCheckCast(((PlayerStateMachine.e.Valid) ZeusTransformUtils.preCheckCast(eVar, PlayerStateMachine.e.Valid.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(), State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName();
                LivePlayerStateMachine.this.a(this.b, (State) ZeusTransformUtils.preCheckCast(((PlayerStateMachine.e.Valid) ZeusTransformUtils.preCheckCast(eVar, PlayerStateMachine.e.Valid.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(), State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                LivePlayerStateMachine.a(LivePlayerStateMachine.this, "receive <" + this.c + "> event, transition to <" + name + "> from <" + this.d + '>', null, false, 6, null);
                PlayerMachineStatusChangeListener a = LivePlayerStateMachine.this.getA();
                if (a != null) {
                    a.a((State) ZeusTransformUtils.preCheckCast(((PlayerStateMachine.e.Valid) ZeusTransformUtils.preCheckCast(eVar, PlayerStateMachine.e.Valid.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(), State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
    }

    public LivePlayerStateMachine(LivePlayerContext livePlayerContext) {
        kotlin.jvm.internal.l.e(livePlayerContext, "context");
        this.k = livePlayerContext;
        BindRenderViewStateHandler bindRenderViewStateHandler = new BindRenderViewStateHandler(livePlayerContext, this);
        this.b = bindRenderViewStateHandler;
        this.c = new PreparingStateHandler(livePlayerContext, this, bindRenderViewStateHandler);
        this.d = new PlayingStateHandler(livePlayerContext, this);
        this.e = new BackgroundStateHandler(livePlayerContext, this);
        this.f = new PausedStateHandler(livePlayerContext);
        this.g = new StoppedStateHandler(livePlayerContext);
        this.h = new ReleasedStateHandler(livePlayerContext);
        this.i = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.j = PlayerStateMachine.a.a((Function1) ZeusTransformUtils.preCheckCast(new f(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: a, reason: from getter */
    public final PlayerMachineStatusChangeListener getA() {
        return this.a;
    }

    public final State b() {
        return (State) ZeusTransformUtils.preCheckCast(this.j.a(), State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/livesdk/player/LivePlayerStateMachine$applicationBackgroundObserver$2$1", "invoke", "()Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine$applicationBackgroundObserver$2$1;"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.r$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends kotlin.jvm.internal.m implements Function0<LivePlayerStateMachine$applicationBackgroundObserver$2$1> {
        a() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.livesdk.player.LivePlayerStateMachine$applicationBackgroundObserver$2$1] */
        /* renamed from: a */
        public final LivePlayerStateMachine$applicationBackgroundObserver$2$1 invoke() {
            return new LifecycleObserver() { // from class: com.bytedance.android.livesdk.player.LivePlayerStateMachine$applicationBackgroundObserver$2$1
                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onBackground() {
                    if (ZeusTransformUtils.instanceOf(LivePlayerStateMachine.this.b(), State.Background.class)) {
                        LivePlayerStateMachine.this.e.a();
                    }
                }
            };
        }
    }

    public final boolean a(Event event) {
        kotlin.jvm.internal.l.e(event, Api.KEY_V1);
        String name = ((State) ZeusTransformUtils.preCheckCast(this.j.a(), State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName();
        String name2 = event.getName();
        return ZeusTransformUtils.instanceOf(this.j.a((PlayerStateMachine<State, Event, SideEffect>) event, (Function1<? super PlayerStateMachine.e<? extends State, ? extends PlayerStateMachine<State, Event, SideEffect>, ? extends SideEffect>, kotlin.ab>) ZeusTransformUtils.preCheckCast(new k((State) ZeusTransformUtils.preCheckCast(this.j.a(), State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), name2, name), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), PlayerStateMachine.e.Valid.class);
    }

    public static /* synthetic */ void a(LivePlayerStateMachine livePlayerStateMachine, PlayerMachineStatusChangeListener playerMachineStatusChangeListener, int i2, Object obj) {
        PlayerMachineStatusChangeListener playerMachineStatusChangeListener2 = (PlayerMachineStatusChangeListener) ZeusTransformUtils.wrapperContextForParams(playerMachineStatusChangeListener, PlayerMachineStatusChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i2 & 1) != 0) {
            playerMachineStatusChangeListener2 = (PlayerMachineStatusChangeListener) ZeusTransformUtils.preCheckCast((Object) null, PlayerMachineStatusChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        livePlayerStateMachine.a(playerMachineStatusChangeListener2);
    }

    public final void a(PlayerMachineStatusChangeListener playerMachineStatusChangeListener) {
        this.a = (PlayerMachineStatusChangeListener) ZeusTransformUtils.wrapperContextForParams(playerMachineStatusChangeListener, PlayerMachineStatusChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(State state, State state2) {
        if (ZeusTransformUtils.instanceOf(state2, State.Background.class)) {
            LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
            kotlin.jvm.internal.l.c(lifecycleOwner, "ProcessLifecycleOwner.get()");
            lifecycleOwner.getLifecycle().addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(c(), LifecycleObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (!ZeusTransformUtils.instanceOf(state, State.Background.class) || ZeusTransformUtils.instanceOf(state2, State.Background.class)) {
            return;
        }
        LifecycleOwner lifecycleOwner2 = ProcessLifecycleOwner.get();
        kotlin.jvm.internal.l.c(lifecycleOwner2, "ProcessLifecycleOwner.get()");
        lifecycleOwner2.getLifecycle().removeObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(c(), LifecycleObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void a(PlayerStateMachine.c<State, Event, SideEffect> cVar) {
        cVar.a(PlayerStateMachine.d.a_.a(State.Preparing.class), (Function1) ZeusTransformUtils.preCheckCast(new i(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void b(PlayerStateMachine.c<State, Event, SideEffect> cVar) {
        cVar.a(PlayerStateMachine.d.a_.a(State.Playing.class), (Function1) ZeusTransformUtils.preCheckCast(new h(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void c(PlayerStateMachine.c<State, Event, SideEffect> cVar) {
        cVar.a(PlayerStateMachine.d.a_.a(State.Paused.class), (Function1) ZeusTransformUtils.preCheckCast(new g(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void d(PlayerStateMachine.c<State, Event, SideEffect> cVar) {
        cVar.a(PlayerStateMachine.d.a_.a(State.Background.class), (Function1) ZeusTransformUtils.preCheckCast(new e(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void e(PlayerStateMachine.c<State, Event, SideEffect> cVar) {
        cVar.a(PlayerStateMachine.d.a_.a(State.Stopped.class), (Function1) ZeusTransformUtils.preCheckCast(new j(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final <S extends State> void a(PlayerStateMachine.c<State, Event, SideEffect>.a<S> aVar) {
        aVar.a(PlayerStateMachine.d.a_.a(Event.Prepare.Reset.class), (Function2<? super S, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new b(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final <S extends State> void b(PlayerStateMachine.c<State, Event, SideEffect>.a<S> aVar) {
        aVar.a(PlayerStateMachine.d.a_.a(Event.Stop.class), (Function2<? super S, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new c(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        aVar.a(PlayerStateMachine.d.a_.a(Event.Release.class), (Function2<? super S, ? super E, ? extends PlayerStateMachine.Graph.a.TransitionTo<? extends STATE, ? extends SIDE_EFFECT>>) ZeusTransformUtils.preCheckCast(new d(aVar), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final SideEffect a(State.Preparing preparing) {
        return (SideEffect) ZeusTransformUtils.preCheckCast(new SideEffect.Preparing(preparing.getRenderViewBound(), preparing.getSurfaceReady(), preparing.getPlayerPrepared(), preparing.getFirstFrame(), false, false, null, 112, null), SideEffect.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void a(LivePlayerStateMachine livePlayerStateMachine, String str, HashMap hashMap, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        livePlayerStateMachine.a(str, (HashMap<String, Object>) hashMap, z);
    }

    private final void a(String str, HashMap<String, Object> hashMap, boolean z) {
        IPlayerLogger livePlayerOuterLogger;
        ILivePlayerClient d2 = this.k.getD();
        if (d2 == null || (livePlayerOuterLogger = d2.getLivePlayerOuterLogger()) == null) {
            return;
        }
        livePlayerOuterLogger.logLifeCycle(str, hashMap, z);
    }
}
