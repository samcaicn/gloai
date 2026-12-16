package f.a.b.k;

import com.LanSongSDK.LanSongFilter.Rotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Rotation.values().length];
        a = iArr;
        try {
            iArr[Rotation.ROTATION_90.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Rotation.ROTATION_180.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Rotation.ROTATION_270.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Rotation.NORMAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
