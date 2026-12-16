package com.bytedance.android.livesdk.broadcast.floatwindow.game;

import com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IFloatStateListenerAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J \u0010\t\u001a\u00020\u00042\n\u0010\n\u001a\u00060\u000bR\u00020\f2\n\u0010\r\u001a\u00060\u000bR\u00020\fH\u0016J \u0010\u000e\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bR\u00020\f2\n\u0010\u000f\u001a\u00060\u000bR\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IFloatStateListenerAdapter;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IStateListener;", "()V", "onCommandExecute", "", "cmd", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "onDestroyed", "onDragging", "onEnterState", "oldState", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "currentState", "onExitState", "newState", "onFloating", "onHidden", "onInit", "onSnapped", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class IFloatStateListenerAdapter implements IStateListener {
    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void C_() {
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void D_() {
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(Command command) {
        l.d(command, "cmd");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void a(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        l.d(bVar, "oldState");
        l.d(bVar2, "currentState");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void b(FloatWindowStateMachine.b bVar, FloatWindowStateMachine.b bVar2) {
        l.d(bVar, "currentState");
        l.d(bVar2, "newState");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void c() {
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void d() {
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IStateListener
    public void e() {
    }
}
