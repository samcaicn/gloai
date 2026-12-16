package org.chromium.content_public.browser;

import WV.C0051Bz;
import WV.C1529nE;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public interface NavigationController {
    void a(int i);

    boolean b(int i);

    void c();

    boolean canGoBack();

    boolean canGoForward();

    void clearHistory();

    void clearSslPreferences();

    NavigationHandle d(C0051Bz c0051Bz);

    void e();

    C1529nE f();

    void goBack();

    void goForward();

    void reload();
}
