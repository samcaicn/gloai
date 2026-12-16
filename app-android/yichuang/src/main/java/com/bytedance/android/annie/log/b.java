package com.bytedance.android.annie.log;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* synthetic */ class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1431a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f1432b;

    static {
        int[] iArr = new int[LogLevel.values().length];
        f1431a = iArr;
        iArr[LogLevel.INFO.ordinal()] = 1;
        iArr[LogLevel.ERROR.ordinal()] = 2;
        iArr[LogLevel.DEBUG.ordinal()] = 3;
        int[] iArr2 = new int[LogLevel.values().length];
        f1432b = iArr2;
        iArr2[LogLevel.INFO.ordinal()] = 1;
        iArr2[LogLevel.ERROR.ordinal()] = 2;
        iArr2[LogLevel.DEBUG.ordinal()] = 3;
    }
}
