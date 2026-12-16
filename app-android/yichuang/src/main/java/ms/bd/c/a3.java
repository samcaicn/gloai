package ms.bd.c;

import com.bytedance.retrofit2.Utils;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.ab;
import f.q;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a3 {
    static {
    }

    public static Request a(Request request, Map<String, String> map) {
        ab a;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        try {
            if (map2.size() > 0 && ((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "07bd68", new byte[]{49, 58, 2, 4}), String.class, "com.byted.broadcast.lite")).equalsIgnoreCase(request.getMethod())) {
                ab a2 = request.getRequestBody() == null ? a(request) : request.getRequestBody();
                String b = a2.contentType().b();
                long length = request.getBody().length();
                if (b.contains((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "12f2a4", new byte[]{42, 35, 26, 72}), String.class, "com.byted.broadcast.lite"))) {
                    try {
                        JSONObject jSONObject = new JSONObject(a(a2));
                        Iterator it = map2.keySet().iterator();
                        while (it.hasNext()) {
                            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                            jSONObject.put(str, (String) ZeusTransformUtils.preCheckCast(map2.get(str), String.class, "com.byted.broadcast.lite"));
                        }
                        a = ab.create(a2.contentType(), jSONObject.toString());
                    } catch (Exception unused) {
                    }
                } else if (b.contains((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "125e4c", new byte[]{38, 63, 84, 28, 70, 97, 32, 31, 97, 59, 35, 63, 66, 20, 15}), String.class, "com.byted.broadcast.lite"))) {
                    a = a(a2, (Map<String, String>) map2);
                } else {
                    a2 = null;
                    if (a2 != null && a2.contentLength() >= length) {
                        return request.newBuilder().post(Utils.convert(a2)).build();
                    }
                }
                a2 = a;
                if (a2 != null) {
                    return request.newBuilder().post(Utils.convert(a2)).build();
                }
            }
        } catch (Exception unused2) {
        }
        return request;
    }

    private static ab a(Request request) {
        TypedOutput body = request.getBody();
        if (body != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                body.writeTo(byteArrayOutputStream);
                return ab.create(f.v.a(body.mimeType()), new String(byteArrayOutputStream.toByteArray(), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "66e508", new byte[]{18, 0, 48, 12, 87}), String.class, "com.byted.broadcast.lite")));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static ab a(ab abVar, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        try {
            String a = a(abVar);
            Iterator it = map2.keySet().iterator();
            q.a aVar = new q.a();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                aVar.a(str, ((String) ZeusTransformUtils.preCheckCast(map2.get(str), String.class, "com.byted.broadcast.lite")).replaceAll((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "79d2ab", new byte[]{125}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "ebce30", new byte[]{49, 51, 50}), String.class, "com.byted.broadcast.lite")));
            }
            f.q a2 = aVar.a();
            StringBuilder sb = new StringBuilder(a);
            if (a.length() > 0) {
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5832eb", new byte[]{98}), String.class, "com.byted.broadcast.lite"));
            }
            sb.append(a(a2));
            return ab.create(abVar.contentType(), sb.toString());
        } catch (Exception unused) {
            return abVar;
        }
    }

    public static String a(ab abVar) {
        try {
            g.c cVar = new g.c();
            if (abVar != null) {
                abVar.writeTo(cVar);
                return cVar.s();
            }
        } catch (Exception unused) {
        }
        return "";
    }
}
