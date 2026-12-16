package com.apm.insight.k;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class b implements j {

    /* renamed from: a, reason: collision with root package name */
    protected final String f662a;

    /* renamed from: b, reason: collision with root package name */
    protected String f663b;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f664c;
    protected g d;
    protected q e;

    public b(String str, String str2, Map<String, String> map, boolean z) {
        this.f663b = str2;
        this.f664c = z;
        this.f662a = "AAA" + System.currentTimeMillis() + "AAA";
    }

    @Override // com.apm.insight.k.j
    public String a() {
        byte[] bytes = ("\r\n--" + this.f662a + "--\r\n").getBytes();
        if (this.f664c) {
            this.e.write(bytes);
            this.e.b();
            this.e.a();
            return "";
        }
        this.d.write(bytes);
        this.d.flush();
        this.d.a();
        return "";
    }

    @Override // com.apm.insight.k.j
    public void a(String str, File file, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        String name = file.getName();
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f662a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(name);
        sb.append("\"");
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            sb.append("; ");
            sb.append((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"));
            sb.append("=\"");
            sb.append((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            sb.append("\"");
        }
        sb.append("\r\n");
        sb.append("Content-Transfer-Encoding: binary");
        sb.append("\r\n");
        sb.append("\r\n");
        if (this.f664c) {
            this.e.write(sb.toString().getBytes());
        } else {
            this.d.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            } else if (this.f664c) {
                this.e.write(bArr, 0, read);
            } else {
                this.d.write(bArr, 0, read);
            }
        }
        fileInputStream.close();
        if (this.f664c) {
            this.e.write("\r\n".getBytes());
        } else {
            this.d.write("\r\n".getBytes());
            this.d.flush();
        }
    }

    @Override // com.apm.insight.k.j
    public void a(String str, String str2) {
        a(str, str2, false);
    }

    @Override // com.apm.insight.k.j
    public void a(String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f662a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"");
        sb.append("\r\n");
        sb.append("Content-Type: text/plain; charset=");
        sb.append(this.f663b);
        sb.append("\r\n");
        sb.append("\r\n");
        try {
            if (this.f664c) {
                this.e.write(sb.toString().getBytes());
            } else {
                this.d.write(sb.toString().getBytes());
            }
        } catch (IOException unused) {
        }
        byte[] bytes = str2.getBytes();
        if (z) {
            bytes = com.apm.insight.g.i().getEncryptImpl().a(bytes);
        }
        try {
            if (this.f664c) {
                this.e.write(bytes);
                this.e.write("\r\n".getBytes());
            } else {
                this.d.write(bytes);
                this.d.write("\r\n".getBytes());
            }
        } catch (IOException unused2) {
        }
    }

    @Override // com.apm.insight.k.j
    public void a(String str, Map<String, String> map, File... fileArr) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f662a);
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str);
        sb.append("\"");
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                sb.append("; ");
                sb.append((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"));
                sb.append("=\"");
                sb.append((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                sb.append("\"");
            }
        }
        sb.append("\r\n");
        sb.append("Content-Transfer-Encoding: binary");
        sb.append("\r\n");
        sb.append("\r\n");
        if (this.f664c) {
            this.e.write(sb.toString().getBytes());
        } else {
            this.d.write(sb.toString().getBytes());
        }
        com.apm.insight.l.i.a(this.f664c ? this.e : this.d, fileArr);
        if (this.f664c) {
            this.e.write("\r\n".getBytes());
        } else {
            this.d.write("\r\n".getBytes());
            this.d.flush();
        }
    }

    @Override // com.apm.insight.k.j
    public void a(String str, File... fileArr) {
        a(str, (Map<String, String>) null, fileArr);
    }
}
