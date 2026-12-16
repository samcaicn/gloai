package WV;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.x3, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EnumC2157x3 implements InterfaceC0048Bw {
    public static final EnumC2157x3 b = new EnumC2157x3(0, 0, "UNKNOWN");
    public static final EnumC2157x3 c = new EnumC2157x3(1, 1, "STARTUP");
    public static final EnumC2157x3 d = new EnumC2157x3(2, 2, "TELEDOCTOR");
    public static final EnumC2157x3 e = new EnumC2157x3(3, -1, "UNRECOGNIZED");
    public final int a;

    public EnumC2157x3(int i, int i2, String str) {
        this.a = i2;
    }

    @Override // WV.InterfaceC0048Bw
    public final int a() {
        if (this != e) {
            return this.a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(EnumC2157x3.class.getName());
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this != e) {
            sb.append(" number=");
            sb.append(a());
        }
        sb.append(" name=");
        sb.append(name());
        sb.append('>');
        return sb.toString();
    }
}
