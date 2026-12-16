package com.bytedance.android.livesdk.room.handler;

import android.content.Context;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.d;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.bk;
import com.bytedance.android.livesdk.log.i;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.j;
import com.bytedance.android.livesdk.user.m;
import com.bytedance.android.livesdk.utils.r;
import com.bytedance.android.livesdkapi.commerce.param.IExternalRoomLogger;
import com.bytedance.android.livesdkapi.commerce.param.ILivePromotionActionListener;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.handler.observe.ConfigObserver;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.sdk.widgets.a;
import com.ss.ugc.live.b.a.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: SimpleLiveRoomFunctionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J%\u0010\u0019\u001a\u0002H\u001a\"\b\b\u0000\u0010\u001a*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001dH\u0016¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0006\u0010 \u001a\u00020\fH\u0016J(\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0016J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)H\u0016J2\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010\f2\u0006\u0010/\u001a\u00020,2\u0006\u00100\u001a\u00020\nH\u0016J\u0018\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020,2\u0006\u00103\u001a\u00020\u0017H\u0016J\u0010\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020,H\u0016J\u001c\u00106\u001a\u00020\u00152\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f08H\u0016J0\u00109\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/livesdk/room/handler/SimpleLiveRoomFunctionHandler;", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "livePromotionActionLogger", "Lcom/bytedance/android/livesdk/log/LivePromotionActionLogger;", "createRoomMessage", "Lcom/bytedance/android/livesdk/message/model/RoomMessage;", "roomId", "", "content", "", "follow", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "context", "Landroid/content/Context;", "userId", "secUserId", "fullDialogHoverStateChange", "", "hovering", "", "translucent", "getLogger", "T", "Lcom/bytedance/android/livesdkapi/commerce/param/IExternalRoomLogger;", "loggerClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdkapi/commerce/param/IExternalRoomLogger;", "insertLegalMessage", "legalMessageText", "jetDanmaku", "nickName", "purchaseCnt", "icon", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "login", "Lcom/bytedance/android/live/base/model/user/IUser;", Api.COL_PARAM, "Lcom/bytedance/android/livesdk/user/LoginParams;", "onCouponMessage", "msgType", "", "serverTime", "activity", "couponType", "metaId", "onPermissionChange", "permission", "revoke", "startVBoost", "type", "takeLiveRoomScreenshot", "bitmapObserver", "Lcom/bytedance/android/livesdkapi/room/handler/observe/ConfigObserver;", "unFollow", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SimpleLiveRoomFunctionHandler implements ILiveRoomFunctionHandler {
    private i a;
    private final a b;

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public void fullDialogHoverStateChange(boolean hovering, boolean translucent) {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public void onCouponMessage(int msgType, long serverTime, String activity, int couponType, long metaId) {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public void onPermissionChange(int permission, boolean revoke) {
    }

    public SimpleLiveRoomFunctionHandler(a aVar) {
        l.d(aVar, "dataCenter");
        this.b = aVar;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public <T extends IExternalRoomLogger> T getLogger(Class<T> loggerClass) {
        l.d(loggerClass, "loggerClass");
        if (l.a(loggerClass, ILivePromotionActionListener.class)) {
            if (this.a == null) {
                Room room = (Room) ZeusTransformUtils.preCheckCast(this.b.e("data_room"), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.a = new i(r.b(this.b), r.d(this.b), r.c(this.b), r.f(this.b), room != null ? Long.valueOf(room.getRoomId()) : null);
            }
            i iVar = this.a;
            if (iVar != null) {
                return (T) ZeusTransformUtils.preCheckCast(iVar, IExternalRoomLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            throw new u("null cannot be cast to non-null type T");
        }
        Object a = d.a(new Object(), loggerClass);
        l.b(a, "ProxyUtil.wrapper(Object(), loggerClass)");
        return (T) ZeusTransformUtils.preCheckCast(a, IExternalRoomLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public void takeLiveRoomScreenshot(ConfigObserver<String, String> bitmapObserver) {
        ConfigObserver configObserver = (ConfigObserver) ZeusTransformUtils.wrapperContextForParams(bitmapObserver, ConfigObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(configObserver, "bitmapObserver");
        this.b.c("cmd_screenshot_live_room", (Object) configObserver);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public boolean insertLegalMessage(long roomId, String legalMessageText) {
        l.d(legalMessageText, "legalMessageText");
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.b.b("data_message_manager", (String) null), com.ss.ugc.live.b.a.c.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar == null) {
            return false;
        }
        try {
            dVar.a((b) ZeusTransformUtils.preCheckCast(a(roomId, legalMessageText), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private final dy a(long j, String str) {
        dy dyVar = new dy();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.showMsg = true;
        dyVar.setBaseMessage(commonMessageData);
        dyVar.a(str);
        return dyVar;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public Observable<h> login(Context context, LoginParams params) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(params, Api.COL_PARAM);
        Observable<h> a = TTLiveSDKContext.getHostService().g().a(context2, params);
        l.b(a, "TTLiveSDKContext.getHost…().login(context, params)");
        return a;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public Observable<FollowPair> follow(Context context, String userId, String secUserId, long roomId) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
        l.d(userId, "userId");
        Observable<FollowPair> a = TTLiveSDKContext.getHostService().g().a(((b.a) ZeusTransformUtils.preCheckCast(m.a().a(userId), b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(roomId).c());
        l.b(a, "TTLiveSDKContext.getHost…                .build())");
        return a;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public Observable<FollowPair> unFollow(Context context, String userId, String secUserId, long roomId) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
        l.d(userId, "userId");
        Observable<FollowPair> a = TTLiveSDKContext.getHostService().g().a(((j.b) ZeusTransformUtils.preCheckCast(((j.b) ZeusTransformUtils.preCheckCast(m.b().a(userId), j.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(roomId), j.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d());
        l.b(a, "TTLiveSDKContext.getHost…                .build())");
        return a;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public void jetDanmaku(String nickName, long purchaseCnt, String icon, String text) {
        l.d(nickName, "nickName");
        l.d(icon, "icon");
        l.d(text, FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL);
        this.b.c("data_live_ecom_message", (Object) new com.bytedance.android.livesdk.gift.effect.entry.e.b(nickName, purchaseCnt, icon, text));
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler
    public void startVBoost(int type) {
        if (type == 0) {
            SettingKey settingKey = LiveSettingKeys.LIVE_VBOOST_OPT;
            l.b(settingKey, "LiveSettingKeys.LIVE_VBOOST_OPT");
            if (((bk) ZeusTransformUtils.preCheckCast(settingKey.getValue(), bk.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a) {
                IHostAction iHostAction = (IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                SettingKey settingKey2 = LiveSettingKeys.LIVE_VBOOST_OPT;
                l.b(settingKey2, "LiveSettingKeys.LIVE_VBOOST_OPT");
                iHostAction.startVBoost(3, ((bk) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), bk.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e);
            }
        }
    }
}
