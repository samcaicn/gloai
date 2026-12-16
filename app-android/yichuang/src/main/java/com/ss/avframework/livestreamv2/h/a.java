package com.ss.avframework.livestreamv2.h;

import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.livestreamv2.l;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.TEBundle;
import java.lang.ref.WeakReference;

/* compiled from: DirectVideoMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends VideoMixer {

    /* renamed from: e, reason: collision with root package name */
    private int f791e;

    /* renamed from: f, reason: collision with root package name */
    private int f792f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f793g;
    private C0036a i;
    private WeakReference<l> j;

    /* compiled from: DirectVideoMixer.java */
    /* renamed from: com.ss.avframework.livestreamv2.h.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class C0036a extends VideoSink {
        C0036a() {
        }

        @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
        public synchronized void a() {
            super.a();
        }
    }

    public void b(boolean z) {
        this.f793g = z;
        a(!z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, int i2) {
        TEBundle tEBundle = new TEBundle();
        b(tEBundle);
        tEBundle.a("vmixer_width", i);
        tEBundle.a("vmixer_height", i2);
        a(tEBundle);
        tEBundle.a();
        this.f791e = i;
        this.f792f = i2;
    }

    public a() {
        C0036a c0036a = new C0036a();
        this.i = c0036a;
        a(c0036a);
        TEBundle tEBundle = new TEBundle();
        b(tEBundle);
        this.f791e = tEBundle.a("vmixer_width");
        this.f792f = tEBundle.a("vmixer_height");
        tEBundle.a("vmixer_enable_gl_finish", GLThreadManager.e());
        a(tEBundle);
        tEBundle.a();
        b(false);
    }

    public boolean c() {
        return this.f793g;
    }

    public void a(l lVar) {
        this.j = new WeakReference<>(lVar);
    }

    @Override // com.ss.avframework.mixer.VideoMixer, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        this.j = new WeakReference<>(null);
        b(this.i);
        this.i.a();
        this.i = null;
        super.a();
    }
}
