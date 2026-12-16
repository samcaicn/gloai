package WV;

import java.util.concurrent.Executor;
import org.chromium.android_webview.services.AwVariationsSeedFetcher;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.y9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class ExecutorC2227y9 implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = AwVariationsSeedFetcher.d;
        PostTask.c(4, runnable);
    }
}
