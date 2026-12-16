package org.chromium.arc;

import android.util.EventLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class EventLogTags {
    public static final int ARC_SYSTEM_EVENT = 300000;

    private EventLogTags() {
    }

    public static void writeArcSystemEvent(String event) {
        EventLog.writeEvent(ARC_SYSTEM_EVENT, event);
    }
}
