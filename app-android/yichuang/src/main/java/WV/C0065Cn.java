package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Cn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0065Cn {
    public C0039Bn a;
    public C0039Bn b;
    public boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    public final void a() {
        C0039Bn c0039Bn;
        String str;
        String str2;
        C0039Bn c0039Bn2 = this.b;
        if (c0039Bn2 != null && (c0039Bn = this.a) != null) {
            boolean z = c0039Bn2.a;
            boolean z2 = c0039Bn.a;
            ?? r1 = z2;
            if (z) {
                if (z2) {
                    r1 = 3;
                } else {
                    r1 = 2;
                }
            }
            AbstractC1663pK.h(r1, 4, "WebAuthentication.Android.Fido2VsPasskeyCache.SuccessState");
            C0039Bn c0039Bn3 = this.b;
            if (c0039Bn3.a) {
                C0039Bn c0039Bn4 = this.a;
                if (c0039Bn4.a) {
                    long abs = Math.abs(c0039Bn3.b - c0039Bn4.b);
                    if (this.b.b < this.a.b) {
                        str = ".Fido2FasterMs";
                    } else {
                        str = ".PasskeyCacheFasterMs";
                    }
                    if (this.c) {
                        str2 = ".GoogleRp";
                    } else {
                        str2 = ".NonGoogleRp";
                    }
                    AbstractC1663pK.k(abs, "WebAuthentication.Android.Fido2VsPasskeyCache".concat(str));
                    AbstractC1663pK.k(abs, "WebAuthentication.Android.Fido2VsPasskeyCache" + str + str2);
                    int abs2 = Math.abs(this.b.c - this.a.c);
                    AbstractC1663pK.e(abs2, "WebAuthentication.Android.Fido2VsPasskeyCache.CredentialCountDifference");
                    AbstractC1663pK.e(abs2, "WebAuthentication.Android.Fido2VsPasskeyCache.CredentialCountDifference".concat(str2));
                    int i = this.b.c;
                    if (i != this.a.c) {
                        AbstractC1663pK.d(i, "WebAuthentication.Android.Fido2VsPasskeyCache.Fido2CredentialCountWhenDifferent");
                        AbstractC1663pK.d(this.a.c, "WebAuthentication.Android.Fido2VsPasskeyCache.PasskeyCacheCredentialCountWhenDifferent");
                    }
                }
            }
        }
    }
}
