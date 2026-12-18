package glide.d_.b.v;

import com.apm.insight.nativecrash.NativeImpl;
import glide.d_.b.u.n;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f977f = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
    public static final Pattern g = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");
    public static final Pattern h = Pattern.compile("^Abort message: (.*)$");
    public static final Pattern i = Pattern.compile("^Crash message: (.*)$");
    public static final Pattern j = Pattern.compile("^    \\/(\\w*)\\/.*\\/(.*\\.so)\\s\\(BuildId: ([a-f0-9]*)\\)$");
    public String a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public String f978c;

    /* renamed from: d, reason: collision with root package name */
    public String f979d;

    /* renamed from: e, reason: collision with root package name */
    public Map<String, String> f980e = new HashMap();

    public d(File file) {
        d(n.i(file));
    }

    public String a() {
        return this.f979d;
    }

    public void b(File file) {
        File i2 = n.i(file);
        if (i2.exists()) {
            i2.renameTo(new File(i2.getAbsoluteFile() + ".old"));
        }
        NativeImpl.e(file);
        d(n.i(file));
    }

    public Map<String, String> c() {
        return this.f980e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0183, code lost:
    
        r12 = r3.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0187, code lost:
    
        if (r12 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x018f, code lost:
    
        if (r12.contains("BuildId:") != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0192, code lost:
    
        r12 = glide.d_.b.v.d.j.matcher(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x019c, code lost:
    
        if (r12.find() != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x019f, code lost:
    
        r0 = r12.group(1);
        r1 = r12.group(2);
        r12 = r12.group(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b1, code lost:
    
        if (r0.equals("data") == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b3, code lost:
    
        r11.f980e.put(r1, r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.io.File r12) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.d_.b.v.d.d(java.io.File):void");
    }

    public String e() {
        StringBuilder sb = new StringBuilder();
        String str = this.b;
        if (str != null) {
            sb.append(str);
        }
        String str2 = this.f978c;
        if (str2 != null) {
            sb.append(str2);
        }
        String str3 = this.f979d;
        if (str3 != null) {
            sb.append(str3);
        }
        return sb.toString();
    }
}
