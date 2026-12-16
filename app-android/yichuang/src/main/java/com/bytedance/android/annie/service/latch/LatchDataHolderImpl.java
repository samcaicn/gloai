package com.bytedance.android.annie.service.latch;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.bytedance.android.annie.card.web.WebComponent;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.param.AnnieParamHelper;
import com.bytedance.android.annie.param.GlobalPropsParams;
import com.bytedance.android.annie.param.r;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.data.DataProviderService;
import com.bytedance.android.annie.service.data.DataShareRegisterCenter;
import com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService;
import com.bytedance.android.latch.Latch;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.o;
import kotlin.p;

/* compiled from: LatchDataHolderImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchDataHolderImpl;", "Lcom/bytedance/android/latch/Latch$DataHolder;", "context", "Landroid/content/Context;", "schema", "Landroid/net/Uri;", "url", "", "annieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Lcom/bytedance/android/annie/param/AnnieContext;)V", "globalProps", "", "", "getGlobalProps", "()Ljava/util/Map;", "globalProps$delegate", "Lkotlin/Lazy;", "stateCache", "", "Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;", "valueCache", "getFromInitialProps", "key", "obtainFrozenState", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.latch.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchDataHolderImpl implements Latch.b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1810a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, Object> f1811b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, IDataProvider<?>> f1812c;
    private final kotlin.g d;
    private final Context e;
    private final Uri f;
    private final String g;
    private final AnnieContext h;

    @Override // com.bytedance.android.latch.Latch.b
    public Map<String, Object> a() {
        return (Map) ZeusTransformUtils.preCheckCast(this.d.a(), Map.class, "com.byted.broadcast.lite");
    }

    public LatchDataHolderImpl(Context context, Uri uri, String str, AnnieContext annieContext) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(uri, "schema");
        l.d(str, "url");
        l.d(annieContext, "annieContext");
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = uri;
        this.g = str;
        this.h = annieContext;
        this.f1811b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.f1812c = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LatchDataHolderImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.latch.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<Map<String, ? extends Object>> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, Object> invoke() {
            GlobalPropsParams a2;
            Map<String, Object> a3;
            String authority = LatchDataHolderImpl.this.f.getAuthority();
            if (authority == null) {
                authority = "";
            }
            int hashCode = authority.hashCode();
            if (hashCode == 469921128) {
                if (authority.equals("webcast_lynxview")) {
                    a2 = ((IInternalLynxService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IInternalLynxService.class), IInternalLynxService.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LatchDataHolderImpl.this.e, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LatchDataHolderImpl.this.f.toString(), LatchDataHolderImpl.this.g, "", LatchDataHolderImpl.this.h, false);
                }
                a2 = null;
            } else {
                if (hashCode == 1435311181 && authority.equals("webcast_webview")) {
                    a2 = WebComponent.f1389b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LatchDataHolderImpl.this.e, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LatchDataHolderImpl.this.f.toString(), LatchDataHolderImpl.this.g, LatchDataHolderImpl.f1810a.a(LatchDataHolderImpl.this.f), "", LatchDataHolderImpl.this.h, false);
                }
                a2 = null;
            }
            return (a2 == null || (a3 = AnnieParamHelper.f1456a.a(a2)) == null) ? ak.a() : a3;
        }
    }

    @Override // com.bytedance.android.latch.Latch.b
    public Object a(String str) {
        Object l;
        l.d(str, "key");
        Object obj = this.f1811b.get(str);
        if (obj != null) {
            return obj;
        }
        n<String, String> a2 = DataProviderService.f1697a.a(str);
        if (a2 == null) {
            return null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(a2.c(), String.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast(a2.d(), String.class, "com.byted.broadcast.lite");
        IDataProvider<?> b2 = b(str2);
        if (b2 == null) {
            return null;
        }
        JsonElement b3 = b2.b(str3);
        if (ZeusTransformUtils.instanceOf(b3, JsonPrimitive.class)) {
            if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(b3, JsonPrimitive.class, "com.byted.broadcast.lite")).isString()) {
                l = ((JsonPrimitive) ZeusTransformUtils.preCheckCast(b3, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsString();
            } else if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(b3, JsonPrimitive.class, "com.byted.broadcast.lite")).isNumber()) {
                double asDouble = ((JsonPrimitive) ZeusTransformUtils.preCheckCast(b3, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsDouble();
                if (asDouble - Math.floor(asDouble) < 1.0E-10d) {
                    l = Long.valueOf((long) asDouble);
                } else {
                    l = Double.valueOf(asDouble);
                }
            } else {
                if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(b3, JsonPrimitive.class, "com.byted.broadcast.lite")).isBoolean()) {
                    l = Boolean.valueOf(((JsonPrimitive) ZeusTransformUtils.preCheckCast(b3, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsBoolean());
                }
                l = null;
            }
        } else if (ZeusTransformUtils.instanceOf(b3, JsonObject.class)) {
            l = r.a((JsonObject) ZeusTransformUtils.preCheckCast(b3, JsonObject.class, "com.byted.broadcast.lite"));
        } else {
            if (ZeusTransformUtils.instanceOf(b3, JsonArray.class)) {
                l = s.l((Iterable) ZeusTransformUtils.preCheckCast(b3, Iterable.class, "com.byted.broadcast.lite"));
            }
            l = null;
        }
        if (l == null) {
            return null;
        }
        this.f1811b.put(str, l);
        return l;
    }

    private final IDataProvider<?> b(String str) {
        IDataProvider<?> iDataProvider = (IDataProvider) ZeusTransformUtils.preCheckCast(this.f1812c.get(str), IDataProvider.class, "com.byted.broadcast.lite");
        if (iDataProvider != null) {
            return iDataProvider;
        }
        IDataProvider iDataProvider2 = (IDataProvider) ZeusTransformUtils.preCheckCast(DataShareRegisterCenter.f1712a.a().get(str), IDataProvider.class, "com.byted.broadcast.lite");
        if (iDataProvider2 == null) {
            return null;
        }
        IDataProvider<?> c2 = iDataProvider2.c();
        this.f1812c.put(str, c2);
        return c2;
    }

    /* compiled from: LatchDataHolderImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/service/latch/LatchDataHolderImpl$Companion;", "", "()V", "createQueryJsonObject", "Lcom/google/gson/JsonObject;", "Landroid/net/Uri;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.latch.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JsonObject a(Uri uri) {
            JsonObject jsonObject = new JsonObject();
            try {
                o.a aVar = o.a;
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                l.b(queryParameterNames, "queryParameterNames");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(queryParameterNames, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    jsonObject.addProperty(str, uri.getQueryParameter(str));
                }
                o.f(ab.a);
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                o.f(p.a(th));
            }
            return jsonObject;
        }
    }
}
