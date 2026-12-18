package com.lynx.tasm.image;

import android.util.Log;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: SequenceQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i {
    private final List<Runnable> a;
    private final Executor b;

    public i(Executor executor) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        this.a = new LinkedList();
        this.b = executor2 == null ? glide.a() : executor2;
    }

    public i() {
        this(glide.a());
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        synchronized (this.a) {
            this.a.add(runnable2);
            if (this.a.size() > 1) {
                return;
            }
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        synchronized (this.a) {
            if (this.a.isEmpty()) {
                return;
            }
            Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(this.a.remove(0), Runnable.class, "com.byted.broadcast.lite");
            try {
                this.b.execute(new Runnable(this, runnable) { // from class: com.lynx.tasm.image.i.1
                    final /* synthetic */ Runnable a;
                    final /* synthetic */ i b;

                    {
                        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
                        this.b = this;
                        this.a = runnable2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            this.a.run();
                        } catch (Throwable th) {
                            LLog.e("Image", Log.getStackTraceString(th));
                        }
                        this.b.a();
                    }
                });
            } catch (Throwable th) {
                LLog.e("LynxImage", Log.getStackTraceString(th));
            }
        }
    }
}
