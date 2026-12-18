package glide.a0.a.w.a;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.logging.Logger;
import jxl.biff.BaseCompoundFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f55f = Logger.getLogger(a.class.getName());
    public final byte[] a;
    public final h b;
    public final g c;
    public final e d;
    public C0016a e;

    /* renamed from: glide.a0.a.w.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class C0016a {
        public final short a;
        public final int b;
        public final int c;
        public final int d;

        public C0016a(short s2, int i2, int i3, int i4) {
            this.a = s2;
            this.b = i2;
            this.c = i4;
            this.d = i4 + i3;
        }

        public static C0016a a(g gVar, e eVar) {
            int c = eVar.c();
            try {
                return new C0016a(gVar.readShort(), gVar.readShort(), gVar.readInt(), c);
            } catch (EOFException unused) {
                return new C0016a((short) -1, 0, 0, eVar.c());
            }
        }
    }

    public a(byte[] bArr, h hVar) {
        e eVar = new e(new ByteArrayInputStream(bArr));
        this.d = eVar;
        this.c = new g(new i(eVar));
        this.a = bArr;
        this.b = hVar;
    }

    public final String a(int i2) {
        int i3;
        short s2;
        StringBuilder sb = new StringBuilder(16);
        while (true) {
            i3 = i2 - 1;
            if (i2 == 0 || this.c.readByte() == 0) {
                break;
            }
            sb.append((char) s2);
            i2 = i3;
        }
        this.c.skipBytes(i3);
        return sb.toString();
    }

    public final void b() {
        l();
        d(2);
        int readInt = this.c.readInt();
        l.a(this.c);
        l();
        for (int i2 = 0; i2 < readInt; i2++) {
            d(BaseCompoundFile.BIG_BLOCK_SIZE);
            this.c.readInt();
            this.c.skipBytes(256);
            this.c.skipBytes(4);
            this.c.skipBytes(4);
            this.c.skipBytes(4);
            this.c.skipBytes(4);
            if (this.e.b == 288 && this.c.readInt() > 0) {
                throw new RuntimeException("don't support");
            }
            l.a(this.c);
            l.a(this.c);
            l();
            boolean z = true;
            while (z) {
                short s2 = this.e.a;
                if (s2 == 514) {
                    e();
                } else if (s2 != 515) {
                    z = false;
                } else {
                    c();
                }
            }
        }
    }

    public final void c() {
        d(515);
        int readInt = this.c.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            this.c.readInt();
            this.c.skipBytes(256);
        }
        while (l().a == 513) {
            e();
        }
    }

    public final void d(int i2) {
        if (this.e.a != i2) {
            throw new RuntimeException(String.format("Invalid chunk type: expected=0x%08x, got=0x%08x", Integer.valueOf(i2), Short.valueOf(this.e.a)));
        }
    }

    public final void e() {
        f();
        short s2 = l().a;
        while (s2 == 514) {
            f();
            s2 = l().a;
        }
        while (s2 == 513) {
            g();
            if (this.d.c() < this.e.d) {
                f55f.warning("Unknown data detected. Skipping: " + (this.e.d - this.d.c()) + " byte(s)");
                e eVar = this.d;
                eVar.skip((long) (this.e.d - eVar.c()));
            }
            s2 = l().a;
        }
    }

    public final void f() {
        d(514);
        this.c.readUnsignedByte();
        this.c.skipBytes(3);
        this.c.skipBytes(this.c.readInt() * 4);
    }

    public final void g() {
        d(513);
        this.c.readUnsignedByte();
        this.c.readByte();
        this.c.skipBytes(2);
        int readInt = this.c.readInt();
        int readInt2 = this.c.readInt();
        k();
        int i2 = (this.e.c + readInt2) - (readInt * 4);
        if (i2 != this.d.c()) {
            f55f.warning("Invalid data detected. Skipping: " + (i2 - this.d.c()) + " byte(s)");
            this.c.skipBytes(i2 - this.d.c());
        }
        int[] b = this.c.b(readInt);
        HashSet hashSet = new HashSet();
        for (int i3 : b) {
            if (i3 != -1 && !hashSet.contains(Integer.valueOf(i3))) {
                h();
                hashSet.add(Integer.valueOf(i3));
            }
        }
    }

    public final void h() {
        if (this.c.readShort() >= 0) {
            short readShort = this.c.readShort();
            this.c.readInt();
            if ((readShort & 1) == 0) {
                j();
                return;
            } else {
                i();
                return;
            }
        }
        throw new RuntimeException("Entry size is under 0 bytes.");
    }

    public final void i() {
        int a = k.a(this.c);
        k.b(this.a, this.c.readInt(), a, this.b);
        int readInt = this.c.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            int a2 = k.a(this.c);
            k.b(this.a, this.c.readInt(), a2, this.b);
            j();
        }
    }

    public final void j() {
        this.c.a();
        this.c.c();
        byte readByte = this.c.readByte();
        int a = k.a(this.c);
        int readInt = this.c.readInt();
        if (readByte == 1) {
            k.b(this.a, readInt, a, this.b);
        }
        if (readByte == 2) {
            k.b(this.a, readInt, a, this.b);
        }
    }

    public final void k() {
        int readInt = this.c.readInt();
        int i2 = 28;
        if (readInt >= 28) {
            this.c.readShort();
            this.c.readShort();
            this.c.readByte();
            this.c.readByte();
            this.c.readByte();
            this.c.readByte();
            this.c.readByte();
            this.c.readByte();
            this.c.readUnsignedShort();
            this.c.readByte();
            this.c.readByte();
            this.c.readByte();
            this.c.skipBytes(1);
            this.c.readShort();
            this.c.readShort();
            this.c.readShort();
            this.c.skipBytes(2);
            if (readInt >= 32) {
                this.c.readByte();
                this.c.readByte();
                this.c.readShort();
                i2 = 32;
            }
            if (readInt >= 36) {
                this.c.readShort();
                this.c.readShort();
                i2 = 36;
            }
            if (readInt >= 48) {
                a(4).toCharArray();
                a(8).toCharArray();
                i2 = 48;
            }
            if (readInt >= 52) {
                this.c.readByte();
                this.c.readByte();
                this.c.skipBytes(2);
                i2 = 52;
            }
            if (readInt >= 56) {
                this.c.skipBytes(4);
                i2 = 56;
            }
            int i3 = readInt - 56;
            if (i3 > 0) {
                byte[] bArr = new byte[i3];
                i2 += i3;
                this.c.readFully(bArr);
                BigInteger bigInteger = new BigInteger(1, bArr);
                if (bigInteger.equals(BigInteger.ZERO)) {
                    f55f.fine(String.format("Config flags size > %d, but exceeding bytes are all zero, so it should be ok.", 56));
                } else {
                    f55f.warning(String.format("Config flags size > %d. Size = %d. Exceeding bytes: 0x%X.", 56, Integer.valueOf(readInt), bigInteger));
                }
            }
            int i4 = readInt - i2;
            if (i4 > 0) {
                this.c.skipBytes(i4);
                return;
            }
            return;
        }
        throw new RuntimeException("Config size < 28");
    }

    public final C0016a l() {
        C0016a a = C0016a.a(this.c, this.d);
        this.e = a;
        return a;
    }
}
