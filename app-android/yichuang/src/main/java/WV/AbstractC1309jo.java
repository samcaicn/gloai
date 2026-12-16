package WV;

import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1309jo {
    public static volatile C2045vJ a;

    public static synchronized C2045vJ a(C0772bT c0772bT, ExecutorService executorService) {
        C2045vJ c2045vJ;
        synchronized (AbstractC1309jo.class) {
            try {
                if (a == null) {
                    HashMap hashMap = new HashMap();
                    FP fp = FP.a;
                    hashMap.containsKey("singleproc");
                    hashMap.put("singleproc", fp);
                    a = new C2045vJ(executorService, c0772bT, hashMap);
                }
                c2045vJ = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2045vJ;
    }
}
