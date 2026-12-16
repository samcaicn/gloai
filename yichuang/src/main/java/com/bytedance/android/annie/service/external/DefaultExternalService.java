package com.bytedance.android.annie.service.external;

import android.webkit.WebResourceResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: DefaultExternalService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\nH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0016\u0010\u0014\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/annie/service/external/DefaultExternalService;", "Lcom/bytedance/android/annie/service/external/IExternalService;", "()V", "createJsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "context", "Landroid/content/Context;", "jsb2", "getHeaderMap", "", "", "url", "getHostGeckoCacheDir", "getSafeJsbHostList", "", "getShareCookie", "initXBridge", "", "interceptRequest", "Landroid/webkit/WebResourceResponse;", "setCachePrefix", "patterns", "Ljava/util/regex/Pattern;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.g.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultExternalService implements IExternalService {
    @Override // com.bytedance.android.annie.service.external.IExternalService
    public void a(List<Pattern> list) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), "patterns");
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public WebResourceResponse b(String str) {
        return null;
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public String b() {
        return null;
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public void c() {
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public Map<String, String> a(String str) {
        l.d(str, "url");
        return ak.a();
    }

    @Override // com.bytedance.android.annie.service.external.IExternalService
    public List<String> a() {
        return s.a();
    }
}
