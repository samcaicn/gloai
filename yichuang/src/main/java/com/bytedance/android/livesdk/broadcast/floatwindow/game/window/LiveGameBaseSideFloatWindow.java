package com.bytedance.android.livesdk.broadcast.floatwindow.game.window;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.Command;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.PosInfo;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.g;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveGameBaseSideFloatWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J \u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0004J\u0018\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H$J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020\u0014H\u0016J\b\u0010'\u001a\u00020\u0014H\u0016J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010)\u001a\u00020\u0014H\u0016R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0084.¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006*"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameBaseSideFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/IFloatWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IFloatStateListenerAdapter;", "stateMachine", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;)V", "<set-?>", "Landroid/view/View;", "floatView", "getFloatView", "()Landroid/view/View;", "floatWindow", "Lcom/bytedance/android/livesdk/floatwindow/LiveFloatWindow;", "getStateMachine", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "tag", "", "getTag", "()Ljava/lang/String;", "detach", "", "dismiss", "getFloatWindow", "getWidth", "", "hide", "init", "appContext", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "adapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;", "initFloatView", "context", "isShowing", "", "onDestroyed", "onInit", "onRegister", "reAttach", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class LiveGameBaseSideFloatWindow extends IFloatStateListenerAdapter implements IFloatWindow {
    private View a;
    private com.bytedance.android.livesdk.floatwindow.f b;
    private final FloatWindowStateMachine c;

    public abstract View a(Context context, IPublicScreenFloatWindow.a aVar);

    public abstract String m();

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public boolean j() {
        return IFloatWindow.a.a(this);
    }

    /* renamed from: n, reason: from getter */
    public final FloatWindowStateMachine getC() {
        return this.c;
    }

    public LiveGameBaseSideFloatWindow(FloatWindowStateMachine floatWindowStateMachine) {
        kotlin.jvm.internal.l.d(floatWindowStateMachine, "stateMachine");
        this.c = floatWindowStateMachine;
    }

    public final View l() {
        View view = this.a;
        if (view == null) {
            kotlin.jvm.internal.l.c("floatView");
        }
        return view;
    }

    public final void a(Context context, Activity activity, IPublicScreenFloatWindow.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IPublicScreenFloatWindow.a aVar2 = (IPublicScreenFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "appContext");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(aVar2, "adapter");
        this.a = a(context2, aVar2);
        g.a a2 = com.bytedance.android.livesdk.floatwindow.g.a(context2);
        View view = this.a;
        if (view == null) {
            kotlin.jvm.internal.l.c("floatView");
        }
        a2.a(view).a(m()).c(2).a(0, 0).a(300, (TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.floatwindow.d) ZeusTransformUtils.preCheckCast(new a(), com.bytedance.android.livesdk.floatwindow.d.class, "com.byted.broadcast.lite")).a(activity2);
        this.b = (com.bytedance.android.livesdk.floatwindow.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.floatwindow.g.b(m()), com.bytedance.android.livesdk.floatwindow.f.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveGameBaseSideFloatWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/window/LiveGameBaseSideFloatWindow$init$1", "Lcom/bytedance/android/livesdk/floatwindow/DummyViewStateListener;", "onMoveEnd", "", "onMoveStart", "onPosUpdate", "x", "", "y", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends DummyViewStateListener {
        a() {
        }

        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void a(int i, int i2) {
            PosInfo posInfo = new PosInfo(false, i, i2);
            Command command = Command.CMD_DRAG_ONGOING;
            command.a(posInfo);
            LiveGameBaseSideFloatWindow.this.getC().a(command);
        }

        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void a() {
            LiveGameBaseSideFloatWindow.this.getC().a(Command.CMD_DRAG_MOVE_START);
        }

        @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.d
        public void b() {
            LiveGameBaseSideFloatWindow.this.getC().a(Command.CMD_DRAG_MOVE_END);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    /* renamed from: b, reason: from getter */
    public com.bytedance.android.livesdk.floatwindow.f getB() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void A_() {
        this.c.a((IStateListener) ZeusTransformUtils.preCheckCast(this, IStateListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void B_() {
        com.bytedance.android.livesdk.floatwindow.f fVar = this.b;
        if (fVar != null) {
            fVar.a();
        }
        FloatWindowStateMachine floatWindowStateMachine = this.c;
        floatWindowStateMachine.a(this.b, floatWindowStateMachine.p(), this.c.getG());
        this.c.a(this.b, true);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void f() {
        com.bytedance.android.livesdk.floatwindow.f fVar = this.b;
        if (fVar != null) {
            fVar.b();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void g() {
        com.bytedance.android.livesdk.floatwindow.e h;
        com.bytedance.android.livesdk.floatwindow.f fVar = this.b;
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
        com.bytedance.android.livesdk.floatwindow.f fVar = this.b;
        if (fVar == null || (h = fVar.h()) == null) {
            return;
        }
        h.a(activity2);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public boolean h() {
        com.bytedance.android.livesdk.floatwindow.f fVar = this.b;
        if (fVar != null) {
            return fVar.d();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public void i() {
        com.bytedance.android.livesdk.floatwindow.f fVar = this.b;
        if (fVar != null) {
            fVar.c();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.IFloatWindow
    public int k() {
        View view = this.a;
        if (view == null) {
            kotlin.jvm.internal.l.c("floatView");
        }
        return view.getWidth();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void D_() {
        super.D_();
        FloatWindowStateMachine floatWindowStateMachine = this.c;
        floatWindowStateMachine.a(this.b, floatWindowStateMachine.p(), this.c.getG());
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IFloatStateListenerAdapter, com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void e() {
        i();
    }
}
