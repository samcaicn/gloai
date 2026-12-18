package com.google.zxing.decoding;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.R;
import com.google.zxing.activity.CaptureActivity;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import glide.m_.c.f;
import glide.m_.c.m.c;
import glide.m_.c.s.a;
import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class CaptureActivityHandler extends Handler {
    public static final String d = CaptureActivityHandler.class.getSimpleName();
    public final CaptureActivity a;
    public final c b;
    public State c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum State {
        PREVIEW,
        SUCCESS,
        DONE
    }

    public CaptureActivityHandler(CaptureActivity captureActivity, Vector<BarcodeFormat> vector, String str) {
        this.a = captureActivity;
        c cVar = new c(captureActivity, vector, str, new a(captureActivity.e()));
        this.b = cVar;
        cVar.start();
        this.c = State.SUCCESS;
        try {
            glide.m_.c.j.c.c().j();
        } catch (Exception e) {
            e.printStackTrace();
        }
        b();
    }

    public void a() {
        this.c = State.DONE;
        glide.m_.c.j.c.c().k();
        Message.obtain(this.b.a(), R.id.quit).sendToTarget();
        try {
            this.b.join();
        } catch (InterruptedException unused) {
        }
        removeMessages(R.id.decode_succeeded);
        removeMessages(R.id.decode_failed);
    }

    public final void b() {
        if (this.c == State.SUCCESS) {
            this.c = State.PREVIEW;
            glide.m_.c.j.c.c().i(this.b.a(), R.id.decode);
            glide.m_.c.j.c.c().h(this, R.id.auto_focus);
            this.a.c();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        int i2 = R.id.auto_focus;
        if (i == i2) {
            if (this.c == State.PREVIEW) {
                glide.m_.c.j.c.c().h(this, i2);
                return;
            }
            return;
        }
        if (i == R.id.restart_preview) {
            Log.d(d, "Got restart preview message");
            b();
            return;
        }
        if (i == R.id.decode_succeeded) {
            Log.d(d, "Got decode succeeded message");
            this.c = State.SUCCESS;
            Bundle data = message.getData();
            this.a.f((f) message.obj, data == null ? null : (Bitmap) data.getParcelable("barcode_bitmap"));
            return;
        }
        if (i == R.id.decode_failed) {
            this.c = State.PREVIEW;
            glide.m_.c.j.c.c().i(this.b.a(), R.id.decode);
            return;
        }
        if (i == R.id.return_scan_result) {
            Log.d(d, "Got return scan result message");
            this.a.setResult(-1, (Intent) message.obj);
            this.a.finish();
        } else if (i == R.id.launch_product_query) {
            Log.d(d, "Got product query message");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String) message.obj));
            intent.addFlags(DownloadExpSwitchCode.BUGFIX_DOWNLOAD_RUNNABLE_POOL_ERROR);
            this.a.startActivity(intent);
        }
    }
}
