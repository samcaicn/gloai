package com.bytedance.android.livesdkapi.service;

import android.view.View;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IExternalLynxComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J0\u0010\u000e\u001a\u00020\u0005\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\n0\u000fH&J\b\u0010\u0010\u001a\u00020\u0005H&J\b\u0010\u0011\u001a\u00020\u0005H&J(\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0014H&J'\u0010\u0015\u001a\u00020\u0005\"\b\b\u0000\u0010\u0016*\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u0002H\u0016H&¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00052\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014H&J0\u0010\u001a\u001a\u00020\u00052\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdkapi/service/IExternalLynxComponent;", "", "getHybridView", "Landroid/view/View;", "loadUrl", "", "url", "", "registerStatefulMethod", "P", "R", "name", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "registerStatelessMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "reload", "renderTemplate", "args", "", "sendJsEvent", "T", Api.KEY_V1, Api.COL_PARAM, "(Ljava/lang/String;Ljava/lang/Object;)V", "updateData", "toTemplate", "", "templateAlias", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IExternalLynxComponent {
    View getHybridView();

    void loadUrl(String url);

    <P, R> void registerStatefulMethod(String str, e.b bVar);

    <P, R> void registerStatelessMethod(String str, f<P, R> fVar);

    void release();

    void reload();

    void renderTemplate(String url, Map<String, ? extends Object> args);

    <T> void sendJsEvent(String event, T params);

    void updateData(Map<String, ? extends Object> args);

    void updateData(Map<String, ? extends Object> args, boolean toTemplate, String templateAlias);
}
