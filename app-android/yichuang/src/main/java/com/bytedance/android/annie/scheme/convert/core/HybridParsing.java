package com.bytedance.android.annie.scheme.convert.core;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.annie.scheme.helper.LiveSchemaUtil;
import com.bytedance.android.annie.scheme.helper.UriParseUtils;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.annie.util.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: HybridParsing.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ#\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u0002H\r¢\u0006\u0002\u0010\u0010R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/annie/scheme/convert/core/HybridParsing;", "", "uri", "Landroid/net/Uri;", "schemaUrl", "", "bundle", "Landroid/os/Bundle;", "(Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)V", "mParamHandle", "", "Lcom/bytedance/android/annie/scheme/convert/core/SchemaParsing;", "getQueryParam", "O", "key", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "BundleParamHandler", "SchemaParamHandler", "UrlParamHandler", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridParsing {

    /* renamed from: a, reason: collision with root package name */
    private List<SchemaParsing> f1529a;

    public HybridParsing(Uri uri, String str, Bundle bundle) {
        List<SchemaParsing> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.f1529a = list;
        list.add(new c(str));
        this.f1529a.add(new b(uri));
        this.f1529a.add(new a(bundle));
    }

    public /* synthetic */ HybridParsing(Uri uri, String str, Bundle bundle, int i, g gVar) {
        this(uri, str, (i & 4) != 0 ? (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite") : bundle);
    }

    public final <O> O a(String str, O o) {
        List<SchemaParsing> list = this.f1529a;
        if (list != null && !list.isEmpty()) {
            if (LiveSchemaUtil.a()) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1529a, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    SchemaParsing schemaParsing = (SchemaParsing) ZeusTransformUtils.preCheckCast(it.next(), SchemaParsing.class, "com.byted.broadcast.lite");
                    if (schemaParsing.b(str)) {
                        return (O) schemaParsing.b(str, o);
                    }
                }
            } else {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1529a, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    SchemaParsing schemaParsing2 = (SchemaParsing) ZeusTransformUtils.preCheckCast(it2.next(), SchemaParsing.class, "com.byted.broadcast.lite");
                    if (schemaParsing2.a(str)) {
                        return (O) schemaParsing2.a(str, o);
                    }
                }
            }
        }
        return o;
    }

    /* compiled from: HybridParsing.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J'\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u0002H\u000eH\u0016¢\u0006\u0002\u0010\u0010J'\u0010\u0011\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u0002H\u000eH\u0016¢\u0006\u0002\u0010\u0010R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/scheme/convert/core/HybridParsing$SchemaParamHandler;", "Lcom/bytedance/android/annie/scheme/convert/core/SchemaParsing;", "url", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "mQueryMap", "", "", "mUrl", "canParsing", "", "key", "canParsingInMap", "parsing", "O", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "parsingInMap", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.a.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements SchemaParsing {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f1531a;

        /* renamed from: b, reason: collision with root package name */
        private Map<String, String> f1532b;

        public b(Uri uri) {
            this.f1531a = uri;
            if (LiveSchemaUtil.a()) {
                this.f1532b = UriParseUtils.a(uri);
            }
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public boolean a(String str) {
            Uri uri = this.f1531a;
            return uri != null && com.bytedance.android.annie.scheme.helper.c.a(uri, str);
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public boolean b(String str) {
            Map<String, String> map = this.f1532b;
            return map != null && com.bytedance.android.annie.scheme.helper.c.a(map, str);
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public <O> O a(String str, O o) {
            if (ZeusTransformUtils.instanceOf(o, Integer.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Integer.valueOf(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1531a, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).intValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Boolean.class)) {
                return (O) ZeusTransformUtils.preCheckCast(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1531a, str), ((Boolean) ZeusTransformUtils.preCheckCast(o, Boolean.class, "com.byted.broadcast.lite")).booleanValue()), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, String.class)) {
                return (O) ZeusTransformUtils.preCheckCast(com.bytedance.android.annie.scheme.helper.c.b(this.f1531a, str), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Float.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Float.valueOf(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1531a, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).floatValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Long.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Long.valueOf(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1531a, str))), Object.class, "com.byted.broadcast.lite");
            }
            ALogger.f1693a.a("HybridParsing", "type is error " + o);
            return o;
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public <O> O b(String str, O o) {
            if (ZeusTransformUtils.instanceOf(o, Integer.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Integer.valueOf(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1532b, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).intValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Boolean.class)) {
                return (O) ZeusTransformUtils.preCheckCast(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1532b, str), ((Boolean) ZeusTransformUtils.preCheckCast(o, Boolean.class, "com.byted.broadcast.lite")).booleanValue()), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, String.class)) {
                return (O) ZeusTransformUtils.preCheckCast(com.bytedance.android.annie.scheme.helper.c.b(this.f1532b, str), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Float.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Float.valueOf(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1532b, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).floatValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Long.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Long.valueOf(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1532b, str))), Object.class, "com.byted.broadcast.lite");
            }
            ALogger.f1693a.a("HybridParsing", "type is error " + o);
            return o;
        }
    }

    /* compiled from: HybridParsing.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\r\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016J'\u0010\u000e\u001a\u0004\u0018\u0001H\u000f\"\u0004\b\u0000\u0010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u0002H\u000fH\u0016¢\u0006\u0002\u0010\u0011J'\u0010\u0012\u001a\u0004\u0018\u0001H\u000f\"\u0004\b\u0000\u0010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u0002H\u000fH\u0016¢\u0006\u0002\u0010\u0011R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/annie/scheme/convert/core/HybridParsing$UrlParamHandler;", "Lcom/bytedance/android/annie/scheme/convert/core/SchemaParsing;", "url", "", "(Ljava/lang/String;)V", "mQueryMap", "", "mUri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "canParsing", "", "key", "canParsingInMap", "parsing", "O", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "parsingInMap", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.a.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements SchemaParsing {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f1533a;

        /* renamed from: b, reason: collision with root package name */
        private Map<String, String> f1534b;

        public c(String str) {
            Uri a2 = com.bytedance.android.annie.scheme.helper.c.a(str);
            this.f1533a = a2;
            if (LiveSchemaUtil.a()) {
                this.f1534b = UriParseUtils.a(a2);
            }
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public boolean a(String str) {
            Uri uri = this.f1533a;
            return uri != null && com.bytedance.android.annie.scheme.helper.c.a(uri, str);
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public boolean b(String str) {
            Map<String, String> map = this.f1534b;
            return map != null && com.bytedance.android.annie.scheme.helper.c.a(map, str);
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public <O> O a(String str, O o) {
            if (ZeusTransformUtils.instanceOf(o, Integer.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Integer.valueOf(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1533a, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).intValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Boolean.class)) {
                return (O) ZeusTransformUtils.preCheckCast(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1533a, str), ((Boolean) ZeusTransformUtils.preCheckCast(o, Boolean.class, "com.byted.broadcast.lite")).booleanValue()), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, String.class)) {
                return (O) ZeusTransformUtils.preCheckCast(com.bytedance.android.annie.scheme.helper.c.b(this.f1533a, str), Object.class, "com.byted.broadcast.lite");
            }
            ALogger.f1693a.a("HybridParsing", "type is error " + o);
            return o;
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public <O> O b(String str, O o) {
            if (ZeusTransformUtils.instanceOf(o, Integer.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Integer.valueOf(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1534b, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).intValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Boolean.class)) {
                return (O) ZeusTransformUtils.preCheckCast(j.a(com.bytedance.android.annie.scheme.helper.c.b(this.f1534b, str), ((Boolean) ZeusTransformUtils.preCheckCast(o, Boolean.class, "com.byted.broadcast.lite")).booleanValue()), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, String.class)) {
                return (O) ZeusTransformUtils.preCheckCast(com.bytedance.android.annie.scheme.helper.c.b(this.f1534b, str), Object.class, "com.byted.broadcast.lite");
            }
            ALogger.f1693a.a("HybridParsing", "type is error " + o);
            return o;
        }
    }

    /* compiled from: HybridParsing.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J'\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u0002H\fH\u0016¢\u0006\u0002\u0010\u000eJ'\u0010\u000f\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u0002H\fH\u0016¢\u0006\u0002\u0010\u000eR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/scheme/convert/core/HybridParsing$BundleParamHandler;", "Lcom/bytedance/android/annie/scheme/convert/core/SchemaParsing;", "bundle", "Landroid/os/Bundle;", "(Landroid/os/Bundle;)V", "mBundle", "canParsing", "", "key", "", "canParsingInMap", "parsing", "O", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "parsingInMap", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.a.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements SchemaParsing {

        /* renamed from: a, reason: collision with root package name */
        private final Bundle f1530a;

        public a(Bundle bundle) {
            this.f1530a = bundle;
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public boolean a(String str) {
            Bundle bundle = this.f1530a;
            return (bundle != null ? bundle.get(str) : null) != null;
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public boolean b(String str) {
            return a(str);
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public <O> O a(String str, O o) {
            try {
                if (ZeusTransformUtils.instanceOf(o, Integer.class)) {
                    Bundle bundle = this.f1530a;
                    if (ZeusTransformUtils.instanceOf(bundle != null ? bundle.get(str) : null, Boolean.class)) {
                        return (O) ZeusTransformUtils.preCheckCast(Integer.valueOf(this.f1530a.getBoolean(str) ? 1 : 0), Object.class, "com.byted.broadcast.lite");
                    }
                    Bundle bundle2 = this.f1530a;
                    return (O) ZeusTransformUtils.preCheckCast(bundle2 != null ? Integer.valueOf(bundle2.getInt(str, ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).intValue())) : null, Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(o, Boolean.class)) {
                    Bundle bundle3 = this.f1530a;
                    return (O) ZeusTransformUtils.preCheckCast(bundle3 != null ? Boolean.valueOf(bundle3.getBoolean(str, ((Boolean) ZeusTransformUtils.preCheckCast(o, Boolean.class, "com.byted.broadcast.lite")).booleanValue())) : null, Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(o, String.class)) {
                    Bundle bundle4 = this.f1530a;
                    return (O) ZeusTransformUtils.preCheckCast(bundle4 != null ? bundle4.getString(str, (String) ZeusTransformUtils.preCheckCast(o, String.class, "com.byted.broadcast.lite")) : null, Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(o, Float.class)) {
                    Bundle bundle5 = this.f1530a;
                    return (O) ZeusTransformUtils.preCheckCast(bundle5 != null ? Float.valueOf(bundle5.getFloat(str, ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).floatValue())) : null, Object.class, "com.byted.broadcast.lite");
                }
                Bundle bundle6 = this.f1530a;
                if (bundle6 != null) {
                    return (O) bundle6.get(str);
                }
                return null;
            } catch (Exception e) {
                ALogger.f1693a.a("HybridParsing", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                ALogger.f1693a.a("HybridParsing", "type is error " + o);
                return o;
            }
        }

        @Override // com.bytedance.android.annie.scheme.convert.core.SchemaParsing
        public <O> O b(String str, O o) {
            return (O) a(str, o);
        }
    }
}
