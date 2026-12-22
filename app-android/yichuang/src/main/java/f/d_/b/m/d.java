package f.d_.b.m;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.nativecrash.NativeImpl;
import f.d_.b.c.g;
import f.d_.b.c.k;
import f.d_.b.n;
import f.d_.b.u.q;
import f.d_.b.u.u;
import f.d_.b.w.a.c;
import f.d_.b.w.a.f;
import f.d_.b.w.i;
import f.d_.b.w.m;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d implements c {
    public Context a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements c.a {
        public final /* synthetic */ Throwable a;
        public final /* synthetic */ boolean b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f925c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f926d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f927e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Thread f928f;
        public final /* synthetic */ String g;
        public final /* synthetic */ File h;

        public a(Throwable th, boolean z, long j, String str, boolean z2, Thread thread, String str2, File file) {
            this.a = th;
            this.b = z;
            this.f925c = j;
            this.f926d = str;
            this.f927e = z2;
            this.f928f = thread;
            this.g = str2;
            this.h = file;
        }

        @Override // f.d_.b.w.a.c.a
        public f.d_.b.k.a a(int i, f.d_.b.k.a aVar) {
            String valueOf;
            String str;
            SystemClock.uptimeMillis();
            if (i != 0) {
                String str2 = BuildConfig.FLAVOR;
                if (i == 1) {
                    Thread thread = this.f928f;
                    if (thread != null) {
                        str2 = thread.getName();
                    }
                    aVar.l("crash_thread_name", str2);
                    aVar.l("tid", Integer.valueOf(Process.myTid()));
                    aVar.g("crash_after_crash", Npth.hasCrashWhenJavaCrash() ? "true" : "false");
                    aVar.g("crash_after_native", NativeImpl.s() ? "true" : "false");
                    f.d_.b.m.a.c().j(this.f928f, this.a, false, aVar);
                } else if (i == 2) {
                    if (this.b) {
                        f.d_.b.u.a.c(d.this.a, aVar.I());
                    }
                    JSONArray e2 = g.e();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    JSONObject b = g.b(uptimeMillis);
                    JSONArray d2 = k.d(100, uptimeMillis);
                    aVar.l("history_message", e2);
                    aVar.l("current_message", b);
                    aVar.l("pending_messages", d2);
                    aVar.g("disable_looper_monitor", String.valueOf(f.d_.b.w.b.n()));
                    valueOf = String.valueOf(f.d_.b.e.b.a());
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
                        i.a(f.d_.b.u.n.I(n.x()), CrashType.JAVA, BuildConfig.FLAVOR);
                    }
                } else if (!this.b) {
                    f.d_.b.u.a.c(d.this.a, aVar.I());
                }
            } else {
                aVar.l("data", u.b(this.a));
                aVar.l("isOOM", Boolean.valueOf(this.b));
                aVar.l("isJava", 1);
                aVar.l("crash_time", Long.valueOf(this.f925c));
                aVar.l("launch_mode", Integer.valueOf(f.d_.b.w.a.b.n()));
                aVar.l("launch_time", Long.valueOf(f.d_.b.w.a.b.s()));
                String str3 = this.f926d;
                if (str3 != null) {
                    aVar.l("crash_md5", str3);
                    aVar.g("crash_md5", this.f926d);
                    boolean z = this.f927e;
                    if (z) {
                        valueOf = String.valueOf(z);
                        str = "has_ignore";
                        aVar.g(str, valueOf);
                    }
                }
            }
            return aVar;
        }

        @Override // f.d_.b.w.a.c.a
        public void a(Throwable th) {
        }

        @Override // f.d_.b.w.a.c.a
        public f.d_.b.k.a b(int i, f.d_.b.k.a aVar, boolean z) {
            if (q.e(q.f(i))) {
                return aVar;
            }
            try {
                f.d_.b.u.i.n(new File(this.h, this.h.getName() + "." + i), aVar.I(), false);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            return aVar;
        }
    }

    public d(Context context) {
        this.a = context;
    }

    public static int b() {
        return 6;
    }

    @Override // f.d_.b.m.c
    public void a(long j, Thread thread, Throwable th, String str, File file, String str2, boolean z) {
        File file2 = new File(f.d_.b.u.n.b(this.a), str);
        f.d_.b.m.a.c().h(file2.getName());
        file2.mkdirs();
        f.d_.b.u.i.G(file2);
        f.d_.b.k.a b = f.e().b(CrashType.JAVA, null, new a(th, u.w(th), j, str2, z, thread, str, file2), true);
        long currentTimeMillis = System.currentTimeMillis() - j;
        try {
            b.g("crash_type", "normal");
            b.s("crash_cost", String.valueOf(currentTimeMillis));
            b.g("crash_cost", String.valueOf(currentTimeMillis / 1000));
        } catch (Throwable th2) {
            f.d_.b.d.a().c("NPTH_CATCH", th2);
        }
        if (q.e(4)) {
            return;
        }
        q.e(2048);
    }

    @Override // f.d_.b.m.c
    public boolean a(Throwable th) {
        return true;
    }
}
