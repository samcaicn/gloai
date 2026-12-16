package com.ss.avframework.livestreamv2.c;

import android.content.Context;
import android.opengl.GLES20;
import android.util.AndroidRuntimeException;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.livestreamv2.c.f;
import com.ss.avframework.livestreamv2.c.g;
import com.ss.avframework.livestreamv2.c.i;
import com.ss.avframework.livestreamv2.p;
import com.ss.avframework.livestreamv2.q;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: LayerControl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i implements View.OnTouchListener, g {

    /* renamed from: g, reason: collision with root package name */
    private static AtomicInteger f693g = new AtomicInteger(0);
    private final String a = "LayerControl";
    private com.ss.avframework.livestreamv2.h.a b;
    private com.ss.avframework.livestreamv2.l c;

    /* renamed from: d, reason: collision with root package name */
    private final List<g.a> f694d;

    /* renamed from: e, reason: collision with root package name */
    private String f695e;

    /* renamed from: f, reason: collision with root package name */
    private SurfaceHolder f696f;
    private e h;

    /* compiled from: LayerControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface e {
        boolean a(View view, MotionEvent motionEvent);
    }

    static /* synthetic */ void a(i iVar, g.a aVar) {
        iVar.b((g.a) ZeusTransformUtils.wrapperContextForParams(aVar, g.a.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ int i() {
        return j();
    }

    private static int j() {
        return f693g.incrementAndGet();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        e eVar = this.h;
        if (eVar != null) {
            return eVar.a(view, motionEvent);
        }
        return false;
    }

    public void a(View view, Context context, long j) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.h.a aVar = this.b;
        if (aVar == null) {
            com.ss.avframework.livestreamv2.h.a a2 = com.ss.avframework.livestreamv2.h.c.a(j);
            this.b = a2;
            a2.a(true);
            aVar = this.b;
        }
        if (view == null) {
            aVar.a((com.ss.avframework.livestreamv2.l) null);
            k();
            return;
        }
        com.ss.avframework.livestreamv2.l a3 = com.ss.avframework.livestreamv2.h.c.a(j, view, context2, aVar);
        if ((2 & j) != 0 || (32 & j) != 0) {
            a3.a(true);
        } else {
            a3.a(false);
        }
        if ((4 & j) != 0 || (64 & j) != 0) {
            a3.a(true, true);
        } else {
            a3.a(false, true);
        }
        if ((8 & j) != 0 || (j & 128) != 0) {
            a3.a(true, false);
        } else {
            a3.a(false, false);
        }
        if (ZeusTransformUtils.instanceOf(view, SurfaceView.class)) {
            this.f696f = ((SurfaceView) ZeusTransformUtils.preCheckCast(view, SurfaceView.class, "com.byted.broadcast.lite")).getHolder();
        }
        aVar.a(a3);
        com.ss.avframework.livestreamv2.l lVar = this.c;
        if (lVar != null) {
            lVar.a();
        }
        this.c = a3;
        view.setOnTouchListener(this);
    }

    private void k() {
        com.ss.avframework.livestreamv2.l lVar = this.c;
        if (lVar != null) {
            this.f696f = null;
            lVar.a();
            this.c = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.g
    public void a(String str) {
        this.f695e = str;
    }

    @Override // com.ss.avframework.livestreamv2.c.g
    public VideoMixer d() {
        return this.b;
    }

    @Override // com.ss.avframework.livestreamv2.c.g
    public com.ss.avframework.livestreamv2.l e() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LayerControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class d implements g.a, p {
        protected String b;
        protected int c;

        /* renamed from: d, reason: collision with root package name */
        protected int f697d;

        /* renamed from: e, reason: collision with root package name */
        protected int f698e;

        /* renamed from: f, reason: collision with root package name */
        protected VideoMixer.VideoMixerDescription f699f;
        private boolean a = true;
        private int h = 0;
        private q i = new q(1000);

        public d(String str, int i, int i2, VideoMixer.VideoMixerDescription videoMixerDescription) {
            this.b = str;
            this.f697d = i;
            this.f698e = i2;
            a(str);
            a(videoMixerDescription);
        }

        public void a(String str) {
            if (i.this.b != null) {
                this.c = i.this.b.e();
                i.this.b.a(this.c, str);
                this.f699f = i.this.b.b(this.c);
            }
        }

        @Override // com.ss.avframework.livestreamv2.c.f.a
        public String b() {
            return this.b;
        }

        @Override // com.ss.avframework.livestreamv2.c.f.a
        public VideoMixer.VideoMixerDescription c() {
            return this.f699f;
        }

        @Override // com.ss.avframework.livestreamv2.c.f.a
        public void a(VideoMixer.VideoMixerDescription videoMixerDescription) {
            VideoMixer.VideoMixerDescription videoMixerDescription2;
            if (videoMixerDescription == null || (videoMixerDescription2 = this.f699f) == null) {
                return;
            }
            videoMixerDescription2.a(videoMixerDescription);
            com.ss.avframework.livestreamv2.h.a aVar = i.this.b;
            if (aVar != null) {
                synchronized (aVar) {
                    aVar.a(this.c, this.f699f);
                }
            }
        }

        void g() {
            com.ss.avframework.livestreamv2.h.a aVar = i.this.b;
            if (aVar != null) {
                aVar.a(this.c);
            }
        }

        public void f() {
            g();
            i.a(i.this, this);
        }

        @Override // com.ss.avframework.livestreamv2.c.f.a
        public int d() {
            return this.f697d;
        }

        @Override // com.ss.avframework.livestreamv2.c.f.a
        public int e() {
            return this.f698e;
        }

        @Override // com.ss.avframework.livestreamv2.c.f.a
        public void a(boolean z) {
            com.ss.avframework.livestreamv2.h.a aVar = i.this.b;
            if (aVar != null) {
                aVar.a(this.c, z);
            }
        }

        public void a() {
            f();
        }
    }

    /* compiled from: LayerControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class b extends d {
        public b(String str, int i, int i2, VideoMixer.VideoMixerDescription videoMixerDescription) {
            super(str, i, i2, videoMixerDescription);
        }

        @Override // com.ss.avframework.livestreamv2.c.i.d, com.ss.avframework.livestreamv2.c.f.a
        public void a(VideoMixer.VideoMixerDescription videoMixerDescription) {
            if (videoMixerDescription != null) {
                this.f699f.a(videoMixerDescription);
            }
        }

        @Override // com.ss.avframework.livestreamv2.c.i.d
        public void a(String str) {
            this.c = -1;
            this.f699f = VideoMixer.VideoMixerDescription.b();
            a(false);
        }

        @Override // com.ss.avframework.livestreamv2.c.i.d, com.ss.avframework.livestreamv2.c.f.a
        public void a(boolean z) {
            if (this.f699f != null) {
                if (z) {
                    this.f699f.f881f &= -9;
                } else {
                    this.f699f.f881f |= 8;
                }
            }
            com.ss.avframework.livestreamv2.h.a aVar = i.this.b;
            if (aVar != null) {
                aVar.b(z);
            }
        }

        @Override // com.ss.avframework.livestreamv2.c.i.d
        public void f() {
            if (i.this.b != null) {
                i.this.b.b(false);
            }
        }
    }

    /* compiled from: LayerControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a extends d {
        public a(String str, int i, int i2, VideoMixer.VideoMixerDescription videoMixerDescription) {
            super(str, i, i2, videoMixerDescription);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LayerControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c extends d {
        private CountDownLatch h;
        private int i;
        private int[] j;
        private com.ss.avframework.buffer.a k;
        private GlRenderDrawer l;
        private boolean m;
        private EffectWrapper.AlgorithmResult n;

        @Override // com.ss.avframework.livestreamv2.c.i.d
        public void f() {
        }

        public c(String str, int i, int i2, VideoMixer.VideoMixerDescription videoMixerDescription) {
            super(str, i, i2, videoMixerDescription);
            this.h = new CountDownLatch(1);
            this.i = i.i();
            this.j = new int[]{0, 0, 0};
            this.m = false;
        }

        private void h() {
            int[] iArr = this.j;
            if (iArr[0] <= 0) {
                return;
            }
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            int i = 0;
            while (true) {
                int[] iArr2 = this.j;
                if (i >= iArr2.length) {
                    return;
                }
                iArr2[i] = 0;
                i++;
            }
        }

        @Override // com.ss.avframework.livestreamv2.c.i.d, com.ss.avframework.livestreamv2.p
        public void a() {
            super.f();
            com.ss.avframework.utils.h.a(GLThreadManager.m(), new Runnable() { // from class: com.ss.avframework.livestreamv2.c.-$$Lambda$i$c$x-_IXLI7kO7ZaL3yMd682Z4qPl4
                @Override // java.lang.Runnable
                public final void run() {
                    i.c.this.j();
                }
            });
            EffectWrapper.AlgorithmResult algorithmResult = this.n;
            if (algorithmResult != null) {
                algorithmResult.a();
                this.n = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void j() {
            h();
            GlRenderDrawer glRenderDrawer = this.l;
            if (glRenderDrawer != null) {
                glRenderDrawer.a();
                this.l = null;
            }
            com.ss.avframework.buffer.a aVar = this.k;
            if (aVar != null) {
                aVar.e();
                this.k = null;
            }
            this.m = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i() {
        AVLog.e("LayerControl", "Construct " + this);
        this.f694d = new ArrayList();
    }

    @Override // com.ss.avframework.livestreamv2.c.f
    public f.a a() {
        return b(this.f695e);
    }

    @Override // com.ss.avframework.livestreamv2.c.f
    public float b() {
        com.ss.avframework.livestreamv2.l lVar = this.c;
        if (lVar != null) {
            return lVar.c();
        }
        return 0.0f;
    }

    @Override // com.ss.avframework.livestreamv2.c.f
    public void c() {
        VideoMixer d2 = d();
        if (d2 != null) {
            d2.f();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.g
    public g.a a(String str, VideoMixer.VideoMixerDescription videoMixerDescription, int i, int i2, int i3) {
        g.a aVar;
        if (b(str) != null) {
            InvalidParameterException invalidParameterException = new InvalidParameterException("Layer name '" + str + "' already exist.");
            AVLog.a("LayerControl", invalidParameterException.getMessage(), invalidParameterException);
            return null;
        }
        if (i3 == 1) {
            aVar = new a(str, i, i2, videoMixerDescription);
        } else if (i3 == 3) {
            aVar = new c(str, i, i2, videoMixerDescription);
        } else if (i3 == 4) {
            aVar = new b(str, i, i2, videoMixerDescription);
        } else {
            aVar = new d(str, i, i2, videoMixerDescription);
        }
        a(aVar);
        return aVar;
    }

    private void a(g.a aVar) {
        g.a aVar2 = (g.a) ZeusTransformUtils.wrapperContextForParams(aVar, g.a.class, "com.byted.broadcast.lite");
        synchronized (this.f694d) {
            AVLog.e("LayerControl", "Create Layer(name:" + aVar2.b() + ",w:" + aVar2.d() + ",h:" + aVar2.e() + ")");
            if (this.f694d.contains(aVar2)) {
                throw new AndroidRuntimeException("BUG");
            }
            this.f694d.add(aVar2);
        }
    }

    private g.a b(String str) {
        if (str == null) {
            return null;
        }
        synchronized (this.f694d) {
            Iterator<g.a> it = this.f694d.iterator();
            while (it.hasNext()) {
                g.a aVar = (g.a) ZeusTransformUtils.preCheckCast(it.next(), g.a.class, "com.byted.broadcast.lite");
                if (aVar.b().equals(str)) {
                    return aVar;
                }
            }
            return null;
        }
    }

    private void b(g.a aVar) {
        g.a aVar2 = (g.a) ZeusTransformUtils.wrapperContextForParams(aVar, g.a.class, "com.byted.broadcast.lite");
        if (aVar2 != null) {
            synchronized (this.f694d) {
                AVLog.e("LayerControl", "Remove Layer(name:" + aVar2.b() + ",w:" + aVar2.d() + ",h:" + aVar2.e() + ")");
                this.f694d.remove(aVar2);
            }
        }
    }

    public void f() {
        synchronized (this.f694d) {
            Iterator<g.a> it = this.f694d.iterator();
            while (it.hasNext()) {
                g.a aVar = (g.a) ZeusTransformUtils.preCheckCast(it.next(), g.a.class, "com.byted.broadcast.lite");
                if (aVar != null) {
                    VideoMixer.VideoMixerDescription c2 = aVar.c();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Dump Layer(name:");
                    sb.append(aVar.b());
                    sb.append(",w:");
                    sb.append(aVar.d());
                    sb.append(",h:");
                    sb.append(aVar.e());
                    sb.append(",");
                    sb.append(c2 != null ? c2.toString() : "");
                    AVLog.e("LayerControl", sb.toString());
                }
            }
        }
    }

    public void g() {
        AVLog.e("LayerControl", "Release " + this);
        f();
        synchronized (this.f694d) {
            Iterator<g.a> it = this.f694d.iterator();
            while (it.hasNext()) {
                ((d) ZeusTransformUtils.preCheckCast((d) ZeusTransformUtils.preCheckCast((g.a) ZeusTransformUtils.preCheckCast(it.next(), g.a.class, "com.byted.broadcast.lite"), d.class, "com.byted.broadcast.lite"), d.class, "com.byted.broadcast.lite")).g();
            }
            this.f694d.clear();
        }
        com.ss.avframework.livestreamv2.l lVar = this.c;
        if (lVar != null) {
            lVar.a();
            this.c = null;
        }
        com.ss.avframework.livestreamv2.h.a aVar = this.b;
        if (aVar != null) {
            synchronized (aVar) {
                this.b.a();
                this.b = null;
            }
        }
    }

    public boolean h() {
        com.ss.avframework.livestreamv2.h.a aVar = this.b;
        if (aVar != null) {
            return aVar.c();
        }
        return false;
    }
}
