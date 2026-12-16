package WV;

import android.content.Context;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1629oo {
    public final Context a;
    public final C2045vJ b;

    public C1629oo(Context context) {
        C2045vJ a;
        synchronized (AbstractC1309jo.class) {
            C0772bT c0772bT = new C0772bT(Collections.singletonList(new C1708q1(new C1644p1(context))));
            ThreadFactory defaultThreadFactory = Executors.defaultThreadFactory();
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), defaultThreadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            a = AbstractC1309jo.a(c0772bT, Executors.unconfigurableExecutorService(threadPoolExecutor));
        }
        this.a = context;
        this.b = a;
    }
}
