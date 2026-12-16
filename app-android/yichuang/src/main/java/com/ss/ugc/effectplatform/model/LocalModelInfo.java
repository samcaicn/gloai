package com.ss.ugc.effectplatform.model;

import com.ss.ugc.effectplatform.util.ModelNameProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.l;
import kotlin.text.n;
import org.chromium.net.so.BuildConfig;

/* compiled from: LocalModelInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0014\u001a\u00020\u0010J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u0003J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0003J\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "", "filePath", "", "(Ljava/lang/String;)V", "builtIn", "", "getBuiltIn", "()Z", "setBuiltIn", "(Z)V", "getFilePath", "()Ljava/lang/String;", "md5", "name", "size", "", "version", "getMD5", "getName", "getSize", "getVersion", "setMD5", "", "setName", "setSize", "setVersion", "toString", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.model.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class LocalModelInfo {
    public static final a a = new a(null);
    private String b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private String f1137d;

    /* renamed from: e, reason: collision with root package name */
    private int f1138e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1139f;

    /* renamed from: g, reason: collision with root package name */
    private final String f1140g;

    private LocalModelInfo(String str) {
        this.f1140g = str;
        this.f1138e = -1;
    }

    public /* synthetic */ LocalModelInfo(String str, kotlin.jvm.internal.g gVar) {
        this(str);
    }

    /* renamed from: f, reason: from getter */
    public final String getF1140g() {
        return this.f1140g;
    }

    public final void a(boolean z) {
        this.f1139f = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getF1139f() {
        return this.f1139f;
    }

    public final String b() {
        String d2;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || n.a(charSequence)) && (d2 = c.a.d.a.d.a.d(this.f1140g)) != null) {
            this.b = ModelNameProcessor.a.a(d2);
        }
        return this.b;
    }

    public final void a(String name) {
        l.d(name, "name");
        this.b = name;
    }

    public final String c() {
        String d2;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.c, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || n.a(charSequence)) && (d2 = c.a.d.a.d.a.d(this.f1140g)) != null) {
            this.c = a.b(d2);
        }
        return this.c;
    }

    public final void b(String version) {
        l.d(version, "version");
        this.c = version;
    }

    public final int d() {
        String d2;
        if (this.f1138e == -1) {
            int i = 0;
            if (c.a.d.a.d.a.f(this.f1140g) && (d2 = c.a.d.a.d.a.d(this.f1140g)) != null) {
                i = ModelNameProcessor.a.c(d2);
            }
            this.f1138e = i;
        }
        return this.f1138e;
    }

    public final void a(int i) {
        this.f1138e = i;
    }

    public final String e() {
        String d2;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.f1137d, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || n.a(charSequence)) && (d2 = c.a.d.a.d.a.d(this.f1140g)) != null) {
            this.f1137d = ModelNameProcessor.a.d(d2);
        }
        return this.f1137d;
    }

    public final void c(String md5) {
        l.d(md5, "md5");
        this.f1137d = md5;
    }

    public String toString() {
        return "LocalModelInfo{name=" + b() + "',version=" + c() + "',size=" + d() + "'}";
    }

    /* compiled from: LocalModelInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¨\u0006\t"}, d2 = {"Lcom/ss/ugc/effectplatform/model/LocalModelInfo$Companion;", "", "()V", "fromFile", "Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "filePath", "", "getVersionOfModel", "sourceStr", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.model.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LocalModelInfo a(String filePath) {
            l.d(filePath, "filePath");
            return new LocalModelInfo(filePath, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str) {
            int b;
            n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "/", 0, false, 6, (Object) null);
            int b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "_v", 0, false, 6, (Object) null);
            if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("size", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "_size", 0, false, 6, (Object) null);
            } else {
                b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "_model", 0, false, 6, (Object) null);
            }
            if (b2 <= 0) {
                return BuildConfig.VERSION_NAME;
            }
            int i = b2 + 2;
            if (str == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String substring = str.substring(i, b);
            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return n.a(substring, '_', '.', false, 4, (Object) null);
        }
    }
}
