package com.ss.android.a.a.e_;

/* compiled from: CharArrayBuffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    private char[] a;
    private int b;

    public b(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Buffer capacity may not be negative");
        }
        this.a = new char[i];
    }

    private void c(int i) {
        char[] cArr = new char[Math.max(this.a.length << 1, i)];
        System.arraycopy(this.a, 0, cArr, 0, this.b);
        this.a = cArr;
    }

    public void a(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i = this.b + length;
        if (i > this.a.length) {
            c(i);
        }
        str.getChars(0, length, this.a, this.b);
        this.b = i;
    }

    public void a(char c) {
        int i = this.b + 1;
        if (i > this.a.length) {
            c(i);
        }
        this.a[this.b] = c;
        this.b = i;
    }

    public void a(Object obj) {
        a(String.valueOf(obj));
    }

    public void a() {
        this.b = 0;
    }

    public char a(int i) {
        return this.a[i];
    }

    public void b(int i) {
        int length = this.a.length;
        int i2 = this.b;
        if (i > length - i2) {
            c(i2 + i);
        }
    }

    public String a(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 > this.b) {
            throw new IndexOutOfBoundsException();
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException();
        }
        return new String(this.a, i, i2 - i);
    }

    public String b(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 > this.b) {
            throw new IndexOutOfBoundsException();
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException();
        }
        while (i < i2 && com.ss.android.a.a.d.a_.a(this.a[i])) {
            i++;
        }
        while (i2 > i && com.ss.android.a.a.d.a_.a(this.a[i2 - 1])) {
            i2--;
        }
        return new String(this.a, i, i2 - i);
    }

    public String toString() {
        return new String(this.a, 0, this.b);
    }
}
