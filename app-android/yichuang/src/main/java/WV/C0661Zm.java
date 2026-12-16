package WV;

import android.util.Pair;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0661Zm {
    public ArrayList a;
    public boolean b;
    public boolean c;
    public Pair d;

    public final NI a() {
        Pair pair = this.d;
        if (pair != null && pair.second != null) {
            NI ni = new NI();
            Object obj = this.d.second;
            byte[] bArr = (byte[]) obj;
            if (bArr.length == 32) {
                ni.c = bArr;
                return ni;
            }
            byte[] bArr2 = new byte[32];
            ni.c = bArr2;
            ni.d = new byte[32];
            System.arraycopy(obj, 0, bArr2, 0, 32);
            System.arraycopy(this.d.second, 32, ni.d, 0, 32);
            return ni;
        }
        return null;
    }
}
