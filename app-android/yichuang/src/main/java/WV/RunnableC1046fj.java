package WV;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.webkit.WebChromeClient;
import java.io.IOException;
import java.io.PipedOutputStream;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1046fj implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PipedOutputStream b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC1046fj(Object obj, PipedOutputStream pipedOutputStream, int i) {
        this.a = i;
        this.c = obj;
        this.b = pipedOutputStream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.OutputStream, java.io.PipedOutputStream] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Throwable, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                C1323k00 c1323k00 = (C1323k00) ((AbstractC1073g7) this.c);
                c1323k00.getClass();
                TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.getDefaultVideoPoster", null);
                try {
                    AbstractC1009f8.a(37);
                    WebChromeClient webChromeClient = c1323k00.k;
                    if (webChromeClient != null) {
                        bitmap = webChromeClient.getDefaultVideoPoster();
                    } else {
                        bitmap = null;
                    }
                    if (bitmap == null) {
                        Bitmap decodeResource = BitmapFactory.decodeResource(c1323k00.g.getResources(), VJ.c0);
                        if (decodeResource != null) {
                            bitmap = Bitmap.createBitmap(decodeResource.getWidth(), decodeResource.getHeight(), decodeResource.getConfig());
                            bitmap.eraseColor(-7829368);
                            new Canvas(bitmap).drawBitmap(decodeResource, 0.0f, 0.0f, (Paint) null);
                        } else {
                            Log.w("cr_WebViewCallback", "Unable to retrieve default video poster from resources");
                            bitmap = Bitmap.createBitmap(new int[]{0}, 1, 1, Bitmap.Config.ARGB_8888);
                        }
                    }
                    if (i != null) {
                        i.close();
                    }
                    PipedOutputStream pipedOutputStream = this.b;
                    if (bitmap == null) {
                        try {
                            pipedOutputStream.close();
                            return;
                        } catch (IOException e) {
                            Log.e("DefaultVideoPosterRequestHandler", null, e);
                            return;
                        }
                    }
                    PostTask.c(1, new RunnableC1046fj(bitmap, pipedOutputStream, 1));
                    return;
                } catch (Throwable th) {
                    if (i != null) {
                        try {
                            i.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            default:
                ?? r1 = (Bitmap) this.c;
                ?? e2 = this.b;
                try {
                    try {
                        try {
                            r1.compress(Bitmap.CompressFormat.PNG, 100, e2);
                            e2.flush();
                            e2.close();
                        } catch (IOException e3) {
                            e2 = e3;
                            Log.e("DefaultVideoPosterRequestHandler", null, e2);
                        }
                    } catch (IOException e4) {
                        Log.e("DefaultVideoPosterRequestHandler", null, e4);
                        e2.close();
                    }
                    return;
                } catch (Throwable th2) {
                    try {
                        e2.close();
                    } catch (IOException e5) {
                        Log.e("DefaultVideoPosterRequestHandler", null, e5);
                    }
                    throw th2;
                }
        }
    }
}
