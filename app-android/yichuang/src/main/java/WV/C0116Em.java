package WV;

import android.content.Context;
import android.graphics.PointF;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.vision.face.internal.client.ContourParcel;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.FaceSettingsParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.vision.internal.client.FrameMetadataParcel;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Em, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0116Em extends AbstractC0389Pa {
    public final FaceSettingsParcel h;

    public C0116Em(Context context, FaceSettingsParcel faceSettingsParcel) {
        super(context, "FaceNativeHandle", "face");
        this.h = faceSettingsParcel;
        d();
    }

    @Override // WV.AbstractC0389Pa
    public final Object a(C0477Sk c0477Sk, Context context) {
        IInterface abstractC0467Sa;
        IBinder g = c0477Sk.g("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
        int i = AbstractBinderC2082vu.a;
        Object obj = null;
        if (g == null) {
            abstractC0467Sa = null;
        } else {
            IInterface queryLocalInterface = g.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
            if (queryLocalInterface instanceof InterfaceC2146wu) {
                abstractC0467Sa = (InterfaceC2146wu) queryLocalInterface;
            } else {
                abstractC0467Sa = new AbstractC0467Sa(g, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
            }
        }
        if (abstractC0467Sa == null) {
            return null;
        }
        ObjectWrapper objectWrapper = new ObjectWrapper(context);
        C2018uu c2018uu = (C2018uu) abstractC0467Sa;
        Parcel n = c2018uu.n();
        AbstractC0367Oe.c(n, objectWrapper);
        AbstractC0367Oe.b(n, this.h);
        Parcel t = c2018uu.t(n, 1);
        IBinder readStrongBinder = t.readStrongBinder();
        int i2 = AbstractBinderC1890su.a;
        if (readStrongBinder != null) {
            IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
            if (queryLocalInterface2 instanceof InterfaceC1954tu) {
                obj = (InterfaceC1954tu) queryLocalInterface2;
            } else {
                obj = new AbstractC0467Sa(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
            }
        }
        t.recycle();
        return obj;
    }

    @Override // WV.AbstractC0389Pa
    public final void c() {
        C1826ru c1826ru = (C1826ru) ((InterfaceC1954tu) d());
        c1826ru.w(c1826ru.n(), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [WV.lm, java.lang.Object] */
    public final C1435lm[] g(ByteBuffer byteBuffer, FrameMetadataParcel frameMetadataParcel) {
        C2342zy[] c2342zyArr;
        C1238ih[] c1238ihArr;
        if (!e()) {
            return new C1435lm[0];
        }
        try {
            ObjectWrapper objectWrapper = new ObjectWrapper(byteBuffer);
            C1826ru c1826ru = (C1826ru) ((InterfaceC1954tu) d());
            Parcel n = c1826ru.n();
            AbstractC0367Oe.c(n, objectWrapper);
            AbstractC0367Oe.b(n, frameMetadataParcel);
            Parcel t = c1826ru.t(n, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) t.createTypedArray(FaceParcel.CREATOR);
            t.recycle();
            C1435lm[] c1435lmArr = new C1435lm[faceParcelArr.length];
            for (int i = 0; i < faceParcelArr.length; i++) {
                FaceParcel faceParcel = faceParcelArr[i];
                int i2 = faceParcel.b;
                PointF pointF = new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.j;
                if (landmarkParcelArr == null) {
                    c2342zyArr = new C2342zy[0];
                } else {
                    C2342zy[] c2342zyArr2 = new C2342zy[landmarkParcelArr.length];
                    for (int i3 = 0; i3 < landmarkParcelArr.length; i3++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i3];
                        c2342zyArr2[i3] = new C2342zy(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    c2342zyArr = c2342zyArr2;
                }
                ContourParcel[] contourParcelArr = faceParcel.n;
                if (contourParcelArr == null) {
                    c1238ihArr = new C1238ih[0];
                } else {
                    C1238ih[] c1238ihArr2 = new C1238ih[contourParcelArr.length];
                    for (int i4 = 0; i4 < contourParcelArr.length; i4++) {
                        PointF[] pointFArr = contourParcelArr[i4].a;
                        c1238ihArr2[i4] = new Object();
                    }
                    c1238ihArr = c1238ihArr2;
                }
                ?? obj = new Object();
                obj.a = i2;
                obj.b = pointF;
                obj.c = faceParcel.e;
                obj.d = faceParcel.f;
                obj.e = Arrays.asList(c2342zyArr);
                Arrays.asList(c1238ihArr);
                c1435lmArr[i] = obj;
            }
            return c1435lmArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new C1435lm[0];
        }
    }
}
