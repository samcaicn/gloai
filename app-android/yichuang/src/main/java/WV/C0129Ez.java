package WV;

import java.io.PrintWriter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ez, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0129Ez {
    public final InterfaceC0517Ty a;
    public final C0103Dz b;

    public C0129Ez(InterfaceC0517Ty interfaceC0517Ty, NY ny) {
        this.a = interfaceC0517Ty;
        this.b = (C0103Dz) new LY(ny, C0103Dz.c).a(C0103Dz.class);
    }

    public static C0129Ez b(InterfaceC0517Ty interfaceC0517Ty) {
        return new C0129Ez(interfaceC0517Ty, ((OY) interfaceC0517Ty).c());
    }

    public final void a(String str, PrintWriter printWriter) {
        C1860sQ c1860sQ = this.b.b;
        if (c1860sQ.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (c1860sQ.c > 0) {
                if (c1860sQ.b(0) == null) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(c1860sQ.a[0]);
                    printWriter.print(": ");
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        InterfaceC0517Ty interfaceC0517Ty = this.a;
        sb.append(interfaceC0517Ty.getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(interfaceC0517Ty)));
        sb.append("}}");
        return sb.toString();
    }
}
