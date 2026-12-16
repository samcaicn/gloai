package com.bytedance.android.annie.api.schema;

import android.net.Uri;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: FallbackUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0004H\u0007¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/api/schema/FallbackUtil;", "", "()V", "appendParamsToUrlAndFallbackUrl", "", "url", "params", "", "getHttpUrl", "scheme", "isHttpScheme", "", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.g.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FallbackUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final FallbackUtil f970a = new FallbackUtil();

    private FallbackUtil() {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0073 A[Catch: all -> 0x0197, TryCatch #0 {all -> 0x0197, blocks: (B:7:0x0027, B:9:0x0054, B:11:0x0062, B:15:0x006c, B:19:0x0073, B:21:0x0079, B:25:0x007f, B:26:0x00a8, B:28:0x00ae, B:31:0x00c1, B:36:0x00c5, B:37:0x00d9, B:39:0x00df, B:41:0x00f3, B:42:0x0103, B:44:0x0109, B:46:0x0127, B:48:0x0144, B:53:0x015a, B:61:0x0178, B:63:0x017e, B:66:0x0187), top: B:6:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String a(java.lang.String r12, java.util.Map<java.lang.String, java.lang.String> r13) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.api.schema.FallbackUtil.a(java.lang.String, java.util.Map):java.lang.String");
    }

    @JvmStatic
    public static final boolean a(String str) {
        l.d(str, "scheme");
        return n.b(str, "http", false, 2, (Object) null);
    }

    @JvmStatic
    public static final String b(String str) {
        Object f;
        l.d(str, "scheme");
        if (a(str)) {
            return str;
        }
        try {
            o.a aVar = o.a;
            f = o.f(Uri.parse(str).getQueryParameter("url"));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(f, String.class, "com.byted.broadcast.lite");
        return str2 != null ? str2 : "";
    }
}
