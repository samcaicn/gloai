package WV;

import android.util.Log;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0693aF {
    public static final byte[][] b = {new byte[]{Byte.MIN_VALUE, 115, -64, 33, -64, 87, 89, 117, 98, 105, 75, 101, 121}, new byte[]{89, 117, 98, 105, 107, 101, 121, 78, 69, 79, 114, 51}};
    public static C0693aF c;
    public final ArrayList a = new ArrayList();

    public C0693aF() {
        String str = (String) J.N.OOO(5, "WebNFCBlockList", "historical_bytes_additions");
        if (str != null && !str.isEmpty()) {
            for (String str2 : str.split(",")) {
                int length = str2.length();
                byte[] bArr = null;
                if (length % 2 == 1) {
                    Log.w("cr_NfcBlocklist", "Length of " + str2 + " is odd");
                } else {
                    byte[] bArr2 = new byte[length / 2];
                    for (int i = 0; i < length; i += 2) {
                        char charAt = str2.charAt(i);
                        char charAt2 = str2.charAt(i + 1);
                        if (Character.digit(charAt, 16) >= 0 && Character.digit(charAt2, 16) >= 0) {
                            bArr2[i / 2] = (byte) (Character.digit(charAt2, 16) + (Character.digit(charAt, 16) << 4));
                        } else {
                            Log.w("cr_NfcBlocklist", "Invalid hex character found in ".concat(str2));
                            break;
                        }
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    this.a.add(bArr);
                }
            }
        }
    }
}
