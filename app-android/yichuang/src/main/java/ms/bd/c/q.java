package ms.bd.c;

import android.content.Context;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class q extends p {
    private SDKMonitor a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements SDKMonitor.IGetExtendParams {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ String b;

        a(q qVar, JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = str;
        }

        public Map<String, String> getCommonParams() {
            HashMap hashMap = new HashMap();
            try {
                hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "b62e69", new byte[]{124, 34, 68, 3, 26, 43, 96}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(this.a.getBoolean((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "8bcd8f", new byte[]{38, 118, 21, 2, 20, 116, 58}), String.class, "com.byted.broadcast.lite")) ? l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1a3093", new byte[]{113}) : l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "99dd07", new byte[]{120}), String.class, "com.byted.broadcast.lite"));
            } catch (JSONException unused) {
            }
            hashMap.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f28c60", new byte[]{Byte.MAX_VALUE, 63, 88, 3, 54, 38, 108, 23}), String.class, "com.byted.broadcast.lite"), this.b);
            return hashMap;
        }

        public String getSessionId() {
            return null;
        }
    }

    @Override // ms.bd.c.p
    public void a(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        SDKMonitor sDKMonitor = this.a;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorSLA(j, j2, str, (String) null, str3, i, (JSONObject) null);
    }

    @Override // ms.bd.c.p
    public void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (this.a == null) {
            return;
        }
        if (jSONObject.length() > 0 || jSONObject2.length() > 0) {
            this.a.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    @Override // ms.bd.c.p
    public boolean a(String str) {
        JSONObject jSONObject;
        String str2;
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        String str4 = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return false;
        }
        try {
            str3 = jSONObject.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d4a0d7", new byte[]{102, 50, 25, 123, 90, 41, 99}), String.class, "com.byted.broadcast.lite"));
            try {
                str4 = jSONObject.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "409f69", new byte[]{45, 61, 89, 6, 54, 47, 62, 21}), String.class, "com.byted.broadcast.lite"));
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                JSONArray jSONArray = jSONObject.getJSONArray((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "708cd7", new byte[]{37, 61, 69, 17, 82, 39, 1, 35, 69, 32}), String.class, "com.byted.broadcast.lite"));
                JSONArray jSONArray2 = jSONObject.getJSONArray((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "854cee", new byte[]{59, 50, 87, 24, 72, 102, 14, 38, 73, 32}), String.class, "com.byted.broadcast.lite"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    arrayList2.add(jSONArray2.getString(i2));
                }
            } catch (JSONException unused2) {
                str2 = str4;
                str4 = str3;
                str3 = str4;
                str4 = str2;
                jSONObject.remove((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "19a1c0", new byte[]{35, 52, 28, 67, 85, 32, 7, 42, 28, 114}), String.class, "com.byted.broadcast.lite"));
                jSONObject.remove((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "02fdda", new byte[]{51, 53, 5, 31, 73, 98, 6, 33, 27, 39}), String.class, "com.byted.broadcast.lite"));
                SDKMonitorUtils.initMonitor(context, str3, jSONObject, new a(this, jSONObject, str4));
                this.a = SDKMonitorUtils.getInstance(str3);
                return true;
            }
        } catch (JSONException unused3) {
            str2 = null;
        }
        if (arrayList.size() <= 0 || arrayList2.size() <= 0) {
            return false;
        }
        SDKMonitorUtils.setConfigUrl(str3, arrayList);
        SDKMonitorUtils.setDefaultReportUrl(str3, arrayList2);
        jSONObject.remove((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "19a1c0", new byte[]{35, 52, 28, 67, 85, 32, 7, 42, 28, 114}), String.class, "com.byted.broadcast.lite"));
        jSONObject.remove((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "02fdda", new byte[]{51, 53, 5, 31, 73, 98, 6, 33, 27, 39}), String.class, "com.byted.broadcast.lite"));
        SDKMonitorUtils.initMonitor(context, str3, jSONObject, new a(this, jSONObject, str4));
        this.a = SDKMonitorUtils.getInstance(str3);
        return true;
    }

    @Override // ms.bd.c.p
    public void b(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        SDKMonitor sDKMonitor = this.a;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorApiError(j, j2, str, (String) null, str3, i, (JSONObject) null);
    }
}
