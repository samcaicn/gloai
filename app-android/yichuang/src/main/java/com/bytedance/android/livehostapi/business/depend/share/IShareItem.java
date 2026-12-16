package com.bytedance.android.livehostapi.business.depend.share;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.business.depend.share.IShareAble;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IShareItem extends Serializable {
    boolean canShare();

    String getDisplayName();

    String getDotName();

    ImageModel getImageModel();

    String getKey();

    int getResId();

    IShareAble.SharePlatform getSharePlatform();

    boolean showRedDot();
}
