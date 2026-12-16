package WV;

import android.media.midi.MidiDevice;
import android.media.midi.MidiDeviceInfo;
import android.media.midi.MidiManager;
import org.chromium.midi.MidiDeviceAndroid;
import org.chromium.midi.MidiManagerAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ED implements MidiManager.OnDeviceOpenedListener {
    public final /* synthetic */ MidiDeviceInfo a;
    public final /* synthetic */ MidiManagerAndroid b;

    public ED(MidiManagerAndroid midiManagerAndroid, MidiDeviceInfo midiDeviceInfo) {
        this.a = midiDeviceInfo;
        this.b = midiManagerAndroid;
    }

    @Override // android.media.midi.MidiManager.OnDeviceOpenedListener
    public final void onDeviceOpened(MidiDevice midiDevice) {
        MidiManagerAndroid midiManagerAndroid = this.b;
        MidiDeviceInfo midiDeviceInfo = this.a;
        synchronized (midiManagerAndroid) {
            try {
                if (midiManagerAndroid.g) {
                    return;
                }
                midiManagerAndroid.c.remove(midiDeviceInfo);
                if (midiDevice != null) {
                    MidiDeviceAndroid midiDeviceAndroid = new MidiDeviceAndroid(midiDevice);
                    midiManagerAndroid.b.add(midiDeviceAndroid);
                    if (midiManagerAndroid.a) {
                        J.N.VJO(126, midiManagerAndroid.f, midiDeviceAndroid);
                    }
                }
                if (!midiManagerAndroid.a && midiManagerAndroid.c.isEmpty()) {
                    J.N.VJO(128, midiManagerAndroid.f, (MidiDeviceAndroid[]) midiManagerAndroid.b.toArray(new MidiDeviceAndroid[0]));
                    midiManagerAndroid.a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
