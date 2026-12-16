package org.chromium.content.browser;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC0763bK;
import WV.BQ;
import WV.C1865sV;
import android.content.Context;
import android.content.Intent;
import android.speech.SpeechRecognizer;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SpeechRecognitionImpl {
    public int a;
    public final Intent b;
    public SpeechRecognizer c;
    public long d;
    public boolean e = false;

    public SpeechRecognitionImpl(long j) {
        this.d = j;
        BQ bq = new BQ(this);
        this.b = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        SpeechRecognizer createSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(AbstractC0721ah.a);
        this.c = createSpeechRecognizer;
        createSpeechRecognizer.setRecognitionListener(bq);
    }

    public static SpeechRecognitionImpl createSpeechRecognition(long j) {
        return new SpeechRecognitionImpl(j);
    }

    public final void a(int i) {
        long j = this.d;
        if (j == 0) {
            return;
        }
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == 2) {
                N.VJO(87, j, this);
            }
            N.VJO(84, this.d, this);
            this.a = 0;
        }
        if (i != 0) {
            N.VIJO(14, i, this.d, this);
        }
        try {
            this.c.destroy();
        } catch (IllegalArgumentException e) {
            Log.w("cr_SpeechRecog", "Destroy threw exception ".concat(String.valueOf(this.c)), e);
        }
        this.c = null;
        N.VJO(86, this.d, this);
        this.d = 0L;
    }

    public final void abortRecognition() {
        SpeechRecognizer speechRecognizer = this.c;
        if (speechRecognizer == null) {
            return;
        }
        speechRecognizer.cancel();
        a(2);
    }

    public final void startRecognition(String str, boolean z, boolean z2) {
        if (this.c != null) {
            this.e = z;
            Intent intent = this.b;
            intent.putExtra("android.speech.extra.DICTATION_MODE", z);
            intent.putExtra("android.speech.extra.LANGUAGE", str);
            intent.putExtra("android.speech.extra.PARTIAL_RESULTS", z2);
            try {
                this.c.startListening(intent);
            } catch (SecurityException unused) {
                Context context = AbstractC0721ah.a;
                C1865sV.b(0, context, context.getString(AbstractC0763bK.p0)).c();
            }
        }
    }

    public final void stopRecognition() {
        SpeechRecognizer speechRecognizer = this.c;
        if (speechRecognizer == null) {
            return;
        }
        this.e = false;
        speechRecognizer.stopListening();
    }
}
