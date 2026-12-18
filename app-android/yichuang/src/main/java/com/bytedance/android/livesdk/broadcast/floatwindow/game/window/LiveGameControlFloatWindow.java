package com.bytedance.android.livesdk.broadcast.floatwindow.game.window;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.Command;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.PosInfo;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.MenuItemType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.LiveGameMsgView;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.PlayWindowType;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.z;
import kotlin.u;

/* compiled from: LiveGameControlFloatWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\rH\u0002J\b\u0010!\u001a\u00020\rH\u0002J\b\u0010\"\u001a\u00020\rH\u0016J\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u001bH\u0016J \u0010'\u001a\u00020\u001b2\n\u0010(\u001a\u00060)R\u00020\n2\n\u0010*\u001a\u00060)R\u00020\nH\u0016J \u0010+\u001a\u00020\u001b2\n\u0010*\u001a\u00060)R\u00020\n2\n\u0010,\u001a\u00060)R\u00020\nH\u0016J\b\u0010-\u001a\u00020\u001bH\u0016J\u0010\u0010.\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010/\u001a\u00020\u001bH\u0016J\b\u00100\u001a\u00020\u001bH\u0002J\b\u00101\u001a\u00020\u001bH\u0002J\u0010\u00102\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\rH\u0002J \u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u0017H\u0002J\b\u00107\u001a\u00020\u001bH\u0002J\b\u00108\u001a\u00020\u001bH\u0002J\u0010\u00109\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\rH\u0002J\u0010\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\rH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameControlFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/IFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IFloatStateListenerAdapter;", "appContext", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "adapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;", "stateMachine", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "(Landroid/content/Context;Landroid/app/Activity;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;)V", "canUpdateWH", "", "ctrlMenuSubscriber", "Lio/reactivex/disposables/Disposable;", "firstSnapTimerSubscriber", "gameControlView", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameControlView;", "gameControlWindow", "Lcom/bytedance/android/livesdk/floatwindow/LiveFloatWindow;", "isInit", "originX", "", "snap2FloatingAction", "Ljava/lang/Runnable;", "detach", "", "dismiss", "getFloatWindow", "getWidth", "hide", "isDynamicExtPanelShowingNow", "isMsgPanelEnable", "isShowing", "onCommandExecute", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "onDestroyed", "onEnterState", "oldState", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "currentState", "onExitState", "newState", "onRegister", "reAttach", "show", "snapToLeftScreen", "startFirstSnapTimer", "toggleMenu", "translateCtrlWindow", "ctrlWindow", "startX", "endX", "turnWindowOpaque", "turnWindowTransparent", "updateCtrlMenuTimer", "updateCtrlWindowWH", "showMenu", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGameControlFloatWindow extends IFloatStateListenerAdapter implements IFloatWindow {
    private final com.bytedance.android.livesdk.floatwindow.f a;
    private final com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f b;
    private boolean c;
    private boolean d;
    private Disposable e;
    private Disposable f;
    private Runnable g;
    private final int h;
    private final IPublicScreenFloatWindow.a i;
    private final FloatWindowStateMachine j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameControlFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.aD;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GAME_FLOAT_FIRST_SHOW");
            cVar.setValue(false);
            LiveGameControlFloatWindow.this.j.a(Command.CMD_SNAPPED_TIMER_ENDED);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameControlFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameControlFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Long> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LiveGameControlFloatWindow.this.j.a(Command.CMD_CTRL_MENU_COLLAPSE);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public boolean j() {
        return IFloatWindow.a.a(this);
    }

    public LiveGameControlFloatWindow(Context context, Activity activity, IPublicScreenFloatWindow.a aVar, FloatWindowStateMachine floatWindowStateMachine) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IPublicScreenFloatWindow.a aVar2 = (IPublicScreenFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "appContext");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(aVar2, "adapter");
        kotlin.jvm.internal.l.d(floatWindowStateMachine, "stateMachine");
        this.i = aVar2;
        this.j = floatWindowStateMachine;
        com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f fVar = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f(context2, aVar2);
        this.b = fVar;
        fVar.setControlViewMenuListener((glide.a) ZeusTransformUtils.preCheckCast(new glide.a(this, context2) { // from class: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.1
            final /* synthetic */ LiveGameControlFloatWindow a;
            final /* synthetic */ Context b;

            /* compiled from: LiveGameControlFloatWindow.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "success", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$1$a */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            static final class a extends kotlin.jvm.internal.m implements Function1<Boolean, ab> {
                a() {
                    super(1);
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                    return ab.a;
                }

                public final void a(boolean z) {
                    if (z) {
                        au.b("已为你抖音直播间挂载游戏小手柄");
                        return;
                    }
                    Object b = AnonymousClass1.this.a.i.b().b("data_live_anchor_game_promote_baned", false);
                    kotlin.jvm.internal.l.b(b, "adapter.getDataCenter().…                        )");
                    if (((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        au.b("游戏推广权限被封禁，可前往抖音查看详情");
                    } else {
                        au.b("挂载失败，请重新挂载");
                    }
                    AnonymousClass1.this.a.b.setGamePromoteBtnActive(false);
                }
            }

            /* compiled from: LiveGameControlFloatWindow.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "success", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$1$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            static final class b extends kotlin.jvm.internal.m implements Function1<Boolean, ab> {
                b() {
                    super(1);
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                    return ab.a;
                }

                public final void a(boolean z) {
                    if (z) {
                        au.b("已取消挂载");
                    } else {
                        au.b("取消失败，请重试");
                        AnonymousClass1.this.a.b.setGamePromoteBtnActive(true);
                    }
                }
            }

            /* compiled from: LiveGameControlFloatWindow.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$1$c */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            static final class c extends kotlin.jvm.internal.m implements Function1<Boolean, ab> {
                final /* synthetic */ PlayWindowType b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(PlayWindowType playWindowType) {
                    super(1);
                    this.b = playWindowType;
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                    return ab.a;
                }

                public final void a(boolean z) {
                    if (this.b == PlayWindowType.TEAM_PLAY) {
                        AnonymousClass1.this.a.b.setTeamPlayBtnActive(z);
                    }
                }
            }

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                this.a = this;
                this.b = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.a
            public boolean a(MenuItemType menuItemType, boolean z) {
                PlayWindowType playWindowType;
                Command command;
                kotlin.jvm.internal.l.d(menuItemType, "menuType");
                LiveGameControlFloatWindow liveGameControlFloatWindow = this.a;
                liveGameControlFloatWindow.c(liveGameControlFloatWindow.h());
                if (kotlin.jvm.internal.l.a(menuItemType, MenuItemType.e.a)) {
                    if (!z) {
                        au.b("已打开消息展示");
                        command = Command.CMD_CLICK_MSG_BTN_CHECKED;
                    } else {
                        au.b("已关闭消息展示");
                        command = Command.CMD_CLICK_MSG_BTN_UNCHECKED;
                    }
                    this.a.j.a(command);
                } else if (kotlin.jvm.internal.l.a(menuItemType, MenuItemType.f.a)) {
                    if (!z) {
                        this.a.i.a((Function1<? super Boolean, ab>) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"));
                    } else {
                        this.a.i.b((Function1) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite"));
                    }
                } else {
                    if (kotlin.jvm.internal.l.a(menuItemType, MenuItemType.c.a)) {
                        FloatWindowEvents.a.e();
                        this.a.i.f();
                        return false;
                    }
                    if (ZeusTransformUtils.instanceOf(menuItemType, MenuItemType.b.class)) {
                        FloatWindowEvents.a.b((MenuItemType.b) ZeusTransformUtils.preCheckCast(menuItemType, MenuItemType.b.class, "com.byted.broadcast.lite"), z);
                        Activity activity3 = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.i.c(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
                        if (activity3 != null) {
                            if (!(activity3.isDestroyed() || activity3.isFinishing())) {
                                this.a.c(false);
                                if (kotlin.jvm.internal.l.a(menuItemType, MenuItemType.b.C0048b.a)) {
                                    playWindowType = PlayWindowType.TEAM_PLAY;
                                } else {
                                    playWindowType = PlayWindowType.INTERACTION_PLAY;
                                }
                                PlayWindowType playWindowType2 = playWindowType;
                                this.a.j.a("play_view", (IFloatWindow) ZeusTransformUtils.preCheckCast(new LiveGamePlayFloatWindow(this.b, activity3, this.a.i, this.a.j, playWindowType2, (Function1) ZeusTransformUtils.preCheckCast(new c(playWindowType2), Function1.class, "com.byted.broadcast.lite")), IFloatWindow.class, "com.byted.broadcast.lite"));
                                this.a.j.a(Command.CMD_CLICK_GAME_PLAY_BTN);
                                ((MenuItemType.b) ZeusTransformUtils.preCheckCast(menuItemType, MenuItemType.b.class, "com.byted.broadcast.lite")).g();
                                return false;
                            }
                        }
                    } else {
                        if (kotlin.jvm.internal.l.a(menuItemType, MenuItemType.a.a)) {
                            this.a.i.e();
                            return false;
                        }
                        if (kotlin.jvm.internal.l.a(menuItemType, MenuItemType.d.a)) {
                            FloatWindowEvents.a.d();
                            this.a.i.g();
                            return false;
                        }
                    }
                }
                return true;
            }

            @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.a
            public void b(MenuItemType menuItemType, boolean z) {
                kotlin.jvm.internal.l.d(menuItemType, "menuType");
                this.a.d = true;
            }

            @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.a
            public void a() {
                this.a.d = true;
            }
        }, glide.a_.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.floatwindow.g.a(context2).a((View) ZeusTransformUtils.preCheckCast(fVar, View.class, "com.byted.broadcast.lite")).a("control_view").c(2).a(an.a(com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.a)).b(an.a(com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.b)).a(0, 0).a(300, (TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.floatwindow.d) ZeusTransformUtils.preCheckCast(new DummyViewStateListener() { // from class: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.2
            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
            public void a(int i, int i2) {
                PosInfo posInfo = new PosInfo(true, i, i2);
                Command command = Command.CMD_DRAG_ONGOING;
                command.a(posInfo);
                LiveGameControlFloatWindow.this.j.a(command);
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
            public void a() {
                LiveGameControlFloatWindow.this.j.a(Command.CMD_DRAG_MOVE_START);
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
            public void b() {
                LiveGameControlFloatWindow.this.j.a(Command.CMD_DRAG_MOVE_END);
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
            public void c() {
                IFloatWindow iFloatWindow = LiveGameControlFloatWindow.this.j.e().get("msg_view");
                if (!ZeusTransformUtils.instanceOf(iFloatWindow, LiveGameMsgFloatWindow.class)) {
                    iFloatWindow = null;
                }
                LiveGameMsgFloatWindow liveGameMsgFloatWindow = (LiveGameMsgFloatWindow) ZeusTransformUtils.preCheckCast(iFloatWindow, LiveGameMsgFloatWindow.class, "com.byted.broadcast.lite");
                LiveGameMsgView o = liveGameMsgFloatWindow != null ? liveGameMsgFloatWindow.o() : null;
                FloatWindowEvents.a.b(o != null ? o.getK() : 2);
                LiveGameControlFloatWindow.this.j.a(Command.CMD_CLICK_FLOAT_BALL);
            }
        }, com.bytedance.android.livesdk.floatwindow.d.class, "com.byted.broadcast.lite")).a(activity2);
        this.a = (com.bytedance.android.livesdk.floatwindow.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.floatwindow.g.b("control_view"), com.bytedance.android.livesdk.floatwindow.f.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    /* renamed from: b, reason: from getter */
    public com.bytedance.android.livesdk.floatwindow.f getA() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void A_() {
        this.j.a((IStateListener) ZeusTransformUtils.preCheckCast(this, IStateListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void B_() {
        com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
        if (fVar != null) {
            fVar.a();
        }
        if (this.d) {
            b(true);
            this.d = false;
            this.j.a((com.bytedance.android.livesdk.floatwindow.f) null, true);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void f() {
        com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
        if (fVar != null) {
            fVar.b();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void g() {
        com.bytedance.android.livesdk.floatwindow.e h;
        com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
        if (fVar == null || (h = fVar.h()) == null) {
            return;
        }
        h.i();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void a(Activity activity) {
        com.bytedance.android.livesdk.floatwindow.e h;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
        if (fVar == null || (h = fVar.h()) == null) {
            return;
        }
        h.a(activity2);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public boolean h() {
        return this.b.e();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void i() {
        this.b.f();
        com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
        if (fVar != null) {
            fVar.c();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public int k() {
        return this.b.getIconWidth();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void e() {
        com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
        if (fVar != null) {
            fVar.c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(Command command) {
        String c2;
        com.bytedance.android.livesdk.floatwindow.e h;
        kotlin.jvm.internal.l.d(command, "cmd");
        int i = com.bytedance.android.livesdk.broadcast.floatwindow.game.window.e.a[command.ordinal()];
        if (i == 1) {
            FloatWindowStateMachine.b u = command.getU();
            c2 = u != null ? u.getC() : null;
            if (c2 != null && c2.hashCode() == -1611014101 && c2.equals("floatingState") && !l()) {
                a(!h());
                c(h());
                return;
            }
            return;
        }
        if (i == 2) {
            FloatWindowStateMachine.b u2 = command.getU();
            c2 = u2 != null ? u2.getC() : null;
            if (c2 != null && c2.hashCode() == -1611014101 && c2.equals("floatingState") && h()) {
                a(false);
                return;
            }
            return;
        }
        if (i == 3) {
            if (h()) {
                a(false);
            }
        } else {
            if (i != 4) {
                return;
            }
            com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
            if (fVar != null && (h = fVar.h()) != null) {
                h.d(this.j.getD());
            }
            FloatWindowStateMachine.b u3 = command.getU();
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(u3 != null ? u3.getC() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("snappedState", CharSequence.class, "com.byted.broadcast.lite"))) {
                var r0 = this.j.e().get("tray_view");
                ITrayWindow iTrayWindow = (ITrayWindow) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf((Object) r0, ITrayWindow.class) ? r0 : null, ITrayWindow.class, "com.byted.broadcast.lite");
                if (iTrayWindow != null) {
                    iTrayWindow.b(command);
                }
                q();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        com.bytedance.android.livesdk.floatwindow.f fVar;
        com.bytedance.android.livesdk.floatwindow.e h;
        com.bytedance.android.livesdk.floatwindow.e h2;
        com.bytedance.android.livesdk.floatwindow.e h3;
        com.bytedance.android.livesdk.floatwindow.e h4;
        kotlin.jvm.internal.l.d(bVar, "oldState");
        kotlin.jvm.internal.l.d(bVar2, "currentState");
        super.a(bVar, bVar2);
        String c2 = bVar2.getC();
        Integer num = null;
        switch (c2.hashCode()) {
            case -1611014101:
                if (c2.equals("floatingState")) {
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getC(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("hiddenState", CharSequence.class, "com.byted.broadcast.lite"))) {
                        B_();
                        boolean m = m();
                        if (l() || m) {
                            a(false);
                        }
                        this.b.setMsgBtnActive(m);
                    } else if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getC(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("snappedState", CharSequence.class, "com.byted.broadcast.lite"))) {
                        com.bytedance.android.livesdk.floatwindow.f fVar2 = this.a;
                        if (fVar2 != null) {
                            a(fVar2, fVar2.f(), (int) (this.j.getE() * 1.5d));
                            if (!l() && !m()) {
                                a(true);
                            }
                        }
                    } else if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(bVar.getC(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("draggingState", CharSequence.class, "com.byted.broadcast.lite")) && bVar2.getB() == Command.CMD_CLICK_FLOAT_BALL && SystemClock.uptimeMillis() - this.j.getO() < 200) {
                        com.bytedance.android.livesdk.floatwindow.f fVar3 = this.a;
                        if (fVar3 != null) {
                            a(fVar3, fVar3.f(), (int) (this.j.getE() * 1.5d));
                            if (!l() && !m()) {
                                a(true);
                            }
                        }
                        bVar2.a((Command) ZeusTransformUtils.preCheckCast((Object) null, Command.class, "com.byted.broadcast.lite"));
                    } else if (this.j.r()) {
                        this.j.a(Command.CMD_TRANSITION_TO_SNAPPED);
                        return;
                    }
                    n();
                    if (!l()) {
                        c(true);
                    }
                    Runnable runnable = this.g;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.g = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
                    return;
                }
                return;
            case -1325719369:
                if (!c2.equals("destroyState") || (fVar = this.a) == null) {
                    return;
                }
                fVar.c();
                return;
            case -854904569:
                if (c2.equals("hiddenState")) {
                    f();
                    com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.aB;
                    kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_CTRL_WINDOW_X");
                    com.bytedance.android.livesdk.floatwindow.f fVar4 = this.a;
                    cVar.setValue((fVar4 == null || (h2 = fVar4.h()) == null) ? null : Integer.valueOf(h2.f()));
                    com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.aC;
                    kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_CTRL_WINDOW_Y");
                    com.bytedance.android.livesdk.floatwindow.f fVar5 = this.a;
                    if (fVar5 != null && (h = fVar5.h()) != null) {
                        num = Integer.valueOf(h.g());
                    }
                    cVar2.setValue(num);
                    return;
                }
                return;
            case -576980340:
                if (c2.equals("snappedState")) {
                    this.g = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
                    q();
                    return;
                }
                return;
            case -268756639:
                if (!c2.equals("initState") || this.c) {
                    return;
                }
                this.b.post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
                com.bytedance.android.livesdk.ao.c<Integer> cVar3 = com.bytedance.android.livesdk.ao.b.aB;
                kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LIVE_CTRL_WINDOW_X");
                Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Integer.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.ao.c<Integer> cVar4 = com.bytedance.android.livesdk.ao.b.aC;
                kotlin.jvm.internal.l.b(cVar4, "LivePluginProperties.LIVE_CTRL_WINDOW_Y");
                Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(cVar4.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (kotlin.jvm.internal.l.a(num2.intValue(), -1) > 0 && kotlin.jvm.internal.l.a(num3.intValue(), -1) > 0) {
                    com.bytedance.android.livesdk.floatwindow.f fVar6 = this.a;
                    if (fVar6 != null && (h4 = fVar6.h()) != null) {
                        kotlin.jvm.internal.l.b(num2, "lastX");
                        int intValue = num2.intValue();
                        kotlin.jvm.internal.l.b(num3, "lastY");
                        h4.a(8388659, intValue, num3.intValue());
                    }
                } else {
                    com.bytedance.android.livesdk.floatwindow.f fVar7 = this.a;
                    if (fVar7 != null && (h3 = fVar7.h()) != null) {
                        h3.a(8388659, this.j.getC(), this.j.getD());
                    }
                }
                this.c = true;
                return;
            default:
                return;
        }
    }

    /* compiled from: LiveGameControlFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.bytedance.android.livesdk.floatwindow.e h;
            com.bytedance.android.livesdk.floatwindow.e h2;
            if (LiveGameControlFloatWindow.this.b.getWidth() > 0 && LiveGameControlFloatWindow.this.b.getHeight() > 0) {
                com.bytedance.android.livesdk.floatwindow.f fVar = LiveGameControlFloatWindow.this.a;
                if (fVar == null || (h2 = fVar.h()) == null) {
                    return;
                }
                h2.b(LiveGameControlFloatWindow.this.b.getWidth(), LiveGameControlFloatWindow.this.b.getHeight());
                return;
            }
            z zVar = z.a;
            String format = String.format("ctrlView size is wrong, width=%d, height=%d", Arrays.copyOf(new Object[]{Integer.valueOf(LiveGameControlFloatWindow.this.b.getWidth()), Integer.valueOf(LiveGameControlFloatWindow.this.b.getHeight())}, 2));
            kotlin.jvm.internal.l.c(format, "java.lang.String.format(format, *args)");
            com.bytedance.android.live.core.b_.a.e("GameUiStateMachine", format);
            LiveGameControlFloatWindow.this.b.measure(0, 0);
            com.bytedance.android.livesdk.floatwindow.f fVar2 = LiveGameControlFloatWindow.this.a;
            if (fVar2 != null && (h = fVar2.h()) != null) {
                h.b(LiveGameControlFloatWindow.this.b.getMeasuredWidth(), LiveGameControlFloatWindow.this.b.getMeasuredHeight());
            }
            z zVar2 = z.a;
            String format2 = String.format("ctrlView size after measured, measuredWidth=%d, measuredHeight=%d", Arrays.copyOf(new Object[]{Integer.valueOf(LiveGameControlFloatWindow.this.b.getMeasuredWidth()), Integer.valueOf(LiveGameControlFloatWindow.this.b.getMeasuredHeight())}, 2));
            kotlin.jvm.internal.l.c(format2, "java.lang.String.format(format, *args)");
            com.bytedance.android.live.core.b_.a.e("GameUiStateMachine", format2);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void b(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        kotlin.jvm.internal.l.d(bVar, "currentState");
        kotlin.jvm.internal.l.d(bVar2, "newState");
        super.b(bVar, bVar2);
        String c2 = bVar.getC();
        int hashCode = c2.hashCode();
        if (hashCode != -1611014101) {
            if (hashCode == -576980340 && c2.equals("snappedState")) {
                p();
                this.b.b();
                if (l()) {
                    return;
                }
                this.g = (Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite");
                return;
            }
            return;
        }
        if (c2.equals("floatingState")) {
            Disposable disposable = this.f;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
    }

    /* compiled from: LiveGameControlFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveGameControlFloatWindow.this.a(!r0.m());
        }
    }

    private final boolean l() {
        return this.j.e().containsKey("play_view");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m() {
        IFloatWindow iFloatWindow = (IFloatWindow) ZeusTransformUtils.preCheckCast(this.j.e().get("msg_view"), IFloatWindow.class, "com.byted.broadcast.lite");
        if (iFloatWindow != null) {
            return iFloatWindow.j();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (this.b.e() == z) {
            return;
        }
        if (z) {
            this.b.d();
            b(true);
        } else {
            this.b.a();
            b(false);
        }
    }

    private final void b(boolean z) {
        com.bytedance.android.livesdk.floatwindow.e h;
        com.bytedance.android.livesdk.floatwindow.e h2;
        if (z) {
            com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
            if (fVar == null || (h2 = fVar.h()) == null) {
                return;
            }
            h2.c(ay.b(com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.a), ay.b(com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.b));
            return;
        }
        int iconWidth = this.b.getIconWidth();
        com.bytedance.android.livesdk.floatwindow.f fVar2 = this.a;
        if (fVar2 == null || (h = fVar2.h()) == null) {
            return;
        }
        h.c(ay.b(8) + iconWidth, iconWidth + ay.b(8));
    }

    private final void a(com.bytedance.android.livesdk.floatwindow.f fVar, int i, int i2) {
        ValueAnimator ofInt = ObjectAnimator.ofInt(i, i2);
        kotlin.jvm.internal.l.b(ofInt, "mAnimator");
        ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofInt.setDuration(200L).start();
        ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new e(fVar), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ofInt.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new f(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameControlFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "valueAnimator", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ com.bytedance.android.livesdk.floatwindow.f b;

        e(com.bytedance.android.livesdk.floatwindow.f fVar) {
            this.b = fVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.d(valueAnimator, "valueAnimator");
            com.bytedance.android.livesdk.floatwindow.e h = this.b.h();
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                h.c(((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue());
                LiveGameControlFloatWindow.this.j.q();
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* compiled from: LiveGameControlFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameControlFloatWindow$translateCtrlWindow$2", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animator", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            kotlin.jvm.internal.l.d(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            kotlin.jvm.internal.l.d(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.jvm.internal.l.d(animator, "animator");
        }

        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.jvm.internal.l.d(animator, "animator");
            LiveGameControlFloatWindow.this.j.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean z) {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        if (z) {
            this.e = Observable.timer(10000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b());
        }
    }

    private final void n() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.aD;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GAME_FLOAT_FIRST_SHOW");
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(bool, "isFirstShow");
        if (bool.booleanValue()) {
            this.f = Observable.timer(60000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void o() {
        this.b.setAlpha(0.5f);
    }

    private final void p() {
        this.b.setAlpha(1.0f);
    }

    private final void q() {
        com.bytedance.android.livesdk.floatwindow.f fVar = this.a;
        if (fVar == null || fVar.d()) {
            o();
            com.bytedance.android.livesdk.floatwindow.f fVar2 = this.a;
            if (fVar2 != null) {
                IFloatWindow iFloatWindow = this.j.e().get("tray_view");
                if (!ZeusTransformUtils.instanceOf(iFloatWindow, ITrayWindow.class)) {
                    iFloatWindow = null;
                }
                ITrayWindow iTrayWindow = (ITrayWindow) ZeusTransformUtils.preCheckCast(iFloatWindow, ITrayWindow.class, "com.byted.broadcast.lite");
                a(fVar2, fVar2.f(), this.h + (iTrayWindow != null ? iTrayWindow.a() : 0));
                this.b.c();
            }
        }
    }
}
