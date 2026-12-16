package com.android.ttcjpaysdk.base;

import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllBindCardPageEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllH5Event;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllSingleFragmentActivityEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class TTCJPayBaseUtils {
    public static void finishAll() {
        EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
        EventManager.INSTANCE.notify(new CJPayFinishAllSingleFragmentActivityEvent());
        EventManager.INSTANCE.notify(new CJPayFinishAllBindCardPageEvent());
    }
}
