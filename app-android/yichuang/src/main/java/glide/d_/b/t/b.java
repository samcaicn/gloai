package glide.d_.b.t;

import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class b implements i {
    public final String a = "AAA" + System.currentTimeMillis() + "AAA";
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f939c;

    /* renamed from: d, reason: collision with root package name */
    public f f940d;

    /* renamed from: e, reason: collision with root package name */
    public p f941e;

    public b(String str, String str2, Map<String, String> map, boolean z) {
        this.b = str2;
        this.f939c = z;
    }

    @Override // glide.d_.b.t.i
    public String a() {
        byte[] bytes = ("\r\n--" + this.a + "--\r\n").getBytes();
        if (this.f939c) {
            this.f941e.write(bytes);
            this.f941e.c();
            this.f941e.a();
            return BuildConfig.FLAVOR;
        }
        this.f940d.write(bytes);
        this.f940d.flush();
        this.f940d.a();
        return BuildConfig.FLAVOR;
    }

    @Override // glide.d_.b.t.i
    public void a(String str, String str2) {
        d(str, str2, false);
    }

    @Override // glide.d_.b.t.i
    public void a(String str, Map<String, String> map, File... fileArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str);
        sb.append("\"");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append("; ");
                sb.append(entry.getKey());
                sb.append("=\"");
                sb.append(entry.getValue());
                sb.append("\"");
            }
        }
        sb.append("\r\n");
        sb.append("Content-Transfer-Encoding: binary");
        sb.append("\r\n");
        sb.append("\r\n");
        if (this.f939c) {
            this.f941e.write(sb.toString().getBytes());
        } else {
            this.f940d.write(sb.toString().getBytes());
        }
        glide.d_.b.u.i.o(this.f939c ? this.f941e : this.f940d, fileArr);
        if (this.f939c) {
            this.f941e.write("\r\n".getBytes());
        } else {
            this.f940d.write("\r\n".getBytes());
            this.f940d.flush();
        }
    }

    @Override // glide.d_.b.t.i
    public void b(String str, File file, Map<String, String> map) {
        String name = file.getName();
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(name);
        sb.append("\"");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append("; ");
            sb.append(entry.getKey());
            sb.append("=\"");
            sb.append(entry.getValue());
            sb.append("\"");
        }
        sb.append("\r\n");
        sb.append("Content-Transfer-Encoding: binary");
        sb.append("\r\n");
        sb.append("\r\n");
        if (this.f939c) {
            this.f941e.write(sb.toString().getBytes());
        } else {
            this.f940d.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            } else if (this.f939c) {
                this.f941e.write(bArr, 0, read);
            } else {
                this.f940d.write(bArr, 0, read);
            }
        }
        fileInputStream.close();
        if (this.f939c) {
            this.f941e.write("\r\n".getBytes());
        } else {
            this.f940d.write("\r\n".getBytes());
            this.f940d.flush();
        }
    }

    @Override // glide.d_.b.t.i
    public void c(String str, File... fileArr) {
        a(str, null, fileArr);
    }

    @Override // glide.d_.b.t.i
    public void d(String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"");
        sb.append("\r\n");
        sb.append("Content-Type: text/plain; charset=");
        sb.append(this.b);
        sb.append("\r\n");
        sb.append("\r\n");
        try {
            if (this.f939c) {
                this.f941e.write(sb.toString().getBytes());
            } else {
                this.f940d.write(sb.toString().getBytes());
            }
        } catch (IOException unused) {
        }
        byte[] bytes = str2.getBytes();
        if (z) {
            bytes = glide.d_.b.n.z().getEncryptImpl().a(bytes);
        }
        try {
            if (this.f939c) {
                this.f941e.write(bytes);
                this.f941e.write("\r\n".getBytes());
            } else {
                this.f940d.write(bytes);
                this.f940d.write("\r\n".getBytes());
            }
        } catch (IOException unused2) {
        }
    }
}
