package WV;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.v9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2035v9 {
    public static C2035v9 f;
    public static final List g = Arrays.asList(100);
    public final C0515Tw a;
    public final int b;
    public final TimeUnit c;
    public final AtomicBoolean d;
    public final ExecutorC1263j4 e;

    public C2035v9(C0515Tw c0515Tw) {
        ExecutorC1263j4 executorC1263j4 = AbstractC1455m4.e;
        this.d = new AtomicBoolean(true);
        this.e = executorC1263j4;
        this.a = c0515Tw;
        this.b = 3;
        this.c = TimeUnit.SECONDS;
    }

    public static void a(int i) {
        AbstractC1663pK.h(i, 6, "Android.WebView.SupervisedUser.UrlCheckResult");
    }
}
