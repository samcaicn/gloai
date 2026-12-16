package com.bytedance.ies.web.a;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: IESJsBridge.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements e {
    private WebView d;
    private String e;
    private List<String> f;
    private List<String> g;
    private List<String> h;
    private f j;
    private boolean k;
    private String a = "_fetchQueue";
    private String b = "_handleMessageFromToutiao";
    private String c = "javascript:ToutiaoJSBridge";
    private Map<String, d> i = new HashMap();
    private Handler l = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.ies.web.a.a.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (ZeusTransformUtils.instanceOf(message.obj, h.class)) {
                a.this.a((h) ZeusTransformUtils.preCheckCast(message.obj, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    };

    private a(WebView webView) {
        this.d = webView;
        if (webView != null) {
            g();
        }
    }

    public static a a(WebView webView) {
        return new a(webView);
    }

    public a a(List<String> list) {
        this.f = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public a b(List<String> list) {
        this.g = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public a a(String str) {
        this.e = str;
        return this;
    }

    public a a(WebViewClient webViewClient) {
        if (this.d == null) {
            return this;
        }
        if (ZeusTransformUtils.instanceOf(webViewClient, c.class)) {
            ((c) ZeusTransformUtils.preCheckCast(webViewClient, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this);
        }
        this.d.setWebViewClient(webViewClient);
        return this;
    }

    public a a(WebChromeClient webChromeClient) {
        WebView webView = this.d;
        if (webView != null) {
            webView.setWebChromeClient(webChromeClient);
        }
        return this;
    }

    public a a() {
        this.k = true;
        return this;
    }

    public a a(String str, d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(str) && dVar2 != null) {
            this.i.put(str, dVar2);
        }
        return this;
    }

    public WebView b() {
        return this.d;
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.e)) {
            return false;
        }
        return this.e.equals(Uri.parse(str).getScheme().toLowerCase()) && c(str);
    }

    public boolean c(String str) {
        int length;
        int indexOf;
        if (str == null || !str.startsWith(this.e)) {
            return false;
        }
        String str2 = this.e + "://dispatch_message/";
        String str3 = this.e + "://private/setresult/";
        if (str.equals(str2)) {
            WebView b = b();
            if (b != null) {
                if (Build.VERSION.SDK_INT >= 19) {
                    b.evaluateJavascript(c() + "." + e() + "()", new ValueCallback<String>() { // from class: com.bytedance.ies.web.a.a.2
                        @Override // android.webkit.ValueCallback
                        public /* synthetic */ void onReceiveValue(String str4) {
                            a((String) ZeusTransformUtils.preCheckCast(str4, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }

                        public void a(String str4) {
                            a.this.g(str4);
                        }
                    });
                } else {
                    i.a(b, c() + "." + e() + "()");
                }
            }
            return true;
        }
        if (str.startsWith(str3)) {
            if (Build.VERSION.SDK_INT < 19 && (indexOf = str.indexOf(38, (length = str3.length()))) > 0) {
                String substring = str.substring(length, indexOf);
                String substring2 = str.substring(indexOf + 1);
                if (substring.equals("SCENE_FETCHQUEUE") && substring2.length() > 0) {
                    f(substring2);
                }
            }
            return true;
        }
        return false;
    }

    public void a(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            a(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public void a(String str, String str2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str2);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            a(jSONObject2, str);
        } catch (Exception unused) {
        }
    }

    private void g() {
        if (ZeusTransformUtils.instanceOf(this.d, b.class) && !((b) ZeusTransformUtils.preCheckCast(this.d, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()) {
            this.d.setWebChromeClient(new WebChromeClient());
        }
        try {
            this.d.getSettings().setJavaScriptEnabled(true);
        } catch (Exception unused) {
            Log.e("SSWebSettings", "setJavaScriptEnabled failed");
        }
    }

    private void f(String str) {
        try {
            h(new String(Base64.decode(str, 2)));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str) {
        try {
            h(new JSONObject("{a=" + str + "}").optString("a", ""));
        } catch (JSONException unused) {
        }
    }

    private void h(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                h hVar = new h();
                hVar.a = jSONObject.getString("__msg_type");
                hVar.b = jSONObject.optString("__callback_id", null);
                hVar.c = jSONObject.optString("func");
                hVar.d = jSONObject.optJSONObject(Api.COL_PARAM);
                hVar.e = jSONObject.optInt("JSSDK");
                hVar.f = jSONObject.optString("namespace");
                hVar.g = jSONObject.optString("__iframe_url");
                if (!TextUtils.isEmpty(hVar.a) && !TextUtils.isEmpty(hVar.c)) {
                    Log.d("JsBridge", "parseMsQueue:" + Thread.currentThread());
                    f fVar = this.j;
                    if (fVar != null && fVar.a(hVar)) {
                        JSONObject jSONObject2 = new JSONObject();
                        WebView b = b();
                        this.j.a(hVar, jSONObject2, b != null ? b.getUrl() : null, this);
                        return;
                    } else {
                        Message obtain = Message.obtain();
                        obtain.obj = hVar;
                        this.l.sendMessage(obtain);
                    }
                }
            }
        } catch (Exception e) {
            Log.e("JsBridge", "e =" + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(h hVar) {
        Map<String, d> map;
        WebView b = b();
        if (b == null || hVar == null || !TextUtils.equals("call", hVar.a) || (map = this.i) == null || map.isEmpty()) {
            return;
        }
        if (!a(hVar, b.getUrl())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", -1);
                if (!TextUtils.isEmpty(hVar.g)) {
                    a(hVar.g, hVar.b, jSONObject);
                } else {
                    a(hVar.b, jSONObject);
                }
                return;
            } catch (JSONException e) {
                e.printStackTrace();
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.i.get(hVar.c), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (dVar != null) {
                dVar.call(hVar, jSONObject2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (hVar.i) {
            if (!TextUtils.isEmpty(hVar.g)) {
                a(hVar.g, hVar.b, jSONObject2);
            } else {
                a(hVar.b, jSONObject2);
            }
        }
    }

    public boolean a(h hVar, String str) {
        return this.k || d(str) || i(hVar.c) || j(hVar.c);
    }

    private boolean i(String str) {
        List<String> list = this.g;
        return list != null && list.contains(str);
    }

    private boolean j(String str) {
        List<String> list = this.h;
        return list != null && list.contains(str);
    }

    private void a(JSONObject jSONObject) {
        WebView b;
        if (jSONObject == null || (b = b()) == null) {
            return;
        }
        i.a(b, c() + "." + d() + "(" + jSONObject.toString() + ")");
    }

    public void a(JSONObject jSONObject, String str) {
        WebView b;
        if (jSONObject == null || (b = b()) == null) {
            return;
        }
        i.a(b, String.format("javascript:(function(){   const iframe = document.querySelector('iframe[src=\"%s\"');   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, '%s');   }})()", str, jSONObject.toString(), str));
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.a;
    }

    public boolean d(String str) {
        List<String> list;
        if (!e(str)) {
            return false;
        }
        try {
            String a = j.a(str);
            if (a != null && (list = this.f) != null && !list.isEmpty()) {
                for (int i = 0; i < this.f.size(); i++) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(this.f.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (a.equals(str2)) {
                        return true;
                    }
                    if (a.endsWith('.' + str2)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith(com.bytedance.geckox.net.Api.SCHEMA_HTTPS);
    }

    public void f() {
        this.d = null;
        Handler handler = this.l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.j = null;
        this.i = null;
    }
}
