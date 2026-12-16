package com.ss.android.ugc.aweme.live.alphaplayer.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.live.alphaplayer.c.a;
import com.ss.android.ugc.aweme.live.alphaplayer.d.c;
import com.ss.android.ugc.aweme.live.alphaplayer.d.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PlayerControllerNormal implements LifecycleObserver, a {
    private long a;
    private boolean b;
    private d c;

    /* renamed from: d, reason: collision with root package name */
    private Context f267d;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.android.ugc.aweme.live.alphaplayer.a.b f268e;

    /* renamed from: f, reason: collision with root package name */
    private com.ss.android.ugc.aweme.live.alphaplayer.a.a f269f;

    /* renamed from: g, reason: collision with root package name */
    private c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> f270g;
    private com.ss.android.ugc.aweme.live.alphaplayer.a h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private c.e<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> m;
    private c.InterfaceC0012c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> n;

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public int h() {
        return 0;
    }

    public static PlayerControllerNormal a(com.ss.android.ugc.aweme.live.alphaplayer.c cVar, c cVar2) {
        return new PlayerControllerNormal((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), cVar.a(), (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, "com.byted.broadcast.lite"));
    }

    private PlayerControllerNormal(Context context, LifecycleOwner lifecycleOwner, c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        this.b = false;
        this.c = d.NOT_PREPARED;
        this.i = false;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = new c.e<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>>() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerControllerNormal.3
            @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c.e
            public /* synthetic */ void a(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                a2((com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>) ZeusTransformUtils.preCheckCast(aVar, com.ss.android.ugc.aweme.live.alphaplayer.d.a.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                try {
                    PlayerControllerNormal.this.m();
                    PlayerControllerNormal.this.c = d.PREPARED;
                    PlayerControllerNormal.this.j();
                } catch (Exception e2) {
                    PlayerControllerNormal.this.l();
                    PlayerControllerNormal.this.a(false, "start video failure:" + Log.getStackTraceString(e2));
                }
            }
        };
        this.n = new c.InterfaceC0012c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>>() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerControllerNormal.4
            @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c.InterfaceC0012c
            public /* synthetic */ void a(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar, int i, int i2, String str) {
                a2((com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>) ZeusTransformUtils.preCheckCast(aVar, com.ss.android.ugc.aweme.live.alphaplayer.d.a.class, "com.byted.broadcast.lite"), i, i2, str);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar, int i, int i2, String str) {
                PlayerControllerNormal.this.a(false, i, i2, "mediaPlayer error, info:" + str);
                PlayerControllerNormal.this.l();
            }
        };
        a(context2, lifecycleOwner2);
        k();
        a(cVar2);
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void a(com.ss.android.ugc.aweme.live.alphaplayer.a.b bVar) {
        this.f268e = (com.ss.android.ugc.aweme.live.alphaplayer.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.android.ugc.aweme.live.alphaplayer.a.b.class, "com.byted.broadcast.lite");
    }

    public void a(int i) {
        this.h.setVisibility(i);
        if (i == 0) {
            this.h.bringToFront();
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public View f() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public String g() {
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.f270g;
        return cVar != null ? cVar.i() : "unknown";
    }

    private void a(Context context, LifecycleOwner lifecycleOwner) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        this.f267d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        lifecycleOwner2.getLifecycle().addObserver(this);
    }

    private void k() {
        this.h = new com.ss.android.ugc.aweme.live.alphaplayer.a(this.f267d, null);
        this.h.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.h.setPlayerController(this);
        com.ss.android.ugc.aweme.live.alphaplayer.a aVar = this.h;
        aVar.setVideoRenderer(new com.ss.android.ugc.aweme.live.alphaplayer.e.b(aVar));
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(this.h.getParent(), ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.h);
        }
        if (viewGroup.indexOfChild(this.h) == -1) {
            viewGroup.addView(this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void b(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeView(this.h);
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public a a(com.ss.android.ugc.aweme.live.alphaplayer.a.a aVar) {
        this.f269f = (com.ss.android.ugc.aweme.live.alphaplayer.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.aweme.live.alphaplayer.a.a.class, "com.byted.broadcast.lite");
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        i();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        b();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        c();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        d();
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void a(Surface surface) {
        this.f270g.a(surface);
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void a(com.ss.android.ugc.aweme.live.alphaplayer.c.a aVar) {
        this.a = aVar.e();
        if (aVar.c()) {
            a(0);
            b(aVar);
            return;
        }
        l();
        a(false, "dataSource is invalid. ErrorInfo: " + aVar.d());
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public boolean a() {
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.f270g;
        return cVar != null && cVar.j();
    }

    public void i() {
        if (this.f270g == null || this.c != d.STARTED) {
            return;
        }
        this.f270g.d();
        this.c = d.PAUSED;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void b() {
        if (this.b) {
            j();
        } else if (this.i) {
            this.i = false;
            n();
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void c() {
        if (this.f270g != null) {
            if (this.c == d.STARTED || this.c == d.PAUSED) {
                this.f270g.d();
                this.c = d.PAUSED;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void d() {
        this.h.onPause();
        if (this.f270g == null) {
            this.c = d.NOT_PREPARED;
            return;
        }
        if (this.c == d.STARTED) {
            this.f270g.d();
            this.c = d.PAUSED;
        }
        if (this.c == d.PAUSED) {
            this.f270g.e();
            this.c = d.STOPPED;
        }
        this.f270g.g();
        this.h.d();
        this.c = d.RELEASE;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void e() {
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.f270g;
        if (cVar != null) {
            cVar.f();
            this.c = d.NOT_PREPARED;
            this.b = false;
        }
    }

    private void b(com.ss.android.ugc.aweme.live.alphaplayer.c.a aVar) {
        try {
            c(aVar);
        } catch (Exception e2) {
            e2.printStackTrace();
            l();
            a(false, "alphaVideoView set dataSource failure:" + Log.getStackTraceString(e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        this.b = false;
        this.a = 0L;
        com.ss.android.ugc.aweme.live.alphaplayer.a.a aVar = this.f269f;
        if (aVar != null) {
            aVar.b();
        }
    }

    private void a(c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar) {
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        if (cVar2 == null) {
            this.f270g = c.a.a();
        } else {
            this.f270g = cVar2;
        }
        try {
            this.f270g.a();
        } catch (Exception e2) {
            a(e2);
            com.ss.android.ugc.aweme.live.alphaplayer.d.b bVar = new com.ss.android.ugc.aweme.live.alphaplayer.d.b();
            bVar.a();
            this.f270g = bVar;
        }
        this.f270g.b(true);
        this.f270g.a(false);
        this.f270g.a(new c.d<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>>() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerControllerNormal.1
            @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c.d
            public /* synthetic */ void a(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                a2((com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>) ZeusTransformUtils.preCheckCast(aVar, com.ss.android.ugc.aweme.live.alphaplayer.d.a.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                PlayerControllerNormal.this.h.a();
            }
        });
        this.f270g.a(new c.b<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>>() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerControllerNormal.2
            @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c.b
            public /* synthetic */ void a(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                a2((com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>) ZeusTransformUtils.preCheckCast(aVar, com.ss.android.ugc.aweme.live.alphaplayer.d.a.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                PlayerControllerNormal.this.h.b();
                PlayerControllerNormal.this.c = d.PAUSED;
                PlayerControllerNormal.this.a(true, (String) null);
                PlayerControllerNormal.this.l();
            }
        });
    }

    private void c(com.ss.android.ugc.aweme.live.alphaplayer.c.a aVar) throws Exception {
        this.f270g.f();
        this.c = d.NOT_PREPARED;
        int i = ZeusTransformUtils.getResources(this.f267d, "com.byted.broadcast.lite").getConfiguration().orientation;
        a.b a = aVar.a(i);
        if (a == null || TextUtils.isEmpty(a.a()) || !new File(a.a()).exists()) {
            if (1 == i) {
                StringBuilder sb = new StringBuilder();
                sb.append("dataPath is empty or File is not exists. path: ");
                sb.append(a == null ? "null" : a.a());
                a(false, sb.toString());
            }
            l();
            return;
        }
        this.h.setConfigParams(a);
        this.f270g.a(a.a());
        this.j = a.i();
        this.k = a.j();
        this.l = a.c();
        if (this.h.c()) {
            n();
        } else {
            this.i = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() throws Exception {
        if (this.l <= 0) {
            com.ss.android.ugc.aweme.live.alphaplayer.c.d h = this.f270g.h();
            this.j = h.a() / 2;
            this.k = h.b();
        }
        this.h.a(this.j, this.k);
        a.d scaleType = this.h.getScaleType();
        com.ss.android.ugc.aweme.live.alphaplayer.a.a aVar = this.f269f;
        if (aVar != null) {
            aVar.a(this.j, this.k, scaleType);
        }
    }

    private void n() {
        if (this.f270g == null) {
            return;
        }
        if (this.c == d.NOT_PREPARED || this.c == d.STOPPED) {
            this.f270g.a(this.m);
            this.f270g.a(this.n);
            this.f270g.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerControllerNormal$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.NOT_PREPARED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[d.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void j() {
        if (this.f270g != null) {
            int i = AnonymousClass5.a[this.c.ordinal()];
            if (i == 1) {
                this.f270g.c();
                this.b = true;
                this.c = d.STARTED;
                com.ss.android.ugc.aweme.live.alphaplayer.a.a aVar = this.f269f;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            }
            if (i == 2) {
                this.f270g.c();
                this.c = d.STARTED;
            } else if (i == 3 || i == 4) {
                try {
                    n();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    a(false, "prepare and start MediaPlayer failure.");
                    l();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str) {
        a(z, 0, 0, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, int i, int i2, String str) {
        com.ss.android.ugc.aweme.live.alphaplayer.a.b bVar = this.f268e;
        if (bVar == null) {
            return;
        }
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.f270g;
        bVar.a(z, cVar != null ? cVar.i() : "unknown", i, i2, str + ", messageId: " + this.a);
    }

    private void a(Exception exc) {
        com.ss.android.ugc.aweme.live.alphaplayer.a.b bVar = this.f268e;
        if (bVar == null) {
            return;
        }
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.f270g;
        bVar.a(cVar != null ? cVar.i() : "unknown", exc);
    }
}
