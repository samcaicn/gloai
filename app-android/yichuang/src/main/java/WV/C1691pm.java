package WV;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.vision.face.internal.client.FaceSettingsParcel;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1691pm implements InterfaceC1499mm {
    public final int a;
    public final boolean b;
    public final C0064Cm c;

    public C1691pm(C0090Dm c0090Dm) {
        boolean z;
        int i;
        boolean z2;
        Context context = AbstractC0721ah.a;
        int min = Math.min(c0090Dm.b, 32);
        this.a = min;
        boolean z3 = c0090Dm.c;
        this.b = z3;
        int i2 = !z3 ? 1 : 0;
        boolean z4 = false;
        if (!z3 && i2 != 1 && i2 != 2) {
            try {
                throw new IllegalArgumentException("Invalid mode: " + i2);
            } catch (IllegalArgumentException e) {
                Log.e("cr_FaceDetectionImpl", "Unexpected exception ".concat(String.valueOf(e)));
                z = false;
                i = 0;
                i2 = 0;
            }
        } else {
            if (min == 1) {
                z = true;
            } else {
                z = false;
            }
            i = 1;
        }
        FaceSettingsParcel faceSettingsParcel = new FaceSettingsParcel();
        faceSettingsParcel.a = i2;
        faceSettingsParcel.b = i;
        faceSettingsParcel.c = 0;
        faceSettingsParcel.d = z;
        faceSettingsParcel.e = true;
        faceSettingsParcel.f = -1.0f;
        if (i2 != 2 && i == 2) {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z2 = false;
        } else {
            z2 = true;
        }
        if (faceSettingsParcel.b == 2 && faceSettingsParcel.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z2;
        }
        if (z4) {
            this.c = new C0064Cm(new C0116Em(context, faceSettingsParcel));
            return;
        }
        throw new IllegalArgumentException("Invalid build options");
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, WV.tR, WV.yy] */
    @Override // WV.InterfaceC1499mm
    public final void M(C2127wb c2127wb, C2330zm c2330zm) {
        C0730aq c0730aq;
        int i;
        ByteBuffer a;
        C1435lm[] g;
        int i2;
        int i3;
        int min;
        int i4;
        int min2;
        int min3;
        if (!this.c.c.e()) {
            Log.e("cr_FaceDetectionImpl", "FaceDetector is not operational");
            C0090Dm c0090Dm = new C0090Dm();
            c0090Dm.c = this.b;
            c0090Dm.b = this.a;
            new C1627om(c0090Dm).M(c2127wb, c2330zm);
            return;
        }
        C0730aq b = AbstractC2255yb.b(c2127wb);
        int i5 = 0;
        if (b == null) {
            Log.e("cr_FaceDetectionImpl", "Error converting Mojom Bitmap to Frame");
            c2330zm.a(new C2074vm[0]);
            return;
        }
        C0064Cm c0064Cm = this.c;
        c0064Cm.getClass();
        Bitmap bitmap = b.b;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i6 = width * height;
            int[] iArr = new int[i6];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            a = ByteBuffer.allocateDirect((((int) Math.ceil(height / 2.0d)) * 2 * ((int) Math.ceil(width / 2.0d))) + i6);
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < height; i9++) {
                int i10 = i5;
                while (i10 < width) {
                    int i11 = iArr[i8];
                    int i12 = (16711680 & i11) >> 16;
                    int i13 = (i11 & 65280) >> 8;
                    int i14 = i5;
                    int i15 = i11 & 255;
                    int i16 = ((((i15 * 25) + ((i13 * 129) + (i12 * 66))) + 128) >> 8) + 16;
                    C0730aq c0730aq2 = b;
                    int i17 = ((((i15 * 112) + ((i12 * (-38)) - (i13 * 74))) + 128) >> 8) + 128;
                    int i18 = (((((i12 * 112) - (i13 * 94)) - (i15 * 18)) + 128) >> 8) + 128;
                    int i19 = i7 + 1;
                    if (i16 < 0) {
                        min = i14;
                    } else {
                        min = Math.min(255, i16);
                    }
                    a.put(i7, (byte) min);
                    if (i9 % 2 == 0 && i8 % 2 == 0) {
                        int i20 = i6 + 1;
                        if (i18 < 0) {
                            min2 = i14;
                            i4 = 255;
                        } else {
                            i4 = 255;
                            min2 = Math.min(255, i18);
                        }
                        a.put(i6, (byte) min2);
                        i6 += 2;
                        if (i17 < 0) {
                            min3 = i14;
                        } else {
                            min3 = Math.min(i4, i17);
                        }
                        a.put(i20, (byte) min3);
                    }
                    i8++;
                    i10++;
                    i5 = i14;
                    i7 = i19;
                    b = c0730aq2;
                }
            }
            c0730aq = b;
            i = i5;
        } else {
            c0730aq = b;
            i = 0;
            a = c0730aq.a();
        }
        synchronized (c0064Cm.d) {
            if (c0064Cm.e) {
                g = c0064Cm.c.g(a, WY.a(c0730aq));
            } else {
                throw new IllegalStateException("Cannot use detector after release()");
            }
        }
        HashSet hashSet = new HashSet();
        SparseArray sparseArray = new SparseArray(g.length);
        int length = g.length;
        int i21 = i;
        int i22 = i21;
        while (i21 < length) {
            C1435lm c1435lm = g[i21];
            int i23 = c1435lm.a;
            i22 = Math.max(i22, i23);
            if (hashSet.contains(Integer.valueOf(i23))) {
                i23 = i22 + 1;
                i22 = i23;
            }
            hashSet.add(Integer.valueOf(i23));
            C1380kv c1380kv = c0064Cm.b;
            c1380kv.getClass();
            synchronized (C1380kv.c) {
                try {
                    i3 = c1380kv.a.get(i23, -1);
                    if (i3 == -1) {
                        i3 = C1380kv.d;
                        C1380kv.d = i3 + 1;
                        c1380kv.a.append(i23, i3);
                        c1380kv.b.append(i3, i23);
                    }
                } finally {
                }
            }
            sparseArray.append(i3, c1435lm);
            i21++;
        }
        C2074vm[] c2074vmArr = new C2074vm[sparseArray.size()];
        for (int i24 = i; i24 < sparseArray.size(); i24++) {
            c2074vmArr[i24] = new C2074vm();
            C1435lm c1435lm2 = (C1435lm) sparseArray.valueAt(i24);
            c1435lm2.getClass();
            PointF pointF = c1435lm2.b;
            PointF pointF2 = new PointF(pointF.x - (c1435lm2.c / 2.0f), pointF.y - (c1435lm2.d / 2.0f));
            c2074vmArr[i24].b = new C1918tK();
            C1918tK c1918tK = c2074vmArr[i24].b;
            c1918tK.b = pointF2.x;
            c1918tK.c = pointF2.y;
            c1918tK.d = c1435lm2.c;
            c1918tK.e = c1435lm2.d;
            List list = c1435lm2.e;
            ArrayList arrayList = new ArrayList(list.size());
            int i25 = i;
            while (i25 < list.size()) {
                C2342zy c2342zy = (C2342zy) list.get(i25);
                int i26 = c2342zy.b;
                if (i26 != 4 && i26 != 10 && i26 != 0 && i26 != 6) {
                    i2 = i;
                } else {
                    ?? abstractC1925tR = new AbstractC1925tR(24);
                    C1788rI[] c1788rIArr = new C1788rI[1];
                    abstractC1925tR.b = c1788rIArr;
                    c1788rIArr[i] = new C1788rI();
                    C1788rI c1788rI = abstractC1925tR.b[i];
                    PointF pointF3 = c2342zy.a;
                    c1788rI.b = pointF3.x;
                    c1788rI.c = pointF3.y;
                    if (i26 == 4) {
                        abstractC1925tR.c = 1;
                    } else if (i26 == 10) {
                        abstractC1925tR.c = 1;
                    } else if (i26 == 0) {
                        i2 = i;
                        abstractC1925tR.c = i2;
                        arrayList.add(abstractC1925tR);
                    } else {
                        i2 = i;
                        abstractC1925tR.c = 2;
                        arrayList.add(abstractC1925tR);
                    }
                    i2 = i;
                    arrayList.add(abstractC1925tR);
                }
                i25++;
                i = i2;
            }
            c2074vmArr[i24].c = (C2278yy[]) arrayList.toArray(new C2278yy[arrayList.size()]);
        }
        c2330zm.a(c2074vmArr);
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
        close();
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.a();
    }
}
