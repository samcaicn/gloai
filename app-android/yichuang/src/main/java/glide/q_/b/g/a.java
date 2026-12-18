package glide.q_.b.g;

import android.graphics.Canvas;
import android.widget.ImageView;
import com.lansosdk.svga.SVGAVideoEntity;
import glide.q_.b.h.g;
import glide.q_.b.h.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l.m.b.d;
import l.m.b.f;
import l.p.l;

/* compiled from: SGVADrawer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public final glide.q_.b.j.c a;
    public final glide.q_.b.j.a<C0167a> b;
    public final SVGAVideoEntity c;

    /* compiled from: SGVADrawer.kt */
    /* renamed from: glide.q_.b.g.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public final class C0167a {
        public String a;
        public String b;
        public h c;

        public C0167a(a aVar, String str, String str2, h hVar) {
            this.a = str;
            this.b = str2;
            this.c = hVar;
        }

        public /* synthetic */ C0167a(a aVar, String str, String str2, h hVar, int i, d dVar) {
            this(aVar, (i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : hVar);
        }

        public final h a() {
            h hVar = this.c;
            if (hVar != null) {
                return hVar;
            }
            glide.k();
            throw null;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.a;
        }

        public final void d(h hVar) {
            this.c = hVar;
        }

        public final void e(String str) {
            this.b = str;
        }

        public final void f(String str) {
            this.a = str;
        }
    }

    public a(SVGAVideoEntity sVGAVideoEntity) {
        glide.f(sVGAVideoEntity, "videoItem");
        this.c = sVGAVideoEntity;
        this.a = new glide.q_.b.j.c();
        this.b = new glide.q_.b.j.a<>(Math.max(1, sVGAVideoEntity.n().size()));
    }

    public void a(Canvas canvas, int i, ImageView.ScaleType scaleType) {
        glide.f(canvas, "canvas");
        glide.f(scaleType, "scaleType");
        this.a.f(canvas.getWidth(), canvas.getHeight(), (float) this.c.o().b(), (float) this.c.o().a(), scaleType);
    }

    public final glide.q_.b.j.c b() {
        return this.a;
    }

    public final SVGAVideoEntity c() {
        return this.c;
    }

    public final void d(List<C0167a> list) {
        glide.f(list, "sprites");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            this.b.c((C0167a) it.next());
        }
    }

    public final List<C0167a> e(int i) {
        String b;
        List<g> n = this.c.n();
        ArrayList arrayList = new ArrayList();
        for (g gVar : n) {
            C0167a c0167a = null;
            if (i >= 0 && i < gVar.a().size() && (b = gVar.b()) != null && (l.c(b, ".matte", false, 2, (Object) null) || gVar.a().get(i).a() > 0.0d)) {
                c0167a = this.b.a();
                if (c0167a == null) {
                    c0167a = new C0167a(this, null, null, null, 7, null);
                }
                c0167a.f(gVar.c());
                c0167a.e(gVar.b());
                c0167a.d(gVar.a().get(i));
            }
            if (c0167a != null) {
                arrayList.add(c0167a);
            }
        }
        return arrayList;
    }
}
