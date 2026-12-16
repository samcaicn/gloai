package WV;

import android.app.Activity;
import android.nfc.FormatException;
import android.nfc.NdefMessage;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.nfc.TagLostException;
import android.os.Process;
import android.os.Vibrator;
import android.util.Log;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.chromium.base.task.PostTask;
import org.chromium.device.nfc.InvalidNdefMessageException;
import org.chromium.device.nfc.NfcDelegate;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1466mF implements InterfaceC1637ow {
    public final int a;
    public final NfcDelegate b;
    public KL c;
    public final NfcManager d;
    public final NfcAdapter e;
    public Activity f;
    public final boolean g;
    public C1402lF i;
    public C1338kF j;
    public C1274jF k;
    public C2105wF l;
    public C0951eF m;
    public final Vibrator o;
    public final ArrayList n = new ArrayList();
    public long p = -1;
    public boolean h = false;

    public C1466mF(int i, NfcDelegate nfcDelegate, C0022Aw c0022Aw) {
        this.a = i;
        this.b = nfcDelegate;
        if (c0022Aw != null) {
            ZC q = c0022Aw.a.q();
            KL kl = new KL(q);
            CoreImpl B = q.B();
            kl.a.e = this;
            kl.b = new AbstractC1573nw(B, this);
            kl.a();
            this.c = kl;
        }
        boolean z = AbstractC0721ah.a.checkPermission("android.permission.NFC", Process.myPid(), Process.myUid()) == 0;
        this.g = z;
        nfcDelegate.b(i, new C1211iF(this));
        if (!z) {
            Log.w("cr_NfcImpl", "NFC operations are not permitted.");
            this.e = null;
            this.d = null;
        } else {
            NfcManager nfcManager = (NfcManager) AbstractC0721ah.a.getSystemService("nfc");
            this.d = nfcManager;
            if (nfcManager == null) {
                Log.w("cr_NfcImpl", "NFC is not supported.");
                this.e = null;
            } else {
                this.e = nfcManager.getDefaultAdapter();
            }
        }
        this.o = (Vibrator) AbstractC0721ah.a.getSystemService("vibrator");
    }

    public static C1593oE h(int i, String str) {
        C1593oE c1593oE = new C1593oE();
        c1593oE.b = i;
        c1593oE.c = str;
        return c1593oE;
    }

    public final void b() {
        C1593oE h = h(4, "The make read-only operation is cancelled.");
        C1274jF c1274jF = this.k;
        if (c1274jF == null) {
            return;
        }
        c1274jF.a.a(h);
        this.k = null;
        k();
    }

    public final void c() {
        C1593oE h = h(4, "The push operation is cancelled.");
        C1338kF c1338kF = this.j;
        if (c1338kF == null) {
            return;
        }
        c1338kF.c.a(h);
        this.j = null;
        k();
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.a(this.a);
        i();
    }

    public final C1593oE e() {
        NfcAdapter nfcAdapter;
        if (this.g && this.f != null) {
            if (this.d != null && (nfcAdapter = this.e) != null) {
                if (!nfcAdapter.isEnabled()) {
                    return h(2, "NFC setting is disabled.");
                }
                return null;
            }
            return h(1, "NFC is not supported.");
        }
        return h(0, "The operation is not allowed.");
    }

    public final void i() {
        NfcAdapter nfcAdapter;
        if (this.i != null) {
            this.i = null;
            Activity activity = this.f;
            if (activity != null && (nfcAdapter = this.e) != null && !activity.isDestroyed()) {
                nfcAdapter.disableReaderMode(this.f);
            }
        }
    }

    public final void k() {
        if (n()) {
            return;
        }
        PostTask.b(0, new Runnable() { // from class: WV.hF
            @Override // java.lang.Runnable
            public final void run() {
                C1466mF c1466mF = C1466mF.this;
                if (!c1466mF.n()) {
                    c1466mF.i();
                }
            }
        }, 500L);
    }

    public final void m() {
        NfcAdapter nfcAdapter;
        if (this.i == null && this.f != null && (nfcAdapter = this.e) != null && n()) {
            C1402lF c1402lF = new C1402lF(this);
            this.i = c1402lF;
            nfcAdapter.enableReaderMode(this.f, c1402lF, 271, null);
        }
    }

    public final boolean n() {
        if (this.j == null && this.k == null && this.n.size() == 0) {
            return false;
        }
        return true;
    }

    public final void s(DF df) {
        C1593oE e = e();
        if (e != null) {
            df.a(e);
            return;
        }
        if (this.h) {
            df.a(h(4, "Cannot make read-only because NFC operations are suspended."));
        }
        C1274jF c1274jF = this.k;
        if (c1274jF != null) {
            c1274jF.a.a(h(4, "Make read-only is cancelled due to a new make read-only request."));
        }
        this.k = new C1274jF(df);
        m();
        w();
    }

    public final void t(C1593oE c1593oE) {
        if (this.n.size() != 0) {
            this.m.c(c1593oE);
        }
    }

    public final void w() {
        boolean z;
        C2105wF c2105wF = this.l;
        if (c2105wF != null && this.k != null) {
            try {
                c2105wF.a();
                z = false;
            } catch (IOException | SecurityException unused) {
                z = c2105wF.c;
            }
            if (z) {
                this.l = null;
                return;
            }
            try {
                this.l.a();
                if (this.l.b.b()) {
                    C1274jF c1274jF = this.k;
                    if (c1274jF != null) {
                        c1274jF.a.a(null);
                        this.k = null;
                        k();
                        return;
                    }
                    return;
                }
                Log.w("cr_NfcImpl", "Cannot make NFC tag read-only. The tag cannot be made read-only");
                C1593oE h = h(1, "Failed to make read-only because the tag cannot be made read-only");
                C1274jF c1274jF2 = this.k;
                if (c1274jF2 != null) {
                    c1274jF2.a.a(h);
                    this.k = null;
                    k();
                }
                this.l = null;
            } catch (TagLostException e) {
                Log.w("cr_NfcImpl", "Cannot make NFC tag read-only. Tag is lost: " + e.getMessage());
                C1593oE h2 = h(5, "Failed to make read-only because the tag is lost: " + e.getMessage());
                C1274jF c1274jF3 = this.k;
                if (c1274jF3 != null) {
                    c1274jF3.a.a(h2);
                    this.k = null;
                    k();
                }
                this.l = null;
            } catch (IOException | SecurityException e2) {
                Log.w("cr_NfcImpl", "Cannot make NFC tag read-only: " + e2.getMessage());
                C1593oE h3 = h(5, "Failed to make read-only due to an IO error: " + e2.getMessage());
                C1274jF c1274jF4 = this.k;
                if (c1274jF4 != null) {
                    c1274jF4.a.a(h3);
                    this.k = null;
                    k();
                }
                this.l = null;
            }
        }
    }

    public final void x() {
        boolean z;
        C2105wF c2105wF = this.l;
        if (c2105wF != null && this.j != null) {
            try {
                c2105wF.a();
                z = false;
            } catch (IOException | SecurityException unused) {
                z = c2105wF.c;
            }
            if (z) {
                this.l = null;
                return;
            }
            try {
                this.l.a();
                if (!this.j.b.b && !this.l.b.a()) {
                    Log.w("cr_NfcImpl", "Cannot overwrite the NFC tag due to existing data on it.");
                    C1593oE h = h(0, "NDEFWriteOptions#overwrite does not allow overwrite.");
                    C1338kF c1338kF = this.j;
                    if (c1338kF != null) {
                        c1338kF.c.a(h);
                        this.j = null;
                        k();
                    }
                    this.l = null;
                    return;
                }
                this.l.b.d(AbstractC1721qE.f(this.j.a));
                C1338kF c1338kF2 = this.j;
                if (c1338kF2 != null) {
                    c1338kF2.c.a(null);
                    this.j = null;
                    k();
                }
            } catch (FormatException | IOException | IllegalStateException | SecurityException e) {
                Log.w("cr_NfcImpl", "Cannot write data to NFC tag: " + e.getMessage());
                C1593oE h2 = h(5, "Failed to write due to an IO error: " + e.getMessage());
                C1338kF c1338kF3 = this.j;
                if (c1338kF3 != null) {
                    c1338kF3.c.a(h2);
                    this.j = null;
                    k();
                }
                this.l = null;
            } catch (TagLostException e2) {
                Log.w("cr_NfcImpl", "Cannot write data to NFC tag. Tag is lost: " + e2.getMessage());
                C1593oE h3 = h(5, "Failed to write because the tag is lost: " + e2.getMessage());
                C1338kF c1338kF4 = this.j;
                if (c1338kF4 != null) {
                    c1338kF4.c.a(h3);
                    this.j = null;
                    k();
                }
                this.l = null;
            } catch (InvalidNdefMessageException unused2) {
                Log.w("cr_NfcImpl", "Cannot write data to NFC tag. Invalid NdefMessage.");
                C1593oE h4 = h(3, "Cannot push the message because it's invalid.");
                C1338kF c1338kF5 = this.j;
                if (c1338kF5 != null) {
                    c1338kF5.c.a(h4);
                    this.j = null;
                    k();
                }
                this.l = null;
            }
        }
    }

    public final void y() {
        boolean z;
        if (this.l != null && this.m != null) {
            ArrayList arrayList = this.n;
            if (arrayList.size() != 0 && !this.h) {
                C2105wF c2105wF = this.l;
                c2105wF.getClass();
                try {
                    c2105wF.a();
                    z = false;
                } catch (IOException | SecurityException unused) {
                    z = c2105wF.c;
                }
                if (z) {
                    this.l = null;
                    return;
                }
                try {
                    this.l.a();
                    NdefMessage c = this.l.b.c();
                    if (c == null) {
                        C1657pE c1657pE = new C1657pE();
                        c1657pE.b = new C1784rE[0];
                        if (arrayList.size() != 0) {
                            this.m.e(AbstractC0719af.a(arrayList), this.l.d, c1657pE);
                        }
                    } else {
                        C1657pE e = AbstractC1721qE.e(c);
                        if (arrayList.size() != 0) {
                            this.m.e(AbstractC0719af.a(arrayList), this.l.d, e);
                        }
                    }
                } catch (FormatException | IOException | IllegalStateException | SecurityException e2) {
                    Log.w("cr_NfcImpl", "Cannot read data from NFC tag. IO_ERROR: " + e2.getMessage());
                    t(h(5, "Failed to read due to an IO error: " + e2.getMessage()));
                } catch (TagLostException e3) {
                    Log.w("cr_NfcImpl", "Cannot read data from NFC tag. Tag is lost: " + e3.getMessage());
                    t(h(5, "Failed to read because the tag is lost: " + e3.getMessage()));
                } catch (UnsupportedEncodingException e4) {
                    Log.w("cr_NfcImpl", "Cannot read data from NFC tag. Cannot convert to NdefMessage:" + e4.getMessage());
                    t(h(3, "Failed to decode the NdefMessage read from the tag: " + e4.getMessage()));
                }
            }
        }
    }

    public final void z(C1657pE c1657pE, C1848sE c1848sE, DF df) {
        C1784rE[] c1784rEArr;
        C1593oE e = e();
        if (e != null) {
            df.a(e);
            return;
        }
        if (this.h) {
            df.a(h(4, "Cannot push the message because NFC operations are suspended."));
        }
        if (c1657pE != null && (c1784rEArr = c1657pE.b) != null && c1784rEArr.length != 0) {
            int i = 0;
            while (true) {
                C1784rE[] c1784rEArr2 = c1657pE.b;
                if (i < c1784rEArr2.length) {
                    C1784rE c1784rE = c1784rEArr2[i];
                    if (c1784rE == null) {
                        break;
                    }
                    if (!c1784rE.c.equals("empty")) {
                        if (c1784rE.h == null) {
                            break;
                        }
                        if (c1784rE.c.equals("mime")) {
                            String str = c1784rE.d;
                            if (str == null || str.isEmpty()) {
                                break;
                            }
                        } else if (c1784rE.d != null) {
                            break;
                        }
                    }
                    i++;
                } else {
                    C1338kF c1338kF = this.j;
                    if (c1338kF != null) {
                        c1338kF.c.a(h(4, "Push is cancelled due to a new push request."));
                    }
                    this.j = new C1338kF(c1657pE, c1848sE, df);
                    m();
                    x();
                    return;
                }
            }
        }
        df.a(h(3, "Cannot push the message because it's invalid."));
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
