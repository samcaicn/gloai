package java.lang.invoke;

import sun.invoke.util.Wrapper;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class MethodTypeForm {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int ERASE = 1;
    public static final int INTS = 4;
    public static final int LONGS = 5;
    public static final int NO_CHANGE = 0;
    public static final int RAW_RETURN = 6;
    public static final int UNWRAP = 3;
    public static final int WRAP = 2;
    final long argCounts;
    final int[] argToSlotTable;
    final MethodType basicType;
    final MethodType erasedType;
    final long primCounts;
    final int[] slotToArgTable;

    public MethodType erasedType() {
        return this.erasedType;
    }

    public MethodType basicType() {
        return this.basicType;
    }

    private boolean assertIsBasicType() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected MethodTypeForm(java.lang.invoke.MethodType r22) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.lang.invoke.MethodTypeForm.<init>(java.lang.invoke.MethodType):void");
    }

    private static long pack(int a, int b, int c, int d) {
        long hw = (a << 16) | b;
        long lw = (c << 16) | d;
        return (hw << 32) | lw;
    }

    private static char unpack(long packed, int word) {
        return (char) (packed >> ((3 - word) * 16));
    }

    public int parameterCount() {
        return unpack(this.argCounts, 3);
    }

    public int parameterSlotCount() {
        return unpack(this.argCounts, 2);
    }

    public int returnCount() {
        return unpack(this.argCounts, 1);
    }

    public int returnSlotCount() {
        return unpack(this.argCounts, 0);
    }

    public int primitiveParameterCount() {
        return unpack(this.primCounts, 3);
    }

    public int longPrimitiveParameterCount() {
        return unpack(this.primCounts, 2);
    }

    public int primitiveReturnCount() {
        return unpack(this.primCounts, 1);
    }

    public int longPrimitiveReturnCount() {
        return unpack(this.primCounts, 0);
    }

    public boolean hasPrimitives() {
        if (this.primCounts != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean hasNonVoidPrimitives() {
        if (this.primCounts == 0) {
            return $assertionsDisabled;
        }
        if (primitiveParameterCount() != 0) {
            return true;
        }
        if (primitiveReturnCount() == 0 || returnCount() == 0) {
            return $assertionsDisabled;
        }
        return true;
    }

    public boolean hasLongPrimitives() {
        if ((longPrimitiveParameterCount() | longPrimitiveReturnCount()) != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public int parameterToArgSlot(int i) {
        return this.argToSlotTable[i + 1];
    }

    public int argSlotToParameter(int argSlot) {
        return this.slotToArgTable[argSlot] - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MethodTypeForm findForm(MethodType mt) {
        MethodType erased = canonicalize(mt, 1, 1);
        if (erased == null) {
            return new MethodTypeForm(mt);
        }
        return erased.form();
    }

    public static MethodType canonicalize(MethodType mt, int howRet, int howArgs) {
        Class<?>[] ptypes = mt.ptypes();
        Class<?>[] ptc = canonicalizeAll(ptypes, howArgs);
        Class<?> rtype = mt.returnType();
        Class<?> rtc = canonicalize(rtype, howRet);
        if (ptc == null && rtc == null) {
            return null;
        }
        if (rtc == null) {
            rtc = rtype;
        }
        if (ptc == null) {
            ptc = ptypes;
        }
        return MethodType.makeImpl(rtc, ptc, true);
    }

    static Class<?> canonicalize(Class<?> t, int how) {
        if (t != Object.class) {
            if (!t.isPrimitive()) {
                switch (how) {
                    case 1:
                    case 6:
                        return Object.class;
                    case 3:
                        Class<?> ct = Wrapper.asPrimitiveType(t);
                        if (ct != t) {
                            return ct;
                        }
                    default:
                        return null;
                }
            } else {
                if (t == Void.TYPE) {
                    switch (how) {
                        case 2:
                            return Void.class;
                        case 6:
                            return Integer.TYPE;
                    }
                }
                switch (how) {
                    case 2:
                        return Wrapper.asWrapperType(t);
                    case 4:
                        if (t == Integer.TYPE || t == Long.TYPE) {
                            return null;
                        }
                        if (t == Double.TYPE) {
                            return Long.TYPE;
                        }
                        return Integer.TYPE;
                    case 5:
                        if (t == Long.TYPE) {
                            return null;
                        }
                        return Long.TYPE;
                    case 6:
                        if (t == Integer.TYPE || t == Long.TYPE || t == Float.TYPE || t == Double.TYPE) {
                            return null;
                        }
                        return Integer.TYPE;
                }
            }
        }
        return null;
    }

    static Class<?>[] canonicalizeAll(Class<?>[] ts, int how) {
        Class<?>[] cs = null;
        int imax = ts.length;
        for (int i = 0; i < imax; i++) {
            Class<?> c = canonicalize(ts[i], how);
            if (c == Void.TYPE) {
                c = null;
            }
            if (c != null) {
                if (cs == null) {
                    cs = (Class[]) ts.clone();
                }
                cs[i] = c;
            }
        }
        return cs;
    }

    public String toString() {
        return "Form" + ((Object) this.erasedType);
    }
}
