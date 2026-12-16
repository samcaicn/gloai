package ms.bd.c;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import ms.bd.c.x;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class y {
    protected final Set<String> a;
    protected final x.b b;
    protected final x.a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ x.c f1793d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ y f1794e;

        a(y yVar, Context context, String str, String str2, x.c cVar) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            x.c cVar2 = (x.c) ZeusTransformUtils.wrapperContextForParams(cVar, x.c.class, "com.byted.broadcast.lite");
            this.f1794e = yVar;
            this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.b = str;
            this.c = str2;
            this.f1793d = cVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                y.a(this.f1794e, this.a, this.b, this.c);
                this.f1793d.a();
            } catch (UnsatisfiedLinkError | w e2) {
                this.f1793d.a(e2);
            }
        }
    }

    public y(x.b bVar, x.a aVar) {
        x.b bVar2 = (x.b) ZeusTransformUtils.wrapperContextForParams(bVar, x.b.class, "com.byted.broadcast.lite");
        x.a aVar2 = (x.a) ZeusTransformUtils.wrapperContextForParams(aVar, x.a.class, "com.byted.broadcast.lite");
        this.a = new HashSet();
        this.b = bVar2;
        this.c = aVar2;
    }

    static /* synthetic */ void a(y yVar, Context context, String str, String str2) {
        yVar.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c0, code lost:
    
        if (r4.length > 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(android.content.Context r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.y.b(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public File a(Context context) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getDir("lib", 0);
    }

    public File a(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String a2 = ((a0) ZeusTransformUtils.preCheckCast(this.b, a0.class, "com.byted.broadcast.lite")).a(str);
        if (x.a(str2)) {
            return new File(a(context2), a2);
        }
        return new File(a(context2), a2 + "." + str2);
    }

    public void a(Context context, String str, String str2, x.c cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        x.c cVar2 = (x.c) ZeusTransformUtils.wrapperContextForParams(cVar, x.c.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (x.a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        String.format(Locale.US, "Beginning load of %s...", str);
        if (cVar2 == null) {
            b(context2, str, str2);
        } else {
            new Thread(new a(this, context2, str, str2, cVar2)).start();
        }
    }
}
