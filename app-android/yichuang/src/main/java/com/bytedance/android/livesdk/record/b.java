package com.bytedance.android.livesdk.record;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.livesdk.record.a;
import com.ss.avframework.livestreamv2.g_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.lang.reflect.Field;
import java.util.concurrent.TimeUnit;

/* compiled from: LiveRecordController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements a {
    private String a;
    private a b;
    private a.a c;
    private com.bytedance.android.live.pushstream.b d;
    private a.b e;
    private int f;
    private Disposable g;

    public b(Intent intent, Context context, com.bytedance.android.live.pushstream.b bVar) {
        com.bytedance.android.live.pushstream.b bVar2 = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
        this.a = "LiveRecordController";
        this.d = bVar2;
        com.ss.avframework.livestreamv2.g_.a f = bVar2.f();
        this.b = f;
        a(f, intent);
        com.ss.avframework.livestreamv2.g_.a aVar = this.b;
        this.c = aVar == null ? null : aVar.b();
    }

    private void a(Object obj, Intent intent) {
        try {
            Field declaredField = obj.getClass().getDeclaredField("mScreenIntent");
            declaredField.setAccessible(true);
            declaredField.set(obj, intent);
        } catch (Exception unused) {
            Log.d(this.a, "inject screen intent error");
        }
    }

    @Override // com.bytedance.android.livesdk.record.a
    public void a(final String str) {
        if (this.c == null || TextUtils.isEmpty(str) || this.b == null) {
            a(-1, new NullPointerException("Config or Path or RecorderManager must not be allowed to be null!"));
            return;
        }
        boolean z = !str.toLowerCase().endsWith(".mp4");
        if (z) {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        if (z) {
            str = str + "/record_" + this.c.b + "x" + this.c.c + "@" + this.c.e + "fps.mp4";
        }
        c();
        this.g = Observable.just(1).delay(500L, TimeUnit.MILLISECONDS).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.ai.-$$Lambda$b$oUYy4MRUrO7Z7BN5dONCrf2lykE
            public final void accept(Object obj) {
                b.this.a(str, (Integer) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.ai.-$$Lambda$b$JjTKMRM734B5TLbfPwLyWLpv8q4
            public final void accept(Object obj) {
                b.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Integer num) throws Exception {
        this.b.a(str, new a.b() { // from class: com.bytedance.android.livesdk.ai.b.1
            public void a() {
                b.this.d();
            }

            public void a(String str2) {
                b.this.b(str2);
            }

            public void a(int i, Exception exc) {
                b.this.a(i, exc);
            }
        }, this.c, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        a(-100, new Exception(th.getMessage()));
    }

    @Override // com.bytedance.android.livesdk.record.a
    public void a() {
        Disposable disposable = this.g;
        if (disposable != null && !disposable.isDisposed()) {
            this.g.dispose();
        }
        com.ss.avframework.livestreamv2.g_.a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.bytedance.android.livesdk.record.a
    public void a(a.b bVar) {
        this.e = (a.b) ZeusTransformUtils.wrapperContextForParams(bVar, a.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.record.a
    public void a(a.C0039a c0039a) {
        if (this.c == null) {
            this.c = new a.a();
        }
        this.c.a = c0039a.b;
        this.c.b = c0039a.c;
        this.c.c = c0039a.d;
        this.c.d = c0039a.e;
        this.c.e = c0039a.f;
        this.c.f = c0039a.g;
        this.c.g = c0039a.h;
        this.c.h = c0039a.i;
        this.c.i = c0039a.j;
        this.c.j = c0039a.k;
        this.c.l = c0039a.l;
        this.f = c0039a.a;
    }

    @Override // com.bytedance.android.livesdk.record.a
    public a.C0039a b() {
        a.C0039a c0039a = new a.C0039a();
        a.a aVar = this.c;
        if (aVar == null) {
            return c0039a;
        }
        c0039a.b = aVar.a;
        c0039a.c = this.c.b;
        c0039a.d = this.c.c;
        c0039a.e = this.c.d;
        c0039a.f = this.c.e;
        c0039a.g = this.c.f;
        c0039a.h = this.c.g;
        c0039a.i = this.c.h;
        c0039a.j = this.c.i;
        c0039a.k = this.c.j;
        c0039a.l = this.c.l;
        c0039a.a = 1;
        return c0039a;
    }

    private void c() {
        a.b bVar = this.e;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        a.b bVar = this.e;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        a.b bVar = this.e;
        if (bVar != null) {
            bVar.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Exception exc) {
        a.b bVar = this.e;
        if (bVar != null) {
            bVar.a(i, exc);
        }
    }
}
