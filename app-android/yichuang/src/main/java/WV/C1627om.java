package WV;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.media.FaceDetector;
import android.util.Log;
import org.chromium.base.task.PostTask;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.om, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1627om implements InterfaceC1499mm {
    public final int a;

    public C1627om(C0090Dm c0090Dm) {
        this.a = Math.min(c0090Dm.b, 32);
    }

    @Override // WV.InterfaceC1499mm
    public final void M(C2127wb c2127wb, final C2330zm c2330zm) {
        Bitmap bitmap;
        Bitmap a = AbstractC2255yb.a(c2127wb);
        if (a == null) {
            Log.e("cr_FaceDetectionImpl", "Error converting Mojom Bitmap to Android Bitmap");
            c2330zm.a(new C2074vm[0]);
            return;
        }
        C2191xb c2191xb = c2127wb.b;
        int i = c2191xb.c;
        final int i2 = (i % 2) + i;
        final int i3 = c2191xb.d;
        if (i2 != i) {
            Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            new Canvas(createBitmap).drawBitmap(a, 0.0f, 0.0f, (Paint) null);
            bitmap = createBitmap;
        } else {
            bitmap = a;
        }
        int[] iArr = new int[i2 * i3];
        bitmap.getPixels(iArr, 0, i2, 0, 0, i2, i3);
        final Bitmap createBitmap2 = Bitmap.createBitmap(iArr, i2, i3, Bitmap.Config.RGB_565);
        PostTask.c(1, new Runnable() { // from class: WV.nm
            @Override // java.lang.Runnable
            public final void run() {
                C1627om c1627om = C1627om.this;
                c1627om.getClass();
                int i4 = i2;
                int i5 = i3;
                int i6 = c1627om.a;
                FaceDetector faceDetector = new FaceDetector(i4, i5, i6);
                FaceDetector.Face[] faceArr = new FaceDetector.Face[i6];
                int findFaces = faceDetector.findFaces(createBitmap2, faceArr);
                C2074vm[] c2074vmArr = new C2074vm[findFaces];
                for (int i7 = 0; i7 < findFaces; i7++) {
                    c2074vmArr[i7] = new C2074vm();
                    FaceDetector.Face face = faceArr[i7];
                    PointF pointF = new PointF();
                    face.getMidPoint(pointF);
                    float eyesDistance = face.eyesDistance();
                    c2074vmArr[i7].b = new C1918tK();
                    C2074vm c2074vm = c2074vmArr[i7];
                    C1918tK c1918tK = c2074vm.b;
                    c1918tK.b = pointF.x - eyesDistance;
                    c1918tK.c = pointF.y - eyesDistance;
                    float f = eyesDistance * 2.0f;
                    c1918tK.d = f;
                    c1918tK.e = f;
                    c2074vm.c = new C2278yy[0];
                }
                c2330zm.a(c2074vmArr);
            }
        });
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
