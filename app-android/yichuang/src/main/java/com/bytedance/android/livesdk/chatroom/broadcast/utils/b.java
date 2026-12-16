package com.bytedance.android.livesdk.chatroom.broadcast.utils;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LiveMode.values().length];
        a = iArr;
        iArr[LiveMode.AUDIO.ordinal()] = 1;
        iArr[LiveMode.THIRD_PARTY.ordinal()] = 2;
    }
}
