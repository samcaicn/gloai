package WV;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.vision.text.internal.client.BoundingBoxParcel;
import com.google.android.gms.vision.text.internal.client.LineBoxParcel;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gU, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1096gU {
    public LineBoxParcel[] a;
    public Point[] b;
    public Rect c;

    public final Point[] a() {
        if (this.b == null) {
            LineBoxParcel[] lineBoxParcelArr = this.a;
            int i = 0;
            if (lineBoxParcelArr.length == 0) {
                this.b = new Point[0];
            } else {
                int i2 = Integer.MIN_VALUE;
                int i3 = 0;
                int i4 = Integer.MAX_VALUE;
                int i5 = Integer.MAX_VALUE;
                int i6 = Integer.MIN_VALUE;
                while (i3 < lineBoxParcelArr.length) {
                    BoundingBoxParcel boundingBoxParcel = lineBoxParcelArr[i3].b;
                    BoundingBoxParcel boundingBoxParcel2 = lineBoxParcelArr[i].b;
                    int i7 = -boundingBoxParcel2.a;
                    int i8 = -boundingBoxParcel2.b;
                    double d = boundingBoxParcel2.e;
                    double sin = Math.sin(Math.toRadians(d));
                    double cos = Math.cos(Math.toRadians(d));
                    Point[] pointArr = new Point[4];
                    int i9 = i;
                    LineBoxParcel[] lineBoxParcelArr2 = lineBoxParcelArr;
                    Point point = new Point(boundingBoxParcel.a, boundingBoxParcel.b);
                    pointArr[i9] = point;
                    point.offset(i7, i8);
                    Point point2 = pointArr[i9];
                    int i10 = point2.x;
                    double d2 = point2.y;
                    int i11 = (int) ((d2 * sin) + (i10 * cos));
                    int i12 = (int) ((d2 * cos) + ((-i10) * sin));
                    point2.x = i11;
                    point2.y = i12;
                    int i13 = boundingBoxParcel.c + i11;
                    pointArr[1] = new Point(i13, i12);
                    int i14 = i12 + boundingBoxParcel.d;
                    pointArr[2] = new Point(i13, i14);
                    pointArr[3] = new Point(i11, i14);
                    for (int i15 = i9; i15 < 4; i15++) {
                        Point point3 = pointArr[i15];
                        i4 = Math.min(i4, point3.x);
                        i2 = Math.max(i2, point3.x);
                        i5 = Math.min(i5, point3.y);
                        i6 = Math.max(i6, point3.y);
                    }
                    i3++;
                    i = i9;
                    lineBoxParcelArr = lineBoxParcelArr2;
                }
                int i16 = i;
                BoundingBoxParcel boundingBoxParcel3 = lineBoxParcelArr[i16].b;
                int i17 = boundingBoxParcel3.a;
                double d3 = boundingBoxParcel3.e;
                double sin2 = Math.sin(Math.toRadians(d3));
                double cos2 = Math.cos(Math.toRadians(d3));
                Point[] pointArr2 = {new Point(i4, i5), new Point(i2, i5), new Point(i2, i6), new Point(i4, i6)};
                for (int i18 = i16; i18 < 4; i18++) {
                    Point point4 = pointArr2[i18];
                    double d4 = point4.x;
                    double d5 = point4.y;
                    point4.x = (int) ((d4 * cos2) - (d5 * sin2));
                    point4.y = (int) ((d5 * cos2) + (d4 * sin2));
                    point4.offset(i17, boundingBoxParcel3.b);
                }
                this.b = pointArr2;
            }
        }
        return this.b;
    }
}
