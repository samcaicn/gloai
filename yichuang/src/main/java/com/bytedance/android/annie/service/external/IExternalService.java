package com.bytedance.android.annie.service.external;

import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.service.IAnnieService;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* compiled from: IExternalService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\tH&J\n\u0010\u000b\u001a\u0004\u0018\u00010\tH&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rH&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\n\u001a\u00020\tH&J\b\u0010\u000f\u001a\u00020\u0010H&J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH&J\u0016\u0010\u0013\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\rH&¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/annie/service/external/IExternalService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "createJsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "context", "Landroid/content/Context;", "jsb2", "getHeaderMap", "", "", "url", "getHostGeckoCacheDir", "getSafeJsbHostList", "", "getShareCookie", "initXBridge", "", "interceptRequest", "Landroid/webkit/WebResourceResponse;", "setCachePrefix", "patterns", "Ljava/util/regex/Pattern;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.g.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IExternalService extends IAnnieService {
    List<String> a();

    Map<String, String> a(String str);

    void a(List<Pattern> list);

    WebResourceResponse b(String str);

    String b();

    void c();
}
