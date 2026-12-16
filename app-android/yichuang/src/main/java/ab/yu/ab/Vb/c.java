package ab.yu.ab.Vb;

import com.baidu.otapackage.lib.OtaPackage;
import com.baidu.otapackage.utils.AESUtil;
import com.baidu.toolkit.FileDigits;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import javax.crypto.Cipher;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class c {
    private MessageDigest a;
    private final ab.yu.ab.Hx.f b;
    private final int c;
    private final RandomAccessFile d;
    private final boolean e;
    private final boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(int i, ab.yu.ab.Hx.f fVar, RandomAccessFile randomAccessFile, boolean z) {
        this.a = null;
        this.c = i;
        this.b = fVar;
        this.e = fVar.g();
        this.d = randomAccessFile;
        this.f = z;
        String l = fVar.l();
        String n = fVar.n();
        try {
            if (this.e || (z && l.length() > 0 && n.length() > 0)) {
                this.a = MessageDigest.getInstance(l);
            }
        } catch (Exception e) {
            ab.yu.ab.yu.b.d(e.toString());
        }
    }

    private String b(String str, long j, int i) {
        byte[] bArr;
        MessageDigest messageDigest;
        c cVar;
        byte[] bArr2;
        if (str.isEmpty()) {
            return "";
        }
        try {
            MessageDigest messageDigest2 = MessageDigest.getInstance(str);
            this.d.seek(j);
            byte[] bArr3 = new byte[40960];
            if (i < 40960) {
                bArr = new byte[i];
                bArr2 = bArr3;
                messageDigest = messageDigest2;
                cVar = this;
            } else {
                bArr = bArr3;
                messageDigest = messageDigest2;
                cVar = this;
                bArr2 = bArr;
            }
            while (true) {
                int read = cVar.d.read(bArr);
                if (read <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, read);
                i -= read;
                if (i == 0) {
                    break;
                }
                if (i >= 40960) {
                    bArr = bArr2;
                    bArr2 = bArr;
                } else {
                    bArr = new byte[i];
                }
            }
            return FileDigits.toHexString(messageDigest.digest());
        } catch (Exception e) {
            ab.yu.ab.yu.b.d(e.toString());
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr, int i, int i2, int i3) {
        MessageDigest messageDigest;
        if (bArr != null) {
            this.d.write(bArr, i, i3);
        }
        if (bArr != null && !this.e && (messageDigest = this.a) != null) {
            messageDigest.update(bArr, i, i3);
        }
        this.b.a(i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        String str;
        if (this.e) {
            str = a(this.b.l(), this.b.j(), (this.b.m() - this.b.h()) - 16);
        } else {
            MessageDigest messageDigest = this.a;
            if (messageDigest != null) {
                str = FileDigits.toHexString(messageDigest.digest());
            } else if (!this.f) {
                str = b(this.b.l(), this.b.j(), this.b.m());
            } else {
                str = null;
            }
        }
        String n = this.b.n();
        boolean z = str == null || str.equalsIgnoreCase(n);
        if (z) {
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(this.c);
            objArr[1] = Integer.valueOf(this.b.o());
            objArr[2] = Integer.valueOf(str != null ? str.length() : 0);
            ab.yu.ab.yu.b.b("thread[%d] block[%d]-checkSha[%d] success", objArr);
        } else {
            ab.yu.ab.yu.b.e("thread[%d] block[%d]-checkSha fail:stream=%s,block=%s", Integer.valueOf(this.c), Integer.valueOf(this.b.o()), str, n);
        }
        if (!z) {
            this.b.i();
        }
        return z;
    }

    private String a(String str, long j, int i) {
        Cipher create;
        byte[] bArr;
        int i2;
        c cVar;
        byte[] bArr2;
        if (str.isEmpty() || (create = AESUtil.create(2, OtaPackage.getKey(), this.b.p())) == null) {
            return "";
        }
        try {
            this.d.seek(j);
            int i3 = 0;
            ab.yu.ab.yu.b.b("thread[%d] block=[%d],decrypt from=%d,to=%d, len=%d", Integer.valueOf(this.c), Integer.valueOf(this.b.o()), Long.valueOf(j), Long.valueOf((i + j) - 1), Integer.valueOf(i));
            long filePointer = this.d.getFilePointer();
            byte[] bArr3 = new byte[40960];
            if (i >= 40960) {
                bArr = bArr3;
                i2 = i;
                cVar = this;
                bArr2 = bArr;
            } else {
                bArr = new byte[i];
                bArr2 = bArr3;
                i2 = i;
                cVar = this;
            }
            while (true) {
                int read = cVar.d.read(bArr);
                if (read <= 0) {
                    break;
                }
                byte[] update = create.update(bArr, i3, read);
                cVar.a.update(update);
                long filePointer2 = cVar.d.getFilePointer();
                cVar.d.seek(filePointer);
                cVar.d.write(update);
                filePointer = cVar.d.getFilePointer();
                cVar.d.seek(filePointer2);
                i2 -= read;
                if (i2 != 0) {
                    if (i2 < 40960) {
                        bArr = new byte[i2];
                        i3 = 0;
                    } else {
                        bArr = bArr2;
                        i3 = 0;
                        bArr2 = bArr;
                    }
                } else {
                    cVar.d.seek(filePointer);
                    break;
                }
            }
            ab.yu.ab.yu.b.b("thread[%d] block[%d]-left=[%d]", Integer.valueOf(cVar.c), Integer.valueOf(cVar.b.o()), Integer.valueOf(i2));
            byte[] r = cVar.b.r();
            if (r.length > 0) {
                byte[] doFinal = create.doFinal(r);
                cVar.d.write(doFinal);
                cVar.a.update(doFinal);
            }
            return FileDigits.toHexString(cVar.a.digest());
        } catch (Exception e) {
            ab.yu.ab.yu.b.d(e.toString());
            return "";
        }
    }
}
