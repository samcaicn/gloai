package libcore.util;

import android.annotation.SystemApi;
import dalvik.bytecode.Opcodes;
import org.w3c.dom.traversal.NodeFilter;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class FP16 {

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short EPSILON = 5120;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int EXPONENT_BIAS = 15;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int EXPONENT_SHIFT = 10;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int EXPONENT_SIGNIFICAND_MASK = 32767;
    private static final int FP32_EXPONENT_BIAS = 127;
    private static final int FP32_EXPONENT_SHIFT = 23;
    private static final int FP32_QNAN_MASK = 4194304;
    private static final int FP32_SHIFTED_EXPONENT_MASK = 255;
    private static final int FP32_SIGNIFICAND_MASK = 8388607;
    private static final int FP32_SIGN_SHIFT = 31;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short LOWEST_VALUE = -1025;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int MAX_EXPONENT = 15;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short MAX_VALUE = 31743;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int MIN_EXPONENT = -14;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short MIN_NORMAL = 1024;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short MIN_VALUE = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short NEGATIVE_INFINITY = -1024;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short NEGATIVE_ZERO = Short.MIN_VALUE;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short NaN = 32256;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short POSITIVE_INFINITY = 31744;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final short POSITIVE_ZERO = 0;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int SHIFTED_EXPONENT_MASK = 31;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int SIGNIFICAND_MASK = 1023;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int SIGN_MASK = 32768;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int SIGN_SHIFT = 15;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int SIZE = 16;
    private static final int FP32_DENORMAL_MAGIC = 1056964608;
    private static final float FP32_DENORMAL_FLOAT = Float.intBitsToFloat(FP32_DENORMAL_MAGIC);

    private FP16() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static int compare(short x, short y) {
        if (less(x, y)) {
            return -1;
        }
        if (greater(x, y)) {
            return 1;
        }
        boolean isNaN = isNaN(x);
        short yBits = NaN;
        short xBits = isNaN ? (short) 32256 : x;
        if (!isNaN(y)) {
            yBits = y;
        }
        if (xBits == yBits) {
            return 0;
        }
        return xBits < yBits ? -1 : 1;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static short rint(short h) {
        int bits = 65535 & h;
        int abs = bits & EXPONENT_SIGNIFICAND_MASK;
        int result = bits;
        if (abs < 15360) {
            result &= SIGN_MASK;
            if (abs > 14336) {
                result |= 15360;
            }
        } else if (abs < 25600) {
            int exp = 25 - (abs >> 10);
            int mask = (1 << exp) - 1;
            result = (result + ((1 << (exp - 1)) - (1 & (~(abs >> exp))))) & (~mask);
        }
        if (isNaN((short) result)) {
            result |= 32256;
        }
        return (short) result;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static short ceil(short h) {
        int bits = 65535 & h;
        int abs = bits & EXPONENT_SIGNIFICAND_MASK;
        int result = bits;
        if (abs < 15360) {
            result = (result & SIGN_MASK) | ((-((abs == 0 ? 0 : 1) & (~(bits >> 15)))) & 15360);
        } else if (abs < 25600) {
            int mask = (1 << (25 - (abs >> 10))) - 1;
            result = (result + (mask & ((bits >> 15) - 1))) & (~mask);
        }
        if (isNaN((short) result)) {
            result |= 32256;
        }
        return (short) result;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static short floor(short h) {
        int bits = h & 65535;
        int abs = bits & EXPONENT_SIGNIFICAND_MASK;
        int result = bits;
        if (abs < 15360) {
            result = (result & SIGN_MASK) | ((bits <= 32768 ? 0 : 65535) & 15360);
        } else if (abs < 25600) {
            int mask = (1 << (25 - (abs >> 10))) - 1;
            result = (result + ((-(bits >> 15)) & mask)) & (~mask);
        }
        if (isNaN((short) result)) {
            result |= 32256;
        }
        return (short) result;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static short trunc(short h) {
        int bits = 65535 & h;
        int abs = bits & EXPONENT_SIGNIFICAND_MASK;
        int result = bits;
        if (abs < 15360) {
            result &= SIGN_MASK;
        } else if (abs < 25600) {
            int mask = (1 << (25 - (abs >> 10))) - 1;
            result &= ~mask;
        }
        return (short) result;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static short min(short x, short y) {
        if (isNaN(x) || isNaN(y)) {
            return NaN;
        }
        if ((x & Short.MAX_VALUE) == 0 && (y & Short.MAX_VALUE) == 0) {
            return (x & NEGATIVE_ZERO) != 0 ? x : y;
        }
        return ((x & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (x & 65535) : x & 65535) < ((y & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (65535 & y) : y & 65535) ? x : y;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static short max(short x, short y) {
        if (isNaN(x) || isNaN(y)) {
            return NaN;
        }
        if ((x & Short.MAX_VALUE) == 0 && (y & Short.MAX_VALUE) == 0) {
            return (x & NEGATIVE_ZERO) != 0 ? y : x;
        }
        return ((x & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (x & 65535) : x & 65535) > ((y & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (65535 & y) : y & 65535) ? x : y;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean less(short x, short y) {
        if (isNaN(x) || isNaN(y)) {
            return false;
        }
        return ((x & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (x & 65535) : x & 65535) < ((y & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (65535 & y) : y & 65535);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean lessEquals(short x, short y) {
        if (isNaN(x) || isNaN(y)) {
            return false;
        }
        return ((x & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (x & 65535) : x & 65535) <= ((y & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (65535 & y) : y & 65535);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean greater(short x, short y) {
        if (isNaN(x) || isNaN(y)) {
            return false;
        }
        return ((x & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (x & 65535) : x & 65535) > ((y & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (65535 & y) : y & 65535);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean greaterEquals(short x, short y) {
        if (isNaN(x) || isNaN(y)) {
            return false;
        }
        return ((x & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (x & 65535) : x & 65535) >= ((y & NEGATIVE_ZERO) != 0 ? SIGN_MASK - (65535 & y) : y & 65535);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean equals(short x, short y) {
        if (isNaN(x) || isNaN(y)) {
            return false;
        }
        return x == y || ((x | y) & EXPONENT_SIGNIFICAND_MASK) == 0;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean isInfinite(short h) {
        return (h & Short.MAX_VALUE) == 31744;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean isNaN(short h) {
        return (h & Short.MAX_VALUE) > 31744;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean isNormalized(short h) {
        return ((h & POSITIVE_INFINITY) == 0 || (h & POSITIVE_INFINITY) == 31744) ? false : true;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static float toFloat(short h) {
        int bits = 65535 & h;
        int s = 32768 & bits;
        int e = (bits >>> 10) & 31;
        int m = bits & 1023;
        int outE = 0;
        int outM = 0;
        if (e == 0) {
            if (m != 0) {
                float o = Float.intBitsToFloat(FP32_DENORMAL_MAGIC + m) - FP32_DENORMAL_FLOAT;
                return s == 0 ? o : -o;
            }
        } else {
            outM = m << 13;
            if (e == 31) {
                outE = 255;
                if (outM != 0) {
                    outM |= FP32_QNAN_MASK;
                }
            } else {
                outE = (e - 15) + 127;
            }
        }
        int out = (s << 16) | (outE << 23) | outM;
        return Float.intBitsToFloat(out);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static short toHalf(float f) {
        int bits = Float.floatToRawIntBits(f);
        int s = bits >>> 31;
        int e = (bits >>> 23) & 255;
        int m = FP32_SIGNIFICAND_MASK & bits;
        int outE = 0;
        int outM = 0;
        if (e == 255) {
            outE = 31;
            outM = m != 0 ? NodeFilter.SHOW_DOCUMENT_TYPE : 0;
        } else {
            int e2 = (e - 127) + 15;
            if (e2 >= 31) {
                outE = 31;
            } else if (e2 <= 0) {
                if (e2 >= -10) {
                    int m2 = m | 8388608;
                    int shift = 14 - e2;
                    outM = m2 >> shift;
                    int lowm = ((1 << shift) - 1) & m2;
                    int hway = 1 << (shift - 1);
                    if ((outM & 1) + lowm > hway) {
                        outM++;
                    }
                }
            } else {
                outE = e2;
                outM = m >> 13;
                if ((m & Opcodes.OP_SPUT_BYTE_JUMBO) + (outM & 1) > 4096) {
                    outM++;
                }
            }
        }
        return (short) ((s << 15) | ((outE << 10) + outM));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static String toHexString(short h) {
        StringBuilder o = new StringBuilder();
        int bits = 65535 & h;
        int s = bits >>> 15;
        int e = (bits >>> 10) & 31;
        int m = bits & 1023;
        if (e == 31) {
            if (m == 0) {
                if (s != 0) {
                    o.append('-');
                }
                o.append("Infinity");
            } else {
                o.append("NaN");
            }
        } else {
            if (s == 1) {
                o.append('-');
            }
            if (e == 0) {
                if (m == 0) {
                    o.append("0x0.0p0");
                } else {
                    o.append("0x0.");
                    String significand = Integer.toHexString(m);
                    o.append(significand.replaceFirst("0{2,}$", ""));
                    o.append("p-14");
                }
            } else {
                o.append("0x1.");
                String significand2 = Integer.toHexString(m);
                o.append(significand2.replaceFirst("0{2,}$", ""));
                o.append('p');
                o.append(Integer.toString(e - 15));
            }
        }
        return o.toString();
    }
}
