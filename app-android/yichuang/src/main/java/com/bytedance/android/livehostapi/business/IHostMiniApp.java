package com.bytedance.android.livehostapi.business;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.miniapp.AnchorLiveData;
import com.bytedance.android.livehostapi.business.depend.miniapp.MiniAppParams;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostMiniApp extends IService {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface MiniAppPreloadListener {
        void onError(String str);
    }

    boolean openMiniApp(Context context, String str, boolean z, MiniAppParams miniAppParams, AnchorLiveData anchorLiveData);

    void preloadMiniApp(String str, Map<String, String> map, MiniAppPreloadListener miniAppPreloadListener);
}
