package WV;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1817rl extends AbstractC1881sl {
    public final TextView a;
    public final C1498ml b;
    public boolean c = true;

    public C1817rl(TextView textView) {
        this.a = textView;
        this.b = new C1498ml(textView);
    }

    @Override // WV.AbstractC1881sl
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof C1498ml) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            C1498ml c1498ml = this.b;
            if (i4 < length2) {
                if (inputFilterArr[i4] == c1498ml) {
                    return inputFilterArr;
                }
                i4++;
            } else {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c1498ml;
                return inputFilterArr3;
            }
        }
    }

    @Override // WV.AbstractC1881sl
    public final void b(boolean z) {
        if (z) {
            d();
        }
    }

    @Override // WV.AbstractC1881sl
    public final void c(boolean z) {
        this.c = z;
        d();
        TextView textView = this.a;
        textView.setFilters(a(textView.getFilters()));
    }

    public final void d() {
        TextView textView = this.a;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.c) {
            if (!(transformationMethod instanceof C2137wl) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new C2137wl(transformationMethod);
            }
        } else if (transformationMethod instanceof C2137wl) {
            transformationMethod = ((C2137wl) transformationMethod).a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
