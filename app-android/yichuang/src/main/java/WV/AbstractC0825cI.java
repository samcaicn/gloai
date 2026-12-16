package WV;

import java.lang.reflect.InvocationTargetException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0825cI {
    public static final AbstractC0954eI a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6, types: [WV.eI] */
    static {
        String[] strArr;
        C1453m2 c1453m2;
        strArr = AbstractC0954eI.d;
        try {
            c1453m2 = C1517n2.a;
        } catch (NoClassDefFoundError unused) {
            c1453m2 = null;
        }
        if (c1453m2 == null) {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                try {
                    c1453m2 = (AbstractC0954eI) Class.forName(str).getConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    th = th;
                    sb.append('\n');
                    sb.append(str);
                    sb.append(": ");
                    if (th instanceof InvocationTargetException) {
                        th = th.getCause();
                    }
                    sb.append(th);
                }
            }
            throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
        }
        a = c1453m2;
    }
}
