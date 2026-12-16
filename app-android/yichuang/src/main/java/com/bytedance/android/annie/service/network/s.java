package com.bytedance.android.annie.service.network;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* synthetic */ class s {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1866a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f1867b;

    static {
        int[] iArr = new int[RequestMethod.values().length];
        f1866a = iArr;
        iArr[RequestMethod.GET.ordinal()] = 1;
        iArr[RequestMethod.POST.ordinal()] = 2;
        iArr[RequestMethod.PUT.ordinal()] = 3;
        iArr[RequestMethod.DELETE.ordinal()] = 4;
        int[] iArr2 = new int[RequestMethod.values().length];
        f1867b = iArr2;
        iArr2[RequestMethod.POST.ordinal()] = 1;
        iArr2[RequestMethod.DOWNLOAD.ordinal()] = 2;
    }
}
