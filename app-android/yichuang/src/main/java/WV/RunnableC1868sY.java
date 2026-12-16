package WV;

import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Log;
import android.util.Rational;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1868sY implements Runnable {
    public final C1804rY a;
    public final /* synthetic */ C1996uY b;

    public RunnableC1868sY(C1996uY c1996uY, C1804rY c1804rY) {
        this.b = c1996uY;
        this.a = c1804rY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        C1996uY c1996uY = this.b;
        CameraCharacteristics o = C1996uY.o(c1996uY.d);
        if (o != null) {
            Rect rect2 = (Rect) o.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            C1804rY c1804rY = this.a;
            double d = c1804rY.a;
            if (d != 0.0d) {
                float max = Math.max(1.0f, Math.min((float) d, c1996uY.q));
                float f = (max - 1.0f) / (max * 2.0f);
                float f2 = 1.0f - f;
                c1996uY.r = new Rect(Math.round(rect2.width() * f), Math.round(rect2.height() * f), Math.round(rect2.width() * f2), Math.round(rect2.height() * f2));
                c1996uY.r.toString();
            }
            int i = c1804rY.b;
            if (i != 0) {
                c1996uY.u = i;
            }
            double d2 = c1804rY.c;
            if (d2 != 0.0d) {
                c1996uY.v = (float) d2;
            }
            int i2 = c1804rY.d;
            if (i2 != 0) {
                c1996uY.w = i2;
            }
            double d3 = c1804rY.j;
            if (d3 != 0.0d) {
                c1996uY.x = (long) (d3 * 100000.0d);
            }
            int i3 = c1804rY.k;
            if (i3 != 0) {
                c1996uY.A = i3;
            }
            double d4 = c1804rY.e;
            if (d4 > 0.0d) {
                c1996uY.s = (int) Math.round(d4);
            }
            double d5 = c1804rY.f;
            if (d5 > 0.0d) {
                c1996uY.t = (int) Math.round(d5);
            }
            MeteringRectangle meteringRectangle = c1996uY.y;
            if (meteringRectangle != null && !meteringRectangle.getRect().isEmpty() && c1804rY.a > 0.0d) {
                c1996uY.y = null;
            }
            if (c1996uY.u == 1 || c1996uY.w == 1) {
                c1996uY.y = null;
            }
            if ((((Integer) o.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() > 0 || ((Integer) o.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() > 0 || ((Integer) o.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB)).intValue() > 0) && c1804rY.g.length > 0) {
                if (c1996uY.r.isEmpty()) {
                    rect = rect2;
                } else {
                    rect = c1996uY.r;
                }
                int round = (int) Math.round(c1804rY.g[0] * rect.width());
                int round2 = (int) Math.round(c1804rY.g[1] * rect.height());
                if (rect.equals(c1996uY.r)) {
                    round += (rect2.width() - rect.width()) / 2;
                    round2 += (rect2.height() - rect.height()) / 2;
                }
                int width = rect.width() / 8;
                int height = rect.height() / 8;
                c1996uY.y = new MeteringRectangle(Math.max(0, round - (width / 2)), Math.max(0, round2 - (height / 2)), width, height, 1000);
                double d6 = c1804rY.g[0];
                double d7 = c1804rY.g[1];
                rect.toString();
                rect2.toString();
                c1996uY.y.toString();
            }
            if (c1804rY.h) {
                c1996uY.z = (int) Math.round(c1804rY.i / ((Rational) o.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP)).floatValue());
            }
            double d8 = c1804rY.l;
            if (d8 > 0.0d) {
                c1996uY.C = (int) Math.round(d8);
            }
            double d9 = c1804rY.r;
            if (d9 > 0.0d) {
                c1996uY.B = (int) Math.round(d9);
            }
            if (c1804rY.m) {
                c1996uY.D = c1804rY.n;
            }
            int i4 = c1804rY.o;
            if (i4 != 0) {
                c1996uY.E = i4;
            }
            if (c1804rY.p) {
                c1996uY.F = c1804rY.q;
            }
            if (c1996uY.i != null) {
                c1996uY.m(c1996uY.k);
                if (c1804rY.o != 0) {
                    c1996uY.k.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
                }
                c1996uY.j = c1996uY.k.build();
                try {
                    c1996uY.i.setRepeatingRequest(c1996uY.j, null, null);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException | SecurityException e) {
                    Log.e("cr_VideoCapture", "setRepeatingRequest: ", e);
                }
            }
        }
    }
}
