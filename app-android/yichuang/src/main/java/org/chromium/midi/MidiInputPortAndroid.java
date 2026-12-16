package org.chromium.midi;

import WV.BD;
import android.media.midi.MidiDevice;
import android.media.midi.MidiOutputPort;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MidiInputPortAndroid {
    public MidiOutputPort a;
    public long b;
    public final MidiDevice c;
    public final int d;

    public MidiInputPortAndroid(MidiDevice midiDevice, int i) {
        this.c = midiDevice;
        this.d = i;
    }

    public final synchronized void close() {
        MidiOutputPort midiOutputPort = this.a;
        if (midiOutputPort == null) {
            return;
        }
        try {
            midiOutputPort.close();
        } catch (IOException unused) {
        }
        this.b = 0L;
        this.a = null;
    }

    public final boolean open(long j) {
        if (this.a != null) {
            return true;
        }
        MidiOutputPort openOutputPort = this.c.openOutputPort(this.d);
        this.a = openOutputPort;
        if (openOutputPort == null) {
            return false;
        }
        this.b = j;
        openOutputPort.connect(new BD(this));
        return true;
    }
}
