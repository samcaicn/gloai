package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.y4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2222y4 {
    public final Object a = new Object();
    public int b = -1;
    public final /* synthetic */ AbstractC2286z4 c;

    public C2222y4(AbstractC2286z4 abstractC2286z4) {
        this.c = abstractC2286z4;
    }

    public final void a(int i, boolean z) {
        if (i >= 0 && i <= 4) {
            synchronized (this.a) {
                this.c.i(i, z);
            }
        }
    }
}
