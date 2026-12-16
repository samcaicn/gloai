package com.bytedance.android.livesdk.broadcast.floatwindow;

import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[TeamPlayJoinType.values().length];
        a = iArr;
        iArr[TeamPlayJoinType.Undefined.ordinal()] = 1;
        iArr[TeamPlayJoinType.Direct.ordinal()] = 2;
        iArr[TeamPlayJoinType.Apply.ordinal()] = 3;
    }
}
