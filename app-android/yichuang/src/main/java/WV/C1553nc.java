package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1553nc {
    public Object a;
    public C1681pc b;
    public C1408lL c;
    public boolean d;

    public final void finalize() {
        C1408lL c1408lL;
        C1681pc c1681pc = this.b;
        if (c1681pc != null) {
            C1617oc c1617oc = c1681pc.b;
            if (!c1617oc.isDone()) {
                c1617oc.h(new Throwable("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
            }
        }
        if (!this.d && (c1408lL = this.c) != null) {
            c1408lL.i(null);
        }
    }
}
