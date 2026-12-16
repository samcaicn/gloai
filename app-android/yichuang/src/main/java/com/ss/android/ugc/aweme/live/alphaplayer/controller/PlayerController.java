package com.ss.android.ugc.aweme.live.alphaplayer.controller;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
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
import com.ss.android.ugc.aweme.live.alphaplayer.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PlayerController implements Handler.Callback, LifecycleObserver, a {
    private long a;
    private boolean b;
    private boolean c;

    /* renamed from: d, reason: collision with root package name */
    private List<com.ss.android.ugc.aweme.live.alphaplayer.c.b> f263d;

    /* renamed from: e, reason: collision with root package name */
    private d f264e;

    /* renamed from: f, reason: collision with root package name */
    private Context f265f;

    /* renamed from: g, reason: collision with root package name */
    private com.ss.android.ugc.aweme.live.alphaplayer.a.b f266g;
    private com.ss.android.ugc.aweme.live.alphaplayer.a.a h;
    private c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> i;
    private Handler j;
    private Handler k;
    private HandlerThread l;
    private e m;
    private int n;
    private int o;
    private int p;
    private int q;
    private volatile boolean r;
    private boolean s;
    private final com.ss.android.ugc.aweme.live.alphaplayer.f.c t;
    private LifecycleOwner u;
    private com.ss.android.ugc.aweme.live.alphaplayer.a.c v;
    private boolean w;
    private c.e<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> x;
    private c.InterfaceC0012c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> y;

    public static PlayerController a(com.ss.android.ugc.aweme.live.alphaplayer.c cVar, c cVar2) {
        return new PlayerController((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), cVar.a(), (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, "com.byted.broadcast.lite"), cVar.b(), cVar.c());
    }

    private PlayerController(Context context, LifecycleOwner lifecycleOwner, c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar, int i, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        this.b = false;
        this.c = false;
        this.f263d = new ArrayList();
        this.f264e = d.NOT_PREPARED;
        this.k = new Handler(Looper.getMainLooper());
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = false;
        this.s = true;
        this.t = new com.ss.android.ugc.aweme.live.alphaplayer.f.c();
        this.u = null;
        this.x = new c.e<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>>() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController.5
            @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c.e
            public /* synthetic */ void a(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                a2((com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>) ZeusTransformUtils.preCheckCast(aVar, com.ss.android.ugc.aweme.live.alphaplayer.d.a.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                PlayerController.this.a(PlayerController.b(2, null));
            }
        };
        this.y = new c.InterfaceC0012c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>>() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController.6
            @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c.InterfaceC0012c
            public /* synthetic */ void a(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar, int i2, int i3, String str2) {
                a2((com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>) ZeusTransformUtils.preCheckCast(aVar, com.ss.android.ugc.aweme.live.alphaplayer.d.a.class, "com.byted.broadcast.lite"), i2, i3, str2);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar, int i2, int i3, String str2) {
                PlayerController.this.a(false, i2, i3, "mediaPlayer error, info:" + str2);
                PlayerController.this.l();
            }
        };
        a(context2, lifecycleOwner2, str);
        b(i);
        a(cVar2);
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void a(com.ss.android.ugc.aweme.live.alphaplayer.a.b bVar) {
        this.f266g = (com.ss.android.ugc.aweme.live.alphaplayer.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.android.ugc.aweme.live.alphaplayer.a.b.class, "com.byted.broadcast.lite");
    }

    public void a(int i) {
        this.m.setVisibility(i);
        if (i == 0) {
            this.m.bringToFront();
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public View f() {
        e eVar = this.m;
        if (eVar != null) {
            return eVar.getView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public String g() {
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.i;
        return cVar != null ? cVar.i() : "unknown";
    }

    private void a(Context context, LifecycleOwner lifecycleOwner, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        this.f265f = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.u = lifecycleOwner2;
        if (lifecycleOwner2 != null) {
            lifecycleOwner2.getLifecycle().addObserver(this);
        }
        HandlerThread handlerThread = new HandlerThread(str, 10);
        this.l = handlerThread;
        handlerThread.start();
        this.j = new Handler(this.l.getLooper(), this);
    }

    private void b(int i) {
        if (i == 1) {
            this.m = new com.ss.android.ugc.aweme.live.alphaplayer.b(this.f265f, null);
        } else {
            this.m = new com.ss.android.ugc.aweme.live.alphaplayer.a(this.f265f, null);
        }
        this.m.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.m.setPlayerController(this);
        e eVar = this.m;
        eVar.setVideoRenderer(new com.ss.android.ugc.aweme.live.alphaplayer.e.b(eVar));
    }

    private void a(c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar) {
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        if (cVar2 == null) {
            this.i = c.a.a();
        } else {
            this.i = cVar2;
        }
        this.t.a(this.i);
        a(b(10, null));
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void a(ViewGroup viewGroup) {
        e eVar = this.m;
        if (eVar == null || !eVar.a(viewGroup)) {
            return;
        }
        this.r = true;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void b(ViewGroup viewGroup) {
        e eVar = this.m;
        if (eVar == null || !eVar.b(viewGroup)) {
            return;
        }
        this.r = false;
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public a a(com.ss.android.ugc.aweme.live.alphaplayer.a.a aVar) {
        this.h = (com.ss.android.ugc.aweme.live.alphaplayer.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.aweme.live.alphaplayer.a.a.class, "com.byted.broadcast.lite");
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        j();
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
        a(b(6, null));
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void a(Surface surface) {
        a(b(7, surface));
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void a(com.ss.android.ugc.aweme.live.alphaplayer.c.a aVar) {
        this.a = aVar.e();
        if (aVar.c()) {
            a(0);
            a(b(1, aVar));
            return;
        }
        l();
        a(false, "dataSource is invalid. ErrorInfo: " + aVar.d());
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public boolean a() {
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.i;
        return cVar != null && cVar.j();
    }

    public int i() {
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.i;
        if (cVar == null) {
            return -1;
        }
        try {
            return cVar.h().c();
        } catch (Exception unused) {
            return -1;
        }
    }

    public void j() {
        a(b(3, null));
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void b() {
        a(b(4, null));
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void c() {
        a(b(5, null));
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void d() {
        a(b(6, null));
        LifecycleOwner lifecycleOwner = this.u;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(this);
            this.u = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public void e() {
        a(b(9, null));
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                if (ZeusTransformUtils.instanceOf(message.obj, com.ss.android.ugc.aweme.live.alphaplayer.c.a.class)) {
                    Handler handler = this.j;
                    if (handler != null) {
                        handler.removeMessages(8);
                    }
                    b((com.ss.android.ugc.aweme.live.alphaplayer.c.a) ZeusTransformUtils.preCheckCast(message.obj, com.ss.android.ugc.aweme.live.alphaplayer.c.a.class, "com.byted.broadcast.lite"));
                }
                return true;
            case 2:
                try {
                    n();
                    this.f264e = d.PREPARED;
                    com.ss.android.ugc.aweme.live.alphaplayer.a.c cVar = this.v;
                    if (cVar == null || !cVar.a()) {
                        k();
                    }
                    com.ss.android.ugc.aweme.live.alphaplayer.a.c cVar2 = this.v;
                    if (cVar2 != null) {
                        cVar2.b();
                    }
                } catch (Exception e2) {
                    l();
                    a(false, "start video failure:" + Log.getStackTraceString(e2));
                }
                return true;
            case 3:
                if (this.i != null && this.f264e == d.STARTED) {
                    this.i.d();
                    this.t.b();
                    this.f264e = d.PAUSED;
                }
                return true;
            case 4:
                if (this.b) {
                    k();
                } else if (this.c) {
                    this.c = false;
                    o();
                }
                return true;
            case 5:
                if (this.i != null && (this.f264e == d.STARTED || this.f264e == d.PAUSED)) {
                    this.i.d();
                    this.t.b();
                    this.f264e = d.PAUSED;
                }
                return true;
            case 6:
                this.m.onPause();
                this.t.b();
                this.t.c();
                if (this.i == null) {
                    this.f264e = d.NOT_PREPARED;
                    return true;
                }
                if (this.f264e == d.STARTED) {
                    this.i.d();
                    this.f264e = d.PAUSED;
                }
                if (this.f264e == d.PAUSED) {
                    this.i.e();
                    this.f264e = d.STOPPED;
                }
                this.i.g();
                this.m.d();
                this.f264e = d.RELEASE;
                HandlerThread handlerThread = this.l;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.l.interrupt();
                }
                return true;
            case 7:
                try {
                    this.i.a((Surface) ZeusTransformUtils.preCheckCast(message.obj, Surface.class, "com.byted.broadcast.lite"));
                } catch (Exception unused) {
                    l();
                    a(false, "surface has been released");
                }
                return true;
            case 8:
            default:
                return true;
            case 9:
                c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar3 = this.i;
                if (cVar3 != null) {
                    cVar3.f();
                    this.t.b();
                    this.f264e = d.NOT_PREPARED;
                    this.b = false;
                }
                return true;
            case 10:
                m();
                return true;
            case 11:
                if (ZeusTransformUtils.instanceOf(message.obj, com.ss.android.ugc.aweme.live.alphaplayer.c.b.class)) {
                    com.ss.android.ugc.aweme.live.alphaplayer.c.b bVar = (com.ss.android.ugc.aweme.live.alphaplayer.c.b) ZeusTransformUtils.preCheckCast(message.obj, com.ss.android.ugc.aweme.live.alphaplayer.c.b.class, "com.byted.broadcast.lite");
                    if (bVar.getType() == 0) {
                        try {
                            bVar.a(com.ss.android.ugc.aweme.live.alphaplayer.f.a.a(bVar));
                        } catch (OutOfMemoryError unused2) {
                            Log.d("AlphaPlayer", "create text oom");
                        }
                    }
                    if (bVar.f() != null) {
                        bVar.b(bVar.f().getWidth());
                        bVar.c(bVar.f().getHeight());
                        this.f263d.add(bVar);
                    }
                }
                return true;
            case 12:
                c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar4 = this.i;
                if (cVar4 != null) {
                    cVar4.e();
                    this.f264e = d.STOPPED;
                    this.b = false;
                    e eVar = this.m;
                    if (eVar != null) {
                        eVar.b();
                    }
                }
                return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        a(message, 0L);
    }

    private void a(Message message, long j) {
        HandlerThread handlerThread = this.l;
        if (handlerThread == null || !handlerThread.isAlive() || this.l.isInterrupted()) {
            return;
        }
        if (this.j == null) {
            this.j = new Handler(this.l.getLooper(), this);
        }
        this.j.sendMessageDelayed(message, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Message b(int i, Object obj) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = obj;
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        this.b = false;
        this.a = 0L;
        this.k.post(new Runnable() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController.1
            @Override // java.lang.Runnable
            public void run() {
                if (PlayerController.this.h != null) {
                    PlayerController.this.h.b();
                }
            }
        });
        this.t.b();
    }

    private void m() {
        try {
            this.i.a();
        } catch (Exception e2) {
            a(e2);
            com.ss.android.ugc.aweme.live.alphaplayer.d.b bVar = new com.ss.android.ugc.aweme.live.alphaplayer.d.b();
            bVar.a();
            this.i = bVar;
        }
        this.i.b(true);
        this.i.a(this.w);
        this.i.a(new c.d<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>>() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController.2
            @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c.d
            public /* synthetic */ void a(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                a2((com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>) ZeusTransformUtils.preCheckCast(aVar, com.ss.android.ugc.aweme.live.alphaplayer.d.a.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                PlayerController.this.m.a();
            }
        });
        this.i.a(new c.b<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>>() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController.3
            @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.c.b
            public /* synthetic */ void a(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                a2((com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>) ZeusTransformUtils.preCheckCast(aVar, com.ss.android.ugc.aweme.live.alphaplayer.d.a.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a> aVar) {
                if (PlayerController.this.r && PlayerController.this.w) {
                    return;
                }
                if (PlayerController.this.s) {
                    PlayerController.this.m.b();
                    PlayerController.this.f263d.clear();
                }
                PlayerController.this.f264e = d.PAUSED;
                PlayerController.this.a(true, (String) null);
                PlayerController.this.l();
            }
        });
    }

    private void c(com.ss.android.ugc.aweme.live.alphaplayer.c.a aVar) throws Exception {
        if (!this.r) {
            a(false, "alphaVideoView is not attach");
            l();
            return;
        }
        this.i.f();
        this.f264e = d.NOT_PREPARED;
        int i = ZeusTransformUtils.getResources(this.f265f, "com.byted.broadcast.lite").getConfiguration().orientation;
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
        this.m.setConfigParams(a);
        this.m.a(this.f263d);
        this.i.a(a.a());
        boolean a2 = aVar.a();
        this.w = a2;
        this.i.a(a2);
        this.q = a.d();
        this.n = a.i();
        this.o = a.j();
        this.p = a.c();
        this.s = aVar.b();
        if (this.m.c()) {
            o();
        } else {
            this.c = true;
        }
    }

    private void n() throws Exception {
        if (this.p <= 0) {
            com.ss.android.ugc.aweme.live.alphaplayer.c.d h = this.i.h();
            this.n = h.a() / 2;
            this.o = h.b();
        }
        this.m.a(this.n, this.o);
        final a.d scaleType = this.m.getScaleType();
        this.k.post(new Runnable() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController.4
            @Override // java.lang.Runnable
            public void run() {
                if (PlayerController.this.h != null) {
                    PlayerController.this.h.a(PlayerController.this.n, PlayerController.this.o, scaleType);
                }
            }
        });
    }

    private void o() {
        if (this.i == null) {
            return;
        }
        if (this.f264e == d.NOT_PREPARED || this.f264e == d.STOPPED) {
            this.i.a(this.x);
            this.i.a(this.y);
            this.i.b();
        }
    }

    @Override // com.ss.android.ugc.aweme.live.alphaplayer.controller.a
    public int h() {
        if (this.i == null || this.q == 0) {
            return -1;
        }
        float i = i();
        if (i <= 0.0f) {
            return -1;
        }
        if (this.i.k() / i > 1.0f) {
            return -1;
        }
        return (int) Math.ceil(r2 * this.q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass8 {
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

    public void k() {
        if (this.i != null) {
            int i = AnonymousClass8.a[this.f264e.ordinal()];
            if (i == 1) {
                this.i.c();
                this.b = true;
                this.f264e = d.STARTED;
                this.k.post(new Runnable() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.controller.PlayerController.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PlayerController.this.h != null) {
                            PlayerController.this.h.a();
                        }
                    }
                });
                this.t.a();
                return;
            }
            if (i == 2) {
                this.i.c();
                this.f264e = d.STARTED;
                this.t.a();
            } else if (i == 3 || i == 4) {
                try {
                    o();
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
        com.ss.android.ugc.aweme.live.alphaplayer.a.b bVar = this.f266g;
        if (bVar == null) {
            return;
        }
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.i;
        bVar.a(z, cVar != null ? cVar.i() : "unknown", i, i2, str + ", messageId: " + this.a);
    }

    private void a(Exception exc) {
        com.ss.android.ugc.aweme.live.alphaplayer.a.b bVar = this.f266g;
        if (bVar == null) {
            return;
        }
        c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar = this.i;
        bVar.a(cVar != null ? cVar.i() : "unknown", exc);
    }
}
