package WV;

import org.chromium.midi.MidiDeviceAndroid;
import org.chromium.midi.MidiManagerAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CD implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MidiManagerAndroid b;

    public /* synthetic */ CD(MidiManagerAndroid midiManagerAndroid, int i) {
        this.a = i;
        this.b = midiManagerAndroid;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                synchronized (this.b) {
                    try {
                        MidiManagerAndroid midiManagerAndroid = this.b;
                        if (!midiManagerAndroid.g) {
                            J.N.VJ(79, midiManagerAndroid.f);
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            default:
                synchronized (this.b) {
                    try {
                        MidiManagerAndroid midiManagerAndroid2 = this.b;
                        if (!midiManagerAndroid2.g) {
                            if (midiManagerAndroid2.c.isEmpty()) {
                                MidiManagerAndroid midiManagerAndroid3 = this.b;
                                if (!midiManagerAndroid3.a) {
                                    J.N.VJO(128, midiManagerAndroid3.f, (MidiDeviceAndroid[]) midiManagerAndroid3.b.toArray(new MidiDeviceAndroid[0]));
                                    this.b.a = true;
                                }
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
