package WV;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EnumC0439Qy {
    public static final EnumC0439Qy a;
    public static final EnumC0439Qy b;
    public static final EnumC0439Qy c;
    public static final EnumC0439Qy d;
    public static final EnumC0439Qy e;
    public static final /* synthetic */ EnumC0439Qy[] f;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, WV.Qy] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, WV.Qy] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, WV.Qy] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, WV.Qy] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, WV.Qy] */
    static {
        ?? r0 = new Enum("DESTROYED", 0);
        a = r0;
        ?? r1 = new Enum("INITIALIZED", 1);
        b = r1;
        ?? r2 = new Enum("CREATED", 2);
        c = r2;
        ?? r3 = new Enum("STARTED", 3);
        d = r3;
        ?? r4 = new Enum("RESUMED", 4);
        e = r4;
        f = new EnumC0439Qy[]{r0, r1, r2, r3, r4};
    }

    public static EnumC0439Qy[] b() {
        return (EnumC0439Qy[]) f.clone();
    }

    public final boolean a(EnumC0439Qy enumC0439Qy) {
        if (compareTo(enumC0439Qy) >= 0) {
            return true;
        }
        return false;
    }
}
