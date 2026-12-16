package java.lang.constant;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DirectMethodHandleDesc extends MethodHandleDesc {
    boolean isOwnerInterface();

    Kind kind();

    String lookupDescriptor();

    String methodName();

    ClassDesc owner();

    int refKind();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public enum Kind {
        STATIC(6),
        INTERFACE_STATIC(6, true),
        VIRTUAL(5),
        INTERFACE_VIRTUAL(9, true),
        SPECIAL(7),
        INTERFACE_SPECIAL(7, true),
        CONSTRUCTOR(8),
        GETTER(1),
        SETTER(3),
        STATIC_GETTER(2),
        STATIC_SETTER(4);

        private static final Kind[] TABLE;
        public final boolean isInterface;
        public final int refKind;

        static {
            int max = 0;
            for (Kind k : values()) {
                max = Math.max(max, tableIndex(k.refKind, true));
            }
            TABLE = new Kind[max + 1];
            for (Kind kind : values()) {
                int i = tableIndex(kind.refKind, kind.isInterface);
                if (i >= TABLE.length || TABLE[i] != null) {
                    throw new AssertionError((Object) ("TABLE entry for " + ((Object) kind)));
                }
                TABLE[i] = kind;
            }
            int ii = tableIndex(9, false);
            if (TABLE[ii] != null) {
                throw new AssertionError((Object) ("TABLE entry for (invokeInterface, false) used by " + ((Object) TABLE[ii])));
            }
            TABLE[ii] = INTERFACE_VIRTUAL;
            for (Kind kind2 : values()) {
                if (!kind2.isInterface) {
                    int i2 = tableIndex(kind2.refKind, true);
                    if (TABLE[i2] == null) {
                        TABLE[i2] = kind2;
                    }
                }
            }
        }

        Kind(int refKind) {
            this(refKind, false);
        }

        Kind(int refKind, boolean isInterface) {
            this.refKind = refKind;
            this.isInterface = isInterface;
        }

        public static Kind valueOf(int refKind) {
            return valueOf(refKind, refKind == 9);
        }

        public static Kind valueOf(int refKind, boolean isInterface) {
            int i = tableIndex(refKind, isInterface);
            if (i >= 2 && i < TABLE.length) {
                return TABLE[i];
            }
            throw new IllegalArgumentException(String.format("refKind=%d isInterface=%s", Integer.valueOf(refKind), Boolean.valueOf(isInterface)));
        }

        private static int tableIndex(int i, boolean z) {
            if (i < 0) {
                return i;
            }
            return (i * 2) + (z ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isVirtualMethod() {
            switch (ordinal()) {
                case 2:
                case 3:
                case 4:
                case 5:
                    return true;
                default:
                    return false;
            }
        }
    }
}
