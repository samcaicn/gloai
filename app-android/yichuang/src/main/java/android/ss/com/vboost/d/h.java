package android.ss.com.vboost.d;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;

/* compiled from: TimeoutTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h implements Callable<Integer> {

    /* renamed from: a, reason: collision with root package name */
    private final d f143a;

    /* renamed from: b, reason: collision with root package name */
    private ScheduledFuture<Integer> f144b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(d dVar) {
        this.f143a = dVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        if (this.f143a.d() != g.USER_CANCEL && this.f143a.d() != g.USE_PROVIDERS) {
            this.f143a.i = true;
            android.ss.com.vboost.c.c.a().c(this.f143a);
        }
        f.a().a(this.f143a, true);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ScheduledFuture<Integer> scheduledFuture) {
        this.f144b = (ScheduledFuture) ZeusTransformUtils.wrapperContextForParams(scheduledFuture, ScheduledFuture.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ScheduledFuture<Integer> a() {
        return this.f144b;
    }
}
