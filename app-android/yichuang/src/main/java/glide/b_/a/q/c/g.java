package glide.b_.a.q.c;

import android.graphics.Path;
import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MaskKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {
    public final List<a<glide.b_.a.s.j.h, Path>> a;
    public final List<a<Integer, Integer>> b;

    /* renamed from: c, reason: collision with root package name */
    public final List<Mask> f711c;

    public g(List<Mask> list) {
        this.f711c = list;
        this.a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.a.add(list.get(i).b().a());
            this.b.add(list.get(i).c().a());
        }
    }

    public List<a<glide.b_.a.s.j.h, Path>> a() {
        return this.a;
    }

    public List<Mask> b() {
        return this.f711c;
    }

    public List<a<Integer, Integer>> c() {
        return this.b;
    }
}
