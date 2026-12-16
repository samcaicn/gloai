package com.ss.ugc.effectplatform.util;

import android.net.Uri;
import kotlin.Metadata;

/* compiled from: UriUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/ss/ugc/effectplatform/util/UriUtil;", "", "()V", "parse", "", "filePath", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.w, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class UriUtil {
    public static final UriUtil a = new UriUtil();

    private UriUtil() {
    }

    public final String a(String filePath) {
        kotlin.jvm.internal.l.d(filePath, "filePath");
        String uri = Uri.parse(filePath).toString();
        kotlin.jvm.internal.l.b(uri, "Uri.parse(filePath).toString()");
        return uri;
    }
}
