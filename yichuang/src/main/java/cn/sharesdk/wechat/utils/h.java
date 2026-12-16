package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.network.SSDKNetworkHelper;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.tools.network.KVPair;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: WXAuthHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h {
    private String a;
    private String b;

    /* renamed from: c, reason: collision with root package name */
    private SSDKNetworkHelper f178c = SSDKNetworkHelper.getInstance();

    /* renamed from: d, reason: collision with root package name */
    private Platform f179d;

    /* renamed from: e, reason: collision with root package name */
    private int f180e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f181f;

    public h(Platform platform, int i) {
        this.f179d = platform;
        this.f180e = i;
    }

    public void a(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public void a(boolean z) {
        this.f181f = z;
    }

    public void a(Bundle bundle, AuthorizeListener authorizeListener) {
        String string = bundle.getString("_wxapi_sendauth_resp_url");
        if (TextUtils.isEmpty(string)) {
            if (authorizeListener != null) {
                authorizeListener.onError(null);
                return;
            }
            return;
        }
        int indexOf = string.indexOf("://oauth?");
        if (indexOf >= 0) {
            string = string.substring(indexOf + 1);
        }
        String string2 = ResHelper.urlToBundle(string).getString("code");
        if (this.f181f) {
            this.f179d.getDb().putAuthCode(string2);
            authorizeListener.onComplete(null);
            return;
        }
        try {
            a(string2, authorizeListener);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            if (authorizeListener != null) {
                authorizeListener.onError(th);
            }
        }
    }

    private void a(final String str, final AuthorizeListener authorizeListener) {
        SSDKLog.b().a("getAuthorizeToken ==>> " + str, new Object[0]);
        new Thread() { // from class: cn.sharesdk.wechat.utils.h.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    ArrayList<KVPair<String>> arrayList = new ArrayList<>();
                    arrayList.add(new KVPair<>("appid", h.this.a));
                    arrayList.add(new KVPair<>("secret", h.this.b));
                    arrayList.add(new KVPair<>("code", str));
                    arrayList.add(new KVPair<>("grant_type", "authorization_code"));
                    try {
                        String httpGet = h.this.f178c.httpGet("https://api.weixin.qq.com/sns/oauth2/access_token", arrayList, "/sns/oauth2/access_token", h.this.f180e);
                        if (TextUtils.isEmpty(httpGet)) {
                            authorizeListener.onError(new Throwable("Authorize token is empty"));
                            return;
                        }
                        if (!httpGet.contains("errcode")) {
                            h.this.a(httpGet);
                            authorizeListener.onComplete(null);
                        } else {
                            AuthorizeListener authorizeListener2 = authorizeListener;
                            if (authorizeListener2 != null) {
                                authorizeListener2.onError(new Throwable(httpGet));
                            }
                        }
                    } catch (Throwable th) {
                        authorizeListener.onError(th);
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().a(th2);
                }
            }
        }.start();
    }

    public boolean a() {
        String str = this.f179d.getDb().get("refresh_token");
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(str)) {
            ArrayList<KVPair<String>> arrayList = new ArrayList<>();
            arrayList.add(new KVPair<>("appid", this.a));
            arrayList.add(new KVPair<>("refresh_token", str));
            arrayList.add(new KVPair<>("grant_type", "refresh_token"));
            try {
                String httpGet = this.f178c.httpGet("https://api.weixin.qq.com/sns/oauth2/refresh_token", arrayList, "/sns/oauth2/refresh_token", this.f180e);
                if (TextUtils.isEmpty(httpGet) || httpGet.contains("errcode")) {
                    return false;
                }
                a(httpGet);
                return true;
            } catch (Throwable th) {
                SSDKLog.b().a(th);
            }
        }
        return false;
    }

    public void a(final PlatformActionListener platformActionListener) {
        new Thread() { // from class: cn.sharesdk.wechat.utils.h.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                int i;
                HashMap<String, Object> hashMap;
                try {
                    ArrayList<KVPair<String>> arrayList = new ArrayList<>();
                    arrayList.add(new KVPair<>("access_token", h.this.f179d.getDb().getToken()));
                    arrayList.add(new KVPair<>("openid", h.this.f179d.getDb().get("openid")));
                    arrayList.add(new KVPair<>("lang", "zh_CN"));
                    String httpGet = h.this.f178c.httpGet("https://api.weixin.qq.com/sns/userinfo", arrayList, "/sns/userinfo", h.this.f180e);
                    if (TextUtils.isEmpty(httpGet)) {
                        PlatformActionListener platformActionListener2 = platformActionListener;
                        if (platformActionListener2 != null) {
                            platformActionListener2.onError(h.this.f179d, 8, new Throwable());
                            return;
                        }
                        return;
                    }
                    SSDKLog.b().a("getUserInfo ==>>" + httpGet, new Object[0]);
                    HashMap<String, Object> fromJson = new Hashon().fromJson(httpGet);
                    if (fromJson.containsKey("errcode") && ((Integer) fromJson.get("errcode")).intValue() != 0) {
                        if (platformActionListener != null) {
                            platformActionListener.onError(h.this.f179d, 8, new Throwable(new Hashon().fromHashMap(fromJson)));
                            return;
                        }
                        return;
                    }
                    String valueOf = String.valueOf(fromJson.get("openid"));
                    String valueOf2 = String.valueOf(fromJson.get("nickname"));
                    try {
                        i = ResHelper.parseInt(String.valueOf(fromJson.get("sex")));
                    } catch (Throwable th) {
                        SSDKLog.b().a(th);
                        i = 2;
                    }
                    String valueOf3 = String.valueOf(fromJson.get("province"));
                    String valueOf4 = String.valueOf(fromJson.get("city"));
                    String valueOf5 = String.valueOf(fromJson.get("country"));
                    String valueOf6 = String.valueOf(fromJson.get("headimgurl"));
                    String valueOf7 = String.valueOf(fromJson.get("unionid"));
                    h.this.f179d.getDb().put("nickname", valueOf2);
                    if (i == 1) {
                        h.this.f179d.getDb().put("gender", "0");
                    } else if (i == 2) {
                        h.this.f179d.getDb().put("gender", "1");
                    } else {
                        h.this.f179d.getDb().put("gender", "2");
                    }
                    h.this.f179d.getDb().putUserId(valueOf);
                    h.this.f179d.getDb().put("icon", valueOf6);
                    h.this.f179d.getDb().put("province", valueOf3);
                    h.this.f179d.getDb().put("city", valueOf4);
                    h.this.f179d.getDb().put("country", valueOf5);
                    h.this.f179d.getDb().put("openid", valueOf);
                    h.this.f179d.getDb().put("unionid", valueOf7);
                    if (h.this.f179d.getDb().get("userTags") != null) {
                        hashMap = fromJson;
                        hashMap.put("userTags", h.this.f179d.getDb().get("userTags"));
                    } else {
                        hashMap = fromJson;
                    }
                    platformActionListener.onComplete(h.this.f179d, 8, hashMap);
                } catch (Throwable th2) {
                    SSDKLog.b().a(th2);
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        SSDKLog.b().a("wechat getAuthorizeToken ==>>" + str, new Object[0]);
        HashMap fromJson = new Hashon().fromJson(str);
        String valueOf = String.valueOf(fromJson.get("access_token"));
        String valueOf2 = String.valueOf(fromJson.get("refresh_token"));
        String valueOf3 = String.valueOf(fromJson.get("expires_in"));
        this.f179d.getDb().put("openid", String.valueOf(fromJson.get("openid")));
        this.f179d.getDb().putExpiresIn(Long.valueOf(valueOf3).longValue());
        this.f179d.getDb().putToken(valueOf);
        this.f179d.getDb().put("refresh_token", valueOf2);
    }
}
