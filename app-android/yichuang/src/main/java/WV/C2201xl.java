package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2201xl implements InterfaceC0332Mv {
    public final boolean a;

    public C2201xl(boolean z) {
        this.a = z;
    }

    @Override // WV.InterfaceC0332Mv
    public final boolean a() {
        return this.a;
    }

    @Override // WV.InterfaceC0332Mv
    public final PF e() {
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (this.a) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
