package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.ktvapi.AbsKtvAudienceWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.ies.sdk.widgets.Widget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class KtvServiceDummy implements IKtvService {
    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void changeKtvVolume(float f) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget getKtvAnchorWidget(com.bytedance.android.live.pushstream.b bVar) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public AbsKtvAudienceWidget getKtvAudienceWidget() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isInKtv() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void restoreKtvVolume() {
    }

    public KtvServiceDummy() {
        com.bytedance.android.live.m.e.a((Class<KtvServiceDummy>) IKtvService.class, this);
    }
}
