package com.bytedance.android.livehostapi.business;

import android.content.Context;
import com.bytedance.android.livehostapi.business.IHostMiniApp;
import com.bytedance.android.livehostapi.business.depend.miniapp.AnchorLiveData;
import com.bytedance.android.livehostapi.business.depend.miniapp.MiniAppParams;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostMiniAppDummy implements IHostMiniApp {
    @Override // com.bytedance.android.livehostapi.business.IHostMiniApp
    public boolean openMiniApp(Context context, String str, boolean z, MiniAppParams miniAppParams, AnchorLiveData anchorLiveData) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostMiniApp
    public void preloadMiniApp(String str, Map<String, String> map, IHostMiniApp.MiniAppPreloadListener miniAppPreloadListener) {
    }
}
