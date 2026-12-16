package WV;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.vision.internal.client.FrameMetadataParcel;
import com.google.android.gms.vision.text.internal.client.LineBoxParcel;
import com.google.android.gms.vision.text.internal.client.RecognitionOptions;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hU, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1161hU implements InterfaceC1637ow {
    public C1928tU a;

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
        close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object, WV.gU] */
    public final void b(C2127wb c2127wb, C1545nU c1545nU) {
        byte[] bArr;
        int i;
        int i2;
        LineBoxParcel[] lineBoxParcelArr;
        int i3;
        String sb;
        Rect rect;
        int i4;
        C1928tU c1928tU = this.a;
        if (!c1928tU.b.e()) {
            Log.e("cr_TextDetectionImpl", "TextDetector is not operational");
            c1545nU.a(new C1226iU[0]);
            return;
        }
        C0730aq b = AbstractC2255yb.b(c2127wb);
        if (b == null) {
            Log.e("cr_TextDetectionImpl", "Error converting Mojom Bitmap to Frame");
            c1545nU.a(new C1226iU[0]);
            return;
        }
        Rect rect2 = new Rect();
        RecognitionOptions recognitionOptions = new RecognitionOptions(rect2);
        FrameMetadataParcel a = WY.a(b);
        Bitmap bitmap = b.b;
        C0664Zp c0664Zp = b.a;
        if (bitmap == null) {
            ByteBuffer a2 = b.a();
            int i5 = a.a;
            int i6 = a.b;
            if (a2.hasArray() && a2.arrayOffset() == 0) {
                bArr = a2.array();
            } else {
                byte[] bArr2 = new byte[a2.capacity()];
                a2.get(bArr2);
                bArr = bArr2;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new YuvImage(bArr, -1, i5, i6, null).compressToJpeg(new Rect(0, 0, i5, i6), 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            bitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        }
        Bitmap bitmap2 = bitmap;
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        if (a.e != 0) {
            Matrix matrix = new Matrix();
            int i7 = a.e;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 == 3) {
                            i4 = 270;
                        } else {
                            throw new IllegalArgumentException("Unsupported rotation degree.");
                        }
                    } else {
                        i4 = 180;
                    }
                } else {
                    i4 = 90;
                }
            } else {
                i4 = 0;
            }
            matrix.postRotate(i4);
            i = 2;
            i2 = 3;
            bitmap2 = Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix, false);
        } else {
            i = 2;
            i2 = 3;
        }
        int i8 = a.e;
        if (i8 == 1 || i8 == i2) {
            a.a = height;
            a.b = width;
        }
        if (!rect2.isEmpty()) {
            int i9 = c0664Zp.a;
            int i10 = c0664Zp.b;
            int i11 = a.e;
            if (i11 != 1) {
                if (i11 != i) {
                    if (i11 != i2) {
                        rect = rect2;
                    } else {
                        rect = new Rect(rect2.top, i9 - rect2.right, rect2.bottom, i9 - rect2.left);
                    }
                } else {
                    rect = new Rect(i9 - rect2.right, i10 - rect2.bottom, i9 - rect2.left, i10 - rect2.top);
                }
            } else {
                rect = new Rect(i10 - rect2.bottom, rect2.left, i10 - rect2.top, rect2.right);
            }
            rect2.set(rect);
        }
        a.e = 0;
        C1864sU c1864sU = c1928tU.b;
        if (!c1864sU.e()) {
            lineBoxParcelArr = new LineBoxParcel[0];
        } else {
            try {
                ObjectWrapper objectWrapper = new ObjectWrapper(bitmap2);
                C2210xu c2210xu = (C2210xu) ((InterfaceC2338zu) c1864sU.d());
                Parcel n = c2210xu.n();
                AbstractC0367Oe.c(n, objectWrapper);
                AbstractC0367Oe.b(n, a);
                AbstractC0367Oe.b(n, recognitionOptions);
                Parcel t = c2210xu.t(n, i2);
                LineBoxParcel[] lineBoxParcelArr2 = (LineBoxParcel[]) t.createTypedArray(LineBoxParcel.CREATOR);
                t.recycle();
                lineBoxParcelArr = lineBoxParcelArr2;
            } catch (RemoteException e) {
                Log.e("TextNativeHandle", "Error calling native text recognizer", e);
                lineBoxParcelArr = new LineBoxParcel[0];
            }
        }
        SparseArray sparseArray = new SparseArray();
        for (LineBoxParcel lineBoxParcel : lineBoxParcelArr) {
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(lineBoxParcel.j);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.append(lineBoxParcel.j, sparseArray2);
            }
            sparseArray2.append(lineBoxParcel.k, lineBoxParcel);
        }
        SparseArray sparseArray3 = new SparseArray(sparseArray.size());
        for (int i12 = 0; i12 < sparseArray.size(); i12++) {
            int keyAt = sparseArray.keyAt(i12);
            SparseArray sparseArray4 = (SparseArray) sparseArray.valueAt(i12);
            ?? obj = new Object();
            obj.a = new LineBoxParcel[sparseArray4.size()];
            int i13 = 0;
            while (true) {
                LineBoxParcel[] lineBoxParcelArr3 = obj.a;
                if (i13 < lineBoxParcelArr3.length) {
                    lineBoxParcelArr3[i13] = (LineBoxParcel) sparseArray4.valueAt(i13);
                    i13++;
                }
            }
            sparseArray3.append(keyAt, obj);
        }
        C1226iU[] c1226iUArr = new C1226iU[sparseArray3.size()];
        for (int i14 = 0; i14 < sparseArray3.size(); i14++) {
            c1226iUArr[i14] = new AbstractC1925tR(32);
            C1096gU c1096gU = (C1096gU) sparseArray3.valueAt(i14);
            C1226iU c1226iU = c1226iUArr[i14];
            LineBoxParcel[] lineBoxParcelArr4 = c1096gU.a;
            if (lineBoxParcelArr4.length == 0) {
                sb = "";
                i3 = 0;
            } else {
                i3 = 0;
                StringBuilder sb2 = new StringBuilder(lineBoxParcelArr4[0].e);
                for (int i15 = 1; i15 < lineBoxParcelArr4.length; i15++) {
                    sb2.append("\n");
                    sb2.append(lineBoxParcelArr4[i15].e);
                }
                sb = sb2.toString();
            }
            c1226iU.b = sb;
            if (c1096gU.c == null) {
                Point[] a3 = c1096gU.a();
                int length = a3.length;
                int i16 = Integer.MAX_VALUE;
                int i17 = Integer.MIN_VALUE;
                int i18 = Integer.MIN_VALUE;
                int i19 = Integer.MAX_VALUE;
                for (int i20 = i3; i20 < length; i20++) {
                    Point point = a3[i20];
                    i19 = Math.min(i19, point.x);
                    i17 = Math.max(i17, point.x);
                    i16 = Math.min(i16, point.y);
                    i18 = Math.max(i18, point.y);
                }
                c1096gU.c = new Rect(i19, i16, i17, i18);
            }
            Rect rect3 = c1096gU.c;
            c1226iUArr[i14].c = new C1918tK();
            C1918tK c1918tK = c1226iUArr[i14].c;
            c1918tK.b = rect3.left;
            c1918tK.c = rect3.top;
            c1918tK.d = rect3.width();
            c1226iUArr[i14].c.e = rect3.height();
            Point[] a4 = c1096gU.a();
            c1226iUArr[i14].d = new C1788rI[a4.length];
            for (int i21 = i3; i21 < a4.length; i21++) {
                c1226iUArr[i14].d[i21] = new C1788rI();
                C1788rI c1788rI = c1226iUArr[i14].d[i21];
                Point point2 = a4[i21];
                c1788rI.b = point2.x;
                c1788rI.c = point2.y;
            }
        }
        c1545nU.a(c1226iUArr);
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C1928tU c1928tU = this.a;
        synchronized (c1928tU.a) {
        }
        c1928tU.b.b();
    }
}
