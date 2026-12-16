package com.bytedance.android.annie.scheme.convert;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.annie.scheme.convert.core.HybridParsing;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: ParamsContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/annie/scheme/convert/ParamsContext;", "", "url", "", "uri", "Landroid/net/Uri;", "bundle", "Landroid/os/Bundle;", "hybridParsing", "Lcom/bytedance/android/annie/scheme/convert/core/HybridParsing;", "(Ljava/lang/String;Landroid/net/Uri;Landroid/os/Bundle;Lcom/bytedance/android/annie/scheme/convert/core/HybridParsing;)V", "getBundle", "()Landroid/os/Bundle;", "setBundle", "(Landroid/os/Bundle;)V", "getHybridParsing", "()Lcom/bytedance/android/annie/scheme/convert/core/HybridParsing;", "setHybridParsing", "(Lcom/bytedance/android/annie/scheme/convert/core/HybridParsing;)V", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ParamsContext {

    /* renamed from: a, reason: collision with root package name */
    private String f1545a;

    /* renamed from: b, reason: collision with root package name */
    private Uri f1546b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f1547c;
    private HybridParsing d;

    public ParamsContext() {
        this(null, null, null, null, 15, null);
    }

    public ParamsContext(String str, Uri uri, Bundle bundle, HybridParsing hybridParsing) {
        this.f1545a = str;
        this.f1546b = uri;
        this.f1547c = bundle;
        this.d = hybridParsing;
    }

    public /* synthetic */ ParamsContext(String str, Uri uri, Bundle bundle, HybridParsing hybridParsing, int i, g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, "com.byted.broadcast.lite") : uri, (i & 4) != 0 ? (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite") : bundle, (i & 8) != 0 ? (HybridParsing) ZeusTransformUtils.preCheckCast((Object) null, HybridParsing.class, "com.byted.broadcast.lite") : hybridParsing);
    }

    /* renamed from: a, reason: from getter */
    public final String getF1545a() {
        return this.f1545a;
    }

    /* renamed from: b, reason: from getter */
    public final Uri getF1546b() {
        return this.f1546b;
    }

    /* renamed from: c, reason: from getter */
    public final Bundle getF1547c() {
        return this.f1547c;
    }

    /* renamed from: d, reason: from getter */
    public final HybridParsing getD() {
        return this.d;
    }
}
