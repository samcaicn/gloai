package WV;

import android.graphics.Rect;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2174xK {
    public static C2046vK[] a;
    public static C2110wK[] b;
    public static final C2110wK c = new C2110wK();
    public static final C2110wK d = new C2110wK();
    public static Rect[] e;

    public static int a(C2110wK[] c2110wKArr, int i, C2110wK c2110wK) {
        int binarySearch = Arrays.binarySearch(c2110wKArr, 0, i, c2110wK);
        if (binarySearch < 0) {
            return -1;
        }
        while (true) {
            binarySearch++;
            if (binarySearch < i) {
                C2110wK c2110wK2 = c2110wKArr[binarySearch - 1];
                C2110wK c2110wK3 = c2110wKArr[binarySearch];
                c2110wK2.getClass();
                int i2 = c2110wK3.a;
                int i3 = c2110wK3.b;
                c2110wK2.a = i2;
                c2110wK2.b = i3;
            } else {
                return i - 1;
            }
        }
    }

    public static void b(C2110wK[] c2110wKArr, int i, C2110wK c2110wK) {
        int i2;
        int i3 = i - 1;
        while (i3 >= 0) {
            C2110wK c2110wK2 = c2110wKArr[i3];
            int i4 = c2110wK2.a;
            int i5 = c2110wK.a;
            if (i4 == i5) {
                int i6 = c2110wK2.b;
                int i7 = c2110wK.b;
                if (i6 == i7) {
                    i2 = 0;
                } else if (i6 == 0 && i7 == 1) {
                    i2 = -1;
                } else {
                    i2 = 1;
                }
            } else {
                i2 = i4 - i5;
            }
            if (i2 <= 0) {
                break;
            }
            C2110wK c2110wK3 = c2110wKArr[i3 + 1];
            c2110wK3.getClass();
            int i8 = c2110wK2.a;
            int i9 = c2110wK2.b;
            c2110wK3.a = i8;
            c2110wK3.b = i9;
            i3--;
        }
        C2110wK c2110wK4 = c2110wKArr[i3 + 1];
        c2110wK4.getClass();
        int i10 = c2110wK.a;
        int i11 = c2110wK.b;
        c2110wK4.a = i10;
        c2110wK4.b = i11;
    }
}
