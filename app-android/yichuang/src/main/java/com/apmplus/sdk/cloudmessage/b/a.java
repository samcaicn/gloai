package com.apmplus.sdk.cloudmessage.b;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* compiled from: BaseMultipartUtility.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements f {

    /* renamed from: b, reason: collision with root package name */
    protected DataOutputStream f909b;

    /* renamed from: c, reason: collision with root package name */
    protected GZIPOutputStream f910c;
    private String d;
    private boolean e = false;

    /* renamed from: a, reason: collision with root package name */
    protected final String f908a = "AAA" + System.currentTimeMillis() + "AAA";

    public a(String str) {
        this.d = str;
    }

    @Override // com.apmplus.sdk.cloudmessage.b.f
    public final void a(String str, String str2) {
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.f908a);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"\r\nContent-Type: text/plain; charset=");
        sb.append(this.d);
        sb.append("\r\n\r\n");
        sb.append(str2);
        sb.append("\r\n");
        try {
            if (this.e) {
                this.f910c.write(sb.toString().getBytes());
            } else {
                this.f909b.write(sb.toString().getBytes());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.apmplus.sdk.cloudmessage.b.f
    public final void a(String str, File file, String str2, String str3, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        String name = file.getName();
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.f908a);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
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
        if (!TextUtils.isEmpty(str2)) {
            sb.append("\r\nContent-Type: ");
            sb.append(str2);
            sb.append("\r\n");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("\r\nContent-Transfer-Encoding: ");
            sb.append(str3);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        if (this.e) {
            this.f910c.write(sb.toString().getBytes());
        } else {
            this.f909b.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            } else if (this.e) {
                this.f910c.write(bArr, 0, read);
            } else {
                this.f909b.write(bArr, 0, read);
            }
        }
        fileInputStream.close();
        if (this.e) {
            this.f910c.write("\r\n".getBytes());
        } else {
            this.f909b.write("\r\n".getBytes());
            this.f909b.flush();
        }
    }

    @Override // com.apmplus.sdk.cloudmessage.b.f
    public final void a(String str, File file, String str2, Map<String, String> map) {
        a(str, file, str2, (String) null, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.apmplus.sdk.cloudmessage.b.f
    public final void a(String str, String str2, String str3, Map<String, String> map) {
        a(str, str, str2, str3, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.apmplus.sdk.cloudmessage.b.f
    public final void a(String str, String str2, String str3, String str4, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.f908a);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str2);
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
        if (!TextUtils.isEmpty(str4)) {
            sb.append("\r\nContent-Type: ");
            sb.append(str4);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        if (this.e) {
            this.f910c.write(sb.toString().getBytes());
        } else {
            this.f909b.write(sb.toString().getBytes());
        }
        if (str3 == null) {
            str3 = "";
        }
        if (this.e) {
            this.f910c.write(str3.getBytes());
        } else {
            this.f909b.write(str3.getBytes());
        }
        if (this.e) {
            this.f910c.write("\r\n".getBytes());
        } else {
            this.f909b.write("\r\n".getBytes());
            this.f909b.flush();
        }
    }

    @Override // com.apmplus.sdk.cloudmessage.b.f
    public d a() {
        byte[] bytes = ("\r\n--" + this.f908a + "--\r\n").getBytes();
        if (this.e) {
            this.f910c.write(bytes);
            this.f910c.finish();
            this.f910c.close();
            return null;
        }
        this.f909b.write(bytes);
        this.f909b.flush();
        this.f909b.close();
        return null;
    }
}
