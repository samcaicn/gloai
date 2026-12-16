package WV;

import android.media.Image;
import android.media.ImageReader;
import android.util.Log;
import java.nio.ByteBuffer;
import org.chromium.media.VideoCapture;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1485mY implements ImageReader.OnImageAvailableListener {
    public final /* synthetic */ C1996uY a;

    public C1485mY(C1996uY c1996uY) {
        this.a = c1996uY;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        try {
            Image acquireLatestImage = imageReader.acquireLatestImage();
            try {
                if (acquireLatestImage == null) {
                    VideoCapture videoCapture = this.a;
                    videoCapture.h(videoCapture, 9);
                    if (acquireLatestImage == null) {
                        return;
                    }
                } else if (acquireLatestImage.getFormat() == 35 && acquireLatestImage.getPlanes().length == 3) {
                    if (imageReader.getWidth() == acquireLatestImage.getWidth() && imageReader.getHeight() == acquireLatestImage.getHeight()) {
                        C1996uY c1996uY = this.a;
                        ByteBuffer buffer = acquireLatestImage.getPlanes()[0].getBuffer();
                        int rowStride = acquireLatestImage.getPlanes()[0].getRowStride();
                        ByteBuffer buffer2 = acquireLatestImage.getPlanes()[1].getBuffer();
                        ByteBuffer buffer3 = acquireLatestImage.getPlanes()[2].getBuffer();
                        int rowStride2 = acquireLatestImage.getPlanes()[1].getRowStride();
                        int pixelStride = acquireLatestImage.getPlanes()[1].getPixelStride();
                        int width = acquireLatestImage.getWidth();
                        int height = acquireLatestImage.getHeight();
                        int c = this.a.c();
                        long timestamp = acquireLatestImage.getTimestamp();
                        synchronized (c1996uY.f) {
                            long j = c1996uY.e;
                            if (j != 0) {
                                J.N.VIIIIIIJJOOOO(0, rowStride, rowStride2, pixelStride, width, height, c, j, timestamp, c1996uY, buffer, buffer2, buffer3);
                            }
                        }
                    } else {
                        VideoCapture videoCapture2 = this.a;
                        videoCapture2.g(videoCapture2, 72, "ImageReader size (" + imageReader.getWidth() + "x" + imageReader.getHeight() + ") did not match Image size (" + acquireLatestImage.getWidth() + "x" + acquireLatestImage.getHeight() + ")");
                        throw new IllegalStateException();
                    }
                } else {
                    VideoCapture videoCapture3 = this.a;
                    videoCapture3.g(videoCapture3, 71, "Unexpected image format: " + acquireLatestImage.getFormat() + " or #planes: " + acquireLatestImage.getPlanes().length);
                    throw new IllegalStateException();
                }
                acquireLatestImage.close();
            } catch (Throwable th) {
                if (acquireLatestImage != null) {
                    try {
                        acquireLatestImage.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            Log.e("cr_VideoCapture", "acquireLatestImage():", e);
        }
    }
}
