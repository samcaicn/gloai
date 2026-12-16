package WV;

import android.media.Image;
import android.media.ImageReader;
import android.util.Log;
import java.nio.ByteBuffer;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1357kY implements ImageReader.OnImageAvailableListener {
    public final long a;
    public final /* synthetic */ C1996uY b;

    public C1357kY(C1996uY c1996uY, long j) {
        this.b = c1996uY;
        this.a = j;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        byte[] bArr;
        long j = this.a;
        C1996uY c1996uY = this.b;
        TraceEvent.h("VideoCaptureCamera2.java", "CrPhotoReaderListener.onImageAvailable");
        try {
            Image acquireLatestImage = imageReader.acquireLatestImage();
            try {
                if (acquireLatestImage != null) {
                    if (acquireLatestImage.getFormat() == 256) {
                        try {
                            bArr = acquireLatestImage.getPlanes()[0].getBuffer().array();
                        } catch (UnsupportedOperationException unused) {
                            ByteBuffer buffer = acquireLatestImage.getPlanes()[0].getBuffer();
                            byte[] bArr2 = new byte[buffer.remaining()];
                            buffer.get(bArr2);
                            bArr = bArr2;
                        }
                        synchronized (c1996uY.f) {
                            long j2 = c1996uY.e;
                            if (j2 != 0) {
                                J.N.VJJOO(4, j2, j, c1996uY, bArr);
                            }
                        }
                        acquireLatestImage.close();
                        C1996uY.k(c1996uY, 73);
                        return;
                    }
                    Log.e("cr_VideoCapture", "Unexpected image format: " + acquireLatestImage.getFormat());
                    throw new IllegalStateException();
                }
                throw new IllegalStateException();
            } finally {
            }
        } catch (IllegalStateException unused2) {
            c1996uY.f(j);
        }
    }
}
