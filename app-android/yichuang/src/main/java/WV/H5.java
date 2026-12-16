package WV;

import android.view.View;
import android.view.autofill.AutofillManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.components.autofill.AutofillProvider;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class H5 extends AutofillManager.AutofillCallback {
    public WeakReference a;

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public final void onAutofillEvent(View view, int i, int i2) {
        boolean z;
        I5 i5 = (I5) this.a.get();
        if (i5 != null) {
            int i3 = 0;
            if (i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            i5.c = z;
            if (i2 == 1) {
                ArrayList arrayList = i5.g;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object obj = ((WeakReference) it.next()).get();
                    if (obj == null) {
                        it.remove();
                    } else {
                        arrayList2.add(obj);
                    }
                }
                int size = arrayList2.size();
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    AutofillProvider autofillProvider = ((N5) obj2).a;
                    if (autofillProvider.d != null) {
                        long currentTimeMillis = System.currentTimeMillis() - autofillProvider.g;
                        R5 r5 = autofillProvider.f;
                        Q5 q5 = r5.a;
                        if (q5 != null) {
                            q5.a(2);
                            Q5 q52 = r5.a;
                            if (q52.a == null) {
                                q52.a = Long.valueOf(currentTimeMillis);
                            }
                        }
                        P5 p5 = r5.d;
                        if (p5 != null) {
                            p5.a = true;
                        }
                    }
                }
            }
        }
    }
}
