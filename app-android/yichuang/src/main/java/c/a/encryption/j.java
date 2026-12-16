package c.a.encryption;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* synthetic */ class j {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f250a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f251b;

    static {
        int[] iArr = new int[Padding.values().length];
        f250a = iArr;
        iArr[Padding.NoPadding.ordinal()] = 1;
        iArr[Padding.PKCS7Padding.ordinal()] = 2;
        iArr[Padding.ANSIX923Padding.ordinal()] = 3;
        iArr[Padding.ISO10126Padding.ordinal()] = 4;
        iArr[Padding.ZeroPadding.ordinal()] = 5;
        int[] iArr2 = new int[Padding.values().length];
        f251b = iArr2;
        iArr2[Padding.NoPadding.ordinal()] = 1;
        iArr2[Padding.PKCS7Padding.ordinal()] = 2;
        iArr2[Padding.ANSIX923Padding.ordinal()] = 3;
        iArr2[Padding.ISO10126Padding.ordinal()] = 4;
        iArr2[Padding.ZeroPadding.ordinal()] = 5;
    }
}
