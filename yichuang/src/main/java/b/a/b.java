package b.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

/* compiled from: FileManagerService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public b.a.a f169a;

    /* renamed from: b, reason: collision with root package name */
    private List<b.c.b> f170b;

    private b() {
        this.f170b = new LinkedList();
    }

    /* compiled from: FileManagerService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        static final b f171a = a();

        private static b a() {
            return new b();
        }
    }

    public static b a() {
        return a.f171a;
    }

    public String a(String str) throws b.b.a_.a {
        if (str == null) {
            return str;
        }
        b.c.a aVar = new b.c.a(str, 0);
        return new c(this.f170b, 0, aVar).a(aVar).a();
    }

    public String a(String str, String str2) throws b.b.a_.a {
        if (str2 == null) {
            return str2;
        }
        if (str != null && !str.isEmpty()) {
            if (str2.isEmpty() || str2.equals("/")) {
                return a(str);
            }
            if (str2.charAt(0) == '/' && str.equals("/")) {
                return a(str2);
            }
            b.c.a aVar = new b.c.a(str, str2, 0);
            return new c(this.f170b, 0, aVar).a(aVar).a();
        }
        return a(str2);
    }

    public b.b.a a(File file) throws b.b.a_.a {
        if (ZeusTransformUtils.instanceOf(file, b.b.a_.class)) {
            return (b.b.a) ZeusTransformUtils.preCheckCast(file, b.b.a_.class, "com.byted.broadcast.lite");
        }
        return (b.b.a) ZeusTransformUtils.preCheckCast(new b.b.a(file.getPath()), b.b.a_.class, "com.byted.broadcast.lite");
    }
}
