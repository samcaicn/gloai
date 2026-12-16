package WV;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0569Vy {
    public final boolean a;
    public C0298Lm b;
    public EnumC0439Qy c;
    public final WeakReference d;
    public int e;
    public boolean f;
    public boolean g;
    public final ArrayList h;
    public final C1223iR i;

    public C0569Vy(InterfaceC0517Ty interfaceC0517Ty) {
        new AtomicReference(null);
        this.a = true;
        this.b = new C0298Lm();
        EnumC0439Qy enumC0439Qy = EnumC0439Qy.b;
        this.c = enumC0439Qy;
        this.h = new ArrayList();
        this.d = new WeakReference(interfaceC0517Ty);
        this.i = new C1223iR(enumC0439Qy);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [WV.Uy, java.lang.Object] */
    public final void a(InterfaceC0465Ry interfaceC0465Ry) {
        Object obj;
        InterfaceC0517Ty interfaceC0517Ty;
        boolean z;
        EnumC0413Py enumC0413Py;
        ArrayList arrayList = this.h;
        c("addObserver");
        EnumC0439Qy enumC0439Qy = this.c;
        EnumC0439Qy enumC0439Qy2 = EnumC0439Qy.a;
        if (enumC0439Qy != enumC0439Qy2) {
            enumC0439Qy2 = EnumC0439Qy.b;
        }
        ?? obj2 = new Object();
        int i = AbstractC0595Wy.a;
        obj2.b = interfaceC0465Ry;
        obj2.a = enumC0439Qy2;
        C0298Lm c0298Lm = this.b;
        C0958eM b = c0298Lm.b(interfaceC0465Ry);
        if (b != null) {
            obj = b.b;
        } else {
            HashMap hashMap = c0298Lm.e;
            C0958eM c0958eM = new C0958eM(interfaceC0465Ry, obj2);
            c0298Lm.d++;
            C0958eM c0958eM2 = c0298Lm.b;
            if (c0958eM2 == null) {
                c0298Lm.a = c0958eM;
                c0298Lm.b = c0958eM;
            } else {
                c0958eM2.c = c0958eM;
                c0958eM.d = c0958eM2;
                c0298Lm.b = c0958eM;
            }
            hashMap.put(interfaceC0465Ry, c0958eM);
            obj = null;
        }
        if (((C0543Uy) obj) != null || (interfaceC0517Ty = (InterfaceC0517Ty) this.d.get()) == null) {
            return;
        }
        if (this.e == 0 && !this.f) {
            z = false;
        } else {
            z = true;
        }
        EnumC0439Qy b2 = b(interfaceC0465Ry);
        this.e++;
        while (obj2.a.compareTo(b2) < 0 && this.b.e.containsKey(interfaceC0465Ry)) {
            arrayList.add(obj2.a);
            C0361Ny c0361Ny = EnumC0413Py.Companion;
            EnumC0439Qy enumC0439Qy3 = obj2.a;
            c0361Ny.getClass();
            int ordinal = enumC0439Qy3.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        enumC0413Py = null;
                    } else {
                        enumC0413Py = EnumC0413Py.ON_RESUME;
                    }
                } else {
                    enumC0413Py = EnumC0413Py.ON_START;
                }
            } else {
                enumC0413Py = EnumC0413Py.ON_CREATE;
            }
            if (enumC0413Py != null) {
                obj2.a(interfaceC0517Ty, enumC0413Py);
                arrayList.remove(arrayList.size() - 1);
                b2 = b(interfaceC0465Ry);
            } else {
                throw new IllegalStateException("no event up from " + obj2.a);
            }
        }
        if (!z) {
            g();
        }
        this.e--;
    }

    public final EnumC0439Qy b(InterfaceC0465Ry interfaceC0465Ry) {
        C0958eM c0958eM;
        EnumC0439Qy enumC0439Qy;
        HashMap hashMap = this.b.e;
        EnumC0439Qy enumC0439Qy2 = null;
        if (hashMap.containsKey(interfaceC0465Ry)) {
            c0958eM = ((C0958eM) hashMap.get(interfaceC0465Ry)).d;
        } else {
            c0958eM = null;
        }
        if (c0958eM != null) {
            enumC0439Qy = ((C0543Uy) c0958eM.b).a;
        } else {
            enumC0439Qy = null;
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            enumC0439Qy2 = (EnumC0439Qy) arrayList.get(arrayList.size() - 1);
        }
        EnumC0439Qy enumC0439Qy3 = this.c;
        if (enumC0439Qy == null || enumC0439Qy.compareTo(enumC0439Qy3) >= 0) {
            enumC0439Qy = enumC0439Qy3;
        }
        if (enumC0439Qy2 != null && enumC0439Qy2.compareTo(enumC0439Qy) < 0) {
            return enumC0439Qy2;
        }
        return enumC0439Qy;
    }

    public final void c(String str) {
        if (this.a) {
            N3.a().a.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            } else {
                throw new IllegalStateException(AbstractC1915tH.a("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(EnumC0413Py enumC0413Py) {
        c("handleLifecycleEvent");
        e(enumC0413Py.a());
    }

    public final void e(EnumC0439Qy enumC0439Qy) {
        if (this.c != enumC0439Qy) {
            InterfaceC0517Ty interfaceC0517Ty = (InterfaceC0517Ty) this.d.get();
            EnumC0439Qy enumC0439Qy2 = this.c;
            EnumC0439Qy enumC0439Qy3 = EnumC0439Qy.b;
            EnumC0439Qy enumC0439Qy4 = EnumC0439Qy.a;
            if (enumC0439Qy2 == enumC0439Qy3 && enumC0439Qy == enumC0439Qy4) {
                throw new IllegalStateException(("State must be at least '" + EnumC0439Qy.c + "' to be moved to '" + enumC0439Qy + "' in component " + interfaceC0517Ty).toString());
            }
            if (enumC0439Qy2 == enumC0439Qy4 && enumC0439Qy2 != enumC0439Qy) {
                throw new IllegalStateException(("State is '" + enumC0439Qy4 + "' and cannot be moved to `" + enumC0439Qy + "` in component " + interfaceC0517Ty).toString());
            }
            this.c = enumC0439Qy;
            if (!this.f && this.e == 0) {
                this.f = true;
                g();
                this.f = false;
                if (this.c == enumC0439Qy4) {
                    this.b = new C0298Lm();
                    return;
                }
                return;
            }
            this.g = true;
        }
    }

    public final void f(InterfaceC0465Ry interfaceC0465Ry) {
        c("removeObserver");
        this.b.c(interfaceC0465Ry);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r11.g = false;
        r11.i.a(r11.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0569Vy.g():void");
    }
}
