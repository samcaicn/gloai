package com.bytedance.android.livesdkapi.depend.model.feed;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IFeedItem {
    User getItemAuthor();

    String getItemCoverColor();

    ImageModel getItemCoverImage();

    long getItemId();
}
