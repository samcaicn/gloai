package com.bytedance.android.livesdk.feed.openui;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.constant.CardStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class e {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[FeedType.values().length];
        a = iArr;
        iArr[FeedType.FOLLOW_FEED.ordinal()] = 1;
        iArr[FeedType.COMMON_FEED.ordinal()] = 2;
        int[] iArr2 = new int[FeedStyle.values().length];
        b = iArr2;
        iArr2[FeedStyle.SINGLE_LIST_H.ordinal()] = 1;
        iArr2[FeedStyle.DOUBLE_LIST_D.ordinal()] = 2;
        iArr2[FeedStyle.DOUBLE_LIST_X.ordinal()] = 3;
        iArr2[FeedStyle.SINGLE_LIST_X.ordinal()] = 4;
        iArr2[FeedStyle.SIMPLE_LIST.ordinal()] = 5;
        int[] iArr3 = new int[CardStyle.values().length];
        c = iArr3;
        iArr3[CardStyle.PREVIEW_CARD_H.ordinal()] = 1;
        iArr3[CardStyle.PREVIEW_CARD_X.ordinal()] = 2;
    }
}
