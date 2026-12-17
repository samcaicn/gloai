package com.bytedance.android.openbroadcast.broadcast;

import android.os.Build;
import com.bytedance.android.dy.saas.auth.DouyinAuthManager;
import com.bytedance.android.dy.saas.auth.Token;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.broadcast.HeaderParams;
import com.bytedance.android.openbroadcast.broadcast.util.EventReport;
import com.bytedance.android.openbroadcast.net.NetApi;
import com.bytedance.android.openbroadcast.wrapper.model.AccountInfoRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CreateInfoResp;
import com.bytedance.android.openbroadcast.wrapper.model.EndLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.PermissionResp;
import com.bytedance.android.openbroadcast.wrapper.model.PermissionStatus;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.RoomStatusRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.SendStatusRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveRequestManager.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010#\u001a\u0004\u0018\u00010$J\b\u0010%\u001a\u0004\u0018\u00010&J\n\u0010'\u001a\u0004\u0018\u00010(H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010\u0004J@\u0010,\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/J\b\u00100\u001a\u0004\u0018\u000101J2\u00102\u001a\u0004\u0018\u00010\u00042\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00042\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u000107H\u0002J\u001a\u00108\u001a\u0004\u0018\u0001092\b\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010:\u001a\u00020;J\u001c\u0010<\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010AJT\u0010B\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u0002042\u0016\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/2\u0016\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/JB\u0010F\u001a\u0004\u0018\u00010=2\u0006\u0010C\u001a\u0002042\u0016\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/2\u0016\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/H\u0002J^\u0010G\u001a\u0004\u0018\u00010=2\u0006\u0010H\u001a\u0002042\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u0002042\u0016\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/2\u0016\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/H\u0002J@\u0010I\u001a\u0004\u0018\u00010=2\u0006\u0010C\u001a\u0002042\u0016\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/2\u0016\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010/J\u001c\u0010J\u001a\u0004\u0018\u00010K2\b\u0010+\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010H\u001a\u000204R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u0015R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015¨\u0006L"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/LiveRequestManager;", "", "()V", "CLOSE_ROOM_URL", "", "CREATE_INFO_URL", "CREATE_ROOM_URL", "LIVE_HOST", "PERMISSION_APPLY_URL", "PERMISSION_STATUS_URL", "PING_URL", "RESUME_ROOM_URL", "ROOM_STATUS_URL", "SDK_VERSION", "USER_ME_URL", "appId", Api.KEY_CHANNEL, "clientKey", "getClientKey", "()Ljava/lang/String;", "setClientKey", "(Ljava/lang/String;)V", "deviceModel", "getDeviceModel", "gameId", "getGameId", "setGameId", "installID", "ppeChannel", "versionCode", "webcastAppId", "getWebcastAppId", "setWebcastAppId", "applyPermission", "Lcom/bytedance/android/openbroadcast/wrapper/model/PermissionResp;", "getAccountInfo", "Lcom/bytedance/android/openbroadcast/wrapper/model/AccountInfoRespWrapper;", "getCreateInfo", "Lcom/bytedance/android/openbroadcast/wrapper/model/CreateInfoResp;", "getPermissionStatus", "Lcom/bytedance/android/openbroadcast/wrapper/model/PermissionStatus;", "getRoomStatus", "Lcom/bytedance/android/openbroadcast/wrapper/model/RoomStatusRespWrapper;", "openRoomId", "initConfig", "", "initExtra", "", "resumeRoom", "Lcom/bytedance/android/openbroadcast/wrapper/model/ResumeLiveRespWrapper;", "sendRequest", "isPost", "", "url", Api.COL_PARAM, "", "sendStatus", "Lcom/bytedance/android/openbroadcast/wrapper/model/SendStatusRespWrapper;", "status", "", "startBroadcast", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", "liveAngle", "Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "camType", "Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "startBroadcastApp", "liveAgreement", "queryExtra", "extra", "startBroadcastGame", "startBroadcastInner", "isGame", "startGameBroadcast", "turnOffBroadcast", "Lcom/bytedance/android/openbroadcast/wrapper/model/EndLiveRespWrapper;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveRequestManager {
    private static String b;
    private static String i;
    private static String j;
    public static final LiveRequestManager a = new LiveRequestManager();
    private static String c = "";
    private static String d = "";
    private static String e = "";
    private static String f = "";
    private static String g = "";
    private static String h = "";

    private LiveRequestManager() {
    }

    private final String d() {
        if (b == null) {
            b = Build.MODEL;
        }
        return b;
    }

    public final void a(String str) {
        l.e(str, "<set-?>");
        c = str;
    }

    public final void b(String str) {
        l.e(str, "<set-?>");
        d = str;
    }

    public final void c(String str) {
        l.e(str, "<set-?>");
        e = str;
    }

    public final void a(String str, String str2, String str3, String str4, Map<String, String> map) {
        l.e(str, "appId");
        l.e(str2, "versionCode");
        l.e(str3, Api.KEY_CHANNEL);
        f = str;
        g = str2;
        h = str3;
        i = str4;
        if (map != null) {
            j = map.get("tob_broadcast_ppe_channel");
        }
    }

    public final StartLiveRespWrapper a(boolean z, Map<String, String> map, Map<String, String> map2) {
        PermissionStatus f2 = f();
        if (f2 == null) {
            return null;
        }
        if (f2.getStatusCode() != 0) {
            StartLiveRespWrapper startLiveRespWrapper = new StartLiveRespWrapper();
            startLiveRespWrapper.copyFrom(f2);
            return startLiveRespWrapper;
        }
        if (f2.getApplyStatus() == 99) {
            return b(z, map, map2);
        }
        if (f2.getApplyStatus() == 2) {
            PermissionResp e2 = e();
            if (e2 == null) {
                return null;
            }
            if (e2.getStatusCode() != 0) {
                StartLiveRespWrapper startLiveRespWrapper2 = new StartLiveRespWrapper();
                startLiveRespWrapper2.copyFrom(e2);
                return startLiveRespWrapper2;
            }
            if (e2.getStatus() == 0) {
                return b(z, map, map2);
            }
            StartLiveRespWrapper startLiveRespWrapper3 = new StartLiveRespWrapper();
            startLiveRespWrapper3.setStatusCode(-10004);
            startLiveRespWrapper3.setPrompts(e2.getDesc());
            return startLiveRespWrapper3;
        }
        StartLiveRespWrapper startLiveRespWrapper4 = new StartLiveRespWrapper();
        int applyStatus = f2.getApplyStatus();
        boolean z2 = true;
        startLiveRespWrapper4.setStatusCode(applyStatus != 1 ? applyStatus != 3 ? -10000 : -10003 : -10001);
        String desc = f2.getDesc();
        String str = desc;
        if (str != null && str.length() != 0) {
            z2 = false;
        }
        if (z2) {
            desc = "暂无开播权限，可前往抖音尝试申请";
        }
        startLiveRespWrapper4.setPrompts(desc);
        return startLiveRespWrapper4;
    }

    private final StartLiveRespWrapper b(boolean z, Map<String, String> map, Map<String, String> map2) {
        return a(true, null, null, z, map, map2);
    }

    public final StartLiveRespWrapper a(LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper) {
        return a(liveAngleWrapper, camTypeWrapper, false, (Map<String, String>) null, (Map<String, String>) null);
    }

    public final StartLiveRespWrapper a(LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, boolean z, Map<String, String> map, Map<String, String> map2) {
        return a(false, liveAngleWrapper, camTypeWrapper, z, map, map2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x013b, code lost:
    
        if ((r2 == null || r2.length() == 0) != false) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper a(boolean r16, com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper r17, com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper r18, boolean r19, java.util.Map<java.lang.String, java.lang.String> r20, java.util.Map<java.lang.String, java.lang.String> r21) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.openbroadcast.broadcast.LiveRequestManager.a(boolean, com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper, com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper, boolean, java.util.Map, java.util.Map):com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper");
    }

    public static /* synthetic */ EndLiveRespWrapper a(LiveRequestManager liveRequestManager, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return liveRequestManager.a(str, z);
    }

    public final EndLiveRespWrapper a(String str, boolean z) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        EventReport.a.a(str, z);
        HashMap hashMap = new HashMap();
        hashMap.put("open_room_id", str);
        String a2 = a(true, "https://webcast-open.douyin.com/webcast/openapi/lightweight_room/close/", (Map<String, String>) hashMap);
        String str3 = a2;
        if (str3 == null || str3.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2);
            EndLiveRespWrapper endLiveRespWrapper = new EndLiveRespWrapper();
            endLiveRespWrapper.setStatusCode(jSONObject.optInt("status_code"));
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                endLiveRespWrapper.setPrompts(optJSONObject.optString("prompts"));
            }
            return endLiveRespWrapper;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final RoomStatusRespWrapper d(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("scene", "lightweight_room_finish");
        hashMap.put("open_room_id", str);
        String a2 = a(true, "https://webcast-open.douyin.com/webcast/openapi/room/info_by_scene/", (Map<String, String>) hashMap);
        String str3 = a2;
        if (str3 == null || str3.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2);
            RoomStatusRespWrapper roomStatusRespWrapper = new RoomStatusRespWrapper();
            roomStatusRespWrapper.setStatusCode(jSONObject.optInt("status_code"));
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                roomStatusRespWrapper.setPrompts(optJSONObject.optString("prompts"));
                roomStatusRespWrapper.setRoomStatus(optJSONObject.optInt("status"));
            }
            return roomStatusRespWrapper;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final ResumeLiveRespWrapper a() {
        String a2 = a(false, "https://webcast-open.douyin.com/webcast/openapi/room/continue/", (Map<String, String>) null);
        String str = a2;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2);
            ResumeLiveRespWrapper resumeLiveRespWrapper = new ResumeLiveRespWrapper();
            resumeLiveRespWrapper.setStatusCode(jSONObject.optInt("status_code"));
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                resumeLiveRespWrapper.setRoomId(optJSONObject.optLong("id"));
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("stream_url");
                if (optJSONObject2 != null) {
                    resumeLiveRespWrapper.setPushUrl(optJSONObject2.optString("rtmp_push_url"));
                }
            }
            return resumeLiveRespWrapper;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final CreateInfoResp b() {
        String a2 = a(false, "https://webcast-open.douyin.com/webcast/openapi/room/create_info/", (Map<String, String>) null);
        String str = a2;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2);
            CreateInfoResp createInfoResp = new CreateInfoResp();
            createInfoResp.setStatusCode(jSONObject.optInt("status_code"));
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                createInfoResp.setCoverAuditStatus(optJSONObject.optLong("cover_audit_status", 2L));
                createInfoResp.setTitle(optJSONObject.optString(AppConstants.BUNDLE_TITLE));
                createInfoResp.setBlockStatus(optJSONObject.optLong("block_status"));
                createInfoResp.setBannerSettings(optJSONObject.optJSONObject("banner_settings"));
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(LynxVideoManagerLite.COVER);
                if (optJSONObject2 != null) {
                    JSONArray optJSONArray = optJSONObject2.optJSONArray("url_list");
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        createInfoResp.setCover(optJSONArray.optString(0));
                    }
                    createInfoResp.setCoverUri(optJSONObject2.optString(AppConstants.BUNDLE_URI));
                }
            }
            return createInfoResp;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final AccountInfoRespWrapper c() {
        JSONArray optJSONArray;
        JSONArray optJSONArray2;
        JSONArray optJSONArray3;
        String a2 = a(false, "https://webcast-open.douyin.com/webcast/openapi/user/me/", (Map<String, String>) null);
        String str = a2;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2);
            AccountInfoRespWrapper accountInfoRespWrapper = new AccountInfoRespWrapper();
            accountInfoRespWrapper.setStatusCode(jSONObject.optInt("status_code"));
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                accountInfoRespWrapper.setPrompts(optJSONObject.optString("prompts"));
                accountInfoRespWrapper.setNickName(optJSONObject.optString("nickname"));
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("avatar_thumb");
                if (optJSONObject2 != null && (optJSONArray3 = optJSONObject2.optJSONArray("url_list")) != null && optJSONArray3.length() > 0) {
                    accountInfoRespWrapper.setAvatarThumb(optJSONArray3.get(0).toString());
                }
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("avatar_medium");
                if (optJSONObject3 != null && (optJSONArray2 = optJSONObject3.optJSONArray("url_list")) != null && optJSONArray2.length() > 0) {
                    accountInfoRespWrapper.setAvatarMedium(optJSONArray2.get(0).toString());
                }
                JSONObject optJSONObject4 = optJSONObject.optJSONObject("avatar_large");
                if (optJSONObject4 != null && (optJSONArray = optJSONObject4.optJSONArray("url_list")) != null && optJSONArray.length() > 0) {
                    accountInfoRespWrapper.setAvatarLarge(optJSONArray.get(0).toString());
                }
            }
            return accountInfoRespWrapper;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final PermissionResp e() {
        HashMap hashMap = new HashMap();
        hashMap.put("permission_name", "screen_live");
        boolean z = true;
        String a2 = a(true, "https://webcast-open.douyin.com/webcast/openapi/lightweight_anchor/permission/apply/", (Map<String, String>) hashMap);
        String str = a2;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2);
            PermissionResp permissionResp = new PermissionResp();
            permissionResp.setStatusCode(jSONObject.optInt("status_code"));
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                permissionResp.setPrompts(optJSONObject.optString("prompts"));
                permissionResp.setDesc(optJSONObject.optString("desc"));
                permissionResp.setStatus(optJSONObject.optInt("status"));
            }
            return permissionResp;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final PermissionStatus f() {
        HashMap hashMap = new HashMap();
        hashMap.put("permission_name", "screen_live");
        boolean z = true;
        String a2 = a(true, "https://webcast-open.douyin.com/webcast/openapi/lightweight_anchor/permission/status/", (Map<String, String>) hashMap);
        String str = a2;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2);
            PermissionStatus permissionStatus = new PermissionStatus();
            permissionStatus.setStatusCode(jSONObject.optInt("status_code"));
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                permissionStatus.setPrompts(optJSONObject.optString("prompts"));
                permissionStatus.setDesc(optJSONObject.optString("desc"));
                permissionStatus.setApplyStatus(optJSONObject.optInt("apply_status"));
            }
            return permissionStatus;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final SendStatusRespWrapper a(String str, int i2) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("open_room_id", str);
        hashMap.put("status", String.valueOf(i2));
        String a2 = a(true, "https://webcast-open.douyin.com/webcast/openapi/lightweight_room/ping/anchor/", (Map<String, String>) hashMap);
        String str3 = a2;
        if (str3 == null || str3.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2);
            SendStatusRespWrapper sendStatusRespWrapper = new SendStatusRespWrapper();
            sendStatusRespWrapper.setStatusCode(jSONObject.optInt("status_code"));
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                sendStatusRespWrapper.setPrompts(optJSONObject.optString("prompts"));
            }
            return sendStatusRespWrapper;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final String a(boolean z, String str, Map<String, String> map) {
        c a2 = b.a.a();
        if (a2 == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status_code", 4019002);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("prompts", "未授权");
            ab abVar = ab.a;
            jSONObject.put("data", jSONObject2);
            return jSONObject.toString();
        }
        Map<String, String> a3 = new HeaderParams.a().a("Bearer " + a2.a()).c(d).b(a2.b()).g().a();
        String str2 = j;
        if (!(str2 == null || str2.length() == 0)) {
            a3.put("x-tt-env", j);
            a3.put("x-use-ppe", "1");
        }
        if (map == null) {
            map = new HashMap();
        }
        map.put("webcast_app_id", e);
        map.put(Api.KEY_VERSION_CODE, g);
        map.put("webcast_sdk_version", "31002");
        map.put("bd_did", AppLog.getDid());
        map.put(Api.KEY_DEVICE_ID, AppLog.getDid());
        map.put(Api.KEY_AID, f);
        map.put("iid", i);
        map.put("device_type", d());
        map.put("device_platform", "android");
        map.put(Api.KEY_CHANNEL, h);
        StringBuilder sb = new StringBuilder(str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append("&");
            sb.append(key);
            sb.append("=");
            sb.append(URLEncoder.encode(value, "utf-8"));
        }
        sb.setCharAt(str.length(), '?');
        EventReport eventReport = EventReport.a;
        String str3 = f;
        String did = AppLog.getDid();
        l.c(did, "getDid()");
        String str4 = e;
        String d2 = d();
        l.a(d2);
        eventReport.a(str3, did, str4, d2);
        return NetApi.request(z, sb.toString(), a3, map);
    }
}
