package WV;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Rn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EnumC0454Rn implements InterfaceC0048Bw {
    public static final EnumC0454Rn b = new EnumC0454Rn(0, 0, "UNSPECIFIED_FIX");
    public static final EnumC0454Rn c = new EnumC0454Rn(1, 1, "DO_NOTHING");
    public static final EnumC0454Rn d = new EnumC0454Rn(2, 2, "TEST_ONLY_FIX");
    public static final EnumC0454Rn e = new EnumC0454Rn(3, 3, "FILE_DELETION");
    public static final EnumC0454Rn f = new EnumC0454Rn(4, 4, "EXEC_SQL_FIX");
    public static final EnumC0454Rn g = new EnumC0454Rn(5, 5, "SEND_BROADCAST");
    public static final EnumC0454Rn h = new EnumC0454Rn(6, 6, "WEBVIEW_SAFEMODE_FIX");
    public static final EnumC0454Rn i = new EnumC0454Rn(7, 7, "LOCAL_APP_ERROR");
    public static final EnumC0454Rn j = new EnumC0454Rn(8, 8, "PROCESS_RESTART");
    public static final EnumC0454Rn k = new EnumC0454Rn(9, 9, "SHARED_PREFERENCES_DELETION");
    public static final EnumC0454Rn l = new EnumC0454Rn(10, 10, "PHONESKY_FIX");
    public static final EnumC0454Rn m = new EnumC0454Rn(11, 11, "COMPONENT_ENABLED_SETTING_FIX");
    public static final EnumC0454Rn n = new EnumC0454Rn(12, 12, "EMERGENCY_PLAY_STORE_INSTALL");
    public static final EnumC0454Rn o = new EnumC0454Rn(13, 13, "START_SERVICE");
    public static final EnumC0454Rn p = new EnumC0454Rn(14, -1, "UNRECOGNIZED");
    public final int a;

    public EnumC0454Rn(int i2, int i3, String str) {
        this.a = i3;
    }

    public static EnumC0454Rn b(int i2) {
        switch (i2) {
            case 0:
                return b;
            case 1:
                return c;
            case 2:
                return d;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return e;
            case 4:
                return f;
            case 5:
                return g;
            case 6:
                return h;
            case 7:
                return i;
            case 8:
                return j;
            case 9:
                return k;
            case 10:
                return l;
            case 11:
                return m;
            case 12:
                return n;
            case 13:
                return o;
            default:
                return null;
        }
    }

    @Override // WV.InterfaceC0048Bw
    public final int a() {
        if (this != p) {
            return this.a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(EnumC0454Rn.class.getName());
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this != p) {
            sb.append(" number=");
            sb.append(a());
        }
        sb.append(" name=");
        sb.append(name());
        sb.append('>');
        return sb.toString();
    }
}
