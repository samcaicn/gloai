package com.bytedance.bdinstall;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstallWaitingLock.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class al {
    private final Object a = new Object();
    private volatile boolean b = false;
    private final AtomicBoolean c = new AtomicBoolean(false);
    private final ThreadLocal<Boolean> d = new ThreadLocal<>();
    private volatile boolean e = false;
    private volatile boolean f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        if (z) {
            this.d.set(Boolean.valueOf(z));
        } else {
            this.d.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        this.f = z;
        if (z) {
            this.d.set(Boolean.valueOf(z));
            return;
        }
        this.d.remove();
        this.e = true;
        q.a("tryWaitingForInstallFinishWithOldWay finish because request finished");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, Integer num) throws InterruptedException {
        if (this.d.get() != null) {
            return;
        }
        synchronized (this.a) {
            b(num);
            if (Looper.myLooper() == t.a(String.valueOf(num))) {
                q.a(new RuntimeException("did generate at this thread,you shouldn't block this thread"));
            }
            if (!this.b) {
                this.a.wait(j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Integer num) {
        if (num == null || this.d.get() != null) {
            return;
        }
        q.a("tryWaitingForInstallFinishWithOldWay");
        synchronized (this.a) {
            b(num);
            if (this.e) {
                return;
            }
            if (Looper.myLooper() == t.a(String.valueOf(num))) {
                q.a(new RuntimeException("did generate at this thread,you shouldn't block this thread"));
            }
            long j = this.f ? 4000L : 1500L;
            if (!this.b) {
                try {
                    this.a.wait(j);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            this.e = true;
            q.a("tryWaitingForInstallFinishWithOldWay finish");
        }
    }

    private void b(Integer num) {
        if (num != null && this.c.compareAndSet(false, true)) {
            q.a("start register install event");
            j jVar = (j) ZeusTransformUtils.preCheckCast(BDInstall.getInstance(String.valueOf(num)), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            jVar.a(false, new ac() { // from class: com.bytedance.bdinstall.al.1
                @Override // com.bytedance.bdinstall.ac
                public void installFinished(ah ahVar) {
                    al.this.a();
                }
            });
            ah h = jVar.h();
            if (h == null || TextUtils.isEmpty(h.d()) || TextUtils.isEmpty(h.a())) {
                return;
            }
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        synchronized (this.a) {
            this.b = true;
            this.a.notifyAll();
        }
    }
}
