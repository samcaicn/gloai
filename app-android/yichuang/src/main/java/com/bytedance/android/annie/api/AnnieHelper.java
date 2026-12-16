package com.bytedance.android.annie.api;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: AnnieHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/api/AnnieHelper;", "", "()V", "LYNX_VIEW", "", "WEB_VIEW", "canHandle", "", "host", "createH5SchemeByUrl", "Landroid/net/Uri;", "url", "createLynxSchemeBuilderByUrl", "Landroid/net/Uri$Builder;", "createLynxSchemeByUrl", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieHelper f943a = new AnnieHelper();

    private AnnieHelper() {
    }

    @JvmStatic
    public static final Uri a(String str) {
        l.d(str, "url");
        Uri build = Uri.parse("sslocal://webcast_lynxview?hybrid_type=lynx").buildUpon().appendQueryParameter("url", str).build();
        l.b(build, "Uri.parse( \"sslocal://$L…meter(\"url\", url).build()");
        return build;
    }

    @JvmStatic
    public static final Uri b(String str) {
        l.d(str, "url");
        Uri build = Uri.parse("sslocal://webcast_webview?hybrid_type=h5").buildUpon().appendQueryParameter("url", str).build();
        l.b(build, "Uri.parse( \"sslocal://$W…meter(\"url\", url).build()");
        return build;
    }
}
