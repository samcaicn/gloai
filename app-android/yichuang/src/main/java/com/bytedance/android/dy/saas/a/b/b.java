package com.bytedance.android.dy.saas.a.b;

import javax.security.auth.x500.X500Principal;

/* compiled from: DistinguishedNameParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private final String f1957a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1958b;

    /* renamed from: c, reason: collision with root package name */
    private int f1959c;
    private int d;
    private int e;
    private int f;
    private char[] g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f1957a = name;
        this.f1958b = name.length();
    }

    private String a() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        while (true) {
            i = this.f1959c;
            i2 = this.f1958b;
            if (i >= i2 || this.g[i] != ' ') {
                break;
            }
            this.f1959c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.d = i;
        this.f1959c = i + 1;
        while (true) {
            i3 = this.f1959c;
            i4 = this.f1958b;
            if (i3 >= i4) {
                break;
            }
            char[] cArr = this.g;
            if (cArr[i3] == '=' || cArr[i3] == ' ') {
                break;
            }
            this.f1959c = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f1957a);
        }
        this.e = i3;
        if (this.g[i3] == ' ') {
            while (true) {
                i5 = this.f1959c;
                i6 = this.f1958b;
                if (i5 >= i6) {
                    break;
                }
                char[] cArr2 = this.g;
                if (cArr2[i5] == '=' || cArr2[i5] != ' ') {
                    break;
                }
                this.f1959c = i5 + 1;
            }
            if (this.g[i5] != '=' || i5 == i6) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f1957a);
            }
        }
        this.f1959c++;
        while (true) {
            int i7 = this.f1959c;
            if (i7 >= this.f1958b || this.g[i7] != ' ') {
                break;
            }
            this.f1959c = i7 + 1;
        }
        int i8 = this.e;
        int i9 = this.d;
        if (i8 - i9 > 4) {
            char[] cArr3 = this.g;
            if (cArr3[i9 + 3] == '.' && ((cArr3[i9] == 'O' || cArr3[i9] == 'o') && ((cArr3[i9 + 1] == 'I' || cArr3[i9 + 1] == 'i') && (cArr3[i9 + 2] == 'D' || cArr3[i9 + 2] == 'd')))) {
                this.d = i9 + 4;
            }
        }
        char[] cArr4 = this.g;
        int i10 = this.d;
        return new String(cArr4, i10, this.e - i10);
    }

    private String b() {
        int i = this.f1959c + 1;
        this.f1959c = i;
        this.d = i;
        this.e = i;
        while (true) {
            int i2 = this.f1959c;
            if (i2 == this.f1958b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f1957a);
            }
            char[] cArr = this.g;
            if (cArr[i2] == '\"') {
                this.f1959c = i2 + 1;
                while (true) {
                    int i3 = this.f1959c;
                    if (i3 >= this.f1958b || this.g[i3] != ' ') {
                        break;
                    }
                    this.f1959c = i3 + 1;
                }
                char[] cArr2 = this.g;
                int i4 = this.d;
                return new String(cArr2, i4, this.e - i4);
            }
            if (cArr[i2] == '\\') {
                cArr[this.e] = e();
            } else {
                cArr[this.e] = cArr[i2];
            }
            this.f1959c++;
            this.e++;
        }
    }

    private String c() {
        int i;
        int i2 = this.f1959c;
        if (i2 + 4 >= this.f1958b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f1957a);
        }
        this.d = i2;
        this.f1959c = i2 + 1;
        while (true) {
            i = this.f1959c;
            if (i == this.f1958b) {
                break;
            }
            char[] cArr = this.g;
            if (cArr[i] == '+' || cArr[i] == ',' || cArr[i] == ';') {
                break;
            }
            if (cArr[i] == ' ') {
                this.e = i;
                this.f1959c = i + 1;
                while (true) {
                    int i3 = this.f1959c;
                    if (i3 >= this.f1958b || this.g[i3] != ' ') {
                        break;
                    }
                    this.f1959c = i3 + 1;
                }
            } else {
                if (cArr[i] >= 'A' && cArr[i] <= 'F') {
                    cArr[i] = (char) (cArr[i] + ' ');
                }
                this.f1959c = i + 1;
            }
        }
        this.e = i;
        int i4 = this.e;
        int i5 = this.d;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f1957a);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) a(i8);
            i8 += 2;
        }
        return new String(this.g, this.d, i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a3, code lost:
    
        return new java.lang.String(r1, r2, r8.f - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String d() {
        /*
            r8 = this;
            int r0 = r8.f1959c
            r8.d = r0
            r8.e = r0
        L6:
            int r0 = r8.f1959c
            int r1 = r8.f1958b
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.g
            int r2 = r8.d
            int r3 = r8.e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.g
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L60
            if (r2 == r5) goto L53
            r5 = 92
            if (r2 == r5) goto L40
            if (r2 == r4) goto L53
            if (r2 == r3) goto L53
            int r2 = r8.e
            int r3 = r2 + 1
            r8.e = r3
            char r3 = r1[r0]
            r1[r2] = r3
            int r0 = r0 + 1
            r8.f1959c = r0
            goto L6
        L40:
            int r0 = r8.e
            int r2 = r0 + 1
            r8.e = r2
            char r2 = r8.e()
            r1[r0] = r2
            int r0 = r8.f1959c
            int r0 = r0 + 1
            r8.f1959c = r0
            goto L6
        L53:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.g
            int r2 = r8.d
            int r3 = r8.e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L60:
            int r2 = r8.e
            r8.f = r2
            int r0 = r0 + 1
            r8.f1959c = r0
            int r0 = r2 + 1
            r8.e = r0
            r1[r2] = r6
        L6e:
            int r0 = r8.f1959c
            int r1 = r8.f1958b
            if (r0 >= r1) goto L87
            char[] r2 = r8.g
            char r7 = r2[r0]
            if (r7 != r6) goto L87
            int r1 = r8.e
            int r7 = r1 + 1
            r8.e = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.f1959c = r0
            goto L6e
        L87:
            if (r0 == r1) goto L97
            char[] r1 = r8.g
            char r2 = r1[r0]
            if (r2 == r3) goto L97
            char r2 = r1[r0]
            if (r2 == r4) goto L97
            char r0 = r1[r0]
            if (r0 != r5) goto L6
        L97:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.g
            int r2 = r8.d
            int r3 = r8.f
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.dy.saas.a.b.b.d():java.lang.String");
    }

    private char e() {
        int i = this.f1959c + 1;
        this.f1959c = i;
        if (i == this.f1958b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f1957a);
        }
        char[] cArr = this.g;
        char c2 = cArr[i];
        if (c2 != ' ' && c2 != '%' && c2 != '\\' && c2 != '_' && c2 != '\"' && c2 != '#') {
            switch (c2) {
                case '*':
                case '+':
                case ',':
                    break;
                default:
                    switch (c2) {
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            return f();
                    }
            }
        }
        return cArr[i];
    }

    private char f() {
        int i;
        int i2;
        int a2 = a(this.f1959c);
        this.f1959c++;
        if (a2 < 128) {
            return (char) a2;
        }
        if (a2 < 192 || a2 > 247) {
            return '?';
        }
        if (a2 <= 223) {
            i2 = a2 & 31;
            i = 1;
        } else if (a2 <= 239) {
            i = 2;
            i2 = a2 & 15;
        } else {
            i = 3;
            i2 = a2 & 7;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = this.f1959c + 1;
            this.f1959c = i4;
            if (i4 == this.f1958b || this.g[i4] != '\\') {
                return '?';
            }
            int i5 = i4 + 1;
            this.f1959c = i5;
            int a3 = a(i5);
            this.f1959c++;
            if ((a3 & 192) != 128) {
                return '?';
            }
            i2 = (i2 << 6) + (a3 & 63);
        }
        return (char) i2;
    }

    private int a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.f1958b) {
            throw new IllegalStateException("Malformed DN: " + this.f1957a);
        }
        char[] cArr = this.g;
        char c2 = cArr[i];
        if (c2 >= '0' && c2 <= '9') {
            i2 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i2 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f1957a);
            }
            i2 = c2 - '7';
        }
        char c3 = cArr[i4];
        if (c3 >= '0' && c3 <= '9') {
            i3 = c3 - '0';
        } else if (c3 >= 'a' && c3 <= 'f') {
            i3 = c3 - 'W';
        } else {
            if (c3 < 'A' || c3 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f1957a);
            }
            i3 = c3 - '7';
        }
        return (i2 << 4) + i3;
    }

    public String a(String str) {
        String b2;
        this.f1959c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.f1957a.toCharArray();
        String a2 = a();
        if (a2 == null) {
            return null;
        }
        do {
            int i = this.f1959c;
            if (i == this.f1958b) {
                return null;
            }
            char c2 = this.g[i];
            if (c2 == '\"') {
                b2 = b();
            } else if (c2 == '#') {
                b2 = c();
            } else {
                b2 = (c2 == '+' || c2 == ',' || c2 == ';') ? "" : d();
            }
            if (str.equalsIgnoreCase(a2)) {
                return b2;
            }
            int i2 = this.f1959c;
            if (i2 >= this.f1958b) {
                return null;
            }
            char[] cArr = this.g;
            if (cArr[i2] != ',' && cArr[i2] != ';' && cArr[i2] != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f1957a);
            }
            this.f1959c = i2 + 1;
            a2 = a();
        } while (a2 != null);
        throw new IllegalStateException("Malformed DN: " + this.f1957a);
    }
}
