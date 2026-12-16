package org.chromium.midi;

import WV.AbstractC0721ah;
import WV.CD;
import WV.DD;
import WV.ED;
import android.media.midi.MidiDeviceInfo;
import android.media.midi.MidiManager;
import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MidiManagerAndroid {
    public boolean a;
    public final ArrayList b = new ArrayList();
    public final HashSet c = new HashSet();
    public final MidiManager d = (MidiManager) AbstractC0721ah.a.getSystemService("midi");
    public final Handler e = new Handler(ThreadUtils.c());
    public final long f;
    public boolean g;

    public MidiManagerAndroid(long j) {
        this.f = j;
    }

    public static MidiManagerAndroid create(long j) {
        return new MidiManagerAndroid(j);
    }

    public static boolean hasSystemFeatureMidi() {
        return AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.software.midi");
    }

    public final void initialize() {
        Handler handler = this.e;
        MidiManager midiManager = this.d;
        if (midiManager == null) {
            handler.post(new CD(this, 0));
            return;
        }
        try {
            midiManager.registerDeviceCallback(new DD(this), handler);
            for (MidiDeviceInfo midiDeviceInfo : midiManager.getDevices()) {
                this.c.add(midiDeviceInfo);
                midiManager.openDevice(midiDeviceInfo, new ED(this, midiDeviceInfo), handler);
            }
            handler.post(new CD(this, 1));
        } catch (Throwable th) {
            Log.e("cr_MidiManagerAndroid", "registerDeviceCallback error", th);
            handler.post(new CD(this, 0));
        }
    }

    public final synchronized void stop() {
        this.g = true;
    }
}
