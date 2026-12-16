package com.bytedance.android.live.textmessage;

import com.bytedance.android.live.textmessage.api.TextWidgetType;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[TextWidgetType.values().length];
        a = iArr;
        iArr[TextWidgetType.WIDGET_TYPE_NORMAL.ordinal()] = 1;
        iArr[TextWidgetType.WIDGET_TYPE_BC.ordinal()] = 2;
        iArr[TextWidgetType.WIDGET_TYPE_FLOAT.ordinal()] = 3;
        iArr[TextWidgetType.WIDGET_TYPE_BC_MINI.ordinal()] = 4;
        iArr[TextWidgetType.WIDGET_TYPE_HIBOARD.ordinal()] = 5;
    }
}
