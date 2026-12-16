package ab.yu.ab.Vb;

import com.baidu.otapackage.impls.NormalStreamInput;
import com.baidu.otapackage.lib.OtaPackage;
import com.baidu.otapackage.model.DescFile;
import com.baidu.otapackage.model.Description;
import com.baidu.otapackage.model.DigestFD;
import com.baidu.otapackage.model.OFHeader;
import com.baidu.otapackage.model.OPHeader;
import com.baidu.otapackage.model.OtaFD;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class g extends f {
    private int q;
    private int r;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(ab.yu.ab.Hx.g gVar, String str, byte[] bArr) {
        super(gVar, str);
        this.q = 0;
        this.r = -1;
        OtaPackage.setKey(bArr);
    }

    private ab.yu.ab.yu.a a(String str, long j, long j2) {
        try {
            ab.yu.ab.yu.a a = ab.yu.ab.yu.a.a(this.i.h());
            a.a("Range", String.format(Locale.getDefault(), "bytes=%d-%d", Long.valueOf(j), Long.valueOf(j2)));
            a.a(this.i.a());
            a.b(this.i.b());
            int a2 = a.a(3, "GET");
            int c = a.c();
            ab.yu.ab.yu.b.c("[%s] from=%d,to=%d;resCode=%d,len:%d", str, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(a2), Integer.valueOf(c));
            if (c >= 0) {
                if (a2 != 200 && a2 != 206) {
                    a.a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("response code:");
                    sb.append(a2);
                    throw new Exception(sb.toString());
                }
                this.r++;
                float f = 10.0f;
                if (this.q != 0) {
                    f = 10.0f + ((this.r * 90.0f) / this.q);
                }
                a(f);
                return a;
            }
            a.a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("response length:");
            sb2.append(c);
            throw new Exception(sb2.toString());
        } catch (Exception e) {
            ab.yu.ab.yu.b.e("requestPart error:%s", e.toString());
            return null;
        }
    }

    @Override // ab.yu.ab.Vb.f
    void b(boolean z) {
        this.i.n().a(true, 0.0f);
    }

    @Override // ab.yu.ab.Vb.f
    void c(boolean z) {
    }

    @Override // ab.yu.ab.Vb.f
    void f() {
        int i;
        long j;
        ab.yu.ab.yu.a a;
        ab.yu.ab.yu.a a2 = a("request header", 0L, 31L);
        if (a2 != null) {
            OPHeader create = OPHeader.create(new NormalStreamInput(a2.b()));
            a2.a();
            this.q = create.getItemCount();
            long extSize = create.getExtSize() + 32 + create.getKvSize();
            long j2 = extSize + 34;
            ab.yu.ab.yu.a a3 = a("request desc header", extSize, j2 + 1024);
            if (a3 != null) {
                OFHeader create2 = OFHeader.create(new NormalStreamInput(a3.b()));
                a3.a();
                long extraSize = j2 + create2.getExtraSize() + create2.getKvSize();
                long fileSize = (extraSize + create2.getFileSize()) - 1;
                ab.yu.ab.yu.a a4 = a("request desc content", extraSize, fileSize);
                if (a4 != null) {
                    Description create3 = DescFile.create(new NormalStreamInput(a4.b()), create2.getFileSize());
                    a4.a();
                    int size = create3.otaFDS.size();
                    if (size == 1) {
                        this.i.a(((OtaFD) create3.otaFDS.get(0)).sha256);
                        long j3 = fileSize + 1;
                        int i2 = 1;
                        while (i2 < this.q) {
                            while (true) {
                                j = j3 + 34;
                                a = a("request ota file header", j3, j + 1024);
                                int i3 = i + 1;
                                i = (i3 < 3 && a == null) ? i3 : 0;
                            }
                            if (a != null) {
                                OFHeader create4 = OFHeader.create(new NormalStreamInput(a.b()));
                                a.a();
                                int i4 = i2 - 1;
                                this.i.a(i4, this.h, (int) (j + create4.getKvSize() + create4.getExtraSize()), create4, (DigestFD) create3.digestFDS.get(i4));
                                i2++;
                                j3 = j + create4.getExtraSize() + create4.getKvSize() + (create4.isEncrypted() ? create4.getCompressedSize() : create4.getFileSize());
                            } else {
                                throw new Exception("http request fail");
                            }
                        }
                        return;
                    }
                    throw new Exception("invalid ota_file size:" + size);
                }
                throw new Exception("request desc content fail");
            }
            throw new Exception("request desc header fail");
        }
        throw new Exception("request header fail");
    }

    @Override // ab.yu.ab.Vb.f
    void g() {
    }

    private void a(float f) {
        if (System.currentTimeMillis() - this.b > this.i.c()) {
            this.b = System.currentTimeMillis();
            this.i.n().a(true, f);
        }
    }
}
