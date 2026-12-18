package glide.g_.a.j.k;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DecodePath.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g<DataType, ResourceType, Transcode> {
    public final Class<DataType> a;
    public final List<? extends glide.g_.a.j.g<DataType, ResourceType>> b;

    /* renamed from: c, reason: collision with root package name */
    public final glide.g_.a.j.m.i.e<ResourceType, Transcode> f1113c;

    /* renamed from: d, reason: collision with root package name */
    public final Pools.Pool<List<Throwable>> f1114d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1115e;

    /* compiled from: DecodePath.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a<ResourceType> {
        @NonNull
        s<ResourceType> a(@NonNull s<ResourceType> sVar);
    }

    public g(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends glide.g_.a.j.g<DataType, ResourceType>> list, glide.g_.a.j.m.i.e<ResourceType, Transcode> eVar, Pools.Pool<List<Throwable>> pool) {
        this.a = cls;
        this.b = list;
        this.f1113c = eVar;
        this.f1114d = pool;
        this.f1115e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public s<Transcode> a(glide.g_.a.j.j.e<DataType> eVar, int i, int i2, @NonNull glide.g_.a.j.f fVar, a<ResourceType> aVar) {
        return this.f1113c.a(aVar.a(b(eVar, i, i2, fVar)), fVar);
    }

    @NonNull
    public final s<ResourceType> b(glide.g_.a.j.j.e<DataType> eVar, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        Object acquire = this.f1114d.acquire();
        glide.g_.a.p.i.d(acquire);
        List<Throwable> list = (List) acquire;
        try {
            return c(eVar, i, i2, fVar, list);
        } finally {
            this.f1114d.release(list);
        }
    }

    @NonNull
    public final s<ResourceType> c(glide.g_.a.j.j.e<DataType> eVar, int i, int i2, @NonNull glide.g_.a.j.f fVar, List<Throwable> list) {
        int size = this.b.size();
        s<ResourceType> sVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            glide.g_.a.j.g<DataType, ResourceType> gVar = this.b.get(i3);
            try {
                if (gVar.a(eVar.a(), fVar)) {
                    sVar = gVar.b(eVar.a(), i, i2, fVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + gVar, e2);
                }
                list.add(e2);
            }
            if (sVar != null) {
                break;
            }
        }
        if (sVar != null) {
            return sVar;
        }
        throw new GlideException(this.f1115e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.f1113c + '}';
    }
}
