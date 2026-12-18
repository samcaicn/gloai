package com.ss.optimizer.live.sdk.a;

import android.os.Handler;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: LiveSettingsApi.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private final f c;

    /* renamed from: d, reason: collision with root package name */
    private final com.ss.optimizer.live.sdk.a.a f1051d;
    private long h;
    private int i;
    private final Set<a> a = new HashSet();
    private final Handler b = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    private com.ss.optimizer.live.sdk.a.a_.a f1052e = null;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1053f = false;

    /* renamed from: g, reason: collision with root package name */
    private int f1054g = 0;

    /* compiled from: LiveSettingsApi.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(com.ss.optimizer.live.sdk.a.a_.a aVar);
    }

    static /* synthetic */ int b(e eVar) {
        int i = eVar.f1054g + 1;
        eVar.f1054g = i;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(f fVar, com.ss.optimizer.live.sdk.a.a aVar, long j, int i) {
        this.h = 10000L;
        this.i = 5;
        this.c = fVar;
        this.f1051d = aVar;
        this.h = j;
        this.i = i;
    }

    public void a(a aVar) {
        this.a.add((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public void a() {
        if (this.f1053f) {
            return;
        }
        this.f1053f = true;
        this.c.a(new Runnable() { // from class: com.ss.optimizer.live.sdk.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                final com.ss.optimizer.live.sdk.a.a_.a aVar;
                try {
                    aVar = new com.ss.optimizer.live.sdk.a.a_.a(e.this.f1051d.a("/video/live/qos/v2/ipSettings"));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    aVar = null;
                }
                e.this.b.post(new Runnable() { // from class: com.ss.optimizer.live.sdk.a.e.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        e.this.f1053f = false;
                        if (aVar == null) {
                            if (e.b(e.this) > e.this.i) {
                                return;
                            }
                            e.this.a(e.this.h);
                        } else {
                            e.this.f1054g = 0;
                            e.this.f1052e = aVar;
                            Iterator it = e.this.a.iterator();
                            while (it.hasNext()) {
                                ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a(e.this.f1052e);
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        this.b.removeCallbacksAndMessages(null);
        this.b.postDelayed(new Runnable() { // from class: com.ss.optimizer.live.sdk.a.e.2
            @Override // java.lang.Runnable
            public void run() {
                e.this.a();
            }
        }, j);
    }
}
