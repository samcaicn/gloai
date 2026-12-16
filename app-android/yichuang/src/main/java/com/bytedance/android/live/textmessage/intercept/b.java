package com.bytedance.android.live.textmessage.intercept;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[MessageType.values().length];
        a = iArr;
        iArr[MessageType.GIFT.ordinal()] = 1;
        iArr[MessageType.GIFT_GROUP.ordinal()] = 2;
        iArr[MessageType.FREE_CELL_GIFT_MESSAGE.ordinal()] = 3;
        iArr[MessageType.ASSET_MESSAGE.ordinal()] = 4;
        iArr[MessageType.LUCKY_BOX.ordinal()] = 5;
        iArr[MessageType.LIKE_MESSAGE.ordinal()] = 6;
        iArr[MessageType.DIGG.ordinal()] = 7;
        iArr[MessageType.AUDIO_CHAT.ordinal()] = 8;
        iArr[MessageType.AUDIO_CHAT_UPDATE.ordinal()] = 9;
    }
}
