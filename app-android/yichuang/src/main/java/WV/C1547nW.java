package WV;

import android.speech.tts.TextToSpeech;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1547nW implements TextToSpeech.OnInitListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1739qW b;

    public /* synthetic */ C1547nW(C1739qW c1739qW, int i) {
        this.a = i;
        this.b = c1739qW;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i) {
        switch (this.a) {
            case 0:
                final C1739qW c1739qW = this.b;
                if (i == 0) {
                    PostTask.d(7, new Runnable() { // from class: WV.oW
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1739qW c1739qW2 = C1739qW.this;
                            TraceEvent.k(c1739qW2.hashCode(), "TtsEngine:initialize_default");
                            new C1675pW(c1739qW2).c(AbstractC1455m4.e);
                        }
                    });
                    return;
                }
                return;
            default:
                C1739qW c1739qW2 = this.b;
                if (i == 0) {
                    c1739qW2.c = true;
                    C1483mW c1483mW = c1739qW2.e;
                    if (c1483mW != null) {
                        c1483mW.a.speak(c1483mW.b, c1483mW.c, c1483mW.d, c1483mW.e, c1483mW.f, c1483mW.g, c1483mW.h);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
