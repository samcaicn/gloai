package WV;

import android.content.Context;
import java.util.List;
import org.chromium.android_webview.safe_browsing.AwSafeBrowsingSafeModeAction;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class QO implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1425lc b;
    public final /* synthetic */ Object c;

    public /* synthetic */ QO(Object obj, C1425lc c1425lc, int i) {
        this.a = i;
        this.c = obj;
        this.b = c1425lc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean z = AwSafeBrowsingSafeModeAction.a;
                C1425lc c1425lc = this.b;
                if (z) {
                    Boolean valueOf = Boolean.valueOf(C1469mI.a().a);
                    if (c1425lc != null) {
                        PostTask.d(7, new RunnableC1361kc(c1425lc, valueOf));
                        return;
                    }
                    return;
                }
                C1469mI a = C1469mI.a();
                ((Context) this.c).getApplicationContext();
                a.getClass();
                Boolean bool = Boolean.TRUE;
                if (c1425lc != null) {
                    PostTask.d(7, new RunnableC1361kc(c1425lc, bool));
                    return;
                }
                return;
            default:
                List list = (List) this.c;
                String[] strArr = (String[]) list.toArray(new String[list.size()]);
                Object obj = this.b;
                if (obj == null) {
                    obj = AbstractC1808rc.a;
                }
                J.N.VOO(2, strArr, obj);
                return;
        }
    }
}
