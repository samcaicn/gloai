package com.bytedance.android.livesdk.log;

import android.text.TextUtils;
import com.bytedance.android.live.core.feed.a;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.commerce.param.ILivePromotionActionListener;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: LivePromotionActionLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i implements ILivePromotionActionListener {
    private boolean a;
    private boolean b;
    private Map<String, String> c;
    private Map<String, String> d;
    private Long e;

    public i(boolean z, boolean z2, Map<String, String> map, Map<String, String> map2, Long l) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = z;
        this.b = z2;
        this.c = map3;
        this.d = map4;
        this.e = l;
    }

    @Override // com.bytedance.android.livesdkapi.commerce.param.ILivePromotionActionListener
    public void onClickPromotion(String str, String str2, String str3, JSONObject jSONObject) {
        if (this.b && a.d().a(this.e) && (TextUtils.equals("slidecart_click", str2) || TextUtils.equals("click_product", str2))) {
            ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).logEvent(true, "draw_ad", "click", a(str3, jSONObject, this.d).b());
        }
        if (TextUtils.equals("slidecart_show", str2)) {
            if (this.b) {
                ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).logEvent(true, str, str2, a(str3, jSONObject, this.d).b());
            }
        } else {
            if (this.a) {
                ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).logEvent(true, str, str2, a(str3, jSONObject, this.c).b());
            }
            if (this.b) {
                ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).logEvent(true, str, str2, a(str3, jSONObject, this.d).b());
            }
        }
    }

    private l.a a(String str, JSONObject jSONObject, Map<String, String> map) {
        l.a a = l.a.a().a(jSONObject).a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (!TextUtils.isEmpty(str)) {
            a.a("refer", str);
        }
        return a;
    }
}
