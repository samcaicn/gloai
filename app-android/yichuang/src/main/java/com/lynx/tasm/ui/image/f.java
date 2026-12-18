package com.lynx.tasm.ui.image;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: ImageRequestJobScheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f extends HandlerThread {
    private static volatile f a;
    private List<Runnable> b;
    private List<Runnable> c;

    /* renamed from: d, reason: collision with root package name */
    private Handler f109d;

    /* renamed from: e, reason: collision with root package name */
    private Handler f110e;

    public static f a() {
        if (a == null) {
            synchronized (glide.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    private f() {
        super("Lynx_image");
        start();
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lynx.tasm.ui.image.f.1
            @Override // java.lang.Runnable
            public void run() {
                glide.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f110e = new Handler(getLooper());
        this.f109d = new Handler(Looper.myLooper());
        List<Runnable> list = this.b;
        if (list != null && !list.isEmpty()) {
            Iterator<Runnable> it = this.b.iterator();
            while (it.hasNext()) {
                this.f109d.post((Runnable) ZeusTransformUtils.preCheckCast(it.next(), Runnable.class, "com.byted.broadcast.lite"));
            }
            this.b.clear();
        }
        List<Runnable> list2 = this.c;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator<Runnable> it2 = this.c.iterator();
        while (it2.hasNext()) {
            this.f110e.post((Runnable) ZeusTransformUtils.preCheckCast(it2.next(), Runnable.class, "com.byted.broadcast.lite"));
        }
        this.c.clear();
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        com.lynx.tasm.base.b.a(Looper.getMainLooper() == Looper.myLooper());
        Handler handler = this.f109d;
        if (handler == null) {
            if (this.b == null) {
                this.b = new LinkedList();
            }
            this.b.add(runnable2);
            return;
        }
        handler.post(runnable2);
    }

    public void b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        com.lynx.tasm.base.b.a(Looper.getMainLooper() == Looper.myLooper());
        Handler handler = this.f110e;
        if (handler == null) {
            if (this.c == null) {
                this.c = new LinkedList();
            }
            this.c.add(runnable2);
            return;
        }
        handler.post(runnable2);
    }
}
