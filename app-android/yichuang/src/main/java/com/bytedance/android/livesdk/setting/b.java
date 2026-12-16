package com.bytedance.android.livesdk.setting;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.model.BarrageSettingFont;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[BarrageSettingFont.values().length];
        a = iArr;
        iArr[BarrageSettingFont.BIG.ordinal()] = 1;
        iArr[BarrageSettingFont.MID.ordinal()] = 2;
        iArr[BarrageSettingFont.SMALL.ordinal()] = 3;
        iArr[BarrageSettingFont.PORTRAIT.ordinal()] = 4;
    }
}
