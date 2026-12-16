package com.bytedance.android.annie.scheme.convert.factory;

import com.bytedance.android.annie.scheme.convert.HybridType;
import com.bytedance.android.annie.scheme.convert.HybridUiType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* synthetic */ class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1539a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f1540b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f1541c;
    public static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[HybridType.values().length];
        f1539a = iArr;
        iArr[HybridType.H5.ordinal()] = 1;
        iArr[HybridType.Lynx.ordinal()] = 2;
        iArr[HybridType.COMMON.ordinal()] = 3;
        int[] iArr2 = new int[HybridUiType.values().length];
        f1540b = iArr2;
        iArr2[HybridUiType.FULLSCREEN.ordinal()] = 1;
        iArr2[HybridUiType.POPUP.ordinal()] = 2;
        int[] iArr3 = new int[HybridUiType.values().length];
        f1541c = iArr3;
        iArr3[HybridUiType.FULLSCREEN.ordinal()] = 1;
        iArr3[HybridUiType.POPUP.ordinal()] = 2;
        int[] iArr4 = new int[HybridUiType.values().length];
        d = iArr4;
        iArr4[HybridUiType.FULLSCREEN.ordinal()] = 1;
        iArr4[HybridUiType.POPUP.ordinal()] = 2;
    }
}
