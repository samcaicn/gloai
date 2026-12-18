package com.bytedance.android.live.gift;

import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.IGiftWidget;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.log.model.y;
import com.bytedance.android.livesdkapi.depend.live.ILiveGiftService;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayControllerManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IGiftService extends ILiveGiftService {
    void clearAssets(String str);

    void downloadAssets(String str, long j, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e eVar, int i);

    com.bytedance.android.livesdk.gift.model.c findGiftById(long j);

    GiftExtraInfo findGiftExtraInfo(long j);

    Widget getAnchorTicketWidget(Context context, com.bytedance.ies.sdk.widgets.BaseCommentGiftGuideView aVar);

    AssetsModel getAssets(String str, long j);

    com.bytedance.android.livesdk.gift.platform.business.effect.assets.f getAssetsManager();

    String getAssetsPath(String str, long j);

    BaseCommentGiftGuideView getCommentGiftGuideView(Context context);

    com.bytedance.android.livesdk.gift.model.c getFastGift();

    Dialog getGiftGuideDialog(Context context, Room room, h hVar, com.bytedance.android.live.gift.b_.b bVar, long j, String str, long j2, String str2, com.bytedance.ies.sdk.widgets.BaseCommentGiftGuideView aVar);

    com.bytedance.android.live.gift.b_.BaseCommentGiftGuideView getGiftGuidePresenter(com.bytedance.ies.sdk.widgets.BaseCommentGiftGuideView aVar);

    bb getGiftMessage(long j, j jVar, User user);

    IOuterGiftUIStrategy getGiftUIStrategy();

    IGiftWidget getGiftWidget(Context context, Fragment fragment, com.bytedance.ies.sdk.widgets.BaseCommentGiftGuideView aVar);

    y getSendGiftResultLog(j jVar);

    List<com.bytedance.android.livesdk.gift.model.c> getStickerGifts();

    ILiveGiftPlayControllerManager giftPlayControllerManager();

    boolean isAssetsDownloaded(String str, long j);

    void registerMonkeyGameEngine(com.bytedance.android.live.gift.BaseCommentGiftGuideView.BaseCommentGiftGuideView.BaseCommentGiftGuideView aVar);

    void removeAnimationEngine(b bVar);

    void removeFastGiftFromMap(long j);

    void removeMonkeyGameEngine();

    void removeTemporaryFastGift(long j);

    Observable<com.bytedance.android.live.network.response.d<j>> sendGift(long j, long j2, String str, int i);

    Single<j> sendGiftInternal(long j, int i, int i2);

    Single<j> sendPropInternal(long j, int i);

    void setAllowSendToGuest(boolean z);

    void setGiftAnimationEngine(b bVar, c cVar) throws Exception;

    void setTemporaryFastGift(long j);

    void syncAssetsList(String str, int i);

    void syncGiftList(int i);

    void syncGiftList(e eVar, long j, int i, boolean z, String str);

    void syncGiftPanel();

    void toggleVideoGiftView(boolean z);

    void updateHotRoomInfo(float f, double d, double d2);
}
