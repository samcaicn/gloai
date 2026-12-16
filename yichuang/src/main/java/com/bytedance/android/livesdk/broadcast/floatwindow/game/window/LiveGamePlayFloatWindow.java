package com.bytedance.android.livesdk.broadcast.floatwindow.game.window;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.Command;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.GamePlayWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.GamePlayWindowSceneHost;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.PlayWindowType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: LiveGamePlayFloatWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\u0010\u0010J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010\u001f\u001a\u00020\u000f2\n\u0010 \u001a\u00060!R\u00020\t2\n\u0010\"\u001a\u00060!R\u00020\tH\u0016J\b\u0010#\u001a\u00020\u000fH\u0002J\b\u0010$\u001a\u00020\u000fH\u0016R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGamePlayFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameBaseSideFloatWindow;", "appContext", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "adapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;", "stateMachine", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "windowType", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/PlayWindowType;", "openGamePlay", "Lkotlin/Function1;", "", "", "(Landroid/content/Context;Landroid/app/Activity;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/PlayWindowType;Lkotlin/jvm/functions/Function1;)V", "gamePlaySceneHost", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/GamePlayWindowSceneHost;", "tag", "", "getTag", "()Ljava/lang/String;", "dismiss", "hide", "initFloatView", "Landroid/view/View;", "context", "onCommandExecute", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "onEnterState", "oldState", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "currentState", "removeSelf", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGamePlayFloatWindow extends LiveGameBaseSideFloatWindow {
    private final GamePlayWindowSceneHost a;
    private final PlayWindowType b;
    private final Function1<Boolean, ab> c;

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow
    public String m() {
        return "play_view";
    }

    /* compiled from: LiveGamePlayFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/app/Activity;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<Activity> {
        final /* synthetic */ IPublicScreenFloatWindow.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(IPublicScreenFloatWindow.a aVar) {
            super(0);
            this.a = (IPublicScreenFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke() {
            return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        }

        public final Activity a() {
            return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.c(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveGamePlayFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<ab> {
        c() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LiveGamePlayFloatWindow.this.o();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveGamePlayFloatWindow(Context context, Activity activity, IPublicScreenFloatWindow.a aVar, FloatWindowStateMachine floatWindowStateMachine, PlayWindowType playWindowType, Function1<? super Boolean, ab> function1) {
        super(floatWindowStateMachine);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IPublicScreenFloatWindow.a aVar2 = (IPublicScreenFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite");
        Function1<Boolean, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "appContext");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(aVar2, "adapter");
        kotlin.jvm.internal.l.d(floatWindowStateMachine, "stateMachine");
        kotlin.jvm.internal.l.d(playWindowType, "windowType");
        kotlin.jvm.internal.l.d(function12, "openGamePlay");
        this.b = playWindowType;
        this.c = function12;
        this.a = new GamePlayWindowSceneHost(context2);
        a(context2, activity2, aVar2);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow
    public View a(Context context, IPublicScreenFloatWindow.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IPublicScreenFloatWindow.a aVar2 = (IPublicScreenFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(aVar2, "adapter");
        GamePlayWindow gamePlayWindow = new GamePlayWindow(context2, this.b, (Function0) ZeusTransformUtils.preCheckCast(new b(aVar2), Function0.class, "com.byted.broadcast.lite"), this.c, (Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
        this.a.addOnLayoutChangeListener((View.OnLayoutChangeListener) ZeusTransformUtils.preCheckCast(new a(), View.OnLayoutChangeListener.class, "com.byted.broadcast.lite"));
        GamePlayWindowSceneHost gamePlayWindowSceneHost = this.a;
        gamePlayWindowSceneHost.b((IScene) ZeusTransformUtils.preCheckCast(gamePlayWindow, IScene.class, "com.byted.broadcast.lite"));
        return (View) ZeusTransformUtils.preCheckCast(gamePlayWindowSceneHost, View.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveGamePlayFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\n¢\u0006\u0002\b\u000e"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "kotlin.jvm.PlatformType", "left", "", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "onLayoutChange"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i4 == i8 && i3 == i7) {
                return;
            }
            LiveGamePlayFloatWindow.this.getC().a(LiveGamePlayFloatWindow.this.getB(), true);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void B_() {
        this.a.G_();
        super.B_();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void f() {
        super.f();
        this.a.H_();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.LiveGameBaseSideFloatWindow, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void i() {
        super.i();
        this.a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        getC().a("play_view");
        getC().a(Command.CMD_PLAY_WINDOW_DISMISS);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(Command command) {
        kotlin.jvm.internal.l.d(command, "cmd");
        int i = j.a[command.ordinal()];
        if (i == 1) {
            FloatWindowStateMachine.b u = command.getU();
            String c2 = u != null ? u.getC() : null;
            if (c2 != null && c2.hashCode() == -1611014101 && c2.equals("floatingState") && h()) {
                o();
                return;
            }
            return;
        }
        if (i == 2 && !h()) {
            B_();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        kotlin.jvm.internal.l.d(bVar, "oldState");
        kotlin.jvm.internal.l.d(bVar2, "currentState");
        super.a(bVar, bVar2);
        String c2 = bVar2.getC();
        int hashCode = c2.hashCode();
        if (hashCode == -1325719369) {
            if (c2.equals("destroyState")) {
                i();
            }
        } else if (hashCode == -854904569) {
            if (c2.equals("hiddenState")) {
                f();
            }
        } else if (hashCode == -576980340 && c2.equals("snappedState")) {
            o();
        }
    }
}
