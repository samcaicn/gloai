package com.bytedance.android.openbroadcast.plugin.auth.utils;

import com.bytedance.android.livehostapi.IBaseHostService;
import com.bytedance.android.openlive.IHostServiceTransformer;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ServiceTransformer.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/auth/utils/ServiceTransformer;", "Lcom/bytedance/android/openlive/IHostServiceTransformer;", "()V", "transform", "Lcom/bytedance/android/livehostapi/IBaseHostService;", "host", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ServiceTransformer implements IHostServiceTransformer {
    public static final ServiceTransformer INSTANCE = new ServiceTransformer();

    private ServiceTransformer() {
    }

    @Override // com.bytedance.android.openlive.IHostServiceTransformer
    public IBaseHostService transform(IBaseHostService host) {
        l.e(host, "host");
        return new ProxyHostService(host);
    }
}
