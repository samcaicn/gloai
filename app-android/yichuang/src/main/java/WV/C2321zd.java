package WV;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.process_launcher.FileDescriptorInfo;
import org.chromium.base.task.PostTask;
import org.chromium.content.browser.ChildProcessLauncherHelperImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2321zd implements InterfaceC1746qd {
    public final /* synthetic */ C0003Ad a;

    public /* synthetic */ C2321zd(C0003Ad c0003Ad) {
        this.a = c0003Ad;
    }

    @Override // WV.InterfaceC1746qd
    public void a(C1809rd c1809rd) {
        Log.e("cr_ChildProcLauncher", "ChildProcessConnection.start failed, trying again");
        this.a.a.post(new RunnableC2257yd(this));
    }

    @Override // WV.InterfaceC1746qd
    public void b(C1809rd c1809rd) {
        int i;
        C0003Ad c0003Ad = this.a;
        C1809rd c1809rd2 = c0003Ad.h;
        int i2 = 0;
        if (c1809rd2 == null) {
            i = 0;
        } else {
            i = c1809rd2.o;
        }
        if (i != 0) {
            C0107Ed c0107Ed = c0003Ad.b;
            C1809rd c1809rd3 = c0003Ad.h;
            c0107Ed.getClass();
            int i3 = c1809rd3.o;
            if (i3 != 0 && ((ChildProcessLauncherHelperImpl) ChildProcessLauncherHelperImpl.o.remove(Integer.valueOf(i3))) != null) {
                ChildProcessLauncherHelperImpl childProcessLauncherHelperImpl = c0107Ed.a;
                childProcessLauncherHelperImpl.getClass();
                C0263Kd c0263Kd = childProcessLauncherHelperImpl.a;
                if (c0263Kd != null) {
                    while (true) {
                        ArrayList arrayList = c0263Kd.c;
                        if (i2 < arrayList.size()) {
                            if (((C0185Hd) arrayList.get(i2)).a == c1809rd3) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    c0263Kd.c.remove(i2);
                }
                if (childProcessLauncherHelperImpl.b) {
                    if (C2065vd.d == null) {
                        C2065vd c2065vd = new C2065vd();
                        C2065vd.d = c2065vd;
                        PostTask.c(7, new RunnableC1873sd(c2065vd));
                    }
                    C2065vd.d.a.remove(c1809rd3);
                }
            }
        }
    }

    public void d() {
        C0003Ad c0003Ad = this.a;
        C1809rd c1809rd = c0003Ad.h;
        int i = c1809rd.o;
        C0107Ed c0107Ed = c0003Ad.b;
        c0107Ed.getClass();
        int i2 = c1809rd.o;
        ChildProcessLauncherHelperImpl childProcessLauncherHelperImpl = c0107Ed.a;
        if (i2 > 0) {
            ChildProcessLauncherHelperImpl.o.put(Integer.valueOf(i2), childProcessLauncherHelperImpl);
            C0263Kd c0263Kd = childProcessLauncherHelperImpl.a;
            if (c0263Kd != null) {
                int i3 = c0263Kd.b;
                ArrayList arrayList = c0263Kd.c;
                if (i3 != -1 && arrayList.size() >= i3) {
                    throw new RuntimeException(S2.a(arrayList.size(), "mRankings.size:", i3, " mMaxSize:"));
                }
                arrayList.add(new C0185Hd(c1809rd));
                c0263Kd.b(arrayList.size() - 1);
            }
            if (childProcessLauncherHelperImpl.b) {
                if (C2065vd.d == null) {
                    C2065vd c2065vd = new C2065vd();
                    C2065vd.d = c2065vd;
                    PostTask.c(7, new RunnableC1873sd(c2065vd));
                }
                C2065vd.d.a.add(c1809rd);
            }
            if (childProcessLauncherHelperImpl.c) {
                ApplicationStatus.getStateForApplication();
                if (!childProcessLauncherHelperImpl.j) {
                    C1809rd c1809rd2 = childProcessLauncherHelperImpl.f.h;
                    if (c1809rd2.f() && c1809rd2.w.h) {
                        if (c1809rd2.f()) {
                            int i4 = c1809rd2.A - 1;
                            c1809rd2.A = i4;
                            if (i4 == 0) {
                                c1809rd2.w.b();
                                c1809rd2.l();
                            }
                        }
                        childProcessLauncherHelperImpl.j = true;
                    }
                }
            }
        }
        long j = childProcessLauncherHelperImpl.g;
        if (j != 0) {
            J.N.VIJ(14, c1809rd.o, j);
        }
        childProcessLauncherHelperImpl.g = 0L;
        try {
            for (FileDescriptorInfo fileDescriptorInfo : c0003Ad.d) {
                fileDescriptorInfo.b.close();
            }
        } catch (IOException e) {
            Log.w("cr_ChildProcLauncher", "Failed to close FD.", e);
        }
    }

    @Override // WV.InterfaceC1746qd
    public void c() {
    }
}
