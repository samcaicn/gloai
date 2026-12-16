package org.chromium.midi;

import android.media.midi.MidiDevice;
import android.media.midi.MidiInputPort;
import android.util.Log;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MidiOutputPortAndroid {
    public MidiInputPort a;
    public final MidiDevice b;
    public final int c;

    public MidiOutputPortAndroid(MidiDevice midiDevice, int i) {
        this.b = midiDevice;
        this.c = i;
    }

    public final void close() {
        MidiInputPort midiInputPort = this.a;
        if (midiInputPort == null) {
            return;
        }
        try {
            midiInputPort.close();
        } catch (IOException unused) {
        }
        this.a = null;
    }

    public final boolean open() {
        if (this.a != null) {
            return true;
        }
        MidiInputPort openInputPort = this.b.openInputPort(this.c);
        this.a = openInputPort;
        if (openInputPort != null) {
            return true;
        }
        return false;
    }

    public final void send(byte[] bArr) {
        MidiInputPort midiInputPort = this.a;
        if (midiInputPort != null) {
            try {
                midiInputPort.send(bArr, 0, bArr.length);
            } catch (IOException e) {
                Log.e("cr_midi", "MidiOutputPortAndroid.send: ".concat(String.valueOf(e)));
            }
        }
    }
}
