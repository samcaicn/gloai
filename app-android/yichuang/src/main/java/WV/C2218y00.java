package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.y00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2218y00 extends AbstractC1925tR {
    public static final C0008Ai c = new C0008Ai[]{new C0008Ai(16, 0)}[0];
    public Integer b;

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        boolean z;
        int i;
        C0167Gl r = c0167Gl.r(c);
        Integer num = this.b;
        if (num != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = num.intValue();
        } else {
            i = 0;
        }
        r.c(8, 0, z);
        r.b(i, 12);
    }
}
