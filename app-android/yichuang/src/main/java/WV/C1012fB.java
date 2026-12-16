package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fB, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1012fB implements QC {
    public QC[] a;

    @Override // WV.QC
    public final boolean a(Class cls) {
        for (QC qc : this.a) {
            if (qc.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // WV.QC
    public final C1216iK b(Class cls) {
        for (QC qc : this.a) {
            if (qc.a(cls)) {
                return qc.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
