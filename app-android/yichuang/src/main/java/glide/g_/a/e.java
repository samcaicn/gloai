package glide.g_.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import glide.g_.a.j.k.h;
import glide.g_.a.n.h.k;
import glide.g_.a.p.i;
import glide.g_.a.p.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: RequestBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e<TranscodeType> extends glide.g_.a.n.a<e<TranscodeType>> implements Cloneable {
    public final Context A;
    public final f B;
    public final Class<TranscodeType> C;
    public final d D;

    @NonNull
    public g<?, ? super TranscodeType> E;

    @Nullable
    public Object F;

    @Nullable
    public List<glide.g_.a.n.d<TranscodeType>> G;

    @Nullable
    public e<TranscodeType> H;

    @Nullable
    public e<TranscodeType> I;

    @Nullable
    public Float J;
    public boolean K = true;
    public boolean L;
    public boolean M;

    /* compiled from: RequestBuilder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Priority.values().length];
            b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        new glide.g_.a.n.e().g(h.f1116c).a0(Priority.LOW).i0(true);
    }

    @SuppressLint({"CheckResult"})
    public e(@NonNull b bVar, f fVar, Class<TranscodeType> cls, Context context) {
        this.B = fVar;
        this.C = cls;
        this.A = context;
        this.E = fVar.p(cls);
        this.D = bVar.i();
        w0(fVar.n());
        b(fVar.o());
    }

    @NonNull
    public k<ImageView, TranscodeType> A0(@NonNull ImageView imageView) {
        e<TranscodeType> eVar;
        j.a();
        i.d(imageView);
        if (!M() && K() && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    eVar = e().P();
                    break;
                case 2:
                    eVar = e().Q();
                    break;
                case 3:
                case 4:
                case 5:
                    eVar = e().R();
                    break;
                case 6:
                    eVar = e().Q();
                    break;
            }
            k<ImageView, TranscodeType> a2 = this.D.a(imageView, this.C);
            y0(a2, null, eVar, glide.g_.a.p.d.b());
            return a2;
        }
        eVar = this;
        k<ImageView, TranscodeType> a22 = this.D.a(imageView, this.C);
        y0(a22, null, eVar, glide.g_.a.p.d.b());
        return a22;
    }

    public final boolean B0(glide.g_.a.n.a<?> aVar, glide.g_.a.n.c cVar) {
        return !aVar.F() && cVar.i();
    }

    @NonNull
    @CheckResult
    public e<TranscodeType> C0(@Nullable glide.g_.a.n.d<TranscodeType> dVar) {
        this.G = null;
        p0(dVar);
        return this;
    }

    @NonNull
    @CheckResult
    public e<TranscodeType> D0(@Nullable File file) {
        H0(file);
        return this;
    }

    @NonNull
    @CheckResult
    public e<TranscodeType> E0(@Nullable @DrawableRes @RawRes Integer num) {
        H0(num);
        return b(glide.g_.a.n.e.r0(glide.g_.a.o.a.c(this.A)));
    }

    @NonNull
    @CheckResult
    public e<TranscodeType> F0(@Nullable Object obj) {
        H0(obj);
        return this;
    }

    @NonNull
    @CheckResult
    public e<TranscodeType> G0(@Nullable String str) {
        H0(str);
        return this;
    }

    @NonNull
    public final e<TranscodeType> H0(@Nullable Object obj) {
        this.F = obj;
        this.L = true;
        return this;
    }

    public final glide.g_.a.n.c I0(Object obj, glide.g_.a.n.h.j<TranscodeType> jVar, glide.g_.a.n.d<TranscodeType> dVar, glide.g_.a.n.a<?> aVar, RequestCoordinator requestCoordinator, g<?, ? super TranscodeType> gVar, Priority priority, int i, int i2, Executor executor) {
        Context context = this.A;
        d dVar2 = this.D;
        return SingleRequest.w(context, dVar2, obj, this.F, this.C, aVar, i, i2, priority, jVar, dVar, this.G, requestCoordinator, dVar2.f(), gVar.c(), executor);
    }

    @NonNull
    public glide.g_.a.n.h.j<TranscodeType> J0() {
        return K0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public glide.g_.a.n.h.j<TranscodeType> K0(int i, int i2) {
        glide.g_.a.n.h.g i3 = glide.g_.a.n.h.g.i(this.B, i, i2);
        x0(i3);
        return i3;
    }

    @NonNull
    @CheckResult
    public e<TranscodeType> p0(@Nullable glide.g_.a.n.d<TranscodeType> dVar) {
        if (dVar != null) {
            if (this.G == null) {
                this.G = new ArrayList();
            }
            this.G.add(dVar);
        }
        return this;
    }

    @Override // glide.g_.a.n.a
    @NonNull
    @CheckResult
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public e<TranscodeType> b(@NonNull glide.g_.a.n.a<?> aVar) {
        i.d(aVar);
        return (e) super.b(aVar);
    }

    public final glide.g_.a.n.c r0(glide.g_.a.n.h.j<TranscodeType> jVar, @Nullable glide.g_.a.n.d<TranscodeType> dVar, glide.g_.a.n.a<?> aVar, Executor executor) {
        return s0(new Object(), jVar, dVar, null, this.E, aVar.x(), aVar.u(), aVar.t(), aVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final glide.g_.a.n.c s0(Object obj, glide.g_.a.n.h.j<TranscodeType> jVar, @Nullable glide.g_.a.n.d<TranscodeType> dVar, @Nullable RequestCoordinator requestCoordinator, g<?, ? super TranscodeType> gVar, Priority priority, int i, int i2, glide.g_.a.n.a<?> aVar, Executor executor) {
        RequestCoordinator requestCoordinator2;
        RequestCoordinator requestCoordinator3;
        if (this.I != null) {
            requestCoordinator3 = new glide.g_.a.n.b(obj, requestCoordinator);
            requestCoordinator2 = requestCoordinator3;
        } else {
            requestCoordinator2 = null;
            requestCoordinator3 = requestCoordinator;
        }
        glide.g_.a.n.c t0 = t0(obj, jVar, dVar, requestCoordinator3, gVar, priority, i, i2, aVar, executor);
        if (requestCoordinator2 == null) {
            return t0;
        }
        int u = this.I.u();
        int t = this.I.t();
        if (j.s(i, i2) && !this.I.N()) {
            u = aVar.u();
            t = aVar.t();
        }
        e<TranscodeType> eVar = this.I;
        glide.g_.a.n.b bVar = requestCoordinator2;
        bVar.o(t0, eVar.s0(obj, jVar, dVar, bVar, eVar.E, eVar.x(), u, t, this.I, executor));
        return bVar;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [glide.g_.a.n.a] */
    public final glide.g_.a.n.c t0(Object obj, glide.g_.a.n.h.j<TranscodeType> jVar, glide.g_.a.n.d<TranscodeType> dVar, @Nullable RequestCoordinator requestCoordinator, g<?, ? super TranscodeType> gVar, Priority priority, int i, int i2, glide.g_.a.n.a<?> aVar, Executor executor) {
        Priority v0;
        e<TranscodeType> eVar = this.H;
        if (eVar != null) {
            if (!this.M) {
                g<?, ? super TranscodeType> gVar2 = eVar.K ? gVar : eVar.E;
                if (eVar.G()) {
                    v0 = this.H.x();
                } else {
                    v0 = v0(priority);
                }
                Priority priority2 = v0;
                int u = this.H.u();
                int t = this.H.t();
                if (j.s(i, i2) && !this.H.N()) {
                    u = aVar.u();
                    t = aVar.t();
                }
                glide.g_.a.n.g gVar3 = new glide.g_.a.n.g(obj, requestCoordinator);
                glide.g_.a.n.c I0 = I0(obj, jVar, dVar, aVar, gVar3, gVar, priority, i, i2, executor);
                this.M = true;
                e<TranscodeType> eVar2 = this.H;
                glide.g_.a.n.c s0 = eVar2.s0(obj, jVar, dVar, gVar3, gVar2, priority2, u, t, eVar2, executor);
                this.M = false;
                gVar3.n(I0, s0);
                return gVar3;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        if (this.J != null) {
            glide.g_.a.n.g gVar4 = new glide.g_.a.n.g(obj, requestCoordinator);
            gVar4.n(I0(obj, jVar, dVar, aVar, gVar4, gVar, priority, i, i2, executor), I0(obj, jVar, dVar, aVar.e().h0(this.J.floatValue()), gVar4, gVar, v0(priority), i, i2, executor));
            return gVar4;
        }
        return I0(obj, jVar, dVar, aVar, requestCoordinator, gVar, priority, i, i2, executor);
    }

    @Override // glide.g_.a.n.a
    @CheckResult
    /* renamed from: u0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e<TranscodeType> e() {
        e<TranscodeType> eVar = (e) super.e();
        eVar.E = (g<?, ? super TranscodeType>) eVar.E.clone();
        return eVar;
    }

    @NonNull
    public final Priority v0(@NonNull Priority priority) {
        int i = a.b[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i != 3 && i != 4) {
            throw new IllegalArgumentException("unknown priority: " + x());
        }
        return Priority.IMMEDIATE;
    }

    @SuppressLint({"CheckResult"})
    public final void w0(List<glide.g_.a.n.d<Object>> list) {
        Iterator<glide.g_.a.n.d<Object>> it = list.iterator();
        while (it.hasNext()) {
            p0((glide.g_.a.n.d) it.next());
        }
    }

    @NonNull
    public <Y extends glide.g_.a.n.h.j<TranscodeType>> Y x0(@NonNull Y y) {
        z0(y, null, glide.g_.a.p.d.b());
        return y;
    }

    public final <Y extends glide.g_.a.n.h.j<TranscodeType>> Y y0(@NonNull Y y, @Nullable glide.g_.a.n.d<TranscodeType> dVar, glide.g_.a.n.a<?> aVar, Executor executor) {
        i.d(y);
        if (this.L) {
            glide.g_.a.n.c r0 = r0(y, dVar, aVar, executor);
            glide.g_.a.n.c request = y.getRequest();
            if (r0.d(request) && !B0(aVar, request)) {
                i.d(request);
                if (!request.isRunning()) {
                    request.begin();
                }
                return y;
            }
            this.B.l(y);
            y.c(r0);
            this.B.z(y, r0);
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @NonNull
    public <Y extends glide.g_.a.n.h.j<TranscodeType>> Y z0(@NonNull Y y, @Nullable glide.g_.a.n.d<TranscodeType> dVar, Executor executor) {
        y0(y, dVar, this, executor);
        return y;
    }
}
