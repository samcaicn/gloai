package com.bytedance.android.live.base.api;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IOuterLiveServiceWrapper extends IOuterLiveRoomServiceWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.IOuterLiveService";

    boolean canHandleScheme(Uri uri);

    void enterLiveRoom(Context context, long j, Bundle bundle);

    boolean handleSchema(Context context, Uri uri);

    ILiveOuterPreviewCoverViewWrapper makePreviewCoverView(Context context, Bundle bundle);
}
