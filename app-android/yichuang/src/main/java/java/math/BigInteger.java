package java.math;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.ObjectStreamField;
import java.io.StreamCorruptedException;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;
import java.util.zip.ZipUtils;
import jdk.internal.math.DoubleConsts;
import jdk.internal.math.FloatConsts;
import libcore.math.NativeBN;
import sun.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class BigInteger extends Number implements Comparable<BigInteger> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int BORINGSSL_DIV_OFFSET = 20;
    private static final int BORINGSSL_DIV_THRESHOLD = 40;
    static final int BURNIKEL_ZIEGLER_OFFSET = 40;
    static final int BURNIKEL_ZIEGLER_THRESHOLD = 80;
    private static final int DEFAULT_PRIME_CERTAINTY = 100;
    private static final int KARATSUBA_SQUARE_THRESHOLD = 128;
    private static final int KARATSUBA_THRESHOLD = 80;
    static final long LONG_MASK = 4294967295L;
    private static final int MAX_CONSTANT = 16;
    private static final int MAX_MAG_LENGTH = 67108864;
    private static final int MONTGOMERY_INTRINSIC_THRESHOLD = 512;
    private static final int MULTIPLY_SQUARE_THRESHOLD = 20;
    private static final BigInteger NEGATIVE_ONE;
    private static int NUM_ZEROS = 0;
    public static final BigInteger ONE;
    private static final int PRIME_SEARCH_BIT_LENGTH_LIMIT = 500000000;
    private static final int SCHOENHAGE_BASE_CONVERSION_THRESHOLD = 20;
    private static final int SMALL_PRIME_THRESHOLD = 95;
    public static final BigInteger TEN;
    private static final int TOOM_COOK_SQUARE_THRESHOLD = 216;
    private static final int TOOM_COOK_THRESHOLD = 240;
    public static final BigInteger TWO;
    public static final BigInteger ZERO;
    private static final String ZEROS;
    static int[] bnExpModThreshTable = null;
    private static int[] digitsPerInt = null;
    private static int[] digitsPerLong = null;
    private static int[] intRadix = null;
    private static final double[] logCache;
    private static BigInteger[] longRadix = null;
    private static volatile BigInteger[][] powerCache = null;
    private static final ObjectStreamField[] serialPersistentFields;
    private static final long serialVersionUID = -8287574255936472291L;
    private int bitCountPlusOne;
    private int bitLengthPlusOne;
    private int firstNonzeroIntNumPlusTwo;
    private int lowestSetBitPlusTwo;
    final int[] mag;
    final int signum;
    private static long[] bitsPerDigit = {0, 0, 1024, 1624, 2048, 2378, 2648, 2875, 3072, 3247, 3402, 3543, 3672, 3790, 3899, 4001, 4096, 4186, 4271, 4350, 4426, 4498, 4567, 4633, 4696, 4756, 4814, 4870, 4923, 4975, 5025, 5074, 5120, 5166, 5210, 5253, 5295};
    private static final BigInteger SMALL_PRIME_PRODUCT = valueOf(152125131763605L);
    private static final BigInteger[] posConst = new BigInteger[17];
    private static final BigInteger[] negConst = new BigInteger[17];
    private static final double LOG_TWO = Math.log(2.0d);

    static {
        for (int i = 1; i <= 16; i++) {
            int[] magnitude = {i};
            posConst[i] = new BigInteger(magnitude, 1);
            negConst[i] = new BigInteger(magnitude, -1);
        }
        powerCache = new BigInteger[37];
        logCache = new double[37];
        for (int i2 = 2; i2 <= 36; i2++) {
            powerCache[i2] = new BigInteger[]{valueOf(i2)};
            logCache[i2] = Math.log(i2);
        }
        ZERO = new BigInteger(new int[0], 0);
        ONE = valueOf(1L);
        TWO = valueOf(2L);
        NEGATIVE_ONE = valueOf(-1L);
        TEN = valueOf(10L);
        bnExpModThreshTable = new int[]{7, 25, 81, 241, 673, 1793, Integer.MAX_VALUE};
        NUM_ZEROS = 63;
        ZEROS = "0".repeat(NUM_ZEROS);
        digitsPerLong = new int[]{0, 0, 62, 39, 31, 27, 24, 22, 20, 19, 18, 18, 17, 17, 16, 16, 15, 15, 15, 14, 14, 14, 14, 13, 13, 13, 13, 13, 13, 12, 12, 12, 12, 12, 12, 12, 12};
        longRadix = new BigInteger[]{null, null, valueOf(4611686018427387904L), valueOf(4052555153018976267L), valueOf(4611686018427387904L), valueOf(7450580596923828125L), valueOf(4738381338321616896L), valueOf(3909821048582988049L), valueOf(1152921504606846976L), valueOf(1350851717672992089L), valueOf(1000000000000000000L), valueOf(5559917313492231481L), valueOf(2218611106740436992L), valueOf(8650415919381337933L), valueOf(2177953337809371136L), valueOf(6568408355712890625L), valueOf(1152921504606846976L), valueOf(2862423051509815793L), valueOf(6746640616477458432L), valueOf(799006685782884121L), valueOf(1638400000000000000L), valueOf(3243919932521508681L), valueOf(6221821273427820544L), valueOf(504036361936467383L), valueOf(876488338465357824L), valueOf(1490116119384765625L), valueOf(2481152873203736576L), valueOf(4052555153018976267L), valueOf(6502111422497947648L), valueOf(353814783205469041L), valueOf(531441000000000000L), valueOf(787662783788549761L), valueOf(1152921504606846976L), valueOf(1667889514952984961L), valueOf(2386420683693101056L), valueOf(3379220508056640625L), valueOf(4738381338321616896L)};
        digitsPerInt = new int[]{0, 0, 30, 19, 15, 13, 11, 11, 10, 9, 9, 8, 8, 8, 8, 7, 7, 7, 7, 7, 7, 7, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 5};
        intRadix = new int[]{0, 0, 1073741824, 1162261467, 1073741824, 1220703125, 362797056, 1977326743, 1073741824, 387420489, 1000000000, 214358881, 429981696, 815730721, 1475789056, 170859375, 268435456, 410338673, 612220032, 893871739, 1280000000, 1801088541, 113379904, 148035889, 191102976, 244140625, 308915776, 387420489, 481890304, 594823321, 729000000, 887503681, 1073741824, 1291467969, 1544804416, 1838265625, 60466176};
        serialPersistentFields = new ObjectStreamField[]{new ObjectStreamField("signum", Integer.TYPE), new ObjectStreamField("magnitude", byte[].class), new ObjectStreamField("bitCount", Integer.TYPE), new ObjectStreamField("bitLength", Integer.TYPE), new ObjectStreamField("firstNonzeroByteNum", Integer.TYPE), new ObjectStreamField("lowestSetBit", Integer.TYPE)};
    }

    public BigInteger(byte[] val, int off, int len) {
        if (val.length == 0) {
            throw new NumberFormatException("Zero length BigInteger");
        }
        Objects.checkFromIndexSize(off, len, val.length);
        if (val[off] < 0) {
            this.mag = makePositive(val, off, len);
            this.signum = -1;
        } else {
            this.mag = stripLeadingZeroBytes(val, off, len);
            this.signum = this.mag.length == 0 ? 0 : 1;
        }
        if (this.mag.length >= MAX_MAG_LENGTH) {
            checkRange();
        }
    }

    public BigInteger(byte[] val) {
        this(val, 0, val.length);
    }

    private BigInteger(int[] val) {
        if (val.length == 0) {
            throw new NumberFormatException("Zero length BigInteger");
        }
        if (val[0] < 0) {
            this.mag = makePositive(val);
            this.signum = -1;
        } else {
            this.mag = trustedStripLeadingZeroInts(val);
            this.signum = this.mag.length != 0 ? 1 : 0;
        }
        if (this.mag.length >= MAX_MAG_LENGTH) {
            checkRange();
        }
    }

    public BigInteger(int signum, byte[] magnitude, int off, int len) {
        if (signum < -1 || signum > 1) {
            throw new NumberFormatException("Invalid signum value");
        }
        Objects.checkFromIndexSize(off, len, magnitude.length);
        this.mag = stripLeadingZeroBytes(magnitude, off, len);
        if (this.mag.length == 0) {
            this.signum = 0;
        } else {
            if (signum == 0) {
                throw new NumberFormatException("signum-magnitude mismatch");
            }
            this.signum = signum;
        }
        if (this.mag.length >= MAX_MAG_LENGTH) {
            checkRange();
        }
    }

    public BigInteger(int signum, byte[] magnitude) {
        this(signum, magnitude, 0, magnitude.length);
    }

    private BigInteger(int signum, int[] magnitude) {
        this.mag = stripLeadingZeroInts(magnitude);
        if (signum < -1 || signum > 1) {
            throw new NumberFormatException("Invalid signum value");
        }
        if (this.mag.length == 0) {
            this.signum = 0;
        } else {
            if (signum == 0) {
                throw new NumberFormatException("signum-magnitude mismatch");
            }
            this.signum = signum;
        }
        if (this.mag.length >= MAX_MAG_LENGTH) {
            checkRange();
        }
    }

    public BigInteger(String val, int radix) {
        int cursor = 0;
        int len = val.length();
        if (radix < 2 || radix > 36) {
            throw new NumberFormatException("Radix out of range");
        }
        if (len == 0) {
            throw new NumberFormatException("Zero length BigInteger");
        }
        int sign = 1;
        int index1 = val.lastIndexOf(45);
        int index2 = val.lastIndexOf(43);
        if (index1 >= 0) {
            if (index1 != 0 || index2 >= 0) {
                throw new NumberFormatException("Illegal embedded sign character");
            }
            sign = -1;
            cursor = 1;
        } else if (index2 >= 0) {
            if (index2 != 0) {
                throw new NumberFormatException("Illegal embedded sign character");
            }
            cursor = 1;
        }
        if (cursor == len) {
            throw new NumberFormatException("Zero length BigInteger");
        }
        while (cursor < len && Character.digit(val.charAt(cursor), radix) == 0) {
            cursor++;
        }
        if (cursor == len) {
            this.signum = 0;
            this.mag = ZERO.mag;
            return;
        }
        int numDigits = len - cursor;
        this.signum = sign;
        long numBits = ((numDigits * bitsPerDigit[radix]) >>> 10) + 1;
        if (numBits + 31 >= 4294967296L) {
            reportOverflow();
        }
        int numWords = ((int) (31 + numBits)) >>> 5;
        int[] magnitude = new int[numWords];
        int firstGroupLen = numDigits % digitsPerInt[radix];
        int i = cursor + (firstGroupLen == 0 ? digitsPerInt[radix] : firstGroupLen);
        int groupVal = i;
        String group = val.substring(cursor, i);
        magnitude[numWords - 1] = Integer.parseInt(group, radix);
        if (magnitude[numWords - 1] < 0) {
            throw new NumberFormatException("Illegal digit");
        }
        int superRadix = intRadix[radix];
        while (groupVal < len) {
            int len2 = len;
            int len3 = groupVal + digitsPerInt[radix];
            String group2 = val.substring(groupVal, len3);
            int groupVal2 = Integer.parseInt(group2, radix);
            if (groupVal2 < 0) {
                throw new NumberFormatException("Illegal digit");
            }
            destructiveMulAdd(magnitude, superRadix, groupVal2);
            groupVal = len3;
            len = len2;
        }
        this.mag = trustedStripLeadingZeroInts(magnitude);
        if (this.mag.length >= MAX_MAG_LENGTH) {
            checkRange();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigInteger(char[] val, int sign, int len) {
        int numWords;
        int cursor = 0;
        while (cursor < len && Character.digit(val[cursor], 10) == 0) {
            cursor++;
        }
        if (cursor == len) {
            this.signum = 0;
            this.mag = ZERO.mag;
            return;
        }
        int numDigits = len - cursor;
        this.signum = sign;
        if (len >= 10) {
            long numBits = ((numDigits * bitsPerDigit[10]) >>> 10) + 1;
            if (numBits + 31 >= 4294967296L) {
                reportOverflow();
            }
            numWords = ((int) (31 + numBits)) >>> 5;
        } else {
            numWords = 1;
        }
        int[] magnitude = new int[numWords];
        int firstGroupLen = numDigits % digitsPerInt[10];
        int i = cursor + (firstGroupLen == 0 ? digitsPerInt[10] : firstGroupLen);
        int cursor2 = i;
        magnitude[numWords - 1] = parseInt(val, cursor, i);
        while (cursor2 < len) {
            int cursor3 = digitsPerInt[10] + cursor2;
            int groupVal = parseInt(val, cursor2, cursor3);
            destructiveMulAdd(magnitude, intRadix[10], groupVal);
            cursor2 = cursor3;
        }
        this.mag = trustedStripLeadingZeroInts(magnitude);
        if (this.mag.length >= MAX_MAG_LENGTH) {
            checkRange();
        }
    }

    private int parseInt(char[] source, int start, int end) {
        int start2 = start + 1;
        int result = Character.digit(source[start], 10);
        if (result == -1) {
            throw new NumberFormatException(new String(source));
        }
        for (int index = start2; index < end; index++) {
            int nextVal = Character.digit(source[index], 10);
            if (nextVal == -1) {
                throw new NumberFormatException(new String(source));
            }
            result = (result * 10) + nextVal;
        }
        return result;
    }

    private static void destructiveMulAdd(int[] x, int y, int z) {
        long ylong = y & LONG_MASK;
        long zlong = z & LONG_MASK;
        int len = x.length;
        long product = 0;
        long carry = 0;
        for (int i = len - 1; i >= 0; i--) {
            long product2 = x[i];
            product = ((product2 & LONG_MASK) * ylong) + carry;
            x[i] = (int) product;
            carry = product >>> 32;
        }
        long sum = (x[len - 1] & LONG_MASK) + zlong;
        x[len - 1] = (int) sum;
        long carry2 = sum >>> 32;
        int i2 = len - 2;
        while (i2 >= 0) {
            long sum2 = (x[i2] & LONG_MASK) + carry2;
            x[i2] = (int) sum2;
            carry2 = sum2 >>> 32;
            i2--;
            ylong = ylong;
        }
    }

    public BigInteger(String val) {
        this(val, 10);
    }

    public BigInteger(int numBits, Random rnd) {
        byte[] magnitude = randomBits(numBits, rnd);
        try {
            this.mag = stripLeadingZeroBytes(magnitude, 0, magnitude.length);
            if (this.mag.length == 0) {
                this.signum = 0;
            } else {
                this.signum = 1;
            }
            if (this.mag.length >= MAX_MAG_LENGTH) {
                checkRange();
            }
        } finally {
            Arrays.fill(magnitude, (byte) 0);
        }
    }

    private static byte[] randomBits(int numBits, Random rnd) {
        if (numBits < 0) {
            throw new IllegalArgumentException("numBits must be non-negative");
        }
        int numBytes = (int) ((numBits + 7) / 8);
        byte[] randomBits = new byte[numBytes];
        if (numBytes > 0) {
            rnd.nextBytes(randomBits);
            int excessBits = (numBytes * 8) - numBits;
            randomBits[0] = (byte) (randomBits[0] & ((1 << (8 - excessBits)) - 1));
        }
        return randomBits;
    }

    public BigInteger(int bitLength, int certainty, Random rnd) {
        BigInteger prime;
        if (bitLength < 2) {
            throw new ArithmeticException("bitLength < 2");
        }
        if (bitLength < SMALL_PRIME_THRESHOLD) {
            prime = smallPrime(bitLength, certainty, rnd);
        } else {
            prime = largePrime(bitLength, certainty, rnd);
        }
        this.signum = 1;
        this.mag = prime.mag;
    }

    public static BigInteger probablePrime(int bitLength, Random rnd) {
        if (bitLength < 2) {
            throw new ArithmeticException("bitLength < 2");
        }
        if (bitLength < SMALL_PRIME_THRESHOLD) {
            return smallPrime(bitLength, DEFAULT_PRIME_CERTAINTY, rnd);
        }
        return largePrime(bitLength, DEFAULT_PRIME_CERTAINTY, rnd);
    }

    private static BigInteger smallPrime(int bitLength, int certainty, Random rnd) {
        int magLen = (bitLength + 31) >>> 5;
        int[] temp = new int[magLen];
        int highBit = 1 << ((bitLength + 31) & 31);
        int highMask = (highBit << 1) - 1;
        while (true) {
            for (int i = 0; i < magLen; i++) {
                temp[i] = rnd.nextInt();
            }
            temp[0] = (temp[0] & highMask) | highBit;
            if (bitLength > 2) {
                int i2 = magLen - 1;
                temp[i2] = temp[i2] | 1;
            }
            BigInteger p = new BigInteger(temp, 1);
            if (bitLength > 6) {
                long r = p.remainder(SMALL_PRIME_PRODUCT).longValue();
                if (r % 3 != 0 && r % 5 != 0 && r % 7 != 0 && r % 11 != 0 && r % 13 != 0 && r % 17 != 0 && r % 19 != 0 && r % 23 != 0 && r % 29 != 0 && r % 31 != 0 && r % 37 != 0 && r % 41 != 0) {
                }
            }
            if (bitLength < 4) {
                return p;
            }
            if (p.primeToCertainty(certainty, rnd)) {
                return p;
            }
        }
    }

    private static BigInteger largePrime(int bitLength, int certainty, Random rnd) {
        BigInteger p = new BigInteger(bitLength, rnd).setBit(bitLength - 1);
        int[] iArr = p.mag;
        int length = p.mag.length - 1;
        iArr[length] = iArr[length] & (-2);
        int searchLen = getPrimeSearchLen(bitLength);
        BitSieve searchSieve = new BitSieve(p, searchLen);
        BigInteger candidate = searchSieve.retrieve(p, certainty, rnd);
        while (true) {
            if (candidate == null || candidate.bitLength() != bitLength) {
                p = p.add(valueOf(searchLen * 2));
                if (p.bitLength() != bitLength) {
                    p = new BigInteger(bitLength, rnd).setBit(bitLength - 1);
                }
                int[] iArr2 = p.mag;
                int length2 = p.mag.length - 1;
                iArr2[length2] = iArr2[length2] & (-2);
                BitSieve searchSieve2 = new BitSieve(p, searchLen);
                candidate = searchSieve2.retrieve(p, certainty, rnd);
            } else {
                return candidate;
            }
        }
    }

    public BigInteger nextProbablePrime() {
        if (this.signum < 0) {
            throw new ArithmeticException("start < 0: " + ((Object) this));
        }
        if (this.signum == 0 || equals(ONE)) {
            return TWO;
        }
        BigInteger result = add(ONE);
        if (result.bitLength() < SMALL_PRIME_THRESHOLD) {
            if (!result.testBit(0)) {
                result = result.add(ONE);
            }
            while (true) {
                if (result.bitLength() > 6) {
                    long r = result.remainder(SMALL_PRIME_PRODUCT).longValue();
                    if (r % 3 == 0 || r % 5 == 0 || r % 7 == 0 || r % 11 == 0 || r % 13 == 0 || r % 17 == 0 || r % 19 == 0 || r % 23 == 0 || r % 29 == 0 || r % 31 == 0 || r % 37 == 0 || r % 41 == 0) {
                        result = result.add(TWO);
                    }
                }
                if (result.bitLength() < 4) {
                    return result;
                }
                if (result.primeToCertainty(DEFAULT_PRIME_CERTAINTY, null)) {
                    return result;
                }
                result = result.add(TWO);
            }
        } else {
            if (result.testBit(0)) {
                result = result.subtract(ONE);
            }
            int searchLen = getPrimeSearchLen(result.bitLength());
            while (true) {
                BitSieve searchSieve = new BitSieve(result, searchLen);
                BigInteger candidate = searchSieve.retrieve(result, DEFAULT_PRIME_CERTAINTY, null);
                if (candidate != null) {
                    return candidate;
                }
                result = result.add(valueOf(searchLen * 2));
            }
        }
    }

    private static int getPrimeSearchLen(int bitLength) {
        if (bitLength > 500000001) {
            throw new ArithmeticException("Prime search implementation restriction on bitLength");
        }
        return (bitLength / 20) * 64;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean primeToCertainty(int certainty, Random random) {
        int rounds;
        int n = (Math.min(certainty, 2147483646) + 1) / 2;
        int sizeInBits = bitLength();
        if (sizeInBits < DEFAULT_PRIME_CERTAINTY) {
            int rounds2 = n < 50 ? n : 50;
            return passesMillerRabin(rounds2, random);
        }
        if (sizeInBits < 256) {
            rounds = 27;
        } else if (sizeInBits < 512) {
            rounds = 15;
        } else if (sizeInBits < 768) {
            rounds = 8;
        } else if (sizeInBits < 1024) {
            rounds = 4;
        } else {
            rounds = 2;
        }
        if (passesMillerRabin(n < rounds ? n : rounds, random) && passesLucasLehmer()) {
            return true;
        }
        return $assertionsDisabled;
    }

    private boolean passesLucasLehmer() {
        BigInteger thisPlusOne = add(ONE);
        int d = 5;
        while (jacobiSymbol(d, this) != -1) {
            d = d < 0 ? Math.abs(d) + 2 : -(d + 2);
        }
        BigInteger u = lucasLehmerSequence(d, thisPlusOne, this);
        return u.mod(this).equals(ZERO);
    }

    private static int jacobiSymbol(int p, BigInteger n) {
        if (p == 0) {
            return 0;
        }
        int j = 1;
        int u = n.mag[n.mag.length - 1];
        if (p < 0) {
            p = -p;
            int n8 = u & 7;
            if (n8 == 3 || n8 == 7) {
                j = -1;
            }
        }
        while ((p & 3) == 0) {
            p >>= 2;
        }
        if ((p & 1) == 0) {
            p >>= 1;
            if ((((u >> 1) ^ u) & 2) != 0) {
                j = -j;
            }
        }
        if (p == 1) {
            return j;
        }
        if ((p & u & 2) != 0) {
            j = -j;
        }
        int u2 = n.mod(valueOf(p)).intValue();
        while (u2 != 0) {
            while ((u2 & 3) == 0) {
                u2 >>= 2;
            }
            if ((u2 & 1) == 0) {
                u2 >>= 1;
                if ((((p >> 1) ^ p) & 2) != 0) {
                    j = -j;
                }
            }
            if (u2 == 1) {
                return j;
            }
            int t = u2;
            int u3 = p;
            p = t;
            if ((u3 & p & 2) != 0) {
                j = -j;
            }
            u2 = u3 % p;
        }
        return 0;
    }

    private static BigInteger lucasLehmerSequence(int z, BigInteger k, BigInteger n) {
        BigInteger d = valueOf(z);
        BigInteger u = ONE;
        BigInteger v = ONE;
        for (int i = k.bitLength() - 2; i >= 0; i--) {
            BigInteger u2 = u.multiply(v).mod(n);
            BigInteger v2 = v.square().add(d.multiply(u.square())).mod(n);
            if (v2.testBit(0)) {
                v2 = v2.subtract(n);
            }
            u = u2;
            v = v2.shiftRight(1);
            if (k.testBit(i)) {
                BigInteger u22 = u.add(v).mod(n);
                if (u22.testBit(0)) {
                    u22 = u22.subtract(n);
                }
                BigInteger u23 = u22.shiftRight(1);
                BigInteger v22 = v.add(d.multiply(u)).mod(n);
                if (v22.testBit(0)) {
                    v22 = v22.subtract(n);
                }
                u = u23;
                v = v22.shiftRight(1);
            }
        }
        return u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean passesMillerRabin(int r9, java.util.Random r10) {
        /*
            r8 = this;
            java.math.BigInteger r0 = java.math.BigInteger.ONE
            java.math.BigInteger r0 = r8.subtract(r0)
            r1 = r0
            int r2 = r1.getLowestSetBit()
            java.math.BigInteger r1 = r1.shiftRight(r2)
            if (r10 != 0) goto L15
            java.util.concurrent.ThreadLocalRandom r10 = java.util.concurrent.ThreadLocalRandom.current()
        L15:
            r3 = 0
        L16:
            if (r3 >= r9) goto L5e
        L18:
            java.math.BigInteger r4 = new java.math.BigInteger
            int r5 = r8.bitLength()
            r4.<init>(r5, r10)
            java.math.BigInteger r5 = java.math.BigInteger.ONE
            int r5 = r4.compareTo(r5)
            if (r5 <= 0) goto L18
            int r5 = r4.compareTo(r8)
            if (r5 >= 0) goto L18
            r5 = 0
            java.math.BigInteger r6 = r4.modPow(r1, r8)
        L34:
            if (r5 != 0) goto L3e
            java.math.BigInteger r7 = java.math.BigInteger.ONE
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L5b
        L3e:
            boolean r7 = r6.equals(r0)
            if (r7 != 0) goto L5b
            if (r5 <= 0) goto L4e
            java.math.BigInteger r7 = java.math.BigInteger.ONE
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L52
        L4e:
            int r5 = r5 + 1
            if (r5 != r2) goto L54
        L52:
            r7 = 0
            return r7
        L54:
            java.math.BigInteger r7 = java.math.BigInteger.TWO
            java.math.BigInteger r6 = r6.modPow(r7, r8)
            goto L34
        L5b:
            int r3 = r3 + 1
            goto L16
        L5e:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: java.math.BigInteger.passesMillerRabin(int, java.util.Random):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigInteger(int[] magnitude, int signum) {
        this.signum = magnitude.length == 0 ? 0 : signum;
        this.mag = magnitude;
        if (this.mag.length >= MAX_MAG_LENGTH) {
            checkRange();
        }
    }

    private BigInteger(byte[] magnitude, int signum) {
        this.signum = magnitude.length == 0 ? 0 : signum;
        this.mag = stripLeadingZeroBytes(magnitude, 0, magnitude.length);
        if (this.mag.length >= MAX_MAG_LENGTH) {
            checkRange();
        }
    }

    private void checkRange() {
        if (this.mag.length > MAX_MAG_LENGTH || (this.mag.length == MAX_MAG_LENGTH && this.mag[0] < 0)) {
            reportOverflow();
        }
    }

    private static void reportOverflow() {
        throw new ArithmeticException("BigInteger would overflow supported range");
    }

    public static BigInteger valueOf(long val) {
        if (val == 0) {
            return ZERO;
        }
        if (val > 0 && val <= 16) {
            return posConst[(int) val];
        }
        if (val < 0 && val >= -16) {
            return negConst[(int) (-val)];
        }
        return new BigInteger(val);
    }

    private BigInteger(long val) {
        if (val < 0) {
            val = -val;
            this.signum = -1;
        } else {
            this.signum = 1;
        }
        int highWord = (int) (val >>> 32);
        if (highWord == 0) {
            this.mag = new int[1];
            this.mag[0] = (int) val;
        } else {
            this.mag = new int[2];
            this.mag[0] = highWord;
            this.mag[1] = (int) val;
        }
    }

    private static BigInteger valueOf(int[] val) {
        return val[0] > 0 ? new BigInteger(val, 1) : new BigInteger(val);
    }

    public BigInteger add(BigInteger val) {
        if (val.signum == 0) {
            return this;
        }
        if (this.signum == 0) {
            return val;
        }
        if (val.signum == this.signum) {
            return new BigInteger(add(this.mag, val.mag), this.signum);
        }
        int cmp = compareMagnitude(val);
        if (cmp == 0) {
            return ZERO;
        }
        int[] resultMag = cmp > 0 ? subtract(this.mag, val.mag) : subtract(val.mag, this.mag);
        return new BigInteger(trustedStripLeadingZeroInts(resultMag), cmp == this.signum ? 1 : -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigInteger add(long val) {
        if (val == 0) {
            return this;
        }
        if (this.signum == 0) {
            return valueOf(val);
        }
        if (Long.signum(val) == this.signum) {
            return new BigInteger(add(this.mag, Math.abs(val)), this.signum);
        }
        int cmp = compareMagnitude(val);
        if (cmp == 0) {
            return ZERO;
        }
        int[] resultMag = cmp > 0 ? subtract(this.mag, Math.abs(val)) : subtract(Math.abs(val), this.mag);
        return new BigInteger(trustedStripLeadingZeroInts(resultMag), cmp == this.signum ? 1 : -1);
    }

    private static int[] add(int[] x, long val) {
        int[] result;
        int xIndex;
        long sum;
        int xIndex2 = x.length;
        int highWord = (int) (val >>> 32);
        if (highWord == 0) {
            result = new int[xIndex2];
            xIndex = xIndex2 - 1;
            sum = (LONG_MASK & x[xIndex]) + val;
            result[xIndex] = (int) sum;
        } else {
            if (xIndex2 == 1) {
                long sum2 = val + (LONG_MASK & x[0]);
                return new int[]{(int) (sum2 >>> 32), (int) sum2};
            }
            result = new int[xIndex2];
            int xIndex3 = xIndex2 - 1;
            long sum3 = (x[xIndex3] & LONG_MASK) + (val & LONG_MASK);
            result[xIndex3] = (int) sum3;
            xIndex = xIndex3 - 1;
            sum = (sum3 >>> 32) + (x[xIndex] & LONG_MASK) + (LONG_MASK & highWord);
            result[xIndex] = (int) sum;
        }
        boolean carry = (sum >>> 32) != 0;
        while (xIndex > 0 && carry) {
            xIndex--;
            int i = x[xIndex] + 1;
            result[xIndex] = i;
            carry = i == 0;
        }
        while (xIndex > 0) {
            xIndex--;
            result[xIndex] = x[xIndex];
        }
        if (carry) {
            int[] bigger = new int[result.length + 1];
            System.arraycopy((Object) result, 0, (Object) bigger, 1, result.length);
            bigger[0] = 1;
            return bigger;
        }
        return result;
    }

    private static int[] add(int[] x, int[] y) {
        long sum;
        if (x.length < y.length) {
            x = y;
            y = x;
        }
        int xIndex = x.length;
        int yIndex = y.length;
        int[] result = new int[xIndex];
        long sum2 = 0;
        if (yIndex == 1) {
            xIndex--;
            sum = (x[xIndex] & LONG_MASK) + (LONG_MASK & y[0]);
            result[xIndex] = (int) sum;
        } else {
            while (yIndex > 0) {
                xIndex--;
                yIndex--;
                sum2 = (x[xIndex] & LONG_MASK) + (y[yIndex] & LONG_MASK) + (sum2 >>> 32);
                result[xIndex] = (int) sum2;
            }
            sum = sum2;
        }
        boolean carry = (sum >>> 32) != 0;
        while (xIndex > 0 && carry) {
            xIndex--;
            int i = x[xIndex] + 1;
            result[xIndex] = i;
            carry = i == 0;
        }
        while (xIndex > 0) {
            xIndex--;
            result[xIndex] = x[xIndex];
        }
        if (carry) {
            int[] bigger = new int[result.length + 1];
            System.arraycopy((Object) result, 0, (Object) bigger, 1, result.length);
            bigger[0] = 1;
            return bigger;
        }
        return result;
    }

    private static int[] subtract(long val, int[] little) {
        int highWord = (int) (val >>> 32);
        if (highWord == 0) {
            return new int[]{(int) (val - (LONG_MASK & little[0]))};
        }
        int[] result = new int[2];
        if (little.length == 1) {
            long difference = (((int) val) & LONG_MASK) - (LONG_MASK & little[0]);
            result[1] = (int) difference;
            boolean borrow = (difference >> 32) != 0;
            if (borrow) {
                result[0] = highWord - 1;
            } else {
                result[0] = highWord;
            }
            return result;
        }
        long difference2 = (((int) val) & LONG_MASK) - (little[1] & LONG_MASK);
        result[1] = (int) difference2;
        result[0] = (int) (((highWord & LONG_MASK) - (LONG_MASK & little[0])) + (difference2 >> 32));
        return result;
    }

    private static int[] subtract(int[] big, long val) {
        int bigIndex;
        long difference;
        int highWord = (int) (val >>> 32);
        int bigIndex2 = big.length;
        int[] result = new int[bigIndex2];
        if (highWord == 0) {
            bigIndex = bigIndex2 - 1;
            difference = (LONG_MASK & big[bigIndex]) - val;
            result[bigIndex] = (int) difference;
        } else {
            int bigIndex3 = bigIndex2 - 1;
            long difference2 = (big[bigIndex3] & LONG_MASK) - (val & LONG_MASK);
            result[bigIndex3] = (int) difference2;
            bigIndex = bigIndex3 - 1;
            difference = (difference2 >> 32) + ((big[bigIndex] & LONG_MASK) - (LONG_MASK & highWord));
            result[bigIndex] = (int) difference;
        }
        boolean borrow = (difference >> 32) != 0;
        while (bigIndex > 0 && borrow) {
            bigIndex--;
            int i = big[bigIndex] - 1;
            result[bigIndex] = i;
            borrow = i == -1;
        }
        while (bigIndex > 0) {
            bigIndex--;
            result[bigIndex] = big[bigIndex];
        }
        return result;
    }

    public BigInteger subtract(BigInteger val) {
        if (val.signum == 0) {
            return this;
        }
        if (this.signum == 0) {
            return val.negate();
        }
        if (val.signum != this.signum) {
            return new BigInteger(add(this.mag, val.mag), this.signum);
        }
        int cmp = compareMagnitude(val);
        if (cmp == 0) {
            return ZERO;
        }
        int[] resultMag = cmp > 0 ? subtract(this.mag, val.mag) : subtract(val.mag, this.mag);
        return new BigInteger(trustedStripLeadingZeroInts(resultMag), cmp == this.signum ? 1 : -1);
    }

    private static int[] subtract(int[] big, int[] little) {
        int bigIndex = big.length;
        int[] result = new int[bigIndex];
        int littleIndex = little.length;
        long difference = 0;
        while (littleIndex > 0) {
            bigIndex--;
            littleIndex--;
            difference = ((big[bigIndex] & LONG_MASK) - (LONG_MASK & little[littleIndex])) + (difference >> 32);
            result[bigIndex] = (int) difference;
        }
        boolean borrow = (difference >> 32) != 0;
        while (bigIndex > 0 && borrow) {
            bigIndex--;
            int i = big[bigIndex] - 1;
            result[bigIndex] = i;
            borrow = i == -1;
        }
        while (bigIndex > 0) {
            bigIndex--;
            result[bigIndex] = big[bigIndex];
        }
        return result;
    }

    public BigInteger multiply(BigInteger val) {
        return multiply(val, $assertionsDisabled);
    }

    private BigInteger multiply(BigInteger val, boolean isRecursion) {
        if (val.signum == 0 || this.signum == 0) {
            return ZERO;
        }
        int xlen = this.mag.length;
        if (val == this && xlen > 20 && xlen < 50) {
            return square();
        }
        int ylen = val.mag.length;
        int resultSign = this.signum == val.signum ? 1 : -1;
        if (xlen < 50 || ylen < 50) {
            if (val.mag.length == 1) {
                return multiplyByInt(this.mag, val.mag[0], resultSign);
            }
            if (this.mag.length == 1) {
                return multiplyByInt(val.mag, this.mag[0], resultSign);
            }
            int[] result = multiplyToLen(this.mag, xlen, val.mag, ylen, null);
            return new BigInteger(trustedStripLeadingZeroInts(result), resultSign);
        }
        long xBN = 0;
        long yBN = 0;
        long resultBN = 0;
        try {
            long xBN2 = bigEndInts2NewBN(this.mag, $assertionsDisabled);
            try {
                long yBN2 = bigEndInts2NewBN(val.mag, $assertionsDisabled);
                try {
                    resultBN = NativeBN.BN_new();
                    NativeBN.BN_mul(resultBN, xBN2, yBN2);
                    BigInteger bigInteger = new BigInteger(resultSign, bn2BigEndInts(resultBN));
                    NativeBN.BN_free(xBN2);
                    NativeBN.BN_free(yBN2);
                    NativeBN.BN_free(resultBN);
                    return bigInteger;
                } catch (Throwable th) {
                    th = th;
                    xBN = xBN2;
                    yBN = yBN2;
                    NativeBN.BN_free(xBN);
                    NativeBN.BN_free(yBN);
                    NativeBN.BN_free(resultBN);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                xBN = xBN2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static BigInteger multiplyByInt(int[] x, int y, int sign) {
        if (Integer.bitCount(y) == 1) {
            return new BigInteger(shiftLeft(x, Integer.numberOfTrailingZeros(y)), sign);
        }
        int xlen = x.length;
        long carry = 0;
        long j = LONG_MASK;
        long yl = y & LONG_MASK;
        long highDigitsBound = ((x[0] & LONG_MASK) + 1) * yl;
        int rlen = (highDigitsBound >>> 32) == 0 ? xlen : xlen + 1;
        int[] rmag = new int[rlen];
        int rindex = rlen - 1;
        int i = xlen - 1;
        int rindex2 = rindex;
        while (i >= 0) {
            long highDigitsBound2 = highDigitsBound;
            long product = ((x[i] & j) * yl) + carry;
            rmag[rindex2] = (int) product;
            carry = product >>> 32;
            i--;
            rindex2--;
            highDigitsBound = highDigitsBound2;
            j = LONG_MASK;
        }
        if (rindex2 != -1) {
            if (carry == 0) {
                rmag = Arrays.copyOfRange(rmag, 1, rmag.length);
            } else {
                rmag[0] = (int) carry;
            }
        }
        return new BigInteger(rmag, sign);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigInteger multiply(long v) {
        long v2 = v;
        if (v2 == 0 || this.signum == 0) {
            return ZERO;
        }
        if (v2 == Long.MIN_VALUE) {
            return multiply(valueOf(v));
        }
        int rsign = v2 > 0 ? this.signum : -this.signum;
        if (v2 < 0) {
            v2 = -v2;
        }
        long dh = v2 >>> 32;
        long dl = v2 & LONG_MASK;
        int xlen = this.mag.length;
        int[] value = this.mag;
        int[] rmag = new int[dh == 0 ? xlen + 1 : xlen + 2];
        int rstart = rmag.length - 1;
        int i = xlen - 1;
        int rsign2 = rsign;
        long carry = 0;
        while (i >= 0) {
            long product = ((value[i] & LONG_MASK) * dl) + carry;
            rmag[rstart] = (int) product;
            carry = product >>> 32;
            i--;
            rstart--;
            v2 = v2;
        }
        rmag[rstart] = (int) carry;
        if (dh != 0) {
            int rstart2 = rmag.length - 2;
            int i2 = xlen - 1;
            carry = 0;
            while (i2 >= 0) {
                long product2 = ((value[i2] & LONG_MASK) * dh) + (rmag[rstart2] & LONG_MASK) + carry;
                rmag[rstart2] = (int) product2;
                carry = product2 >>> 32;
                i2--;
                rstart2--;
                dh = dh;
            }
            rmag[0] = (int) carry;
        }
        if (carry == 0) {
            rmag = Arrays.copyOfRange(rmag, 1, rmag.length);
        }
        return new BigInteger(rmag, rsign2);
    }

    private static int[] multiplyToLen(int[] x, int xlen, int[] y, int ylen, int[] z) {
        multiplyToLenCheck(x, xlen);
        multiplyToLenCheck(y, ylen);
        return implMultiplyToLen(x, xlen, y, ylen, z);
    }

    private static int[] implMultiplyToLen(int[] x, int xlen, int[] y, int ylen, int[] z) {
        int[] z2 = z;
        int xstart = xlen - 1;
        int ystart = ylen - 1;
        if (z2 == null || z2.length < xlen + ylen) {
            z2 = new int[xlen + ylen];
        }
        long carry = 0;
        int j = ystart;
        int k = ystart + 1 + xstart;
        while (j >= 0) {
            long product = ((y[j] & LONG_MASK) * (LONG_MASK & x[xstart])) + carry;
            z2[k] = (int) product;
            carry = product >>> 32;
            j--;
            k--;
        }
        int j2 = (int) carry;
        z2[xstart] = j2;
        for (int i = xstart - 1; i >= 0; i--) {
            long carry2 = 0;
            int j3 = ystart;
            int k2 = ystart + 1 + i;
            while (j3 >= 0) {
                long product2 = ((y[j3] & LONG_MASK) * (x[i] & LONG_MASK)) + (z2[k2] & LONG_MASK) + carry2;
                z2[k2] = (int) product2;
                carry2 = product2 >>> 32;
                j3--;
                k2--;
            }
            int j4 = (int) carry2;
            z2[i] = j4;
        }
        return z2;
    }

    private static void multiplyToLenCheck(int[] array, int length) {
        if (length <= 0) {
            return;
        }
        Objects.requireNonNull(array);
        if (length > array.length) {
            throw new ArrayIndexOutOfBoundsException(length - 1);
        }
    }

    private BigInteger getToomSlice(int lowerSize, int upperSize, int slice, int fullsize) {
        int start;
        int end;
        int len = this.mag.length;
        int offset = fullsize - len;
        if (slice == 0) {
            start = 0 - offset;
            end = (upperSize - 1) - offset;
        } else {
            start = (((slice - 1) * lowerSize) + upperSize) - offset;
            end = (start + lowerSize) - 1;
        }
        if (start < 0) {
            start = 0;
        }
        if (end >= 0) {
            int sliceSize = (end - start) + 1;
            if (sliceSize <= 0) {
                return ZERO;
            }
            if (start == 0 && sliceSize >= len) {
                return abs();
            }
            int[] intSlice = new int[sliceSize];
            System.arraycopy((Object) this.mag, start, (Object) intSlice, 0, sliceSize);
            return new BigInteger(trustedStripLeadingZeroInts(intSlice), 1);
        }
        return ZERO;
    }

    private BigInteger exactDivideBy3() {
        int len = this.mag.length;
        int[] result = new int[len];
        long borrow = 0;
        for (int i = len - 1; i >= 0; i--) {
            long x = this.mag[i] & LONG_MASK;
            long w = x - borrow;
            if (borrow > x) {
                borrow = 1;
            } else {
                borrow = 0;
            }
            long q = LONG_MASK & (w * 2863311531L);
            result[i] = (int) q;
            if (q >= 1431655766) {
                borrow++;
                if (q >= 2863311531L) {
                    borrow++;
                }
            }
        }
        return new BigInteger(trustedStripLeadingZeroInts(result), this.signum);
    }

    private BigInteger getLower(int n) {
        int len = this.mag.length;
        if (len <= n) {
            return abs();
        }
        int[] lowerInts = new int[n];
        System.arraycopy((Object) this.mag, len - n, (Object) lowerInts, 0, n);
        return new BigInteger(trustedStripLeadingZeroInts(lowerInts), 1);
    }

    private BigInteger getUpper(int n) {
        int len = this.mag.length;
        if (len <= n) {
            return ZERO;
        }
        int upperLen = len - n;
        int[] upperInts = new int[upperLen];
        System.arraycopy((Object) this.mag, 0, (Object) upperInts, 0, upperLen);
        return new BigInteger(trustedStripLeadingZeroInts(upperInts), 1);
    }

    private BigInteger square() {
        return square($assertionsDisabled);
    }

    private BigInteger square(boolean isRecursion) {
        if (this.signum == 0) {
            return ZERO;
        }
        int len = this.mag.length;
        if (len < 128) {
            int[] z = squareToLen(this.mag, len, null);
            return new BigInteger(trustedStripLeadingZeroInts(z), 1);
        }
        if (len < TOOM_COOK_SQUARE_THRESHOLD) {
            return squareKaratsuba();
        }
        if (!isRecursion && bitLength(this.mag, this.mag.length) > 1073741824) {
            reportOverflow();
        }
        return squareToomCook3();
    }

    private static final int[] squareToLen(int[] x, int len, int[] z) {
        int zlen = len << 1;
        if (z == null || z.length < zlen) {
            z = new int[zlen];
        }
        implSquareToLenChecks(x, len, z, zlen);
        return implSquareToLen(x, len, z, zlen);
    }

    private static void implSquareToLenChecks(int[] x, int len, int[] z, int zlen) throws RuntimeException {
        if (len < 1) {
            throw new IllegalArgumentException("invalid input length: " + len);
        }
        if (len > x.length) {
            throw new IllegalArgumentException("input length out of bound: " + len + " > " + x.length);
        }
        if (len * 2 > z.length) {
            throw new IllegalArgumentException("input length out of bound: " + (len * 2) + " > " + z.length);
        }
        if (zlen < 1) {
            throw new IllegalArgumentException("invalid input length: " + zlen);
        }
        if (zlen > z.length) {
            throw new IllegalArgumentException("input length out of bound: " + len + " > " + z.length);
        }
    }

    private static final int[] implSquareToLen(int[] x, int len, int[] z, int zlen) {
        int lastProductLowWord = 0;
        int i = 0;
        for (int j = 0; j < len; j++) {
            long piece = x[j] & LONG_MASK;
            long product = piece * piece;
            int i2 = i + 1;
            z[i] = (lastProductLowWord << 31) | ((int) (product >>> 33));
            i = i2 + 1;
            z[i2] = (int) (product >>> 1);
            lastProductLowWord = (int) product;
        }
        int i3 = len;
        int offset = 1;
        while (i3 > 0) {
            int t = x[i3 - 1];
            addOne(z, offset - 1, i3, mulAdd(z, x, offset, i3 - 1, t));
            i3--;
            offset += 2;
        }
        primitiveLeftShift(z, zlen, 1);
        int i4 = zlen - 1;
        z[i4] = z[i4] | (1 & x[len - 1]);
        return z;
    }

    private BigInteger squareKaratsuba() {
        int half = (this.mag.length + 1) / 2;
        BigInteger xl = getLower(half);
        BigInteger xh = getUpper(half);
        BigInteger xhs = xh.square();
        BigInteger xls = xl.square();
        return xhs.shiftLeft(half * 32).add(xl.add(xh).square().subtract(xhs.add(xls))).shiftLeft(half * 32).add(xls);
    }

    private BigInteger squareToomCook3() {
        int len = this.mag.length;
        int k = (len + 2) / 3;
        int r = len - (k * 2);
        BigInteger a2 = getToomSlice(k, r, 0, len);
        BigInteger a1 = getToomSlice(k, r, 1, len);
        BigInteger a0 = getToomSlice(k, r, 2, len);
        BigInteger v0 = a0.square(true);
        BigInteger da1 = a2.add(a0);
        BigInteger vm1 = da1.subtract(a1).square(true);
        BigInteger da12 = da1.add(a1);
        BigInteger v1 = da12.square(true);
        BigInteger vinf = a2.square(true);
        BigInteger v2 = da12.add(a2).shiftLeft(1).subtract(a0).square(true);
        BigInteger t2 = v2.subtract(vm1).exactDivideBy3();
        BigInteger tm1 = v1.subtract(vm1).shiftRight(1);
        BigInteger t1 = v1.subtract(v0);
        BigInteger t22 = t2.subtract(t1).shiftRight(1);
        BigInteger t23 = t1.subtract(tm1);
        BigInteger t12 = t23.subtract(vinf);
        BigInteger t24 = t22.subtract(vinf.shiftLeft(1));
        int ss = k * 32;
        return vinf.shiftLeft(ss).add(t24).shiftLeft(ss).add(t12).shiftLeft(ss).add(tm1.subtract(t24)).shiftLeft(ss).add(v0);
    }

    public BigInteger divide(BigInteger val) {
        if (this.mag.length < 40 || this.mag.length - val.mag.length < 20) {
            return divideKnuth(val);
        }
        return divideAndRemainder(val)[0];
    }

    private BigInteger divideKnuth(BigInteger val) {
        MutableBigInteger q = new MutableBigInteger();
        MutableBigInteger a = new MutableBigInteger(this.mag);
        MutableBigInteger b = new MutableBigInteger(val.mag);
        a.divideKnuth(b, q, $assertionsDisabled);
        return q.toBigInteger(this.signum * val.signum);
    }

    public BigInteger[] divideAndRemainder(BigInteger val) {
        if (val.mag.length < 40 || this.mag.length < 20 || this.mag.length - val.mag.length < 20) {
            return divideAndRemainderKnuth(val);
        }
        int quotSign = this.signum == val.signum ? 1 : -1;
        long xBN = 0;
        long yBN = 0;
        long quotBN = 0;
        long remBN = 0;
        try {
            long xBN2 = bigEndInts2NewBN(this.mag, $assertionsDisabled);
            try {
                long yBN2 = bigEndInts2NewBN(val.mag, $assertionsDisabled);
                try {
                    quotBN = NativeBN.BN_new();
                    remBN = NativeBN.BN_new();
                    NativeBN.BN_div(quotBN, remBN, xBN2, yBN2);
                    BigInteger quotient = new BigInteger(quotSign, bn2BigEndInts(quotBN));
                    BigInteger remainder = new BigInteger(this.signum, bn2BigEndInts(remBN));
                    BigInteger[] result = {quotient, remainder};
                    NativeBN.BN_free(xBN2);
                    NativeBN.BN_free(yBN2);
                    NativeBN.BN_free(quotBN);
                    NativeBN.BN_free(remBN);
                    return result;
                } catch (Throwable th) {
                    th = th;
                    xBN = xBN2;
                    yBN = yBN2;
                    NativeBN.BN_free(xBN);
                    NativeBN.BN_free(yBN);
                    NativeBN.BN_free(quotBN);
                    NativeBN.BN_free(remBN);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                xBN = xBN2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private BigInteger[] divideAndRemainderKnuth(BigInteger val) {
        BigInteger[] result = new BigInteger[2];
        MutableBigInteger q = new MutableBigInteger();
        MutableBigInteger a = new MutableBigInteger(this.mag);
        MutableBigInteger b = new MutableBigInteger(val.mag);
        MutableBigInteger r = a.divideKnuth(b, q);
        result[0] = q.toBigInteger(this.signum == val.signum ? 1 : -1);
        result[1] = r.toBigInteger(this.signum);
        return result;
    }

    public BigInteger remainder(BigInteger val) {
        if (val.mag.length < 40 || this.mag.length - val.mag.length < 40) {
            return remainderKnuth(val);
        }
        return divideAndRemainder(val)[1];
    }

    private BigInteger remainderKnuth(BigInteger val) {
        MutableBigInteger q = new MutableBigInteger();
        MutableBigInteger a = new MutableBigInteger(this.mag);
        MutableBigInteger b = new MutableBigInteger(val.mag);
        return a.divideKnuth(b, q).toBigInteger(this.signum);
    }

    public BigInteger pow(int exponent) {
        int remainingBits;
        if (exponent < 0) {
            throw new ArithmeticException("Negative exponent");
        }
        if (this.signum == 0) {
            return exponent == 0 ? ONE : this;
        }
        BigInteger partToSquare = abs();
        int powersOfTwo = partToSquare.getLowestSetBit();
        long bitsToShiftLong = powersOfTwo * exponent;
        if (bitsToShiftLong > ZipUtils.UPPER_UNIXTIME_BOUND) {
            reportOverflow();
        }
        int bitsToShift = (int) bitsToShiftLong;
        if (powersOfTwo > 0) {
            partToSquare = partToSquare.shiftRight(powersOfTwo);
            remainingBits = partToSquare.bitLength();
            if (remainingBits == 1) {
                if (this.signum < 0 && (exponent & 1) == 1) {
                    return NEGATIVE_ONE.shiftLeft(bitsToShift);
                }
                return ONE.shiftLeft(bitsToShift);
            }
        } else {
            remainingBits = partToSquare.bitLength();
            if (remainingBits == 1) {
                if (this.signum < 0 && (exponent & 1) == 1) {
                    return NEGATIVE_ONE;
                }
                return ONE;
            }
        }
        long scaleFactor = remainingBits * exponent;
        if (partToSquare.mag.length != 1 || scaleFactor > 62) {
            BigInteger partToSquare2 = partToSquare;
            if ((bitLength() * exponent) / 32 > 67108864) {
                reportOverflow();
            }
            BigInteger answer = ONE;
            int workingExponent = exponent;
            BigInteger answer2 = answer;
            BigInteger partToSquare3 = partToSquare2;
            while (workingExponent != 0) {
                if ((workingExponent & 1) == 1) {
                    answer2 = answer2.multiply(partToSquare3);
                }
                int i = workingExponent >>> 1;
                workingExponent = i;
                if (i != 0) {
                    partToSquare3 = partToSquare3.square();
                }
            }
            if (powersOfTwo > 0) {
                answer2 = answer2.shiftLeft(bitsToShift);
            }
            if (this.signum < 0 && (exponent & 1) == 1) {
                return answer2.negate();
            }
            return answer2;
        }
        int newSign = (this.signum >= 0 || (exponent & 1) != 1) ? 1 : -1;
        long result = 1;
        long baseToPow2 = partToSquare.mag[0] & LONG_MASK;
        int workingExponent2 = exponent;
        while (workingExponent2 != 0) {
            BigInteger partToSquare4 = partToSquare;
            if ((workingExponent2 & 1) == 1) {
                result *= baseToPow2;
            }
            int i2 = workingExponent2 >>> 1;
            workingExponent2 = i2;
            if (i2 == 0) {
                partToSquare = partToSquare4;
            } else {
                baseToPow2 *= baseToPow2;
                partToSquare = partToSquare4;
            }
        }
        if (powersOfTwo <= 0) {
            return valueOf(newSign * result);
        }
        if (bitsToShift + scaleFactor <= 62) {
            return valueOf((result << bitsToShift) * newSign);
        }
        return valueOf(newSign * result).shiftLeft(bitsToShift);
    }

    public BigInteger sqrt() {
        if (this.signum < 0) {
            throw new ArithmeticException("Negative BigInteger");
        }
        return new MutableBigInteger(this.mag).sqrt().toBigInteger();
    }

    public BigInteger[] sqrtAndRemainder() {
        BigInteger s = sqrt();
        BigInteger r = subtract(s.square());
        return new BigInteger[]{s, r};
    }

    public BigInteger gcd(BigInteger val) {
        if (val.signum == 0) {
            return abs();
        }
        if (this.signum == 0) {
            return val.abs();
        }
        MutableBigInteger a = new MutableBigInteger(this);
        MutableBigInteger b = new MutableBigInteger(val);
        MutableBigInteger result = a.hybridGCD(b);
        return result.toBigInteger(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int bitLengthForInt(int n) {
        return 32 - Integer.numberOfLeadingZeros(n);
    }

    private static int[] leftShift(int[] a, int len, int n) {
        int nInts = n >>> 5;
        int nBits = n & 31;
        int bitsInHighWord = bitLengthForInt(a[0]);
        if (n <= 32 - bitsInHighWord) {
            primitiveLeftShift(a, len, nBits);
            return a;
        }
        if (nBits <= 32 - bitsInHighWord) {
            int[] result = new int[nInts + len];
            System.arraycopy((Object) a, 0, (Object) result, 0, len);
            primitiveLeftShift(result, result.length, nBits);
            return result;
        }
        int[] result2 = new int[nInts + len + 1];
        System.arraycopy((Object) a, 0, (Object) result2, 0, len);
        primitiveRightShift(result2, result2.length, 32 - nBits);
        return result2;
    }

    static void primitiveRightShift(int[] a, int len, int n) {
        Objects.checkFromToIndex(0, len, a.length);
        shiftRightImplWorker(a, a, 1, n, len - 1);
        a[0] = a[0] >>> n;
    }

    static void primitiveLeftShift(int[] a, int len, int n) {
        if (len == 0 || n == 0) {
            return;
        }
        Objects.checkFromToIndex(0, len, a.length);
        shiftLeftImplWorker(a, a, 0, n, len - 1);
        int i = len - 1;
        a[i] = a[i] << n;
    }

    private static int bitLength(int[] val, int len) {
        if (len == 0) {
            return 0;
        }
        return ((len - 1) << 5) + bitLengthForInt(val[0]);
    }

    public BigInteger abs() {
        return this.signum >= 0 ? this : negate();
    }

    public BigInteger negate() {
        return new BigInteger(this.mag, -this.signum);
    }

    public int signum() {
        return this.signum;
    }

    public BigInteger mod(BigInteger m) {
        if (m.signum <= 0) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        BigInteger result = remainder(m);
        return result.signum >= 0 ? result : result.add(m);
    }

    private static int[] reverse(int[] arg) {
        int len = arg.length;
        int[] result = new int[len];
        for (int i = 0; i < len; i++) {
            result[i] = arg[(len - i) - 1];
        }
        return result;
    }

    private static long bigEndInts2NewBN(int[] beArray, boolean neg) {
        int[] leArray = reverse(beArray);
        long resultBN = NativeBN.BN_new();
        NativeBN.litEndInts2bn(leArray, leArray.length, neg, resultBN);
        return resultBN;
    }

    private int[] bn2BigEndInts(long bn) {
        return reverse(NativeBN.bn2litEndInts(bn));
    }

    public BigInteger modPow(BigInteger exponent, BigInteger m) {
        BigInteger exponent2;
        BigInteger mod;
        BigInteger base2;
        BigInteger result;
        long resultBN;
        if (m.signum <= 0) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (exponent.signum == 0) {
            return m.equals(ONE) ? ZERO : ONE;
        }
        if (equals(ONE)) {
            return m.equals(ONE) ? ZERO : ONE;
        }
        if (!equals(ZERO) || exponent.signum < 0) {
            if (equals(negConst[1]) && !exponent.testBit(0)) {
                return m.equals(ONE) ? ZERO : ONE;
            }
            boolean z = exponent.signum < 0;
            boolean invertResult = z;
            if (!z) {
                exponent2 = exponent;
            } else {
                exponent2 = exponent.negate();
            }
            if (this.signum < 0 || compareTo(m) >= 0) {
                mod = mod(m);
            } else {
                mod = this;
            }
            BigInteger base = mod;
            if (m.mag.length >= 3) {
                long resultBN2 = 0;
                long expBN = 0;
                long modBN = 0;
                long resultBN3 = 0;
                try {
                    long baseBN = bigEndInts2NewBN(base.mag, $assertionsDisabled);
                    try {
                        long expBN2 = bigEndInts2NewBN(exponent2.mag, $assertionsDisabled);
                        try {
                            long modBN2 = bigEndInts2NewBN(m.mag, $assertionsDisabled);
                            try {
                                resultBN = NativeBN.BN_new();
                            } catch (Throwable th) {
                                th = th;
                                resultBN2 = baseBN;
                                expBN = expBN2;
                                modBN = modBN2;
                            }
                            try {
                                NativeBN.BN_mod_exp(resultBN, baseBN, expBN2, modBN2);
                                BigInteger result2 = new BigInteger(1, bn2BigEndInts(resultBN));
                                BigInteger modInverse = invertResult ? result2.modInverse(m) : result2;
                                NativeBN.BN_free(baseBN);
                                NativeBN.BN_free(expBN2);
                                NativeBN.BN_free(modBN2);
                                NativeBN.BN_free(resultBN);
                                return modInverse;
                            } catch (Throwable th2) {
                                th = th2;
                                resultBN3 = resultBN;
                                resultBN2 = baseBN;
                                expBN = expBN2;
                                modBN = modBN2;
                                NativeBN.BN_free(resultBN2);
                                NativeBN.BN_free(expBN);
                                NativeBN.BN_free(modBN);
                                NativeBN.BN_free(resultBN3);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            resultBN2 = baseBN;
                            expBN = expBN2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        resultBN2 = baseBN;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                if (m.testBit(0)) {
                    result = base.oddModPow(exponent2, m);
                } else {
                    int p = m.getLowestSetBit();
                    BigInteger m1 = m.shiftRight(p);
                    BigInteger m2 = ONE.shiftLeft(p);
                    if (this.signum < 0 || compareTo(m1) >= 0) {
                        base2 = mod(m1);
                    } else {
                        base2 = this;
                    }
                    BigInteger a1 = m1.equals(ONE) ? ZERO : base2.oddModPow(exponent2, m1);
                    BigInteger a2 = base.modPow2(exponent2, p);
                    BigInteger y1 = m2.modInverse(m1);
                    BigInteger y2 = m1.modInverse(m2);
                    if (m.mag.length < 33554432) {
                        result = a1.multiply(m2).multiply(y1).add(a2.multiply(m1).multiply(y2)).mod(m);
                    } else {
                        MutableBigInteger t1 = new MutableBigInteger();
                        new MutableBigInteger(a1.multiply(m2)).multiply(new MutableBigInteger(y1), t1);
                        MutableBigInteger t2 = new MutableBigInteger();
                        new MutableBigInteger(a2.multiply(m1)).multiply(new MutableBigInteger(y2), t2);
                        t1.add(t2);
                        MutableBigInteger q = new MutableBigInteger();
                        result = t1.divide(new MutableBigInteger(m), q).toBigInteger();
                    }
                }
                return invertResult ? result.modInverse(m) : result;
            }
        } else {
            return ZERO;
        }
    }

    private static int[] montgomeryMultiply(int[] a, int[] b, int[] n, int len, long inv, int[] product) {
        implMontgomeryMultiplyChecks(a, b, n, len, product);
        if (len > 512) {
            return montReduce(multiplyToLen(a, len, b, len, product), n, len, (int) inv);
        }
        return implMontgomeryMultiply(a, b, n, len, inv, materialize(product, len));
    }

    private static int[] montgomerySquare(int[] a, int[] n, int len, long inv, int[] product) {
        implMontgomeryMultiplyChecks(a, a, n, len, product);
        if (len > 512) {
            return montReduce(squareToLen(a, len, product), n, len, (int) inv);
        }
        return implMontgomerySquare(a, n, len, inv, materialize(product, len));
    }

    private static void implMontgomeryMultiplyChecks(int[] a, int[] b, int[] n, int len, int[] product) throws RuntimeException {
        if (len % 2 != 0) {
            throw new IllegalArgumentException("input array length must be even: " + len);
        }
        if (len < 1) {
            throw new IllegalArgumentException("invalid input length: " + len);
        }
        if (len > a.length || len > b.length || len > n.length || (product != null && len > product.length)) {
            throw new IllegalArgumentException("input array length out of bound: " + len);
        }
    }

    private static int[] materialize(int[] z, int len) {
        if (z == null || z.length < len) {
            return new int[len];
        }
        return z;
    }

    private static int[] implMontgomeryMultiply(int[] a, int[] b, int[] n, int len, long inv, int[] product) {
        return montReduce(multiplyToLen(a, len, b, len, product), n, len, (int) inv);
    }

    private static int[] implMontgomerySquare(int[] a, int[] n, int len, long inv, int[] product) {
        return montReduce(squareToLen(a, len, product), n, len, (int) inv);
    }

    private BigInteger oddModPow(BigInteger y, BigInteger z) {
        int[] a;
        int[] b;
        int[] mult;
        int[] mult2;
        int bitpos;
        int elen;
        int eIndex;
        int buf;
        int[] mult3;
        int multpos;
        int ebits;
        int[] b2;
        if (y.equals(ONE)) {
            return this;
        }
        if (this.signum == 0) {
            return ZERO;
        }
        int[] base = (int[]) this.mag.clone();
        int[] exp = y.mag;
        int[] mod = z.mag;
        int modLen = mod.length;
        if ((modLen & 1) != 0) {
            int[] x = new int[modLen + 1];
            System.arraycopy((Object) mod, 0, (Object) x, 1, modLen);
            mod = x;
            modLen++;
        }
        int wbits = 0;
        int ebits2 = bitLength(exp, exp.length);
        if (ebits2 != 17 || exp[0] != 65537) {
            while (ebits2 > bnExpModThreshTable[wbits]) {
                wbits++;
            }
        }
        int tblmask = 1 << wbits;
        int[][] table = new int[tblmask];
        for (int i = 0; i < tblmask; i++) {
            table[i] = new int[modLen];
        }
        int i2 = modLen - 1;
        long n0 = ((mod[modLen - 2] & LONG_MASK) << 32) + (mod[i2] & LONG_MASK);
        long inv = -MutableBigInteger.inverseMod64(n0);
        int[] a2 = leftShift(base, base.length, modLen << 5);
        MutableBigInteger q = new MutableBigInteger();
        MutableBigInteger a22 = new MutableBigInteger(a2);
        MutableBigInteger b22 = new MutableBigInteger(mod);
        b22.normalize();
        MutableBigInteger r = a22.divide(b22, q);
        table[0] = r.toIntArray();
        if (table[0].length < modLen) {
            int offset = modLen - table[0].length;
            int[] base2 = new int[modLen];
            System.arraycopy((Object) table[0], 0, (Object) base2, offset, table[0].length);
            table[0] = base2;
        }
        int[] b3 = montgomerySquare(table[0], mod, modLen, inv, null);
        int[] t = Arrays.copyOf(b3, modLen);
        int i3 = 1;
        while (i3 < tblmask) {
            int i4 = i3;
            table[i4] = montgomeryMultiply(t, table[i3 - 1], mod, modLen, inv, null);
            i3 = i4 + 1;
        }
        int bitpos2 = 1 << ((ebits2 - 1) & 31);
        int buf2 = 0;
        int elen2 = exp.length;
        int eIndex2 = 0;
        for (int i5 = 0; i5 <= wbits; i5++) {
            buf2 = (buf2 << 1) | ((exp[eIndex2] & bitpos2) != 0 ? 1 : 0);
            bitpos2 >>>= 1;
            if (bitpos2 == 0) {
                eIndex2++;
                bitpos2 = Integer.MIN_VALUE;
                elen2--;
            }
        }
        int ebits3 = ebits2 - 1;
        int multpos2 = ebits3 - wbits;
        while ((buf2 & 1) == 0) {
            buf2 >>>= 1;
            multpos2++;
        }
        int[] mult4 = table[buf2 >>> 1];
        int buf3 = 0;
        if (multpos2 == ebits3) {
            a = b3;
            b = a2;
            mult = null;
            mult2 = mult4;
        } else {
            a = b3;
            b = a2;
            mult = 1;
            mult2 = mult4;
        }
        while (true) {
            int ebits4 = ebits3 - 1;
            int buf4 = buf3 << 1;
            if (elen2 == 0) {
                bitpos = bitpos2;
                elen = elen2;
                eIndex = eIndex2;
            } else {
                buf4 |= (exp[eIndex2] & bitpos2) != 0 ? 1 : 0;
                int bitpos3 = bitpos2 >>> 1;
                if (bitpos3 != 0) {
                    bitpos = bitpos3;
                    elen = elen2;
                    eIndex = eIndex2;
                } else {
                    bitpos = Integer.MIN_VALUE;
                    elen = elen2 - 1;
                    eIndex = eIndex2 + 1;
                }
            }
            int bitpos4 = buf4 & tblmask;
            if (bitpos4 == 0) {
                buf = buf4;
                mult3 = mult2;
            } else {
                int multpos3 = ebits4 - wbits;
                while ((buf4 & 1) == 0) {
                    buf4 >>>= 1;
                    multpos3++;
                }
                int[] mult5 = table[buf4 >>> 1];
                multpos2 = multpos3;
                buf = 0;
                mult3 = mult5;
            }
            if (ebits4 != multpos2) {
                multpos = multpos2;
                ebits = ebits4;
                b2 = a;
            } else if (mult != null) {
                mult = null;
                multpos = multpos2;
                ebits = ebits4;
                b2 = (int[]) mult3.clone();
            } else {
                multpos = multpos2;
                ebits = ebits4;
                int[] a3 = montgomeryMultiply(a, mult3, mod, modLen, inv, b);
                b = a;
                b2 = a3;
            }
            if (ebits == 0) {
                int[] t2 = new int[modLen * 2];
                System.arraycopy((Object) b2, 0, (Object) t2, modLen, modLen);
                return new BigInteger(1, Arrays.copyOf(montReduce(t2, mod, modLen, (int) inv), modLen));
            }
            if (mult == null) {
                int[] t3 = b2;
                int[] a4 = montgomerySquare(t3, mod, modLen, inv, b);
                b = b2;
                a = a4;
                bitpos2 = bitpos;
                elen2 = elen;
                eIndex2 = eIndex;
                buf3 = buf;
                mult2 = mult3;
                ebits3 = ebits;
                multpos2 = multpos;
            } else {
                a = b2;
                bitpos2 = bitpos;
                elen2 = elen;
                eIndex2 = eIndex;
                buf3 = buf;
                mult2 = mult3;
                ebits3 = ebits;
                multpos2 = multpos;
            }
        }
    }

    private static int[] montReduce(int[] n, int[] mod, int mlen, int inv) {
        int c = 0;
        int len = mlen;
        int offset = 0;
        do {
            int nEnd = n[(n.length - 1) - offset];
            int carry = mulAdd(n, mod, offset, mlen, inv * nEnd);
            c += addOne(n, offset, mlen, carry);
            offset++;
            len--;
        } while (len > 0);
        while (c > 0) {
            c += subN(n, mod, mlen);
        }
        while (intArrayCmpToLen(n, mod, mlen) >= 0) {
            subN(n, mod, mlen);
        }
        return n;
    }

    private static int intArrayCmpToLen(int[] arg1, int[] arg2, int len) {
        for (int i = 0; i < len; i++) {
            long b1 = arg1[i] & LONG_MASK;
            long b2 = LONG_MASK & arg2[i];
            if (b1 < b2) {
                return -1;
            }
            if (b1 > b2) {
                return 1;
            }
        }
        return 0;
    }

    private static int subN(int[] a, int[] b, int len) {
        long sum = 0;
        while (true) {
            len--;
            if (len >= 0) {
                sum = ((a[len] & LONG_MASK) - (LONG_MASK & b[len])) + (sum >> 32);
                a[len] = (int) sum;
            } else {
                return (int) (sum >> 32);
            }
        }
    }

    static int mulAdd(int[] out, int[] in, int offset, int len, int k) {
        implMulAddCheck(out, in, offset, len, k);
        return implMulAdd(out, in, offset, len, k);
    }

    private static void implMulAddCheck(int[] out, int[] in, int offset, int len, int k) {
        if (len > in.length) {
            throw new IllegalArgumentException("input length is out of bound: " + len + " > " + in.length);
        }
        if (offset < 0) {
            throw new IllegalArgumentException("input offset is invalid: " + offset);
        }
        if (offset > out.length - 1) {
            throw new IllegalArgumentException("input offset is out of bound: " + offset + " > " + (out.length - 1));
        }
        if (len > out.length - offset) {
            throw new IllegalArgumentException("input len is out of bound: " + len + " > " + (out.length - offset));
        }
    }

    private static int implMulAdd(int[] out, int[] in, int offset, int len, int k) {
        long kLong = k & LONG_MASK;
        long carry = 0;
        int offset2 = (out.length - offset) - 1;
        int j = len - 1;
        while (j >= 0) {
            long product = ((in[j] & LONG_MASK) * kLong) + (out[offset2] & LONG_MASK) + carry;
            out[offset2] = (int) product;
            carry = product >>> 32;
            j--;
            offset2--;
        }
        int j2 = (int) carry;
        return j2;
    }

    static int addOne(int[] a, int offset, int mlen, int carry) {
        int offset2 = ((a.length - 1) - mlen) - offset;
        long t = (a[offset2] & LONG_MASK) + (LONG_MASK & carry);
        a[offset2] = (int) t;
        if ((t >>> 32) == 0) {
            return 0;
        }
        do {
            mlen--;
            if (mlen < 0 || offset2 - 1 < 0) {
                return 1;
            }
            a[offset2] = a[offset2] + 1;
        } while (a[offset2] == 0);
        return 0;
    }

    private BigInteger modPow2(BigInteger exponent, int p) {
        BigInteger result = ONE;
        BigInteger baseToPow2 = mod2(p);
        int expOffset = 0;
        int limit = exponent.bitLength();
        if (testBit(0)) {
            limit = p + (-1) < limit ? p - 1 : limit;
        }
        while (expOffset < limit) {
            if (exponent.testBit(expOffset)) {
                result = result.multiply(baseToPow2).mod2(p);
            }
            expOffset++;
            if (expOffset < limit) {
                baseToPow2 = baseToPow2.square().mod2(p);
            }
        }
        return result;
    }

    private BigInteger mod2(int p) {
        if (bitLength() <= p) {
            return this;
        }
        int numInts = (p + 31) >>> 5;
        int[] mag = new int[numInts];
        System.arraycopy((Object) this.mag, this.mag.length - numInts, (Object) mag, 0, numInts);
        int excessBits = (numInts << 5) - p;
        mag[0] = (int) (mag[0] & ((1 << (32 - excessBits)) - 1));
        return mag[0] == 0 ? new BigInteger(1, mag) : new BigInteger(mag, 1);
    }

    public BigInteger modInverse(BigInteger m) {
        if (m.signum != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (m.equals(ONE)) {
            return ZERO;
        }
        BigInteger modVal = this;
        if (this.signum < 0 || compareMagnitude(m) >= 0) {
            modVal = mod(m);
        }
        if (modVal.equals(ONE)) {
            return ONE;
        }
        MutableBigInteger a = new MutableBigInteger(modVal);
        MutableBigInteger b = new MutableBigInteger(m);
        MutableBigInteger result = a.mutableModInverse(b);
        return result.toBigInteger(1);
    }

    public BigInteger shiftLeft(int n) {
        if (this.signum == 0) {
            return ZERO;
        }
        if (n > 0) {
            return new BigInteger(shiftLeft(this.mag, n), this.signum);
        }
        if (n == 0) {
            return this;
        }
        return shiftRightImpl(-n);
    }

    private static int[] shiftLeft(int[] mag, int n) {
        int[] newMag;
        int nInts = n >>> 5;
        int nBits = n & 31;
        int magLen = mag.length;
        if (nBits == 0) {
            int[] newMag2 = new int[magLen + nInts];
            System.arraycopy((Object) mag, 0, (Object) newMag2, 0, magLen);
            return newMag2;
        }
        int i = 0;
        int nBits2 = 32 - nBits;
        int highBits = mag[0] >>> nBits2;
        if (highBits != 0) {
            newMag = new int[magLen + nInts + 1];
            int i2 = 0 + 1;
            newMag[0] = highBits;
            i = i2;
        } else {
            int i3 = magLen + nInts;
            newMag = new int[i3];
        }
        int numIter = magLen - 1;
        Objects.checkFromToIndex(0, numIter + 1, mag.length);
        Objects.checkFromToIndex(i, numIter + i + 1, newMag.length);
        shiftLeftImplWorker(newMag, mag, i, nBits, numIter);
        newMag[numIter + i] = mag[numIter] << nBits;
        return newMag;
    }

    private static void shiftLeftImplWorker(int[] newArr, int[] oldArr, int newIdx, int shiftCount, int numIter) {
        int shiftCountRight = 32 - shiftCount;
        int oldIdx = 0;
        while (oldIdx < numIter) {
            int oldIdx2 = oldIdx + 1;
            newArr[newIdx] = (oldArr[oldIdx] << shiftCount) | (oldArr[oldIdx2] >>> shiftCountRight);
            newIdx++;
            oldIdx = oldIdx2;
        }
    }

    public BigInteger shiftRight(int n) {
        if (this.signum == 0) {
            return ZERO;
        }
        if (n > 0) {
            return shiftRightImpl(n);
        }
        if (n == 0) {
            return this;
        }
        return new BigInteger(shiftLeft(this.mag, -n), this.signum);
    }

    private BigInteger shiftRightImpl(int n) {
        int[] newMag;
        boolean z;
        int nInts = n >>> 5;
        int nBits = n & 31;
        int magLen = this.mag.length;
        boolean z2 = true;
        if (nInts >= magLen) {
            return this.signum >= 0 ? ZERO : negConst[1];
        }
        if (nBits == 0) {
            int newMagLen = magLen - nInts;
            newMag = Arrays.copyOf(this.mag, newMagLen);
        } else {
            int i = 0;
            int highBits = this.mag[0] >>> nBits;
            if (highBits != 0) {
                newMag = new int[magLen - nInts];
                int i2 = 0 + 1;
                newMag[0] = highBits;
                i = i2;
            } else {
                int i3 = magLen - nInts;
                newMag = new int[i3 - 1];
            }
            int numIter = (magLen - nInts) - 1;
            Objects.checkFromToIndex(0, numIter + 1, this.mag.length);
            Objects.checkFromToIndex(i, numIter + i, newMag.length);
            shiftRightImplWorker(newMag, this.mag, i, nBits, numIter);
        }
        int i4 = this.signum;
        if (i4 < 0) {
            boolean onesLost = $assertionsDisabled;
            int j = magLen - nInts;
            for (int i5 = magLen - 1; i5 >= j && !onesLost; i5--) {
                if (this.mag[i5] != 0) {
                    z = true;
                } else {
                    z = false;
                }
                onesLost = z;
            }
            if (!onesLost && nBits != 0) {
                if ((this.mag[(magLen - nInts) - 1] << (32 - nBits)) == 0) {
                    z2 = false;
                }
                onesLost = z2;
            }
            if (onesLost) {
                newMag = javaIncrement(newMag);
            }
        }
        return new BigInteger(newMag, this.signum);
    }

    private static void shiftRightImplWorker(int[] newArr, int[] oldArr, int newIdx, int shiftCount, int numIter) {
        int shiftCountLeft = 32 - shiftCount;
        int idx = numIter;
        int nidx = newIdx == 0 ? numIter - 1 : numIter;
        while (nidx >= newIdx) {
            int idx2 = idx - 1;
            newArr[nidx] = (oldArr[idx] >>> shiftCount) | (oldArr[idx2] << shiftCountLeft);
            nidx--;
            idx = idx2;
        }
    }

    int[] javaIncrement(int[] val) {
        int lastSum = 0;
        for (int i = val.length - 1; i >= 0 && lastSum == 0; i--) {
            int i2 = val[i] + 1;
            val[i] = i2;
            lastSum = i2;
        }
        if (lastSum == 0) {
            int[] val2 = new int[val.length + 1];
            val2[0] = 1;
            return val2;
        }
        return val;
    }

    public BigInteger and(BigInteger val) {
        int[] result = new int[Math.max(intLength(), val.intLength())];
        for (int i = 0; i < result.length; i++) {
            result[i] = getInt((result.length - i) - 1) & val.getInt((result.length - i) - 1);
        }
        return valueOf(result);
    }

    public BigInteger or(BigInteger val) {
        int[] result = new int[Math.max(intLength(), val.intLength())];
        for (int i = 0; i < result.length; i++) {
            result[i] = getInt((result.length - i) - 1) | val.getInt((result.length - i) - 1);
        }
        return valueOf(result);
    }

    public BigInteger xor(BigInteger val) {
        int[] result = new int[Math.max(intLength(), val.intLength())];
        for (int i = 0; i < result.length; i++) {
            result[i] = getInt((result.length - i) - 1) ^ val.getInt((result.length - i) - 1);
        }
        return valueOf(result);
    }

    public BigInteger not() {
        int[] result = new int[intLength()];
        for (int i = 0; i < result.length; i++) {
            result[i] = ~getInt((result.length - i) - 1);
        }
        return valueOf(result);
    }

    public BigInteger andNot(BigInteger val) {
        int[] result = new int[Math.max(intLength(), val.intLength())];
        for (int i = 0; i < result.length; i++) {
            result[i] = getInt((result.length - i) - 1) & (~val.getInt((result.length - i) - 1));
        }
        return valueOf(result);
    }

    public boolean testBit(int n) {
        if (n < 0) {
            throw new ArithmeticException("Negative bit address");
        }
        if ((getInt(n >>> 5) & (1 << (n & 31))) != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public BigInteger setBit(int n) {
        if (n < 0) {
            throw new ArithmeticException("Negative bit address");
        }
        int intNum = n >>> 5;
        int[] result = new int[Math.max(intLength(), intNum + 2)];
        for (int i = 0; i < result.length; i++) {
            result[(result.length - i) - 1] = getInt(i);
        }
        int i2 = result.length;
        int i3 = (i2 - intNum) - 1;
        result[i3] = result[i3] | (1 << (n & 31));
        return valueOf(result);
    }

    public BigInteger clearBit(int n) {
        if (n < 0) {
            throw new ArithmeticException("Negative bit address");
        }
        int intNum = n >>> 5;
        int[] result = new int[Math.max(intLength(), ((n + 1) >>> 5) + 1)];
        for (int i = 0; i < result.length; i++) {
            result[(result.length - i) - 1] = getInt(i);
        }
        int i2 = result.length;
        int i3 = (i2 - intNum) - 1;
        result[i3] = (~(1 << (n & 31))) & result[i3];
        return valueOf(result);
    }

    public BigInteger flipBit(int n) {
        if (n < 0) {
            throw new ArithmeticException("Negative bit address");
        }
        int intNum = n >>> 5;
        int[] result = new int[Math.max(intLength(), intNum + 2)];
        for (int i = 0; i < result.length; i++) {
            result[(result.length - i) - 1] = getInt(i);
        }
        int i2 = result.length;
        int i3 = (i2 - intNum) - 1;
        result[i3] = result[i3] ^ (1 << (n & 31));
        return valueOf(result);
    }

    public int getLowestSetBit() {
        int b;
        int lsb = this.lowestSetBitPlusTwo - 2;
        if (lsb == -2) {
            if (this.signum == 0) {
                lsb = 0 - 1;
            } else {
                int i = 0;
                while (true) {
                    b = getInt(i);
                    if (b != 0) {
                        break;
                    }
                    i++;
                }
                lsb = 0 + (i << 5) + Integer.numberOfTrailingZeros(b);
            }
            int i2 = lsb + 2;
            this.lowestSetBitPlusTwo = i2;
        }
        return lsb;
    }

    public int bitLength() {
        int n = this.bitLengthPlusOne - 1;
        if (n == -1) {
            int[] m = this.mag;
            int len = m.length;
            if (len == 0) {
                n = 0;
            } else {
                int magBitLength = ((len - 1) << 5) + bitLengthForInt(this.mag[0]);
                if (this.signum < 0) {
                    boolean pow2 = Integer.bitCount(this.mag[0]) == 1;
                    for (int i = 1; i < len && pow2; i++) {
                        pow2 = this.mag[i] == 0;
                    }
                    n = pow2 ? magBitLength - 1 : magBitLength;
                } else {
                    n = magBitLength;
                }
            }
            this.bitLengthPlusOne = n + 1;
        }
        return n;
    }

    public int bitCount() {
        int bc = this.bitCountPlusOne - 1;
        if (bc == -1) {
            bc = 0;
            for (int i = 0; i < this.mag.length; i++) {
                bc += Integer.bitCount(this.mag[i]);
            }
            int i2 = this.signum;
            if (i2 < 0) {
                int magTrailingZeroCount = 0;
                int j = this.mag.length;
                while (true) {
                    j--;
                    if (this.mag[j] != 0) {
                        break;
                    }
                    magTrailingZeroCount += 32;
                }
                bc += (magTrailingZeroCount + Integer.numberOfTrailingZeros(this.mag[j])) - 1;
            }
            int magTrailingZeroCount2 = bc + 1;
            this.bitCountPlusOne = magTrailingZeroCount2;
        }
        return bc;
    }

    public boolean isProbablePrime(int certainty) {
        if (certainty <= 0) {
            return true;
        }
        BigInteger w = abs();
        if (w.equals(TWO)) {
            return true;
        }
        if (!w.testBit(0) || w.equals(ONE)) {
            return $assertionsDisabled;
        }
        return w.primeToCertainty(certainty, null);
    }

    @Override // java.lang.Comparable
    public int compareTo(BigInteger val) {
        if (this.signum != val.signum) {
            return this.signum > val.signum ? 1 : -1;
        }
        switch (this.signum) {
            case -1:
                return val.compareMagnitude(this);
            case 0:
            default:
                return 0;
            case 1:
                return compareMagnitude(val);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int compareMagnitude(BigInteger val) {
        int[] m1 = this.mag;
        int len1 = m1.length;
        int[] m2 = val.mag;
        int len2 = m2.length;
        if (len1 < len2) {
            return -1;
        }
        if (len1 > len2) {
            return 1;
        }
        for (int i = 0; i < len1; i++) {
            int a = m1[i];
            int b = m2[i];
            if (a != b) {
                return (((long) a) & LONG_MASK) < (((long) b) & LONG_MASK) ? -1 : 1;
            }
        }
        return 0;
    }

    final int compareMagnitude(long val) {
        long val2 = val;
        int[] m1 = this.mag;
        int len = m1.length;
        if (len > 2) {
            return 1;
        }
        if (val2 < 0) {
            val2 = -val2;
        }
        int highWord = (int) (val2 >>> 32);
        if (highWord != 0) {
            if (len < 2) {
                return -1;
            }
            int a = m1[0];
            if (a != highWord) {
                return (((long) a) & LONG_MASK) < (LONG_MASK & ((long) highWord)) ? -1 : 1;
            }
            int a2 = m1[1];
            int b = (int) val2;
            if (a2 != b) {
                return (((long) a2) & LONG_MASK) < (LONG_MASK & ((long) b)) ? -1 : 1;
            }
            return 0;
        }
        if (len < 1) {
            return -1;
        }
        if (len > 1) {
            return 1;
        }
        int a3 = m1[0];
        int b2 = (int) val2;
        if (a3 != b2) {
            return (((long) a3) & LONG_MASK) < (((long) b2) & LONG_MASK) ? -1 : 1;
        }
        return 0;
    }

    public boolean equals(Object x) {
        if (x == this) {
            return true;
        }
        if (!(x instanceof BigInteger)) {
            return $assertionsDisabled;
        }
        BigInteger xInt = (BigInteger) x;
        if (xInt.signum != this.signum) {
            return $assertionsDisabled;
        }
        int[] m = this.mag;
        int len = m.length;
        int[] xm = xInt.mag;
        if (len != xm.length) {
            return $assertionsDisabled;
        }
        for (int i = 0; i < len; i++) {
            if (xm[i] != m[i]) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    public BigInteger min(BigInteger val) {
        return compareTo(val) < 0 ? this : val;
    }

    public BigInteger max(BigInteger val) {
        return compareTo(val) > 0 ? this : val;
    }

    public int hashCode() {
        int hashCode = 0;
        for (int i = 0; i < this.mag.length; i++) {
            hashCode = (int) ((hashCode * 31) + (this.mag[i] & LONG_MASK));
        }
        int i2 = this.signum;
        return i2 * hashCode;
    }

    public String toString(int radix) {
        if (this.signum == 0) {
            return "0";
        }
        if (radix < 2 || radix > 36) {
            radix = 10;
        }
        BigInteger abs = abs();
        int b = abs.bitLength();
        int numChars = ((int) (Math.floor((b * LOG_TWO) / logCache[radix]) + 1.0d)) + (this.signum < 0 ? 1 : 0);
        StringBuilder sb = new StringBuilder(numChars);
        if (this.signum < 0) {
            sb.append('-');
        }
        toString(abs, sb, radix, 0);
        return sb.toString();
    }

    private static void padWithZeros(StringBuilder buf, int numZeros) {
        while (numZeros >= NUM_ZEROS) {
            buf.append(ZEROS);
            numZeros -= NUM_ZEROS;
        }
        if (numZeros > 0) {
            buf.append((CharSequence) ZEROS, 0, numZeros);
        }
    }

    private void smallToString(int radix, StringBuilder buf, int digits) {
        if (this.signum == 0) {
            padWithZeros(buf, digits);
            return;
        }
        int maxNumDigitGroups = ((this.mag.length * 4) + 6) / 7;
        long[] digitGroups = new long[maxNumDigitGroups];
        BigInteger tmp = this;
        int numGroups = 0;
        while (tmp.signum != 0) {
            BigInteger d = longRadix[radix];
            MutableBigInteger q = new MutableBigInteger();
            MutableBigInteger a = new MutableBigInteger(tmp.mag);
            MutableBigInteger b = new MutableBigInteger(d.mag);
            MutableBigInteger r = a.divide(b, q);
            BigInteger q2 = q.toBigInteger(tmp.signum * d.signum);
            BigInteger r2 = r.toBigInteger(tmp.signum * d.signum);
            digitGroups[numGroups] = r2.longValue();
            tmp = q2;
            numGroups++;
        }
        String s = Long.toString(digitGroups[numGroups - 1], radix);
        padWithZeros(buf, digits - (s.length() + ((numGroups - 1) * digitsPerLong[radix])));
        buf.append(s);
        for (int i = numGroups - 2; i >= 0; i--) {
            String s2 = Long.toString(digitGroups[i], radix);
            int numLeadingZeros = digitsPerLong[radix] - s2.length();
            if (numLeadingZeros != 0) {
                buf.append((CharSequence) ZEROS, 0, numLeadingZeros);
            }
            buf.append(s2);
        }
    }

    private static void toString(BigInteger u, StringBuilder sb, int radix, int digits) {
        if (u.mag.length <= 20) {
            u.smallToString(radix, sb, digits);
            return;
        }
        int b = u.bitLength();
        int n = (int) Math.round((Math.log((b * LOG_TWO) / logCache[radix]) / LOG_TWO) - 1.0d);
        BigInteger v = getRadixConversionCache(radix, n);
        BigInteger[] results = u.divideAndRemainder(v);
        int expectedDigits = 1 << n;
        toString(results[0], sb, radix, digits - expectedDigits);
        toString(results[1], sb, radix, expectedDigits);
    }

    private static BigInteger getRadixConversionCache(int radix, int exponent) {
        BigInteger[] cacheLine = powerCache[radix];
        if (exponent < cacheLine.length) {
            return cacheLine[exponent];
        }
        int oldLength = cacheLine.length;
        BigInteger[] cacheLine2 = (BigInteger[]) Arrays.copyOf(cacheLine, exponent + 1);
        for (int i = oldLength; i <= exponent; i++) {
            cacheLine2[i] = cacheLine2[i - 1].pow(2);
        }
        BigInteger[][] pc = powerCache;
        if (exponent >= pc[radix].length) {
            BigInteger[][] pc2 = (BigInteger[][]) pc.clone();
            pc2[radix] = cacheLine2;
            powerCache = pc2;
        }
        return cacheLine2[exponent];
    }

    public String toString() {
        return toString(10);
    }

    public byte[] toByteArray() {
        int byteLen = (bitLength() / 8) + 1;
        byte[] byteArray = new byte[byteLen];
        int bytesCopied = 4;
        int nextInt = 0;
        int intIndex = 0;
        for (int i = byteLen - 1; i >= 0; i--) {
            if (bytesCopied == 4) {
                nextInt = getInt(intIndex);
                bytesCopied = 1;
                intIndex++;
            } else {
                nextInt >>>= 8;
                bytesCopied++;
            }
            byteArray[i] = (byte) nextInt;
        }
        return byteArray;
    }

    @Override // java.lang.Number
    public int intValue() {
        int result = getInt(0);
        return result;
    }

    @Override // java.lang.Number
    public long longValue() {
        long result = 0;
        for (int i = 1; i >= 0; i--) {
            result = (result << 32) + (getInt(i) & LONG_MASK);
        }
        return result;
    }

    @Override // java.lang.Number
    public float floatValue() {
        int twiceSignifFloor;
        if (this.signum == 0) {
            return 0.0f;
        }
        boolean increment = true;
        int exponent = (((this.mag.length - 1) << 5) + bitLengthForInt(this.mag[0])) - 1;
        if (exponent < 63) {
            return (float) longValue();
        }
        if (exponent > 127) {
            return this.signum > 0 ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
        int shift = exponent - 24;
        int nBits = shift & 31;
        int nBits2 = 32 - nBits;
        if (nBits == 0) {
            twiceSignifFloor = this.mag[0];
        } else {
            twiceSignifFloor = this.mag[0] >>> nBits;
            if (twiceSignifFloor == 0) {
                twiceSignifFloor = (this.mag[0] << nBits2) | (this.mag[1] >>> nBits);
            }
        }
        int signifFloor = (twiceSignifFloor >> 1) & FloatConsts.SIGNIF_BIT_MASK;
        if ((twiceSignifFloor & 1) == 0 || ((signifFloor & 1) == 0 && abs().getLowestSetBit() >= shift)) {
            increment = false;
        }
        int signifRounded = increment ? signifFloor + 1 : signifFloor;
        int bits = (exponent + 127) << 23;
        return Float.intBitsToFloat((bits + signifRounded) | (this.signum & Integer.MIN_VALUE));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        int highBits;
        int lowBits;
        if (this.signum != 0) {
            boolean increment = true;
            int exponent = (((this.mag.length - 1) << 5) + bitLengthForInt(this.mag[0])) - 1;
            if (exponent < 63) {
                return longValue();
            }
            if (exponent > 1023) {
                return this.signum > 0 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
            }
            int shift = exponent - 53;
            int nBits = shift & 31;
            int nBits2 = 32 - nBits;
            if (nBits == 0) {
                highBits = this.mag[0];
                lowBits = this.mag[1];
            } else {
                highBits = this.mag[0] >>> nBits;
                lowBits = (this.mag[0] << nBits2) | (this.mag[1] >>> nBits);
                if (highBits == 0) {
                    highBits = lowBits;
                    lowBits = (this.mag[1] << nBits2) | (this.mag[2] >>> nBits);
                }
            }
            long twiceSignifFloor = ((highBits & LONG_MASK) << 32) | (LONG_MASK & lowBits);
            long signifFloor = (twiceSignifFloor >> 1) & DoubleConsts.SIGNIF_BIT_MASK;
            if ((twiceSignifFloor & 1) == 0 || ((signifFloor & 1) == 0 && abs().getLowestSetBit() >= shift)) {
                increment = false;
            }
            long signifRounded = increment ? 1 + signifFloor : signifFloor;
            long bits = (exponent + 1023) << 52;
            return Double.longBitsToDouble((bits + signifRounded) | (this.signum & Long.MIN_VALUE));
        }
        return LOG_TWO;
    }

    private static int[] stripLeadingZeroInts(int[] val) {
        int vlen = val.length;
        int keep = 0;
        while (keep < vlen && val[keep] == 0) {
            keep++;
        }
        return Arrays.copyOfRange(val, keep, vlen);
    }

    private static int[] trustedStripLeadingZeroInts(int[] val) {
        int vlen = val.length;
        int keep = 0;
        while (keep < vlen && val[keep] == 0) {
            keep++;
        }
        return keep == 0 ? val : Arrays.copyOfRange(val, keep, vlen);
    }

    private static int[] stripLeadingZeroBytes(byte[] a, int off, int len) {
        int indexBound = off + len;
        int keep = off;
        while (keep < indexBound && a[keep] == 0) {
            keep++;
        }
        int intLength = ((indexBound - keep) + 3) >>> 2;
        int[] result = new int[intLength];
        int b = indexBound - 1;
        int i = intLength - 1;
        while (i >= 0) {
            int b2 = b - 1;
            result[i] = a[b] & 255;
            int bytesRemaining = (b2 - keep) + 1;
            int bytesToTransfer = Math.min(3, bytesRemaining);
            int j = 8;
            while (j <= (bytesToTransfer << 3)) {
                result[i] = ((a[b2] & 255) << j) | result[i];
                j += 8;
                b2--;
            }
            i--;
            b = b2;
        }
        return result;
    }

    private static int[] makePositive(byte[] a, int off, int len) {
        int indexBound = off + len;
        int keep = off;
        while (keep < indexBound && a[keep] == -1) {
            keep++;
        }
        int k = keep;
        while (k < indexBound && a[k] == 0) {
            k++;
        }
        int extraByte = k == indexBound ? 1 : 0;
        int intLength = (((indexBound - keep) + extraByte) + 3) >>> 2;
        int[] result = new int[intLength];
        int b = indexBound - 1;
        int i = intLength - 1;
        while (i >= 0) {
            int b2 = b - 1;
            result[i] = a[b] & 255;
            int numBytesToTransfer = Math.min(3, (b2 - keep) + 1);
            if (numBytesToTransfer < 0) {
                numBytesToTransfer = 0;
            }
            int j = 8;
            while (j <= numBytesToTransfer * 8) {
                result[i] = ((a[b2] & 255) << j) | result[i];
                j += 8;
                b2--;
            }
            int j2 = 3 - numBytesToTransfer;
            int mask = (-1) >>> (j2 * 8);
            result[i] = (~result[i]) & mask;
            i--;
            b = b2;
        }
        for (int i2 = result.length - 1; i2 >= 0; i2--) {
            result[i2] = (int) ((result[i2] & LONG_MASK) + 1);
            if (result[i2] != 0) {
                break;
            }
        }
        return result;
    }

    private static int[] makePositive(int[] a) {
        int keep = 0;
        while (keep < a.length && a[keep] == -1) {
            keep++;
        }
        int j = keep;
        while (j < a.length && a[j] == 0) {
            j++;
        }
        int extraInt = j == a.length ? 1 : 0;
        int[] result = new int[(a.length - keep) + extraInt];
        for (int i = keep; i < a.length; i++) {
            result[(i - keep) + extraInt] = ~a[i];
        }
        int i2 = result.length;
        int i3 = i2 - 1;
        while (true) {
            int i4 = result[i3] + 1;
            result[i3] = i4;
            if (i4 != 0) {
                return result;
            }
            i3--;
        }
    }

    private int intLength() {
        return (bitLength() >>> 5) + 1;
    }

    private int signBit() {
        return this.signum < 0 ? 1 : 0;
    }

    private int signInt() {
        return this.signum < 0 ? -1 : 0;
    }

    private int getInt(int n) {
        if (n < 0) {
            return 0;
        }
        if (n >= this.mag.length) {
            return signInt();
        }
        int magInt = this.mag[(this.mag.length - n) - 1];
        return this.signum >= 0 ? magInt : n <= firstNonzeroIntNum() ? -magInt : ~magInt;
    }

    private int firstNonzeroIntNum() {
        int fn = this.firstNonzeroIntNumPlusTwo - 2;
        if (fn == -2) {
            int mlen = this.mag.length;
            int i = mlen - 1;
            while (i >= 0 && this.mag[i] == 0) {
                i--;
            }
            int fn2 = (mlen - i) - 1;
            this.firstNonzeroIntNumPlusTwo = fn2 + 2;
            return fn2;
        }
        return fn;
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = s.readFields();
        int sign = fields.get("signum", -2);
        if (sign >= -1) {
            if (sign <= 1) {
                byte[] magnitude = (byte[]) ((byte[]) fields.get("magnitude", (Object) null)).clone();
                int[] mag = stripLeadingZeroBytes(magnitude, 0, magnitude.length);
                if ((mag.length == 0) != (sign == 0)) {
                    String message = "BigInteger: signum-magnitude mismatch";
                    if (fields.defaulted("magnitude")) {
                        message = "BigInteger: Magnitude not present in stream";
                    }
                    throw new StreamCorruptedException(message);
                }
                if (mag.length > MAX_MAG_LENGTH || (mag.length == MAX_MAG_LENGTH && mag[0] < 0)) {
                    throw new StreamCorruptedException("BigInteger: Out of the supported range");
                }
                UnsafeHolder.putSignAndMag(this, sign, mag);
                return;
            }
        }
        String message2 = "BigInteger: Invalid signum value";
        if (fields.defaulted("signum")) {
            message2 = "BigInteger: Signum not present in stream";
        }
        throw new StreamCorruptedException(message2);
    }

    private void readObjectNoData() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialized BigInteger objects need data");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class UnsafeHolder {
        private static final long magOffset;
        private static final long signumOffset;
        private static final Unsafe unsafe;

        private UnsafeHolder() {
        }

        static {
            try {
                unsafe = Unsafe.getUnsafe();
                signumOffset = unsafe.objectFieldOffset(BigInteger.class.getDeclaredField("signum"));
                magOffset = unsafe.objectFieldOffset(BigInteger.class.getDeclaredField("mag"));
            } catch (Exception ex) {
                throw new ExceptionInInitializerError(ex);
            }
        }

        static void putSignAndMag(BigInteger bi, int sign, int[] magnitude) {
            unsafe.putIntVolatile(bi, signumOffset, sign);
            unsafe.putObjectVolatile(bi, magOffset, magnitude);
        }
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        ObjectOutputStream.PutField fields = s.putFields();
        fields.put("signum", this.signum);
        fields.put("magnitude", magSerializedForm());
        s.writeFields();
    }

    private byte[] magSerializedForm() {
        int len = this.mag.length;
        int bitLen = len != 0 ? bitLengthForInt(this.mag[0]) + ((len - 1) << 5) : 0;
        int byteLen = (bitLen + 7) >>> 3;
        byte[] result = new byte[byteLen];
        int bytesCopied = 4;
        int nextInt = len - 1;
        int nextInt2 = 0;
        for (int i = byteLen - 1; i >= 0; i--) {
            if (bytesCopied == 4) {
                int intIndex = nextInt - 1;
                bytesCopied = 1;
                nextInt2 = this.mag[nextInt];
                nextInt = intIndex;
            } else {
                nextInt2 >>>= 8;
                bytesCopied++;
            }
            result[i] = (byte) nextInt2;
        }
        return result;
    }

    public long longValueExact() {
        if (this.mag.length <= 2 && bitLength() <= 63) {
            return longValue();
        }
        throw new ArithmeticException("BigInteger out of long range");
    }

    public int intValueExact() {
        if (this.mag.length <= 1 && bitLength() <= 31) {
            return intValue();
        }
        throw new ArithmeticException("BigInteger out of int range");
    }

    public short shortValueExact() {
        int value;
        if (this.mag.length <= 1 && bitLength() <= 31 && (value = intValue()) >= -32768 && value <= 32767) {
            return shortValue();
        }
        throw new ArithmeticException("BigInteger out of short range");
    }

    public byte byteValueExact() {
        int value;
        if (this.mag.length <= 1 && bitLength() <= 31 && (value = intValue()) >= -128 && value <= 127) {
            return byteValue();
        }
        throw new ArithmeticException("BigInteger out of byte range");
    }
}
