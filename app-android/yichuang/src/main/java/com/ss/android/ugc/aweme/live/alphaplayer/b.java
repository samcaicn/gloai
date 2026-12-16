package com.ss.android.ugc.aweme.live.alphaplayer;

import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.live.alphaplayer.c.a;
import com.ss.android.ugc.aweme.live.alphaplayer.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: AlphaVideoTextureView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends d implements e {
    private volatile boolean a;
    private float b;
    private float c;

    /* renamed from: d, reason: collision with root package name */
    private a.d f235d;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.android.ugc.aweme.live.alphaplayer.e.a f236e;

    /* renamed from: f, reason: collision with root package name */
    private com.ss.android.ugc.aweme.live.alphaplayer.controller.a f237f;

    /* renamed from: g, reason: collision with root package name */
    private Surface f238g;
    private a.InterfaceC0014a h;

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public View getView() {
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            com.ss.android.ugc.aweme.live.alphaplayer.b$5 r3 = new com.ss.android.ugc.aweme.live.alphaplayer.b$5
            r3.<init>()
            r2.h = r3
            boolean r3 = r2.isInEditMode()
            if (r3 != 0) goto L25
            r2.a(r4)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.alphaplayer.b.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public void setPlayerController(com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar) {
        this.f237f = (com.ss.android.ugc.aweme.live.alphaplayer.controller.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.aweme.live.alphaplayer.controller.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public void setConfigParams(final a.b bVar) {
        this.f235d = bVar.b();
        if (this.f236e == null) {
            return;
        }
        a(new Runnable() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.f236e.a(bVar);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public a.d getScaleType() {
        return this.f235d;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public void a(float f2, float f3) {
        if (f2 > 0.0f && f3 > 0.0f) {
            this.b = f2;
            this.c = f3;
        }
        if (this.f236e == null) {
            return;
        }
        final float measuredWidth = getMeasuredWidth();
        final float measuredHeight = getMeasuredHeight();
        a(new Runnable() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.b.2
            @Override // java.lang.Runnable
            public void run() {
                b.this.f236e.a(measuredWidth, measuredHeight, b.this.b, b.this.c);
            }
        });
    }

    private void a(AttributeSet attributeSet) {
        setEGLContextClientVersion(2);
        a(8, 8, 8, 8, 16, 0);
        f();
        setPreserveEGLContextOnPause(true);
        setOpaque(false);
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public void setVideoRenderer(com.ss.android.ugc.aweme.live.alphaplayer.e.a aVar) {
        com.ss.android.ugc.aweme.live.alphaplayer.e.a aVar2 = (com.ss.android.ugc.aweme.live.alphaplayer.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.aweme.live.alphaplayer.e.a.class, "com.byted.broadcast.lite");
        this.f236e = aVar2;
        setRenderer(aVar2);
        f();
        setRenderMode(0);
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public void a(List<com.ss.android.ugc.aweme.live.alphaplayer.c.b> list) {
        a(new Runnable(this, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")) { // from class: com.ss.android.ugc.aweme.live.alphaplayer.b.3
            final /* synthetic */ List a;
            final /* synthetic */ b b;

            {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(r4, List.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = list2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.b.f236e != null) {
                    this.b.f236e.a(this.a);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.d, android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(new Runnable() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.b.4
            @Override // java.lang.Runnable
            public void run() {
                Thread currentThread = Thread.currentThread();
                currentThread.setName("alpha-play-" + currentThread.getName());
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public void a() {
        this.f236e.a();
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public void b() {
        this.f236e.b();
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public boolean c() {
        return this.a;
    }

    private void f() {
        com.ss.android.ugc.aweme.live.alphaplayer.e.a aVar = this.f236e;
        if (aVar != null) {
            aVar.a(this.h);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a(this.b, this.c);
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public void d() {
        a.InterfaceC0014a interfaceC0014a = this.h;
        if (interfaceC0014a != null) {
            interfaceC0014a.a();
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public boolean a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return false;
        }
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(getParent(), ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup2 == viewGroup) {
            return true;
        }
        b(viewGroup2);
        if (viewGroup.indexOfChild(this) != -1) {
            return false;
        }
        viewGroup.addView(this);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.e
    public boolean b(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return false;
        }
        viewGroup.removeView(this);
        return true;
    }
}
