package com.oplus.wrapper.telephony;

import android.content.ComponentName;
import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SmsApplication {
    private SmsApplication() {
    }

    public static ComponentName getDefaultMmsApplication(Context context, boolean updateIfNeeded) {
        return com.android.internal.telephony.SmsApplication.getDefaultMmsApplication(context, updateIfNeeded);
    }
}
