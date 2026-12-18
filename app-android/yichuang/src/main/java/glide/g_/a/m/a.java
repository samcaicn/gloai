package glide.g_.a.m;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EncoderRegistry.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public final List<C0062a<?>> a = new ArrayList();

    /* compiled from: EncoderRegistry.java */
    /* renamed from: glide.g_.a.m.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class C0062a<T> {
        public final Class<T> a;
        public final glide.g_.a.j.a<T> b;

        public C0062a(@NonNull Class<T> cls, @NonNull glide.g_.a.j.a<T> aVar) {
            this.a = cls;
            this.b = aVar;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(@NonNull Class<T> cls, @NonNull glide.g_.a.j.a<T> aVar) {
        this.a.add(new C0062a<>(cls, aVar));
    }

    @Nullable
    public synchronized <T> glide.g_.a.j.a<T> b(@NonNull Class<T> cls) {
        for (C0062a<?> c0062a : this.a) {
            if (c0062a.a(cls)) {
                return (glide.g_.a.j.a<T>) c0062a.b;
            }
        }
        return null;
    }
}
