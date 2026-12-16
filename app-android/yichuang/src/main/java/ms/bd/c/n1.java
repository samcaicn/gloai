package ms.bd.c;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import ms.bd.c.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class n1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        List list;
        Method declaredMethod;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        JSONArray jSONArray = new JSONArray();
        AccessibilityManager accessibilityManager = (AccessibilityManager) ZeusTransformUtils.preCheckCast(context.getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "fa81da", new byte[]{118, 96, 72, 64, 72, 101, 108, 66, 96, 109, 126, 119, 82}), String.class, "com.byted.broadcast.lite")), AccessibilityManager.class, "com.byted.broadcast.lite");
        if (accessibilityManager != null) {
            try {
                declaredMethod = accessibilityManager.getClass().getDeclaredMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "cb7dbf", new byte[]{117, 101, 80, 57, 83, 98, 116, 66, 106, 56, 119, 100, 101, 19, 94, 116, 115, 80, 111, 54, 123, 108, 77, 4, 68, 66, 101, 81, 112, 61, 113, 101, 104, 25, 78, 101}), String.class, "com.byted.broadcast.lite"), new Class[0]);
            } catch (Throwable unused) {
            }
            if (declaredMethod != null) {
                list = (List) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(accessibilityManager, new Object[0]), List.class, "com.byted.broadcast.lite");
                if (list != null || list.size() == 0) {
                    return jSONArray.toString();
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AccessibilityServiceInfo accessibilityServiceInfo = (AccessibilityServiceInfo) ZeusTransformUtils.preCheckCast(it.next(), AccessibilityServiceInfo.class, "com.byted.broadcast.lite");
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5d158b", new byte[]{33, 112}), String.class, "com.byted.broadcast.lite"), accessibilityServiceInfo.eventTypes);
                        jSONObject.put((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f19092", new byte[]{126, 55}), String.class, "com.byted.broadcast.lite"), accessibilityServiceInfo.getId());
                        jSONArray.put(jSONObject);
                    } catch (Throwable unused2) {
                    }
                }
            }
            list = null;
            if (list != null) {
            }
            return jSONArray.toString();
        }
        return jSONArray.toString();
    }
}
