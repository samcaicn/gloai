package com.bytedance.android.annie.service.prefetch;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.resource.ResourceHelper;
import com.bytedance.falconx.loader.GeckoResLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;

/* compiled from: AnnieGeckoResLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/AnnieGeckoResLoader;", "Lcom/bytedance/android/annie/service/prefetch/IAnnieGeckoResLoader;", "()V", "file", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "file$delegate", "Lkotlin/Lazy;", "resourceLoader", "Lcom/bytedance/falconx/loader/GeckoResLoader;", "getInputStream", "Ljava/io/InputStream;", "relativePath", "", "channel", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieGeckoResLoader {

    /* renamed from: a, reason: collision with root package name */
    private final g f1732a = h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1734a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: b, reason: collision with root package name */
    private final GeckoResLoader f1733b = new GeckoResLoader((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ResourceHelper.a(null, 1, null), a());

    private final File a() {
        return (File) ZeusTransformUtils.preCheckCast(this.f1732a.a(), File.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AnnieGeckoResLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<File> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1734a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return new File(ResourceHelper.a());
        }
    }

    public InputStream a(String str, String str2) {
        Object f;
        l.d(str, "relativePath");
        l.d(str2, "channel");
        try {
            o.a aVar = o.a;
            f = o.f(((AnnieGeckoResLoader) ZeusTransformUtils.preCheckCast(this, AnnieGeckoResLoader.class, "com.byted.broadcast.lite")).f1733b.getInputStream(str2 + '/' + str));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        return (InputStream) ZeusTransformUtils.preCheckCast(f, InputStream.class, "com.byted.broadcast.lite");
    }
}
