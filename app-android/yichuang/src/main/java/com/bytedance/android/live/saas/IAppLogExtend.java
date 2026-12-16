package com.bytedance.android.live.saas;

import android.content.Context;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IAppLogExtend extends IAppLog {
    void ObserveOaidChanged(OaidChangedCallback oaidChangedCallback);

    String getOaid(Context context);
}
