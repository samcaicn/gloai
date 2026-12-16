package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Uy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0543Uy {
    public EnumC0439Qy a;
    public InterfaceC0465Ry b;

    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
        EnumC0439Qy a = enumC0413Py.a();
        EnumC0439Qy enumC0439Qy = this.a;
        if (a.compareTo(enumC0439Qy) < 0) {
            enumC0439Qy = a;
        }
        this.a = enumC0439Qy;
        this.b.a(interfaceC0517Ty, enumC0413Py);
        this.a = a;
    }
}
