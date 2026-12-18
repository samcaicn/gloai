package glide.q_.b.h;

import com.lansosdk.svga.entities.SVGAVideoShapeEntity;
import com.lansosdk.svga.proto.FrameEntity;
import com.lansosdk.svga.proto.SpriteEntity;
import java.util.ArrayList;
import java.util.List;
import l.i.i;
import l.i.j;
import l.i.q;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoSpriteEntity.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class g {
    public final String a;
    public final String b;
    public final List<h> c;

    public g(SpriteEntity spriteEntity) {
        List<h> d;
        l.m.b.f.f(spriteEntity, "obj");
        this.a = spriteEntity.imageKey;
        this.b = spriteEntity.matteKey;
        List<FrameEntity> list = spriteEntity.frames;
        if (list != null) {
            d = new ArrayList<>(j.h(list, 10));
            h hVar = null;
            for (FrameEntity frameEntity : list) {
                l.m.b.f.b(frameEntity, "it");
                h hVar2 = new h(frameEntity);
                if ((!hVar2.d().isEmpty()) && ((SVGAVideoShapeEntity) q.i(hVar2.d())).i() && hVar != null) {
                    hVar2.f(hVar.d());
                }
                d.add(hVar2);
                hVar = hVar2;
            }
        } else {
            d = i.d();
        }
        this.c = d;
    }

    public g(JSONObject jSONObject) {
        l.m.b.f.f(jSONObject, "obj");
        this.a = jSONObject.optString("imageKey");
        this.b = jSONObject.optString("matteKey");
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("frames");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    h hVar = new h(optJSONObject);
                    if ((!hVar.d().isEmpty()) && ((SVGAVideoShapeEntity) q.i(hVar.d())).i() && arrayList.size() > 0) {
                        hVar.f(((h) q.n(arrayList)).d());
                    }
                    arrayList.add(hVar);
                }
            }
        }
        this.c = q.r(arrayList);
    }

    public final List<h> a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }
}
