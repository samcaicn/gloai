package com.bytedance.falconx;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.utils.MimeUtils;
import com.bytedance.falconx.utils.WebResourceUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BaseRequestIntercept implements IRequestIntercept {
    private static final String TAG = "BaseRequestIntercept";

    public String getEncode() {
        return "";
    }

    public abstract InputStream getLocalInputStream(String str);

    public abstract List<String> getRegex();

    @Override // com.bytedance.falconx.IRequestIntercept
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getResponse(str);
    }

    private WebResourceResponse getResponse(String str) {
        WebResourceResponse response = matchUrl(str) ? WebResourceUtils.getResponse(MimeUtils.getMimeType(str), getEncode(), getLocalInputStream(str)) : null;
        Log.e(TAG, "getResponse response = " + response);
        return response;
    }

    public boolean matchUrl(String str) {
        List<String> regex = getRegex();
        if (regex == null || regex.isEmpty()) {
            return false;
        }
        Iterator<String> it = regex.iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Log.e(TAG, "regexStr = " + str2);
            if (!TextUtils.isEmpty(str2)) {
                return Pattern.compile(str2).matcher(str).find();
            }
        }
        return false;
    }
}
