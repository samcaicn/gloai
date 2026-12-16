package WV;

import java.util.concurrent.Executor;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.am, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0726am {
    public static final ThreadLocal a = new ThreadLocal();

    public static Executor a(CoreImpl coreImpl) {
        ThreadLocal threadLocal = a;
        Executor executor = (Executor) threadLocal.get();
        if (executor == null) {
            ExecutorC0660Zl executorC0660Zl = new ExecutorC0660Zl(coreImpl);
            threadLocal.set(executorC0660Zl);
            return executorC0660Zl;
        }
        return executor;
    }
}
