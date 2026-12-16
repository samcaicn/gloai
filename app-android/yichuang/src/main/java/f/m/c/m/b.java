package f.m.c.m;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.zxing.DecodeHintType;
import com.google.zxing.R;
import com.google.zxing.ReaderException;
import com.google.zxing.activity.CaptureActivity;
import f.m.c.k.i;
import java.util.Hashtable;

/* compiled from: DecodeHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b extends Handler {
    public static final String c = b.class.getSimpleName();
    public final CaptureActivity a;
    public final f.m.c.d b;

    public b(CaptureActivity captureActivity, Hashtable<DecodeHintType, Object> hashtable) {
        f.m.c.d dVar = new f.m.c.d();
        this.b = dVar;
        dVar.d(hashtable);
        this.a = captureActivity;
    }

    public final void a(byte[] bArr, int i, int i2) {
        f.m.c.f fVar;
        long currentTimeMillis = System.currentTimeMillis();
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                bArr2[(((i4 * i2) + i2) - i3) - 1] = bArr[(i3 * i) + i4];
            }
        }
        f.m.c.j.e a = f.m.c.j.c.c().a(bArr2, i2, i);
        try {
            fVar = this.b.c(new f.m.c.b(new i(a)));
            this.b.reset();
        } catch (ReaderException unused) {
            this.b.reset();
            fVar = null;
        } catch (Throwable th) {
            this.b.reset();
            throw th;
        }
        if (fVar != null) {
            long currentTimeMillis2 = System.currentTimeMillis();
            Log.d(c, "Found barcode (" + (currentTimeMillis2 - currentTimeMillis) + " ms):\n" + fVar.toString());
            Message obtain = Message.obtain(this.a.d(), R.id.decode_succeeded, fVar);
            Bundle bundle = new Bundle();
            bundle.putParcelable("barcode_bitmap", a.g());
            obtain.setData(bundle);
            obtain.sendToTarget();
            return;
        }
        Message.obtain(this.a.d(), R.id.decode_failed).sendToTarget();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == R.id.decode) {
            a((byte[]) message.obj, message.arg1, message.arg2);
        } else if (i == R.id.quit) {
            Looper.myLooper().quit();
        }
    }
}
