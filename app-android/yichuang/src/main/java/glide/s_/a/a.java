package glide.s_.a;

import android.content.Context;
import android.opengl.GLES20;
import android.text.TextUtils;
import com.meicam.effect.sdk.NvsEffect;
import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.effect.sdk.NvsVideoEffect;
import com.meicam.sdk.NvsARSceneManipulate;
import com.meishe.nveffectkit.constants.NveDetectionModelType;
import com.meishe.nveffectkit.render.NveRenderConfig;
import com.meishe.nveffectkit.render.enumeration.NveCoreFlags;
import com.meishe.nveffectkit.render.enumeration.NveTextureLayout;
import glide.s_.a.i.c;
import glide.s_.a.i.f;
import glide.s_.a.l.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: NveEffectKit.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static final String q = "a";
    public final Object a;
    public Context b;
    public NvsEffectSdkContext c;
    public NvsARSceneManipulate.NvsARSceneManipulateCallback d;
    public glide.s_.a.b.a e;

    /* renamed from: f, reason: collision with root package name */
    public glide.s_.a.k.a f401f;
    public glide.s_.a.f.a g;
    public glide.s_.a.g.a h;
    public glide.s_.a.h.a i;
    public glide.s_.a.j.a j;
    public List<NvsEffect> k;
    public List<NvsEffect> l;
    public List<NvsEffect> m;
    public List<NvsEffect> n;
    public glide.s_.a.i.a o;
    public boolean p;

    /* compiled from: NveEffectKit.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a();
    }

    public a() {
        this.a = new Object();
    }

    public static a e() {
        return b.a;
    }

    public void a(glide.s_.a.e.a aVar) {
        synchronized (this.a) {
            if (aVar != null) {
                if (aVar.g() != null && !aVar.g().isEmpty()) {
                    glide.s_.a.c.d.a_.g().a(aVar);
                    return;
                }
            }
            d.c(q, "addFilter: filter is error!");
        }
    }

    public void b() {
        synchronized (this.a) {
            o();
            m();
            glide.s_.a.i.a aVar = this.o;
            if (aVar != null) {
                aVar.c();
            }
            List<NvsEffect> list = this.m;
            if (list != null) {
                list.clear();
            }
            List<NvsEffect> list2 = this.n;
            if (list2 != null) {
                list2.clear();
            }
            glide.s_.a.c.c.b.c().b();
            glide.s_.a.c.d.a_.g().c();
            glide.s_.a.c.i.a.b().a();
            glide.s_.a.c.j.a.b().a();
        }
    }

    public void c() {
        if (this.p) {
            return;
        }
        this.p = true;
        List<NvsEffect> list = this.k;
        if (list != null) {
            list.clear();
            this.k = null;
        }
        List<NvsEffect> list2 = this.l;
        if (list2 != null) {
            list2.clear();
            this.l = null;
        }
        List<NvsEffect> list3 = this.m;
        if (list3 != null) {
            list3.clear();
            this.m = null;
        }
        List<NvsEffect> list4 = this.n;
        if (list4 != null) {
            list4.clear();
            this.n = null;
        }
        n();
        if (NvsEffectSdkContext.hasARModule() == 1) {
            NvsEffectSdkContext.closeHumanDetection();
        }
        NvsEffectSdkContext.close();
    }

    public final void d() {
        List<NvsEffect> list = this.l;
        if (list == null) {
            return;
        }
        list.clear();
        List<NvsEffect> list2 = this.n;
        if (list2 != null && !list2.isEmpty()) {
            this.l.addAll(this.n);
        }
        this.l.addAll(glide.s_.a.c.e.a.d().c());
        this.l.addAll(glide.s_.a.c.d.a_.g().d());
    }

    public final void f(boolean z) {
        List<NvsEffect> list = this.k;
        if (list == null) {
            return;
        }
        list.clear();
        glide.s_.a.j.a aVar = this.j;
        if (aVar != null && aVar.b()) {
            this.k.add(0, glide.s_.a.c.j.a.b().c());
        }
        if (z) {
            this.k.addAll(glide.s_.a.c.c.b.c().d());
            this.k.addAll(glide.s_.a.c.e.a.d().e());
        }
        List<NvsEffect> list2 = this.m;
        if (list2 != null && !list2.isEmpty()) {
            this.k.addAll(this.m);
        }
        this.k.addAll(glide.s_.a.c.d.a_.g().e());
    }

    public boolean g(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            d.c(q, "The SDK authorization file is empty");
            return false;
        }
        this.b = context;
        try {
            Class.forName("com.meicam.sdk.NvsStreamingContext").getMethod("init", Context.class, String.class, Integer.TYPE).invoke(null, context, str, 0);
        } catch (Exception unused) {
            d.c(q, "Not a NvsStreamingContext SDK!");
        }
        NvsEffectSdkContext init = NvsEffectSdkContext.init(context, str, 0);
        this.c = init;
        return init != null && init.isSdkAuthorised();
    }

    public final boolean h() {
        glide.s_.a.k.a aVar;
        glide.s_.a.g.a aVar2;
        glide.s_.a.f.a aVar3;
        glide.s_.a.h.a aVar4;
        glide.s_.a.b.a aVar5 = this.e;
        return (aVar5 != null && aVar5.b()) || ((aVar = this.f401f) != null && aVar.b()) || (((aVar2 = this.h) != null && aVar2.b()) || (((aVar3 = this.g) != null && aVar3.b() && glide.s_.a.c.e.a.d().f()) || ((aVar4 = this.i) != null && aVar4.b())));
    }

    public boolean i(Context context, NveDetectionModelType nveDetectionModelType, String str) {
        if (this.c == null) {
            d.c(q, "Please init the SDK first");
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            return glide.s_.a.c.g.a.a(context, nveDetectionModelType, str);
        }
        d.c(q, "The Model Path file is empty");
        return false;
    }

    public void j() {
        k(NveCoreFlags.NVE_CORE_FLAGS_SUPPORT_8K.getFlags() | NveCoreFlags.NVE_CORE_FLAGS_CREATE_GLCONTEXT_IF_NEED.getFlags());
    }

    public void k(int i) {
        if (this.c == null) {
            d.c(q, "initialize: Please init the SDK first");
            return;
        }
        synchronized (this.a) {
            this.p = false;
            this.k = new ArrayList();
            this.l = new ArrayList();
            glide.s_.a.i.a aVar = new glide.s_.a.i.a();
            this.o = aVar;
            aVar.m(i);
            this.o.n(this.b, this.c);
        }
    }

    public void l(glide.s_.a.i.d dVar) {
        glide.s_.a.i.a aVar = this.o;
        if (aVar != null) {
            aVar.j(dVar);
        }
    }

    public final void m() {
        d();
        List<NvsEffect> list = this.l;
        if (list == null || list.isEmpty()) {
            return;
        }
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        glide.s_.a.l.a.b("releaseDiscardedEffect");
        for (NvsEffect nvsEffect : this.l) {
            if (nvsEffect != null) {
                this.o.f().clearEffectResources(nvsEffect);
                nvsEffect.release();
            }
        }
        this.l.clear();
        glide.s_.a.c.e.a.d().g();
        glide.s_.a.c.d.a_.g().h();
        GLES20.glBindFramebuffer(36160, iArr[0]);
    }

    public final void n() {
        glide.s_.a.b.a aVar = this.e;
        if (aVar != null) {
            aVar.c();
            this.e = null;
        }
        glide.s_.a.k.a aVar2 = this.f401f;
        if (aVar2 != null) {
            aVar2.c();
            this.f401f = null;
        }
        glide.s_.a.f.a aVar3 = this.g;
        if (aVar3 != null) {
            aVar3.c();
            this.g = null;
        }
        glide.s_.a.g.a aVar4 = this.h;
        if (aVar4 != null) {
            aVar4.c();
            this.h = null;
        }
        glide.s_.a.h.a aVar5 = this.i;
        if (aVar5 != null) {
            aVar5.c();
            this.i = null;
        }
        glide.s_.a.j.a aVar6 = this.j;
        if (aVar6 != null) {
            aVar6.c();
        }
    }

    public final void o() {
        f(true);
        if (this.k != null) {
            List<NvsVideoEffect> d = glide.s_.a.c.i.a.b().d();
            if (!d.isEmpty()) {
                this.k.addAll(d);
            }
            if (this.k.isEmpty()) {
                return;
            }
            for (NvsEffect nvsEffect : this.k) {
                if (nvsEffect != null) {
                    this.o.f().clearEffectResources(nvsEffect);
                    nvsEffect.release();
                }
            }
            this.k.clear();
            glide.s_.a.c.e.a.d().h();
        }
    }

    public void p(glide.s_.a.e.a aVar) {
        synchronized (this.a) {
            if (aVar != null) {
                if (aVar.g() != null && !aVar.g().isEmpty()) {
                    glide.s_.a.c.d.a_.g().i(aVar.g());
                    return;
                }
            }
            d.c(q, "removeFilter: filter is error!");
        }
    }

    public glide.s_.a.i.d q(c cVar) {
        synchronized (this.a) {
            if (cVar == null) {
                d.c(q, "renderEffect: NvRenderInput is null!");
                return null;
            }
            if (this.p) {
                d.c(q, "renderEffect: Has Destroyed , No Render!");
                return null;
            }
            if (this.k == null) {
                d.c(q, "renderEffect: RenderEffects is null!");
                return null;
            }
            if (this.o == null) {
                d.c(q, "renderEffect: NvEffectRender is null!");
                return null;
            }
            f(h());
            w(cVar);
            glide.s_.a.i.d k = this.o.k(cVar, this.k);
            m();
            return k;
        }
    }

    public void r(glide.s_.a.b.a aVar) {
        synchronized (this.a) {
            this.e = aVar;
            x();
            glide.s_.a.c.c.b.c().a(aVar);
        }
    }

    public void s(glide.s_.a.h.a aVar) {
        synchronized (this.a) {
            this.i = aVar;
            x();
            glide.s_.a.c.h.a.b().a(aVar);
        }
    }

    public void t(glide.s_.a.f.a aVar) {
        synchronized (this.a) {
            this.g = aVar;
            x();
            glide.s_.a.c.e.a.d().b(aVar);
        }
    }

    public void u(glide.s_.a.g.a aVar) {
        synchronized (this.a) {
            this.h = aVar;
            x();
            glide.s_.a.c.f.a_.c().a(aVar);
        }
    }

    public void v(glide.s_.a.k.a aVar) {
        synchronized (this.a) {
            this.f401f = aVar;
            x();
            glide.s_.a.c.k.a.c().a(aVar);
        }
    }

    public final void w(c cVar) {
        f f2;
        NveRenderConfig a = cVar.a();
        if (a != null && a.c() == NveRenderConfig.NveRenderMode.TEXTURE_TEXTURE && (f2 = cVar.f()) != null && f2.d() == NveTextureLayout.UP_SIDE_DOWN) {
            this.k.add(glide.s_.a.c.i.a.b().c());
        }
    }

    public final void x() {
        glide.s_.a.g.a aVar;
        glide.s_.a.h.a aVar2 = this.i;
        int i = (aVar2 == null || !aVar2.b()) ? 0 : 1;
        glide.s_.a.k.a aVar3 = this.f401f;
        if (aVar3 != null && aVar3.b()) {
            i |= 4;
        }
        glide.s_.a.b.a aVar4 = this.e;
        if (aVar4 != null && aVar4.b()) {
            i |= 2;
        }
        glide.s_.a.f.a aVar5 = this.g;
        if ((aVar5 != null && aVar5.b()) || ((aVar = this.h) != null && aVar.b())) {
            i |= 8;
        }
        d.c(q, "use: " + i);
        if (i != 0) {
            glide.s_.a.c.b.a.e().f(i, this.d);
        }
    }
}
