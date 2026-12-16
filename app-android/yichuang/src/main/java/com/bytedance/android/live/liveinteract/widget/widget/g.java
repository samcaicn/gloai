package com.bytedance.android.live.liveinteract.widget.widget;

import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class g {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LinkmicAudienceSetting.LinkmicSettingStatus.values().length];
        a = iArr;
        iArr[LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal()] = 1;
        iArr[LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.ordinal()] = 2;
        iArr[LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal()] = 3;
    }
}
