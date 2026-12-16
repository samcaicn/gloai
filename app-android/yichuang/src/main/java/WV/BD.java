package WV;

import android.media.midi.MidiReceiver;
import org.chromium.midi.MidiInputPortAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BD extends MidiReceiver {
    public final /* synthetic */ MidiInputPortAndroid a;

    public BD(MidiInputPortAndroid midiInputPortAndroid) {
        this.a = midiInputPortAndroid;
    }

    @Override // android.media.midi.MidiReceiver
    public final void onSend(byte[] bArr, int i, int i2, long j) {
        synchronized (this.a) {
            try {
                MidiInputPortAndroid midiInputPortAndroid = this.a;
                if (midiInputPortAndroid.a == null) {
                    return;
                }
                J.N.VIIJJO(0, i, i2, midiInputPortAndroid.b, j, bArr);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
