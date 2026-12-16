package android.icu.math;

import java.io.Serializable;
import java.math.BigInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class BigDecimal extends Number implements Serializable, Comparable<BigDecimal> {
    private static final int MaxArg = 999999999;
    private static final int MaxExp = 999999999;
    private static final int MinArg = -999999999;
    private static final int MinExp = -999999999;
    public static final int ROUND_CEILING = 2;
    public static final int ROUND_DOWN = 1;
    public static final int ROUND_FLOOR = 3;
    public static final int ROUND_HALF_DOWN = 5;
    public static final int ROUND_HALF_EVEN = 6;
    public static final int ROUND_HALF_UP = 4;
    public static final int ROUND_UNNECESSARY = 7;
    public static final int ROUND_UP = 0;
    private static final byte isneg = -1;
    private static final byte ispos = 1;
    private static final byte iszero = 0;
    private static final long serialVersionUID = 8245355804974198832L;
    private int exp;
    private byte form;
    private byte ind;
    private byte[] mant;
    public static final BigDecimal ZERO = new BigDecimal(0L);
    public static final BigDecimal ONE = new BigDecimal(1L);
    public static final BigDecimal TEN = new BigDecimal(10);
    private static final MathContext plainMC = new MathContext(0, 0);
    private static byte[] bytecar = new byte[190];
    private static byte[] bytedig = diginit();

    public BigDecimal(java.math.BigDecimal bd) {
        this(bd.toString());
    }

    public BigDecimal(BigInteger bi) {
        this(bi.toString(10));
    }

    public BigDecimal(BigInteger bi, int scale) {
        this(bi.toString(10));
        if (scale < 0) {
            throw new NumberFormatException("Negative scale: " + scale);
        }
        this.exp = -scale;
    }

    public BigDecimal(char[] inchars) {
        this(inchars, 0, inchars.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x00c5, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x00be, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x00a5, code lost:
    
        r4 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x00ab, code lost:
    
        if (r23[r4] != '+') goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x00ad, code lost:
    
        r5 = r2 + 2;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x00b2, code lost:
    
        r4 = r2 + 1;
        r5 = r4;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0093, code lost:
    
        if ((r2 - r15) <= (r12 - 2)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        bad(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
    
        if (r23[r2 + 1] != '-') goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
    
        r5 = r2 + 2;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b6, code lost:
    
        r6 = r12 - (r5 - r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ba, code lost:
    
        if (r6 != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bc, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c1, code lost:
    
        if (r6 <= 9) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c7, code lost:
    
        if ((r1 | r11) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c9, code lost:
    
        bad(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cc, code lost:
    
        r1 = r6;
        r7 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ce, code lost:
    
        if (r1 <= 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d0, code lost:
    
        r8 = r23[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d2, code lost:
    
        if (r8 >= '0') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d4, code lost:
    
        bad(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d9, code lost:
    
        if (r8 <= '9') goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00df, code lost:
    
        if (android.icu.lang.UCharacter.isDigit(r8) != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e1, code lost:
    
        bad(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e4, code lost:
    
        r9 = android.icu.lang.UCharacter.digit(r8, 10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ea, code lost:
    
        if (r9 >= 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ec, code lost:
    
        bad(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f2, code lost:
    
        r22.exp = (r22.exp * 10) + r9;
        r1 = r1 - 1;
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f0, code lost:
    
        r9 = r8 - '0';
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ff, code lost:
    
        if (r4 == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0101, code lost:
    
        r22.exp = -r22.exp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0106, code lost:
    
        r17 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BigDecimal(char[] r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.math.BigDecimal.<init>(char[], int, int):void");
    }

    public BigDecimal(double num) {
        this(new java.math.BigDecimal(num).toString());
    }

    public BigDecimal(int num) {
        this.form = (byte) 0;
        if (num <= 9 && num >= -9) {
            if (num == 0) {
                this.mant = ZERO.mant;
                this.ind = (byte) 0;
                return;
            }
            if (num == 1) {
                this.mant = ONE.mant;
                this.ind = (byte) 1;
                return;
            }
            if (num == -1) {
                this.mant = ONE.mant;
                this.ind = (byte) -1;
                return;
            }
            this.mant = new byte[1];
            if (num > 0) {
                this.mant[0] = (byte) num;
                this.ind = (byte) 1;
                return;
            } else {
                this.mant[0] = (byte) (-num);
                this.ind = (byte) -1;
                return;
            }
        }
        if (num > 0) {
            this.ind = (byte) 1;
            num = -num;
        } else {
            this.ind = (byte) -1;
        }
        int mun = num;
        int i = 9;
        while (true) {
            mun /= 10;
            if (mun == 0) {
                break;
            } else {
                i--;
            }
        }
        this.mant = new byte[10 - i];
        int i2 = (10 - i) - 1;
        while (true) {
            this.mant[i2] = (byte) (-((byte) (num % 10)));
            num /= 10;
            if (num != 0) {
                i2--;
            } else {
                return;
            }
        }
    }

    public BigDecimal(long num) {
        this.form = (byte) 0;
        if (num > 0) {
            this.ind = (byte) 1;
            num = -num;
        } else if (num == 0) {
            this.ind = (byte) 0;
        } else {
            this.ind = (byte) -1;
        }
        long mun = num;
        int i = 18;
        while (true) {
            mun /= 10;
            if (mun == 0) {
                break;
            } else {
                i--;
            }
        }
        this.mant = new byte[19 - i];
        int i2 = (19 - i) - 1;
        while (true) {
            this.mant[i2] = (byte) (-((byte) (num % 10)));
            num /= 10;
            if (num != 0) {
                i2--;
            } else {
                return;
            }
        }
    }

    public BigDecimal(String string) {
        this(string.toCharArray(), 0, string.length());
    }

    private BigDecimal() {
        this.form = (byte) 0;
    }

    public BigDecimal abs() {
        return abs(plainMC);
    }

    public BigDecimal abs(MathContext set) {
        if (this.ind == -1) {
            return negate(set);
        }
        return plus(set);
    }

    public BigDecimal add(BigDecimal rhs) {
        return add(rhs, plainMC);
    }

    public BigDecimal add(BigDecimal rhs, MathContext set) {
        int newlen;
        int ia;
        byte ca;
        byte cb;
        BigDecimal rhs2 = rhs;
        if (set.lostDigits) {
            checkdigits(rhs2, set.digits);
        }
        BigDecimal lhs = this;
        if (lhs.ind == 0 && set.form != 0) {
            return rhs.plus(set);
        }
        if (rhs2.ind == 0 && set.form != 0) {
            return lhs.plus(set);
        }
        int reqdig = set.digits;
        if (reqdig > 0) {
            if (lhs.mant.length > reqdig) {
                lhs = clone(lhs).round(set);
            }
            if (rhs2.mant.length > reqdig) {
                rhs2 = clone(rhs).round(set);
            }
        }
        BigDecimal res = new BigDecimal();
        byte[] usel = lhs.mant;
        int usellen = lhs.mant.length;
        byte[] user = rhs2.mant;
        byte[] t = rhs2.mant;
        int userlen = t.length;
        int ia2 = lhs.exp;
        int ib = rhs2.exp;
        if (ia2 == ib) {
            res.exp = lhs.exp;
            newlen = 0;
        } else if (lhs.exp > rhs2.exp) {
            newlen = (lhs.exp + usellen) - rhs2.exp;
            if (newlen >= userlen + reqdig + 1 && reqdig > 0) {
                res.mant = usel;
                res.exp = lhs.exp;
                res.ind = lhs.ind;
                if (usellen < reqdig) {
                    res.mant = extend(lhs.mant, reqdig);
                    res.exp -= reqdig - usellen;
                }
                return res.finish(set, false);
            }
            res.exp = rhs2.exp;
            if (newlen > reqdig + 1 && reqdig > 0) {
                int tlen = (newlen - reqdig) - 1;
                userlen -= tlen;
                res.exp += tlen;
                newlen = reqdig + 1;
            }
            if (newlen > usellen) {
                usellen = newlen;
            }
        } else {
            newlen = (rhs2.exp + userlen) - lhs.exp;
            if (newlen >= usellen + reqdig + 1 && reqdig > 0) {
                res.mant = user;
                res.exp = rhs2.exp;
                res.ind = rhs2.ind;
                if (userlen < reqdig) {
                    res.mant = extend(rhs2.mant, reqdig);
                    res.exp -= reqdig - userlen;
                }
                return res.finish(set, false);
            }
            res.exp = lhs.exp;
            if (newlen > reqdig + 1 && reqdig > 0) {
                int tlen2 = (newlen - reqdig) - 1;
                usellen -= tlen2;
                res.exp += tlen2;
                newlen = reqdig + 1;
            }
            if (newlen > userlen) {
                userlen = newlen;
            }
        }
        if (lhs.ind == 0) {
            res.ind = (byte) 1;
        } else {
            res.ind = lhs.ind;
        }
        if ((lhs.ind == -1) == (rhs2.ind == -1)) {
            ia = 1;
        } else {
            ia = -1;
            if (rhs2.ind != 0) {
                if ((usellen < userlen) | (lhs.ind == 0)) {
                    usel = user;
                    user = usel;
                    int tlen3 = usellen;
                    usellen = userlen;
                    userlen = tlen3;
                    res.ind = (byte) (-res.ind);
                } else if (usellen <= userlen) {
                    int ea = usel.length - 1;
                    int mult = user.length;
                    int eb = mult - 1;
                    int ia3 = 0;
                    int ia4 = 0;
                    while (true) {
                        if (ia3 <= ea) {
                            ca = usel[ia3];
                        } else if (ia4 > eb) {
                            if (set.form == 0) {
                                ia = -1;
                            } else {
                                return ZERO;
                            }
                        } else {
                            ca = 0;
                        }
                        if (ia4 <= eb) {
                            cb = user[ia4];
                        } else {
                            cb = 0;
                        }
                        if (ca != cb) {
                            if (ca >= cb) {
                                ia = -1;
                            } else {
                                usel = user;
                                user = usel;
                                int tlen4 = usellen;
                                usellen = userlen;
                                userlen = tlen4;
                                int ea2 = res.ind;
                                res.ind = (byte) (-ea2);
                                ia = -1;
                            }
                        } else {
                            int ia5 = ea;
                            ia3++;
                            ia4++;
                            ea = ia5;
                        }
                    }
                }
            }
        }
        res.mant = byteaddsub(usel, usellen, user, userlen, ia, false);
        return res.finish(set, false);
    }

    @Override // java.lang.Comparable
    public int compareTo(BigDecimal rhs) {
        return compareTo(rhs, plainMC);
    }

    public int compareTo(BigDecimal rhs, MathContext set) {
        if (set.lostDigits) {
            checkdigits(rhs, set.digits);
        }
        if ((this.ind == rhs.ind) & (this.exp == rhs.exp)) {
            int thislength = this.mant.length;
            if (thislength < rhs.mant.length) {
                return (byte) (-this.ind);
            }
            if (thislength > rhs.mant.length) {
                return this.ind;
            }
            if ((thislength <= set.digits) | (set.digits == 0)) {
                int $6 = thislength;
                int i = 0;
                while ($6 > 0) {
                    if (this.mant[i] < rhs.mant[i]) {
                        return (byte) (-this.ind);
                    }
                    if (this.mant[i] <= rhs.mant[i]) {
                        $6--;
                        i++;
                    } else {
                        return this.ind;
                    }
                }
                return 0;
            }
        } else {
            if (this.ind < rhs.ind) {
                return -1;
            }
            if (this.ind > rhs.ind) {
                return 1;
            }
        }
        BigDecimal newrhs = clone(rhs);
        newrhs.ind = (byte) (-newrhs.ind);
        return add(newrhs, set).ind;
    }

    public BigDecimal divide(BigDecimal rhs) {
        return dodivide('D', rhs, plainMC, -1);
    }

    public BigDecimal divide(BigDecimal rhs, int round) {
        MathContext set = new MathContext(0, 0, false, round);
        return dodivide('D', rhs, set, -1);
    }

    public BigDecimal divide(BigDecimal rhs, int scale, int round) {
        if (scale < 0) {
            throw new ArithmeticException("Negative scale: " + scale);
        }
        MathContext set = new MathContext(0, 0, false, round);
        return dodivide('D', rhs, set, scale);
    }

    public BigDecimal divide(BigDecimal rhs, MathContext set) {
        return dodivide('D', rhs, set, -1);
    }

    public BigDecimal divideInteger(BigDecimal rhs) {
        return dodivide('I', rhs, plainMC, 0);
    }

    public BigDecimal divideInteger(BigDecimal rhs, MathContext set) {
        return dodivide('I', rhs, set, 0);
    }

    public BigDecimal max(BigDecimal rhs) {
        return max(rhs, plainMC);
    }

    public BigDecimal max(BigDecimal rhs, MathContext set) {
        if (compareTo(rhs, set) >= 0) {
            return plus(set);
        }
        return rhs.plus(set);
    }

    public BigDecimal min(BigDecimal rhs) {
        return min(rhs, plainMC);
    }

    public BigDecimal min(BigDecimal rhs, MathContext set) {
        if (compareTo(rhs, set) <= 0) {
            return plus(set);
        }
        return rhs.plus(set);
    }

    public BigDecimal multiply(BigDecimal rhs) {
        return multiply(rhs, plainMC);
    }

    public BigDecimal multiply(BigDecimal rhs, MathContext set) {
        byte[] multer;
        byte[] multand;
        int acclen;
        byte[] multer2;
        byte[] multand2;
        int acclen2;
        BigDecimal res;
        boolean z;
        BigDecimal rhs2 = rhs;
        if (set.lostDigits) {
            checkdigits(rhs2, set.digits);
        }
        BigDecimal lhs = this;
        int reqdig = set.digits;
        if (reqdig <= 0) {
            padding = lhs.exp > 0 ? 0 + lhs.exp : 0;
            if (rhs2.exp > 0) {
                padding += rhs2.exp;
            }
        } else {
            if (lhs.mant.length > reqdig) {
                lhs = clone(lhs).round(set);
            }
            if (rhs2.mant.length > reqdig) {
                rhs2 = clone(rhs).round(set);
            }
        }
        if (lhs.mant.length < rhs2.mant.length) {
            multer = lhs.mant;
            multand = rhs2.mant;
        } else {
            multer = rhs2.mant;
            multand = lhs.mant;
        }
        int multandlen = (multer.length + multand.length) - 1;
        boolean z2 = false;
        if (multer[0] * multand[0] > 9) {
            acclen = multandlen + 1;
        } else {
            acclen = multandlen;
        }
        BigDecimal res2 = new BigDecimal();
        byte[] acc = new byte[acclen];
        int $7 = multer.length;
        int n = 0;
        int multandlen2 = multandlen;
        int $72 = $7;
        byte[] acc2 = acc;
        while ($72 > 0) {
            byte mult = multer[n];
            if (mult == 0) {
                multer2 = multer;
                multand2 = multand;
                acclen2 = acclen;
                res = res2;
                z = z2;
            } else {
                int length = acc2.length;
                byte[] bArr = acc2;
                multer2 = multer;
                byte[] acc3 = multand;
                multand2 = multand;
                res = res2;
                acclen2 = acclen;
                z = z2;
                acc2 = byteaddsub(bArr, length, acc3, multandlen2, mult, true);
            }
            multandlen2--;
            $72--;
            n++;
            multer = multer2;
            res2 = res;
            z2 = z;
            multand = multand2;
            acclen = acclen2;
        }
        byte[] multer3 = acc2;
        BigDecimal res3 = res2;
        boolean z3 = z2;
        res3.ind = (byte) (lhs.ind * rhs2.ind);
        res3.exp = (lhs.exp + rhs2.exp) - padding;
        if (padding == 0) {
            res3.mant = multer3;
        } else {
            res3.mant = extend(multer3, multer3.length + padding);
        }
        return res3.finish(set, z3);
    }

    public BigDecimal negate() {
        return negate(plainMC);
    }

    public BigDecimal negate(MathContext set) {
        if (set.lostDigits) {
            checkdigits(null, set.digits);
        }
        BigDecimal res = clone(this);
        res.ind = (byte) (-res.ind);
        return res.finish(set, false);
    }

    public BigDecimal plus() {
        return plus(plainMC);
    }

    public BigDecimal plus(MathContext set) {
        if (set.lostDigits) {
            checkdigits(null, set.digits);
        }
        if (set.form == 0 && this.form == 0) {
            if (this.mant.length <= set.digits) {
                return this;
            }
            if (set.digits == 0) {
                return this;
            }
        }
        return clone(this).finish(set, false);
    }

    public BigDecimal pow(BigDecimal rhs) {
        return pow(rhs, plainMC);
    }

    public BigDecimal pow(BigDecimal rhs, MathContext set) {
        int workdigits;
        BigDecimal lhs;
        if (set.lostDigits) {
            checkdigits(rhs, set.digits);
        }
        int n = rhs.intcheck(-999999999, 999999999);
        BigDecimal lhs2 = this;
        int reqdig = set.digits;
        if (reqdig == 0) {
            if (rhs.ind == -1) {
                throw new ArithmeticException("Negative power: " + rhs.toString());
            }
            workdigits = 0;
            lhs = lhs2;
        } else {
            if (rhs.mant.length + rhs.exp > reqdig) {
                throw new ArithmeticException("Too many digits: " + rhs.toString());
            }
            if (lhs2.mant.length > reqdig) {
                lhs2 = clone(lhs2).round(set);
            }
            int L = rhs.mant.length + rhs.exp;
            int workdigits2 = reqdig + L + 1;
            workdigits = workdigits2;
            lhs = lhs2;
        }
        MathContext workset = new MathContext(workdigits, set.form, false, set.roundingMode);
        BigDecimal res = ONE;
        if (n == 0) {
            return res;
        }
        if (n < 0) {
            n = -n;
        }
        boolean seenbit = false;
        int i = 1;
        while (true) {
            n += n;
            if (n < 0) {
                seenbit = true;
                res = res.multiply(lhs, workset);
            }
            if (i == 31) {
                break;
            }
            if (seenbit) {
                res = res.multiply(res, workset);
            }
            i++;
        }
        if (rhs.ind < 0) {
            res = ONE.divide(res, workset);
        }
        return res.finish(set, true);
    }

    public BigDecimal remainder(BigDecimal rhs) {
        return dodivide('R', rhs, plainMC, -1);
    }

    public BigDecimal remainder(BigDecimal rhs, MathContext set) {
        return dodivide('R', rhs, set, -1);
    }

    public BigDecimal subtract(BigDecimal rhs) {
        return subtract(rhs, plainMC);
    }

    public BigDecimal subtract(BigDecimal rhs, MathContext set) {
        if (set.lostDigits) {
            checkdigits(rhs, set.digits);
        }
        BigDecimal newrhs = clone(rhs);
        newrhs.ind = (byte) (-newrhs.ind);
        return add(newrhs, set);
    }

    public byte byteValueExact() {
        int num = intValueExact();
        if ((num > 127) | (num < -128)) {
            throw new ArithmeticException("Conversion overflow: " + toString());
        }
        return (byte) num;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.valueOf(toString()).doubleValue();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BigDecimal)) {
            return false;
        }
        BigDecimal rhs = (BigDecimal) obj;
        if (this.ind != rhs.ind) {
            return false;
        }
        if ((this.mant.length == rhs.mant.length) & (this.exp == rhs.exp) & (this.form == rhs.form)) {
            int $8 = this.mant.length;
            int i = 0;
            while ($8 > 0) {
                if (this.mant[i] != rhs.mant[i]) {
                    return false;
                }
                $8--;
                i++;
            }
        } else {
            char[] lca = layout();
            char[] rca = rhs.layout();
            if (lca.length != rca.length) {
                return false;
            }
            int $9 = lca.length;
            int i2 = 0;
            while ($9 > 0) {
                if (lca[i2] != rca[i2]) {
                    return false;
                }
                $9--;
                i2++;
            }
        }
        return true;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.valueOf(toString()).floatValue();
    }

    public String format(int before, int after) {
        return format(before, after, -1, -1, 1, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String format(int r26, int r27, int r28, int r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.math.BigDecimal.format(int, int, int, int, int, int):java.lang.String");
    }

    public int hashCode() {
        return toString().hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        return toBigInteger().intValue();
    }

    public int intValueExact() {
        int useexp;
        if (this.ind == 0) {
            return 0;
        }
        int lodigit = this.mant.length - 1;
        if (this.exp < 0) {
            lodigit += this.exp;
            if (!allzero(this.mant, lodigit + 1)) {
                throw new ArithmeticException("Decimal part non-zero: " + toString());
            }
            if (lodigit < 0) {
                return 0;
            }
            useexp = 0;
        } else {
            if (this.exp + lodigit > 9) {
                throw new ArithmeticException("Conversion overflow: " + toString());
            }
            useexp = this.exp;
        }
        int result = 0;
        int $16 = lodigit + useexp;
        for (int i = 0; i <= $16; i++) {
            result *= 10;
            if (i <= lodigit) {
                result += this.mant[i];
            }
        }
        int $162 = lodigit + useexp;
        if ($162 == 9) {
            int topdig = result / 1000000000;
            if (topdig != this.mant[0]) {
                if (result == Integer.MIN_VALUE && this.ind == -1 && this.mant[0] == 2) {
                    return result;
                }
                throw new ArithmeticException("Conversion overflow: " + toString());
            }
        }
        if (this.ind == 1) {
            return result;
        }
        return -result;
    }

    @Override // java.lang.Number
    public long longValue() {
        return toBigInteger().longValue();
    }

    public long longValueExact() {
        int useexp;
        int cstart;
        if (this.ind == 0) {
            return 0L;
        }
        int lodigit = this.mant.length - 1;
        if (this.exp < 0) {
            lodigit += this.exp;
            if (lodigit < 0) {
                cstart = 0;
            } else {
                cstart = lodigit + 1;
            }
            if (!allzero(this.mant, cstart)) {
                throw new ArithmeticException("Decimal part non-zero: " + toString());
            }
            if (lodigit < 0) {
                return 0L;
            }
            useexp = 0;
        } else {
            if (this.exp + this.mant.length > 18) {
                throw new ArithmeticException("Conversion overflow: " + toString());
            }
            useexp = this.exp;
        }
        long result = 0;
        int $17 = lodigit + useexp;
        for (int i = 0; i <= $17; i++) {
            result *= 10;
            if (i <= lodigit) {
                result += this.mant[i];
            }
        }
        int $172 = lodigit + useexp;
        if ($172 == 18) {
            long topdig = result / 1000000000000000000L;
            if (topdig != this.mant[0]) {
                if (result == Long.MIN_VALUE && this.ind == -1 && this.mant[0] == 9) {
                    return result;
                }
                throw new ArithmeticException("Conversion overflow: " + toString());
            }
        }
        if (this.ind == 1) {
            return result;
        }
        return -result;
    }

    public BigDecimal movePointLeft(int n) {
        BigDecimal res = clone(this);
        res.exp -= n;
        return res.finish(plainMC, false);
    }

    public BigDecimal movePointRight(int n) {
        BigDecimal res = clone(this);
        res.exp += n;
        return res.finish(plainMC, false);
    }

    public int scale() {
        if (this.exp >= 0) {
            return 0;
        }
        return -this.exp;
    }

    public BigDecimal setScale(int scale) {
        return setScale(scale, 7);
    }

    public BigDecimal setScale(int scale, int round) {
        int padding;
        int ourscale = scale();
        if (ourscale == scale && this.form == 0) {
            return this;
        }
        BigDecimal res = clone(this);
        if (ourscale <= scale) {
            if (ourscale == 0) {
                padding = res.exp + scale;
            } else {
                padding = scale - ourscale;
            }
            res.mant = extend(res.mant, res.mant.length + padding);
            res.exp = -scale;
        } else {
            if (scale < 0) {
                throw new ArithmeticException("Negative scale: " + scale);
            }
            int newlen = res.mant.length - (ourscale - scale);
            res = res.round(newlen, round);
            if (res.exp != (-scale)) {
                res.mant = extend(res.mant, res.mant.length + 1);
                res.exp--;
            }
        }
        res.form = (byte) 0;
        return res;
    }

    public short shortValueExact() {
        int num = intValueExact();
        if ((num > 32767) | (num < -32768)) {
            throw new ArithmeticException("Conversion overflow: " + toString());
        }
        return (short) num;
    }

    public int signum() {
        return this.ind;
    }

    public java.math.BigDecimal toBigDecimal() {
        return new java.math.BigDecimal(unscaledValue(), scale());
    }

    public BigInteger toBigInteger() {
        BigDecimal res;
        if ((this.exp >= 0) & (this.form == 0)) {
            res = this;
        } else if (this.exp >= 0) {
            res = clone(this);
            res.form = (byte) 0;
        } else if ((-this.exp) >= this.mant.length) {
            res = ZERO;
        } else {
            res = clone(this);
            int newlen = res.mant.length + res.exp;
            byte[] newmant = new byte[newlen];
            System.arraycopy(res.mant, 0, newmant, 0, newlen);
            res.mant = newmant;
            res.form = (byte) 0;
            res.exp = 0;
        }
        return new BigInteger(new String(res.layout()));
    }

    public BigInteger toBigIntegerExact() {
        if (this.exp < 0 && !allzero(this.mant, this.mant.length + this.exp)) {
            throw new ArithmeticException("Decimal part non-zero: " + toString());
        }
        return toBigInteger();
    }

    public char[] toCharArray() {
        return layout();
    }

    public String toString() {
        return new String(layout());
    }

    public BigInteger unscaledValue() {
        BigDecimal res;
        if (this.exp >= 0) {
            res = this;
        } else {
            res = clone(this);
            res.exp = 0;
        }
        return res.toBigInteger();
    }

    public static BigDecimal valueOf(double dub) {
        return new BigDecimal(Double.toString(dub));
    }

    public static BigDecimal valueOf(long lint) {
        return valueOf(lint, 0);
    }

    public static BigDecimal valueOf(long lint, int scale) {
        BigDecimal res;
        if (lint == 0) {
            res = ZERO;
        } else if (lint == 1) {
            res = ONE;
        } else if (lint == 10) {
            res = TEN;
        } else {
            res = new BigDecimal(lint);
        }
        if (scale == 0) {
            return res;
        }
        if (scale < 0) {
            throw new NumberFormatException("Negative scale: " + scale);
        }
        BigDecimal res2 = clone(res);
        res2.exp = -scale;
        return res2;
    }

    private char[] layout() {
        char csign;
        char[] cmant = new char[this.mant.length];
        int $18 = this.mant.length;
        int i = 0;
        while ($18 > 0) {
            cmant[i] = (char) (this.mant[i] + 48);
            $18--;
            i++;
        }
        int $182 = this.form;
        if ($182 != 0) {
            StringBuilder sb = new StringBuilder(cmant.length + 15);
            if (this.ind == -1) {
                sb.append('-');
            }
            int euse = (this.exp + cmant.length) - 1;
            if (this.form == 1) {
                sb.append(cmant[0]);
                if (cmant.length > 1) {
                    sb.append('.').append(cmant, 1, cmant.length - 1);
                }
            } else {
                int sig = euse % 3;
                if (sig < 0) {
                    sig += 3;
                }
                euse -= sig;
                int sig2 = sig + 1;
                if (sig2 >= cmant.length) {
                    sb.append(cmant, 0, cmant.length);
                    for (int $19 = sig2 - cmant.length; $19 > 0; $19--) {
                        sb.append('0');
                    }
                } else {
                    sb.append(cmant, 0, sig2).append('.').append(cmant, sig2, cmant.length - sig2);
                }
            }
            if (euse != 0) {
                if (euse < 0) {
                    euse = -euse;
                    csign = '-';
                } else {
                    csign = '+';
                }
                sb.append('E').append(csign).append(euse);
            }
            char[] rec = new char[sb.length()];
            int srcEnd = sb.length();
            if (srcEnd != 0) {
                sb.getChars(0, srcEnd, rec, 0);
            }
            return rec;
        }
        if (this.exp == 0) {
            if (this.ind >= 0) {
                return cmant;
            }
            char[] rec2 = new char[cmant.length + 1];
            rec2[0] = '-';
            System.arraycopy(cmant, 0, rec2, 1, cmant.length);
            return rec2;
        }
        int needsign = this.ind == -1 ? 1 : 0;
        int mag = this.exp + cmant.length;
        if (mag < 1) {
            int len = (needsign + 2) - this.exp;
            char[] rec3 = new char[len];
            if (needsign != 0) {
                rec3[0] = '-';
            }
            rec3[needsign] = '0';
            rec3[needsign + 1] = '.';
            int $20 = -mag;
            int i2 = needsign + 2;
            while ($20 > 0) {
                rec3[i2] = '0';
                $20--;
                i2++;
            }
            int $202 = needsign + 2;
            System.arraycopy(cmant, 0, rec3, $202 - mag, cmant.length);
            return rec3;
        }
        int len2 = cmant.length;
        if (mag > len2) {
            int len3 = needsign + mag;
            char[] rec4 = new char[len3];
            if (needsign != 0) {
                rec4[0] = '-';
            }
            System.arraycopy(cmant, 0, rec4, needsign, cmant.length);
            int $21 = mag - cmant.length;
            int i3 = cmant.length + needsign;
            while ($21 > 0) {
                rec4[i3] = '0';
                $21--;
                i3++;
            }
            return rec4;
        }
        int len4 = needsign + 1 + cmant.length;
        char[] rec5 = new char[len4];
        if (needsign != 0) {
            rec5[0] = '-';
        }
        System.arraycopy(cmant, 0, rec5, needsign, mag);
        rec5[needsign + mag] = '.';
        System.arraycopy(cmant, mag, rec5, needsign + mag + 1, cmant.length - mag);
        return rec5;
    }

    private int intcheck(int min, int max) {
        int i = intValueExact();
        if ((i > max) | (i < min)) {
            throw new ArithmeticException("Conversion overflow: " + i);
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0191, code lost:
    
        r13 = r23;
     */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.icu.math.BigDecimal dodivide(char r41, android.icu.math.BigDecimal r42, android.icu.math.MathContext r43, int r44) {
        /*
            Method dump skipped, instructions count: 902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.math.BigDecimal.dodivide(char, android.icu.math.BigDecimal, android.icu.math.MathContext, int):android.icu.math.BigDecimal");
    }

    private void bad(char[] s) {
        throw new NumberFormatException("Not a number: " + String.valueOf(s));
    }

    private void badarg(String name, int pos, String value) {
        throw new IllegalArgumentException("Bad argument " + pos + " to " + name + ": " + value);
    }

    private static final byte[] extend(byte[] inarr, int newlen) {
        if (inarr.length == newlen) {
            return inarr;
        }
        byte[] newarr = new byte[newlen];
        System.arraycopy(inarr, 0, newarr, 0, inarr.length);
        return newarr;
    }

    private static final byte[] byteaddsub(byte[] a, int avlen, byte[] b, int bvlen, int m, boolean reuse) {
        byte[] newarr;
        int alength = a.length;
        int blength = b.length;
        int ap = avlen - 1;
        int bp = bvlen - 1;
        int maxarr = bp;
        if (maxarr < ap) {
            maxarr = ap;
        }
        byte[] reb = null;
        if (reuse && maxarr + 1 == alength) {
            reb = a;
        }
        if (reb == null) {
            reb = new byte[maxarr + 1];
        }
        boolean quickm = false;
        if (m == 1) {
            quickm = true;
        } else if (m == -1) {
            quickm = true;
        }
        int i = 0;
        for (int op = maxarr; op >= 0; op--) {
            if (ap >= 0) {
                if (ap < alength) {
                    i += a[ap];
                }
                ap--;
            }
            if (bp >= 0) {
                if (bp < blength) {
                    if (quickm) {
                        if (m > 0) {
                            i += b[bp];
                        } else {
                            i -= b[bp];
                        }
                    } else {
                        i += b[bp] * m;
                    }
                }
                bp--;
            }
            if (i < 10 && i >= 0) {
                reb[op] = (byte) i;
                i = 0;
            } else {
                int dp90 = i + 90;
                reb[op] = bytedig[dp90];
                i = bytecar[dp90];
            }
        }
        if (i == 0) {
            return reb;
        }
        byte[] newarr2 = null;
        if (reuse && maxarr + 2 == a.length) {
            newarr2 = a;
        }
        if (newarr2 != null) {
            newarr = newarr2;
        } else {
            newarr = new byte[maxarr + 2];
        }
        newarr[0] = (byte) i;
        if (maxarr < 10) {
            int $24 = maxarr + 1;
            int i2 = 0;
            while ($24 > 0) {
                newarr[i2 + 1] = reb[i2];
                $24--;
                i2++;
            }
        } else {
            System.arraycopy(reb, 0, newarr, 1, maxarr + 1);
        }
        return newarr;
    }

    private static final byte[] diginit() {
        byte[] work = new byte[190];
        for (int op = 0; op <= 189; op++) {
            int digit = op - 90;
            if (digit >= 0) {
                work[op] = (byte) (digit % 10);
                bytecar[op] = (byte) (digit / 10);
            } else {
                work[op] = (byte) ((digit + 100) % 10);
                bytecar[op] = (byte) ((r1 / 10) - 10);
            }
        }
        return work;
    }

    private static final BigDecimal clone(BigDecimal dec) {
        BigDecimal copy = new BigDecimal();
        copy.ind = dec.ind;
        copy.exp = dec.exp;
        copy.form = dec.form;
        copy.mant = dec.mant;
        return copy;
    }

    private void checkdigits(BigDecimal rhs, int dig) {
        if (dig == 0) {
            return;
        }
        if (this.mant.length > dig && !allzero(this.mant, dig)) {
            throw new ArithmeticException("Too many digits: " + toString());
        }
        if (rhs != null && rhs.mant.length > dig && !allzero(rhs.mant, dig)) {
            throw new ArithmeticException("Too many digits: " + rhs.toString());
        }
    }

    private BigDecimal round(MathContext set) {
        return round(set.digits, set.roundingMode);
    }

    private BigDecimal round(int len, int mode) {
        boolean reuse;
        byte first;
        int increment;
        int adjust = this.mant.length - len;
        if (adjust <= 0) {
            return this;
        }
        this.exp += adjust;
        int sign = this.ind;
        byte[] oldmant = this.mant;
        if (len > 0) {
            this.mant = new byte[len];
            System.arraycopy(oldmant, 0, this.mant, 0, len);
            reuse = true;
            first = oldmant[len];
        } else {
            this.mant = ZERO.mant;
            this.ind = (byte) 0;
            reuse = false;
            if (len == 0) {
                first = oldmant[0];
            } else {
                first = 0;
            }
        }
        int increment2 = 0;
        if (mode == 4) {
            if (first >= 5) {
                increment2 = sign;
            }
        } else if (mode == 7) {
            if (!allzero(oldmant, len)) {
                throw new ArithmeticException("Rounding necessary");
            }
        } else if (mode == 5) {
            if (first > 5) {
                increment2 = sign;
            } else if (first == 5 && !allzero(oldmant, len + 1)) {
                increment2 = sign;
            }
        } else if (mode == 6) {
            if (first > 5) {
                increment2 = sign;
            } else if (first == 5) {
                if (allzero(oldmant, len + 1)) {
                    if (this.mant[this.mant.length - 1] % 2 != 0) {
                        increment2 = sign;
                    }
                } else {
                    increment2 = sign;
                }
            }
        } else if (mode != 1) {
            if (mode == 0) {
                if (!allzero(oldmant, len)) {
                    increment2 = sign;
                }
            } else if (mode == 2) {
                if (sign > 0 && !allzero(oldmant, len)) {
                    increment2 = sign;
                }
            } else if (mode == 3) {
                if (sign < 0 && !allzero(oldmant, len)) {
                    increment2 = sign;
                }
            } else {
                throw new IllegalArgumentException("Bad round value: " + mode);
            }
        }
        if (increment2 != 0) {
            if (this.ind == 0) {
                this.mant = ONE.mant;
                this.ind = (byte) increment2;
            } else {
                if (this.ind != -1) {
                    increment = increment2;
                } else {
                    increment = -increment2;
                }
                byte[] newmant = byteaddsub(this.mant, this.mant.length, ONE.mant, 1, increment, reuse);
                if (newmant.length > this.mant.length) {
                    this.exp++;
                    System.arraycopy(newmant, 0, this.mant, 0, this.mant.length);
                } else {
                    this.mant = newmant;
                }
            }
        }
        if (this.exp <= 999999999) {
            return this;
        }
        throw new ArithmeticException("Exponent Overflow: " + this.exp);
    }

    private static final boolean allzero(byte[] array, int start) {
        if (start < 0) {
            start = 0;
        }
        int $25 = array.length - 1;
        for (int i = start; i <= $25; i++) {
            if (array[i] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a8, code lost:
    
        if (r10 <= 999999999) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.icu.math.BigDecimal finish(android.icu.math.MathContext r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.math.BigDecimal.finish(android.icu.math.MathContext, boolean):android.icu.math.BigDecimal");
    }
}
