package com.bytedance.android.livesdkapi.jsb;

import android.view.View;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IExternalLiveAnnieComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH&J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J0\u0010\n\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u000f2\u0006\u0010\u000b\u001a\u00020\u00072\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f0\u0011H&J\b\u0010\u0012\u001a\u00020\u0005H&J'\u0010\u0013\u001a\u00020\u0005\"\b\b\u0000\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u0002H\u0014H&¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u00052\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH&¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveAnnieComponent;", "", "getHybridView", "Landroid/view/View;", "load", "", "url", "", "m", "", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", Api.KEY_V1, Api.COL_PARAM, "(Ljava/lang/String;Ljava/lang/Object;)V", "updateData", "data", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IExternalLiveAnnieComponent {
    View getHybridView();

    void load(String url, Map<String, ? extends Object> m);

    void registerMethod(String str, e.b bVar);

    <P, R> void registerMethod(String str, f<P, R> fVar);

    void release();

    <T> void sendJsEvent(String event, T params);

    void updateData(Map<String, ? extends Object> data);
}
