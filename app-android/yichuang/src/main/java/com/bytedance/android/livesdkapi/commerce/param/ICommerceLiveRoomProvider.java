package com.bytedance.android.livesdkapi.commerce.param;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdk.user.LoginParams;
import io.reactivex.Observer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ICommerceLiveRoomProvider {
    int flashTotal();

    IECEventParams getEventParams();

    ViewGroup getLeftAnchorLayout();

    ILivePromotionActionListener getLivePromotionActionListener();

    String getSecAuthorId();

    IToggle getToggle();

    boolean insertLegalMessage(long j, String str);

    boolean isAnchor();

    boolean isAnchorWithCommercePermission();

    boolean isDLiveRoom();

    boolean isFollowedBroadcast();

    boolean isLogin();

    boolean isRoomHasCommerceGoods();

    boolean isRoomPortraitMode();

    void login(Context context, LoginParams loginParams, Observer<h> observer);

    boolean roomHasInitGoods();

    void takeLiveRoomScreenshot(ConfigObserver<String, String> configObserver);

    int total();
}
