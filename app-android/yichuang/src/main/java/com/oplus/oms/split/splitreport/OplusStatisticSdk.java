package com.oplus.oms.split.splitreport;

import android.content.Context;
import java.util.Map;
import oplus.util.OplusStatistics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusStatisticSdk {
    private OplusStatisticSdk() {
    }

    public static boolean onCommon(Context context, String appId, String logTag, String eventId, Map<String, String> logMap) {
        OplusStatistics.onCommon(context, appId, logTag, eventId, logMap, true);
        return true;
    }
}
