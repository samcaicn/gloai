package glide.b_.a.u.k0;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonDataException;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.EOFException;
import java.util.Objects;
import okio.ByteString;
import p.c;
import p.e;

/* compiled from: JsonUtf8Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b extends JsonReader {
    public static final ByteString n = ByteString.encodeUtf8("'\\");
    public static final ByteString o = ByteString.encodeUtf8("\"\\");
    public static final ByteString p = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final ByteString q = ByteString.encodeUtf8("\n\r");
    public static final ByteString r = ByteString.encodeUtf8("*/");
    public final e h;
    public final c i;
    public int j = 0;
    public long k;
    public int l;

    @Nullable
    public String m;

    public b(e eVar) {
        Objects.requireNonNull(eVar, "source == null");
        this.h = eVar;
        this.i = eVar.getBuffer();
        V(6);
    }

    public void K() {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 4) {
            int i2 = ((JsonReader) this).a - 1;
            ((JsonReader) this).a = i2;
            int[] iArr = ((JsonReader) this).d;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.j = 0;
            return;
        }
        throw new JsonDataException("Expected END_ARRAY but was " + U() + " at path " + M());
    }

    public void L() {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 2) {
            int i2 = ((JsonReader) this).a - 1;
            ((JsonReader) this).a = i2;
            ((JsonReader) this).c[i2] = null;
            int[] iArr = ((JsonReader) this).d;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.j = 0;
            return;
        }
        throw new JsonDataException("Expected END_OBJECT but was " + U() + " at path " + M());
    }

    public boolean N() {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        return (i == 2 || i == 4 || i == 18) ? false : true;
    }

    public boolean O() {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 5) {
            this.j = 0;
            int[] iArr = ((JsonReader) this).d;
            int i2 = ((JsonReader) this).a - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (i == 6) {
            this.j = 0;
            int[] iArr2 = ((JsonReader) this).d;
            int i3 = ((JsonReader) this).a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + U() + " at path " + M());
    }

    public double P() {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 16) {
            this.j = 0;
            int[] iArr = ((JsonReader) this).d;
            int i2 = ((JsonReader) this).a - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.k;
        }
        if (i == 17) {
            this.m = this.i.g(this.l);
        } else if (i == 9) {
            this.m = g0(o);
        } else if (i == 8) {
            this.m = g0(n);
        } else if (i == 10) {
            this.m = h0();
        } else if (i != 11) {
            throw new JsonDataException("Expected a double but was " + U() + " at path " + M());
        }
        this.j = 11;
        try {
            double parseDouble = Double.parseDouble(this.m);
            if (!((JsonReader) this).e && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + parseDouble + " at path " + M());
            }
            this.m = null;
            this.j = 0;
            int[] iArr2 = ((JsonReader) this).d;
            int i3 = ((JsonReader) this).a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.m + " at path " + M());
        }
    }

    public int Q() {
        String g0;
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 16) {
            long j = this.k;
            int i2 = (int) j;
            if (j == i2) {
                this.j = 0;
                int[] iArr = ((JsonReader) this).d;
                int i3 = ((JsonReader) this).a - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new JsonDataException("Expected an int but was " + this.k + " at path " + M());
        }
        if (i == 17) {
            this.m = this.i.g(this.l);
        } else if (i == 9 || i == 8) {
            if (i == 9) {
                g0 = g0(o);
            } else {
                g0 = g0(n);
            }
            this.m = g0;
            try {
                int parseInt = Integer.parseInt(g0);
                this.j = 0;
                int[] iArr2 = ((JsonReader) this).d;
                int i4 = ((JsonReader) this).a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i != 11) {
            throw new JsonDataException("Expected an int but was " + U() + " at path " + M());
        }
        this.j = 11;
        try {
            double parseDouble = Double.parseDouble(this.m);
            int i5 = (int) parseDouble;
            if (i5 == parseDouble) {
                this.m = null;
                this.j = 0;
                int[] iArr3 = ((JsonReader) this).d;
                int i6 = ((JsonReader) this).a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new JsonDataException("Expected an int but was " + this.m + " at path " + M());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.m + " at path " + M());
        }
    }

    public String R() {
        String str;
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 14) {
            str = h0();
        } else if (i == 13) {
            str = g0(o);
        } else if (i == 12) {
            str = g0(n);
        } else if (i == 15) {
            str = this.m;
        } else {
            throw new JsonDataException("Expected a name but was " + U() + " at path " + M());
        }
        this.j = 0;
        ((JsonReader) this).c[((JsonReader) this).a - 1] = str;
        return str;
    }

    public String S() {
        String g;
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 10) {
            g = h0();
        } else if (i == 9) {
            g = g0(o);
        } else if (i == 8) {
            g = g0(n);
        } else if (i == 11) {
            g = this.m;
            this.m = null;
        } else if (i == 16) {
            g = Long.toString(this.k);
        } else if (i == 17) {
            g = this.i.g(this.l);
        } else {
            throw new JsonDataException("Expected a string but was " + U() + " at path " + M());
        }
        this.j = 0;
        int[] iArr = ((JsonReader) this).d;
        int i2 = ((JsonReader) this).a - 1;
        iArr[i2] = iArr[i2] + 1;
        return g;
    }

    public JsonReader.Token U() {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        switch (i) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public int W(JsonReader.a aVar) {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i < 12 || i > 15) {
            return -1;
        }
        if (i == 15) {
            return d0(this.m, aVar);
        }
        int J = this.h.J(aVar.b);
        if (J != -1) {
            this.j = 0;
            ((JsonReader) this).c[((JsonReader) this).a - 1] = aVar.a[J];
            return J;
        }
        String str = ((JsonReader) this).c[((JsonReader) this).a - 1];
        String R = R();
        int d0 = d0(R, aVar);
        if (d0 == -1) {
            this.j = 15;
            this.m = R;
            ((JsonReader) this).c[((JsonReader) this).a - 1] = str;
        }
        return d0;
    }

    public void X() {
        if (!((JsonReader) this).f) {
            int i = this.j;
            if (i == 0) {
                i = c0();
            }
            if (i == 14) {
                o0();
            } else if (i == 13) {
                l0(o);
            } else if (i == 12) {
                l0(n);
            } else if (i != 15) {
                throw new JsonDataException("Expected a name but was " + U() + " at path " + M());
            }
            this.j = 0;
            ((JsonReader) this).c[((JsonReader) this).a - 1] = "null";
            return;
        }
        throw new JsonDataException("Cannot skip unexpected " + U() + " at " + M());
    }

    public void Y() {
        if (!((JsonReader) this).f) {
            int i = 0;
            do {
                int i2 = this.j;
                if (i2 == 0) {
                    i2 = c0();
                }
                if (i2 == 3) {
                    V(1);
                } else if (i2 == 1) {
                    V(3);
                } else {
                    if (i2 == 4) {
                        i--;
                        if (i >= 0) {
                            ((JsonReader) this).a--;
                        } else {
                            throw new JsonDataException("Expected a value but was " + U() + " at path " + M());
                        }
                    } else if (i2 == 2) {
                        i--;
                        if (i >= 0) {
                            ((JsonReader) this).a--;
                        } else {
                            throw new JsonDataException("Expected a value but was " + U() + " at path " + M());
                        }
                    } else if (i2 == 14 || i2 == 10) {
                        o0();
                    } else if (i2 == 9 || i2 == 13) {
                        l0(o);
                    } else if (i2 == 8 || i2 == 12) {
                        l0(n);
                    } else if (i2 == 17) {
                        this.i.skip(this.l);
                    } else if (i2 == 18) {
                        throw new JsonDataException("Expected a value but was " + U() + " at path " + M());
                    }
                    this.j = 0;
                }
                i++;
                this.j = 0;
            } while (i != 0);
            int[] iArr = ((JsonReader) this).d;
            int i3 = ((JsonReader) this).a;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            ((JsonReader) this).c[i3 - 1] = "null";
            return;
        }
        throw new JsonDataException("Cannot skip unexpected " + U() + " at " + M());
    }

    public final void b0() {
        if (((JsonReader) this).e) {
            return;
        }
        a0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public void c() {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 3) {
            V(1);
            ((JsonReader) this).d[((JsonReader) this).a - 1] = 0;
            this.j = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + U() + " at path " + M());
        }
    }

    public final int c0() {
        int[] iArr = ((JsonReader) this).b;
        int i = ((JsonReader) this).a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int f0 = f0(true);
            this.i.readByte();
            if (f0 != 44) {
                if (f0 != 59) {
                    if (f0 == 93) {
                        this.j = 4;
                        return 4;
                    }
                    a0("Unterminated array");
                    throw null;
                }
                b0();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int f02 = f0(true);
                    this.i.readByte();
                    if (f02 != 44) {
                        if (f02 != 59) {
                            if (f02 == 125) {
                                this.j = 2;
                                return 2;
                            }
                            a0("Unterminated object");
                            throw null;
                        }
                        b0();
                    }
                }
                int f03 = f0(true);
                if (f03 == 34) {
                    this.i.readByte();
                    this.j = 13;
                    return 13;
                }
                if (f03 == 39) {
                    this.i.readByte();
                    b0();
                    this.j = 12;
                    return 12;
                }
                if (f03 != 125) {
                    b0();
                    if (e0((char) f03)) {
                        this.j = 14;
                        return 14;
                    }
                    a0("Expected name");
                    throw null;
                }
                if (i2 != 5) {
                    this.i.readByte();
                    this.j = 2;
                    return 2;
                }
                a0("Expected name");
                throw null;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int f04 = f0(true);
                this.i.readByte();
                if (f04 != 58) {
                    if (f04 == 61) {
                        b0();
                        if (this.h.x(1L) && this.i.N(0L) == 62) {
                            this.i.readByte();
                        }
                    } else {
                        a0("Expected ':'");
                        throw null;
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (f0(false) == -1) {
                    this.j = 18;
                    return 18;
                }
                b0();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int f05 = f0(true);
        if (f05 == 34) {
            this.i.readByte();
            this.j = 9;
            return 9;
        }
        if (f05 == 39) {
            b0();
            this.i.readByte();
            this.j = 8;
            return 8;
        }
        if (f05 != 44 && f05 != 59) {
            if (f05 == 91) {
                this.i.readByte();
                this.j = 3;
                return 3;
            }
            if (f05 != 93) {
                if (f05 != 123) {
                    int i0 = i0();
                    if (i0 != 0) {
                        return i0;
                    }
                    int j0 = j0();
                    if (j0 != 0) {
                        return j0;
                    }
                    if (e0(this.i.N(0L))) {
                        b0();
                        this.j = 10;
                        return 10;
                    }
                    a0("Expected value");
                    throw null;
                }
                this.i.readByte();
                this.j = 1;
                return 1;
            }
            if (i2 == 1) {
                this.i.readByte();
                this.j = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            a0("Unexpected value");
            throw null;
        }
        b0();
        this.j = 7;
        return 7;
    }

    public void close() {
        this.j = 0;
        ((JsonReader) this).b[0] = 8;
        ((JsonReader) this).a = 1;
        this.i.c();
        this.h.close();
    }

    public void d() {
        int i = this.j;
        if (i == 0) {
            i = c0();
        }
        if (i == 1) {
            V(3);
            this.j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + U() + " at path " + M());
    }

    public final int d0(String str, JsonReader.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.j = 0;
                ((JsonReader) this).c[((JsonReader) this).a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final boolean e0(int i) {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        b0();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        r6.i.skip(r3 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r1 != 47) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0076, code lost:
    
        if (r1 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0078, code lost:
    
        b0();
        n0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0039, code lost:
    
        if (r6.h.x(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003c, code lost:
    
        b0();
        r3 = r6.i.N(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0049, code lost:
    
        if (r3 == 42) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        r6.i.readByte();
        r6.i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        if (m0() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
    
        a0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x004b, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x004e, code lost:
    
        r6.i.readByte();
        r6.i.readByte();
        n0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x004d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x003b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int f0(boolean r7) {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = 0
        L2:
            p.e r2 = r6.h
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.x(r4)
            if (r2 == 0) goto L82
            p.c r2 = r6.i
            long r4 = (long) r1
            byte r1 = r2.N(r4)
            r2 = 10
            if (r1 == r2) goto L80
            r2 = 32
            if (r1 == r2) goto L80
            r2 = 13
            if (r1 == r2) goto L80
            r2 = 9
            if (r1 != r2) goto L25
            goto L80
        L25:
            p.c r2 = r6.i
            int r3 = r3 + (-1)
            long r3 = (long) r3
            r2.skip(r3)
            r2 = 47
            if (r1 != r2) goto L74
            p.e r3 = r6.h
            r4 = 2
            boolean r3 = r3.x(r4)
            if (r3 != 0) goto L3c
            return r1
        L3c:
            r6.b0()
            p.c r3 = r6.i
            r4 = 1
            byte r3 = r3.N(r4)
            r4 = 42
            if (r3 == r4) goto L5c
            if (r3 == r2) goto L4e
            return r1
        L4e:
            p.c r1 = r6.i
            r1.readByte()
            p.c r1 = r6.i
            r1.readByte()
            r6.n0()
            goto L1
        L5c:
            p.c r1 = r6.i
            r1.readByte()
            p.c r1 = r6.i
            r1.readByte()
            boolean r1 = r6.m0()
            if (r1 == 0) goto L6d
            goto L1
        L6d:
            java.lang.String r7 = "Unterminated comment"
            r6.a0(r7)
            r7 = 0
            throw r7
        L74:
            r2 = 35
            if (r1 != r2) goto L7f
            r6.b0()
            r6.n0()
            goto L1
        L7f:
            return r1
        L80:
            r1 = r3
            goto L2
        L82:
            if (r7 != 0) goto L86
            r7 = -1
            return r7
        L86:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.b_.a.u.k0.b.f0(boolean):int");
    }

    public final String g0(ByteString byteString) {
        StringBuilder sb = null;
        while (true) {
            long n2 = this.h.n(byteString);
            if (n2 != -1) {
                if (this.i.N(n2) != 92) {
                    if (sb == null) {
                        String g = this.i.g(n2);
                        this.i.readByte();
                        return g;
                    }
                    sb.append(this.i.g(n2));
                    this.i.readByte();
                    return sb.toString();
                }
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(this.i.g(n2));
                this.i.readByte();
                sb.append(k0());
            } else {
                a0("Unterminated string");
                throw null;
            }
        }
    }

    public final String h0() {
        long n2 = this.h.n(p);
        return n2 != -1 ? this.i.g(n2) : this.i.b0();
    }

    public final int i0() {
        int i;
        String str;
        String str2;
        byte N = this.i.N(0L);
        if (N == 116 || N == 84) {
            i = 5;
            str = "true";
            str2 = "TRUE";
        } else if (N == 102 || N == 70) {
            i = 6;
            str = "false";
            str2 = "FALSE";
        } else {
            if (N != 110 && N != 78) {
                return 0;
            }
            i = 7;
            str = "null";
            str2 = "NULL";
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.h.x(i3)) {
                return 0;
            }
            byte N2 = this.i.N(i2);
            if (N2 != str.charAt(i2) && N2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.h.x(length + 1) && e0(this.i.N(length))) {
            return 0;
        }
        this.i.skip(length);
        this.j = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0087, code lost:
    
        if (e0(r11) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
    
        if (r6 != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008b, code lost:
    
        if (r7 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0093, code lost:
    
        if (r10 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0097, code lost:
    
        if (r8 != 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0099, code lost:
    
        if (r10 != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x009b, code lost:
    
        if (r10 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x009e, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009f, code lost:
    
        r16.k = r8;
        r16.i.skip(r5);
        r16.j = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ab, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ac, code lost:
    
        if (r6 == 2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00af, code lost:
    
        if (r6 == 4) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b2, code lost:
    
        if (r6 != 7) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b5, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b7, code lost:
    
        r16.l = r5;
        r16.j = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bd, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00be, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int j0() {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.b_.a.u.k0.b.j0():int");
    }

    public final char k0() {
        int i;
        int i2;
        if (this.h.x(1L)) {
            byte readByte = this.i.readByte();
            if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
                return (char) readByte;
            }
            if (readByte == 98) {
                return '\b';
            }
            if (readByte == 102) {
                return '\f';
            }
            if (readByte == 110) {
                return '\n';
            }
            if (readByte == 114) {
                return '\r';
            }
            if (readByte == 116) {
                return '\t';
            }
            if (readByte != 117) {
                if (((JsonReader) this).e) {
                    return (char) readByte;
                }
                a0("Invalid escape sequence: \\" + ((char) readByte));
                throw null;
            }
            if (this.h.x(4L)) {
                char c2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    byte N = this.i.N(i3);
                    char c3 = (char) (c2 << 4);
                    if (N < 48 || N > 57) {
                        if (N >= 97 && N <= 102) {
                            i = N - 97;
                        } else {
                            if (N < 65 || N > 70) {
                                a0("\\u" + this.i.g(4L));
                                throw null;
                            }
                            i = N - 65;
                        }
                        i2 = i + 10;
                    } else {
                        i2 = N - 48;
                    }
                    c2 = (char) (c3 + i2);
                }
                this.i.skip(4L);
                return c2;
            }
            throw new EOFException("Unterminated escape sequence at path " + M());
        }
        a0("Unterminated escape sequence");
        throw null;
    }

    public final void l0(ByteString byteString) {
        while (true) {
            long n2 = this.h.n(byteString);
            if (n2 != -1) {
                if (this.i.N(n2) == 92) {
                    this.i.skip(n2 + 1);
                    k0();
                } else {
                    this.i.skip(n2 + 1);
                    return;
                }
            } else {
                a0("Unterminated string");
                throw null;
            }
        }
    }

    public final boolean m0() {
        long k = this.h.k(r);
        boolean z = k != -1;
        c cVar = this.i;
        cVar.skip(z ? k + r1.size() : cVar.e0());
        return z;
    }

    public final void n0() {
        long n2 = this.h.n(q);
        c cVar = this.i;
        cVar.skip(n2 != -1 ? n2 + 1 : cVar.e0());
    }

    public final void o0() {
        long n2 = this.h.n(p);
        c cVar = this.i;
        if (n2 == -1) {
            n2 = cVar.e0();
        }
        cVar.skip(n2);
    }

    public String toString() {
        return "JsonReader(" + this.h + ")";
    }
}
