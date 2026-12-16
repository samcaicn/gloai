package com.bytedance.android.annie;

import com.bytedance.android.annie.service.latch.LatchUtils;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* synthetic */ class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f973a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f974b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f975c;

    static {
        int[] iArr = new int[LatchUtils.a.values().length];
        f973a = iArr;
        iArr[LatchUtils.a.Prefetch.ordinal()] = 1;
        iArr[LatchUtils.a.Latch.ordinal()] = 2;
        int[] iArr2 = new int[LatchUtils.a.values().length];
        f974b = iArr2;
        iArr2[LatchUtils.a.Prefetch.ordinal()] = 1;
        iArr2[LatchUtils.a.Latch.ordinal()] = 2;
        int[] iArr3 = new int[LatchUtils.a.values().length];
        f975c = iArr3;
        iArr3[LatchUtils.a.Prefetch.ordinal()] = 1;
        iArr3[LatchUtils.a.Latch.ordinal()] = 2;
    }
}
