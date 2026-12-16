package com.bytedance.android.live.lynx.bridge;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.react.bridge.ReadableType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ReadableType.values().length];
        a = iArr;
        iArr[ReadableType.Boolean.ordinal()] = 1;
        iArr[ReadableType.Long.ordinal()] = 2;
        iArr[ReadableType.Number.ordinal()] = 3;
        iArr[ReadableType.String.ordinal()] = 4;
        iArr[ReadableType.Map.ordinal()] = 5;
        iArr[ReadableType.Array.ordinal()] = 6;
        iArr[ReadableType.Null.ordinal()] = 7;
        int[] iArr2 = new int[ReadableType.values().length];
        b = iArr2;
        iArr2[ReadableType.Boolean.ordinal()] = 1;
        iArr2[ReadableType.Long.ordinal()] = 2;
        iArr2[ReadableType.Number.ordinal()] = 3;
        iArr2[ReadableType.String.ordinal()] = 4;
        iArr2[ReadableType.Map.ordinal()] = 5;
        iArr2[ReadableType.Array.ordinal()] = 6;
        iArr2[ReadableType.Null.ordinal()] = 7;
    }
}
