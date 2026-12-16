package com.ss.avframework.livestreamv2.h;

import android.view.View;
import com.ss.avframework.livestreamv2.l;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: MixerRenderView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends l {

    /* renamed from: g, reason: collision with root package name */
    private WeakReference<a> f794g;
    private Object i;
    private boolean j;

    public b(View view, a aVar) {
        super(view, true);
        a aVar2;
        Object obj = new Object();
        this.i = obj;
        this.j = false;
        synchronized (obj) {
            this.f794g = new WeakReference<>(aVar);
            if (!this.j && this.b > 1 && this.a > 1 && (aVar2 = (a) ZeusTransformUtils.preCheckCast(this.f794g.get(), a.class, "com.byted.broadcast.lite")) != null) {
                aVar2.a(this.a, this.b);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.l, com.ss.avframework.opengl.a.InterfaceC0039a
    public void d() {
        super.d();
        AVLog.e("MixerRenderView", "surface Create " + this);
    }

    @Override // com.ss.avframework.livestreamv2.l, com.ss.avframework.opengl.a.InterfaceC0039a
    public void e() {
        super.e();
        AVLog.e("MixerRenderView", "surface Destroy " + this);
    }

    @Override // com.ss.avframework.livestreamv2.l, com.ss.avframework.opengl.a.InterfaceC0039a
    public void a(int i, int i2) {
        synchronized (this.i) {
            super.a(i, i2);
            WeakReference<a> weakReference = this.f794g;
            if (weakReference == null) {
                return;
            }
            this.j = true;
            a aVar = (a) ZeusTransformUtils.preCheckCast(weakReference.get(), a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                aVar.a(i, i2);
            }
            AVLog.e("MixerRenderView", "surface Change(" + i + "," + i2 + ")" + this);
        }
    }

    @Override // com.ss.avframework.livestreamv2.l, com.ss.avframework.opengl.a, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        super.a();
    }
}
