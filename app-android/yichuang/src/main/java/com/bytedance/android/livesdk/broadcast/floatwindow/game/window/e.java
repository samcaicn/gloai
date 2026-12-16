package com.bytedance.android.livesdk.broadcast.floatwindow.game.window;

import com.bytedance.android.livesdk.broadcast.floatwindow.game.Command;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class e {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Command.values().length];
        a = iArr;
        iArr[Command.CMD_CLICK_FLOAT_BALL.ordinal()] = 1;
        iArr[Command.CMD_CTRL_MENU_COLLAPSE.ordinal()] = 2;
        iArr[Command.CMD_CLICK_GAME_PLAY_BTN.ordinal()] = 3;
        iArr[Command.CMD_ORIENTATION_CHANGED.ordinal()] = 4;
    }
}
