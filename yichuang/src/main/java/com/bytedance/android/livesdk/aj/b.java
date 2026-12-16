package com.bytedance.android.livesdk.aj;

import android.app.Activity;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;

/* compiled from: ReportServiceImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements com.bytedance.android.livesdk.aj.a {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(h hVar) throws Exception {
    }

    @Override // com.bytedance.android.livesdk.aj.a
    public void a() {
    }

    @Override // com.bytedance.android.livesdk.aj.a
    public void a(Activity activity, ShareParams shareParams, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (!TTLiveSDKContext.getHostService().g().d()) {
            TTLiveSDKContext.getHostService().g().a(activity2, LoginParams.a().setSource("report").build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.aj.-$$Lambda$b$uHSMSYBUD2ln922f-7gyZQ33Z5w
                public final void accept(Object obj) {
                    b.a((h) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.aj.-$$Lambda$b$jI9vese6Df4CtSixjCbK3ECWn2g
                public final void accept(Object obj) {
                    b.a((Throwable) obj);
                }
            });
            return;
        }
        UrlBuilder urlBuilder = new UrlBuilder("https://aweme.snssdk.com/falcon/fe_app_react/report_lite/index.html");
        urlBuilder.addParam("web_bg_color", "%23ffffffff");
        urlBuilder.addParam(IHostAction.BUNDLE_HIDE_NAV_BAR, 1);
        urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, shareParams.getRoomId());
        urlBuilder.addParam("user_id", shareParams.getUserId());
        urlBuilder.addParam("__live_platform__", "webcast");
        urlBuilder.addParam("is_full_page", 1);
        urlBuilder.addParam("report_type", "report_user");
        urlBuilder.addParam("anchor_ab_type", ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.REPORT_ANCHOR_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
        urlBuilder.addParam("reported_user_id", shareParams.getReportObjectId());
        ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildFullScreenWebPage(activity2, urlBuilder.build()).b(true).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e(th.getMessage());
    }

    /* compiled from: ReportServiceImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements g.b<com.bytedance.android.livesdk.aj.a> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<com.bytedance.android.livesdk.aj.a> setup(g.b.a<com.bytedance.android.livesdk.aj.a> aVar) {
            return aVar.a(new b()).a();
        }
    }
}
