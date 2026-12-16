package WV;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import org.chromium.ui.resources.ResourceManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oL, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1600oL {
    public final int a;
    public final ResourceManager b;

    public AbstractC1600oL(int i, ResourceManager resourceManager) {
        this.a = i;
        this.b = resourceManager;
    }

    public abstract void a(int i);

    public final void b(int i, C1286jR c1286jR) {
        long JIIIIIIII;
        ResourceManager resourceManager = this.b;
        if (c1286jR != null) {
            Bitmap bitmap = c1286jR.a;
            c1286jR.a = null;
            SparseArray sparseArray = resourceManager.b;
            int i2 = this.a;
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.put(i2, sparseArray2);
            }
            Object obj = new Object();
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            LF lf = c1286jR.b;
            if (lf != null) {
                rect2 = lf.b;
                rect = lf.a;
            }
            float f = rect.left;
            float f2 = resourceManager.c;
            new RectF(f * f2, rect.top * f2, rect.right * f2, rect.bottom * f2);
            Rect rect3 = c1286jR.c;
            new RectF(rect3.left * f2, rect3.top * f2, rect3.right * f2, rect3.bottom * f2);
            new RectF(rect2.left * f2, rect2.top * f2, rect2.right * f2, rect2.bottom * f2);
            sparseArray2.put(i, obj);
            long j = resourceManager.d;
            if (j == 0) {
                return;
            }
            int width = rect3.width();
            int height = rect3.height();
            if (lf == null) {
                JIIIIIIII = J.N.J(19);
            } else {
                Rect rect4 = lf.a;
                int i3 = rect4.left;
                int i4 = rect4.top;
                int i5 = rect4.right;
                int i6 = rect4.bottom;
                Rect rect5 = lf.b;
                JIIIIIIII = J.N.JIIIIIIII(0, i3, i4, i5, i6, rect5.left, rect5.top, rect5.right, rect5.bottom);
            }
            J.N.VIIIIJJOO(0, i2, i, width, height, j, JIIIIIIII, resourceManager, bitmap);
        }
    }

    public abstract void c(int i);
}
