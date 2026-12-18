package com.lansosdk.svga.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.lansosdk.svga.proto.ShapeEntity;
import com.lansosdk.svga.proto.Transform;
import glide.m_.c.j.b;
import glide.q_.b.h.c;
import glide.q_.b.h.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import l.m.b.f;
import l.p.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoShapeEntity.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SVGAVideoShapeEntity {
    public Type a;
    public Map<String, ? extends Object> b;
    public a c;
    public Matrix d;
    public Path e;

    /* compiled from: SVGAVideoShapeEntity.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum Type {
        shape,
        rect,
        ellipse,
        keep
    }

    /* compiled from: SVGAVideoShapeEntity.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a {
        public int a;
        public int b;
        public float c;

        /* renamed from: f, reason: collision with root package name */
        public int f3f;
        public String d = "butt";
        public String e = "miter";
        public float[] g = new float[0];

        public final int a() {
            return this.a;
        }

        public final String b() {
            return this.d;
        }

        public final float[] c() {
            return this.g;
        }

        public final String d() {
            return this.e;
        }

        public final int e() {
            return this.f3f;
        }

        public final int f() {
            return this.b;
        }

        public final float g() {
            return this.c;
        }

        public final void h(int i) {
            this.a = i;
        }

        public final void i(String str) {
            glide.f(str, "<set-?>");
            this.d = str;
        }

        public final void j(float[] fArr) {
            glide.f(fArr, "<set-?>");
            this.g = fArr;
        }

        public final void k(String str) {
            glide.f(str, "<set-?>");
            this.e = str;
        }

        public final void l(int i) {
            this.f3f = i;
        }

        public final void m(int i) {
            this.b = i;
        }

        public final void n(float f2) {
            this.c = f2;
        }
    }

    public SVGAVideoShapeEntity(JSONObject jSONObject) {
        glide.f(jSONObject, "obj");
        this.a = Type.shape;
        q(jSONObject);
        k(jSONObject);
        m(jSONObject);
        o(jSONObject);
    }

    public final void a() {
        if (this.e != null) {
            return;
        }
        glide.q_.b.h.f.a().reset();
        Type type = this.a;
        if (type == Type.shape) {
            Map<String, ? extends Object> map = this.b;
            Object obj = map != null ? map.get("d") : null;
            String str = (String) (obj instanceof String ? obj : null);
            if (str != null) {
                new c(str).a(glide.q_.b.h.f.a());
            }
        } else if (type == Type.ellipse) {
            Map<String, ? extends Object> map2 = this.b;
            Object obj2 = map2 != null ? map2.get("x") : null;
            if (!(obj2 instanceof Number)) {
                obj2 = null;
            }
            Number number = (Number) obj2;
            if (number == null) {
                return;
            }
            Map<String, ? extends Object> map3 = this.b;
            Object obj3 = map3 != null ? map3.get("y") : null;
            if (!(obj3 instanceof Number)) {
                obj3 = null;
            }
            Number number2 = (Number) obj3;
            if (number2 == null) {
                return;
            }
            Map<String, ? extends Object> map4 = this.b;
            Object obj4 = map4 != null ? map4.get("radiusX") : null;
            if (!(obj4 instanceof Number)) {
                obj4 = null;
            }
            Number number3 = (Number) obj4;
            if (number3 == null) {
                return;
            }
            Map<String, ? extends Object> map5 = this.b;
            Object obj5 = map5 != null ? map5.get("radiusY") : null;
            Number number4 = (Number) (obj5 instanceof Number ? obj5 : null);
            if (number4 == null) {
                return;
            }
            float floatValue = number.floatValue();
            float floatValue2 = number2.floatValue();
            float floatValue3 = number3.floatValue();
            float floatValue4 = number4.floatValue();
            glide.q_.b.h.f.a().addOval(new RectF(floatValue - floatValue3, floatValue2 - floatValue4, floatValue + floatValue3, floatValue2 + floatValue4), Path.Direction.CW);
        } else if (type == Type.rect) {
            Map<String, ? extends Object> map6 = this.b;
            Object obj6 = map6 != null ? map6.get("x") : null;
            if (!(obj6 instanceof Number)) {
                obj6 = null;
            }
            Number number5 = (Number) obj6;
            if (number5 == null) {
                return;
            }
            Map<String, ? extends Object> map7 = this.b;
            Object obj7 = map7 != null ? map7.get("y") : null;
            if (!(obj7 instanceof Number)) {
                obj7 = null;
            }
            Number number6 = (Number) obj7;
            if (number6 == null) {
                return;
            }
            Map<String, ? extends Object> map8 = this.b;
            Object obj8 = map8 != null ? map8.get("width") : null;
            if (!(obj8 instanceof Number)) {
                obj8 = null;
            }
            Number number7 = (Number) obj8;
            if (number7 == null) {
                return;
            }
            Map<String, ? extends Object> map9 = this.b;
            Object obj9 = map9 != null ? map9.get("height") : null;
            if (!(obj9 instanceof Number)) {
                obj9 = null;
            }
            Number number8 = (Number) obj9;
            if (number8 == null) {
                return;
            }
            Map<String, ? extends Object> map10 = this.b;
            Object obj10 = map10 != null ? map10.get("cornerRadius") : null;
            Number number9 = (Number) (obj10 instanceof Number ? obj10 : null);
            if (number9 == null) {
                return;
            }
            float floatValue5 = number5.floatValue();
            float floatValue6 = number6.floatValue();
            float floatValue7 = number7.floatValue();
            float floatValue8 = number8.floatValue();
            float floatValue9 = number9.floatValue();
            glide.q_.b.h.f.a().addRoundRect(new RectF(floatValue5, floatValue6, floatValue7 + floatValue5, floatValue8 + floatValue6), floatValue9, floatValue9, Path.Direction.CW);
        }
        Path path = new Path();
        this.e = path;
        if (path != null) {
            path.set(glide.q_.b.h.f.a());
        }
    }

    public final float b(ShapeEntity.ShapeStyle.RGBAColor rGBAColor) {
        return rGBAColor.a.floatValue() <= 1.0f ? 255.0f : 1.0f;
    }

    public final float c(JSONArray jSONArray) {
        return jSONArray.optDouble(3) <= ((double) 1) ? 255.0f : 1.0f;
    }

    public final float d(ShapeEntity.ShapeStyle.RGBAColor rGBAColor) {
        Float f2 = rGBAColor.r;
        float f3 = 1;
        if ((f2 != null ? f2.floatValue() : 0.0f) <= f3) {
            Float f4 = rGBAColor.g;
            if ((f4 != null ? f4.floatValue() : 0.0f) <= f3) {
                Float f5 = rGBAColor.b;
                if ((f5 != null ? f5.floatValue() : 0.0f) <= f3) {
                    return 255.0f;
                }
            }
        }
        return 1.0f;
    }

    public final float e(JSONArray jSONArray) {
        double d = 1;
        return (jSONArray.optDouble(0) > d || jSONArray.optDouble(1) > d || jSONArray.optDouble(2) > d) ? 1.0f : 255.0f;
    }

    public final Path f() {
        return this.e;
    }

    public final a g() {
        return this.c;
    }

    public final Matrix h() {
        return this.d;
    }

    public final boolean i() {
        return this.a == Type.keep;
    }

    public final void j(ShapeEntity shapeEntity) {
        String str;
        HashMap hashMap = new HashMap();
        ShapeEntity.ShapeArgs shapeArgs = shapeEntity.shape;
        if (shapeArgs != null && (str = shapeArgs.d) != null) {
            hashMap.put("d", str);
        }
        ShapeEntity.EllipseArgs ellipseArgs = shapeEntity.ellipse;
        if (ellipseArgs != null) {
            Float f2 = ellipseArgs.x;
            if (f2 == null) {
                f2 = Float.valueOf(0.0f);
            }
            hashMap.put("x", f2);
            Float f3 = ellipseArgs.y;
            if (f3 == null) {
                f3 = Float.valueOf(0.0f);
            }
            hashMap.put("y", f3);
            Float f4 = ellipseArgs.radiusX;
            if (f4 == null) {
                f4 = Float.valueOf(0.0f);
            }
            hashMap.put("radiusX", f4);
            Float f5 = ellipseArgs.radiusY;
            if (f5 == null) {
                f5 = Float.valueOf(0.0f);
            }
            hashMap.put("radiusY", f5);
        }
        ShapeEntity.RectArgs rectArgs = shapeEntity.rect;
        if (rectArgs != null) {
            Float f6 = rectArgs.x;
            if (f6 == null) {
                f6 = Float.valueOf(0.0f);
            }
            hashMap.put("x", f6);
            Float f7 = rectArgs.y;
            if (f7 == null) {
                f7 = Float.valueOf(0.0f);
            }
            hashMap.put("y", f7);
            Float f8 = rectArgs.width;
            if (f8 == null) {
                f8 = Float.valueOf(0.0f);
            }
            hashMap.put("width", f8);
            Float f9 = rectArgs.height;
            if (f9 == null) {
                f9 = Float.valueOf(0.0f);
            }
            hashMap.put("height", f9);
            Float f10 = rectArgs.cornerRadius;
            if (f10 == null) {
                f10 = Float.valueOf(0.0f);
            }
            hashMap.put("cornerRadius", f10);
        }
        this.b = hashMap;
    }

    public final void k(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            glide.b(keys, "values.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = optJSONObject.get(next);
                if (obj != null) {
                    hashMap.put(next, obj);
                }
            }
            this.b = hashMap;
        }
    }

    public final void l(ShapeEntity shapeEntity) {
        ShapeEntity.ShapeStyle shapeStyle = shapeEntity.styles;
        if (shapeStyle != null) {
            a aVar = new a();
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor = shapeStyle.fill;
            if (rGBAColor != null) {
                float d = d(rGBAColor);
                float b = b(rGBAColor);
                Float f2 = rGBAColor.a;
                int floatValue = (int) ((f2 != null ? f2.floatValue() : 0.0f) * b);
                Float f3 = rGBAColor.r;
                int floatValue2 = (int) ((f3 != null ? f3.floatValue() : 0.0f) * d);
                Float f4 = rGBAColor.g;
                int floatValue3 = (int) ((f4 != null ? f4.floatValue() : 0.0f) * d);
                Float f5 = rGBAColor.b;
                aVar.h(Color.argb(floatValue, floatValue2, floatValue3, (int) ((f5 != null ? f5.floatValue() : 0.0f) * d)));
            }
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor2 = shapeStyle.stroke;
            if (rGBAColor2 != null) {
                float d2 = d(rGBAColor2);
                float b2 = b(rGBAColor2);
                Float f6 = rGBAColor2.a;
                int floatValue4 = (int) ((f6 != null ? f6.floatValue() : 0.0f) * b2);
                Float f7 = rGBAColor2.r;
                int floatValue5 = (int) ((f7 != null ? f7.floatValue() : 0.0f) * d2);
                Float f8 = rGBAColor2.g;
                int floatValue6 = (int) ((f8 != null ? f8.floatValue() : 0.0f) * d2);
                Float f9 = rGBAColor2.b;
                aVar.m(Color.argb(floatValue4, floatValue5, floatValue6, (int) ((f9 != null ? f9.floatValue() : 0.0f) * d2)));
            }
            Float f10 = shapeStyle.strokeWidth;
            aVar.n(f10 != null ? f10.floatValue() : 0.0f);
            ShapeEntity.ShapeStyle.LineCap lineCap = shapeStyle.lineCap;
            if (lineCap != null) {
                int i = e.b[lineCap.ordinal()];
                if (i == 1) {
                    aVar.i("butt");
                } else if (i == 2) {
                    aVar.i("round");
                } else if (i == 3) {
                    aVar.i("square");
                }
            }
            ShapeEntity.ShapeStyle.LineJoin lineJoin = shapeStyle.lineJoin;
            if (lineJoin != null) {
                int i2 = e.c[lineJoin.ordinal()];
                if (i2 == 1) {
                    aVar.k("bevel");
                } else if (i2 == 2) {
                    aVar.k("miter");
                } else if (i2 == 3) {
                    aVar.k("round");
                }
            }
            Float f11 = shapeStyle.miterLimit;
            aVar.l((int) (f11 != null ? f11.floatValue() : 0.0f));
            aVar.j(new float[3]);
            Float f12 = shapeStyle.lineDashI;
            if (f12 != null) {
                aVar.c()[0] = f12.floatValue();
            }
            Float f13 = shapeStyle.lineDashII;
            if (f13 != null) {
                aVar.c()[1] = f13.floatValue();
            }
            Float f14 = shapeStyle.lineDashIII;
            if (f14 != null) {
                aVar.c()[2] = f14.floatValue();
            }
            this.c = aVar;
        }
    }

    public final void m(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("styles");
        if (optJSONObject != null) {
            a aVar = new a();
            JSONArray optJSONArray = optJSONObject.optJSONArray("fill");
            if (optJSONArray != null && optJSONArray.length() == 4) {
                double e = e(optJSONArray);
                aVar.h(Color.argb((int) (optJSONArray.optDouble(3) * c(optJSONArray)), (int) (optJSONArray.optDouble(0) * e), (int) (optJSONArray.optDouble(1) * e), (int) (optJSONArray.optDouble(2) * e)));
            }
            JSONArray optJSONArray2 = optJSONObject.optJSONArray("stroke");
            if (optJSONArray2 != null && optJSONArray2.length() == 4) {
                double e2 = e(optJSONArray2);
                aVar.m(Color.argb((int) (optJSONArray2.optDouble(3) * c(optJSONArray2)), (int) (optJSONArray2.optDouble(0) * e2), (int) (optJSONArray2.optDouble(1) * e2), (int) (optJSONArray2.optDouble(2) * e2)));
            }
            aVar.n((float) optJSONObject.optDouble("strokeWidth", 0.0d));
            String optString = optJSONObject.optString("lineCap", "butt");
            glide.b(optString, "it.optString(\"lineCap\", \"butt\")");
            aVar.i(optString);
            String optString2 = optJSONObject.optString("lineJoin", "miter");
            glide.b(optString2, "it.optString(\"lineJoin\", \"miter\")");
            aVar.k(optString2);
            aVar.l(optJSONObject.optInt("miterLimit", 0));
            JSONArray optJSONArray3 = optJSONObject.optJSONArray("lineDash");
            if (optJSONArray3 != null) {
                aVar.j(new float[optJSONArray3.length()]);
                int length = optJSONArray3.length();
                for (int i = 0; i < length; i++) {
                    aVar.c()[i] = (float) optJSONArray3.optDouble(i, 0.0d);
                }
            }
            this.c = aVar;
        }
    }

    public final void n(ShapeEntity shapeEntity) {
        Transform transform = shapeEntity.transform;
        if (transform != null) {
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            Float f2 = transform.a;
            float floatValue = f2 != null ? f2.floatValue() : 1.0f;
            Float f3 = transform.b;
            float floatValue2 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = transform.c;
            float floatValue3 = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = transform.d;
            float floatValue4 = f5 != null ? f5.floatValue() : 1.0f;
            Float f6 = transform.tx;
            float floatValue5 = f6 != null ? f6.floatValue() : 0.0f;
            Float f7 = transform.ty;
            float floatValue6 = f7 != null ? f7.floatValue() : 0.0f;
            fArr[0] = floatValue;
            fArr[1] = floatValue3;
            fArr[2] = floatValue5;
            fArr[3] = floatValue2;
            fArr[4] = floatValue4;
            fArr[5] = floatValue6;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            matrix.setValues(fArr);
            this.d = matrix;
        }
    }

    public final void o(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("transform");
        if (optJSONObject != null) {
            Matrix matrix = new Matrix();
            double optDouble = optJSONObject.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject.optDouble(b.f322f, 0.0d);
            float f2 = (float) 0.0d;
            matrix.setValues(new float[]{(float) optDouble, (float) optJSONObject.optDouble("c", 0.0d), (float) optJSONObject.optDouble("tx", 0.0d), (float) optDouble2, (float) optJSONObject.optDouble("d", 1.0d), (float) optJSONObject.optDouble("ty", 0.0d), f2, f2, (float) 1.0d});
            this.d = matrix;
        }
    }

    public final void p(ShapeEntity shapeEntity) {
        Type type;
        ShapeEntity.ShapeType shapeType = shapeEntity.type;
        if (shapeType != null) {
            int i = e.a[shapeType.ordinal()];
            if (i == 1) {
                type = Type.shape;
            } else if (i == 2) {
                type = Type.rect;
            } else if (i == 3) {
                type = Type.ellipse;
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                type = Type.keep;
            }
            this.a = type;
        }
    }

    public final void q(JSONObject jSONObject) {
        String optString = jSONObject.optString("type");
        if (optString != null) {
            if (l.d(optString, "shape", true)) {
                this.a = Type.shape;
                return;
            }
            if (l.d(optString, "rect", true)) {
                this.a = Type.rect;
            } else if (l.d(optString, "ellipse", true)) {
                this.a = Type.ellipse;
            } else if (l.d(optString, "keep", true)) {
                this.a = Type.keep;
            }
        }
    }

    public SVGAVideoShapeEntity(ShapeEntity shapeEntity) {
        glide.f(shapeEntity, "obj");
        this.a = Type.shape;
        p(shapeEntity);
        j(shapeEntity);
        l(shapeEntity);
        n(shapeEntity);
    }
}
