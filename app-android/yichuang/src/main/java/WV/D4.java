package WV;

import android.content.IntentFilter;
import android.media.AudioManager;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class D4 extends AbstractC2286z4 {
    public int d;
    public boolean e;
    public boolean[] f;
    public C4 g;

    @Override // WV.AbstractC2286z4
    public final void a() {
        this.b.b();
        if (this.e) {
            AbstractC0721ah.a.unregisterReceiver(this.g);
            this.g = null;
        }
    }

    @Override // WV.AbstractC2286z4
    public final boolean[] b() {
        boolean[] zArr = (boolean[]) this.f.clone();
        if (zArr[1]) {
            zArr[4] = false;
            zArr[2] = false;
            return zArr;
        }
        if (zArr[4]) {
            zArr[2] = false;
        }
        return zArr;
    }

    @Override // WV.AbstractC2286z4
    public final void c() {
        boolean z;
        if (AbstractC0721ah.a.checkSelfPermission("android.permission.BLUETOOTH") == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.b.e(z);
        if (this.e) {
            IntentFilter intentFilter = new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            C4 c4 = new C4(this);
            this.g = c4;
            AbstractC0721ah.c(AbstractC0721ah.a, c4, intentFilter);
        }
    }

    @Override // WV.AbstractC2286z4
    public final boolean d() {
        return this.c.isBluetoothScoOn();
    }

    @Override // WV.AbstractC2286z4
    public final boolean e() {
        return this.c.isSpeakerphoneOn();
    }

    @Override // WV.AbstractC2286z4
    public final void g(int i) {
        int i2;
        if (i == 3) {
            if (this.e && (i2 = this.d) != 1 && i2 != 2) {
                AudioManager audioManager = this.c;
                if (audioManager.isBluetoothScoOn()) {
                    this.d = 1;
                } else {
                    this.d = 2;
                    audioManager.startBluetoothSco();
                }
            }
        } else {
            k();
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            Log.e("cr_media", "Invalid audio device selection");
                            return;
                        } else {
                            j(false);
                            return;
                        }
                    }
                    return;
                }
                j(false);
                return;
            }
            j(false);
            return;
        }
        j(true);
    }

    @Override // WV.AbstractC2286z4
    public final void h(boolean z) {
        if (!z) {
            k();
            C2222y4 c2222y4 = this.a;
            synchronized (c2222y4.a) {
                c2222y4.b = -1;
            }
        }
    }

    @Override // WV.AbstractC2286z4
    public final void i(int i, boolean z) {
        this.f[i] = z;
    }

    @Override // WV.AbstractC2286z4
    public final void j(boolean z) {
        AudioManager audioManager = this.c;
        if (audioManager.isSpeakerphoneOn() == z) {
            return;
        }
        audioManager.setSpeakerphoneOn(z);
    }

    public final void k() {
        if (this.e) {
            int i = this.d;
            if (i != 1 && i != 2) {
                return;
            }
            AudioManager audioManager = this.c;
            if (!audioManager.isBluetoothScoOn()) {
                Log.e("cr_media", "Unable to stop BT SCO since it is already disabled");
                this.d = 0;
            } else {
                this.d = 3;
                audioManager.stopBluetoothSco();
            }
        }
    }
}
