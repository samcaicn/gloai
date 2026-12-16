package com.bytedance.android.livesdk.broadcast.floatwindow.game;

import com.bytedance.android.livesdk.broadcast.floatwindow.game.FloatWindowStateMachine;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: FloatWindowConstants.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\b\u0018\u00010\u0004R\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/Command;", "", "(Ljava/lang/String;I)V", "currentState", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine;", "getCurrentState", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;", "setCurrentState", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/FloatWindowStateMachine$State;)V", "param", "", "getParam", "()Ljava/lang/Object;", "setParam", "(Ljava/lang/Object;)V", "CMD_SNAPPED_TIMER_ENDED", "CMD_HIDE_MSG_WINDOW", "CMD_ORIENTATION_CHANGED", "CMD_NEW_COMMON_MSG", "CMD_CLICK_FLOAT_BALL", "CMD_CLICK_MSG_BTN_CHECKED", "CMD_CLICK_MSG_BTN_UNCHECKED", "CMD_CLICK_GAME_PLAY_BTN", "CMD_PLAY_WINDOW_DISMISS", "CMD_CTRL_MENU_COLLAPSE", "CMD_DRAG_MOVE_START", "CMD_DRAG_ONGOING", "CMD_DRAG_MOVE_END", "CMD_TRANSITION_TO_INIT", "CMD_TRANSITION_TO_HIDDEN", "CMD_TRANSITION_TO_DESTROY", "CMD_TRANSITION_TO_FLOATING", "CMD_TRANSITION_TO_SNAPPED", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum Command {
    CMD_SNAPPED_TIMER_ENDED,
    CMD_HIDE_MSG_WINDOW,
    CMD_ORIENTATION_CHANGED,
    CMD_NEW_COMMON_MSG,
    CMD_CLICK_FLOAT_BALL,
    CMD_CLICK_MSG_BTN_CHECKED,
    CMD_CLICK_MSG_BTN_UNCHECKED,
    CMD_CLICK_GAME_PLAY_BTN,
    CMD_PLAY_WINDOW_DISMISS,
    CMD_CTRL_MENU_COLLAPSE,
    CMD_DRAG_MOVE_START,
    CMD_DRAG_ONGOING,
    CMD_DRAG_MOVE_END,
    CMD_TRANSITION_TO_INIT,
    CMD_TRANSITION_TO_HIDDEN,
    CMD_TRANSITION_TO_DESTROY,
    CMD_TRANSITION_TO_FLOATING,
    CMD_TRANSITION_TO_SNAPPED;

    private Object t;
    private FloatWindowStateMachine.b u;

    public static Command valueOf(String str) {
        return (Command) ZeusTransformUtils.preCheckCast(Enum.valueOf(Command.class, str), Command.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final Object getT() {
        return this.t;
    }

    public final void a(Object obj) {
        this.t = obj;
    }

    public final void a(FloatWindowStateMachine.b bVar) {
        this.u = bVar;
    }

    /* renamed from: b, reason: from getter */
    public final FloatWindowStateMachine.b getU() {
        return this.u;
    }
}
