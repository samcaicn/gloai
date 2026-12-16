package WV;

import android.os.Bundle;
import android.speech.RecognitionListener;
import java.util.ArrayList;
import org.chromium.content.browser.SpeechRecognitionImpl;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BQ implements RecognitionListener {
    public final /* synthetic */ SpeechRecognitionImpl a;

    public BQ(SpeechRecognitionImpl speechRecognitionImpl) {
        this.a = speechRecognitionImpl;
    }

    public final void a(Bundle bundle, boolean z) {
        SpeechRecognitionImpl speechRecognitionImpl = this.a;
        if (speechRecognitionImpl.d == 0) {
            return;
        }
        if (speechRecognitionImpl.e && z) {
            z = false;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
        String[] strArr = (String[]) stringArrayList.toArray(new String[stringArrayList.size()]);
        float[] floatArray = bundle.getFloatArray("confidence_scores");
        J.N.VJOOOZ(2, speechRecognitionImpl.d, speechRecognitionImpl, strArr, floatArray, z);
    }

    @Override // android.speech.RecognitionListener
    public final void onBeginningOfSpeech() {
        SpeechRecognitionImpl speechRecognitionImpl = this.a;
        long j = speechRecognitionImpl.d;
        if (j == 0) {
            return;
        }
        speechRecognitionImpl.a = 2;
        J.N.VJO(88, j, speechRecognitionImpl);
    }

    @Override // android.speech.RecognitionListener
    public final void onEndOfSpeech() {
        SpeechRecognitionImpl speechRecognitionImpl = this.a;
        if (!speechRecognitionImpl.e) {
            long j = speechRecognitionImpl.d;
            if (j != 0) {
                J.N.VJO(87, j, speechRecognitionImpl);
                J.N.VJO(84, speechRecognitionImpl.d, speechRecognitionImpl);
                speechRecognitionImpl.a = 0;
            }
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onError(int i) {
        int i2;
        switch (i) {
            case 1:
            case 2:
            case 4:
                i2 = 4;
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                i2 = 3;
                break;
            case 5:
                i2 = 2;
                break;
            case 6:
                i2 = 1;
                break;
            case 7:
                i2 = 9;
                break;
            case 8:
            case 9:
                i2 = 5;
                break;
            default:
                return;
        }
        this.a.a(i2);
    }

    @Override // android.speech.RecognitionListener
    public final void onPartialResults(Bundle bundle) {
        a(bundle, true);
    }

    @Override // android.speech.RecognitionListener
    public final void onReadyForSpeech(Bundle bundle) {
        SpeechRecognitionImpl speechRecognitionImpl = this.a;
        long j = speechRecognitionImpl.d;
        if (j == 0) {
            return;
        }
        speechRecognitionImpl.a = 1;
        J.N.VJO(85, j, speechRecognitionImpl);
    }

    @Override // android.speech.RecognitionListener
    public final void onResults(Bundle bundle) {
        a(bundle, false);
        this.a.a(0);
    }

    @Override // android.speech.RecognitionListener
    public final void onBufferReceived(byte[] bArr) {
    }

    @Override // android.speech.RecognitionListener
    public final void onRmsChanged(float f) {
    }

    @Override // android.speech.RecognitionListener
    public final void onEvent(int i, Bundle bundle) {
    }
}
