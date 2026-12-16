package WV;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Py, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EnumC0413Py {
    private static final /* synthetic */ EnumC0413Py[] $VALUES;
    public static final C0361Ny Companion;
    public static final EnumC0413Py ON_ANY;
    public static final EnumC0413Py ON_CREATE;
    public static final EnumC0413Py ON_DESTROY;
    public static final EnumC0413Py ON_PAUSE;
    public static final EnumC0413Py ON_RESUME;
    public static final EnumC0413Py ON_START;
    public static final EnumC0413Py ON_STOP;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, WV.Py] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, WV.Ny] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, WV.Py] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, WV.Py] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, WV.Py] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, WV.Py] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, WV.Py] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, WV.Py] */
    static {
        ?? r0 = new Enum("ON_CREATE", 0);
        ON_CREATE = r0;
        ?? r1 = new Enum("ON_START", 1);
        ON_START = r1;
        ?? r2 = new Enum("ON_RESUME", 2);
        ON_RESUME = r2;
        ?? r3 = new Enum("ON_PAUSE", 3);
        ON_PAUSE = r3;
        ?? r4 = new Enum("ON_STOP", 4);
        ON_STOP = r4;
        ?? r5 = new Enum("ON_DESTROY", 5);
        ON_DESTROY = r5;
        ?? r6 = new Enum("ON_ANY", 6);
        ON_ANY = r6;
        $VALUES = new EnumC0413Py[]{r0, r1, r2, r3, r4, r5, r6};
        Companion = new Object();
    }

    public static EnumC0413Py[] b() {
        return (EnumC0413Py[]) $VALUES.clone();
    }

    public final EnumC0439Qy a() {
        switch (AbstractC0387Oy.a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0439Qy.c;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 4:
                return EnumC0439Qy.d;
            case 5:
                return EnumC0439Qy.e;
            case 6:
                return EnumC0439Qy.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
