package com.ss.ugc.effectplatform.util;

import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.chromium.net.so.BuildConfig;

/* compiled from: ModelNameProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/ss/ugc/effectplatform/util/ModelNameProcessor;", "", "()V", "PATTERN_MD5", "", "PATTERN_SUFFIX", "PATTERN_VERSION", "getFullNameFromModelInfo", DBDefinition.SEGMENT_INFO, "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "getMD5OfModel", "sourceStr", "getNameOfModel", "getSizeOfModel", "", "getVersionOfModel", "isBigVersionEquals", "", "version1", "version2", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ModelNameProcessor {
    public static final ModelNameProcessor a = new ModelNameProcessor();

    private ModelNameProcessor() {
    }

    public final String a(String sourceStr) {
        kotlin.jvm.internal.l.d(sourceStr, "sourceStr");
        int b = kotlin.text.n.b((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), "/", 0, false, 6, (Object) null);
        int a2 = c.a.g.f.a.a(sourceStr, "_v[0-9]");
        int i = b + 1;
        if (StringUtil.a.a(sourceStr, i, a2)) {
            String substring = sourceStr.substring(i, a2);
            kotlin.jvm.internal.l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        int a3 = c.a.g.f.a.a(sourceStr, "\\.model|_model|\\.dat");
        if (a3 > 0 && a3 > b) {
            String substring2 = sourceStr.substring(i, a3);
            kotlin.jvm.internal.l.b(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring2;
        }
        String substring3 = sourceStr.substring(i, sourceStr.length());
        kotlin.jvm.internal.l.b(substring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring3;
    }

    public final String a(ModelInfo info) {
        kotlin.jvm.internal.l.d(info, "info");
        return info.getName() + "_v" + info.getVersion() + "_size" + info.getType() + "_md5" + com.ss.ugc.effectplatform.model.algorithm.c.a(info) + ".model";
    }

    public final String b(String sourceStr) {
        kotlin.jvm.internal.l.d(sourceStr, "sourceStr");
        kotlin.text.n.b((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), "/", 0, false, 6, (Object) null);
        int b = kotlin.text.n.b((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), "_v", 0, false, 6, (Object) null);
        int a2 = c.a.g.f.a.a(sourceStr, "\\.model|_model|\\.dat");
        if (b <= 0) {
            return BuildConfig.VERSION_NAME;
        }
        String substring = sourceStr.substring(b + 2, a2);
        kotlin.jvm.internal.l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final int c(String sourceStr) {
        int a2;
        kotlin.jvm.internal.l.d(sourceStr, "sourceStr");
        if (!kotlin.text.n.c((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("size", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
            return 0;
        }
        int b = kotlin.text.n.b((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), "size", 0, false, 6, (Object) null);
        if (kotlin.text.n.c((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("md5", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
            a2 = c.a.g.f.a.a(sourceStr, "_md5");
        } else {
            a2 = c.a.g.f.a.a(sourceStr, "\\.model|_model|\\.dat");
        }
        if (b >= a2) {
            return -1;
        }
        String substring = sourceStr.substring(b + 4, a2);
        kotlin.jvm.internal.l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        try {
            return Integer.parseInt(substring);
        } catch (Exception unused) {
            return -1;
        }
    }

    public final String d(String sourceStr) {
        kotlin.jvm.internal.l.d(sourceStr, "sourceStr");
        if (!kotlin.text.n.c((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("md5", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
            return null;
        }
        int a2 = kotlin.text.n.a((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), "md5", 0, false, 6, (Object) null);
        int b = kotlin.text.n.b((CharSequence) ZeusTransformUtils.preCheckCast(sourceStr, CharSequence.class, "com.byted.broadcast.lite"), "_model", 0, false, 6, (Object) null);
        String str = (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite");
        try {
            String substring = sourceStr.substring(a2 + 3, b);
            kotlin.jvm.internal.l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        } catch (Exception unused) {
            return str;
        }
    }

    public final boolean a(String version1, String version2) {
        kotlin.jvm.internal.l.d(version1, "version1");
        kotlin.jvm.internal.l.d(version2, "version2");
        boolean z = false;
        if (TextUtils.a.a(version1) || TextUtils.a.a(version2)) {
            return false;
        }
        if (TextUtils.a.a(version1, version2)) {
            return true;
        }
        try {
            String substring = version1.substring(0, kotlin.text.n.a((CharSequence) ZeusTransformUtils.preCheckCast(version1, CharSequence.class, "com.byted.broadcast.lite"), ".", 0, false, 6, (Object) null));
            kotlin.jvm.internal.l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String substring2 = version2.substring(0, kotlin.text.n.a((CharSequence) ZeusTransformUtils.preCheckCast(version1, CharSequence.class, "com.byted.broadcast.lite"), ".", 0, false, 6, (Object) null));
            kotlin.jvm.internal.l.b(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            z = TextUtils.a.a(substring, substring2);
        } catch (Exception unused) {
        }
        return z;
    }
}
