package com.bytedance.android.livesdk.ktvapi;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.pushstream.b;
import com.bytedance.ies.sdk.widgets.Widget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IKtvService extends IService {
    void changeKtvVolume(float f);

    Widget getKtvAnchorWidget(b bVar);

    AbsKtvAudienceWidget getKtvAudienceWidget();

    boolean isInKtv();

    void restoreKtvVolume();
}
