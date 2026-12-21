package com.android.internal.telephony;

import android.net.Uri;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IInboundSmsHandlerWrapper {
    default void deleteFromRawTable(String str, String[] strArr, int i) {
    }

    default Uri getRawUri() {
        return null;
    }

    default boolean is3gpp2() {
        return false;
    }
}
