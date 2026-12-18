package com.bytedance.android.livesdk.chatroom;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.base.api.IBaseHorizontalLiveListViewWrapper;
import com.bytedance.android.live.base.api.IEventListenerWrapper;
import com.bytedance.android.live.base.api.IFeedProvider;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.live.base.api.ILiveOuterPreviewCoverViewWrapper;
import com.bytedance.android.live.base.api.IOuterLiveServiceWrapper;
import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.live.base.api.outer.ILiveProviderWrapper;
import com.bytedance.android.live.base.api.outer.data.OpenUserInfoWrapper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livesdk.chatroom.h_.ablity.CheckAuthenticatedMethod;
import com.bytedance.android.livesdk.chatroom.h_.ablity.CheckFeatureSupport;
import com.bytedance.android.livesdk.chatroom.h_.ablity.CheckLiveRoomMethod;
import com.bytedance.android.livesdk.chatroom.h_.ablity.EnterCommercePage;
import com.bytedance.android.livesdk.chatroom.h_.ablity.GetRoomStatusFromCache;
import com.bytedance.android.livesdk.chatroom.h_.ablity.SaasCheckLiveRoomMethod;
import com.bytedance.android.livesdk.chatroom.h_.ablity.SendLiveAppLog;
import com.bytedance.android.livesdk.chatroom.h_.ablity.SetRoomStatusCachePeriod;
import com.bytedance.android.livesdk.chatroom.h_.ablity.WarmingUpBeforeEnterMethod;
import com.bytedance.android.livesdk.chatroom.utils.q;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.open.DefaultSettingActivity;
import com.bytedance.android.livesdk.open.utils.LiveProcessUtils;
import com.bytedance.android.livesdk.provider.outer.LiveOpenApi;
import com.bytedance.android.livesdkapi.LiveSaaSInternalService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.recommend.IRecommendController;
import com.bytedance.android.livesdkapi.roomplayer.EnterFromMerge;
import com.bytedance.android.livesdkapi.roomplayer.EnterMethod;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsBuilder;
import com.bytedance.android.livesdkapi.util.LiveBusinessHelper;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Function;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OuterLiveRoomServiceImpl implements IOuterLiveServiceWrapper {
    private static final String TAG = "OuterLiveRoomServiceImp";
    com.bytedance.android.livesdk.af.a processDataProcessor = new com.bytedance.android.livesdk.af.a();

    public void enterLiveRoom(Context context, long j, Bundle bundle) {
        DefaultLivePlayerActivity.start((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), j, bundle);
    }

    public void enterRoomWithDraw() {
        q.a(new HashMap());
    }

    public void enterRoomWithDraw(Bundle bundle) {
        HashMap hashMap = new HashMap();
        com.bytedance.android.livesdk.provider.d.a_.a(bundle, hashMap);
        q.a(hashMap);
    }

    public Object callExpandMethod(String str, Object... objArr) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1815703785:
                if (str.equals("sendLiveAppLog")) {
                    c = 0;
                    break;
                }
                break;
            case -1721333389:
                if (str.equals("open_setting_activity")) {
                    c = 1;
                    break;
                }
                break;
            case -1304997395:
                if (str.equals("handleScheme")) {
                    c = 2;
                    break;
                }
                break;
            case -1173769470:
                if (str.equals("enterCommercePage")) {
                    c = 3;
                    break;
                }
                break;
            case -1120402493:
                if (str.equals("isFeatureSupport")) {
                    c = 4;
                    break;
                }
                break;
            case -1043014731:
                if (str.equals("hasAuthenticated")) {
                    c = 5;
                    break;
                }
                break;
            case -921967467:
                if (str.equals("getRoomStatusFromCache")) {
                    c = 6;
                    break;
                }
                break;
            case -124673498:
                if (str.equals("asyncCheckRoomAlive")) {
                    c = 7;
                    break;
                }
                break;
            case 328689779:
                if (str.equals("add_small_video_method_obj")) {
                    c = '\b';
                    break;
                }
                break;
            case 744196289:
                if (str.equals("warmingUpBeforeEnter")) {
                    c = '\t';
                    break;
                }
                break;
            case 744610954:
                if (str.equals("checkRoomAlive")) {
                    c = '\n';
                    break;
                }
                break;
            case 1155124571:
                if (str.equals("report_window_focus_change")) {
                    c = 11;
                    break;
                }
                break;
            case 2101373364:
                if (str.equals("setRoomStatusCachePeriod")) {
                    c = '\f';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return Boolean.valueOf(new SendLiveAppLog().a(objArr));
            case 1:
                if (!ZeusTransformUtils.instanceOf(objArr[0], Context.class)) {
                    return null;
                }
                Intent intent = new Intent((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite"), (Class<?>) DefaultSettingActivity.class);
                intent.addFlags(268435456);
                ZeusTransformUtils.startActivity((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite"), intent, "com.byted.broadcast.lite");
                return null;
            case 2:
                if (objArr.length > 1 && ZeusTransformUtils.instanceOf(objArr[0], Context.class) && ZeusTransformUtils.instanceOf(objArr[1], Uri.class)) {
                    return Boolean.valueOf(com.bytedance.android.livesdk.al.h.k().i().handle((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite"), objArr[1].toString()));
                }
                return null;
            case 3:
                return Boolean.valueOf(new EnterCommercePage().a(objArr));
            case 4:
                return Boolean.valueOf(new CheckFeatureSupport().a(objArr));
            case 5:
                if (LiveProcessUtils.isMainProcess((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && LiveSaaSInternalService.getSaaSInternalService().runInLiveProcess()) {
                    return Boolean.valueOf(this.processDataProcessor.b());
                }
                return Boolean.valueOf(new CheckAuthenticatedMethod().a());
            case 6:
                return new GetRoomStatusFromCache().a(objArr);
            case 7:
                return Boolean.valueOf(new SaasCheckLiveRoomMethod().a(objArr));
            case '\b':
                try {
                    LiveBusinessHelper.INSTANCE.addSmallVideoMethodObj(objArr[0]);
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                if (LiveProcessUtils.isMainProcess((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && LiveSaaSInternalService.getSaaSInternalService().runInLiveProcess()) {
                    return Boolean.valueOf(this.processDataProcessor.a());
                }
                return Boolean.valueOf(new WarmingUpBeforeEnterMethod().a());
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                return Boolean.valueOf(new CheckLiveRoomMethod().a(objArr));
            case 11:
                reportWindowFocusChange(objArr);
                return null;
            case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                return Boolean.valueOf(new SetRoomStatusCachePeriod().a(objArr));
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
    
        if (r5.getClass().getCanonicalName().equals(r11[1]) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        if (r5.getClass().getCanonicalName().equals(r11[1]) == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void reportWindowFocusChange(java.lang.Object... r11) {
        /*
            r10 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "android.view.WindowManagerGlobal"
            java.lang.String r3 = "getInstance"
            java.lang.Object r1 = com.bytedance.android.live.base.api.JavaCallsUtils.callStaticMethod(r2, r3, r1)
            if (r1 == 0) goto Le1
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r4 = r11[r0]
            r3[r0] = r4
            java.lang.String r4 = "getRootViews"
            java.lang.Object r1 = com.bytedance.android.live.base.api.JavaCallsUtils.callMethod(r1, r4, r3)
            java.lang.Class<java.util.ArrayList> r3 = java.util.ArrayList.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 == 0) goto Le1
            int r3 = r1.size()
            if (r3 <= r2) goto Le1
            r3 = 1
        L2d:
            int r5 = r1.size()
            if (r3 >= r5) goto Le1
            java.lang.Object r5 = r1.get(r3)
            java.lang.String r6 = "mContext"
            java.lang.Object r5 = com.bytedance.android.live.base.api.JavaCallsUtils.getField(r5, r6)
            java.lang.Class<android.view.ContextThemeWrapper> r6 = android.view.ContextThemeWrapper.class
            boolean r6 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r5, r6)
            if (r6 == 0) goto L64
            java.lang.String r6 = "mBase"
            java.lang.Object r5 = com.bytedance.android.live.base.api.JavaCallsUtils.getField(r5, r6)
            java.lang.Class<android.app.Activity> r6 = android.app.Activity.class
            boolean r6 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r5, r6)
            if (r6 == 0) goto L7e
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getCanonicalName()
            r6 = r11[r2]
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L7e
            goto L7c
        L64:
            java.lang.Class<android.app.Activity> r6 = android.app.Activity.class
            boolean r6 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r5, r6)
            if (r6 == 0) goto L7e
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getCanonicalName()
            r6 = r11[r2]
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L7e
        L7c:
            r5 = 1
            goto L7f
        L7e:
            r5 = 0
        L7f:
            if (r5 == 0) goto Ldd
            java.lang.Class<com.bytedance.android.livehostapi.platform.IHostLog> r5 = com.bytedance.android.livehostapi.platform.IHostLog.class
            com.bytedance.android.live.base.IService r5 = com.bytedance.android.live.m.e.a(r5)
            java.lang.Class<com.bytedance.android.livehostapi.platform.IHostLog> r6 = com.bytedance.android.livehostapi.platform.IHostLog.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r4)
            com.bytedance.android.livehostapi.platform.IHostLog r5 = (com.bytedance.android.livehostapi.platform.IHostLog) r5
            if (r5 == 0) goto Ldd
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostContext> r7 = com.bytedance.android.livehostapi.foundation.IHostContext.class
            com.bytedance.android.live.base.IService r7 = com.bytedance.android.live.m.e.a(r7)
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostContext> r8 = com.bytedance.android.livehostapi.foundation.IHostContext.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r4)
            com.bytedance.android.livehostapi.foundation.IHostContext r7 = (com.bytedance.android.livehostapi.foundation.IHostContext) r7
            int r7 = r7.appId()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "app_id"
            r6.put(r8, r7)
            r7 = r11[r2]
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r4)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r8 = "live_page_name"
            r6.put(r8, r7)
            com.bytedance.android.dy.saas.utuid.IUtUidStore r7 = com.bytedance.android.live.saas.middleware.BDLiveSdk.getUtUid()
            if (r7 == 0) goto Ld8
            java.lang.String r8 = r7.b()
            java.lang.String r9 = "c_ut"
            r6.put(r9, r8)
            java.lang.String r7 = r7.c()
            java.lang.String r8 = "c_uid"
            r6.put(r8, r7)
        Ld8:
            java.lang.String r7 = "live_tob_host_window_show_over_live"
            r5.logV3(r7, r6)
        Ldd:
            int r3 = r3 + 1
            goto L2d
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.OuterLiveRoomServiceImpl.reportWindowFocusChange(java.lang.Object[]):void");
    }

    public ILiveOuterPreviewCoverViewWrapper makePreviewCoverView(Context context, Bundle bundle) {
        return new com.bytedance.android.livesdk.preview.e((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), new LiveMetricsBuilder().enterFromMerge(EnterFromMerge.HOMEPAGE_HOT).enterMethod(EnterMethod.LIVE_CELL).build(), bundle);
    }

    public boolean handleSchema(Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (TTLiveService.getLiveService() != null) {
            return TTLiveService.getLiveService().handleSchema(context2, uri);
        }
        return false;
    }

    public boolean canHandleScheme(Uri uri) {
        if (TTLiveService.getLiveService() != null) {
            return TTLiveService.getLiveService().canHandleScheme(uri);
        }
        return false;
    }

    public IBaseHorizontalLiveListViewWrapper makeFollowListView(Context context, Bundle bundle, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper2 = (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, "com.byted.broadcast.lite");
        IFeedProvider iFeedProvider = (IFeedProvider) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IFeedProvider.class), IFeedProvider.class, "com.byted.broadcast.lite");
        if (iFeedProvider == null) {
            return null;
        }
        com.bytedance.android.livesdk.provider.d.a_.a(bundle);
        return iFeedProvider.getFollowListView(context2, bundle, iLiveBorderAnimControllerWrapper2);
    }

    public void setNeedPersonalRecommend(boolean z) {
        IRecommendController iRecommendController = (IRecommendController) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRecommendController.class), IRecommendController.class, "com.byted.broadcast.lite");
        if (iRecommendController != null) {
            iRecommendController.setNeedPersonalRecommend(z);
        }
    }

    public ILivePushWrapper getPushService() {
        if (TTLiveService.getLiveService() != null) {
            return TTLiveService.getLiveService().getLivePush();
        }
        return null;
    }

    public ILiveProviderWrapper getLiveProvider() {
        if (TTLiveService.getLiveService() != null) {
            return TTLiveService.getLiveService().getLiveProvider();
        }
        return null;
    }

    public void setEventListener(IEventListenerWrapper iEventListenerWrapper) {
        IEventListenerWrapper iEventListenerWrapper2 = (IEventListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iEventListenerWrapper, IEventListenerWrapper.class, "com.byted.broadcast.lite");
        if (TTLiveService.getLiveService() != null) {
            TTLiveService.getLiveService().setEventListener(iEventListenerWrapper2);
        }
    }

    public void addEventListener(IEventListenerWrapper iEventListenerWrapper) {
        IEventListenerWrapper iEventListenerWrapper2 = (IEventListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iEventListenerWrapper, IEventListenerWrapper.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_EVENT_FILTER.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.provider.a.a().b(iEventListenerWrapper2);
        }
    }

    public void removeEventListener(IEventListenerWrapper iEventListenerWrapper) {
        IEventListenerWrapper iEventListenerWrapper2 = (IEventListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iEventListenerWrapper, IEventListenerWrapper.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_EVENT_FILTER.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.provider.a.a().c(iEventListenerWrapper2);
        }
    }

    public void setUseBlackNavigationBar(boolean z) {
        DefaultLivePlayerActivity.sUseBlackNavigationBar = z;
    }

    public OpenUserInfoWrapper getUserInfo() {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && !NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        try {
            return (OpenUserInfoWrapper) ZeusTransformUtils.preCheckCast(((LiveOpenApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LiveOpenApi.class), LiveOpenApi.class, "com.byted.broadcast.lite")).queryMe().map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$OuterLiveRoomServiceImpl$LA6W74VpcjqWhim0PW-BPX7sINU
                public final Object apply(Object obj) {
                    return OuterLiveRoomServiceImpl.lambda$getUserInfo$0((com.bytedance.android.live.network.response.b) obj);
                }
            }).map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$OuterLiveRoomServiceImpl$D-MSHTgok4QBb10nWSvvbEwcIZg
                public final Object apply(Object obj) {
                    return OuterLiveRoomServiceImpl.lambda$getUserInfo$1((com.bytedance.android.live.base.model.user.h) obj);
                }
            }).blockingGet(), OpenUserInfoWrapper.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.b(TAG, th);
            if (ZeusTransformUtils.instanceOf(th.getCause(), com.bytedance.android.live.core.d.a_.class)) {
                Log.i(TAG, "getUserInfo: CustomApiServerException: errorCode:" + ((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th.getCause(), com.bytedance.android.live.core.d.a_.class, "com.byted.broadcast.lite")).b());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ com.bytedance.android.live.base.model.user.h lambda$getUserInfo$0(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ OpenUserInfoWrapper lambda$getUserInfo$1(com.bytedance.android.live.base.model.user.h hVar) throws Exception {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        String nickName = hVar2.getNickName();
        String str = (hVar2.getAvatarLarge() == null || hVar2.getAvatarLarge().mUrls == null || hVar2.getAvatarLarge().mUrls.size() <= 0) ? null : (String) ZeusTransformUtils.preCheckCast(hVar2.getAvatarLarge().mUrls.get(0), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) && hVar2.getAvatarMedium() != null && hVar2.getAvatarMedium().mUrls != null && hVar2.getAvatarMedium().mUrls.size() > 0) {
            str = (String) ZeusTransformUtils.preCheckCast(hVar2.getAvatarMedium().mUrls.get(0), String.class, "com.byted.broadcast.lite");
        }
        if (TextUtils.isEmpty(str) && hVar2.getAvatarThumb() != null && hVar2.getAvatarThumb().mUrls != null && hVar2.getAvatarThumb().mUrls.size() > 0) {
            str = (String) ZeusTransformUtils.preCheckCast(hVar2.getAvatarThumb().mUrls.get(0), String.class, "com.byted.broadcast.lite");
        }
        return new OpenUserInfoWrapper(nickName, str);
    }

    public void updateConsumer(int i, CallbackWrapper<Object> callbackWrapper, boolean z) {
        CallbackWrapper callbackWrapper2 = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.provider.b.a() == null || !((com.bytedance.android.livesdk.provider.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.provider.b.a(), com.bytedance.android.livesdk.provider.b.class, "com.byted.broadcast.lite")).b()) {
            return;
        }
        com.bytedance.android.livesdk.provider.a.a().a(i, callbackWrapper2, z);
    }
}
