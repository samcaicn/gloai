package WV;

import android.os.Process;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0775bW implements Runnable {
    public final /* synthetic */ int a;

    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.function.Supplier] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int intValue = ((Integer) AbstractC1033fW.c.get()).intValue();
                if (AbstractC1033fW.d != intValue) {
                    AbstractC1033fW.c(intValue);
                    return;
                }
                return;
            default:
                AbstractC1033fW.c = new Object();
                ArrayList a = AbstractC1033fW.a();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < a.size() && i < 15; i++) {
                    if (((C0968eW) a.get(i)).a != Process.myPid()) {
                        arrayList.add((C0968eW) a.get(i));
                    }
                }
                arrayList.add(new C0968eW(Process.myPid(), ((Integer) AbstractC1033fW.c.get()).intValue(), System.currentTimeMillis()));
                AbstractC1033fW.d = ((Integer) AbstractC1033fW.c.get()).intValue();
                AbstractC1033fW.b(arrayList);
                return;
        }
    }
}
