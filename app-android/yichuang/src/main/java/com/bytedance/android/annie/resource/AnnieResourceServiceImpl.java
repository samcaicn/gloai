package com.bytedance.android.annie.resource;

import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.service.resource.IResourceService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieResourceServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieResourceServiceImpl;", "Lcom/bytedance/android/annie/service/resource/IResourceService;", "()V", "getAllChannels", "", "", "getAllLocalChannels", "getLynxRedirectImageUrl", "url", "loadResource", "Landroid/webkit/WebResourceResponse;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieResourceServiceImpl implements IResourceService {
    @Override // com.bytedance.android.annie.service.resource.IResourceService
    public WebResourceResponse a(String str) {
        l.d(str, "url");
        return AnnieResourceInterceptor.f1510a.a(null, str);
    }

    @Override // com.bytedance.android.annie.service.resource.IResourceService
    public String b(String str) {
        return AnnieResourceInterceptor.f1510a.a(str);
    }

    @Override // com.bytedance.android.annie.service.resource.IResourceService
    public List<String> a() {
        return AnnieResourceInterceptor.f1510a.a();
    }
}
