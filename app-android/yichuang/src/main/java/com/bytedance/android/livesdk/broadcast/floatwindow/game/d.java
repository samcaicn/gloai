package com.bytedance.android.livesdk.broadcast.floatwindow.game;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class d {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[Command.values().length];
        a = iArr;
        iArr[Command.CMD_NEW_COMMON_MSG.ordinal()] = 1;
        int[] iArr2 = new int[Command.values().length];
        b = iArr2;
        iArr2[Command.CMD_ORIENTATION_CHANGED.ordinal()] = 1;
        iArr2[Command.CMD_NEW_COMMON_MSG.ordinal()] = 2;
        iArr2[Command.CMD_DRAG_ONGOING.ordinal()] = 3;
        iArr2[Command.CMD_DRAG_MOVE_START.ordinal()] = 4;
        iArr2[Command.CMD_CLICK_MSG_BTN_CHECKED.ordinal()] = 5;
        iArr2[Command.CMD_CLICK_MSG_BTN_UNCHECKED.ordinal()] = 6;
        iArr2[Command.CMD_CLICK_GAME_PLAY_BTN.ordinal()] = 7;
        iArr2[Command.CMD_SNAPPED_TIMER_ENDED.ordinal()] = 8;
        iArr2[Command.CMD_CLICK_FLOAT_BALL.ordinal()] = 9;
        iArr2[Command.CMD_CTRL_MENU_COLLAPSE.ordinal()] = 10;
        iArr2[Command.CMD_PLAY_WINDOW_DISMISS.ordinal()] = 11;
        int[] iArr3 = new int[Command.values().length];
        c = iArr3;
        iArr3[Command.CMD_ORIENTATION_CHANGED.ordinal()] = 1;
        iArr3[Command.CMD_DRAG_MOVE_START.ordinal()] = 2;
        iArr3[Command.CMD_DRAG_ONGOING.ordinal()] = 3;
        iArr3[Command.CMD_NEW_COMMON_MSG.ordinal()] = 4;
        iArr3[Command.CMD_HIDE_MSG_WINDOW.ordinal()] = 5;
        iArr3[Command.CMD_CLICK_FLOAT_BALL.ordinal()] = 6;
        iArr3[Command.CMD_CLICK_GAME_PLAY_BTN.ordinal()] = 7;
        iArr3[Command.CMD_CTRL_MENU_COLLAPSE.ordinal()] = 8;
        iArr3[Command.CMD_PLAY_WINDOW_DISMISS.ordinal()] = 9;
        int[] iArr4 = new int[Command.values().length];
        d = iArr4;
        iArr4[Command.CMD_ORIENTATION_CHANGED.ordinal()] = 1;
        iArr4[Command.CMD_DRAG_MOVE_START.ordinal()] = 2;
        iArr4[Command.CMD_DRAG_ONGOING.ordinal()] = 3;
        iArr4[Command.CMD_CLICK_FLOAT_BALL.ordinal()] = 4;
        iArr4[Command.CMD_DRAG_MOVE_END.ordinal()] = 5;
        iArr4[Command.CMD_CLICK_GAME_PLAY_BTN.ordinal()] = 6;
    }
}
