package WV;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fe, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1041fe extends C1376kr implements SC {
    public final void h(ArrayList arrayList) {
        if (!this.b.k()) {
            f();
        }
        C1106ge c1106ge = (C1106ge) this.b;
        InterfaceC0126Ew interfaceC0126Ew = c1106ge.h;
        if (!((AbstractC1896t) interfaceC0126Ew).a) {
            c1106ge.h = interfaceC0126Ew.a(interfaceC0126Ew.size() * 2);
        }
        List list = c1106ge.h;
        Charset charset = AbstractC0152Fw.a;
        if (arrayList instanceof OI) {
            list.addAll(arrayList);
            return;
        }
        int size = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof C2173xJ) {
            C2173xJ c2173xJ = (C2173xJ) list;
            int i = ((C2173xJ) list).c + size;
            Object[] objArr = c2173xJ.b;
            if (i > objArr.length) {
                if (objArr.length == 0) {
                    c2173xJ.b = new Object[Math.max(i, 10)];
                } else {
                    int length = objArr.length;
                    while (length < i) {
                        length = AbstractC0105Eb.a(length, 3, 2, 1, 10);
                    }
                    c2173xJ.b = Arrays.copyOf(c2173xJ.b, length);
                }
            }
        }
        int size2 = list.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj != null) {
                list.add(obj);
            } else {
                String b = S2.b("Element at index ", list.size() - size2, " is null.");
                for (int size4 = list.size() - 1; size4 >= size2; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(b);
            }
        }
    }
}
