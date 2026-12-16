package WV;

import android.speech.tts.UtteranceProgressListener;
import android.text.TextUtils;
import org.chromium.base.task.PostTask;
import org.chromium.content.browser.TtsPlatformImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1419lW extends UtteranceProgressListener {
    public final /* synthetic */ TtsPlatformImpl a;

    public C1419lW(TtsPlatformImpl ttsPlatformImpl) {
        this.a = ttsPlatformImpl;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        TtsPlatformImpl ttsPlatformImpl = this.a;
        ttsPlatformImpl.getClass();
        PostTask.d(7, new RunnableC1355kW(ttsPlatformImpl, str, 0));
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str, int i) {
        TtsPlatformImpl ttsPlatformImpl = this.a;
        ttsPlatformImpl.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PostTask.d(7, new RunnableC1355kW(ttsPlatformImpl, str, 1));
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
        TtsPlatformImpl ttsPlatformImpl = this.a;
        ttsPlatformImpl.getClass();
        PostTask.d(7, new RunnableC1355kW(ttsPlatformImpl, str, 2));
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
    }
}
