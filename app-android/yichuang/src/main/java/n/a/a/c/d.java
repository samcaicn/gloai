package n.a.a.c;

import java.io.File;
import java.io.OutputStream;
import java.util.zip.Deflater;
import n.a.a.d.l;
import n.a.a.d.m;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: DeflaterOutputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d extends c {

    /* renamed from: n, reason: collision with root package name */
    public byte[] f148n;

    /* renamed from: o, reason: collision with root package name */
    public Deflater f149o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f150p;

    public d(OutputStream outputStream, l lVar) {
        super(outputStream, lVar);
        this.f149o = new Deflater();
        this.f148n = new byte[4096];
        this.f150p = false;
    }

    @Override // n.a.a.c.c
    public void M() {
        super.M();
    }

    @Override // n.a.a.c.c
    public void S(File file, m mVar) {
        super.S(file, mVar);
        if (mVar.d() == 8) {
            this.f149o.reset();
            if ((mVar.c() >= 0 && mVar.c() <= 9) || mVar.c() == -1) {
                this.f149o.setLevel(mVar.c());
                return;
            }
            throw new ZipException("invalid compression level for deflater. compression level should be in the range of 0-9");
        }
    }

    public final void U() {
        Deflater deflater = this.f149o;
        byte[] bArr = this.f148n;
        int deflate = deflater.deflate(bArr, 0, bArr.length);
        if (deflate > 0) {
            if (this.f149o.finished()) {
                if (deflate == 4) {
                    return;
                }
                if (deflate < 4) {
                    K(4 - deflate);
                    return;
                }
                deflate -= 4;
            }
            if (!this.f150p) {
                super.write(this.f148n, 2, deflate - 2);
                this.f150p = true;
            } else {
                super.write(this.f148n, 0, deflate);
            }
        }
    }

    @Override // n.a.a.c.c
    public void a() {
        if (this.f140f.d() == 8) {
            if (!this.f149o.finished()) {
                this.f149o.finish();
                while (!this.f149o.finished()) {
                    U();
                }
            }
            this.f150p = false;
        }
        super.a();
    }

    @Override // n.a.a.c.c, java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        if (this.f140f.d() != 8) {
            super.write(bArr, i2, i3);
            return;
        }
        this.f149o.setInput(bArr, i2, i3);
        while (!this.f149o.needsInput()) {
            U();
        }
    }
}
