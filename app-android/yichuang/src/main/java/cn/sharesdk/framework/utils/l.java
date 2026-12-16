package cn.sharesdk.framework.utils;

/* compiled from: UnicodeEscaper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class l implements Escaper {

    /* compiled from: UnicodeEscaper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a extends ThreadLocal<char[]> {
        private a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[1024];
        }
    }

    public static final int b(CharSequence charSequence, int i, int i2) {
        if (i < i2) {
            char charAt = charSequence.charAt(i);
            int i3 = i + 1;
            if (charAt < 55296 || charAt > 57343) {
                return charAt;
            }
            if (charAt > 56319) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unexpected low surrogate character '");
                sb.append(charAt);
                sb.append("' with value ");
                sb.append((int) charAt);
                sb.append(" at index ");
                sb.append(i3 - 1);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == i2) {
                return -charAt;
            }
            char charAt2 = charSequence.charAt(i3);
            if (Character.isLowSurrogate(charAt2)) {
                return Character.toCodePoint(charAt, charAt2);
            }
            throw new IllegalArgumentException("Expected low surrogate but got char '" + charAt2 + "' with value " + ((int) charAt2) + " at index " + i3);
        }
        throw new IndexOutOfBoundsException("Index exceeds specified range");
    }

    public int a(CharSequence charSequence, int i, int i2) {
        while (i < i2) {
            int b = b(charSequence, i, i2);
            if (b < 0 || a(b) != null) {
                break;
            }
            i += Character.isSupplementaryCodePoint(b) ? 2 : 1;
        }
        return i;
    }

    public abstract char[] a(int i);

    @Override // cn.sharesdk.framework.utils.Escaper
    public String escape(String str) {
        int length = str.length();
        int a2 = a(str, 0, length);
        return a2 == length ? str : a(str, a2);
    }

    public final String a(String str, int i) {
        int length = str.length();
        char[] cArr = new a().get();
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int b = b(str, i, length);
            if (b >= 0) {
                char[] a2 = a(b);
                if (a2 != null) {
                    int i4 = i - i2;
                    int i5 = i3 + i4;
                    int length2 = a2.length + i5;
                    if (cArr.length < length2) {
                        cArr = a(cArr, i3, length2 + (length - i) + 32);
                    }
                    if (i4 > 0) {
                        str.getChars(i2, i, cArr, i3);
                        i3 = i5;
                    }
                    if (a2.length > 0) {
                        System.arraycopy(a2, 0, cArr, i3, a2.length);
                        i3 += a2.length;
                    }
                }
                i2 = (Character.isSupplementaryCodePoint(b) ? 2 : 1) + i;
                i = a(str, i2, length);
            } else {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
        }
        int i6 = length - i2;
        if (i6 > 0) {
            int i7 = i6 + i3;
            if (cArr.length < i7) {
                cArr = a(cArr, i3, i7);
            }
            str.getChars(i2, length, cArr, i3);
            i3 = i7;
        }
        return new String(cArr, 0, i3);
    }

    @Override // cn.sharesdk.framework.utils.Escaper
    public Appendable escape(final Appendable appendable) {
        e.a(appendable);
        return new Appendable() { // from class: cn.sharesdk.framework.utils.l.1
            public int a = -1;
            public char[] b = new char[2];

            private void a(char[] cArr, int i) {
                for (int i2 = 0; i2 < i; i2++) {
                    appendable.append(cArr[i2]);
                }
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence) {
                return append(charSequence, 0, charSequence.length());
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence, int i, int i2) {
                int i3;
                if (i < i2) {
                    if (this.a != -1) {
                        char charAt = charSequence.charAt(i);
                        int i4 = i + 1;
                        if (Character.isLowSurrogate(charAt)) {
                            char[] a2 = l.this.a(Character.toCodePoint((char) this.a, charAt));
                            if (a2 != null) {
                                a(a2, a2.length);
                                i = i4;
                            } else {
                                appendable.append((char) this.a);
                            }
                            this.a = -1;
                            i3 = i;
                            i = i4;
                        } else {
                            throw new IllegalArgumentException("Expected low surrogate character but got " + charAt);
                        }
                    } else {
                        i3 = i;
                    }
                    while (true) {
                        int a3 = l.this.a(charSequence, i, i2);
                        if (a3 > i3) {
                            appendable.append(charSequence, i3, a3);
                        }
                        if (a3 == i2) {
                            break;
                        }
                        int b = l.b(charSequence, a3, i2);
                        if (b < 0) {
                            this.a = -b;
                            break;
                        }
                        char[] a4 = l.this.a(b);
                        if (a4 != null) {
                            a(a4, a4.length);
                        } else {
                            a(this.b, Character.toChars(b, this.b, 0));
                        }
                        i3 = (Character.isSupplementaryCodePoint(b) ? 2 : 1) + a3;
                        i = i3;
                    }
                }
                return this;
            }

            @Override // java.lang.Appendable
            public Appendable append(char c2) {
                if (this.a != -1) {
                    if (Character.isLowSurrogate(c2)) {
                        char[] a2 = l.this.a(Character.toCodePoint((char) this.a, c2));
                        if (a2 != null) {
                            a(a2, a2.length);
                        } else {
                            appendable.append((char) this.a);
                            appendable.append(c2);
                        }
                        this.a = -1;
                    } else {
                        throw new IllegalArgumentException("Expected low surrogate character but got '" + c2 + "' with value " + ((int) c2));
                    }
                } else if (Character.isHighSurrogate(c2)) {
                    this.a = c2;
                } else if (!Character.isLowSurrogate(c2)) {
                    char[] a3 = l.this.a(c2);
                    if (a3 != null) {
                        a(a3, a3.length);
                    } else {
                        appendable.append(c2);
                    }
                } else {
                    throw new IllegalArgumentException("Unexpected low surrogate character '" + c2 + "' with value " + ((int) c2));
                }
                return this;
            }
        };
    }

    private static final char[] a(char[] cArr, int i, int i2) {
        char[] cArr2 = new char[i2];
        if (i > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i);
        }
        return cArr2;
    }
}
