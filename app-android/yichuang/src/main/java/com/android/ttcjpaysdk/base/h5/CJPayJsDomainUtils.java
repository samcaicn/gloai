package com.android.ttcjpaysdk.base.h5;

import android.net.Uri;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayJsDomainUtils {
    public static boolean isWhiteUrl(String str) {
        Uri parse;
        if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null) {
            String host = parse.getHost();
            String scheme = parse.getScheme();
            if (("http".equals(scheme) || "https".equals(scheme)) && host != null && getH5WhiteListDomain() != null) {
                Iterator<String> it = getH5WhiteListDomain().iterator();
                while (it.hasNext()) {
                    if (host.endsWith((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static List<String> getH5WhiteListDomain() {
        String settingsInfo = CJPaySettingsManager.getInstance().getSettingsInfo("cjpay_sec_domain");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(CJPayJsBridgeWebView.TT_CJ_PAY_JS_BRIDGE_ONLINE_COOKIE_DOMAIN);
        arrayList2.add(".ulpay.com");
        arrayList2.add(".fangxinjiefxj.com");
        arrayList2.add(".baohuaxia.com");
        arrayList2.add(".bytedance.net");
        arrayList2.add(".byted.org");
        arrayList2.add(".toutiao.com");
        arrayList2.add(".bytednsdoc.com");
        if (CJPayParamsUtils.isNeedReplaceIntegratedHostDomain()) {
            try {
                arrayList2.add(Uri.parse(CJPayHostInfo.integratedHostDomain).getHost());
            } catch (Exception unused) {
            }
        }
        if (!TextUtils.isEmpty(settingsInfo)) {
            try {
                JSONArray jSONArray = new JSONArray(settingsInfo);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                arrayList.addAll(arrayList2);
                return arrayList;
            } catch (Exception unused2) {
            }
        }
        return arrayList2;
    }
}
