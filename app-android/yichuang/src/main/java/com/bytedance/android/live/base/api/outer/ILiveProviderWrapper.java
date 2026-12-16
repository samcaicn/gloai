package com.bytedance.android.live.base.api.outer;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.api.outer.ILivePreviewLayoutWrapper;
import com.bytedance.android.live.base.api.outer.data.RoomInfoWrapper;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveProviderWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.ILiveProvider";

    String getCirculationData() throws Exception;

    ILivePreviewLayoutWrapper getILivePreviewLayout(ILivePreviewLayoutWrapper.BuilderWrapper builderWrapper);

    String getIdentity() throws Exception;

    ILiveViewWrapper getLiveView(Context context, int i, String str, boolean z, Bundle bundle);

    @Deprecated
    List<RoomInfoWrapper> getRoomInfoList(int i, int i2, int i3) throws Exception;

    List<RoomInfoWrapper> getRoomInfoList(int i, int i2, int i3, Bundle bundle) throws Exception;

    IStandalonePreviewViewWrapper makeStandalonePreviewView(Context context, int i, Bundle bundle);

    void reportShow(int i, String str, Bundle bundle);

    void startLive(Context context, int i, String str, Bundle bundle);
}
