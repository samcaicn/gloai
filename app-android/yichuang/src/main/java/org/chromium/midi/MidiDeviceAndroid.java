package org.chromium.midi;

import android.media.midi.MidiDevice;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MidiDeviceAndroid {
    public final MidiDevice a;
    public final MidiInputPortAndroid[] b;
    public final MidiOutputPortAndroid[] c;
    public boolean d = true;

    public MidiDeviceAndroid(MidiDevice midiDevice) {
        this.a = midiDevice;
        this.c = new MidiOutputPortAndroid[midiDevice.getInfo().getInputPortCount()];
        int i = 0;
        int i2 = 0;
        while (true) {
            MidiOutputPortAndroid[] midiOutputPortAndroidArr = this.c;
            if (i2 >= midiOutputPortAndroidArr.length) {
                break;
            }
            midiOutputPortAndroidArr[i2] = new MidiOutputPortAndroid(midiDevice, i2);
            i2++;
        }
        this.b = new MidiInputPortAndroid[this.a.getInfo().getOutputPortCount()];
        while (true) {
            MidiInputPortAndroid[] midiInputPortAndroidArr = this.b;
            if (i < midiInputPortAndroidArr.length) {
                midiInputPortAndroidArr[i] = new MidiInputPortAndroid(midiDevice, i);
                i++;
            } else {
                return;
            }
        }
    }

    public final MidiInputPortAndroid[] getInputPorts() {
        return this.b;
    }

    public final String getManufacturer() {
        return this.a.getInfo().getProperties().getString("manufacturer");
    }

    public final MidiOutputPortAndroid[] getOutputPorts() {
        return this.c;
    }

    public final String getProduct() {
        MidiDevice midiDevice = this.a;
        String string = midiDevice.getInfo().getProperties().getString("product");
        if (string != null && !string.isEmpty()) {
            return string;
        }
        return midiDevice.getInfo().getProperties().getString("name");
    }

    public final String getVersion() {
        return this.a.getInfo().getProperties().getString("version");
    }
}
