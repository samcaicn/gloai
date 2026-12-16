package WV;

import android.os.AsyncTask;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.de, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0912de extends ThreadPoolExecutor {
    public static final int a;
    public static final int b;
    public static final ThreadFactoryC0847ce c;
    public static final ArrayBlockingQueue d;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        a = Math.max(2, Math.min(availableProcessors - 1, 4));
        b = (availableProcessors * 2) + 1;
        c = new ThreadFactoryC0847ce();
        d = new ArrayBlockingQueue(128);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        String sb;
        int i;
        try {
            super.execute(runnable);
        } catch (RejectedExecutionException e) {
            HashMap hashMap = new HashMap();
            for (Runnable runnable2 : (Runnable[]) getQueue().toArray(new Runnable[0])) {
                Class<?> cls = runnable2.getClass();
                if (cls == C1391l4.class) {
                    cls = ((C1391l4) runnable2).a.getClass();
                } else if (cls.getEnclosingClass() == AsyncTask.class) {
                    cls = AsyncTask.class;
                }
                String name = cls.getName();
                if (hashMap.containsKey(name)) {
                    i = ((Integer) hashMap.get(name)).intValue();
                } else {
                    i = 0;
                }
                hashMap.put(name, Integer.valueOf(i + 1));
            }
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : hashMap.entrySet()) {
                if (((Integer) entry.getValue()).intValue() > 32) {
                    sb2.append((String) entry.getKey());
                    sb2.append(' ');
                }
            }
            if (sb2.length() == 0) {
                sb = "NO CLASSES FOUND";
            } else {
                sb = sb2.toString();
            }
            throw new RejectedExecutionException(AbstractC0247Jn.a("Prominent classes in AsyncTask: ", sb), e);
        }
    }
}
