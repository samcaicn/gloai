package com.bytedance.android.annie.service.scheme;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieSchemeHandlerService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/scheme/AnnieSchemeHandlerService;", "Lcom/bytedance/android/annie/service/scheme/ISchemeHandlerService;", "()V", "handle", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.p.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieSchemeHandlerService implements ISchemeHandlerService {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieSchemeHandlerService f1876a = new AnnieSchemeHandlerService();

    private AnnieSchemeHandlerService() {
    }

    @Override // com.bytedance.android.annie.service.scheme.ISchemeHandlerService
    public boolean a(Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(uri, "uri");
        return ((ISchemeHandlerService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(ISchemeHandlerService.class), ISchemeHandlerService.class, "com.byted.broadcast.lite")).a(context2, uri);
    }
}
