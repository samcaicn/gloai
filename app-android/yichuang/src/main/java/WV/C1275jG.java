package WV;

import android.os.Handler;
import java.util.function.Supplier;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1275jG implements Supplier {
    public final Handler a;
    public Object b;
    public final C1403lG c;

    public C1275jG() {
        this.a = new Handler();
        this.c = new C1403lG();
    }

    public void a(Object obj) {
        if (!obj.equals(this.b)) {
            this.b = obj;
            C1403lG c1403lG = this.c;
            C1339kG a = Q6.a(c1403lG, c1403lG);
            while (a.hasNext()) {
                ((Callback) a.next()).a(obj);
            }
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.b;
    }

    public C1275jG(int i) {
        Boolean bool = Boolean.FALSE;
        this.a = new Handler();
        this.c = new C1403lG();
        this.b = bool;
    }
}
