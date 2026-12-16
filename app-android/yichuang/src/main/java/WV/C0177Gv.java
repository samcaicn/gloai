package WV;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0177Gv {
    public Object[] a;
    public int b = 0;
    public C0151Fv c;

    public C0177Gv(int i) {
        this.a = new Object[i * 2];
    }

    public final QK a() {
        C0151Fv c0151Fv = this.c;
        if (c0151Fv == null) {
            QK a = QK.a(this.b, this.a, this);
            C0151Fv c0151Fv2 = this.c;
            if (c0151Fv2 == null) {
                return a;
            }
            throw c0151Fv2.a();
        }
        throw c0151Fv.a();
    }

    public final void b(Object obj, Object obj2) {
        int i = (this.b + 1) * 2;
        Object[] objArr = this.a;
        if (i > objArr.length) {
            this.a = Arrays.copyOf(objArr, AbstractC2211xv.d(objArr.length, i));
        }
        if (obj != null) {
            if (obj2 != null) {
                Object[] objArr2 = this.a;
                int i2 = this.b;
                int i3 = i2 * 2;
                objArr2[i3] = obj;
                objArr2[i3 + 1] = obj2;
                this.b = i2 + 1;
                return;
            }
            throw new NullPointerException(AbstractC1915tH.a("null value in entry: ", String.valueOf(obj), "=null"));
        }
        throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
    }

    public final void c(Set set) {
        if (set != null) {
            int size = (set.size() + this.b) * 2;
            Object[] objArr = this.a;
            if (size > objArr.length) {
                this.a = Arrays.copyOf(objArr, AbstractC2211xv.d(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            b(entry.getKey(), entry.getValue());
        }
    }
}
