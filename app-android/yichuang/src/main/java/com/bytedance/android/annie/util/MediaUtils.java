package com.bytedance.android.annie.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: MediaUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ$\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/util/MediaUtils;", "", "()V", "copyFileToGallery", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "path", "", "isImage", "", "inputUri", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MediaUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final MediaUtils f1587a = new MediaUtils();

    private MediaUtils() {
    }

    public final Uri a(Context context, String str, boolean z) {
        Uri b2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "path");
        File file = new File(str);
        if (z) {
            b2 = b.a(context2, file.getName());
        } else {
            b2 = b.b(context2, file.getName());
        }
        if (b2 == null) {
            return null;
        }
        try {
            o.a aVar = o.a;
            b.a((InputStream) ZeusTransformUtils.preCheckCast(new FileInputStream(str), InputStream.class, "com.byted.broadcast.lite"), context2.getContentResolver().openOutputStream(b2));
            o.f(Boolean.valueOf(b.b(str)));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
        if (b.a(context2, b2)) {
            context2.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", b2));
        }
        return b2;
    }
}
