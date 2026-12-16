package com.bytedance.android.live.schema.convert.core;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.livesdk.utils.bg;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: HybridParsing.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ#\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u0002H\r¢\u0006\u0002\u0010\u0010R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/schema/convert/core/HybridParsing;", "", "uri", "Landroid/net/Uri;", "schemaUrl", "", "bundle", "Landroid/os/Bundle;", "(Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)V", "mParamHandle", "", "Lcom/bytedance/android/live/schema/convert/core/SchemaParsing;", "getQueryParam", "O", "key", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "BundleParamHandler", "SchemaParamHandler", "UrlParamHandler", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridParsing {

    /* renamed from: a, reason: collision with root package name */
    private List<SchemaParsing> f4263a;

    public HybridParsing(Uri uri, String str, Bundle bundle) {
        List<SchemaParsing> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.f4263a = list;
        list.add(new c(str));
        this.f4263a.add(new b(uri));
        this.f4263a.add(new a(bundle));
    }

    public /* synthetic */ HybridParsing(Uri uri, String str, Bundle bundle, int i, g gVar) {
        this(uri, str, (i & 4) != 0 ? (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite") : bundle);
    }

    public final <O> O a(String str, O o) {
        List<SchemaParsing> list = this.f4263a;
        if (list != null && !list.isEmpty()) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f4263a, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                SchemaParsing schemaParsing = (SchemaParsing) ZeusTransformUtils.preCheckCast(it.next(), SchemaParsing.class, "com.byted.broadcast.lite");
                if (schemaParsing.a(str)) {
                    return (O) schemaParsing.a(str, o);
                }
            }
        }
        return o;
    }

    /* compiled from: HybridParsing.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J'\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\u0004\b\u0000\u0010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u0002H\u000bH\u0016¢\u0006\u0002\u0010\rR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/schema/convert/core/HybridParsing$SchemaParamHandler;", "Lcom/bytedance/android/live/schema/convert/core/SchemaParsing;", "url", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "mUrl", "canParsing", "", "key", "", "parsing", "O", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.a.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements SchemaParsing {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f4265a;

        public b(Uri uri) {
            this.f4265a = uri;
        }

        @Override // com.bytedance.android.live.schema.convert.core.SchemaParsing
        public boolean a(String str) {
            Uri uri = this.f4265a;
            return uri != null && com.bytedance.android.live.schema.helper.b.a(uri, str);
        }

        @Override // com.bytedance.android.live.schema.convert.core.SchemaParsing
        public <O> O a(String str, O o) {
            if (ZeusTransformUtils.instanceOf(o, Integer.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Integer.valueOf(bg.a(com.bytedance.android.live.schema.helper.b.b(this.f4265a, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).intValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Boolean.class)) {
                return (O) ZeusTransformUtils.preCheckCast(bg.a(com.bytedance.android.live.schema.helper.b.b(this.f4265a, str), ((Boolean) ZeusTransformUtils.preCheckCast(o, Boolean.class, "com.byted.broadcast.lite")).booleanValue()), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, String.class)) {
                return (O) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.schema.helper.b.b(this.f4265a, str), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Float.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Float.valueOf(bg.a(com.bytedance.android.live.schema.helper.b.b(this.f4265a, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).floatValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Long.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Long.valueOf(bg.a(com.bytedance.android.live.schema.helper.b.b(this.f4265a, str))), Object.class, "com.byted.broadcast.lite");
            }
            com.bytedance.android.live.core.b.a.e("HybridParsing", "type is error " + o);
            return o;
        }
    }

    /* compiled from: HybridParsing.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016J'\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u0002H\fH\u0016¢\u0006\u0002\u0010\u000eR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/schema/convert/core/HybridParsing$UrlParamHandler;", "Lcom/bytedance/android/live/schema/convert/core/SchemaParsing;", "url", "", "(Ljava/lang/String;)V", "mUri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "canParsing", "", "key", "parsing", "O", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.a.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements SchemaParsing {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f4266a;

        public c(String str) {
            this.f4266a = com.bytedance.android.live.schema.helper.b.a(str);
        }

        @Override // com.bytedance.android.live.schema.convert.core.SchemaParsing
        public boolean a(String str) {
            Uri uri = this.f4266a;
            return uri != null && com.bytedance.android.live.schema.helper.b.a(uri, str);
        }

        @Override // com.bytedance.android.live.schema.convert.core.SchemaParsing
        public <O> O a(String str, O o) {
            if (ZeusTransformUtils.instanceOf(o, Integer.class)) {
                return (O) ZeusTransformUtils.preCheckCast(Integer.valueOf(bg.a(com.bytedance.android.live.schema.helper.b.b(this.f4266a, str), ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).intValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, Boolean.class)) {
                return (O) ZeusTransformUtils.preCheckCast(bg.a(com.bytedance.android.live.schema.helper.b.b(this.f4266a, str), ((Boolean) ZeusTransformUtils.preCheckCast(o, Boolean.class, "com.byted.broadcast.lite")).booleanValue()), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(o, String.class)) {
                return (O) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.schema.helper.b.b(this.f4266a, str), Object.class, "com.byted.broadcast.lite");
            }
            com.bytedance.android.live.core.b.a.e("HybridParsing", "type is error " + o);
            return o;
        }
    }

    /* compiled from: HybridParsing.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J'\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\u0004\b\u0000\u0010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u0002H\u000bH\u0016¢\u0006\u0002\u0010\rR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/schema/convert/core/HybridParsing$BundleParamHandler;", "Lcom/bytedance/android/live/schema/convert/core/SchemaParsing;", "bundle", "Landroid/os/Bundle;", "(Landroid/os/Bundle;)V", "mBundle", "canParsing", "", "key", "", "parsing", "O", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.a.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements SchemaParsing {

        /* renamed from: a, reason: collision with root package name */
        private final Bundle f4264a;

        public a(Bundle bundle) {
            this.f4264a = bundle;
        }

        @Override // com.bytedance.android.live.schema.convert.core.SchemaParsing
        public boolean a(String str) {
            Bundle bundle = this.f4264a;
            return (bundle != null ? bundle.get(str) : null) != null;
        }

        @Override // com.bytedance.android.live.schema.convert.core.SchemaParsing
        public <O> O a(String str, O o) {
            try {
                if (ZeusTransformUtils.instanceOf(o, Integer.class)) {
                    Bundle bundle = this.f4264a;
                    if (ZeusTransformUtils.instanceOf(bundle != null ? bundle.get(str) : null, Boolean.class)) {
                        return (O) ZeusTransformUtils.preCheckCast(Integer.valueOf(this.f4264a.getBoolean(str) ? 1 : 0), Object.class, "com.byted.broadcast.lite");
                    }
                    Bundle bundle2 = this.f4264a;
                    return (O) ZeusTransformUtils.preCheckCast(bundle2 != null ? Integer.valueOf(bundle2.getInt(str, ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).intValue())) : null, Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(o, Boolean.class)) {
                    Bundle bundle3 = this.f4264a;
                    return (O) ZeusTransformUtils.preCheckCast(bundle3 != null ? Boolean.valueOf(bundle3.getBoolean(str, ((Boolean) ZeusTransformUtils.preCheckCast(o, Boolean.class, "com.byted.broadcast.lite")).booleanValue())) : null, Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(o, String.class)) {
                    Bundle bundle4 = this.f4264a;
                    return (O) ZeusTransformUtils.preCheckCast(bundle4 != null ? bundle4.getString(str, (String) ZeusTransformUtils.preCheckCast(o, String.class, "com.byted.broadcast.lite")) : null, Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(o, Float.class)) {
                    Bundle bundle5 = this.f4264a;
                    return (O) ZeusTransformUtils.preCheckCast(bundle5 != null ? Float.valueOf(bundle5.getFloat(str, ((Number) ZeusTransformUtils.preCheckCast(o, Number.class, "com.byted.broadcast.lite")).floatValue())) : null, Object.class, "com.byted.broadcast.lite");
                }
                Bundle bundle6 = this.f4264a;
                if (bundle6 != null) {
                    return (O) bundle6.get(str);
                }
                return null;
            } catch (Exception e) {
                com.bytedance.android.live.core.b.a.b("HybridParsing", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                com.bytedance.android.live.core.b.a.e("HybridParsing", "type is error " + o);
                return o;
            }
        }
    }
}
