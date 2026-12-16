package org.chromium.android_webview.common.crash;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwCrashReporterClient {
    public static boolean stackTraceContainsWebViewCode(Throwable th) {
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.getClassName().startsWith("android.webkit.") && !stackTraceElement.getClassName().startsWith("com.android.webview.") && !stackTraceElement.getClassName().startsWith("org.chromium.")) {
                if (stackTraceElement.getFileName() != null && stackTraceElement.getFileName().startsWith("chromium-")) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
