package WV;

import android.util.SparseArray;
import java.util.concurrent.ExecutionException;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;
import org.chromium.ui.resources.ResourceManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.h4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1135h4 extends AbstractC1600oL {
    public final SparseArray c;
    public final InterfaceC1070g4 d;
    public final InterfaceC1025fO e;

    public AbstractC1135h4(int i, ResourceManager resourceManager, InterfaceC1070g4 interfaceC1070g4) {
        super(i, resourceManager);
        this.c = new SparseArray();
        this.e = PostTask.a(5);
        this.d = interfaceC1070g4;
    }

    @Override // WV.AbstractC1600oL
    public final void a(int i) {
        SparseArray sparseArray = this.c;
        C1005f4 c1005f4 = (C1005f4) sparseArray.get(i);
        if (c1005f4 != null && !c1005f4.a(false)) {
            try {
                b(i, (C1286jR) c1005f4.e());
                sparseArray.remove(i);
                return;
            } catch (InterruptedException | ExecutionException unused) {
                return;
            }
        }
        try {
            TraceEvent.a("AsyncPreloadResourceLoader.createResource", null);
            C1286jR a = this.d.a(i);
            TraceEvent.b("AsyncPreloadResourceLoader.createResource");
            b(i, a);
            sparseArray.remove(i);
        } catch (Throwable th) {
            TraceEvent.b("AsyncPreloadResourceLoader.createResource");
            throw th;
        }
    }

    @Override // WV.AbstractC1600oL
    public final void c(int i) {
        SparseArray sparseArray = this.c;
        if (sparseArray.get(i) != null) {
            return;
        }
        C1005f4 c1005f4 = new C1005f4(this, i);
        c1005f4.d();
        this.e.execute(c1005f4.a);
        sparseArray.put(i, c1005f4);
    }
}
