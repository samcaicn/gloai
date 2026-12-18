package glide.b_.a.q.c;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.faceunity.param.MakeupParamHelper;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BaseKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class a<K, A> {

    /* renamed from: c, reason: collision with root package name */
    public final d<K> f705c;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    public glide.b_.a.w.c<A> f707e;
    public final List<b> a = new ArrayList(1);
    public boolean b = false;

    /* renamed from: d, reason: collision with root package name */
    public float f706d = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    public A f708f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface b {
        void a();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class c<T> implements d<T> {
        public c() {
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean a(float f2) {
            throw new IllegalStateException("not implemented");
        }

        @Override // glide.b_.a.q.c.a.d
        public glide.b_.a.w.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean c(float f2) {
            return false;
        }

        @Override // glide.b_.a.q.c.a.d
        public float d() {
            return 1.0f;
        }

        @Override // glide.b_.a.q.c.a.d
        public float e() {
            return 0.0f;
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface d<T> {
        boolean a(float f2);

        glide.b_.a.w.a<T> b();

        boolean c(float f2);

        @FloatRange(from = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW, to = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_ONE_WORD)
        float d();

        @FloatRange(from = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW, to = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_ONE_WORD)
        float e();

        boolean isEmpty();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class e<T> implements d<T> {
        public final List<? extends glide.b_.a.w.a<T>> a;

        /* renamed from: c, reason: collision with root package name */
        public glide.b_.a.w.a<T> f709c = null;

        /* renamed from: d, reason: collision with root package name */
        public float f710d = -1.0f;

        @NonNull
        public glide.b_.a.w.a<T> b = f(0.0f);

        public e(List<? extends glide.b_.a.w.a<T>> list) {
            this.a = list;
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean a(float f2) {
            glide.b_.a.w.a<T> aVar = this.f709c;
            glide.b_.a.w.a<T> aVar2 = this.b;
            if (aVar == aVar2 && this.f710d == f2) {
                return true;
            }
            this.f709c = aVar2;
            this.f710d = f2;
            return false;
        }

        @Override // glide.b_.a.q.c.a.d
        @NonNull
        public glide.b_.a.w.a<T> b() {
            return this.b;
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean c(float f2) {
            if (this.b.a(f2)) {
                return !this.b.h();
            }
            this.b = f(f2);
            return true;
        }

        @Override // glide.b_.a.q.c.a.d
        public float d() {
            return this.a.get(r0.size() - 1).b();
        }

        @Override // glide.b_.a.q.c.a.d
        public float e() {
            return this.a.get(0).e();
        }

        public final glide.b_.a.w.a<T> f(float f2) {
            List<? extends glide.b_.a.w.a<T>> list = this.a;
            glide.b_.a.w.a<T> aVar = list.get(list.size() - 1);
            if (f2 >= aVar.e()) {
                return aVar;
            }
            for (int size = this.a.size() - 2; size >= 1; size--) {
                glide.b_.a.w.a<T> aVar2 = this.a.get(size);
                if (this.b != aVar2 && aVar2.a(f2)) {
                    return aVar2;
                }
            }
            return this.a.get(0);
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class f<T> implements d<T> {

        @NonNull
        public final glide.b_.a.w.a<T> a;
        public float b = -1.0f;

        public f(List<? extends glide.b_.a.w.a<T>> list) {
            this.a = list.get(0);
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean a(float f2) {
            if (this.b == f2) {
                return true;
            }
            this.b = f2;
            return false;
        }

        @Override // glide.b_.a.q.c.a.d
        public glide.b_.a.w.a<T> b() {
            return this.a;
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean c(float f2) {
            return !this.a.h();
        }

        @Override // glide.b_.a.q.c.a.d
        public float d() {
            return this.a.b();
        }

        @Override // glide.b_.a.q.c.a.d
        public float e() {
            return this.a.e();
        }

        @Override // glide.b_.a.q.c.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    public a(List<? extends glide.b_.a.w.a<K>> list) {
        this.f705c = n(list);
    }

    public static <T> d<T> n(List<? extends glide.b_.a.w.a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        if (list.size() == 1) {
            return new f(list);
        }
        return new e(list);
    }

    public void a(b bVar) {
        this.a.add(bVar);
    }

    public glide.b_.a.w.a<K> b() {
        glide.b_.a.c.a("BaseKeyframeAnimation#getCurrentKeyframe");
        glide.b_.a.w.a<K> b2 = this.f705c.b();
        glide.b_.a.c.b("BaseKeyframeAnimation#getCurrentKeyframe");
        return b2;
    }

    @FloatRange(from = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW, to = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_ONE_WORD)
    public float c() {
        if (this.h == -1.0f) {
            this.h = this.f705c.d();
        }
        return this.h;
    }

    public float d() {
        glide.b_.a.w.a<K> b2 = b();
        if (b2.h()) {
            return 0.0f;
        }
        return b2.f780d.getInterpolation(e());
    }

    public float e() {
        if (this.b) {
            return 0.0f;
        }
        glide.b_.a.w.a<K> b2 = b();
        if (b2.h()) {
            return 0.0f;
        }
        return (this.f706d - b2.e()) / (b2.b() - b2.e());
    }

    public float f() {
        return this.f706d;
    }

    @FloatRange(from = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW, to = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_ONE_WORD)
    public final float g() {
        if (this.g == -1.0f) {
            this.g = this.f705c.e();
        }
        return this.g;
    }

    public A h() {
        float d2 = d();
        if (this.f707e == null && this.f705c.a(d2)) {
            return this.f708f;
        }
        A i = i(b(), d2);
        this.f708f = i;
        return i;
    }

    public abstract A i(glide.b_.a.w.a<K> aVar, float f2);

    public void j() {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).a();
        }
    }

    public void k() {
        this.b = true;
    }

    public void l(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        if (this.f705c.isEmpty()) {
            return;
        }
        if (f2 < g()) {
            f2 = g();
        } else if (f2 > c()) {
            f2 = c();
        }
        if (f2 == this.f706d) {
            return;
        }
        this.f706d = f2;
        if (this.f705c.c(f2)) {
            j();
        }
    }

    public void m(@Nullable glide.b_.a.w.c<A> cVar) {
        glide.b_.a.w.c<A> cVar2 = this.f707e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f707e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
