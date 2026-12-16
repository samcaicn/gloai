package com.bytedance.android.annie.service.resource;

import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieResourceLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/service/resource/AnnieResourceLoader;", "Lcom/bytedance/android/annie/service/resource/IResourceService;", "()V", "getAllChannels", "", "", "getAllLocalChannels", "getLynxRedirectImageUrl", "url", "loadResource", "Landroid/webkit/WebResourceResponse;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.o.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieResourceLoader implements IResourceService {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieResourceLoader f1868a = new AnnieResourceLoader();

    private AnnieResourceLoader() {
    }

    @Override // com.bytedance.android.annie.service.resource.IResourceService
    public WebResourceResponse a(String str) {
        l.d(str, "url");
        d<Boolean> dVar = a.H;
        l.b(dVar, "AnnieConfigSettingKeys.OFFLINE_SWITCH");
        Boolean a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.OFFLINE_SWITCH.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return ((IResourceService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IResourceService.class), IResourceService.class, "com.byted.broadcast.lite")).a(str);
        }
        return null;
    }

    @Override // com.bytedance.android.annie.service.resource.IResourceService
    public String b(String str) {
        return ((IResourceService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IResourceService.class), IResourceService.class, "com.byted.broadcast.lite")).b(str);
    }

    @Override // com.bytedance.android.annie.service.resource.IResourceService
    public List<String> a() {
        return ((IResourceService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IResourceService.class), IResourceService.class, "com.byted.broadcast.lite")).a();
    }
}
