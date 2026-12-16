package com.bytedance.android.livesdkapi.room.handler;

import android.content.Context;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.commerce.param.IExternalRoomLogger;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.room.handler.observe.ConfigObserver;
import com.bytedance.applog.server.Api;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: ILiveRoomFunctionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 22\u00020\u0001:\u00012J0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH&J%\u0010\u0011\u001a\u0002H\u0012\"\b\b\u0000\u0010\u0012*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0015H&¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\bH&J(\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH&J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!H&J2\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020\u000bH&J\u0018\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\u000fH&J\u0010\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020$H&J\u001c\u0010.\u001a\u00020\r2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b00H&J0\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH&¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "", "follow", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "context", "Landroid/content/Context;", "userId", "", "secUserId", "roomId", "", "fullDialogHoverStateChange", "", "hovering", "", "translucent", "getLogger", "T", "Lcom/bytedance/android/livesdkapi/commerce/param/IExternalRoomLogger;", "loggerClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdkapi/commerce/param/IExternalRoomLogger;", "insertLegalMessage", "legalMessageText", "jetDanmaku", "nickName", "purchaseCnt", "icon", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "login", "Lcom/bytedance/android/live/base/model/user/IUser;", Api.COL_PARAM, "Lcom/bytedance/android/livesdk/user/LoginParams;", "onCouponMessage", "msgType", "", "serverTime", "activity", "couponType", "metaId", "onPermissionChange", "permission", "revoke", "startVBoost", "type", "takeLiveRoomScreenshot", "bitmapObserver", "Lcom/bytedance/android/livesdkapi/room/handler/observe/ConfigObserver;", "unFollow", "Companion", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveRoomFunctionHandler {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int PERMISSION_COMMERCE = 0;
    public static final int VBOOST_TYPE_OPEN_PRODUCT_LIST = 0;

    Observable<FollowPair> follow(Context context, String userId, String secUserId, long roomId);

    void fullDialogHoverStateChange(boolean hovering, boolean translucent);

    <T extends IExternalRoomLogger> T getLogger(Class<T> loggerClass);

    boolean insertLegalMessage(long roomId, String legalMessageText);

    void jetDanmaku(String nickName, long purchaseCnt, String icon, String text);

    Observable<h> login(Context context, LoginParams params);

    void onCouponMessage(int msgType, long serverTime, String activity, int couponType, long metaId);

    void onPermissionChange(int permission, boolean revoke);

    void startVBoost(int type);

    void takeLiveRoomScreenshot(ConfigObserver<String, String> bitmapObserver);

    Observable<FollowPair> unFollow(Context context, String userId, String secUserId, long roomId);

    /* compiled from: ILiveRoomFunctionHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler$Companion;", "", "()V", "PERMISSION_COMMERCE", "", "VBOOST_TYPE_OPEN_PRODUCT_LIST", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int PERMISSION_COMMERCE = 0;
        public static final int VBOOST_TYPE_OPEN_PRODUCT_LIST = 0;

        private Companion() {
        }
    }
}
