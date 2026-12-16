package WV;

import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ZD {
    public final /* synthetic */ int a = 0;
    public String b;
    public ZD c;
    public Object d;

    public /* synthetic */ ZD() {
    }

    public void a(Object obj, String str) {
        ZD zd = new ZD();
        ((ZD) this.d).c = zd;
        this.d = zd;
        zd.d = obj;
        zd.b = str;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder(32);
                sb.append(this.b);
                sb.append('{');
                ZD zd = this.c.c;
                String str = "";
                while (zd != null) {
                    Object obj = zd.d;
                    boolean z = zd instanceof YD;
                    sb.append(str);
                    String str2 = zd.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj != null && obj.getClass().isArray()) {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    zd = zd.c;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ZD(String str) {
        ZD zd = new ZD();
        this.c = zd;
        this.d = zd;
        this.b = str;
    }
}
