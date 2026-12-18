package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostMiniApp;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdNetWorkCallback;
import com.bytedance.android.livehostapi.business.depend.livead.model.CardCommitRemoveResp;
import com.bytedance.android.livehostapi.business.depend.livead.model.CardRemoveRequest;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampInfoResponse;
import com.bytedance.android.livehostapi.business.depend.miniapp.MiniAppParamsUtil;
import com.bytedance.android.livehostapi.business.depend.miniapp.ReviewStatus;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.az;
import com.bytedance.android.livesdk.chatroom.event.ba;
import com.bytedance.android.livesdk.chatroom.miniapp.LivePlayerMiniAppCard;
import com.bytedance.android.livesdk.chatroom.ui.MiniAppNotifyDialog;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.utils.FollowMoveDownUtils;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastStatus;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.livead.ILiveMiniAppApi;
import com.bytedance.android.livesdk.livead.LiveAdServiceImpl;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.StampMessage;
import com.bytedance.android.livesdk.message.model.StampMessageInfo;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.broadcast.IBroadcastMiniAppService;
import com.bytedance.android.livesdkapi.broadcast.StampInfo;
import com.bytedance.android.livesdkapi.broadcast.StampInfoExtra;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomStampInfo;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: ToolbarMiniAppBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0016\u0018\u0000 C2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001CB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020#H\u0002JT\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010'\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010)2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,\u0018\u00010+2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,\u0018\u00010+H\u0002J\b\u0010.\u001a\u00020#H\u0002J\b\u0010/\u001a\u00020#H\u0002J\u0012\u00100\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u00101\u001a\u00020\u0010H\u0002J\u0012\u00102\u001a\u00020#2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0012\u00103\u001a\u00020#2\b\u00104\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020\tH\u0016J\u0018\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u00109\u001a\u00020#2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0006\u0010<\u001a\u00020#J\u0018\u0010=\u001a\u00020#2\u0006\u00108\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010>\u001a\u00020#2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010!H\u0002J\u0010\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020\u001eH\u0002J\b\u0010A\u001a\u00020#H\u0002J\b\u0010B\u001a\u00020#H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0007R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cardView", "Landroid/view/View;", "getContext", "()Landroid/content/Context;", "setContext", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isFold", "", "()Z", "setFold", "(Z)V", "itemView", "mHandler", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$mHandler$1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$mHandler$1;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "rootView", "saveStampInfoMsg", "", "show", "stampInfo", "Lcom/bytedance/android/livesdkapi/broadcast/StampInfo;", "clickMiniApp", "", "commitCardRemove", "fetchStampInfo", "getPlayerMiniAppCard", "miniAppCardModel", "closeClickListener", "Landroid/view/View$OnClickListener;", "liveParams", "", "", "logPrams", "hideFastGift", "hideMiniAppBroadcast", "isAudioMode", "isBroadcast", "logAnchorEntranceShow", "onChanged", "kvData", "onClick", v.a, "onLoad", "view", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onParentUnload", "onUnload", "rebindPlayerMiniAppCard", "setItemVisible", "visible", "showMiniAppBroadcast", "showReplaceDialog", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarMiniAppBehavior implements Observer<com.bytedance.ies.sdk.widgets.d>, n.b, com.ss.ugc.live.b.a.c_.g {
    public static final a a = new a(null);
    private Room b;
    private final int c;
    private com.ss.ugc.live.b.a.c_.d d;
    private com.bytedance.ies.sdk.widgets.a e;
    private View f;
    private StampInfo g;
    private View h;
    private View i;
    private boolean j;
    private final h k;
    private Context l;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "stampInfo", "Lcom/bytedance/android/livesdkapi/broadcast/StampInfo;", "onChanged", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$clickMiniApp$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements com.bytedance.android.livesdkapi.base.Observer<StampInfo> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((StampInfo) ZeusTransformUtils.preCheckCast(obj, StampInfo.class, "com.byted.broadcast.lite"));
        }

        public final void a(StampInfo stampInfo) {
            ToolbarBroadcastStatus toolbarBroadcastStatus;
            ToolbarBroadcastStatus toolbarBroadcastStatus2;
            if (stampInfo == null) {
                com.bytedance.ies.sdk.widgets.a aVar = ToolbarMiniAppBehavior.this.e;
                if (aVar == null || (toolbarBroadcastStatus2 = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")) == null) {
                    toolbarBroadcastStatus2 = new ToolbarBroadcastStatus();
                }
                toolbarBroadcastStatus2.d(false);
                com.bytedance.ies.sdk.widgets.a aVar2 = ToolbarMiniAppBehavior.this.e;
                if (aVar2 != null) {
                    aVar2.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus2);
                }
            } else {
                com.bytedance.ies.sdk.widgets.a aVar3 = ToolbarMiniAppBehavior.this.e;
                if (aVar3 == null || (toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar3.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")) == null) {
                    toolbarBroadcastStatus = new ToolbarBroadcastStatus();
                }
                toolbarBroadcastStatus.d(true);
                com.bytedance.ies.sdk.widgets.a aVar4 = ToolbarMiniAppBehavior.this.e;
                if (aVar4 != null) {
                    aVar4.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus);
                }
            }
            com.bytedance.android.livesdk.ak.a.a().a(new ba());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampInfoResponse;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$fetchStampInfo$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<StampInfoResponse>> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<StampInfoResponse> dVar) {
            List<StampInfo> stampInfo;
            IHostLiveAd hostLiveAd;
            String str;
            String str2;
            String valueOf;
            String id;
            StampInfoResponse stampInfoResponse = (StampInfoResponse) ZeusTransformUtils.preCheckCast(dVar.data, StampInfoResponse.class, "com.byted.broadcast.lite");
            if (stampInfoResponse == null || (stampInfo = stampInfoResponse.getStampInfo()) == null) {
                return;
            }
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(stampInfo, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                stampInfo = null;
            }
            if (stampInfo != null) {
                ToolbarMiniAppBehavior.this.g = (StampInfo) ZeusTransformUtils.preCheckCast(stampInfo.get(0), StampInfo.class, "com.byted.broadcast.lite");
                com.bytedance.ies.sdk.widgets.a aVar = ToolbarMiniAppBehavior.this.e;
                if (kotlin.jvm.internal.l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
                    return;
                }
                StampInfo stampInfo2 = ToolbarMiniAppBehavior.this.g;
                Integer valueOf2 = stampInfo2 != null ? Integer.valueOf(stampInfo2.getStatus()) : null;
                int status_start = StampInfo.Companion.getSTATUS_START();
                String str3 = "";
                if (valueOf2 != null && valueOf2.intValue() == status_start) {
                    ToolbarMiniAppBehavior.this.a(0);
                    com.bytedance.ies.sdk.widgets.a aVar2 = ToolbarMiniAppBehavior.this.e;
                    if (kotlin.jvm.internal.l.a(aVar2 != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, false)) {
                        IHostMiniApp hostMiniApp = TTLiveSDK.hostService().hostMiniApp();
                        if (hostMiniApp != null) {
                            StampInfo stampInfo3 = ToolbarMiniAppBehavior.this.g;
                            if (stampInfo3 == null || (str2 = stampInfo3.getOpenUrl()) == null) {
                                str2 = "";
                            }
                            kotlin.n[] nVarArr = new kotlin.n[2];
                            StampInfo stampInfo4 = ToolbarMiniAppBehavior.this.g;
                            if (stampInfo4 != null && (id = stampInfo4.getId()) != null) {
                                str3 = id;
                            }
                            nVarArr[0] = t.a("app_id", str3);
                            StampInfo stampInfo5 = ToolbarMiniAppBehavior.this.g;
                            if (stampInfo5 == null || (valueOf = String.valueOf(stampInfo5.getType())) == null) {
                                valueOf = String.valueOf(4);
                            }
                            nVarArr[1] = t.a("app_type", valueOf);
                            hostMiniApp.preloadMiniApp(str2, ak.b(nVarArr), null);
                        }
                        ToolbarMiniAppBehavior.this.f();
                    }
                    ToolbarMiniAppBehavior.this.e();
                    return;
                }
                int status_default = StampInfo.Companion.getSTATUS_DEFAULT();
                if (valueOf2 != null && valueOf2.intValue() == status_default) {
                    ToolbarMiniAppBehavior.this.a(0);
                    com.bytedance.ies.sdk.widgets.a aVar3 = ToolbarMiniAppBehavior.this.e;
                    if (kotlin.jvm.internal.l.a(aVar3 != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar3.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, false) && (hostLiveAd = TTLiveSDK.hostService().hostLiveAd()) != null) {
                        StampInfo stampInfo6 = ToolbarMiniAppBehavior.this.g;
                        if (stampInfo6 == null || (str = stampInfo6.getId()) == null) {
                            str = "";
                        }
                        StampInfo stampInfo7 = ToolbarMiniAppBehavior.this.g;
                        hostLiveAd.preloadMiniApp("", str, stampInfo7 != null ? stampInfo7.getType() : 4);
                    }
                    ToolbarMiniAppBehavior.this.g();
                    ToolbarMiniAppBehavior.this.e();
                    return;
                }
                int status_over = StampInfo.Companion.getSTATUS_OVER();
                if (valueOf2 != null && valueOf2.intValue() == status_over) {
                    ToolbarMiniAppBehavior.this.a(8);
                    ToolbarMiniAppBehavior.this.g();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampInfoResponse;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Predicate<com.bytedance.android.live.network.response.d<StampInfoResponse>> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<StampInfoResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            JSONObject jSONObject = new JSONObject();
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_code", 1);
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_msg", th.toString());
            com.bytedance.android.live.core.monitor.f.a("ttlive_mini_app_behavior", 1, jSONObject);
        }
    }

    public ToolbarMiniAppBehavior(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        this.l = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = 100012;
        this.g = new StampInfo();
        this.k = new h(Looper.getMainLooper());
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getL() {
        return this.l;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$Companion;", "", "()V", "convertStampMessageInfo", "Lcom/bytedance/android/livesdkapi/broadcast/StampInfo;", "messageInfo", "Lcom/bytedance/android/livesdk/message/model/StampMessageInfo;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final StampInfo a(StampMessageInfo stampMessageInfo) {
            kotlin.jvm.internal.l.d(stampMessageInfo, "messageInfo");
            StampInfo stampInfo = new StampInfo();
            String str = stampMessageInfo.id;
            kotlin.jvm.internal.l.b(str, "messageInfo.id");
            stampInfo.setId(str);
            stampInfo.setType(stampMessageInfo.type);
            String str2 = stampMessageInfo.title;
            kotlin.jvm.internal.l.b(str2, "messageInfo.title");
            stampInfo.setTitle(str2);
            String str3 = stampMessageInfo.openUrl;
            kotlin.jvm.internal.l.b(str3, "messageInfo.openUrl");
            stampInfo.setOpenUrl(str3);
            String str4 = stampMessageInfo.webUrl;
            kotlin.jvm.internal.l.b(str4, "messageInfo.webUrl");
            stampInfo.setWebUrl(str4);
            String str5 = stampMessageInfo.description;
            kotlin.jvm.internal.l.b(str5, "messageInfo.description");
            stampInfo.setDescription(str5);
            stampInfo.setThumbnail(stampMessageInfo.thumbnail);
            stampInfo.setStatus(stampMessageInfo.status);
            stampInfo.setIcon(stampMessageInfo.icon);
            stampInfo.setExtra(stampMessageInfo.extra);
            return stampInfo;
        }
    }

    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$mHandler$1", "Landroid/os/Handler;", "handleMessage", "", "msg", "Landroid/os/Message;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends Handler {
        h(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            com.bytedance.ies.sdk.widgets.a aVar;
            Room room;
            IBroadcastMiniAppService iBroadcastMiniAppService;
            super.handleMessage(msg);
            if (msg == null || msg.what != ToolbarMiniAppBehavior.this.c || (aVar = ToolbarMiniAppBehavior.this.e) == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")) == null || (iBroadcastMiniAppService = (IBroadcastMiniAppService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastMiniAppService.class), IBroadcastMiniAppService.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            iBroadcastMiniAppService.startUploadSelectedMiniAppInfo(room.getId());
        }
    }

    public final void a(boolean z) {
        this.j = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        List roomStamps;
        List roomStamps2;
        RoomStampInfo roomStampInfo;
        String id;
        String idStr;
        String ownerUserId;
        View rootView;
        IHostMiniApp hostMiniApp;
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        view.setVisibility(8);
        this.f = view;
        this.b = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.e = aVar;
        aVar.a("data_live_mini_app_commerce_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"), true);
        aVar.a("cmd_commerce_ad_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        String str = "";
        if (b()) {
            if (!this.j) {
                this.k.removeMessages(this.c);
                this.k.sendEmptyMessageDelayed(this.c, 3000L);
                Object e2 = aVar.e("data_live_mini_app_commerce_status");
                if (e2 == null) {
                    e2 = new ToolbarBroadcastStatus();
                }
                ToolbarBroadcastStatus toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(e2, ToolbarBroadcastStatus.class, "com.byted.broadcast.lite");
                if (toolbarBroadcastStatus.d() == 1) {
                    a(this.b);
                }
                if (toolbarBroadcastStatus.getB() && (hostMiniApp = TTLiveSDK.hostService().hostMiniApp()) != null) {
                    hostMiniApp.preloadMiniApp("", (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), null);
                }
            }
        } else {
            Room room = this.b;
            if (room != null && (roomStamps = room.getRoomStamps()) != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(roomStamps, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((RoomStampInfo) ZeusTransformUtils.preCheckCast(next, RoomStampInfo.class, "com.byted.broadcast.lite")).getType() == 4) {
                        collection.add(next);
                    }
                }
                List list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
                if (!(!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                    list = null;
                }
                if (list != null) {
                    h();
                    Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                    Room room2 = this.b;
                    if (room2 != null && (ownerUserId = room2.getOwnerUserId()) != null) {
                    }
                    Room room3 = this.b;
                    if (room3 != null && (idStr = room3.getIdStr()) != null) {
                    }
                    Room room4 = this.b;
                    if (room4 != null && (roomStamps2 = room4.getRoomStamps()) != null && (roomStampInfo = (RoomStampInfo) ZeusTransformUtils.preCheckCast(s.h(roomStamps2), RoomStampInfo.class, "com.byted.broadcast.lite")) != null && (id = roomStampInfo.getId()) != null) {
                        str = id;
                    }
                    map.put("mp_id", str);
                    map.put("launch_from", "live");
                    map.put("location", "in_live_link");
                    map.put("position", "live");
                    map.put("_param_for_special", "micro_app");
                    map.put("scene", "023010");
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_mp_show", false, map, new Object[0]);
                }
            }
        }
        View view2 = this.f;
        this.h = (view2 == null || (rootView = view2.getRootView()) == null) ? null : rootView.findViewById(ZeusTransformUtils.mapRes(R.id.animation_layer, "id", "animation_layer"));
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.d = dVar;
        if (dVar != null) {
            dVar.a(MessageType.STAMP_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        if (b()) {
            return;
        }
        com.ss.ugc.live.b.a.c_.d dVar2 = this.d;
        if (dVar2 != null) {
            dVar2.a(MessageType.IN_ROOM_BANNER_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar3 = this.d;
        if (dVar3 != null) {
            dVar3.a(MessageType.D_H5_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(Room room) {
        String idStr;
        String ownerUserId;
        if (b()) {
            HashMap hashMap = new HashMap();
            if (room != null && (ownerUserId = room.getOwnerUserId()) != null) {
            }
            if (room != null && (idStr = room.getIdStr()) != null) {
            }
            hashMap.put("_param_live_platform", "live");
            hashMap.put("live_status_type", (room != null ? room.getId() : 0L) > 0 ? "live_on" : "live_before");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_mp_anchor_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        IBroadcastMiniAppService iBroadcastMiniAppService;
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        com.ss.ugc.live.b.a.c_.d dVar = this.d;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.d = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast((Object) null, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        g();
        this.i = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        if (!b() || this.j || (iBroadcastMiniAppService = (IBroadcastMiniAppService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastMiniAppService.class), IBroadcastMiniAppService.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Room room = this.b;
        iBroadcastMiniAppService.removeStampOnBroadcastFinishedOrCancel(room != null ? room.getId() : 0L, true);
    }

    private final boolean b() {
        Boolean bool;
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void a() {
        IBroadcastMiniAppService iBroadcastMiniAppService;
        if (this.j && b() && (iBroadcastMiniAppService = (IBroadcastMiniAppService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastMiniAppService.class), IBroadcastMiniAppService.class, "com.byted.broadcast.lite")) != null) {
            Room room = this.b;
            iBroadcastMiniAppService.removeStampOnBroadcastFinishedOrCancel(room != null ? room.getId() : 0L, true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        String str;
        List roomStamps;
        RoomStampInfo roomStampInfo;
        String idStr;
        String ownerUserId;
        ToolbarBroadcastStatus toolbarBroadcastStatus;
        ToolbarBroadcastStatus toolbarBroadcastStatus2;
        kotlin.jvm.internal.l.d(v, v.a);
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        boolean z = (aVar == null || (toolbarBroadcastStatus2 = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")) == null || toolbarBroadcastStatus2.e() != 1) ? false : true;
        com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
        if (aVar2 != null && (toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar2.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")) != null && toolbarBroadcastStatus.getG() && z) {
            c();
        } else {
            d();
        }
        HashMap hashMap = new HashMap();
        Room room = this.b;
        if (room != null && (ownerUserId = room.getOwnerUserId()) != null) {
        }
        Room room2 = this.b;
        if (room2 != null && (idStr = room2.getIdStr()) != null) {
        }
        hashMap.put("position", "live_list_card");
        Room room3 = this.b;
        if (room3 == null || (roomStamps = room3.getRoomStamps()) == null || (roomStampInfo = (RoomStampInfo) ZeusTransformUtils.preCheckCast(s.h(roomStamps), RoomStampInfo.class, "com.byted.broadcast.lite")) == null || (str = roomStampInfo.getId()) == null) {
            str = "";
        }
        hashMap.put("mp_id", str);
        hashMap.put("launch_from", "live");
        hashMap.put("location", "in_live_link");
        hashMap.put("position", "live");
        hashMap.put("_param_for_special", "micro_app");
        hashMap.put("scene", "023010");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_mp_click", false, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    private final void c() {
        new j.a(this.l, 4).a((CharSequence) ZeusTransformUtils.preCheckCast(this.l.getString(ZeusTransformUtils.mapRes(R.string.ttlive_sure_add_transform, "string", "ttlive_sure_add_transform"), this.l.getString(ZeusTransformUtils.mapRes(R.string.ttlive_mini_app, "string", "ttlive_mini_app"))), CharSequence.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(this.l.getString(ZeusTransformUtils.mapRes(R.string.ttlive_add_transform_desc, "string", "ttlive_add_transform_desc"), this.l.getString(ZeusTransformUtils.mapRes(R.string.ttlive_mini_app, "string", "ttlive_mini_app"))), CharSequence.class, "com.byted.broadcast.lite")).a(0, (CharSequence) ZeusTransformUtils.preCheckCast(this.l.getString(ZeusTransformUtils.mapRes(R.string.ttlive_add_transform, "string", "ttlive_add_transform"), this.l.getString(ZeusTransformUtils.mapRes(R.string.ttlive_mini_app, "string", "ttlive_mini_app"))), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new k(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(l.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k implements DialogInterface.OnClickListener {
        k() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            ToolbarMiniAppBehavior.this.i();
            ToolbarMiniAppBehavior.this.d();
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l implements DialogInterface.OnClickListener {
        public static final l a = new l();

        l() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        HashMap<String, String> a2;
        String str;
        String idStr;
        String ownerUserId;
        ToolbarBroadcastStatus toolbarBroadcastStatus;
        String idStr2;
        String ownerUserId2;
        ToolbarBroadcastStatus toolbarBroadcastStatus2;
        Context context = this.l;
        if (!ZeusTransformUtils.instanceOf(context, FragmentActivity.class)) {
            context = null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            if (b()) {
                com.bytedance.ies.sdk.widgets.a aVar = this.e;
                if (aVar != null && (toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")) != null && toolbarBroadcastStatus.getF()) {
                    com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
                    if (aVar2 != null && (toolbarBroadcastStatus2 = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar2.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")) != null && toolbarBroadcastStatus2.getG()) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_transform_widget_behavior_tip, "string", "ttlive_live_transform_widget_behavior_tip"));
                    } else {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_mini_app_behavior_tip, "string", "ttlive_live_mini_app_behavior_tip"));
                    }
                    HashMap hashMap = new HashMap();
                    Room room = this.b;
                    if (room != null && (ownerUserId2 = room.getOwnerUserId()) != null) {
                    }
                    Room room2 = this.b;
                    if (room2 != null && (idStr2 = room2.getIdStr()) != null) {
                    }
                    hashMap.put("_param_live_platform", "live");
                    Room room3 = this.b;
                    hashMap.put("live_status_type", (room3 != null ? room3.getId() : 0L) <= 0 ? "live_before" : "live_on");
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_mp_remind_toast_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
                    return;
                }
                IBroadcastMiniAppService iBroadcastMiniAppService = (IBroadcastMiniAppService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastMiniAppService.class), IBroadcastMiniAppService.class, "com.byted.broadcast.lite");
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                kotlin.jvm.internal.l.b(supportFragmentManager, "it.supportFragmentManager");
                Room room4 = this.b;
                iBroadcastMiniAppService.openMiniAppChoosePanel(supportFragmentManager, true, room4 != null ? room4.getId() : 0L, (Bundle) null, (com.bytedance.android.livesdkapi.base.Observer) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.android.livesdkapi.base.Observer.class, "com.byted.broadcast.lite"));
                HashMap hashMap2 = new HashMap();
                Room room5 = this.b;
                if (room5 != null && (ownerUserId = room5.getOwnerUserId()) != null) {
                }
                Room room6 = this.b;
                if (room6 != null && (idStr = room6.getIdStr()) != null) {
                }
                hashMap2.put("_param_live_platform", "live");
                Room room7 = this.b;
                hashMap2.put("live_status_type", (room7 != null ? room7.getId() : 0L) <= 0 ? "live_before" : "live_on");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_mp_anchor_click", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[0]);
                return;
            }
            SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_MINI_APP_TIPS;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_MINI_APP_TIPS");
            String str2 = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
            if (str2 != null && !com.ss.ugc.effectplatform.util.v.a.a(kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).toString())) {
                au.a(str2);
            }
            if (a(this.e)) {
                a2 = new HashMap<>();
            } else {
                a2 = LiveAdUtils.a.a(this.b);
            }
            Map a3 = ak.a(new kotlin.n[]{t.a("launch_from", "live"), t.a("location", "in_live_link"), t.a("scene", "023010")});
            IHostMiniApp hostMiniApp = TTLiveSDK.hostService().hostMiniApp();
            if (hostMiniApp != null) {
                Context context2 = this.l;
                StampInfo stampInfo = this.g;
                if (stampInfo == null || (str = stampInfo.getOpenUrl()) == null) {
                    str = "";
                }
                hostMiniApp.openMiniApp(context2, str, true, MiniAppParamsUtil.buildParams(this.b, true, (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite"), a3), null);
            }
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        String str;
        String valueOf;
        String id;
        String str2;
        String valueOf2;
        String id2;
        StampInfoExtra extra;
        IBroadcastMiniAppService iBroadcastMiniAppService;
        StampInfoExtra extra2;
        String id3;
        String idStr;
        String ownerUserId;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, StampMessage.class)) {
            if ((((StampMessage) ZeusTransformUtils.preCheckCast(bVar2, StampMessage.class, "com.byted.broadcast.lite")).stamps == null || ((StampMessage) ZeusTransformUtils.preCheckCast(bVar2, StampMessage.class, "com.byted.broadcast.lite")).stamps.isEmpty()) && !b()) {
                a(8);
                g();
                this.g = (StampInfo) ZeusTransformUtils.preCheckCast((Object) null, StampInfo.class, "com.byted.broadcast.lite");
            }
            List<StampMessageInfo> list = ((StampMessage) ZeusTransformUtils.preCheckCast(bVar2, StampMessage.class, "com.byted.broadcast.lite")).stamps;
            if (list != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((StampMessageInfo) ZeusTransformUtils.preCheckCast(next, StampMessageInfo.class, "com.byted.broadcast.lite")).type == 4) {
                        collection.add(next);
                    }
                }
                List list2 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
                if (!(!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                    list2 = null;
                }
                if (list2 != null) {
                    StampMessageInfo stampMessageInfo = (StampMessageInfo) ZeusTransformUtils.preCheckCast(s.g(list2), StampMessageInfo.class, "com.byted.broadcast.lite");
                    a aVar = a;
                    kotlin.jvm.internal.l.b(stampMessageInfo, "miniAppStamp");
                    this.g = aVar.a(stampMessageInfo);
                    String str3 = "";
                    if (b()) {
                        StampInfo stampInfo = this.g;
                        if (stampInfo != null && (extra2 = stampInfo.getExtra()) != null && extra2.from_review) {
                            int i2 = extra2.review_status;
                            if (ReviewStatus.INSTANCE.from(i2) == ReviewStatus.NO_REVIEW) {
                                return;
                            }
                            IBroadcastMiniAppService iBroadcastMiniAppService2 = (IBroadcastMiniAppService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastMiniAppService.class), IBroadcastMiniAppService.class, "com.byted.broadcast.lite");
                            if (iBroadcastMiniAppService2 != null) {
                                iBroadcastMiniAppService2.setStampReviewStatus(i2);
                            }
                            HashMap hashMap = new HashMap();
                            Room room = this.b;
                            if (room != null && (ownerUserId = room.getOwnerUserId()) != null) {
                            }
                            Room room2 = this.b;
                            if (room2 != null && (idStr = room2.getIdStr()) != null) {
                            }
                            hashMap.put("_param_live_platform", "live");
                            Room room3 = this.b;
                            hashMap.put("live_status_type", (room3 != null ? room3.getId() : 0L) > 0 ? "live_on" : "live_before");
                            StampInfo stampInfo2 = this.g;
                            if (stampInfo2 != null && (id3 = stampInfo2.getId()) != null) {
                                str3 = id3;
                            }
                            hashMap.put("mp_id", str3);
                            hashMap.put("_param_live_platform", "live");
                            hashMap.put("audit_status", i2 == 1 ? "success" : "fail");
                            com.bytedance.android.livesdk.log.h.a().a("livesdk_mp_card_cover_change_audit_inform", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
                        }
                        if (stampMessageInfo.status == StampInfo.Companion.getSTATUS_OVER()) {
                            Context context = this.l;
                            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context, Activity.class) ? context : null, Activity.class, "com.byted.broadcast.lite");
                            if (activity != null) {
                                Context context2 = (Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite");
                                StampInfo stampInfo3 = this.g;
                                if (stampInfo3 == null) {
                                    kotlin.jvm.internal.l.a();
                                }
                                new MiniAppNotifyDialog(context2, stampInfo3).show();
                            }
                            if (this.j || (iBroadcastMiniAppService = (IBroadcastMiniAppService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastMiniAppService.class), IBroadcastMiniAppService.class, "com.byted.broadcast.lite")) == null) {
                                return;
                            }
                            Room room4 = this.b;
                            iBroadcastMiniAppService.removeStampOnBroadcastFinishedOrCancel(room4 != null ? room4.getId() : 0L, true);
                            return;
                        }
                        return;
                    }
                    StampInfo stampInfo4 = this.g;
                    if (stampInfo4 != null && (extra = stampInfo4.getExtra()) != null && extra.from_review) {
                        if (ReviewStatus.INSTANCE.from(extra.review_status) == ReviewStatus.REVIEW_REJECT) {
                            return;
                        }
                    }
                    com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
                    boolean a2 = kotlin.jvm.internal.l.a(aVar2 != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite") : null, true);
                    int i3 = stampMessageInfo.status;
                    if (i3 == StampInfo.Companion.getSTATUS_OVER()) {
                        a(8);
                        g();
                        return;
                    }
                    if (i3 == StampInfo.Companion.getSTATUS_START()) {
                        if (a2) {
                            return;
                        }
                        a(0);
                        IHostMiniApp hostMiniApp = TTLiveSDK.hostService().hostMiniApp();
                        if (hostMiniApp != null) {
                            StampInfo stampInfo5 = this.g;
                            if (stampInfo5 == null || (str2 = stampInfo5.getOpenUrl()) == null) {
                                str2 = "";
                            }
                            kotlin.n[] nVarArr = new kotlin.n[2];
                            StampInfo stampInfo6 = this.g;
                            if (stampInfo6 != null && (id2 = stampInfo6.getId()) != null) {
                                str3 = id2;
                            }
                            nVarArr[0] = t.a("app_id", str3);
                            StampInfo stampInfo7 = this.g;
                            if (stampInfo7 == null || (valueOf2 = String.valueOf(stampInfo7.getType())) == null) {
                                valueOf2 = String.valueOf(4);
                            }
                            nVarArr[1] = t.a("app_type", valueOf2);
                            hostMiniApp.preloadMiniApp(str2, ak.b(nVarArr), null);
                        }
                        f();
                        e();
                        return;
                    }
                    if (i3 != StampInfo.Companion.getSTATUS_DEFAULT() || a2) {
                        return;
                    }
                    a(0);
                    IHostMiniApp hostMiniApp2 = TTLiveSDK.hostService().hostMiniApp();
                    if (hostMiniApp2 != null) {
                        StampInfo stampInfo8 = this.g;
                        if (stampInfo8 == null || (str = stampInfo8.getOpenUrl()) == null) {
                            str = "";
                        }
                        kotlin.n[] nVarArr2 = new kotlin.n[2];
                        StampInfo stampInfo9 = this.g;
                        if (stampInfo9 != null && (id = stampInfo9.getId()) != null) {
                            str3 = id;
                        }
                        nVarArr2[0] = t.a("app_id", str3);
                        StampInfo stampInfo10 = this.g;
                        if (stampInfo10 == null || (valueOf = String.valueOf(stampInfo10.getType())) == null) {
                            valueOf = String.valueOf(4);
                        }
                        nVarArr2[1] = t.a("app_type", valueOf);
                        hostMiniApp2.preloadMiniApp(str, ak.b(nVarArr2), null);
                    }
                    g();
                    e();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak b2 = this.j ? al.b() : al.a();
        kotlin.jvm.internal.l.b(b2, "if (isFold) ToolbarManag…anagerProvider.unfolded()");
        if (i2 == 0) {
            b2.a(ToolbarButton.MINI_APP.extended());
        } else {
            b2.b(ToolbarButton.MINI_APP.extended());
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar != null) {
            aVar.a("data_live_mini_app_show", Boolean.valueOf(i2 == 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        al.a().b(ToolbarButton.RECHARGE_GUIDE.extended());
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        ToolbarBroadcastStatus toolbarBroadcastStatus;
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 == null) {
            return;
        }
        int hashCode = a2.hashCode();
        if (hashCode == 919040494) {
            if (!a2.equals("data_live_mini_app_commerce_status") || (toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(dVar.b(), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            com.bytedance.ies.sdk.widgets.a aVar = this.e;
            ToolbarBroadcastStatus toolbarBroadcastStatus2 = kotlin.jvm.internal.l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true) ? toolbarBroadcastStatus : null;
            if (toolbarBroadcastStatus2 != null) {
                if (this.j) {
                    if (toolbarBroadcastStatus2.e() == 1) {
                        a(0);
                        View view = this.f;
                        if (view != null) {
                            view.setAlpha(1.0f);
                            return;
                        }
                        return;
                    }
                    a(0);
                    View view2 = this.f;
                    if (view2 != null) {
                        view2.setAlpha(0.5f);
                        return;
                    }
                    return;
                }
                if (toolbarBroadcastStatus2.d() == 1) {
                    View view3 = this.f;
                    if (view3 != null) {
                        view3.setAlpha(1.0f);
                    }
                    a(0);
                    return;
                }
                a(8);
                return;
            }
            return;
        }
        if (hashCode == 1579247770 && a2.equals("cmd_commerce_ad_show") && !b()) {
            com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
            if (kotlin.jvm.internal.l.a(aVar2 != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
                a(8);
                g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        HashMap<String, String> a2;
        String str;
        User owner;
        Map a3;
        String str2;
        String title;
        String idStr;
        String ownerUserId;
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (kotlin.jvm.internal.l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
        if (kotlin.jvm.internal.l.a(aVar2 != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
            return;
        }
        if (a(this.e)) {
            a2 = new HashMap<>();
        } else {
            a2 = LiveAdUtils.a.a(this.b);
        }
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Room room = this.b;
        if (room != null && (ownerUserId = room.getOwnerUserId()) != null) {
        }
        Room room2 = this.b;
        if (room2 != null && (idStr = room2.getIdStr()) != null) {
        }
        map.put("_param_live_platform", "live");
        map.put("enter_from", "live");
        StampInfo stampInfo = this.g;
        String str3 = "";
        if (stampInfo == null || (str = stampInfo.getId()) == null) {
            str = "";
        }
        map.put("mp_id", str);
        StampInfo stampInfo2 = this.g;
        if (stampInfo2 != null && (title = stampInfo2.getTitle()) != null) {
            str3 = title;
        }
        map.put("mp_name", str3);
        com.bytedance.android.livesdk.log.filter.i a4 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (a4 != null && (a3 = a4.a()) != null && (str2 = (String) ZeusTransformUtils.preCheckCast(a3.get("request_id"), String.class, "com.byted.broadcast.lite")) != null) {
        }
        Room room3 = this.b;
        map.put("follow_status", (room3 == null || (owner = room3.getOwner()) == null || !owner.isFollowing()) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        g();
        com.bytedance.ies.sdk.widgets.a aVar3 = this.e;
        if (aVar3 != null) {
            aVar3.a("cmd_dismiss_period_popup", true);
        }
        com.bytedance.ies.sdk.widgets.a aVar4 = this.e;
        if (aVar4 != null) {
            aVar4.a("data_can_period_popup_show", false);
        }
        StampInfo stampInfo3 = this.g;
        if (stampInfo3 != null) {
            this.i = a(this.l, stampInfo3, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(this, a2, map), View.OnClickListener.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite"), map);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388693;
            layoutParams.bottomMargin = (int) (FollowMoveDownUtils.a.b() ? bs.b(this.l, 100.0f) : bs.b(this.l, 50.0f));
            layoutParams.rightMargin = (int) bs.b(this.l, 12.0f);
            View view = this.i;
            if (view != null) {
                view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new j(stampInfo3, this, a2, map), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$showMiniAppBroadcast$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements View.OnClickListener {
        final /* synthetic */ ToolbarMiniAppBehavior a;
        final /* synthetic */ HashMap b;
        final /* synthetic */ Map c;

        i(ToolbarMiniAppBehavior toolbarMiniAppBehavior, HashMap hashMap, Map map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.a = toolbarMiniAppBehavior;
            this.b = hashMap;
            this.c = map2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$showMiniAppBroadcast$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements Runnable {
        final /* synthetic */ StampInfo a;
        final /* synthetic */ ToolbarMiniAppBehavior b;
        final /* synthetic */ HashMap c;
        final /* synthetic */ Map d;

        j(StampInfo stampInfo, ToolbarMiniAppBehavior toolbarMiniAppBehavior, HashMap hashMap, Map map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.a = stampInfo;
            this.b = toolbarMiniAppBehavior;
            this.c = hashMap;
            this.d = map2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view;
            if (!(!kotlin.jvm.internal.l.a(this.b.e != null ? (Boolean) ZeusTransformUtils.preCheckCast(r0.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) || (view = this.b.i) == null) {
                return;
            }
            View view2 = this.b.h;
            if (!ZeusTransformUtils.instanceOf(view2, ViewGroup.class)) {
                view2 = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view2, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup == null || viewGroup.indexOfChild(view) != -1) {
                this.b.a(view, this.a);
            } else {
                View view3 = this.b.h;
                if (!ZeusTransformUtils.instanceOf(view3, ViewGroup.class)) {
                    view3 = null;
                }
                ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(view3, ViewGroup.class, "com.byted.broadcast.lite");
                if (viewGroup2 != null) {
                    viewGroup2.addView(view);
                }
            }
            this.b.a(0);
            View view4 = this.b.i;
            Integer valueOf = view4 != null ? Integer.valueOf(view4.getMeasuredWidth()) : null;
            View view5 = this.b.i;
            Integer valueOf2 = view5 != null ? Integer.valueOf(view5.getMeasuredHeight()) : null;
            if (valueOf == null || valueOf.intValue() <= 0) {
                valueOf = Integer.valueOf(an.a(112.0f));
            }
            if (valueOf2 == null || valueOf2.intValue() <= 0) {
                valueOf2 = Integer.valueOf(an.a(175.0f));
            }
            com.bytedance.ies.sdk.widgets.a aVar = this.b.e;
            if (aVar != null) {
                aVar.a("data_bottom_right_state", new az(true, valueOf.intValue(), valueOf2.intValue()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        View view = this.i;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar != null) {
            aVar.a("data_bottom_right_state", new az(false, 0, 0));
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.a("data_can_period_popup_show", true);
        }
    }

    private final void h() {
        Room room;
        Observable<com.bytedance.android.live.network.response.d<StampInfoResponse>> stampInfo;
        Observable filter;
        Observable compose;
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (kotlin.jvm.internal.l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("cmd_commerce_ad_show", false), Boolean.class, "com.byted.broadcast.lite") : null, true) || (room = this.b) == null || (stampInfo = ((ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite")).getStampInfo(String.valueOf(room.getId()))) == null || (filter = stampInfo.filter((Predicate) ZeusTransformUtils.preCheckCast(e.a, Predicate.class, "com.byted.broadcast.lite"))) == null || (compose = filter.compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite"))) == null) {
            return;
        }
        compose.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(glide.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final boolean a(com.bytedance.ies.sdk.widgets.a aVar) {
        return aVar != null && ((LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.AUDIO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        if (this.e == null) {
            return;
        }
        com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
        String id = a2.getId();
        CardRemoveRequest cardRemoveRequest = new CardRemoveRequest();
        cardRemoveRequest.setOperation(3);
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
        cardRemoveRequest.setRoomId(room != null ? room.getIdStr() : null);
        cardRemoveRequest.setSecUid(id);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            kotlin.jvm.internal.l.b(liveService, "TTLiveService.getLiveService() ?: return");
            new LiveAdServiceImpl().commitCardRemove(cardRemoveRequest, (ILiveAdNetWorkCallback) ZeusTransformUtils.preCheckCast(new c(id), ILiveAdNetWorkCallback.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$commitCardRemove$1", "Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdNetWorkCallback;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/CardCommitRemoveResp;", "onError", "", "error", "", "onSuccess", "response", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ILiveAdNetWorkCallback<CardCommitRemoveResp> {
        final /* synthetic */ String b;

        @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdNetWorkCallback
        public void onError(Throwable error) {
        }

        c(String str) {
            this.b = str;
        }

        @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdNetWorkCallback
        public /* synthetic */ void onSuccess(CardCommitRemoveResp cardCommitRemoveResp) {
            a((CardCommitRemoveResp) ZeusTransformUtils.preCheckCast(cardCommitRemoveResp, CardCommitRemoveResp.class, "com.byted.broadcast.lite"));
        }

        public void a(CardCommitRemoveResp cardCommitRemoveResp) {
            kotlin.jvm.internal.l.d(cardCommitRemoveResp, "response");
            com.bytedance.ies.sdk.widgets.a aVar = ToolbarMiniAppBehavior.this.e;
            if (aVar == null || !aVar.f("data_live_broadcast_preview_info")) {
                return;
            }
            com.bytedance.ies.sdk.widgets.a aVar2 = ToolbarMiniAppBehavior.this.e;
            if (kotlin.jvm.internal.l.a(aVar2 != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true)) {
                com.bytedance.ies.sdk.widgets.a aVar3 = ToolbarMiniAppBehavior.this.e;
                ToolbarBroadcastStatus toolbarBroadcastStatus = aVar3 != null ? (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar3.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite") : null;
                if (toolbarBroadcastStatus != null) {
                    toolbarBroadcastStatus.f(false);
                }
                com.bytedance.ies.sdk.widgets.a aVar4 = ToolbarMiniAppBehavior.this.e;
                if (aVar4 != null) {
                    aVar4.a("data_live_mini_app_commerce_status", toolbarBroadcastStatus);
                }
                String str = this.b;
                kotlin.jvm.internal.l.b(str, "curUserId");
                com.bytedance.android.livesdk.ao.c<Boolean> c = LiveAdUtils.c(str);
                if (kotlin.jvm.internal.l.a(c != null ? (Boolean) ZeusTransformUtils.preCheckCast(c.getValue(), Boolean.class, "com.byted.broadcast.lite") : null, false)) {
                    String str2 = this.b;
                    kotlin.jvm.internal.l.b(str2, "curUserId");
                    com.bytedance.android.livesdk.ao.c<Boolean> c2 = LiveAdUtils.c(str2);
                    if (c2 != null) {
                        c2.setValue(true);
                    }
                }
            }
        }
    }

    private final View a(Context context, StampInfo stampInfo, View.OnClickListener onClickListener, Map<String, String> map, Map<String, String> map2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map<String, String> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        LivePlayerMiniAppCard livePlayerMiniAppCard = new LivePlayerMiniAppCard(context2, null, 0, 6, null);
        livePlayerMiniAppCard.setLiveParams(map3);
        livePlayerMiniAppCard.setLogParams(map4);
        livePlayerMiniAppCard.a(stampInfo);
        livePlayerMiniAppCard.setCloseClickListener(onClickListener2);
        livePlayerMiniAppCard.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(this, map3, map4, stampInfo, onClickListener2), View.OnClickListener.class, "com.byted.broadcast.lite"));
        return (View) ZeusTransformUtils.preCheckCast(livePlayerMiniAppCard, View.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMiniAppBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarMiniAppBehavior$getPlayerMiniAppCard$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.x$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements View.OnClickListener {
        final /* synthetic */ ToolbarMiniAppBehavior a;
        final /* synthetic */ Map b;
        final /* synthetic */ Map c;
        final /* synthetic */ StampInfo d;
        final /* synthetic */ View.OnClickListener e;

        g(ToolbarMiniAppBehavior toolbarMiniAppBehavior, Map map, Map map2, StampInfo stampInfo, View.OnClickListener onClickListener) {
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            this.a = toolbarMiniAppBehavior;
            this.b = map3;
            this.c = map4;
            this.d = stampInfo;
            this.e = onClickListener2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            String str2;
            User owner;
            Map a;
            String str3;
            String idStr;
            String ownerUserId;
            this.a.d();
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            Room room = this.a.b;
            if (room != null && (ownerUserId = room.getOwnerUserId()) != null) {
            }
            Room room2 = this.a.b;
            if (room2 != null && (idStr = room2.getIdStr()) != null) {
            }
            map.put("_param_live_platform", "live");
            map.put("enter_from", "live");
            StampInfo stampInfo = this.a.g;
            if (stampInfo == null || (str = stampInfo.getId()) == null) {
                str = "";
            }
            map.put("mp_id", str);
            StampInfo stampInfo2 = this.a.g;
            if (stampInfo2 == null || (str2 = stampInfo2.getTitle()) == null) {
                str2 = "";
            }
            map.put("mp_name", str2);
            com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
            if (a2 != null && (a = a2.a()) != null && (str3 = (String) ZeusTransformUtils.preCheckCast(a.get("request_id"), String.class, "com.byted.broadcast.lite")) != null) {
            }
            Room room3 = this.a.b;
            map.put("follow_status", (room3 == null || (owner = room3.getOwner()) == null || !owner.isFollowing()) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
            kotlin.jvm.internal.l.b(a3, FileUtils.FILTER);
            if (a3.a().containsKey("enter_from_merge")) {
                String str4 = (String) ZeusTransformUtils.preCheckCast(a3.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
                if (str4 == null) {
                    str4 = "";
                }
                map.put("enter_from_merge", str4);
            }
            if (a3.a().containsKey("enter_method")) {
                String str5 = (String) ZeusTransformUtils.preCheckCast(a3.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
                map.put("enter_method", str5 != null ? str5 : "");
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_mp_explain_card_click", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, StampInfo stampInfo) {
        if (!ZeusTransformUtils.instanceOf(view, LivePlayerMiniAppCard.class)) {
            view = null;
        }
        LivePlayerMiniAppCard livePlayerMiniAppCard = (LivePlayerMiniAppCard) ZeusTransformUtils.preCheckCast(view, LivePlayerMiniAppCard.class, "com.byted.broadcast.lite");
        if (livePlayerMiniAppCard != null) {
            livePlayerMiniAppCard.a(stampInfo);
        }
    }
}
