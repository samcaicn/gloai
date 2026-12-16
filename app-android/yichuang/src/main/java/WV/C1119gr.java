package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1119gr extends AbstractC1184hr {
    public boolean a;
    public boolean b;

    @Override // WV.AbstractC1184hr
    public final int k() {
        return 16;
    }

    @Override // WV.AbstractC1184hr
    public final void l(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        fArr2[0] = fArr4[96];
        fArr2[1] = fArr4[97];
        fArr2[2] = fArr4[98];
        fArr2[3] = fArr4[99];
        fArr2[4] = fArr4[100];
        fArr2[5] = fArr4[101];
        fArr2[8] = fArr4[102];
        fArr2[9] = fArr4[103];
        fArr2[10] = fArr4[104];
        fArr2[11] = fArr4[105];
        float f = fArr3[11];
        if (f != 0.0f) {
            this.a = true;
        }
        float f2 = fArr3[14];
        if (f2 != 0.0f) {
            this.b = true;
        }
        if (this.a) {
            fArr2[6] = (f + 1.0f) / 2.0f;
        } else {
            fArr2[6] = 0.0f;
        }
        if (this.b) {
            fArr2[7] = (f2 + 1.0f) / 2.0f;
        } else {
            fArr2[7] = 0.0f;
        }
        AbstractC1184hr.e(fArr2, fArr3);
        AbstractC1184hr.i(fArr, fArr3);
        fArr[2] = fArr3[12];
        fArr[3] = fArr3[13];
    }
}
