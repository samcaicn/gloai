package com.bytedance.android.live.schema.convert;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.schema.convert.core.HybridParsing;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: ParamsContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/schema/convert/ParamsContext;", "", "url", "", "uri", "Landroid/net/Uri;", "bundle", "Landroid/os/Bundle;", "hybridParsing", "Lcom/bytedance/android/live/schema/convert/core/HybridParsing;", "(Ljava/lang/String;Landroid/net/Uri;Landroid/os/Bundle;Lcom/bytedance/android/live/schema/convert/core/HybridParsing;)V", "getBundle", "()Landroid/os/Bundle;", "setBundle", "(Landroid/os/Bundle;)V", "getHybridParsing", "()Lcom/bytedance/android/live/schema/convert/core/HybridParsing;", "setHybridParsing", "(Lcom/bytedance/android/live/schema/convert/core/HybridParsing;)V", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ParamsContext {

    /* renamed from: a, reason: collision with root package name */
    private String f4277a;

    /* renamed from: b, reason: collision with root package name */
    private Uri f4278b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f4279c;
    private HybridParsing d;

    public ParamsContext() {
        this(null, null, null, null, 15, null);
    }

    public ParamsContext(String str, Uri uri, Bundle bundle, HybridParsing hybridParsing) {
        this.f4277a = str;
        this.f4278b = uri;
        this.f4279c = bundle;
        this.d = hybridParsing;
    }

    public /* synthetic */ ParamsContext(String str, Uri uri, Bundle bundle, HybridParsing hybridParsing, int i, g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, "com.byted.broadcast.lite") : uri, (i & 4) != 0 ? (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite") : bundle, (i & 8) != 0 ? (HybridParsing) ZeusTransformUtils.preCheckCast((Object) null, HybridParsing.class, "com.byted.broadcast.lite") : hybridParsing);
    }

    /* renamed from: a, reason: from getter */
    public final String getF4277a() {
        return this.f4277a;
    }

    /* renamed from: b, reason: from getter */
    public final Uri getF4278b() {
        return this.f4278b;
    }

    /* renamed from: c, reason: from getter */
    public final Bundle getF4279c() {
        return this.f4279c;
    }

    /* renamed from: d, reason: from getter */
    public final HybridParsing getD() {
        return this.d;
    }
}
