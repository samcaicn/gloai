package com.bytedance.android.liveadplugin;

import android.content.Context;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface ILiveAdApi {
    Object call(String str, HashMap<String, String> hashMap);

    String getAdToken();

    int getState();

    void init(Context context, String str);
}
