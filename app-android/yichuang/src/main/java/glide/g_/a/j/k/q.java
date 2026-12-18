package glide.g_.a.j.k;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.GlideException;
import glide.g_.a.j.k.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: LoadPath.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class q<Data, ResourceType, Transcode> {
    public final Pools.Pool<List<Throwable>> a;
    public final List<? extends g<Data, ResourceType, Transcode>> b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1141c;

    public q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<g<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.a = pool;
        glide.g_.a.p.i.c(list);
        this.b = list;
        this.f1141c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public s<Transcode> a(glide.g_.a.j.j.e<Data> eVar, @NonNull glide.g_.a.j.f fVar, int i, int i2, g.a<ResourceType> aVar) {
        Object acquire = this.a.acquire();
        glide.g_.a.p.i.d(acquire);
        List<Throwable> list = (List) acquire;
        try {
            return b(eVar, fVar, i, i2, aVar, list);
        } finally {
            this.a.release(list);
        }
    }

    public final s<Transcode> b(glide.g_.a.j.j.e<Data> eVar, @NonNull glide.g_.a.j.f fVar, int i, int i2, g.a<ResourceType> aVar, List<Throwable> list) {
        int size = this.b.size();
        s<Transcode> sVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                sVar = this.b.get(i3).a(eVar, i, i2, fVar, aVar);
            } catch (GlideException e2) {
                list.add(e2);
            }
            if (sVar != null) {
                break;
            }
        }
        if (sVar != null) {
            return sVar;
        }
        throw new GlideException(this.f1141c, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }
}
