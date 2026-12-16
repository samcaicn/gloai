package com.bytedance.android.annie.scheme.helper;

import android.net.Uri;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;

/* compiled from: UriParseUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/annie/scheme/helper/UriParseUtils;", "", "()V", "getQueryParamMap", "", "", "originUri", "Landroid/net/Uri;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class UriParseUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final UriParseUtils f1553a = new UriParseUtils();

    private UriParseUtils() {
    }

    @JvmStatic
    public static final Map<String, String> a(Uri uri) {
        String encodedQuery;
        String str;
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        if (uri != null && (encodedQuery = uri.getEncodedQuery()) != null) {
            Iterator it = n.b((CharSequence) ZeusTransformUtils.preCheckCast(encodedQuery, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                List b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite"), new String[]{"="}, false, 0, 6, (Object) null);
                StringBuilder sb = new StringBuilder();
                if (b2.size() > 1) {
                    str = (String) ZeusTransformUtils.preCheckCast(b2.get(0), String.class, "com.byted.broadcast.lite");
                    sb.append((String) ZeusTransformUtils.preCheckCast(b2.get(1), String.class, "com.byted.broadcast.lite"));
                    if (b2.size() > 2) {
                        int size = b2.size();
                        for (int i = 2; i < size; i++) {
                            sb.append("=");
                            sb.append((String) ZeusTransformUtils.preCheckCast(b2.get(i), String.class, "com.byted.broadcast.lite"));
                        }
                    }
                } else {
                    str = "";
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    map.put(str, Uri.decode(sb.toString()));
                }
            }
        }
        return map;
    }
}
