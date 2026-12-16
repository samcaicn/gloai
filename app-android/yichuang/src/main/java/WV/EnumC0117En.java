package WV;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.En, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EnumC0117En {
    public static final EnumC0117En b;
    public static final EnumC0117En c;
    public static final EnumC0117En[] d;
    public final int a;

    static {
        EnumC0386Ox enumC0386Ox = EnumC0386Ox.e;
        EnumC0117En enumC0117En = new EnumC0117En("DOUBLE", 0, 0, 1, enumC0386Ox);
        EnumC0386Ox enumC0386Ox2 = EnumC0386Ox.d;
        EnumC0117En enumC0117En2 = new EnumC0117En("FLOAT", 1, 1, 1, enumC0386Ox2);
        EnumC0386Ox enumC0386Ox3 = EnumC0386Ox.c;
        EnumC0117En enumC0117En3 = new EnumC0117En("INT64", 2, 2, 1, enumC0386Ox3);
        EnumC0117En enumC0117En4 = new EnumC0117En("UINT64", 3, 3, 1, enumC0386Ox3);
        EnumC0386Ox enumC0386Ox4 = EnumC0386Ox.b;
        EnumC0117En enumC0117En5 = new EnumC0117En("INT32", 4, 4, 1, enumC0386Ox4);
        EnumC0117En enumC0117En6 = new EnumC0117En("FIXED64", 5, 5, 1, enumC0386Ox3);
        EnumC0117En enumC0117En7 = new EnumC0117En("FIXED32", 6, 6, 1, enumC0386Ox4);
        EnumC0386Ox enumC0386Ox5 = EnumC0386Ox.f;
        EnumC0117En enumC0117En8 = new EnumC0117En("BOOL", 7, 7, 1, enumC0386Ox5);
        EnumC0386Ox enumC0386Ox6 = EnumC0386Ox.g;
        EnumC0117En enumC0117En9 = new EnumC0117En("STRING", 8, 8, 1, enumC0386Ox6);
        EnumC0386Ox enumC0386Ox7 = EnumC0386Ox.j;
        EnumC0117En enumC0117En10 = new EnumC0117En("MESSAGE", 9, 9, 1, enumC0386Ox7);
        EnumC0386Ox enumC0386Ox8 = EnumC0386Ox.h;
        EnumC0117En enumC0117En11 = new EnumC0117En("BYTES", 10, 10, 1, enumC0386Ox8);
        EnumC0117En enumC0117En12 = new EnumC0117En("UINT32", 11, 11, 1, enumC0386Ox4);
        EnumC0386Ox enumC0386Ox9 = EnumC0386Ox.i;
        EnumC0117En enumC0117En13 = new EnumC0117En("ENUM", 12, 12, 1, enumC0386Ox9);
        EnumC0117En enumC0117En14 = new EnumC0117En("SFIXED32", 13, 13, 1, enumC0386Ox4);
        EnumC0117En enumC0117En15 = new EnumC0117En("SFIXED64", 14, 14, 1, enumC0386Ox3);
        EnumC0117En enumC0117En16 = new EnumC0117En("SINT32", 15, 15, 1, enumC0386Ox4);
        EnumC0117En enumC0117En17 = new EnumC0117En("SINT64", 16, 16, 1, enumC0386Ox3);
        EnumC0117En enumC0117En18 = new EnumC0117En("GROUP", 17, 17, 1, enumC0386Ox7);
        EnumC0117En enumC0117En19 = new EnumC0117En("DOUBLE_LIST", 18, 18, 2, enumC0386Ox);
        EnumC0117En enumC0117En20 = new EnumC0117En("FLOAT_LIST", 19, 19, 2, enumC0386Ox2);
        EnumC0117En enumC0117En21 = new EnumC0117En("INT64_LIST", 20, 20, 2, enumC0386Ox3);
        EnumC0117En enumC0117En22 = new EnumC0117En("UINT64_LIST", 21, 21, 2, enumC0386Ox3);
        EnumC0117En enumC0117En23 = new EnumC0117En("INT32_LIST", 22, 22, 2, enumC0386Ox4);
        EnumC0117En enumC0117En24 = new EnumC0117En("FIXED64_LIST", 23, 23, 2, enumC0386Ox3);
        EnumC0117En enumC0117En25 = new EnumC0117En("FIXED32_LIST", 24, 24, 2, enumC0386Ox4);
        EnumC0117En enumC0117En26 = new EnumC0117En("BOOL_LIST", 25, 25, 2, enumC0386Ox5);
        EnumC0117En enumC0117En27 = new EnumC0117En("STRING_LIST", 26, 26, 2, enumC0386Ox6);
        EnumC0117En enumC0117En28 = new EnumC0117En("MESSAGE_LIST", 27, 27, 2, enumC0386Ox7);
        EnumC0117En enumC0117En29 = new EnumC0117En("BYTES_LIST", 28, 28, 2, enumC0386Ox8);
        EnumC0117En enumC0117En30 = new EnumC0117En("UINT32_LIST", 29, 29, 2, enumC0386Ox4);
        EnumC0117En enumC0117En31 = new EnumC0117En("ENUM_LIST", 30, 30, 2, enumC0386Ox9);
        EnumC0117En enumC0117En32 = new EnumC0117En("SFIXED32_LIST", 31, 31, 2, enumC0386Ox4);
        EnumC0117En enumC0117En33 = new EnumC0117En("SFIXED64_LIST", 32, 32, 2, enumC0386Ox3);
        EnumC0117En enumC0117En34 = new EnumC0117En("SINT32_LIST", 33, 33, 2, enumC0386Ox4);
        EnumC0117En enumC0117En35 = new EnumC0117En("SINT64_LIST", 34, 34, 2, enumC0386Ox3);
        EnumC0117En enumC0117En36 = new EnumC0117En("DOUBLE_LIST_PACKED", 35, 35, 3, enumC0386Ox);
        b = enumC0117En36;
        EnumC0117En enumC0117En37 = new EnumC0117En("FLOAT_LIST_PACKED", 36, 36, 3, enumC0386Ox2);
        EnumC0117En enumC0117En38 = new EnumC0117En("INT64_LIST_PACKED", 37, 37, 3, enumC0386Ox3);
        EnumC0117En enumC0117En39 = new EnumC0117En("UINT64_LIST_PACKED", 38, 38, 3, enumC0386Ox3);
        EnumC0117En enumC0117En40 = new EnumC0117En("INT32_LIST_PACKED", 39, 39, 3, enumC0386Ox4);
        EnumC0117En enumC0117En41 = new EnumC0117En("FIXED64_LIST_PACKED", 40, 40, 3, enumC0386Ox3);
        EnumC0117En enumC0117En42 = new EnumC0117En("FIXED32_LIST_PACKED", 41, 41, 3, enumC0386Ox4);
        EnumC0117En enumC0117En43 = new EnumC0117En("BOOL_LIST_PACKED", 42, 42, 3, enumC0386Ox5);
        EnumC0117En enumC0117En44 = new EnumC0117En("UINT32_LIST_PACKED", 43, 43, 3, enumC0386Ox4);
        EnumC0117En enumC0117En45 = new EnumC0117En("ENUM_LIST_PACKED", 44, 44, 3, enumC0386Ox9);
        EnumC0117En enumC0117En46 = new EnumC0117En("SFIXED32_LIST_PACKED", 45, 45, 3, enumC0386Ox4);
        EnumC0117En enumC0117En47 = new EnumC0117En("SFIXED64_LIST_PACKED", 46, 46, 3, enumC0386Ox3);
        EnumC0117En enumC0117En48 = new EnumC0117En("SINT32_LIST_PACKED", 47, 47, 3, enumC0386Ox4);
        EnumC0117En enumC0117En49 = new EnumC0117En("SINT64_LIST_PACKED", 48, 48, 3, enumC0386Ox3);
        c = enumC0117En49;
        EnumC0117En[] enumC0117EnArr = (EnumC0117En[]) new EnumC0117En[]{enumC0117En, enumC0117En2, enumC0117En3, enumC0117En4, enumC0117En5, enumC0117En6, enumC0117En7, enumC0117En8, enumC0117En9, enumC0117En10, enumC0117En11, enumC0117En12, enumC0117En13, enumC0117En14, enumC0117En15, enumC0117En16, enumC0117En17, enumC0117En18, enumC0117En19, enumC0117En20, enumC0117En21, enumC0117En22, enumC0117En23, enumC0117En24, enumC0117En25, enumC0117En26, enumC0117En27, enumC0117En28, enumC0117En29, enumC0117En30, enumC0117En31, enumC0117En32, enumC0117En33, enumC0117En34, enumC0117En35, enumC0117En36, enumC0117En37, enumC0117En38, enumC0117En39, enumC0117En40, enumC0117En41, enumC0117En42, enumC0117En43, enumC0117En44, enumC0117En45, enumC0117En46, enumC0117En47, enumC0117En48, enumC0117En49, new EnumC0117En("GROUP_LIST", 49, 49, 2, enumC0386Ox7), new EnumC0117En("MAP", 50, 50, 4, EnumC0386Ox.a)}.clone();
        d = new EnumC0117En[enumC0117EnArr.length];
        for (EnumC0117En enumC0117En50 : enumC0117EnArr) {
            d[enumC0117En50.a] = enumC0117En50;
        }
    }

    public EnumC0117En(String str, int i, int i2, int i3, EnumC0386Ox enumC0386Ox) {
        this.a = i2;
        int c2 = AbstractC2244yQ.c(i3);
        if (c2 != 1) {
            if (c2 == 3) {
                enumC0386Ox.getClass();
            }
        } else {
            enumC0386Ox.getClass();
        }
        if (i3 == 1) {
            enumC0386Ox.ordinal();
        }
    }
}
