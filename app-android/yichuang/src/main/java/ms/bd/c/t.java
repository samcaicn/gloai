package ms.bd.c;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.IMetricsCollect;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class t extends r {
    private int a(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
        HttpRequestInfo httpRequestInfo;
        Call call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, "com.byted.broadcast.lite");
        if (call2 == null || ssResponse == null || !ZeusTransformUtils.instanceOf(call2, IMetricsCollect.class)) {
            return -1;
        }
        ((IMetricsCollect) ZeusTransformUtils.preCheckCast(call2, IMetricsCollect.class, "com.byted.broadcast.lite")).doCollect();
        Response raw = ssResponse.raw();
        if (raw == null) {
            return -1;
        }
        Object extraInfo = raw.getExtraInfo();
        if (!ZeusTransformUtils.instanceOf(extraInfo, HttpRequestInfo.class) || (httpRequestInfo = (HttpRequestInfo) ZeusTransformUtils.preCheckCast(extraInfo, HttpRequestInfo.class, "com.byted.broadcast.lite")) == null) {
            return -1;
        }
        return a(httpRequestInfo.requestLog);
    }

    private int a(String str) {
        if (str == null) {
            return -1;
        }
        if ("" != str) {
            try {
            } catch (Throwable unused) {
                return -1;
            }
        }
        return new JSONObject(str).getJSONObject((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "cb412f", new byte[]{96, 101, 84, 85, 2, Byte.MAX_VALUE, 115, 70}), String.class, "com.byted.broadcast.lite")).getInt((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "94b649", new byte[]{43, 57, 21, 71}), String.class, "com.byted.broadcast.lite"));
    }

    private String a(List<Header> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null && list2.size() > 0) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                if (header != null && ((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "c8c609", new byte[]{106, 119, 4, 86, 66, 34, 111, 30, 59, 98}), String.class, "com.byted.broadcast.lite")).equalsIgnoreCase(header.getName())) {
                    return header.getValue();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x051a A[Catch: all -> 0x0558, TryCatch #4 {all -> 0x0558, blocks: (B:69:0x0455, B:72:0x0460, B:75:0x046b, B:78:0x0476, B:81:0x0481, B:84:0x048c, B:87:0x0497, B:90:0x04a2, B:93:0x04ad, B:95:0x04b5, B:100:0x04d3, B:102:0x04e3, B:104:0x051a, B:105:0x0524), top: B:68:0x0455 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x052b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04b5 A[Catch: all -> 0x0558, TryCatch #4 {all -> 0x0558, blocks: (B:69:0x0455, B:72:0x0460, B:75:0x046b, B:78:0x0476, B:81:0x0481, B:84:0x048c, B:87:0x0497, B:90:0x04a2, B:93:0x04ad, B:95:0x04b5, B:100:0x04d3, B:102:0x04e3, B:104:0x051a, B:105:0x0524), top: B:68:0x0455 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object[] a(java.lang.String r41, byte[] r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, boolean r46) {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.t.a(java.lang.String, byte[], java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.Object[]");
    }

    private int b(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
        Call call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, "com.byted.broadcast.lite");
        if (call2 == null || ssResponse == null) {
            return 80004;
        }
        if (!ZeusTransformUtils.instanceOf(call2, IMetricsCollect.class)) {
            return 80005;
        }
        ((IMetricsCollect) ZeusTransformUtils.preCheckCast(call2, IMetricsCollect.class, "com.byted.broadcast.lite")).doCollect();
        Response raw = ssResponse.raw();
        if (raw == null) {
            return 80006;
        }
        Object extraInfo = raw.getExtraInfo();
        if (!ZeusTransformUtils.instanceOf(extraInfo, HttpRequestInfo.class)) {
            return 80007;
        }
        HttpRequestInfo httpRequestInfo = (HttpRequestInfo) ZeusTransformUtils.preCheckCast(extraInfo, HttpRequestInfo.class, "com.byted.broadcast.lite");
        if (httpRequestInfo != null) {
            return b(httpRequestInfo.requestLog);
        }
        return 80008;
    }

    private int b(String str) {
        if (str == null || "" == str) {
            return 80000;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "3498f2", new byte[]{32, 55, 89, 73}), String.class, "com.byted.broadcast.lite"));
            if (jSONObject == null) {
                return 80001;
            }
            String string = jSONObject.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "a2198f", new byte[]{99, 36, 67, 89, 18, 98}), String.class, "com.byted.broadcast.lite"));
            if (string == null || ((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d4dabd", new byte[]{70, 3, 52, 54, 120, 64, 84}), String.class, "com.byted.broadcast.lite")) == string) {
                return 80002;
            }
            return jSONObject.getInt((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "9e894b", new byte[]{38, 98, 95, 114, 14, 103, 40, 75, 123}), String.class, "com.byted.broadcast.lite"));
        } catch (Throwable unused) {
            return 80003;
        }
    }

    @Override // ms.bd.c.r
    public Object[] a(String str, String str2, String str3) {
        return a(str, null, str2, str3, null, false);
    }

    @Override // ms.bd.c.r
    public Object[] a(String str, byte[] bArr, String str2, String str3) {
        return a(str, bArr, str2, str3, null, true);
    }

    @Override // ms.bd.c.r
    public Object[] b(String str, String str2, String str3) {
        return a(str, null, null, str3, str2, false);
    }
}
