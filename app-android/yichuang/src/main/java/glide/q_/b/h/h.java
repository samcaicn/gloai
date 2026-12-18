package glide.q_.b.h;

import android.graphics.Matrix;
import com.lansosdk.svga.entities.SVGAVideoShapeEntity;
import com.lansosdk.svga.proto.FrameEntity;
import com.lansosdk.svga.proto.Layout;
import com.lansosdk.svga.proto.ShapeEntity;
import com.lansosdk.svga.proto.Transform;
import java.util.ArrayList;
import java.util.List;
import l.i.i;
import l.i.j;
import l.i.q;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoSpriteFrameEntity.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class h {
    public double a;
    public glide.q_.b.c b;
    public Matrix c;
    public c d;
    public List<SVGAVideoShapeEntity> e;

    public h(FrameEntity frameEntity) {
        l.m.b.f.f(frameEntity, "obj");
        this.b = new glide.q_.b.c(0.0d, 0.0d, 0.0d, 0.0d);
        this.c = new Matrix();
        this.e = i.d();
        this.a = frameEntity.alpha != null ? r0.floatValue() : 0.0f;
        Layout layout = frameEntity.layout;
        if (layout != null) {
            Float f2 = layout.x;
            double floatValue = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = layout.y;
            double floatValue2 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = layout.width;
            this.b = new glide.q_.b.c(floatValue, floatValue2, f4 != null ? f4.floatValue() : 0.0f, layout.height != null ? r0.floatValue() : 0.0f);
        }
        Transform transform = frameEntity.transform;
        if (transform != null) {
            float[] fArr = new float[9];
            Float f5 = transform.a;
            float floatValue3 = f5 != null ? f5.floatValue() : 1.0f;
            Float f6 = transform.b;
            float floatValue4 = f6 != null ? f6.floatValue() : 0.0f;
            Float f7 = transform.c;
            float floatValue5 = f7 != null ? f7.floatValue() : 0.0f;
            Float f8 = transform.d;
            float floatValue6 = f8 != null ? f8.floatValue() : 1.0f;
            Float f9 = transform.tx;
            float floatValue7 = f9 != null ? f9.floatValue() : 0.0f;
            Float f10 = transform.ty;
            float floatValue8 = f10 != null ? f10.floatValue() : 0.0f;
            fArr[0] = floatValue3;
            fArr[1] = floatValue5;
            fArr[2] = floatValue7;
            fArr[3] = floatValue4;
            fArr[4] = floatValue6;
            fArr[5] = floatValue8;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            this.c.setValues(fArr);
        }
        String str = frameEntity.clipPath;
        if (str != null) {
            str = str.length() > 0 ? str : null;
            if (str != null) {
                this.d = new c(str);
            }
        }
        List<ShapeEntity> list = frameEntity.shapes;
        l.m.b.f.b(list, "obj.shapes");
        ArrayList arrayList = new ArrayList(j.h(list, 10));
        for (ShapeEntity shapeEntity : list) {
            l.m.b.f.b(shapeEntity, "it");
            arrayList.add(new SVGAVideoShapeEntity(shapeEntity));
        }
        this.e = arrayList;
    }

    public h(JSONObject jSONObject) {
        boolean z;
        h hVar = this;
        l.m.b.f.f(jSONObject, "obj");
        hVar.b = new glide.q_.b.c(0.0d, 0.0d, 0.0d, 0.0d);
        hVar.c = new Matrix();
        hVar.e = i.d();
        hVar.a = jSONObject.optDouble("alpha", 0.0d);
        JSONObject optJSONObject = jSONObject.optJSONObject("layout");
        if (optJSONObject != null) {
            hVar.b = new glide.q_.b.c(optJSONObject.optDouble("x", 0.0d), optJSONObject.optDouble("y", 0.0d), optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("transform");
        if (optJSONObject2 != null) {
            double optDouble = optJSONObject2.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject2.optDouble(glide.m_.c.j.b.f322f, 0.0d);
            double optDouble3 = optJSONObject2.optDouble("c", 0.0d);
            double optDouble4 = optJSONObject2.optDouble("d", 1.0d);
            double optDouble5 = optJSONObject2.optDouble("tx", 0.0d);
            double optDouble6 = optJSONObject2.optDouble("ty", 0.0d);
            float f2 = (float) optDouble3;
            z = true;
            float f3 = (float) 0.0d;
            float[] fArr = {(float) optDouble, f2, (float) optDouble5, (float) optDouble2, (float) optDouble4, (float) optDouble6, f3, f3, (float) 1.0d};
            hVar = this;
            hVar.c.setValues(fArr);
        } else {
            z = true;
        }
        String optString = jSONObject.optString("clipPath");
        if (optString != null) {
            if (optString.length() <= 0 ? false : z) {
                hVar.d = new c(optString);
            }
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("shapes");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
                if (optJSONObject3 != null) {
                    arrayList.add(new SVGAVideoShapeEntity(optJSONObject3));
                }
            }
            hVar.e = q.r(arrayList);
        }
    }

    public final double a() {
        return this.a;
    }

    public final glide.q_.b.c b() {
        return this.b;
    }

    public final c c() {
        return this.d;
    }

    public final List<SVGAVideoShapeEntity> d() {
        return this.e;
    }

    public final Matrix e() {
        return this.c;
    }

    public final void f(List<SVGAVideoShapeEntity> list) {
        l.m.b.f.f(list, "<set-?>");
        this.e = list;
    }
}
