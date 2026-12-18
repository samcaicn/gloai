package com.bytedance.android.livesdk.provider;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.live.base.api.outer.ILivePreviewLayoutWrapper;
import com.bytedance.android.live.base.api.outer.ILiveProviderWrapper;
import com.bytedance.android.live.base.api.outer.ILiveViewWrapper;
import com.bytedance.android.live.base.api.outer.IStandalonePreviewViewWrapper;
import com.bytedance.android.live.base.api.outer.data.AnchorInfoWrapper;
import com.bytedance.android.live.base.api.outer.data.CityWrapper;
import com.bytedance.android.live.base.api.outer.data.RoomInfoWrapper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveToBProperty;
import com.bytedance.android.livesdk.config.feed.LiveFeedAdParams;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.preview.LiveAdHelper;
import com.bytedance.android.livesdk.preview.StandalonePreviewCoverView;
import com.bytedance.android.livesdk.preview.f;
import com.bytedance.android.livesdk.provider.outer.LiveOpenApi;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.date.DateDef;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements ILiveProviderWrapper {
    private static final b a = new b();

    public static ILiveProviderWrapper a() {
        return a;
    }

    public static String a(int i) {
        String str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENTER_FROM_MERGE_BY_SCENE.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("" + i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENTER_FROM_MERGE_BY_SCENE.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(Room.USER_FROM_TIMELINE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return TextUtils.isEmpty(str) ? "homepage_hot" : str;
    }

    public static String b(int i) {
        String str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENTER_METHOD_BY_SCENE.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("" + i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENTER_METHOD_BY_SCENE.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(Room.USER_FROM_TIMELINE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return TextUtils.isEmpty(str) ? "live_3rd" : str;
    }

    public static String c(int i) {
        String str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.CHANNEL_ID_BY_SCENE.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("" + i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.CHANNEL_ID_BY_SCENE.getValue(), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(Room.USER_FROM_TIMELINE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return TextUtils.isEmpty(str) ? "160002" : str;
    }

    public String getIdentity() throws Exception {
        String c = c();
        if (TextUtils.isEmpty(c)) {
            Log.i("LiveProvider", "getIdentity: appId is empty");
            return "";
        }
        LiveToBProperty liveToBProperty = (LiveToBProperty) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gJ.getValue(), LiveToBProperty.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!c.equals(liveToBProperty.getAppId())) {
            liveToBProperty.setCacheTime(0L);
            liveToBProperty.setAppId(c);
            liveToBProperty.setCacheValue("");
            com.bytedance.android.livesdk.ao.b.gJ.setValue(liveToBProperty);
        }
        if (System.currentTimeMillis() - liveToBProperty.getCacheTime() < DateDef.HOUR && !TextUtils.isEmpty(liveToBProperty.getCacheValue())) {
            return liveToBProperty.getCacheValue();
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            Log.i("LiveProvider", "getIdentity: network is unavailable");
            return "";
        }
        liveToBProperty.setCacheTime(0L);
        liveToBProperty.setCacheValue("");
        com.bytedance.android.livesdk.ao.b.gJ.setValue(liveToBProperty);
        SsResponse<com.bytedance.android.live.network.response.d<String>> execute = ((LiveOpenApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LiveOpenApi.class), LiveOpenApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getUserIdentity().execute();
        if (execute == null || !execute.isSuccessful() || execute.body() == null) {
            return "";
        }
        String str = (String) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(execute.body(), com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).data, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(str)) {
            liveToBProperty.setCacheTime(System.currentTimeMillis());
            liveToBProperty.setCacheValue(str);
            com.bytedance.android.livesdk.ao.b.gJ.setValue(liveToBProperty);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getCirculationData() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.provider.b.getCirculationData():java.lang.String");
    }

    public ILiveViewWrapper getLiveView(Context context, int i, String str, boolean z, Bundle bundle) {
        a a2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle == null || TextUtils.isEmpty(bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, ""))) {
            return null;
        }
        if (((List) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_AD_POSITION.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains("" + i) && TextUtils.isEmpty(bundle.getString("live_ad_extra"))) {
            Log.i("LiveProvider", "getLiveView: ad position without ad extra");
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("enter_from_merge", a(i));
        bundle2.putString("enter_method", b(i));
        bundle2.putString("open_room_id", str);
        bundle2.putLong("scene", i);
        String string = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, "");
        bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, string);
        String a3 = LiveAdHelper.a.a(bundle.getString("live_ad_extra", null));
        String a4 = LiveAdHelper.a.a(bundle.getString("live_track_extra", null));
        if ((!TextUtils.isEmpty(a3) || !TextUtils.isEmpty(a4)) && (a2 = a(a3, a4, str, i, string)) != null && a2.a()) {
            if (a2.c != i) {
                bundle2.putString("enter_from_merge", a(a2.c));
                bundle2.putString("enter_method", b(a2.c));
                bundle2.putLong("scene", a2.c);
            }
            if (!a2.a.equals(str)) {
                bundle2.putString("open_room_id", a2.a);
            }
            if (!a2.b.equals(string)) {
                bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, a2.b);
            }
            String b = a2.b();
            if (!TextUtils.isEmpty(b)) {
                bundle2.putString(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_STRING, b);
            }
        }
        TobArgsHelper.a.a(bundle, bundle2);
        return new com.bytedance.android.livesdk.provider.outer.c(context2, bundle2, z);
    }

    private a a(String str, String str2, String str3, int i, String str4) {
        try {
            if (!TextUtils.isEmpty(str2)) {
                a aVar = new a();
                aVar.a = str3;
                aVar.c = i;
                aVar.b = str4;
                aVar.d = str2;
                return aVar;
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (a) ZeusTransformUtils.preCheckCast(new Gson().fromJson(str, a.class), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* compiled from: LiveProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {

        @SerializedName(alternate = {"requestId"}, value = ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID)
        public String b;

        @SerializedName("log_extra")
        public String d;

        @SerializedName(alternate = {"openRoomId"}, value = "open_room_id")
        public String a = "";

        @SerializedName("position")
        public int c = -1;

        public boolean a() {
            return (TextUtils.isEmpty(this.a) || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.d) || this.c < 0) ? false : true;
        }

        public String b() {
            if (TextUtils.isEmpty(this.d)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(this.d);
                return new Gson().toJson(new LiveFeedAdParams(jSONObject.optString(AppConstants.BUNDLE_AD_ID, ""), jSONObject.optString("creative_id", ""), jSONObject.optString("log_extra", ""), jSONObject.optString("live_sdk_info_extra", "")));
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public void startLive(Context context, int i, String str, final Bundle bundle) {
        a a2;
        final int i2;
        String str2;
        final String b;
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle == null || TextUtils.isEmpty(bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, ""))) {
            Log.i("LiveProvider", "startLive: request_id is empty");
            return;
        }
        if (((List) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_AD_POSITION.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains("" + i) && TextUtils.isEmpty(bundle.getString("live_ad_extra"))) {
            Log.i("LiveProvider", "startLive: ad position without ad extra");
            return;
        }
        String string = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, "");
        String a3 = LiveAdHelper.a.a(bundle.getString("live_ad_extra", null));
        String a4 = LiveAdHelper.a.a(bundle.getString("live_track_extra", null));
        if ((TextUtils.isEmpty(a3) && TextUtils.isEmpty(a4)) || (a2 = a(a3, a4, str, i, string)) == null || !a2.a()) {
            i2 = i;
            b = null;
            str2 = str;
        } else {
            int i3 = a2.c != i ? a2.c : i;
            String str3 = !str.equals(a2.a) ? a2.a : str;
            if (!a2.b.equals(string)) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, a2.b);
            }
            i2 = i3;
            str2 = str3;
            b = a2.b();
        }
        TobArgsHelper.a.a(bundle);
        OpenRoomHelper.a.a(str2, new CallbackWrapper() { // from class: com.bytedance.android.livesdk.provider.-$$Lambda$b$slLCYTTolUST8zbWRSaEujH1Ij4
            public final void invoke(Object obj) {
                b.this.a(b, context2, i2, bundle, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Context context, int i, Bundle bundle, Object obj) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(obj, Room.class)) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(obj, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str)) {
                room.adRawString = str;
            }
            a(context2, i, room, bundle);
        }
        if (obj == null) {
            j.b().a("LiveProvider", "startLive: room data is null");
        } else if (ZeusTransformUtils.instanceOf(obj, Throwable.class)) {
            au.c("进房失败");
            j.b().a("LiveProvider", (Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void reportShow(final int i, final String str, final Bundle bundle) {
        if (bundle == null || TextUtils.isEmpty(bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, ""))) {
            return;
        }
        OpenRoomHelper.a.a(str, new CallbackWrapper() { // from class: com.bytedance.android.livesdk.provider.-$$Lambda$b$TPHkMwyhx5E5q6uBrZFIpz5wRGU
            public final void invoke(Object obj) {
                b.this.a(i, bundle, str, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, Bundle bundle, String str, Object obj) {
        a a2;
        if (obj == null) {
            Log.i("LiveProvider", "reportShow: reportShow: result = null");
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Throwable.class)) {
            Log.i("LiveProvider", "reportShow: reportShow: result is Throwable");
            if (k.a()) {
                ((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).printStackTrace();
                return;
            }
            return;
        }
        if (!ZeusTransformUtils.instanceOf(obj, Room.class)) {
            Log.i("LiveProvider", "reportShow: reportShow: result is not Room, but " + obj.getClass());
            return;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(obj, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String string = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, "");
        String str2 = null;
        String a3 = LiveAdHelper.a.a(bundle.getString("live_ad_extra", null));
        String a4 = LiveAdHelper.a.a(bundle.getString("live_track_extra", null));
        if ((!TextUtils.isEmpty(a3) || !TextUtils.isEmpty(a4)) && (a2 = a(a3, a4, str, i, string)) != null && a2.a()) {
            if (a2.c != i) {
                i = a2.c;
            }
            if (!a2.b.equals(string)) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, a2.b);
            }
            str2 = a2.b();
        }
        room.adRawString = str2;
        TobArgsHelper.a.a(bundle);
        LiveAdHelper.a.a(room, (Integer) (-1));
        if (room != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(IPerformanceManager.Params.room_id, room.getIdStr());
            hashMap.put(IPerformanceManager.Params.room_type, room.isMediaRoom() ? "media" : "normal");
            hashMap.put("action_type", "click");
            hashMap.put("enter_from_merge", a(i));
            hashMap.put("enter_method", b(i));
            hashMap.put("anchor_id", room.getOwnerUserId());
            hashMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, ""));
            LiveAdHelper.a.a(hashMap, room);
            h.a().a("livesdk_live_show", hashMap, new Object[0]);
        }
    }

    public List<RoomInfoWrapper> getRoomInfoList(int i, int i2, int i3) throws Exception {
        return getRoomInfoList(i, i2, i3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.bytedance.android.live.base.api.outer.data.RoomInfoWrapper> getRoomInfoList(int r14, int r15, int r16, android.os.Bundle r17) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.provider.b.getRoomInfoList(int, int, int, android.os.Bundle):java.util.List");
    }

    public IStandalonePreviewViewWrapper makeStandalonePreviewView(Context context, int i, Bundle bundle) {
        a a2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!b()) {
            j.b().a("IStandalonePreviewView", "getRoomInfoList: appId not in whitelist");
            return null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (((List) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_AD_POSITION.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains("" + i) && TextUtils.isEmpty(bundle.getString("live_ad_extra"))) {
            Log.i("LiveProvider", "makeStandalonePreviewView: ad position without ad extra");
            return null;
        }
        bundle.putLong("scene", i);
        TobArgsHelper.a.a(bundle);
        String string = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, "");
        String a3 = LiveAdHelper.a.a(bundle.getString("live_ad_extra", null));
        String a4 = LiveAdHelper.a.a(bundle.getString("live_track_extra", null));
        if ((!TextUtils.isEmpty(a3) || !TextUtils.isEmpty(a4)) && (a2 = a(a3, a4, bundle.getString("open_room_id", null), i, string)) != null && a2.a()) {
            if (a2.c != i) {
                bundle.putLong("scene", a2.c);
            }
            if (!a2.a.equals(bundle.getString("open_room_id", null))) {
                bundle.putString("open_room_id", a2.a);
            }
            if (!a2.b.equals(string)) {
                bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, a2.b);
            }
            String b = a2.b();
            if (!TextUtils.isEmpty(b)) {
                bundle.putString(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_STRING, b);
            }
        }
        return new StandalonePreviewCoverView(context2, bundle);
    }

    public ILivePreviewLayoutWrapper getILivePreviewLayout(ILivePreviewLayoutWrapper.BuilderWrapper builderWrapper) {
        if (builderWrapper == null) {
            Log.e("LiveProvider", "getILivePreviewLayout: builder is null");
            return null;
        }
        if (!b()) {
            Log.e("LiveProvider", "getILivePreviewLayout: your appId is not in allowlist");
            return null;
        }
        builderWrapper.getArguments().putBoolean("live_preview_cover_view_smooth_enter", builderWrapper.isSmoothEnterEnable());
        builderWrapper.getArguments().putBoolean("live_preview_cover_view_auto_enter", builderWrapper.isAutoEnterEnable());
        builderWrapper.getArguments().putBoolean("live_preview_cover_view_can_show_dislike", builderWrapper.isCanShowDislike());
        TobArgsHelper.a.a(builderWrapper.getArguments());
        return new f((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builderWrapper.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(builderWrapper.getLiveBorderAnimController()).a(builderWrapper.getArguments()).a(builderWrapper.isShowTopList()).b(builderWrapper.isShowTopListAtOnce()).c(builderWrapper.isEnablePullToRefresh()).a();
    }

    private RoomInfoWrapper a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("open_room_id", "");
            String optString2 = jSONObject.optString(AppConstants.BUNDLE_TITLE, "");
            String optString3 = jSONObject.optString(LynxVideoManagerLite.COVER, "");
            String optString4 = jSONObject.optString("count", "");
            long optLong = jSONObject.optLong("orientation", 0L);
            long optLong2 = jSONObject.optLong("status", 0L);
            String optString5 = jSONObject.optString("owner", "");
            if (TextUtils.isEmpty(optString5)) {
                optString5 = jSONObject.optString("Owner", "");
            }
            String optString6 = jSONObject.optString("city", "");
            return new RoomInfoWrapper(optString, optString2, optString3, optString4, optLong, c(optString6), optLong2, d(optString5), "", jSONObject.optString("track_extra", ""), b(jSONObject.optString("extra_cover", "")));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private HashMap<Integer, String> b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            if (keys == null) {
                return null;
            }
            HashMap<Integer, String> hashMap = new HashMap<>();
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String string = jSONObject.getString(str2);
                if (!TextUtils.isEmpty(string)) {
                    hashMap.put(Integer.valueOf(Integer.parseInt(str2)), string);
                }
            }
            return hashMap;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private CityWrapper c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new CityWrapper(new JSONObject(str).optString("city_name", ""));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private AnchorInfoWrapper d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new AnchorInfoWrapper(jSONObject.optString("open_id", ""), jSONObject.optString("nickname", ""), jSONObject.optString("avatar", ""), jSONObject.optLong("fans_count", 0L));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void a(Context context, int i, Room room, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (room == null) {
            return;
        }
        String str = "";
        if (bundle != null && bundle.containsKey(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID)) {
            str = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, "");
        }
        Bundle bundle2 = new Bundle();
        LiveAdHelper.a.a(bundle2, room);
        bundle2.putString("anchor_id", room.getOwnerUserId());
        Bundle bundle3 = new Bundle();
        bundle3.putString("enter_from_merge", a(i));
        bundle3.putString("enter_method", b(i));
        bundle3.putString("anchor_id", room.getOwnerUserId());
        bundle3.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, str);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle3);
        if (bundle != null && bundle.containsKey(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB)) {
            String string = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB);
            if (!TextUtils.isEmpty(string)) {
                bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB, string);
            }
        }
        TTLiveSDK.hostService().action().startLive(context2, room.getRoomId(), bundle2);
        LiveAdHelper.a.b(room, -1);
    }

    private String c() {
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return iHostContext != null ? String.valueOf(iHostContext.appId()) : "";
    }

    public boolean b() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gL.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            return true;
        }
        return ((List) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.RECOMMEND_ENABLE_APPID_WHITELIST.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(c()) || ((List) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.RECOMMEND_ENABLE_APPID_WHITELIST.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains("*");
    }
}
