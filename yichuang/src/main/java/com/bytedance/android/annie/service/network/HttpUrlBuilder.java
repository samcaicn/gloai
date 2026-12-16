package com.bytedance.android.annie.service.network;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: HttpUrlBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0012J\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0013J\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0003J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\u0004¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/annie/service/network/HttpUrlBuilder;", "", "url", "", "(Ljava/lang/String;)V", "encoding", "getEncoding", "()Ljava/lang/String;", "setEncoding", "params", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getUrl", "setUrl", "addParam", "name", "value", "", "", "", "build", "toString", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HttpUrlBuilder {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1843a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<String, String> f1844b;

    /* renamed from: c, reason: collision with root package name */
    private String f1845c;
    private String d;

    /* compiled from: HttpUrlBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002J(\u0010\n\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\f2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/service/network/HttpUrlBuilder$Companion;", "", "()V", "ENCODING_UTF_8", "", "NAME_VALUE_SEPARATOR", "PARAMETER_SEPARATOR", "encode", "content", "encoding", "formatUrl", "parameters", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.network.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static final /* synthetic */ String a(a aVar, Map map, String str) {
            return aVar.a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), str);
        }

        private final String a(Map<String, String> map, String str) {
            String str2;
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            StringBuilder sb = new StringBuilder();
            Set keySet = map2.keySet();
            if (keySet == null || keySet.isEmpty()) {
                return "";
            }
            Iterator it = keySet.iterator();
            while (it.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                String a2 = ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(str3, str);
                String str4 = (String) ZeusTransformUtils.preCheckCast(map2.get(str3), String.class, "com.byted.broadcast.lite");
                if (str4 == null || (str2 = HttpUrlBuilder.f1843a.a(str4, str)) == null) {
                    str2 = "";
                }
                if (((CharSequence) ZeusTransformUtils.preCheckCast(sb, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    sb.append("&");
                }
                sb.append(a2);
                sb.append("=");
                sb.append(str2);
            }
            String sb2 = sb.toString();
            kotlin.jvm.internal.l.b(sb2, "result.toString()");
            return sb2;
        }

        private final String a(String str, String str2) {
            try {
                if (str2 == null) {
                    String encode = URLEncoder.encode(str, "ISO_8859_1");
                    kotlin.jvm.internal.l.b(encode, "URLEncoder.encode(content, \"ISO_8859_1\")");
                    return encode;
                }
                if (!kotlin.jvm.internal.l.a(str2, "null_encoding")) {
                    str = URLEncoder.encode(str, str2);
                }
                kotlin.jvm.internal.l.b(str, "if (encoding == \"null_en…ng)\n                    }");
                return str;
            } catch (UnsupportedEncodingException e) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite")), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public HttpUrlBuilder(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        this.f1844b = new HashMap<>();
        this.d = "UTF-8";
        this.f1845c = str;
    }

    public final HttpUrlBuilder a(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(str2, "value");
        ((Map) ZeusTransformUtils.preCheckCast(this.f1844b, Map.class, "com.byted.broadcast.lite")).put(str, str2);
        return this;
    }

    public final String a() {
        if (this.f1844b.isEmpty()) {
            return this.f1845c;
        }
        String a2 = a.a(f1843a, (Map) ZeusTransformUtils.preCheckCast(this.f1844b, Map.class, "com.byted.broadcast.lite"), this.d);
        String str = this.f1845c;
        if (str == null) {
            return a2;
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            return a2;
        }
        if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(this.f1845c, CharSequence.class, "com.byted.broadcast.lite"), '?', 0, false, 6, (Object) null) >= 0) {
            return this.f1845c + '&' + a2;
        }
        return this.f1845c + '?' + a2;
    }

    public String toString() {
        return a();
    }
}
