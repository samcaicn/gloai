package com.bytedance.android.live.network.api;

import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.tools.pbadapter.a.b;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface INetworkService extends IService, IHostNetwork {
    <T> b<T> getProtoDecoder(Class<T> cls);

    void injectProtoDecoders(Map<Class, b> map);

    void loadNinePatchDrawable(ImageModel imageModel, View view, boolean z, Runnable runnable);

    void putCommonParams(Map<String, String> map);
}
