package com.bytedance.android.live.browser.jsbridge.a.p000b;

import android.content.Context;
import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.core.utils.an;
import com.google.gson.JsonElement;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: NetworkState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/annie_state/static/NetworkState;", "Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;", "", "()V", "currentValue", "()Ljava/lang/Integer;", "key", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.a.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class NetworkState implements IDataProvider<Integer> {
    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement a(String str, JsonElement jsonElement) {
        l.d(str, "keyParam");
        l.d(jsonElement, "element");
        return IDataProvider.b.a(this, str, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement a(List<String> list, JsonElement jsonElement) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "paths");
        l.d(jsonElement, "element");
        return IDataProvider.b.a(this, (List<String>) list2, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public char b() {
        return IDataProvider.b.a(this);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement b(String str) {
        l.d(str, "key");
        return IDataProvider.b.a(this, str);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public IDataProvider<Integer> c() {
        return IDataProvider.b.b(this);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer d() {
        if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return 1;
        }
        return 0;
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public String c_() {
        return IStateObservingService.f.NETWORK.getI();
    }
}
