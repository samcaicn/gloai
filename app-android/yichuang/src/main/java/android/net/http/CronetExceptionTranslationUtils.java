package android.net.http;

import android.net.connectivity.org.chromium.net.CronetException;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CronetExceptionTranslationUtils {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface CronetRunnable<T> {
        T run() throws IOException;
    }

    private CronetExceptionTranslationUtils() {
    }

    public static <T> T executeTranslatingExceptions(CronetRunnable<T> work) throws IOException {
        try {
            return work.run();
        } catch (CronetException e) {
            throw translateException(e);
        }
    }

    public static HttpException translateException(CronetException e) {
        if (e instanceof android.net.connectivity.org.chromium.net.QuicException) {
            return new QuicExceptionWrapper((android.net.connectivity.org.chromium.net.QuicException) e);
        }
        if (e instanceof android.net.connectivity.org.chromium.net.NetworkException) {
            return new NetworkExceptionWrapper((android.net.connectivity.org.chromium.net.NetworkException) e);
        }
        if (e instanceof android.net.connectivity.org.chromium.net.CallbackException) {
            return new CallbackExceptionWrapper((android.net.connectivity.org.chromium.net.CallbackException) e);
        }
        return new CronetExceptionWrapper(e);
    }

    public static Throwable maybeTranslateException(Throwable t) {
        if (t instanceof android.net.connectivity.org.chromium.net.InlineExecutionProhibitedException) {
            InlineExecutionProhibitedException translatedException = new InlineExecutionProhibitedException();
            translatedException.initCause(t);
            return translatedException;
        }
        return t;
    }
}
