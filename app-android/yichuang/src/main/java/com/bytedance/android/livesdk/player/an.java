package com.bytedance.android.livesdk.player;

import com.bytedance.android.live.player.utils.PlayerRequestHelper;
import com.bytedance.android.livesdkapi.model.PlayerNameValuePair;
import com.bytedance.android.livesdkapi.roomplayer.PlayerHttpResponse;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.videoarch.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTLivePlayerNetworkClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class an implements com.ss.videoarch.a.d {
    public d.a b(String str, String str2) {
        return null;
    }

    public d.a a(String str, String str2) {
        String str3;
        String str4;
        HashMap hashMap = new HashMap();
        hashMap.put("host", str2);
        String str5 = null;
        String str6 = null;
        JSONObject jSONObject = null;
        try {
            try {
                PlayerHttpResponse playerHttpResponse = (PlayerHttpResponse) ZeusTransformUtils.preCheckCast(PlayerRequestHelper.get(str, hashMap).execute(), PlayerHttpResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (playerHttpResponse == null || playerHttpResponse.getBody() == null) {
                    str4 = null;
                } else {
                    str4 = new String(playerHttpResponse.getBody());
                    try {
                        str6 = a(playerHttpResponse.getHeaders());
                        jSONObject = new JSONObject(str4);
                    } catch (JSONException e) {
                        e = e;
                        str3 = str6;
                        str5 = str4;
                        return d.a.a().a(str5).b(str3).a(e).a();
                    }
                }
                return d.a.a().a(jSONObject).a(str4).a();
            } catch (JSONException e2) {
                e = e2;
                str3 = null;
            }
        } catch (IOException e3) {
            return d.a.a().a(e3).a();
        } catch (Exception e4) {
            return d.a.a().a(e4).a();
        }
    }

    private String a(List<PlayerNameValuePair> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            PlayerNameValuePair playerNameValuePair = (PlayerNameValuePair) ZeusTransformUtils.preCheckCast(it.next(), PlayerNameValuePair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            sb.append(playerNameValuePair.getName());
            sb.append(": ");
            sb.append(playerNameValuePair.getValue());
            sb.append("\n");
        }
        return sb.toString();
    }
}
