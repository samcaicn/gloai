package com.android.internal.policy;

import com.oplus.debug.InputLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PhoneFallbackEventHandlerExtImpl implements IPhoneFallbackEventHandlerExt {
    public PhoneFallbackEventHandlerExtImpl(Object base) {
    }

    public void inputLog(String tag, String msg) {
        if (InputLog.isLevelVerbose()) {
            InputLog.v(tag, msg);
        }
    }
}
