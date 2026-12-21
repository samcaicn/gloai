package f.g_.a;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Registry;
import f.g_.a.b;
import f.g_.a.j.k.i;
import f.g_.a.n.h.k;
import java.util.List;
import java.util.Map;

/* compiled from: GlideContext.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d extends ContextWrapper {

    @VisibleForTesting
    public static final g<?, ?> k = new a();
    public final f.g_.a.j.k.x.b a;
    public final Registry b;

    /* renamed from: c, reason: collision with root package name */
    public final f.g_.a.n.h.f f1043c;

    /* renamed from: d, reason: collision with root package name */
    public final b.a f1044d;

    /* renamed from: e, reason: collision with root package name */
    public final List<f.g_.a.n.d<Object>> f1045e;

    /* renamed from: f, reason: collision with root package name */
    public final Map<Class<?>, g<?, ?>> f1046f;
    public final i g;
    public final boolean h;
    public final int i;

    @Nullable
    @GuardedBy("this")
    public f.g_.a.n.e j;

    public d(@NonNull Context context, @NonNull f.g_.a.j.k.x.b bVar, @NonNull Registry registry, @NonNull f.g_.a.n.h.f fVar, @NonNull b.a aVar, @NonNull Map<Class<?>, g<?, ?>> map, @NonNull List<f.g_.a.n.d<Object>> list, @NonNull i iVar, boolean z, int i) {
        super(context.getApplicationContext());
        this.a = bVar;
        this.b = registry;
        this.f1043c = fVar;
        this.f1044d = aVar;
        this.f1045e = list;
        this.f1046f = map;
        this.g = iVar;
        this.h = z;
        this.i = i;
    }

    @NonNull
    public <X> k<ImageView, X> a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f1043c.a(imageView, cls);
    }

    @NonNull
    public f.g_.a.j.k.x.b b() {
        return this.a;
    }

    public List<f.g_.a.n.d<Object>> c() {
        return this.f1045e;
    }

    public synchronized f.g_.a.n.e d() {
        if (this.j == null) {
            f.g_.a.n.e build = this.f1044d.build();
            build.O();
            this.j = build;
        }
        return this.j;
    }

    @NonNull
    public <T> g<?, T> e(@NonNull Class<T> cls) {
        g<?, T> gVar = (g) this.f1046f.get(cls);
        if (gVar == null) {
            for (Map.Entry<Class<?>, g<?, ?>> entry : this.f1046f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    gVar = (g) entry.getValue();
                }
            }
        }
        return gVar == null ? (g<?, T>) k : gVar;
    }

    @NonNull
    public i f() {
        return this.g;
    }

    public int g() {
        return this.i;
    }

    @NonNull
    public Registry h() {
        return this.b;
    }

    public boolean i() {
        return this.h;
    }
}
