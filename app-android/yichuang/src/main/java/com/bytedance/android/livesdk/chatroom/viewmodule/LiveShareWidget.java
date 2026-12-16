package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.utils.x;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveShareWidget extends LiveWidget {
    private boolean b;
    private Room c;
    private User d;
    private final CompositeDisposable a = new CompositeDisposable();
    private Observer<com.bytedance.ies.sdk.widgets.d> e = new Observer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveShareWidget$demGElnrz3fPUqAMPmUBdW-wU9Y
        public final void onChanged(Object obj) {
            LiveShareWidget.this.a((com.bytedance.ies.sdk.widgets.d) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        if (!a2.equals("data_user_in_room")) {
            if (a2.equals("cmd_wanna_share_live")) {
                a();
            }
        } else {
            Object b = dVar.b();
            if (ZeusTransformUtils.instanceOf(b, User.class)) {
                this.d = (User) ZeusTransformUtils.preCheckCast(b, User.class, "com.byted.broadcast.lite");
            }
        }
    }

    public void onCreate() {
        super.onCreate();
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.b = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.c = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.d = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_in_room"), User.class, "com.byted.broadcast.lite");
        if (booleanValue) {
            al.e().a(ToolbarButton.SHARE, new a());
        }
        this.dataCenter.a("cmd_wanna_share_live", this.e);
    }

    public void onDestroy() {
        super.onDestroy();
        this.dataCenter.a(this.e);
        this.a.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        String str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_action_type"), String.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.share.a e = TTLiveSDKContext.getHostService().e();
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite");
        ShareParams.Builder anchor = ShareParams.buildUponRoom(this.c).setDescription(this.b ? this.c.getAnchorShareText() : this.c.getUserShareText()).setAnchor(this.b);
        Room room = this.c;
        e.a((Activity) fragmentActivity, anchor.setEnablePromotion(room == null || room.getStreamType() != LiveMode.MEDIA).setLogV3ActionType(str).build(), new IShareCallback() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveShareWidget.1
            @Override // com.bytedance.android.livehostapi.business.depend.share.IShareCallback
            public void onFail(Throwable th) {
            }

            @Override // com.bytedance.android.livehostapi.business.depend.share.IShareCallback
            public void onSuccess(String str2, String str3) {
                LiveShareWidget liveShareWidget = LiveShareWidget.this;
                liveShareWidget.a(liveShareWidget.c.getId(), str3, 1);
                LiveShareWidget.this.a(str2, str3);
            }

            @Override // com.bytedance.android.livehostapi.business.depend.share.IShareCallback
            public boolean interceptReportAction(ShareParams shareParams) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    return false;
                }
                UrlBuilder urlBuilder = new UrlBuilder((String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), String.class, "com.byted.broadcast.lite"));
                urlBuilder.addParam("web_bg_color", "%2300000000");
                urlBuilder.addParam("anchor_id", LiveShareWidget.this.c.getOwner().getId());
                urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, LiveShareWidget.this.c.getId());
                urlBuilder.addParam("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId());
                TTLiveSDKContext.getHostService().f().openLiveBrowser(urlBuilder.build(), new Bundle(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveShareWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, String str, int i) {
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendShare(j, new x().a("target_id", String.valueOf(a(str))).a("share_type", String.valueOf(i)).a()).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveShareWidget$e9hBHeXYQO8UcvqhHuReBbMfrh0
            public final void accept(Object obj) {
                LiveShareWidget.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, com.bytedance.android.live.core.rxutils.j.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        a((ShareReportResult) ZeusTransformUtils.preCheckCast(dVar.data, ShareReportResult.class, "com.byted.broadcast.lite"));
    }

    private void a(ShareReportResult shareReportResult) {
        com.ss.ugc.live.b.a.c.d dVar;
        if (shareReportResult == null || shareReportResult.getDeltaIntimacy() <= 0 || this.c == null || (dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        dVar.a(com.bytedance.android.livesdk.chatroom.bl.b.a(this.c.getId(), shareReportResult.getDisplayText(), this.d), true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int a(String str) {
        char c;
        str.hashCode();
        switch (str.hashCode()) {
            case -791575966:
                if (str.equals(IHostShare.WEIXIN)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 3616:
                if (str.equals(IHostShare.QQ)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 108102557:
                if (str.equals(IHostShare.QZONE)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 113011944:
                if (str.equals(IHostShare.WEIBO)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1355475581:
                if (str.equals(IHostShare.WEIXIN_MOMENT)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return 3;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 5;
            case 4:
                return 4;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("platform", str);
        hashMap.put("is_pyramid_sale", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("type", str2);
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, this.c.getLog_pb());
        com.bytedance.android.livesdk.u.h.a().a("share", hashMap, new Object[]{new s().g("click"), Room.class});
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private class a implements n.b {
        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            n.b.CC.$default$a(this, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
            n.b.CC.$default$a(this, newToolbarModel);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            n.b.CC.$default$b(this, view, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(boolean z) {
            n.b.CC.$default$b(this, z);
        }

        private a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveShareWidget.this.a();
        }
    }
}
