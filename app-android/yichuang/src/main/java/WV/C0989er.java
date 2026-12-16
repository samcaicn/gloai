package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.er, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0989er extends AbstractC1184hr {
    public final boolean a;

    public C0989er(int[] iArr) {
        int length = iArr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (iArr[i] == 12) {
                z = true;
                break;
            }
            i++;
        }
        this.a = z;
    }

    @Override // WV.AbstractC1184hr
    public final int k() {
        return 16;
    }

    @Override // WV.AbstractC1184hr
    public final void l(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        float f;
        AbstractC1184hr.d(fArr2, fArr4);
        AbstractC1184hr.h(fArr2, fArr4);
        AbstractC1184hr.b(fArr2, fArr4);
        AbstractC1184hr.i(fArr, fArr3);
        AbstractC1184hr.e(fArr2, fArr3);
        float f2 = fArr4[106];
        float f3 = fArr4[107];
        float f4 = fArr4[98];
        float f5 = fArr4[101];
        fArr2[10] = Math.max(f2, f4);
        fArr2[11] = Math.max(f3, f5);
        if (this.a) {
            float f6 = fArr3[11];
            float f7 = 0.0f;
            if (f6 > 0.01f) {
                f = f6;
            } else {
                f = 0.0f;
            }
            fArr2[6] = f;
            float f8 = -f6;
            if (f8 > 0.01f) {
                f7 = f8;
            }
            fArr2[7] = f7;
            fArr[2] = fArr3[12];
            fArr[3] = fArr3[13];
            return;
        }
        float f9 = fArr4[104];
        float f10 = fArr4[105];
        fArr2[6] = f9;
        fArr2[7] = f10;
        AbstractC1184hr.j(fArr, fArr3);
    }
}
