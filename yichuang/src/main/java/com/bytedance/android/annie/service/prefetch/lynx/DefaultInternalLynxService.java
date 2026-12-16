package com.bytedance.android.annie.service.prefetch.lynx;

import android.content.Context;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.param.GlobalPropsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InternalLynxService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0016J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/lynx/DefaultInternalLynxService;", "Lcom/bytedance/android/annie/service/prefetch/lynx/IInternalLynxService;", "()V", "createGlobalProps", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "context", "Landroid/content/Context;", "originSchema", "", "url", "containerId", "annieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "isOffline", "", "getLynxVersion", "getTemplateUrl", "view", "Landroid/view/View;", "internalLog", "", "level", "", "tag", NotificationCompat.CATEGORY_MESSAGE, "isLynxView", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultInternalLynxService implements IInternalLynxService {
    @Override // com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService
    public GlobalPropsParams a(Context context, String str, String str2, String str3, AnnieContext annieContext, boolean z) {
        l.d(str2, "url");
        l.d(str3, "containerId");
        l.d(annieContext, "annieContext");
        return null;
    }

    @Override // com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService
    public void a(int i, String str, String str2) {
        l.d(str, "tag");
        l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
    }

    @Override // com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService
    public boolean a(View view) {
        return false;
    }

    @Override // com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService
    public String b(View view) {
        return null;
    }
}
