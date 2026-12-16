package com.bytedance.android.livesdk.feed.openui.manager;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.constant.CardStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[FeedType.values().length];
        a = iArr;
        iArr[FeedType.FOLLOW_FEED.ordinal()] = 1;
        iArr[FeedType.COMMON_FEED.ordinal()] = 2;
        int[] iArr2 = new int[CardStyle.values().length];
        b = iArr2;
        iArr2[CardStyle.PREVIEW_CARD_H.ordinal()] = 1;
        iArr2[CardStyle.SMALL_CARD_D.ordinal()] = 2;
        int[] iArr3 = new int[CardStyle.values().length];
        c = iArr3;
        iArr3[CardStyle.PREVIEW_CARD_H.ordinal()] = 1;
        iArr3[CardStyle.PREVIEW_CARD_X.ordinal()] = 2;
    }
}
