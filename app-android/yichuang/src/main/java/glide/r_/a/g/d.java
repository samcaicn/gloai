package glide.r_.a.g;

import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.media.AudioAttributes;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.TextView;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.LanSongSDK.box.LSOScaleType;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.MarqueeTemplateBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.view.LSOLayerProstectArea;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.a_.c_.c1;
import glide.a_.c_.m1;
import glide.a_.c_.v0;
import glide.a_.c_.y0;
import glide.q_.b.i.b;
import glide.r_.a.d.u0;
import glide.r_.a.d.w0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LmZbManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    public float A;
    public m1 B;
    public m1 C;
    public final Handler D;
    public boolean E;
    public i0 F;
    public boolean G;
    public Timer H;
    public int I;
    public int J;
    public int K;
    public Timer L;
    public Timer M;
    public Timer N;
    public Timer O;
    public Timer P;
    public Timer Q;
    public Timer R;
    public boolean S;
    public boolean U;
    public Timer Z;
    public LSOLayerTouchViewCustom a;
    public Timer a0;
    public LSOSegmentLiveTest b;
    public boolean b0;
    public PendantView c;
    public long c0;
    public TextView d;
    public long d0;
    public TextView e;
    public long e0;

    /* renamed from: f, reason: collision with root package name */
    public TextView f355f;
    public long f0;
    public TextView g;
    public long g0;
    public ZbSettingConfig h;
    public long h0;
    public long i0;
    public m1 j;
    public long j0;
    public m1 k;
    public float k0;
    public LSOLayerProstectArea l;
    public float l0;
    public RectF m;
    public TipPop n;
    public BgBean o;
    public boolean p;
    public m1 q;
    public m1 r;
    public m1 s;
    public m1 t;
    public m1 u;
    public boolean v;
    public int w;
    public float x;
    public float y;
    public float z;
    public final Map<String, PendantCustomEntity> i = new HashMap();
    public final List<PendantCustomEntity> T = new ArrayList();
    public final HashMap<PendantCustomEntity, m1> V = new HashMap<>();
    public final HashMap<PendantCustomEntity, m1> W = new HashMap<>();
    public final Map<PendantCustomEntity, m1> X = new ConcurrentHashMap();
    public Map<Integer, glide.q_.b.i.b> Y = new HashMap();
    public int m0 = 0;

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public final /* synthetic */ glide.a_.c_.k a;
        public final /* synthetic */ m1 b;
        public final /* synthetic */ PendantCustomEntity c;

        public a(glide.a_.c_.k kVar, m1 m1Var, PendantCustomEntity pendantCustomEntity) {
            this.a = kVar;
            this.b = m1Var;
            this.c = pendantCustomEntity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            glide.a_.c_.k kVar = this.a;
            if (kVar != null) {
                kVar.start();
            }
            d.this.t1(this.b, this.c);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 implements LSOLayerTouchViewCustom.q {
        public a0() {
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.q
        public void a(String str) {
            if (str.contains("放大")) {
                if (!d.this.r0()) {
                    d.this.b.getCameraLayer().j0();
                }
                if (!glide.r_.a.n.d.d) {
                    d.this.a.W();
                }
            }
            glide.w_.a.m.b.f(str);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TimerTask {
        public final /* synthetic */ glide.a_.c_.k a;
        public final /* synthetic */ m1 b;
        public final /* synthetic */ PendantCustomEntity c;

        public b(glide.a_.c_.k kVar, m1 m1Var, PendantCustomEntity pendantCustomEntity) {
            this.a = kVar;
            this.b = m1Var;
            this.c = pendantCustomEntity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            glide.a_.c_.k kVar = this.a;
            if (kVar != null) {
                kVar.start();
            }
            d.this.t1(this.b, this.c);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 implements glide.q_.a.a {
        public b0() {
        }

        @Override // glide.q_.a.a
        public void a(m1 m1Var) {
            PendantCustomEntity pendantCustomEntity;
            if (m1Var == null || TextUtils.isEmpty(m1Var.T()) || (pendantCustomEntity = (PendantCustomEntity) d.this.i.get(m1Var.T())) == null) {
                return;
            }
            glide.w_.a.m.a.b("aacc", "updatePendantInfo");
            d.this.M1(pendantCustomEntity, m1Var);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TimerTask {
        public final /* synthetic */ glide.a_.c_.k a;
        public final /* synthetic */ m1 b;
        public final /* synthetic */ PendantCustomEntity c;

        public c(glide.a_.c_.k kVar, m1 m1Var, PendantCustomEntity pendantCustomEntity) {
            this.a = kVar;
            this.b = m1Var;
            this.c = pendantCustomEntity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            glide.a_.c_.k kVar = this.a;
            if (kVar != null) {
                kVar.start();
            }
            d.this.t1(this.b, this.c);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 implements glide.r_.a.f.c {

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.a_.c_.d0 {
            public final /* synthetic */ PendantCustomEntity a;

            /* compiled from: LmZbManager.java */
            /* renamed from: glide.r_.a.g.d$c0$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0176a implements b.InterfaceC0171b {
                public final /* synthetic */ m1 a;
                public final /* synthetic */ glide.q_.b.i.b b;

                /* compiled from: LmZbManager.java */
                /* renamed from: glide.r_.a.g.d$c0$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0177a implements g0 {
                    public C0177a() {
                    }

                    @Override // glide.r_.a.g.d.g0
                    public void a(boolean z) {
                        if (z && !a.this.a.isRelevance()) {
                            glide.r_.a.n.d.a(a.this.a);
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(a.this.a);
                        q.a.a.c.c().l(new glide.r_.a.d.d(arrayList, 1));
                    }
                }

                public C0176a(m1 m1Var, glide.q_.b.i.b bVar) {
                    this.a = m1Var;
                    this.b = bVar;
                }

                @Override // glide.q_.b.i.b.InterfaceC0171b
                public void a(long j) {
                    glide.w_.a.m.a.b("aaxx", "手动加载挂件设置的decoder");
                    d.this.Y.put(Integer.valueOf(this.a.hashCode()), this.b);
                    this.a.D0(this.b.getWidth(), this.b.getHeight());
                    q.a.a.c.c().l(new glide.r_.a.d.g(1));
                    if (a.this.a.getPendantWidth() == 0.0f || a.this.a.getPendantHeight() == 0.0f) {
                        a aVar = a.this;
                        d dVar = d.this;
                        dVar.v1(this.a, aVar.a, glide.r_.a.g.a.c, glide.r_.a.g.a.d, dVar.o, this.b.getWidth(), this.b.getHeight());
                    }
                    a aVar2 = a.this;
                    d.this.G1(this.a, aVar2.a, new C0177a());
                }
            }

            /* compiled from: LmZbManager.java */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements y0 {
                public final /* synthetic */ m1 a;

                /* compiled from: LmZbManager.java */
                /* renamed from: glide.r_.a.g.d$c0$a$b$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0178a implements g0 {
                    public C0178a() {
                    }

                    @Override // glide.r_.a.g.d.g0
                    public void a(boolean z) {
                        if (z && !a.this.a.isRelevance()) {
                            glide.r_.a.n.d.a(a.this.a);
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(a.this.a);
                        q.a.a.c.c().l(new glide.r_.a.d.d(arrayList, 1));
                    }
                }

                public b(m1 m1Var) {
                    this.a = m1Var;
                }

                public void a(m1 m1Var, int i, int i2) {
                    q.a.a.c.c().l(new glide.r_.a.d.g(1));
                    if (a.this.a.getPendantWidth() == 0.0f || a.this.a.getPendantHeight() == 0.0f) {
                        a aVar = a.this;
                        d dVar = d.this;
                        dVar.u1(this.a, aVar.a, glide.r_.a.g.a.c, glide.r_.a.g.a.d, dVar.o);
                    }
                    a aVar2 = a.this;
                    d.this.G1(m1Var, aVar2.a, new C0178a());
                }

                public void onError(String str) {
                    glide.w_.a.m.a.b("aaat", "设置挂件层失败:" + str);
                }
            }

            public a(PendantCustomEntity pendantCustomEntity) {
                this.a = pendantCustomEntity;
            }

            public void a(m1 m1Var) {
                m1Var.E0(this.a.getId() + "");
                m1Var.w0(this.a.getTier());
                if (TextUtils.equals("T1", this.a.getTier())) {
                    d.this.V.clear();
                    d.this.V.put(this.a, m1Var);
                    glide.w_.a.m.a.b("aaat", "贴纸初步添加完成");
                }
                d.this.A1("", true);
                if (!this.a.isSvga()) {
                    m1Var.J0(this.a.getPendantBgPath(), glide.w_.a.m.i.a("is_open_voice_alarm") ? new AudioAttributes.Builder().setUsage(4).setContentType(2).build() : null, new b(m1Var));
                    return;
                }
                glide.q_.b.i.b bVar = new glide.q_.b.i.b(d.this.c.getContext(), this.a.getPendantBgPath());
                bVar.t(new C0176a(m1Var, bVar));
                bVar.r();
            }

            public void onError(String str) {
                glide.w_.a.m.a.b("aaat", "挂件添加失败：" + str);
            }
        }

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements v0 {
            public final /* synthetic */ PendantCustomEntity a;
            public final /* synthetic */ m1 b;

            public b(PendantCustomEntity pendantCustomEntity, m1 m1Var) {
                this.a = pendantCustomEntity;
                this.b = m1Var;
            }

            public void onError(String str) {
            }

            public void onSuccess() {
                glide.w_.a.m.a.b("ddd", "挂件删除成功");
                glide.r_.a.n.d.p(this.a);
                glide.r_.a.n.d.o(this.a);
                if (!TextUtils.isEmpty(this.b.T())) {
                    d.this.i.remove(this.b.T());
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.a);
                d.this.Y.remove(Integer.valueOf(this.b.hashCode()));
                q.a.a.c.c().l(new glide.r_.a.d.g(2));
                q.a.a.c.c().l(new glide.r_.a.d.d(arrayList, 2));
                d dVar = d.this;
                dVar.T0(dVar.b.getOverLayerList());
            }
        }

        public c0() {
        }

        @Override // glide.r_.a.f.c
        public void a(PendantCustomEntity pendantCustomEntity) {
            PendantCustomEntity pendantCustomEntity2;
            for (m1 m1Var : d.this.b.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var.T()) && (pendantCustomEntity2 = (PendantCustomEntity) d.this.i.get(m1Var.T())) != null && pendantCustomEntity2.equals(pendantCustomEntity)) {
                    glide.a_.c_.k V = m1Var.V();
                    if (V != null) {
                        if (pendantCustomEntity.isPlay()) {
                            V.start();
                        } else {
                            V.pause();
                        }
                        glide.r_.a.d.b0 b0Var = new glide.r_.a.d.b0(4);
                        b0Var.c(pendantCustomEntity);
                        q.a.a.c.c().l(b0Var);
                        return;
                    }
                    return;
                }
            }
        }

        @Override // glide.r_.a.f.c
        public void b() {
            d.this.Y(null);
        }

        @Override // glide.r_.a.f.c
        public void c(PendantCustomEntity pendantCustomEntity) {
            for (m1 m1Var : d.this.b.getOverLayerList()) {
                if (glide.r_.a.p.g0.a(m1Var.T()) && pendantCustomEntity.getId().equals(Long.valueOf(m1Var.T()))) {
                    d.this.M1(pendantCustomEntity, m1Var);
                }
            }
        }

        @Override // glide.r_.a.f.c
        public void d(PendantCustomEntity pendantCustomEntity) {
        }

        @Override // glide.r_.a.f.c
        public void e(PendantCustomEntity pendantCustomEntity) {
            d.this.a.W();
            String tier = pendantCustomEntity.getTier();
            tier.hashCode();
            char c = 65535;
            switch (tier.hashCode()) {
                case 65:
                    if (tier.equals("A")) {
                        c = 0;
                        break;
                    }
                    break;
                case 66:
                    if (tier.equals("B")) {
                        c = 1;
                        break;
                    }
                    break;
                case 67:
                    if (tier.equals("C")) {
                        c = 2;
                        break;
                    }
                    break;
                case 85:
                    if (tier.equals("U")) {
                        c = 3;
                        break;
                    }
                    break;
                case 86:
                    if (tier.equals("V")) {
                        c = 4;
                        break;
                    }
                    break;
                case 87:
                    if (tier.equals("W")) {
                        c = 5;
                        break;
                    }
                    break;
                case 2653:
                    if (tier.equals("T1")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    d.this.a();
                    break;
                case 1:
                    d.this.R();
                    break;
                case 2:
                    d.this.T();
                    break;
                case 3:
                    d.this.J1();
                    break;
                case 4:
                    d.this.N1();
                    break;
                case 5:
                    d.this.O1();
                    break;
                case 6:
                    d.this.H1();
                    break;
            }
            for (m1 m1Var : d.this.b.getOverLayerList()) {
                String T = m1Var.T();
                if (!TextUtils.isEmpty(T) && Long.parseLong(T) == pendantCustomEntity.getId().longValue()) {
                    m1Var.F0(8);
                    glide.a_.c_.k V = m1Var.V();
                    if (V != null) {
                        V.b(0.0f);
                        V.a((c1) null);
                    }
                    d.this.b.releaseLayer(m1Var, new b(pendantCustomEntity, m1Var));
                    return;
                }
            }
        }

        @Override // glide.r_.a.f.c
        public void f(boolean z, PendantCustomEntity pendantCustomEntity) {
            PendantCustomEntity pendantCustomEntity2;
            if (d.this.r0()) {
                return;
            }
            if (d.this.a != null) {
                d.this.a.W();
            }
            if (pendantCustomEntity.getIsFullScreen()) {
                return;
            }
            m1 m1Var = null;
            ArrayList arrayList = new ArrayList();
            for (m1 m1Var2 : d.this.b.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var2.T()) && (pendantCustomEntity2 = (PendantCustomEntity) d.this.i.get(m1Var2.T())) != null) {
                    if (pendantCustomEntity2.getIsFullScreen()) {
                        arrayList.add(m1Var2);
                    }
                    if (pendantCustomEntity2.equals(pendantCustomEntity)) {
                        m1Var = m1Var2;
                    }
                }
            }
            if (m1Var != null) {
                List<m1> overLayerList = d.this.b.getOverLayerList();
                overLayerList.removeAll(arrayList);
                int indexOf = overLayerList.indexOf(m1Var);
                if (indexOf < 0) {
                    return;
                }
                if (!z) {
                    if (d.this.j != null && indexOf <= 1) {
                        return;
                    }
                    if (indexOf > 0) {
                        overLayerList.remove(m1Var);
                        overLayerList.add(indexOf - 1, m1Var);
                    }
                } else if (overLayerList.size() - 1 > indexOf) {
                    overLayerList.remove(m1Var);
                    overLayerList.add(indexOf + 1, m1Var);
                }
                overLayerList.addAll(arrayList);
                d.this.b.setOverLayList(overLayerList);
            }
        }

        @Override // glide.r_.a.f.c
        public void g(PendantCustomEntity pendantCustomEntity, int i) {
            PendantCustomEntity pendantCustomEntity2;
            if (d.this.r0()) {
                return;
            }
            if (d.this.a != null && !d.this.E) {
                d.this.a.W();
            }
            m1 m1Var = null;
            Iterator<m1> it = d.this.b.getOverLayerList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m1 next = it.next();
                if (!TextUtils.isEmpty(next.T()) && (pendantCustomEntity2 = (PendantCustomEntity) d.this.i.get(next.T())) != null && pendantCustomEntity2.equals(pendantCustomEntity)) {
                    m1Var = next;
                    break;
                }
            }
            if (m1Var != null) {
                switch (i) {
                    case 600:
                        float z0 = d.this.z0(System.currentTimeMillis(), m1Var);
                        if (d.this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                            float f2 = -z0;
                            d.this.a.z0(f2, f2);
                            return;
                        }
                        return;
                    case 601:
                        float O0 = d.this.O0(System.currentTimeMillis(), m1Var);
                        if (d.this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                            d.this.a.z0(O0, -O0);
                            return;
                        }
                        return;
                    case 602:
                        float x0 = d.this.x0(System.currentTimeMillis(), m1Var);
                        if (d.this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                            d.this.a.z0(-x0, x0);
                            return;
                        }
                        return;
                    case 603:
                        float M0 = d.this.M0(System.currentTimeMillis(), m1Var);
                        if (d.this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                            d.this.a.z0(M0, M0);
                            return;
                        }
                        return;
                    case 604:
                        float I1 = d.this.I1(System.currentTimeMillis(), m1Var);
                        if (d.this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                            d.this.a.z0(0.0f, I1);
                            return;
                        }
                        return;
                    case 605:
                        float S = d.this.S(System.currentTimeMillis(), m1Var);
                        if (d.this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                            d.this.a.z0(0.0f, S);
                            return;
                        }
                        return;
                    case 606:
                        float y0 = d.this.y0(System.currentTimeMillis(), m1Var);
                        if (d.this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                            d.this.a.z0(y0, 0.0f);
                            return;
                        }
                        return;
                    case 607:
                        float N0 = d.this.N0(System.currentTimeMillis(), m1Var);
                        if (d.this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                            d.this.a.z0(N0, 0.0f);
                            return;
                        }
                        return;
                    case 608:
                    default:
                        return;
                    case 609:
                        d.this.F0(50, m1Var, pendantCustomEntity);
                        return;
                    case 610:
                        d.this.F0(-50, m1Var, pendantCustomEntity);
                        return;
                }
            }
        }

        @Override // glide.r_.a.f.c
        public void h(PendantCustomEntity pendantCustomEntity) {
            d.this.E0(pendantCustomEntity);
        }

        @Override // glide.r_.a.f.c
        public void i(PendantCustomEntity pendantCustomEntity) {
            if (TextUtils.isEmpty(pendantCustomEntity.getTier())) {
                glide.w_.a.m.a.b("ddd", "层级不存在，不添加");
            } else if (!glide.r_.a.n.d.b(pendantCustomEntity)) {
                glide.w_.a.m.a.b("ddd", "挂件正在设置");
            } else if (d.this.b != null) {
                d.this.b.addForeGroundLayer(new a(pendantCustomEntity));
            }
        }
    }

    /* compiled from: LmZbManager.java */
    /* renamed from: glide.r_.a.g.d$d, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0179d extends TimerTask {
        public final /* synthetic */ glide.a_.c_.k a;
        public final /* synthetic */ m1 b;
        public final /* synthetic */ PendantCustomEntity c;

        public C0179d(glide.a_.c_.k kVar, m1 m1Var, PendantCustomEntity pendantCustomEntity) {
            this.a = kVar;
            this.b = m1Var;
            this.c = pendantCustomEntity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            glide.a_.c_.k kVar = this.a;
            if (kVar != null) {
                kVar.start();
            }
            d.this.t1(this.b, this.c);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d0 implements LSOLayerProstectArea.a {
        public d0() {
        }

        @Override // com.luxin.yichuang.view.LSOLayerProstectArea.a
        public void a() {
            d dVar = d.this;
            dVar.m = dVar.l.getareaBox();
            d.this.m1();
        }

        @Override // com.luxin.yichuang.view.LSOLayerProstectArea.a
        public void delete() {
            d.this.h.setGreenMattingProtectRect(0.0f, 0.0f, 0.0f, 0.0f);
            d.this.h.setLSOProtectArea(false);
            d.this.h.setEditLSOProtectArea(false);
            d.this.l.setVisibility(8);
            d.this.b.setGreenMattingProtectRect(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TimerTask {
        public final /* synthetic */ glide.a_.c_.k a;
        public final /* synthetic */ m1 b;
        public final /* synthetic */ PendantCustomEntity c;

        public e(glide.a_.c_.k kVar, m1 m1Var, PendantCustomEntity pendantCustomEntity) {
            this.a = kVar;
            this.b = m1Var;
            this.c = pendantCustomEntity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            glide.a_.c_.k kVar = this.a;
            if (kVar != null) {
                kVar.start();
            }
            d.this.t1(this.b, this.c);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e0 extends TimerTask {
        public final /* synthetic */ glide.a_.c_.k a;
        public final /* synthetic */ m1 b;
        public final /* synthetic */ PendantCustomEntity c;

        public e0(glide.a_.c_.k kVar, m1 m1Var, PendantCustomEntity pendantCustomEntity) {
            this.a = kVar;
            this.b = m1Var;
            this.c = pendantCustomEntity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            glide.a_.c_.k kVar = this.a;
            if (kVar != null) {
                kVar.start();
            }
            d.this.t1(this.b, this.c);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ PendantCustomEntity c;

        public f(m1 m1Var, float f2, PendantCustomEntity pendantCustomEntity) {
            this.a = m1Var;
            this.b = f2;
            this.c = pendantCustomEntity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!this.a.f0()) {
                this.a.G0(true);
            }
            this.a.y0(this.b);
            d.this.P1(this.a, this.c);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f0 extends TimerTask {
        public final /* synthetic */ glide.a_.c_.k a;
        public final /* synthetic */ m1 b;
        public final /* synthetic */ PendantCustomEntity c;

        public f0(glide.a_.c_.k kVar, m1 m1Var, PendantCustomEntity pendantCustomEntity) {
            this.a = kVar;
            this.b = m1Var;
            this.c = pendantCustomEntity;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            glide.a_.c_.k kVar = this.a;
            if (kVar != null) {
                kVar.start();
            }
            d.this.t1(this.b, this.c);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements c1 {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ glide.a_.c_.k b;

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements v0 {
            public final /* synthetic */ m1 a;

            public a(m1 m1Var) {
                this.a = m1Var;
            }

            public void onError(String str) {
            }

            public void onSuccess() {
                glide.w_.a.m.a.b("ddd", "挂件删除成功:" + g.this.a.getPendantName());
                glide.r_.a.n.d.p(g.this.a);
                glide.r_.a.n.d.o(g.this.a);
                if (!TextUtils.isEmpty(this.a.T())) {
                    d.this.i.remove(this.a.T());
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(g.this.a);
                q.a.a.c.c().l(new glide.r_.a.d.d(arrayList, 2));
            }
        }

        public g(PendantCustomEntity pendantCustomEntity, glide.a_.c_.k kVar) {
            this.a = pendantCustomEntity;
            this.b = kVar;
        }

        public void a(m1 m1Var) {
            glide.w_.a.m.a.b("ddd", "onCompleted:" + this.a.getProgress());
            if (this.a.getVideoTime() <= 5000 || this.a.getProgress() >= 90) {
                if (this.a.getPlayType() == 2) {
                    this.b.pause();
                    this.a.setPlay(false);
                    glide.r_.a.d.b0 b0Var = new glide.r_.a.d.b0(4);
                    b0Var.c(this.a);
                    q.a.a.c.c().l(b0Var);
                }
                if (this.a.getPlayType() == 3) {
                    this.b.a((c1) null);
                    d.this.a.W();
                    d.this.b.releaseLayer(m1Var, new a(m1Var));
                }
                this.a.setProgress(0);
            }
        }

        public void b(m1 m1Var, long j, int i) {
            d.this.Q0(j, this.a);
            if (this.a.getProgress() == 0) {
                this.a.setProgress(1);
                glide.w_.a.m.a.b("ddd_a", "progress:" + i);
                if (!this.a.getIsAutoPlay() && this.b.isPlaying() && !this.a.isPlay()) {
                    this.b.pause();
                    glide.r_.a.d.b0 b0Var = new glide.r_.a.d.b0(4);
                    b0Var.c(this.a);
                    q.a.a.c.c().l(b0Var);
                }
                if (glide.r_.a.g.f.b && !glide.r_.a.g.f.c) {
                    this.b.pause();
                    glide.r_.a.d.b0 b0Var2 = new glide.r_.a.d.b0(4);
                    b0Var2.c(this.a);
                    q.a.a.c.c().l(b0Var2);
                }
                if ((this.a.getPlayType() == 2 || this.a.getPlayType() == 3) && this.b.isLooping()) {
                    this.b.setLooping(false);
                }
            }
            if (i > 90) {
                this.a.setProgress(i);
            }
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g0 {
        void a(boolean z);
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements b.c {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ PendantCustomEntity b;

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements v0 {
            public a() {
            }

            public void onError(String str) {
            }

            public void onSuccess() {
                glide.w_.a.m.a.b("ddd", "挂件删除成功:" + h.this.b.getPendantName());
                glide.r_.a.n.d.p(h.this.b);
                glide.r_.a.n.d.o(h.this.b);
                if (!TextUtils.isEmpty(h.this.a.T())) {
                    d.this.i.remove(h.this.a.T());
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(h.this.b);
                q.a.a.c.c().l(new glide.r_.a.d.d(arrayList, 2));
            }
        }

        public h(m1 m1Var, PendantCustomEntity pendantCustomEntity) {
            this.a = m1Var;
            this.b = pendantCustomEntity;
        }

        @Override // glide.q_.b.i.b.c
        public void a() {
            d.this.a.W();
            d.this.b.releaseLayer(this.a, new a());
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface h0 {
        void a();
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements y0 {
        public i(d dVar) {
        }

        public void a(m1 m1Var, int i, int i2) {
        }

        public void onError(String str) {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface i0 {
        void a();
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements v0 {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ List c;
        public final /* synthetic */ h0 d;

        public j(m1 m1Var, int i, List list, h0 h0Var) {
            this.a = m1Var;
            this.b = i;
            this.c = list;
            this.d = h0Var;
        }

        public void onError(String str) {
        }

        public void onSuccess() {
            d.this.Y.remove(Integer.valueOf(this.a.hashCode()));
            if (this.b == this.c.size() - 1) {
                glide.w_.a.m.a.b("aaae", "挂件已全部删除_releaseLayer：" + d.this.b.getOverLayerList().size());
                q.a.a.c.c().l(new glide.r_.a.d.d(new ArrayList(), 5));
                h0 h0Var = this.d;
                if (h0Var != null) {
                    h0Var.a();
                }
                d.this.U = true;
                for (PendantCustomEntity pendantCustomEntity : d.this.V.keySet()) {
                    d.this.i.put(pendantCustomEntity.getId() + "", pendantCustomEntity);
                }
            }
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends TypeToken<List<MarqueeTemplateBean>> {
        public k(d dVar) {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends TimerTask {
        public final /* synthetic */ List a;
        public final /* synthetic */ BgBean b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public l(List list, BgBean bgBean, int i, int i2) {
            this.a = list;
            this.b = bgBean;
            this.c = i;
            this.d = i2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.this.O(this.a, this.b, this.c, this.d);
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.a_.c_.d0 {
        public final /* synthetic */ BgBean a;
        public final /* synthetic */ PendantCustomEntity b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ List e;

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements b.InterfaceC0171b {
            public final /* synthetic */ m1 a;
            public final /* synthetic */ glide.q_.b.i.b b;

            /* compiled from: LmZbManager.java */
            /* renamed from: glide.r_.a.g.d$m$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0180a extends TimerTask {
                public C0180a() {
                }

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    m mVar = m.this;
                    d.this.O(mVar.e, mVar.a, mVar.c, mVar.d);
                }
            }

            public a(m1 m1Var, glide.q_.b.i.b bVar) {
                this.a = m1Var;
                this.b = bVar;
            }

            @Override // glide.q_.b.i.b.InterfaceC0171b
            public void a(long j) {
                glide.w_.a.m.a.b("aaxx", "预加载挂件设置的decoder");
                d.this.Y.put(Integer.valueOf(this.a.hashCode()), this.b);
                this.a.D0(this.b.getWidth(), this.b.getHeight());
                this.a.y0(0.0f);
                this.a.G0(false);
                if (m.this.b.getPendantWidth() == 0.0f || m.this.b.getPendantHeight() == 0.0f) {
                    m mVar = m.this;
                    d.this.v1(this.a, mVar.b, mVar.c, mVar.d, mVar.a, this.b.getWidth(), this.b.getHeight());
                }
                glide.w_.a.m.a.b("aaae", "next_预加载挂件成功：" + m.this.b.getPendantName() + ",nextGlList.size():" + m.this.e.size());
                StringBuilder sb = new StringBuilder();
                sb.append("next_预加载挂件成功_zsLayerGreen.getName()：");
                sb.append(this.a.J());
                glide.w_.a.m.a.b("aaae", sb.toString());
                m mVar2 = m.this;
                mVar2.e.remove(mVar2.b);
                if (m.this.e.size() > 0) {
                    d.this.a0 = new Timer();
                    d.this.a0.schedule(new C0180a(), 40L);
                }
            }
        }

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements y0 {

            /* compiled from: LmZbManager.java */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a extends TimerTask {
                public a() {
                }

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    m mVar = m.this;
                    d.this.O(mVar.e, mVar.a, mVar.c, mVar.d);
                }
            }

            /* compiled from: LmZbManager.java */
            /* renamed from: glide.r_.a.g.d$m$b$b, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0181b extends TimerTask {
                public C0181b() {
                }

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    m mVar = m.this;
                    d.this.O(mVar.e, mVar.a, mVar.c, mVar.d);
                }
            }

            public b() {
            }

            public void a(m1 m1Var, int i, int i2) {
                m1Var.y0(0.0f);
                m1Var.G0(false);
                glide.a_.c_.k V = m1Var.V();
                if (V != null) {
                    V.pause();
                }
                if (m.this.b.getPendantWidth() == 0.0f || m.this.b.getPendantHeight() == 0.0f) {
                    m mVar = m.this;
                    d.this.u1(m1Var, mVar.b, mVar.c, mVar.d, mVar.a);
                }
                glide.w_.a.m.a.b("aaae", "next_预加载挂件成功：" + m.this.b.getPendantName() + ",nextGlList.size():" + m.this.e.size());
                StringBuilder sb = new StringBuilder();
                sb.append("next_预加载挂件成功_zsLayerGreen.getName()：");
                sb.append(m1Var.J());
                glide.w_.a.m.a.b("aaae", sb.toString());
                m mVar2 = m.this;
                mVar2.e.remove(mVar2.b);
                if (m.this.e.size() > 0) {
                    d.this.a0 = new Timer();
                    d.this.a0.schedule(new a(), 40L);
                }
            }

            public void onError(String str) {
                glide.w_.a.m.a.b("aaae", "next_预加载挂件失败：" + str);
                if (m.this.e.size() > 0) {
                    d.this.a0 = new Timer();
                    d.this.a0.schedule(new C0181b(), 40L);
                }
            }
        }

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c extends TimerTask {
            public c() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                m mVar = m.this;
                d.this.O(mVar.e, mVar.a, mVar.c, mVar.d);
            }
        }

        public m(BgBean bgBean, PendantCustomEntity pendantCustomEntity, int i, int i2, List list) {
            this.a = bgBean;
            this.b = pendantCustomEntity;
            this.c = i;
            this.d = i2;
            this.e = list;
        }

        public void a(m1 m1Var) {
            m1Var.w0(this.a.getCreteTime() + "_" + this.b.getId());
            if (!this.b.isSvga()) {
                m1Var.J0(this.b.getPendantBgPath(), glide.w_.a.m.i.a("is_open_voice_alarm") ? new AudioAttributes.Builder().setUsage(4).setContentType(2).build() : null, new b());
                return;
            }
            glide.q_.b.i.b bVar = new glide.q_.b.i.b(d.this.c.getContext(), this.b.getPendantBgPath());
            bVar.t(new a(m1Var, bVar));
            bVar.r();
        }

        public void onError(String str) {
            if (this.e.size() > 0) {
                d.this.a0 = new Timer();
                d.this.a0.schedule(new c(), 40L);
            }
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements v0 {
        public final /* synthetic */ List a;

        public n(d dVar, List list) {
            this.a = list;
        }

        public void onError(String str) {
        }

        public void onSuccess() {
            glide.w_.a.m.a.b("aaae", "noCurBgLayerList_删除非当前背景的预加载挂件_需要删除的数量:" + this.a.size());
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements glide.a_.c_.d0 {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ int b;
        public final /* synthetic */ List c;

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements b.InterfaceC0171b {
            public final /* synthetic */ m1 a;
            public final /* synthetic */ glide.q_.b.i.b b;
            public final /* synthetic */ PendantCustomEntity c;

            public a(m1 m1Var, glide.q_.b.i.b bVar, PendantCustomEntity pendantCustomEntity) {
                this.a = m1Var;
                this.b = bVar;
                this.c = pendantCustomEntity;
            }

            @Override // glide.q_.b.i.b.InterfaceC0171b
            public void a(long j) {
                glide.w_.a.m.a.b("aaxx", "提前加载挂件设置的decoder");
                d.this.Y.put(Integer.valueOf(this.a.hashCode()), this.b);
                this.a.y0(0.0f);
                this.a.G0(false);
                if (this.c.getPendantWidth() == 0.0f || this.c.getPendantHeight() == 0.0f) {
                    d dVar = d.this;
                    dVar.v1(this.a, this.c, glide.r_.a.g.a.c, glide.r_.a.g.a.d, dVar.o, this.b.getWidth(), this.b.getHeight());
                } else {
                    this.a.D0(this.c.getPendantWidth(), this.c.getPendantHeight());
                }
                d.this.X.put(this.c, this.a);
                glide.w_.a.m.a.b("aaae", "预加载挂件成功：" + this.c.getPendantName());
            }
        }

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements y0 {
            public final /* synthetic */ m1 a;
            public final /* synthetic */ PendantCustomEntity b;

            public b(m1 m1Var, PendantCustomEntity pendantCustomEntity) {
                this.a = m1Var;
                this.b = pendantCustomEntity;
            }

            public void a(m1 m1Var, int i, int i2) {
                m1Var.y0(0.0f);
                glide.a_.c_.k V = m1Var.V();
                if (V != null) {
                    V.pause();
                }
                d dVar = d.this;
                dVar.u1(this.a, this.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, dVar.o);
                d.this.X.put(this.b, m1Var);
                glide.w_.a.m.a.b("aaae", "预加载挂件成功：" + this.b.getPendantName());
            }

            public void onError(String str) {
                glide.w_.a.m.a.b("aaae", "预加载挂件失败：" + str);
            }
        }

        public o(PendantCustomEntity pendantCustomEntity, int i, List list) {
            this.a = pendantCustomEntity;
            this.b = i;
            this.c = list;
        }

        public void a(m1 m1Var) {
            d.this.W.put(this.a, m1Var);
            if (this.b == this.c.size() - 1) {
                glide.w_.a.m.a.b("aaae", "最后一个挂件层级加载成功");
                for (PendantCustomEntity pendantCustomEntity : this.c) {
                    glide.w_.a.m.a.b("aaae", "预加载挂件:" + pendantCustomEntity.getPendantName());
                    m1 m1Var2 = (m1) d.this.W.get(pendantCustomEntity);
                    if (m1Var2 != null) {
                        if (pendantCustomEntity.isSvga()) {
                            glide.q_.b.i.b bVar = new glide.q_.b.i.b(d.this.c.getContext(), pendantCustomEntity.getPendantBgPath());
                            bVar.t(new a(m1Var2, bVar, pendantCustomEntity));
                            bVar.r();
                        } else {
                            m1Var2.J0(pendantCustomEntity.getPendantBgPath(), glide.w_.a.m.i.a("is_open_voice_alarm") ? new AudioAttributes.Builder().setUsage(4).setContentType(2).build() : null, new b(m1Var, pendantCustomEntity));
                        }
                    }
                }
            }
        }

        public void onError(String str) {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements y0 {
        public p() {
        }

        public void a(m1 m1Var, int i, int i2) {
            if (d.this.r0()) {
                return;
            }
            q.a.a.c.c().l(new glide.r_.a.d.k(306));
            d.this.q.G0(false);
            d.this.C.y0(glide.r_.a.p.x.c);
            d.this.C.k0(d.this.q.O(), d.this.q.P());
            d.this.C.D0(d.this.q.I(), d.this.q.H());
            d.this.C.B0(d.this.q.Q());
        }

        public void onError(String str) {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements glide.a_.c_.d0 {
        public final /* synthetic */ String a;

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements y0 {
            public a() {
            }

            public void a(m1 m1Var, int i, int i2) {
                d.this.C = m1Var;
                glide.w_.a.m.a.b("aaat", "tsLayer.getName():" + d.this.C.J());
                d.this.C.w0("ts");
                if (d.this.r0()) {
                    return;
                }
                d.this.a.setTsLayer(d.this.C);
                q.a.a.c.c().l(new glide.r_.a.d.k(306));
                d.this.q.G0(false);
                d.this.C.y0(glide.r_.a.p.x.c);
                d.this.C.k0(d.this.q.O(), d.this.q.P());
                d.this.C.D0(d.this.q.I(), d.this.q.H());
                d.this.C.B0(d.this.q.Q());
                d.this.A1("", false);
            }

            public void onError(String str) {
            }
        }

        public q(String str) {
            this.a = str;
        }

        public void a(m1 m1Var) {
            m1Var.L0(this.a, new a());
        }

        public void onError(String str) {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends TimerTask {
        public r() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.this.V();
            d.this.T.clear();
            d.this.S = false;
            glide.w_.a.m.a.b("aaae", "定时器清除了数据");
            d.this.I0();
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends TimerTask {
        public final /* synthetic */ List a;
        public final /* synthetic */ List b;

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements g0 {
            public final /* synthetic */ PendantCustomEntity a;

            public a(PendantCustomEntity pendantCustomEntity) {
                this.a = pendantCustomEntity;
            }

            @Override // glide.r_.a.g.d.g0
            public void a(boolean z) {
                glide.w_.a.m.a.b("aaae", "添加挂件——" + this.a.getPendantName() + "，层级：" + this.a.getTier() + "，成功");
                d.this.T.remove(this.a);
                s.this.b.add(this.a);
            }
        }

        public s(List list, List list2) {
            this.a = list;
            this.b = list2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            glide.w_.a.m.a.b("aaae", "循环显示预加载挂件_needAddList.size()：" + this.a.size());
            glide.w_.a.m.a.b("aaae", "循环显示预加载挂件当前已经预加载_preloadZSLayerGreenMap.size()：" + d.this.X.size());
            if (this.a.size() <= 0) {
                if (d.this.U) {
                    if (d.this.T.size() == 0) {
                        glide.w_.a.m.a.b("aaae", "关联挂件添加完毕");
                        d.this.S = false;
                        q.a.a.c.c().l(new glide.r_.a.d.d(this.b, 1));
                        if (d.this.F != null) {
                            d.this.F.a();
                        }
                    }
                    d.this.I0();
                    d.this.V();
                    return;
                }
                return;
            }
            for (PendantCustomEntity pendantCustomEntity : new ArrayList(this.a)) {
                m1 m1Var = (m1) d.this.X.get(pendantCustomEntity);
                if (m1Var != null && (m1Var.K() != 1.0f || m1Var.I() != 0.0f)) {
                    glide.a_.c_.k V = m1Var.V();
                    if (V != null) {
                        V.start();
                    }
                    this.a.remove(pendantCustomEntity);
                    d.this.T.remove(pendantCustomEntity);
                    d.this.G1(m1Var, pendantCustomEntity, new a(pendantCustomEntity));
                }
            }
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t extends TypeToken<List<BgBean>> {
        public t(d dVar) {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u extends BaseObserver<BaseObjectResponse<Object>> {
        public u(d dVar) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v extends TypeToken<List<MarqueeTemplateBean>> {
        public v(d dVar) {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements LSOLayerTouchViewCustom.s {

        /* compiled from: LmZbManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements v0 {
            public final /* synthetic */ m1 a;

            public a(m1 m1Var) {
                this.a = m1Var;
            }

            public void onError(String str) {
            }

            public void onSuccess() {
                PendantCustomEntity pendantCustomEntity;
                if (TextUtils.isEmpty(this.a.T()) || (pendantCustomEntity = (PendantCustomEntity) d.this.i.get(this.a.T())) == null) {
                    return;
                }
                glide.r_.a.n.d.p(pendantCustomEntity);
                glide.r_.a.n.d.o(pendantCustomEntity);
                d.this.i.remove(this.a.T());
                d.this.Y.remove(Integer.valueOf(this.a.hashCode()));
                ArrayList arrayList = new ArrayList();
                arrayList.add(pendantCustomEntity);
                q.a.a.c.c().l(new glide.r_.a.d.d(arrayList, 2));
                d dVar = d.this;
                dVar.T0(dVar.b.getOverLayerList());
            }
        }

        public w() {
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.s
        public void a(m1 m1Var) {
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.s
        public void onLayerDeleted(m1 m1Var) {
            d.this.a.W();
            if (d.this.v0(m1Var)) {
                return;
            }
            m1Var.F0(8);
            glide.a_.c_.k V = m1Var.V();
            if (V != null) {
                V.b(0.0f);
                V.a((c1) null);
            }
            d.this.b.releaseLayer(m1Var, new a(m1Var));
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.s
        public void onLayerMirror(m1 m1Var) {
            if (d.this.v0(m1Var)) {
                d.this.m1();
            }
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.s
        public void onLayerMove(m1 m1Var, float f2, float f3) {
            if (d.this.v0(m1Var)) {
                d.this.m1();
            }
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.s
        public void onLayerScaleRotate(m1 m1Var, float f2, float f3, float f4) {
            if (d.this.v0(m1Var)) {
                d.this.m1();
            }
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.s
        public void onLayerSelected(m1 m1Var) {
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.s
        public void onLayerTouchUp() {
        }

        @Override // com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom.s
        public void onTouchOutSide() {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements Runnable {
        public x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f1();
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y implements Runnable {
        public y(d dVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* compiled from: LmZbManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z implements Runnable {
        public z(d dVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public d(Handler handler) {
        this.D = handler;
    }

    public void A0(boolean z2) {
        if (glide.w_.a.b.c.i().j() != null) {
            glide.w_.a.b.c.i().j().finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x027a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0255 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void A1(java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.g.d.A1(java.lang.String, boolean):void");
    }

    public void B0() {
        W();
        V();
        a();
        R();
        T();
        J1();
        N1();
        O1();
        H1();
        Timer timer = this.a0;
        if (timer != null) {
            timer.cancel();
            this.a0 = null;
        }
    }

    public void B1(boolean z2, boolean z3) {
        if (r0()) {
            return;
        }
        glide.w_.a.m.a.b("aaae", "shootVideoCamera.getAIMattingType():" + this.b.getAIMattingType());
        glide.w_.a.m.a.b("aaae", "shootVideoCamera.getGreenMattingType():" + this.b.getGreenMattingType());
        int zbType = this.h.getZbType();
        if (zbType == 1) {
            this.d.setBackgroundResource(R.drawable.shape_dff_r14);
            this.e.setBackgroundResource(0);
            this.f355f.setBackgroundResource(0);
            this.g.setBackgroundResource(0);
            R0(114);
            LSOAIMattingType aIMattingType = this.b.getAIMattingType();
            LSOAIMattingType lSOAIMattingType = LSOAIMattingType.NONE;
            boolean z4 = aIMattingType == lSOAIMattingType;
            LSOGreenMattingType greenMattingType = this.b.getGreenMattingType();
            LSOGreenMattingType lSOGreenMattingType = LSOGreenMattingType.NONE;
            if (greenMattingType == lSOGreenMattingType && z4) {
                return;
            }
            this.b.setAIMattingType(lSOAIMattingType);
            this.b.setGreenMattingType(lSOGreenMattingType);
            glide.w_.a.m.a.g("rb_close_kt" + z2);
            if (z2) {
                if (z3) {
                    glide.w_.a.m.b.f("已切换为实景模式");
                } else {
                    U0("已切换为实景模式");
                }
            }
        } else if (zbType == 2) {
            this.e.setText("绿幕");
            this.e.setBackgroundResource(R.drawable.shape_dff_r14);
            this.f355f.setBackgroundResource(0);
            this.d.setBackgroundResource(0);
            this.g.setBackgroundResource(0);
            R0(113);
            LSOGreenMattingType greenMattingType2 = this.b.getGreenMattingType();
            LSOGreenMattingType lSOGreenMattingType2 = LSOGreenMattingType.GREEN_MATTING;
            if (greenMattingType2 == lSOGreenMattingType2) {
                return;
            }
            this.b.setAIMattingType(LSOAIMattingType.NONE);
            this.b.setGreenMattingType(lSOGreenMattingType2);
            this.b.getCameraLayer().n0(this.h.getKtStrength());
            this.b.getCameraLayer().u0(glide.r_.a.p.g0.c(0, this.h.getLmLatitude()));
            if (this.h.isKtReinforce()) {
                this.b.getCameraLayer().t0(210.0f);
            } else {
                this.b.getCameraLayer().t0(170.0f);
            }
            if (z2) {
                if (z3) {
                    glide.w_.a.m.b.f("已切换为绿幕专业模式，身后需放置绿幕");
                } else {
                    U0("已切换为绿幕专业模式，身后需放置绿幕");
                }
            }
        } else if (zbType == 3) {
            this.d.setBackgroundResource(0);
            this.e.setBackgroundResource(0);
            this.f355f.setBackgroundResource(0);
            this.g.setBackgroundResource(R.drawable.shape_dff_r14);
            R0(112);
            LSOAIMattingType aIMattingType2 = this.b.getAIMattingType();
            LSOAIMattingType lSOAIMattingType2 = LSOAIMattingType.AI_MATTING;
            if (aIMattingType2 == lSOAIMattingType2) {
                return;
            }
            this.b.setAIMattingType(lSOAIMattingType2);
            this.b.setGreenMattingType(LSOGreenMattingType.NONE);
            if (z2) {
                if (z3) {
                    glide.w_.a.m.b.f("已切换为AI模式，如果手机性能不好 画面会卡顿");
                } else {
                    U0("已切换为AI模式，如果手机性能不好 画面会卡顿");
                }
            }
        } else if (zbType == 4) {
            this.f355f.setBackgroundResource(R.drawable.shape_dff_r14);
            this.e.setBackgroundResource(0);
            this.d.setBackgroundResource(0);
            this.g.setBackgroundResource(0);
            R0(116);
            LSOGreenMattingType greenMattingType3 = this.b.getGreenMattingType();
            LSOGreenMattingType lSOGreenMattingType3 = LSOGreenMattingType.BLUE_MATTING;
            if (greenMattingType3 == lSOGreenMattingType3) {
                return;
            }
            this.b.setAIMattingType(LSOAIMattingType.NONE);
            this.b.setGreenMattingType(lSOGreenMattingType3);
            this.b.getCameraLayer().n0(this.h.getKtLanMuStrength());
            this.b.getCameraLayer().s0(glide.r_.a.p.g0.c(1, this.h.getLanMuLatitude()));
            if (z2) {
                if (z3) {
                    glide.w_.a.m.b.f("已切换为蓝幕专业模式，身后需放置蓝幕");
                } else {
                    U0("已切换为蓝幕专业模式，身后需放置蓝幕");
                }
            }
        }
        this.D.postDelayed(new x(), 160L);
    }

    public void C0(BaseActivity baseActivity) {
        if (MyApp.q().s() == null) {
            MyApp.q().n();
            glide.r_.a.m.d e2 = glide.r_.a.m.d.e();
            e2.r(false);
            e2.m(baseActivity);
            e2.s(1, 1);
            e2.p(1);
            return;
        }
        MyApp.q().s().s();
        glide.r_.a.m.d e3 = glide.r_.a.m.d.e();
        e3.r(false);
        e3.m(baseActivity);
        e3.s(1, 1);
        e3.p(1);
        q.a.a.c.c().l(MyApp.q().s());
    }

    public void C1(int i2) {
        glide.w_.a.m.a.b("aaae", "保存全局抠图设置_zbSettingConfigKtType:" + i2);
        this.I = i2;
    }

    public void D0(m1 m1Var, float f2, float f3) {
        if (v0(m1Var)) {
            m1 m1Var2 = this.C;
            if (m1Var2 != null && m1Var2.f0()) {
                m1 cameraLayer = this.b.getCameraLayer();
                this.C.k0(cameraLayer.O(), cameraLayer.P());
            }
            m1 m1Var3 = this.r;
            if (m1Var3 != null && TextUtils.equals("gs", m1Var3.J())) {
                m1 m1Var4 = this.r;
                m1Var4.k0(m1Var4.O() + f2, this.r.P() + f3);
            }
            m1 m1Var5 = this.s;
            if (m1Var5 != null) {
                m1Var5.k0(m1Var5.O() + f2, this.s.P() + f3);
            }
            m1 m1Var6 = this.t;
            if (m1Var6 != null) {
                m1Var6.k0(m1Var6.O() + f2, this.t.P() + f3);
            }
            m1 m1Var7 = this.u;
            if (m1Var7 != null) {
                m1Var7.k0(m1Var7.O() + f2, this.u.P() + f3);
            }
            for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.f()) {
                Iterator<m1> it = this.b.getOverLayerList().iterator();
                while (true) {
                    if (it.hasNext()) {
                        m1 next = it.next();
                        if (!TextUtils.isEmpty(next.T()) && pendantCustomEntity.getId().longValue() == Long.parseLong(next.T())) {
                            next.k0(next.O() + f2, next.P() + f3);
                            K0();
                            break;
                        }
                    }
                }
            }
        }
    }

    public void D1(TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.d = textView;
        this.e = textView2;
        this.f355f = textView3;
        this.g = textView4;
    }

    public final void E0(PendantCustomEntity pendantCustomEntity) {
        PendantCustomEntity pendantCustomEntity2;
        for (m1 m1Var : this.b.getOverLayerList()) {
            if (!TextUtils.isEmpty(m1Var.T()) && (pendantCustomEntity2 = this.i.get(m1Var.T())) != null && pendantCustomEntity2.equals(pendantCustomEntity)) {
                glide.a_.c_.k V = m1Var.V();
                if (V != null) {
                    if (!pendantCustomEntity.getIsOpenVoice() || glide.w_.a.m.i.a("is_close_voice")) {
                        V.b(0.0f);
                    } else {
                        V.b(pendantCustomEntity.getVoiceNum().intValue() / 100.0f);
                    }
                }
                glide.r_.a.d.b0 b0Var = new glide.r_.a.d.b0(5);
                b0Var.c(pendantCustomEntity);
                q.a.a.c.c().l(b0Var);
                return;
            }
        }
    }

    public void E1(String str) {
        if (r0() || TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("&");
        String str2 = split[0];
        if (split.length < 2) {
            return;
        }
        float parseFloat = Float.parseFloat(split[1]);
        m1 cameraLayer = TextUtils.equals(str2, "P") ? this.b.getCameraLayer() : TextUtils.equals(str2, "D") ? this.j : glide.r_.a.p.x.l(str2);
        if (cameraLayer == null) {
            return;
        }
        if (parseFloat == 0.0f) {
            this.k0 = cameraLayer.I();
            this.l0 = cameraLayer.H();
            return;
        }
        float f2 = this.k0 * parseFloat;
        float f3 = this.l0 * parseFloat;
        if (f2 <= 100.0f || f3 <= 100.0f) {
            return;
        }
        float I = cameraLayer.I();
        float H = cameraLayer.H();
        float O = cameraLayer.O();
        float P = cameraLayer.P();
        cameraLayer.D0(f2, f3);
        if (TextUtils.equals(str2, "P")) {
            glide.r_.a.p.x.w(I, H, cameraLayer.I(), cameraLayer.H(), O, P, cameraLayer.O(), cameraLayer.P(), glide.r_.a.p.x.j());
        }
        K0();
        if (TextUtils.equals(str2, "D")) {
            d1();
        }
    }

    public final void F0(int i2, m1 m1Var, PendantCustomEntity pendantCustomEntity) {
        if (m1Var == null) {
            return;
        }
        float I = m1Var.I();
        float H = m1Var.H();
        if (i2 >= 0 || (I > 100.0f && H > 100.0f)) {
            float[] U = U(I, H, i2);
            if (this.E && TextUtils.equals(pendantCustomEntity.getTier(), glide.r_.a.n.d.f375f)) {
                this.a.y0(U[0] / I);
            }
            m1Var.D0(U[0], U[1]);
        }
    }

    public float F1(m1 m1Var, float f2, float f3) {
        if (r0() || m1Var == null) {
            return 0.0f;
        }
        m1Var.k0(m1Var.O() + f2, m1Var.P() + f3);
        D0(m1Var, f2, f3);
        K0();
        return 0.0f;
    }

    public synchronized void G0(BgBean bgBean, List<PendantCustomEntity> list, List<PendantCustomEntity> list2, List<PendantCustomEntity> list3) {
        this.S = true;
        this.T.clear();
        this.T.addAll(list);
        W();
        V();
        I0();
        if (list2.size() > 0) {
            for (m1 m1Var : this.b.getOverLayerList()) {
                if (!TextUtils.isEmpty(m1Var.T())) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < list2.size()) {
                            PendantCustomEntity pendantCustomEntity = list2.get(i2);
                            if (list3.size() > i2 && pendantCustomEntity.getId().longValue() == Long.parseLong(m1Var.T())) {
                                PendantCustomEntity pendantCustomEntity2 = list3.get(i2);
                                this.W.put(pendantCustomEntity2, m1Var);
                                this.X.put(pendantCustomEntity2, m1Var);
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
        ArrayList<m1> arrayList = new ArrayList();
        for (m1 m1Var2 : this.b.getOverLayerList()) {
            String J = m1Var2.J();
            if (!TextUtils.isEmpty(J) && J.contains("_")) {
                if (bgBean.getCreteTime() != Long.parseLong(J.split("_")[0])) {
                    arrayList.add(m1Var2);
                } else {
                    long parseLong = Long.parseLong(J.split("_")[1]);
                    ArrayList arrayList2 = new ArrayList();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= list.size()) {
                            break;
                        }
                        PendantCustomEntity pendantCustomEntity3 = list.get(i3);
                        if (pendantCustomEntity3.getId().longValue() == parseLong) {
                            this.W.put(pendantCustomEntity3, m1Var2);
                            this.X.put(pendantCustomEntity3, m1Var2);
                            arrayList2.add(pendantCustomEntity3);
                            break;
                        }
                        i3++;
                    }
                    glide.w_.a.m.a.b("aaae", "yetAddList_已经预加载的当前背景的预加载挂件:" + arrayList2.size());
                    list.removeAll(arrayList2);
                }
            }
        }
        if (arrayList.size() > 0) {
            for (m1 m1Var3 : arrayList) {
                m1Var3.F0(8);
                glide.a_.c_.k V = m1Var3.V();
                if (V != null) {
                    V.b(0.0f);
                    V.a((c1) null);
                }
                this.b.releaseLayer(m1Var3, new n(this, arrayList));
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.b.addForeGroundLayer(new o(list.get(i4), i4, list));
        }
    }

    public final void G1(m1 m1Var, PendantCustomEntity pendantCustomEntity, g0 g0Var) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        try {
            glide.w_.a.m.a.b("aaae", "挂件添加成功:" + pendantCustomEntity.getPendantName());
            m1Var.y0(0.0f);
            try {
                this.i.put(m1Var.T(), pendantCustomEntity);
                if (!pendantCustomEntity.isSvga()) {
                    if (pendantCustomEntity.getIsPickGreen()) {
                        int ktColorType = pendantCustomEntity.getKtColorType();
                        if (ktColorType == 0) {
                            m1Var.p0(LSOGreenMattingType.GREEN_MATTING);
                            m1Var.u0(glide.r_.a.p.g0.d(0, pendantCustomEntity.getChromaticAberration()));
                            m1Var.t0(pendantCustomEntity.getMaxYz());
                        } else if (ktColorType == 1) {
                            m1Var.p0(LSOGreenMattingType.BLUE_MATTING);
                            m1Var.s0(glide.r_.a.p.g0.c(1, pendantCustomEntity.getChromaticAberration()));
                        } else if (ktColorType == 2) {
                            m1Var.p0(LSOGreenMattingType.RED_MATTING);
                        }
                        m1Var.n0(pendantCustomEntity.getStrength());
                    } else {
                        m1Var.p0(LSOGreenMattingType.NONE);
                    }
                }
                if (!pendantCustomEntity.getIsFullScreen()) {
                    float pendantWidth = pendantCustomEntity.getPendantWidth();
                    float pendantHeight = pendantCustomEntity.getPendantHeight();
                    float centerPositionX = pendantCustomEntity.getCenterPositionX();
                    float centerPositionY = pendantCustomEntity.getCenterPositionY();
                    if (pendantWidth != 0.0f || pendantHeight != 0.0f) {
                        boolean equals = TextUtils.equals("T1", pendantCustomEntity.getTier());
                        if (glide.r_.a.g.a.a || equals) {
                            f2 = centerPositionY;
                            f3 = centerPositionX;
                            f4 = f3;
                            f5 = f2;
                        } else {
                            f2 = centerPositionY;
                            f3 = centerPositionX;
                            List<Float> c2 = glide.r_.a.g.a.c(glide.w_.a.m.c.y(), glide.w_.a.m.c.x(), glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerPositionX, f2, true);
                            f4 = c2.get(1).floatValue();
                            f5 = c2.get(2).floatValue();
                            pendantWidth *= c2.get(0).floatValue();
                            pendantHeight *= c2.get(0).floatValue();
                        }
                        m1Var.D0(pendantWidth, pendantHeight);
                        if (f3 == 0.0f) {
                            f6 = f2;
                            if (f6 != 0.0f) {
                            }
                        } else {
                            f6 = f2;
                        }
                        m1Var.k0(f4, f5);
                        glide.w_.a.m.a.b("ddd", "setCenterPositionInView_pendantX:" + f3 + ",pendantY:" + f6);
                    }
                } else if (!pendantCustomEntity.isSvga()) {
                    m1Var.C0(LSOScaleType.CROP_FILL_COMPOSITION);
                }
                m1Var.B0(pendantCustomEntity.getPendantRotation());
                a0(m1Var, pendantCustomEntity);
                g0Var.a(true);
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                glide.w_.a.m.a.b("ddd", "挂件添加异常:" + e.getMessage());
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x006b A[Catch: all -> 0x028b, TRY_ENTER, TryCatch #4 {, blocks: (B:4:0x0002, B:6:0x0007, B:11:0x0010, B:13:0x0021, B:15:0x002b, B:129:0x0051, B:20:0x008d, B:22:0x0096, B:23:0x00b1, B:25:0x00b7, B:27:0x00c9, B:29:0x00d7, B:31:0x00e1, B:32:0x00e8, B:34:0x00f4, B:36:0x0102, B:38:0x010c, B:39:0x0113, B:41:0x011f, B:43:0x012d, B:45:0x0137, B:46:0x013e, B:48:0x014a, B:50:0x0158, B:52:0x0162, B:53:0x0169, B:55:0x0175, B:57:0x0183, B:59:0x018d, B:60:0x0194, B:63:0x01a0, B:66:0x01ae, B:69:0x01b8, B:76:0x01c1, B:77:0x01c9, B:79:0x01cf, B:82:0x01dd, B:89:0x01fd, B:85:0x0201, B:93:0x0205, B:94:0x0219, B:96:0x021f, B:97:0x0229, B:99:0x022f, B:102:0x023b, B:105:0x0249, B:108:0x0267, B:117:0x026b, B:119:0x0274, B:137:0x006b, B:146:0x0074, B:147:0x0077, B:18:0x0078), top: B:3:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096 A[Catch: all -> 0x028b, TryCatch #4 {, blocks: (B:4:0x0002, B:6:0x0007, B:11:0x0010, B:13:0x0021, B:15:0x002b, B:129:0x0051, B:20:0x008d, B:22:0x0096, B:23:0x00b1, B:25:0x00b7, B:27:0x00c9, B:29:0x00d7, B:31:0x00e1, B:32:0x00e8, B:34:0x00f4, B:36:0x0102, B:38:0x010c, B:39:0x0113, B:41:0x011f, B:43:0x012d, B:45:0x0137, B:46:0x013e, B:48:0x014a, B:50:0x0158, B:52:0x0162, B:53:0x0169, B:55:0x0175, B:57:0x0183, B:59:0x018d, B:60:0x0194, B:63:0x01a0, B:66:0x01ae, B:69:0x01b8, B:76:0x01c1, B:77:0x01c9, B:79:0x01cf, B:82:0x01dd, B:89:0x01fd, B:85:0x0201, B:93:0x0205, B:94:0x0219, B:96:0x021f, B:97:0x0229, B:99:0x022f, B:102:0x023b, B:105:0x0249, B:108:0x0267, B:117:0x026b, B:119:0x0274, B:137:0x006b, B:146:0x0074, B:147:0x0077, B:18:0x0078), top: B:3:0x0002 }] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void H0(com.luxin.yichuang.template.db.entity.BgBean r16, java.util.List<com.luxin.yichuang.template.db.entity.PendantCustomEntity> r17) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.g.d.H0(com.luxin.yichuang.template.db.entity.BgBean, java.util.List):void");
    }

    public final void H1() {
        Timer timer = this.R;
        if (timer != null) {
            timer.cancel();
            this.R = null;
        }
    }

    public void I0() {
        this.W.clear();
        this.X.clear();
    }

    public float I1(long j2, m1 m1Var) {
        m1 m1Var2;
        if (r0() || m1Var == null) {
            return 0.0f;
        }
        int i2 = j2 - this.g0 > 100 ? 12 : 24;
        this.g0 = j2;
        m1Var.k0(m1Var.O(), m1Var.P() - i2);
        float f2 = -i2;
        D0(m1Var, 0.0f, f2);
        if (this.j != null && m1Var.hashCode() == this.j.hashCode() && (m1Var2 = this.k) != null) {
            m1Var2.k0(m1Var.O(), m1Var.P());
        }
        return f2;
    }

    public void J0() {
        PendantCustomEntity pendantCustomEntity;
        glide.a_.c_.k V;
        for (m1 m1Var : this.b.getOverLayerList()) {
            if (glide.r_.a.p.g0.a(m1Var.T()) && (pendantCustomEntity = this.i.get(m1Var.T())) != null && (V = m1Var.V()) != null && pendantCustomEntity.isPlay()) {
                V.start();
                glide.w_.a.m.a.b("aaat", "forPendantCustomEntity.start()" + pendantCustomEntity.getPendantName());
                glide.r_.a.d.b0 b0Var = new glide.r_.a.d.b0(4);
                b0Var.c(pendantCustomEntity);
                q.a.a.c.c().l(b0Var);
            }
        }
    }

    public final void J1() {
        Timer timer = this.O;
        if (timer != null) {
            timer.cancel();
            this.O = null;
        }
    }

    public void K0() {
        if (this.E) {
            this.a.v0(glide.r_.a.n.d.f375f);
        }
    }

    public void K1(int i2, int i3) {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setType(i2);
        commonRequest.setLiveType(i3);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).e2(commonRequest), new u(this));
    }

    public void L0() {
        if (!r0()) {
            List<m1> j2 = glide.r_.a.p.x.j();
            float I = this.b.getCameraLayer().I();
            float H = this.b.getCameraLayer().H();
            float O = this.b.getCameraLayer().O();
            float P = this.b.getCameraLayer().P();
            float Q = this.b.getCameraLayer().Q();
            this.b.getCameraLayer().j0();
            glide.r_.a.p.x.v(I, H, this.b.getCameraLayer().I(), this.b.getCameraLayer().H(), O, P, this.b.getCameraLayer().O(), this.b.getCameraLayer().P(), Q, this.b.getCameraLayer().Q(), j2);
        }
        if (this.a != null) {
            boolean z2 = this.q.W() == 0 || (l0() != null && l0().W() == 0);
            if (this.E && z2 && TextUtils.equals("P", glide.r_.a.n.d.f375f)) {
                this.a.W();
                this.a.v0("P");
            }
        }
    }

    public final void L1(PendantCustomEntity pendantCustomEntity, BgBean bgBean, boolean z2, float f2, float f3, float f4, float f5, float f6) {
        TemplateEntity B;
        if (bgBean == null || (B = glide.r_.a.n.g.s.i().B(Long.valueOf(bgBean.getThemeId()))) == null || TextUtils.isEmpty(B.getBgBeanJson())) {
            return;
        }
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new t(this).getType());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean bgBean2 = (BgBean) it.next();
            if (TextUtils.equals(bgBean2.getBgPath(), bgBean.getBgPath()) && bgBean2.getCreteTime() == bgBean.getCreteTime() && TextUtils.equals(bgBean2.getBgName(), bgBean.getBgName())) {
                Iterator<BgBean.RelevancePendantBean> it2 = bgBean2.getRelevancePendantBeanList().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    BgBean.RelevancePendantBean next = it2.next();
                    if (next.getId() == pendantCustomEntity.getId().longValue()) {
                        next.setPendantWidth(f4);
                        next.setPendantHeight(f5);
                        next.setCenterPositionX(f2);
                        next.setCenterPositionY(f3);
                        next.setPendantRotation(f6);
                        break;
                    }
                }
            }
        }
        B.setBgBeanJson(glide.w_.a.m.f.a(list));
        glide.r_.a.n.g.s.i().H(B);
        if (z2) {
            return;
        }
        u0 u0Var = new u0();
        u0Var.l(22);
        q.a.a.c.c().l(u0Var);
    }

    public float M0(long j2, m1 m1Var) {
        m1 m1Var2;
        if (r0()) {
            return 0.0f;
        }
        glide.w_.a.m.a.b("aabb", "间隔：" + (j2 - this.f0));
        int i2 = j2 - this.f0 > 100 ? 12 : 24;
        if (m1Var == null) {
            return 0.0f;
        }
        this.f0 = j2;
        float f2 = i2;
        m1Var.k0(m1Var.O() + f2, m1Var.P() + f2);
        D0(m1Var, f2, f2);
        if (this.j != null && m1Var.hashCode() == this.j.hashCode() && (m1Var2 = this.k) != null) {
            m1Var2.k0(m1Var.O(), m1Var.P());
        }
        return f2;
    }

    public final void M1(PendantCustomEntity pendantCustomEntity, m1 m1Var) {
        float f2 = m1Var.B().a;
        float f3 = m1Var.B().b;
        float I = m1Var.I();
        float H = m1Var.H();
        float Q = m1Var.Q();
        if ((f2 == pendantCustomEntity.getCenterPositionX() && f3 == pendantCustomEntity.getCenterPositionY() && I == pendantCustomEntity.getPendantWidth() && H == pendantCustomEntity.getPendantHeight() && Q == pendantCustomEntity.getPendantRotation()) ? false : true) {
            boolean equals = TextUtils.equals("T1", pendantCustomEntity.getTier());
            glide.w_.a.m.a.b("aaax", "centerX:" + f2);
            if (!glide.r_.a.g.a.a && !equals) {
                int y2 = glide.w_.a.m.c.y();
                if (glide.w_.a.m.c.x() - glide.r_.a.g.a.b > 0 && glide.r_.a.g.a.c > 0.0f) {
                    List<Float> b2 = glide.r_.a.g.a.b(y2, glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, f2, f3);
                    f2 = b2.get(1).floatValue();
                    f3 = b2.get(2).floatValue();
                    I *= b2.get(0).floatValue();
                    H *= b2.get(0).floatValue();
                    glide.w_.a.m.a.b("aaax", "方法_centerX:" + f2);
                }
            }
            pendantCustomEntity.setCenterPositionX(f2);
            pendantCustomEntity.setCenterPositionY(f3);
            pendantCustomEntity.setPendantWidth(I);
            pendantCustomEntity.setPendantHeight(H);
            pendantCustomEntity.setPendantRotation(Q);
            if (equals) {
                glide.r_.a.d.v0 v0Var = new glide.r_.a.d.v0(6);
                v0Var.f(pendantCustomEntity);
                q.a.a.c.c().l(v0Var);
                return;
            }
            if (!pendantCustomEntity.isRelevance()) {
                glide.r_.a.n.g.n.c().l(pendantCustomEntity);
                return;
            }
            this.c.K(pendantCustomEntity);
            PendantCustomEntity i2 = glide.r_.a.n.g.n.c().i(pendantCustomEntity.getId().longValue());
            if (i2 != null) {
                if (new File(pendantCustomEntity.getPendantBgPath()).length() == new File(i2.getPendantBgPath()).length()) {
                    i2.setPendantWidth(pendantCustomEntity.getPendantWidth());
                    i2.setPendantHeight(pendantCustomEntity.getPendantHeight());
                    i2.setCenterPositionX(pendantCustomEntity.getCenterPositionX());
                    i2.setCenterPositionY(pendantCustomEntity.getCenterPositionY());
                    i2.setPendantRotation(pendantCustomEntity.getPendantRotation());
                    glide.r_.a.n.g.n.c().l(i2);
                }
            }
        }
    }

    public float N0(long j2, m1 m1Var) {
        m1 m1Var2;
        if (r0() || m1Var == null) {
            return 0.0f;
        }
        int i2 = j2 - this.j0 > 100 ? 12 : 24;
        this.j0 = j2;
        float f2 = i2;
        m1Var.k0(m1Var.O() + f2, m1Var.P());
        D0(m1Var, f2, 0.0f);
        if (this.j != null && m1Var.hashCode() == this.j.hashCode() && (m1Var2 = this.k) != null) {
            m1Var2.k0(m1Var.O(), m1Var.P());
        }
        return f2;
    }

    public final void N1() {
        Timer timer = this.P;
        if (timer != null) {
            timer.cancel();
            this.P = null;
        }
    }

    public void O(List<PendantCustomEntity> list, BgBean bgBean, int i2, int i3) {
        glide.w_.a.m.a.b("aaxx", "addNextGj");
        if (list.size() == 0) {
            return;
        }
        this.b.addForeGroundLayer(new m(bgBean, list.get(0), i2, i3, list));
    }

    public float O0(long j2, m1 m1Var) {
        m1 m1Var2;
        if (r0() || m1Var == null) {
            return 0.0f;
        }
        int i2 = j2 - this.d0 > 100 ? 12 : 24;
        this.d0 = j2;
        float f2 = i2;
        m1Var.k0(m1Var.O() + f2, m1Var.P() - f2);
        D0(m1Var, f2, -i2);
        if (this.j != null && m1Var.hashCode() == this.j.hashCode() && (m1Var2 = this.k) != null) {
            m1Var2.k0(m1Var.O(), m1Var.P());
        }
        return f2;
    }

    public final void O1() {
        Timer timer = this.Q;
        if (timer != null) {
            timer.cancel();
            this.Q = null;
        }
    }

    public synchronized void P(List<PendantCustomEntity> list) {
        W();
        Timer timer = new Timer();
        this.H = timer;
        timer.schedule(new r(), 3000L);
        glide.w_.a.m.a.b("aaae", "背景设置完成，开始显示挂件_addRelevanceList2");
        if (list.size() == 0) {
            i0 i0Var = this.F;
            if (i0Var != null) {
                i0Var.a();
            }
            I0();
            A1("", false);
            return;
        }
        this.S = true;
        this.T.clear();
        this.T.addAll(list);
        for (PendantCustomEntity pendantCustomEntity : this.W.keySet()) {
            m1 m1Var = this.W.get(pendantCustomEntity);
            if (m1Var != null) {
                m1Var.E0(pendantCustomEntity.getId() + "");
                m1Var.w0(pendantCustomEntity.getTier());
                if (!m1Var.f0()) {
                    m1Var.G0(true);
                }
            }
        }
        glide.w_.a.m.a.b("aaae", "加载关联挂件 重新设置 selPendantList：" + list.size());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (PendantCustomEntity pendantCustomEntity2 : list) {
            if (glide.r_.a.n.d.b(pendantCustomEntity2)) {
                arrayList2.add(pendantCustomEntity2);
            } else {
                this.T.remove(pendantCustomEntity2);
                arrayList.add(pendantCustomEntity2);
                if (this.T.size() == 0) {
                    glide.w_.a.m.a.b("aaae", "关联挂件添加完毕");
                    this.S = false;
                    q.a.a.c.c().l(new glide.r_.a.d.d(arrayList, 1));
                    i0 i0Var2 = this.F;
                    if (i0Var2 != null) {
                        i0Var2.a();
                    }
                }
            }
        }
        A1("", true);
        V();
        Timer timer2 = new Timer();
        this.Z = timer2;
        timer2.schedule(new s(arrayList2, arrayList), 0L, 20L);
    }

    public boolean P0(long j2) {
        Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
        while (it.hasNext()) {
            if (j2 == it.next().getId().longValue()) {
                return true;
            }
        }
        return false;
    }

    public final void P1(m1 m1Var, PendantCustomEntity pendantCustomEntity) {
        if (pendantCustomEntity.isSvga()) {
            glide.q_.b.i.b bVar = this.Y.get(Integer.valueOf(m1Var.hashCode()));
            glide.w_.a.m.a.b("aaxx", "decoderMap.size:" + this.Y.size());
            if (bVar == null) {
                return;
            }
            bVar.v(pendantCustomEntity.getPlayType());
            bVar.u(new h(m1Var, pendantCustomEntity));
            glide.w_.a.m.a.b("aaxx", "switchFramePool_decoder.hashCode():" + bVar.hashCode());
            m1Var.I0(bVar, new i(this));
        }
    }

    public synchronized void Q(String str) {
        m1 m1Var = this.C;
        if (m1Var != null) {
            m1Var.G0(true);
            this.C.y0(0.0f);
            this.C.L0(str, new p());
        } else {
            this.b.addForeGroundLayer(new q(str));
        }
    }

    public void Q0(long j2, PendantCustomEntity pendantCustomEntity) {
        long videoTime = pendantCustomEntity.getVideoTime() - (j2 / 1000);
        int i2 = (int) (videoTime / 1000);
        if (videoTime - (i2 * 1000) > 500) {
            i2++;
        }
        if (this.m0 != i2) {
            this.m0 = i2;
            if (i2 < 0) {
                this.m0 = 0;
            }
            if (glide.r_.a.n.d.s) {
                q.a.a.c.c().l(new glide.r_.a.d.a0(pendantCustomEntity, this.m0));
            }
        }
    }

    public final void R() {
        Timer timer = this.M;
        if (timer != null) {
            timer.cancel();
            this.M = null;
        }
    }

    public synchronized void R0(int i2) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            s2.C(i2);
            glide.w_.a.m.a.a("sendMessageToClient_message:" + i2);
        }
    }

    public float S(long j2, m1 m1Var) {
        m1 m1Var2;
        if (r0() || m1Var == null) {
            return 0.0f;
        }
        int i2 = j2 - this.h0 > 100 ? 12 : 24;
        this.h0 = j2;
        float f2 = i2;
        m1Var.k0(m1Var.O(), m1Var.P() + f2);
        D0(m1Var, 0.0f, f2);
        if (this.j != null && m1Var.hashCode() == this.j.hashCode() && (m1Var2 = this.k) != null) {
            m1Var2.k0(m1Var.O(), m1Var.P());
        }
        return f2;
    }

    public synchronized void S0(String str) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            s2.D(str);
        }
    }

    public final void T() {
        Timer timer = this.N;
        if (timer != null) {
            timer.cancel();
            this.N = null;
        }
    }

    public void T0(List<m1> list) {
    }

    public float[] U(float f2, float f3, float f4) {
        double sqrt = ((float) Math.sqrt((f2 * f2) + (f3 * f3))) + f4;
        return new float[]{(float) (Math.sin((float) Math.asin(f2 / r0)) * sqrt), (float) (Math.sin((float) Math.asin(f3 / r0)) * sqrt)};
    }

    public synchronized void U0(String str) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            s2.G(str);
        }
    }

    public final void V() {
        Timer timer = this.Z;
        if (timer != null) {
            timer.cancel();
            this.Z = null;
        }
    }

    public void V0(m1 m1Var) {
        this.q = m1Var;
    }

    public final void W() {
        Timer timer = this.H;
        if (timer != null) {
            timer.cancel();
            this.H = null;
        }
    }

    public void W0(LSOLayerTouchViewCustom lSOLayerTouchViewCustom, LSOSegmentLiveTest lSOSegmentLiveTest) {
        this.b = lSOSegmentLiveTest;
        this.a = lSOLayerTouchViewCustom;
        this.q = lSOSegmentLiveTest.getCameraLayer();
    }

    public synchronized void X() {
        m1 m1Var = this.C;
        if (m1Var != null) {
            m1Var.G0(false);
        }
        this.q.G0(true);
        q.a.a.c.c().l(new glide.r_.a.d.k(306));
    }

    public void X0(m1 m1Var) {
        this.B = m1Var;
    }

    public synchronized void Y(h0 h0Var) {
        if (r0()) {
            return;
        }
        this.U = false;
        B0();
        this.a.W();
        ArrayList arrayList = new ArrayList();
        Iterator<m1> it = this.b.getOverLayerList().iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            m1 next = it.next();
            Iterator<PendantCustomEntity> it2 = this.W.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
                PendantCustomEntity next2 = it2.next();
                m1 m1Var = this.W.get(next2);
                if (m1Var != null && next.hashCode() == m1Var.hashCode()) {
                    glide.w_.a.m.a.b("aaae", "跳过不删除:" + next2.getPendantName());
                    break;
                }
            }
            if (!z2) {
                glide.w_.a.m.a.b("aaae", "layer.getName():" + next.J());
                if (glide.r_.a.p.g0.a(next.T()) && !TextUtils.equals("T1", next.J())) {
                    arrayList.add(next);
                }
            }
        }
        if (this.i.size() > 0 || glide.r_.a.n.d.a_.size() > 0) {
            glide.r_.a.n.d.e();
            this.i.clear();
        }
        if (arrayList.size() > 0) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((m1) it3.next()).y0(0.0f);
            }
            glide.w_.a.m.a.b("aaae", "清除掉selPendantList，开始删除挂件_长度:" + arrayList.size());
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                m1 m1Var2 = (m1) arrayList.get(i2);
                glide.a_.c_.k V = m1Var2.V();
                if (V != null) {
                    V.b(0.0f);
                    V.a((c1) null);
                }
                this.b.releaseLayer(m1Var2, new j(m1Var2, i2, arrayList, h0Var));
            }
        } else {
            glide.w_.a.m.a.b("aaae", "挂件已全部删除：");
            q.a.a.c.c().l(new glide.r_.a.d.d(new ArrayList(), 5));
            if (h0Var != null) {
                h0Var.a();
            }
            this.U = true;
            for (PendantCustomEntity pendantCustomEntity : this.V.keySet()) {
                this.i.put(pendantCustomEntity.getId() + "", pendantCustomEntity);
            }
        }
    }

    public void Y0() {
        if (this.B == null) {
            return;
        }
        if (this.h.isFrontCamera()) {
            if (this.h.getMirrorMap().get(this.h.getCameraName()).booleanValue()) {
                this.B.q0(false, false);
                return;
            } else {
                this.B.q0(true, false);
                return;
            }
        }
        if (this.h.getMirrorMap().get(this.h.getCameraName()).booleanValue()) {
            this.B.q0(true, false);
        } else {
            this.B.q0(false, false);
        }
    }

    public void Z() {
        Y(null);
    }

    public synchronized void Z0(boolean z2) {
        this.G = z2;
    }

    public final void a() {
        Timer timer = this.L;
        if (timer != null) {
            timer.cancel();
            this.L = null;
        }
    }

    public final void a0(m1 m1Var, PendantCustomEntity pendantCustomEntity) {
        long delayShowTimeUse = pendantCustomEntity.getDelayShowTimeUse();
        if (!this.S && !TextUtils.equals("T1", pendantCustomEntity.getTier())) {
            delayShowTimeUse = 0;
        }
        glide.a_.c_.k kVar = null;
        if (delayShowTimeUse > 0 && (kVar = m1Var.V()) != null) {
            kVar.pause();
        }
        String tier = pendantCustomEntity.getTier();
        tier.hashCode();
        char c2 = 65535;
        switch (tier.hashCode()) {
            case 65:
                if (tier.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (tier.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (tier.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 85:
                if (tier.equals("U")) {
                    c2 = 3;
                    break;
                }
                break;
            case 86:
                if (tier.equals("V")) {
                    c2 = 4;
                    break;
                }
                break;
            case 87:
                if (tier.equals("W")) {
                    c2 = 5;
                    break;
                }
                break;
            case 2653:
                if (tier.equals("T1")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                a();
                if (delayShowTimeUse <= 0) {
                    t1(m1Var, pendantCustomEntity);
                    return;
                }
                Timer timer = new Timer();
                this.L = timer;
                timer.schedule(new e0(kVar, m1Var, pendantCustomEntity), delayShowTimeUse);
                return;
            case 1:
                R();
                if (delayShowTimeUse <= 0) {
                    t1(m1Var, pendantCustomEntity);
                    return;
                }
                Timer timer2 = new Timer();
                this.M = timer2;
                timer2.schedule(new f0(kVar, m1Var, pendantCustomEntity), delayShowTimeUse);
                return;
            case 2:
                T();
                if (delayShowTimeUse <= 0) {
                    t1(m1Var, pendantCustomEntity);
                    return;
                }
                Timer timer3 = new Timer();
                this.N = timer3;
                timer3.schedule(new a(kVar, m1Var, pendantCustomEntity), delayShowTimeUse);
                return;
            case 3:
                J1();
                if (delayShowTimeUse <= 0) {
                    t1(m1Var, pendantCustomEntity);
                    return;
                }
                Timer timer4 = new Timer();
                this.O = timer4;
                timer4.schedule(new b(kVar, m1Var, pendantCustomEntity), delayShowTimeUse);
                return;
            case 4:
                N1();
                if (delayShowTimeUse <= 0) {
                    t1(m1Var, pendantCustomEntity);
                    return;
                }
                Timer timer5 = new Timer();
                this.P = timer5;
                timer5.schedule(new c(kVar, m1Var, pendantCustomEntity), delayShowTimeUse);
                return;
            case 5:
                O1();
                if (delayShowTimeUse <= 0) {
                    t1(m1Var, pendantCustomEntity);
                    return;
                }
                Timer timer6 = new Timer();
                this.Q = timer6;
                timer6.schedule(new C0179d(kVar, m1Var, pendantCustomEntity), delayShowTimeUse);
                return;
            case 6:
                H1();
                if (delayShowTimeUse <= 0) {
                    t1(m1Var, pendantCustomEntity);
                    return;
                }
                Timer timer7 = new Timer();
                this.R = timer7;
                timer7.schedule(new e(kVar, m1Var, pendantCustomEntity), delayShowTimeUse);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r3 != 0.0f) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a1(int r7) {
        /*
            r6 = this;
            glide.a_.c_.m1 r0 = r6.j
            if (r0 == 0) goto L5d
            r1 = 2
            r2 = 0
            if (r7 != r1) goto L15
            float r1 = r6.x
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 == 0) goto L15
            float r3 = r6.y
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 == 0) goto L15
            goto L17
        L15:
            r1 = 0
            r3 = 0
        L17:
            r4 = 3
            if (r7 != r4) goto L28
            float r7 = r6.z
            int r4 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r4 == 0) goto L28
            float r4 = r6.A
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 == 0) goto L28
            r1 = r7
            r3 = r4
        L28:
            int r7 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r7 == 0) goto L5d
            int r7 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r7 == 0) goto L5d
            r0.D0(r1, r3)
            glide.a_.c_.m1 r7 = r6.k
            if (r7 == 0) goto L45
            r7 = 1098907648(0x41800000, float:16.0)
            int r7 = glide.w_.a.m.c.i(r7)
            glide.a_.c_.m1 r0 = r6.k
            float r7 = (float) r7
            float r1 = r1 + r7
            float r3 = r3 + r7
            r0.D0(r1, r3)
        L45:
            int r7 = glide.w_.a.m.c.y()
            int r0 = glide.r_.a.g.a.b
            glide.a_.c_.m1 r1 = r6.j
            float r7 = (float) r7
            r2 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r2
            float r0 = (float) r0
            float r0 = r0 / r2
            r1.k0(r7, r0)
            glide.a_.c_.m1 r1 = r6.k
            if (r1 == 0) goto L5d
            r1.k0(r7, r0)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.g.d.a1(int):void");
    }

    public void b0(int i2, m1 m1Var) {
        if (m1Var == null) {
            return;
        }
        float I = m1Var.I();
        float H = m1Var.H();
        if (i2 >= 0 || (I > 100.0f && H > 100.0f)) {
            float[] U = U(I, H, i2);
            m1Var.D0(U[0], U[1]);
            if (this.k != null) {
                int i3 = glide.w_.a.m.c.i(16.0f);
                double I2 = m1Var.I();
                double y2 = glide.w_.a.m.c.y();
                if (I2 < 0.9d * y2) {
                    i3 = glide.w_.a.m.c.i(14.0f);
                }
                if (I2 < 0.8d * y2) {
                    i3 = glide.w_.a.m.c.i(12.0f);
                }
                if (I2 < 0.7d * y2) {
                    i3 = glide.w_.a.m.c.i(10.0f);
                }
                if (I2 < 0.6d * y2) {
                    i3 = glide.w_.a.m.c.i(8.0f);
                }
                if (I2 < 0.5d * y2) {
                    i3 = glide.w_.a.m.c.i(6.0f);
                }
                if (I2 < 0.4d * y2) {
                    i3 = glide.w_.a.m.c.i(4.0f);
                }
                if (I2 < 0.3d * y2) {
                    i3 = glide.w_.a.m.c.i(3.0f);
                }
                if (I2 < 0.2d * y2) {
                    i3 = glide.w_.a.m.c.i(2.0f);
                }
                if (I2 < y2 * 0.1d) {
                    i3 = glide.w_.a.m.c.i(1.0f);
                }
                float f2 = i3;
                this.k.D0(U[0] + f2, U[1] + f2);
            }
            K0();
        }
    }

    public void b1(m1 m1Var) {
        this.j = m1Var;
    }

    public void c0() {
        if (r0() || this.r == null) {
            return;
        }
        this.v = true;
        glide.t_.a.f.b("是否镜像:" + this.b.getCameraLayer().b0());
        if (this.h.isFrontCamera()) {
            if (this.h.getMirrorMap().get(this.h.getCameraName()).booleanValue()) {
                this.r.q0(true, false);
                m1 m1Var = this.s;
                if (m1Var != null) {
                    m1Var.q0(true, false);
                }
                m1 m1Var2 = this.t;
                if (m1Var2 != null) {
                    m1Var2.q0(true, false);
                }
                m1 m1Var3 = this.u;
                if (m1Var3 != null) {
                    m1Var3.q0(true, false);
                    return;
                }
                return;
            }
            this.r.q0(false, false);
            m1 m1Var4 = this.s;
            if (m1Var4 != null) {
                m1Var4.q0(false, false);
            }
            m1 m1Var5 = this.t;
            if (m1Var5 != null) {
                m1Var5.q0(false, false);
            }
            m1 m1Var6 = this.u;
            if (m1Var6 != null) {
                m1Var6.q0(false, false);
                return;
            }
            return;
        }
        if (this.h.getMirrorMap().get(this.h.getCameraName()).booleanValue()) {
            this.r.q0(false, false);
            m1 m1Var7 = this.s;
            if (m1Var7 != null) {
                m1Var7.q0(false, false);
            }
            m1 m1Var8 = this.t;
            if (m1Var8 != null) {
                m1Var8.q0(false, false);
            }
            m1 m1Var9 = this.u;
            if (m1Var9 != null) {
                m1Var9.q0(false, false);
                return;
            }
            return;
        }
        this.r.q0(true, false);
        m1 m1Var10 = this.s;
        if (m1Var10 != null) {
            m1Var10.q0(true, false);
        }
        m1 m1Var11 = this.t;
        if (m1Var11 != null) {
            m1Var11.q0(true, false);
        }
        m1 m1Var12 = this.u;
        if (m1Var12 != null) {
            m1Var12.q0(true, false);
        }
    }

    public void c1(m1 m1Var) {
        this.k = m1Var;
    }

    public void d0() {
        if (r0() || this.r == null) {
            return;
        }
        this.v = false;
        glide.t_.a.f.b("是否镜像:" + this.b.getCameraLayer().b0());
        if (this.h.isFrontCamera()) {
            if (this.h.getMirrorMap().get(this.h.getCameraName()).booleanValue()) {
                this.r.q0(false, false);
                m1 m1Var = this.s;
                if (m1Var != null) {
                    m1Var.q0(false, false);
                }
                m1 m1Var2 = this.t;
                if (m1Var2 != null) {
                    m1Var2.q0(false, false);
                }
                m1 m1Var3 = this.u;
                if (m1Var3 != null) {
                    m1Var3.q0(false, false);
                    return;
                }
                return;
            }
            this.r.q0(true, false);
            m1 m1Var4 = this.s;
            if (m1Var4 != null) {
                m1Var4.q0(true, false);
            }
            m1 m1Var5 = this.t;
            if (m1Var5 != null) {
                m1Var5.q0(true, false);
            }
            m1 m1Var6 = this.u;
            if (m1Var6 != null) {
                m1Var6.q0(true, false);
                return;
            }
            return;
        }
        if (this.h.getMirrorMap().get(this.h.getCameraName()).booleanValue()) {
            this.r.q0(true, false);
            m1 m1Var7 = this.s;
            if (m1Var7 != null) {
                m1Var7.q0(true, false);
            }
            m1 m1Var8 = this.t;
            if (m1Var8 != null) {
                m1Var8.q0(true, false);
            }
            m1 m1Var9 = this.u;
            if (m1Var9 != null) {
                m1Var9.q0(true, false);
                return;
            }
            return;
        }
        this.r.q0(false, false);
        m1 m1Var10 = this.s;
        if (m1Var10 != null) {
            m1Var10.q0(false, false);
        }
        m1 m1Var11 = this.t;
        if (m1Var11 != null) {
            m1Var11.q0(false, false);
        }
        m1 m1Var12 = this.u;
        if (m1Var12 != null) {
            m1Var12.q0(false, false);
        }
    }

    public final void d1() {
        if (this.k == null || this.j == null) {
            return;
        }
        int i2 = glide.w_.a.m.c.i(16.0f);
        double I = this.j.I();
        double y2 = glide.w_.a.m.c.y();
        if (I < 0.9d * y2) {
            i2 = glide.w_.a.m.c.i(14.0f);
        }
        if (I < 0.8d * y2) {
            i2 = glide.w_.a.m.c.i(12.0f);
        }
        if (I < 0.7d * y2) {
            i2 = glide.w_.a.m.c.i(10.0f);
        }
        if (I < 0.6d * y2) {
            i2 = glide.w_.a.m.c.i(8.0f);
        }
        if (I < 0.5d * y2) {
            i2 = glide.w_.a.m.c.i(6.0f);
        }
        if (I < 0.4d * y2) {
            i2 = glide.w_.a.m.c.i(4.0f);
        }
        if (I < 0.3d * y2) {
            i2 = glide.w_.a.m.c.i(3.0f);
        }
        if (I < 0.2d * y2) {
            i2 = glide.w_.a.m.c.i(2.0f);
        }
        if (I < y2 * 0.1d) {
            i2 = glide.w_.a.m.c.i(1.0f);
        }
        this.k.k0(this.j.O(), this.j.P());
        float f2 = i2;
        this.k.D0(this.j.I() + f2, this.j.H() + f2);
    }

    public int e0() {
        return this.J;
    }

    public void e1(int i2) {
        this.J = i2;
        if (i2 == 0) {
            R0(523);
        } else if (i2 == 1) {
            R0(519);
        } else if (i2 == 2) {
            R0(520);
        }
    }

    public List<m1> f0() {
        ArrayList arrayList = new ArrayList();
        m1 m1Var = this.r;
        if (m1Var != null && m1Var.f0() && TextUtils.equals(this.r.J(), "gs")) {
            arrayList.add(this.r);
        }
        m1 m1Var2 = this.s;
        if (m1Var2 != null && m1Var2.f0()) {
            arrayList.add(this.s);
        }
        m1 m1Var3 = this.t;
        if (m1Var3 != null && m1Var3.f0()) {
            arrayList.add(this.t);
        }
        m1 m1Var4 = this.u;
        if (m1Var4 != null && m1Var4.f0()) {
            arrayList.add(this.u);
        }
        return arrayList;
    }

    public void f1() {
        if (r0()) {
            return;
        }
        float rxEdgeCropNum = this.h.getRxEdgeCropNum() / 100.0f;
        int zbType = this.h.getZbType();
        if (zbType != 2) {
            if (zbType == 3) {
                glide.a_.a_.a A = this.b.getCameraLayer().A();
                if (A != null) {
                    A.f(0, rxEdgeCropNum);
                    glide.w_.a.m.a.b("aaat", "设置ai边缘缩放_cropNum:" + rxEdgeCropNum);
                    return;
                }
                return;
            }
            if (zbType != 4) {
                return;
            }
        }
        glide.a_.c_.q E = this.b.getCameraLayer().E();
        if (E != null) {
            if (!this.b0) {
                E.e(true);
                this.b0 = true;
            }
            E.m(614, rxEdgeCropNum);
            glide.w_.a.m.a.b("aaat", "设置抠图边缘缩放_cropNum:" + rxEdgeCropNum);
        }
    }

    public float g0() {
        return this.y;
    }

    public void g1(boolean z2) {
        this.E = z2;
    }

    public float h0() {
        return this.x;
    }

    public void h1() {
        this.s = null;
        this.t = null;
        this.u = null;
        this.a.setFenShenNull();
    }

    public float i0() {
        return this.A;
    }

    public void i1(int i2) {
        this.w = i2;
    }

    public float j0() {
        return this.z;
    }

    public void j1(m1 m1Var) {
        if (this.r == null && m1Var != null) {
            this.r = m1Var;
        }
        this.a.setFenShenZSLayer(m1Var);
        A1("", false);
    }

    public List<PendantCustomEntity> k0(List<PendantCustomEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (PendantCustomEntity pendantCustomEntity : list) {
            if (this.X.get(pendantCustomEntity) == null) {
                arrayList.add(pendantCustomEntity);
            }
        }
        glide.w_.a.m.a.b("aaae", "getSetBgCurNeedAddGj_当前场景默认显示的挂件数量_bgGlList.size()：" + list.size());
        glide.w_.a.m.a.b("aaae", "getSetBgCurNeedAddGj_当前场景还需要添加的挂件数量_setBgCurNeedAddGjList.size()：" + arrayList.size());
        return arrayList;
    }

    public void k1(m1 m1Var) {
        if (this.s == null && m1Var != null) {
            this.s = m1Var;
            m1Var.w0("分身2");
        }
        this.a.setFenShenZSLayer2(m1Var);
        A1("", false);
    }

    public m1 l0() {
        return this.C;
    }

    public void l1(m1 m1Var, m1 m1Var2, m1 m1Var3) {
        if (this.s == null && m1Var != null) {
            this.s = m1Var;
            m1Var.w0("分身2");
        }
        if (this.t == null && m1Var2 != null) {
            this.t = m1Var2;
            m1Var2.w0("分身3");
        }
        if (this.u == null && m1Var3 != null) {
            this.u = m1Var3;
            m1Var3.w0("分身3");
        }
        this.a.setFenShenZSLayer234(m1Var, m1Var2, m1Var3);
        A1("", false);
    }

    public int m0() {
        return this.I;
    }

    public void m1() {
        float f2;
        float f3;
        if (!this.h.isLSOProtectArea()) {
            this.b.setGreenMattingProtectRect(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        glide.a_.c_.v D = this.b.getCameraLayer().D();
        float f4 = D.a + (D.c / 2.0f);
        float f5 = D.b + (D.d / 2.0f);
        RectF rectF = this.m;
        float width = rectF.left + (rectF.width() / 2.0f);
        RectF rectF2 = this.m;
        float height = rectF2.top + (rectF2.height() / 2.0f);
        float abs = Math.abs(width - f4);
        float f6 = D.c;
        float f7 = (f6 / 2.0f) + (f6 / 2.0f);
        float f8 = 1.0f;
        if (abs < f7) {
            float abs2 = Math.abs(height - f5);
            float f9 = D.d;
            if (abs2 < (f9 / 2.0f) + (f9 / 2.0f)) {
                float f10 = D.a;
                RectF rectF3 = this.m;
                float f11 = rectF3.left;
                float f12 = f10 < f11 ? (f11 - f10) / D.c : 0.0f;
                if (f10 + D.c > f11 + rectF3.width()) {
                    RectF rectF4 = this.m;
                    f3 = ((rectF4.left + rectF4.width()) - D.a) / D.c;
                } else {
                    f3 = 1.0f;
                }
                float f13 = D.b;
                RectF rectF5 = this.m;
                float f14 = rectF5.top;
                r1 = f13 < f14 ? (f14 - f13) / D.d : 0.0f;
                if (f13 + D.d > f14 + rectF5.height()) {
                    RectF rectF6 = this.m;
                    f8 = ((rectF6.top + rectF6.height()) - D.b) / D.d;
                }
                f2 = r1;
                r1 = f12;
                this.b.setGreenMattingProtectRect(r1, f3, f2, f8);
                this.h.setGreenMattingProtectRect(r1, f3, f2, f8);
            }
        }
        f2 = 0.0f;
        f3 = 0.0f;
        f8 = 0.0f;
        this.b.setGreenMattingProtectRect(r1, f3, f2, f8);
        this.h.setGreenMattingProtectRect(r1, f3, f2, f8);
    }

    public synchronized void n0() {
        V();
        I0();
        this.T.clear();
        this.S = false;
    }

    public void n1(float f2, float f3) {
        this.x = f2;
        this.y = f3;
    }

    public void o0() {
        this.a.setTouchPlayer(this.b, false);
        this.a.setDisableSelectLine(false);
        this.a.setOnLayerTouchListener(new w());
        this.a.setIZoomCheckCallback(new a0());
        this.a.setPendantLayerMoveCallback(new b0());
        this.a.setAddPendantMap(this.i);
    }

    public void o1(float f2, float f3) {
        this.z = f2;
        this.A = f3;
    }

    public ZbSettingConfig p0(boolean z2) {
        List list;
        List list2;
        String h2 = glide.w_.a.m.i.h(ZbSettingConfig.ZB_SETTING_CONFIG);
        ZbSettingConfig zbSettingConfig = !TextUtils.isEmpty(h2) ? (ZbSettingConfig) glide.w_.a.m.f.b(h2, ZbSettingConfig.class) : null;
        if (zbSettingConfig == null) {
            zbSettingConfig = new ZbSettingConfig();
        }
        S0('B' + zbSettingConfig.getSelPortraitTransitions() + "-" + zbSettingConfig.getSelPendantTransitions());
        R0(zbSettingConfig.isAllTransitionsDisableOpen() ? 240 : 239);
        int zbType = zbSettingConfig.getZbType();
        if (zbType != 1 && zbType != 2 && zbType != 3 && zbType != 4) {
            zbSettingConfig.setZbType(3);
        }
        if (zbType == 4) {
            zbSettingConfig.setZbType(2);
            zbType = 2;
        }
        this.I = zbType;
        zbSettingConfig.setKtColorType(0);
        if (zbSettingConfig.getProductLoopTime() > 30) {
            zbSettingConfig.setProductLoopTime(3);
        }
        zbSettingConfig.setOpenCompare(false);
        this.h = zbSettingConfig;
        if (!glide.w_.a.m.i.a("is_add_yqm_pmd")) {
            ArrayList arrayList = new ArrayList();
            MarqueeTemplateBean marqueeTemplateBean = new MarqueeTemplateBean();
            marqueeTemplateBean.setSel(false);
            marqueeTemplateBean.setTemplateName("邀请字幕");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("主播同款“易创相机”， 填写邀请码" + glide.w_.a.b.b.j().getDiscountCode() + " ，可领取我送你的体验会员，限时领取！");
            marqueeTemplateBean.setMarqueeTextList(arrayList2);
            String marqueeTemplateContentJson = zbSettingConfig.getMarqueeTemplateContentJson();
            if (!TextUtils.isEmpty(marqueeTemplateContentJson) && (list2 = (List) glide.w_.a.m.f.c().fromJson(marqueeTemplateContentJson, new k(this).getType())) != null && list2.size() > 0) {
                arrayList.addAll(list2);
            }
            arrayList.add(marqueeTemplateBean);
            zbSettingConfig.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(arrayList), true);
            glide.w_.a.m.i.j("is_add_yqm_pmd", true);
        }
        if (!glide.w_.a.m.i.a("is_add_game_pmd")) {
            ArrayList arrayList3 = new ArrayList();
            String marqueeTemplateContentJson2 = zbSettingConfig.getMarqueeTemplateContentJson();
            if (!TextUtils.isEmpty(marqueeTemplateContentJson2) && (list = (List) glide.w_.a.m.f.c().fromJson(marqueeTemplateContentJson2, new v(this).getType())) != null && list.size() > 0) {
                arrayList3.addAll(list);
            }
            zbSettingConfig.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(arrayList3), true);
            glide.w_.a.m.i.j("is_add_game_pmd", true);
        }
        TextUtils.isEmpty(zbSettingConfig.getMarqueeTemplateContentJson());
        return zbSettingConfig;
    }

    public void p1() {
        if (r0()) {
            return;
        }
        LSOGreenMattingType greenMattingType = this.b.getGreenMattingType();
        if (greenMattingType == LSOGreenMattingType.GREEN_MATTING || greenMattingType == LSOGreenMattingType.RED_MATTING) {
            this.b.getCameraLayer().n0(this.h.getKtStrength());
        }
        if (greenMattingType == LSOGreenMattingType.BLUE_MATTING) {
            this.b.getCameraLayer().n0(this.h.getKtLanMuStrength());
        }
    }

    public boolean q0() {
        return this.v;
    }

    public void q1() {
        if (r0()) {
            return;
        }
        if (this.b.getGreenMattingType() == LSOGreenMattingType.GREEN_MATTING) {
            this.b.getCameraLayer().u0(glide.r_.a.p.g0.c(0, this.h.getLmLatitude()));
        }
        if (this.b.getGreenMattingType() == LSOGreenMattingType.BLUE_MATTING) {
            this.b.getCameraLayer().s0(glide.r_.a.p.g0.c(1, this.h.getLanMuLatitude()));
        }
    }

    public final boolean r0() {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.b;
        if (lSOSegmentLiveTest == null || lSOSegmentLiveTest.getCameraLayer() == null) {
            return true;
        }
        if (this.q != null) {
            return false;
        }
        this.q = this.b.getCameraLayer();
        return false;
    }

    public void r1() {
        if (!r0() && this.b.getGreenMattingType() == LSOGreenMattingType.GREEN_MATTING) {
            if (this.h.isKtReinforce()) {
                this.b.getCameraLayer().t0(210.0f);
            } else {
                this.b.getCameraLayer().t0(170.0f);
            }
        }
    }

    public void s0() {
        if (r0()) {
            return;
        }
        if (!this.h.isOpenFillet()) {
            this.b.getCameraLayer().t();
            return;
        }
        File externalFilesDir = glide.w_.a.b.c.i().j().getExternalFilesDir("frame_fillet");
        File file = new File(externalFilesDir.getAbsolutePath() + "/alpha_corners.png");
        if (!file.exists()) {
            glide.w_.a.m.c.a("alpha_corners.png", "/alpha_corners.png", externalFilesDir);
        }
        this.b.getCameraLayer().r0(BitmapFactory.decodeFile(file.getAbsolutePath()), true);
    }

    public void s1(i0 i0Var) {
        this.F = i0Var;
    }

    public void t0() {
        if (r0()) {
            return;
        }
        glide.t_.a.f.b("是否镜像:" + this.b.getCameraLayer().b0());
        if (this.h.isFrontCamera()) {
            this.D.post(new y(this));
            if (this.h.getMirrorMap().get(this.h.getCameraName()).booleanValue()) {
                this.q.q0(false, false);
            } else {
                this.q.q0(true, false);
            }
        } else {
            this.D.post(new z(this));
            if (this.h.getMirrorMap().get(this.h.getCameraName()).booleanValue()) {
                this.q.q0(true, false);
            } else {
                this.q.q0(false, false);
            }
        }
        if (this.v) {
            c0();
        } else {
            d0();
        }
    }

    public final void t1(m1 m1Var, PendantCustomEntity pendantCustomEntity) {
        glide.a_.c_.k V;
        glide.w_.a.m.a.b("aaae", "isCurSetBg:" + this.G);
        float alphaFloat = pendantCustomEntity.getAlphaFloat();
        glide.r_.a.p.x.u(pendantCustomEntity);
        if (!this.G) {
            q.a.a.c.c().l(new w0(m1Var, pendantCustomEntity, 5));
            boolean z2 = this.h.isAllTransitionsDisableOpen() || TextUtils.equals(this.h.getSelPendantTransitions(), "no_animation");
            boolean equals = TextUtils.equals(pendantCustomEntity.getTransitionsSel(), "no_animation");
            if (z2 && equals) {
                if (!m1Var.f0()) {
                    m1Var.G0(true);
                }
                m1Var.y0(alphaFloat);
                P1(m1Var, pendantCustomEntity);
                glide.w_.a.m.a.b("aaae", "setOpacityPercent:" + alphaFloat);
            } else {
                new Timer().schedule(new f(m1Var, alphaFloat, pendantCustomEntity), 80L);
            }
        }
        if (pendantCustomEntity.isSvga() || (V = m1Var.V()) == null) {
            return;
        }
        if (!pendantCustomEntity.getIsOpenVoice() || glide.w_.a.m.i.a("is_close_voice")) {
            V.b(0.0f);
        } else {
            V.b(pendantCustomEntity.getVoiceNum().intValue() / 100.0f);
        }
        pendantCustomEntity.setProgress(0);
        V.a(new g(pendantCustomEntity, V));
    }

    public boolean u0() {
        glide.w_.a.m.a.b("aaat", "isRelevanceAddPendant_relevanceList.size():" + this.T.size());
        return this.T.size() > 0;
    }

    public void u1(m1 m1Var, PendantCustomEntity pendantCustomEntity, float f2, float f3, BgBean bgBean) {
        v1(m1Var, pendantCustomEntity, f2, f3, bgBean, 0, 0);
    }

    public boolean v0(m1 m1Var) {
        if (m1Var == null) {
            return false;
        }
        return TextUtils.equals("Camera", m1Var.J()) || TextUtils.equals("ts", m1Var.J());
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v1(glide.a_.c_.m1 r18, com.luxin.yichuang.template.db.entity.PendantCustomEntity r19, float r20, float r21, com.luxin.yichuang.template.db.entity.BgBean r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.g.d.v1(glide.a_.c_.m1, com.luxin.yichuang.template.db.entity.PendantCustomEntity, float, float, com.luxin.yichuang.template.db.entity.BgBean, int, int):void");
    }

    public boolean w0() {
        TipPop tipPop = this.n;
        return tipPop != null && tipPop.o();
    }

    public void w1(PendantView pendantView) {
        this.c = pendantView;
        pendantView.setVisibility(4);
        this.c.setSelStickersCallback(new c0());
    }

    public float x0(long j2, m1 m1Var) {
        m1 m1Var2;
        if (r0() || m1Var == null) {
            return 0.0f;
        }
        int i2 = j2 - this.e0 > 100 ? 12 : 24;
        this.e0 = j2;
        float f2 = i2;
        m1Var.k0(m1Var.O() - f2, m1Var.P() + f2);
        D0(m1Var, -i2, f2);
        if (this.j != null && m1Var.hashCode() == this.j.hashCode() && (m1Var2 = this.k) != null) {
            m1Var2.k0(m1Var.O(), m1Var.P());
        }
        return f2;
    }

    public final void x1(m1 m1Var, float f2, float f3, float f4, float f5) {
        float f6 = glide.r_.a.g.a.b;
        float y2 = glide.w_.a.m.c.y();
        if (f4 != 0.0f) {
            float max = (f4 * Math.max(y2 / f4, f6 / f5)) / f2;
            m1Var.k0(glide.w_.a.m.c.y() / 2.0f, glide.r_.a.g.a.b / 2.0f);
            m1Var.D0(f2 * max, f3 * max);
        } else {
            float min = Math.min(y2 / f2, f6 / f3);
            m1Var.k0(glide.w_.a.m.c.y() / 2.0f, glide.r_.a.g.a.b / 2.0f);
            m1Var.D0(f2 * min, f3 * min);
        }
    }

    public float y0(long j2, m1 m1Var) {
        m1 m1Var2;
        if (r0() || m1Var == null) {
            return 0.0f;
        }
        int i2 = j2 - this.i0 > 100 ? 12 : 24;
        this.i0 = j2;
        m1Var.k0(m1Var.O() - i2, m1Var.P());
        float f2 = -i2;
        D0(m1Var, f2, 0.0f);
        if (this.j != null && m1Var.hashCode() == this.j.hashCode() && (m1Var2 = this.k) != null) {
            m1Var2.k0(m1Var.O(), m1Var.P());
        }
        return f2;
    }

    public void y1(LSOLayerProstectArea lSOLayerProstectArea) {
        this.l = lSOLayerProstectArea;
        this.m = lSOLayerProstectArea.getareaBox();
        this.l.setOnLayerTouchListener(new d0());
    }

    public float z0(long j2, m1 m1Var) {
        m1 m1Var2;
        if (r0() || m1Var == null) {
            return 0.0f;
        }
        int i2 = j2 - this.c0 > 100 ? 12 : 24;
        this.c0 = j2;
        float f2 = i2;
        m1Var.k0(m1Var.O() - f2, m1Var.P() - f2);
        float f3 = -i2;
        D0(m1Var, f3, f3);
        if (this.j != null && m1Var.hashCode() == this.j.hashCode() && (m1Var2 = this.k) != null) {
            m1Var2.k0(m1Var.O(), m1Var.P());
        }
        return f2;
    }

    public void z1(BgBean bgBean, boolean z2) {
        this.o = bgBean;
        this.p = z2;
    }
}
