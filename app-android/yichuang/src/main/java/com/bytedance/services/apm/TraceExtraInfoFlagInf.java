package com.bytedance.services.apm;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public @interface TraceExtraInfoFlagInf {
    public static final int GET_IO = 2;
    public static final int GET_NET = 1;
    public static final int GET_THREAD = 3;
}
