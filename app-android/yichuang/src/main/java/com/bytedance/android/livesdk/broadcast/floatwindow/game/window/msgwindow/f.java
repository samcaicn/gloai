package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class f {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[MessageType.values().length];
        a = iArr;
        iArr[MessageType.LIKE_MESSAGE.ordinal()] = 1;
        iArr[MessageType.USER_SEQ.ordinal()] = 2;
        iArr[MessageType.ROOM_STATS.ordinal()] = 3;
    }
}
