package com.bytedance.android.livesdk.rank;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.w;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.rank.view.widget.DefaultWidget;
import com.bytedance.android.livesdk.rank.view.widget.LandscapeRankInfoWidget;
import com.bytedance.android.livesdk.rank.watchuser.view.LiveRoomWatchUserWidget;
import com.bytedance.android.livesdk.utils.UriQueryView;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.live.datacontext.DataContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RankService implements IRankService {

    @Inject
    @Named("hourrank")
    Class<? extends LiveRecyclableWidget> dailyRankClass;
    private b mRankMonitor;
    private Map<Class<?>, Object> providerMap;

    @Inject
    @Named("rank_entrance")
    Class<? extends LiveRecyclableWidget> rankEntranceClass;

    @Inject
    @Named("vertical_rank_entrance")
    Class<? extends LiveRecyclableWidget> verticalRankEntranceClass;

    public RankService() {
        com.bytedance.android.livesdk.rank.di.a.a().b(com.bytedance.android.livesdk.chatroom.i.b.a((com.bytedance.ies.sdk.widgets.a) null, 0L)).a().a(this);
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public DialogFragment getLinkerRankDialog(Activity activity, com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.livesdk.rank.model.e eVar, User user) {
        return LinkerRankDialog.a.a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), eVar, user, aVar);
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public com.bytedance.android.livesdk.chatroom.presenter.n<e> getWatchUserPresenter() {
        return new com.bytedance.android.livesdk.rank.c.a();
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public b getRankMonitor() {
        if (this.mRankMonitor == null) {
            this.mRankMonitor = new j();
        }
        return this.mRankMonitor;
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public Class<? extends LiveRecyclableWidget> getRankWidget(int i, com.bytedance.ies.sdk.widgets.a aVar) {
        if (i == 0) {
            return ((String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.DAILY_RANK_LYNX_SCHEME.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty() ? this.dailyRankClass : this.rankEntranceClass;
        }
        if (i == 1) {
            return LiveRoomWatchUserWidget.class;
        }
        if (i == 5) {
            return LandscapeRankInfoWidget.class;
        }
        if (i == 8) {
            return this.verticalRankEntranceClass;
        }
        return DefaultWidget.class;
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public DialogFragment getLynxRankDialog(com.bytedance.ies.sdk.widgets.a aVar, int i, Room room, long j, Function1<Integer, Void> function1) {
        String str;
        String str2;
        String str3;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str4 = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.DAILY_RANK_LYNX_SCHEME.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        try {
            Uri parse = Uri.parse(str4);
            String queryParameter = parse.getQueryParameter("url");
            if (room != null) {
                str2 = String.valueOf(room.getId());
                if (room.getOwner() != null) {
                    str3 = String.valueOf(room.getOwner().getId());
                    str = room.getOwner().getSecUid();
                } else {
                    str = "";
                    str3 = str;
                }
            } else {
                str = "";
                str2 = str;
                str3 = str2;
            }
            com.bytedance.android.live.base.model.user.h a = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a();
            Uri.Builder appendQueryParameter = Uri.parse(queryParameter).buildUpon().appendQueryParameter("sec_anchor_id", str).appendQueryParameter("anchor_id", str3).appendQueryParameter("sec_user_id", a != null ? a.getSecUid() : "").appendQueryParameter(IPerformanceManager.Params.room_id, str2).appendQueryParameter("has_cart", Room.USER_FROM_TIMELINE).appendQueryParameter("timestamp", String.valueOf(j)).appendQueryParameter("open_type", i == 4 ? Room.USER_FROM_FOLLOW : String.valueOf(i));
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            Iterator<String> it = parse.getQueryParameterNames().iterator();
            while (it.hasNext()) {
                String str5 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if ("url".equals(str5)) {
                    clearQuery.appendQueryParameter(str5, appendQueryParameter.toString());
                } else {
                    clearQuery.appendQueryParameter(str5, parse.getQueryParameter(str5));
                }
            }
            com.bytedance.android.live.browser.webview.b.i generateWebDialogBuilder = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).generateWebDialogBuilder(clearQuery.build().toString());
            if (generateWebDialogBuilder != null) {
                return generateWebDialogBuilder.a(new w(this, function12, i) { // from class: com.bytedance.android.livesdk.rank.RankService.1
                    final /* synthetic */ Function1 a;
                    final /* synthetic */ int b;
                    final /* synthetic */ RankService c;

                    {
                        Function1 function13 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = this;
                        this.a = function13;
                        this.b = i;
                    }

                    public void a() {
                        this.a.invoke(Integer.valueOf(this.b));
                    }
                }).a();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public com.bytedance.android.livesdk.h getLynxUserRankDialog(int i, Room room, String str, long j, Function1<Integer, Void> function1) {
        String str2;
        String str3;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str4 = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.USER_RANK_LYNX_SCHEME.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        try {
            Uri parse = Uri.parse(str4);
            String queryParameter = parse.getQueryParameter("url");
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            String str5 = "";
            if (room != null) {
                String valueOf = String.valueOf(room.getId());
                if (room.getOwner() != null) {
                    str2 = String.valueOf(room.getOwner().getId());
                    str5 = room.getOwner().getUnionId();
                    str3 = valueOf;
                } else {
                    str3 = valueOf;
                    str2 = "";
                }
            } else {
                str2 = "";
                str3 = str2;
            }
            Uri.Builder appendQueryParameter = Uri.parse(queryParameter).buildUpon().appendQueryParameter("anchor_union_id", str5).appendQueryParameter("anchor_open_id", str2).appendQueryParameter("user_union_id", ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a().getUnionId()).appendQueryParameter(IPerformanceManager.Params.room_id, str3).appendQueryParameter("audience_count", str).appendQueryParameter("timestamp", String.valueOf(j));
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            Iterator<String> it = parse.getQueryParameterNames().iterator();
            while (it.hasNext()) {
                String str6 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if ("url".equals(str6)) {
                    clearQuery.appendQueryParameter(str6, appendQueryParameter.toString());
                } else {
                    clearQuery.appendQueryParameter(str6, parse.getQueryParameter(str6));
                }
            }
            com.bytedance.android.live.browser.webview.b.i generateWebDialogBuilder = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).generateWebDialogBuilder(clearQuery.build().toString());
            if (generateWebDialogBuilder == null) {
                return null;
            }
            try {
                return generateWebDialogBuilder.a(new w(this, function12, i) { // from class: com.bytedance.android.livesdk.rank.RankService.2
                    final /* synthetic */ Function1 a;
                    final /* synthetic */ int b;
                    final /* synthetic */ RankService c;

                    {
                        Function1 function13 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = this;
                        this.a = function13;
                        this.b = i;
                    }

                    public void a() {
                        this.a.invoke(Integer.valueOf(this.b));
                    }
                }).a();
            } catch (UnsupportedOperationException unused) {
                return null;
            }
        } catch (UnsupportedOperationException unused2) {
        }
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public IRankContext provideRankContext(DataContext dataContext) {
        return com.bytedance.android.livesdk.rank.di.a.a().b((com.bytedance.android.livesdk.chatroom.i) ZeusTransformUtils.preCheckCast(dataContext, com.bytedance.android.livesdk.chatroom.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().b();
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public void jump2Room(Activity activity, com.bytedance.ies.sdk.widgets.a aVar, String str, String str2, String str3, long[] jArr, long j, int i, c cVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Bundle bundle = new Bundle();
        bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, str);
        bundle.putString("enter_from", "live_detail");
        bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, str);
        bundle.putString("anchor_id", str2);
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (a != null && a.a() != null) {
            bundle.putString("enter_from_merge", "live_detail");
            bundle.putString("enter_method", str);
        }
        bundle.putString("starlight_rank", String.valueOf(str3));
        Bundle bundle2 = new Bundle();
        bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE_V1, str);
        bundle.putBundle(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_EXTRA_V1, bundle2);
        bundle.putString("anchor_id", str2);
        bundle.putLongArray(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_IDS, jArr);
        if (cVar2 != null) {
            cVar2.a(activity2, aVar, bundle, 3);
        }
        com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherRoomEvent(j, "live_detail", bundle));
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public void showAnnieRankDialog(Context context, String str, int i, Room room, String str2, long j, Function1<Integer, Void> function1, DialogInterface.OnDismissListener onDismissListener, boolean z) {
        String str3;
        String str4;
        String str5;
        Context context2;
        Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str6 = (String) ZeusTransformUtils.preCheckCast(((z && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.OPEN_LITE_USE_NEW_AUDIENCE_LIST_SCHEME.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) ? LiveConfigSettingKeys.OPEN_LITE_AUDIENCE_LIST_SCHEME : LiveConfigSettingKeys.USER_RANK_LYNX_SCHEME).getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str6)) {
            function12.invoke(Integer.valueOf(i));
            return;
        }
        try {
            Uri parse = Uri.parse(str6);
            String queryParameter = parse.getQueryParameter("url");
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            UriQueryView uriQueryView = new UriQueryView(queryParameter);
            uriQueryView.a("include_offline");
            String str7 = "";
            if (room != null) {
                str4 = String.valueOf(room.getId());
                str5 = room.officialChannelInfo == null ? "" : "carousel";
                if (room.getOwner() != null) {
                    str7 = String.valueOf(room.getOwner().getId());
                    str3 = room.getOwner().getSecUid();
                } else {
                    str3 = "";
                }
            } else {
                str3 = "";
                str4 = str3;
                str5 = str4;
            }
            com.bytedance.android.live.base.model.user.h a = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a();
            if (TextUtils.isEmpty(str7)) {
                str7 = a.getId();
            }
            if (z) {
                context2 = context3;
                uriQueryView.a("is_openlive_lite", "1");
                uriQueryView.a("openlite_anchor_id", str7);
                uriQueryView.a("audiance_uv_cnt", str2);
            } else {
                context2 = context3;
            }
            UriQueryView uriQueryView2 = new UriQueryView(parse);
            uriQueryView2.a("url", uriQueryView.toString());
            String uriQueryView3 = uriQueryView2.toString();
            String secUid = a.getSecUid();
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_union_id", str3);
            hashMap.put("anchor_open_id", str7);
            hashMap.put("include_offline", str);
            hashMap.put("user_union_id", secUid);
            hashMap.put(IPerformanceManager.Params.room_id, str4);
            hashMap.put("audience_count", str2);
            hashMap.put("timestamp", String.valueOf(j));
            hashMap.put("enter_from", "online_entrance");
            hashMap.put(IPerformanceManager.Params.room_type, str5);
            hashMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ID, l.CC.a(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ID, com.bytedance.android.livesdk.log.h.a().a(s.class)));
            try {
                ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showHybridDialog(context2, Uri.parse(com.bytedance.android.livesdk.chatroom.k.a(uriQueryView3, hashMap)).buildUpon().appendQueryParameter("hybrid_type", "lynx").build(), new com.bytedance.android.annie.a.e.a(this, function12, i) { // from class: com.bytedance.android.livesdk.rank.RankService.3
                    final /* synthetic */ Function1 a;
                    final /* synthetic */ int b;
                    final /* synthetic */ RankService c;

                    {
                        Function1 function13 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = this;
                        this.a = function13;
                        this.b = i;
                    }

                    public boolean b(int i2, String str8) {
                        this.a.invoke(Integer.valueOf(this.b));
                        return true;
                    }
                }, onDismissListener2);
            } catch (UnsupportedOperationException unused) {
            }
        } catch (UnsupportedOperationException unused2) {
        }
    }

    @Override // com.bytedance.android.livesdk.rank.IRankService
    public void showAnnieHourRankDialog(Context context, com.bytedance.ies.sdk.widgets.a aVar, int i, Room room, boolean z, boolean z2, long j, Map<String, Object> map, Function1<Integer, Void> function1) {
        String str;
        String str2;
        String str3;
        String str4 = Room.USER_FROM_TIMELINE;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str5 = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.DAILY_RANK_LYNX_SCHEME.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str5)) {
            function12.invoke(Integer.valueOf(i));
            return;
        }
        try {
            Uri parse = Uri.parse(str5);
            if (room != null) {
                str2 = String.valueOf(room.getId());
                if (room.getOwner() != null) {
                    str3 = String.valueOf(room.getOwner().getId());
                    str = room.getOwner().getUnionId();
                } else {
                    str = "";
                    str3 = str;
                }
            } else {
                str = "";
                str2 = str;
                str3 = str2;
            }
            com.bytedance.android.live.base.model.user.h a = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a();
            String unionId = a != null ? a.getUnionId() : "";
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_union_id", str);
            hashMap.put("anchor_open_id", str3);
            hashMap.put("user_union_id", unionId);
            hashMap.put(IPerformanceManager.Params.room_id, str2);
            hashMap.put("has_cart", Room.USER_FROM_TIMELINE);
            hashMap.put("open_type", String.valueOf(i));
            hashMap.put("vertical_entrance", z2 ? "1" : Room.USER_FROM_TIMELINE);
            if (map2 != null) {
                Object obj = map2.get(IRankService.KEY_RANK_ENTRANCE_DISPLAY_KTV);
                if (ZeusTransformUtils.instanceOf(obj, Boolean.class) && ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                    str4 = "1";
                }
                hashMap.put("display_ktv_rank", str4);
            }
            ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showHybridDialog(context2, Uri.parse(com.bytedance.android.livesdk.chatroom.k.a(str5, hashMap)).buildUpon().appendQueryParameter("hybrid_type", "lynx").build(), new com.bytedance.android.annie.a.e.a(this, parse.getQueryParameter("fallback_url"), function12, i) { // from class: com.bytedance.android.livesdk.rank.RankService.4
                final /* synthetic */ String a;
                final /* synthetic */ Function1 b;
                final /* synthetic */ int c;
                final /* synthetic */ RankService d;

                {
                    Function1 function13 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.d = this;
                    this.b = function13;
                    this.c = i;
                }

                public boolean b(int i2, String str6) {
                    if (!TextUtils.isEmpty(this.a)) {
                        return false;
                    }
                    this.b.invoke(Integer.valueOf(this.c));
                    return true;
                }
            }, (DialogInterface.OnDismissListener) null);
        } catch (Exception unused) {
        }
    }
}
