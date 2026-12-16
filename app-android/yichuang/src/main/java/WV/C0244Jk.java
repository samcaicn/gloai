package WV;

import android.util.SparseArray;
import org.chromium.ui.resources.ResourceManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0244Jk extends AbstractC1600oL {
    public final SparseArray c;

    public C0244Jk(int i, ResourceManager resourceManager) {
        super(i, resourceManager);
        this.c = new SparseArray();
    }

    @Override // WV.AbstractC1600oL
    public final void a(int i) {
        if (this.c.get(i) == null) {
        } else {
            throw new ClassCastException();
        }
    }

    @Override // WV.AbstractC1600oL
    public final void c(int i) {
    }
}
