package glide.d_.b.q;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import cn.sharesdk.framework.InnerShareParams;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.nativecrash.NativeImpl;
import glide.d_.b.c.g;
import glide.d_.b.c.k;
import glide.d_.b.d;
import glide.d_.b.n;
import glide.d_.b.u.q;
import glide.d_.b.u.u;
import glide.d_.b.w.a.f;
import glide.d_.b.w.i;
import glide.d_.b.w.m;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements c {
    public Context a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements c.a {
        public final /* synthetic */ Throwable a;
        public final /* synthetic */ boolean b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f933c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f934d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f935e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Thread f936f;
        public final /* synthetic */ String g;
        public final /* synthetic */ File h;

        public a(Throwable th, boolean z, long j, String str, boolean z2, Thread thread, String str2, File file) {
            this.a = th;
            this.b = z;
            this.f933c = j;
            this.f934d = str;
            this.f935e = z2;
            this.f936f = thread;
            this.g = str2;
            this.h = file;
        }

        @Override // glide.d_.b.w.a.c.a
        public glide.d_.b.k.a a(int i, glide.d_.b.k.a aVar) {
            String valueOf;
            String str;
            SystemClock.uptimeMillis();
            if (i != 0) {
                String str2 = BuildConfig.FLAVOR;
                if (i == 1) {
                    aVar.l("timestamp", Long.valueOf(this.f933c));
                    aVar.l("main_process", Boolean.valueOf(glide.d_.b.u.a.i(b.this.a)));
                    aVar.l("crash_type", CrashType.JAVA);
                    Thread thread = this.f936f;
                    if (thread != null) {
                        str2 = thread.getName();
                    }
                    aVar.l("crash_thread_name", str2);
                    aVar.l("tid", Integer.valueOf(Process.myTid()));
                    aVar.g("crash_after_crash", Npth.hasCrashWhenJavaCrash() ? "true" : "false");
                    aVar.g("crash_after_native", NativeImpl.s() ? "true" : "false");
                    glide.d_.b.m.a.c().j(this.f936f, this.a, true, aVar);
                } else if (i == 2) {
                    if (this.b) {
                        glide.d_.b.u.a.c(b.this.a, aVar.I());
                    }
                    aVar.l("launch_did", glide.d_.b.q.a.a(b.this.a));
                    JSONArray e2 = g.e();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    JSONObject b = g.b(uptimeMillis);
                    JSONArray d2 = k.d(100, uptimeMillis);
                    aVar.l("history_message", e2);
                    aVar.l("current_message", b);
                    aVar.l("pending_messages", d2);
                    aVar.g("disable_looper_monitor", String.valueOf(glide.d_.b.w.b.n()));
                    valueOf = String.valueOf(glide.d_.b.e.b.a());
                    str = "npth_force_apm_crash";
                    aVar.g(str, valueOf);
                } else if (i == 3) {
                    JSONObject r = u.r(Thread.currentThread().getName());
                    if (r != null) {
                        aVar.l("all_thread_stacks", r);
                    }
                    aVar.l("logcat", m.c(n.w()));
                } else if (i != 4) {
                    if (i == 5) {
                        aVar.l("crash_uuid", this.g);
                        i.a(glide.d_.b.u.n.I(n.x()), CrashType.LAUNCH, BuildConfig.FLAVOR);
                    }
                } else if (!this.b) {
                    glide.d_.b.u.a.c(b.this.a, aVar.I());
                }
            } else {
                aVar.l(InnerShareParams.STACK, u.b(this.a));
                aVar.l("event_type", "start_crash");
                aVar.l("isOOM", Boolean.valueOf(this.b));
                aVar.l("crash_time", Long.valueOf(this.f933c));
                aVar.l("launch_mode", Integer.valueOf(glide.d_.b.w.a.b.n()));
                aVar.l("launch_time", Long.valueOf(glide.d_.b.w.a.b.s()));
                String str3 = this.f934d;
                if (str3 != null) {
                    aVar.l("crash_md5", str3);
                    aVar.g("crash_md5", this.f934d);
                    boolean z = this.f935e;
                    if (z) {
                        valueOf = String.valueOf(z);
                        str = "has_ignore";
                        aVar.g(str, valueOf);
                    }
                }
            }
            return aVar;
        }

        @Override // glide.d_.b.w.a.c.a
        public void a(Throwable th) {
        }

        @Override // glide.d_.b.w.a.c.a
        public glide.d_.b.k.a b(int i, glide.d_.b.k.a aVar, boolean z) {
            if (q.e(q.f(i))) {
                return aVar;
            }
            try {
                glide.d_.b.u.i.n(new File(this.h, this.h.getName() + "." + i), aVar.I(), false);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            return aVar;
        }
    }

    public b(@NonNull Context context) {
        this.a = context;
    }

    @Override // glide.d_.b.m.c
    public void a(long j, Thread thread, Throwable th, String str, File file, String str2, boolean z) {
        c(j, thread, th, str, file, str2, z);
    }

    @Override // glide.d_.b.m.c
    public boolean a(Throwable th) {
        return true;
    }

    public final synchronized void c(long j, Thread thread, Throwable th, String str, File file, String str2, boolean z) {
        File file2 = new File(glide.d_.b.u.n.b(this.a), str);
        glide.d_.b.m.a.c().h(file2.getName());
        file2.mkdirs();
        glide.d_.b.u.i.G(file2);
        glide.d_.b.k.a b = glide.e().b(CrashType.LAUNCH, null, new a(th, u.w(th), j, str2, z, thread, str, file2), true);
        long currentTimeMillis = System.currentTimeMillis() - j;
        try {
            b.g("crash_type", "normal");
            b.s("crash_cost", String.valueOf(currentTimeMillis));
            b.g("crash_cost", String.valueOf(currentTimeMillis / 1000));
        } catch (Throwable th2) {
            d.a().c("NPTH_CATCH", th2);
        }
        if (q.e(4)) {
            return;
        }
        if (!Npth.isStopUpload()) {
            if (!q.e(2048)) {
            }
        }
    }
}
