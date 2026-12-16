package cn.sharesdk.framework;

import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.a.b.j;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.BuildConfig;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.HashonHelper;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: InnerPlatformActionListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements PlatformActionListener {

    /* renamed from: c, reason: collision with root package name */
    private PlatformActionListener f125c;

    /* renamed from: e, reason: collision with root package name */
    private int f127e;
    public Pattern a = Pattern.compile("(?:errorCode|code|errCode|error_code)\\s*[=:]\\s*(\\d+)", 2);
    public Pattern b = Pattern.compile("(?:errorMsg|msg|errorMessage|errMsg|errStr|errorDesc|message)\\s*[=:]\\s*([^,\\n]+)", 2);

    /* renamed from: d, reason: collision with root package name */
    private HashMap<Platform, Platform.ShareParams> f126d = new HashMap<>();

    private void b(Platform platform, int i, HashMap<String, Object> hashMap) {
        HashMap<String, Object> hashMap2;
        Platform platform2;
        Platform.ShareParams remove = this.f126d.remove(platform);
        if (hashMap != null) {
            remove = (Platform.ShareParams) hashMap.remove("ShareParams");
        }
        try {
            hashMap2 = (HashMap) hashMap.clone();
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            hashMap2 = hashMap;
        }
        if (remove != null) {
            cn.sharesdk.framework.a.b.j jVar = new cn.sharesdk.framework.a.b.j();
            jVar.p = remove.getCustomFlag();
            String userId = platform.getDb().getUserId();
            if ((WechatMoments.NAME.equals(platform.getName()) || "WechatFavorite".equals(platform.getName())) && TextUtils.isEmpty(userId)) {
                try {
                    platform2 = ShareSDK.getPlatform(Wechat.NAME);
                } catch (Throwable th2) {
                    SSDKLog.b().a(th2, "InnerPlatformActionListener wechat is null", new Object[0]);
                    platform2 = null;
                }
                if (platform2 != null) {
                    userId = platform2.getDb().getUserId();
                }
            } else if ("TencentWeibo".equals(platform.getName())) {
                userId = platform.getDb().get("name");
            }
            jVar.b = userId;
            jVar.a = platform.getPlatformId();
            String filterShareContent = platform.filterShareContent(remove);
            if (!TextUtils.isEmpty(filterShareContent)) {
                try {
                    jVar.f103d = (j.a) HashonHelper.fromJson(filterShareContent, j.a.class);
                } catch (Throwable th3) {
                    SSDKLog.b().a(th3);
                }
            } else {
                j.a filterShareContent2 = platform.filterShareContent(remove, hashMap2);
                if (filterShareContent2 != null) {
                    jVar.f102c = filterShareContent2.a;
                    jVar.f103d = filterShareContent2;
                }
            }
            if (platform != null) {
                jVar.o = b(platform);
            }
            cn.sharesdk.framework.a.d a = cn.sharesdk.framework.a.d.a();
            if (a != null) {
                a.a(jVar);
            }
        }
        PlatformActionListener platformActionListener = this.f125c;
        if (platformActionListener != null) {
            try {
                platformActionListener.onComplete(platform, i, hashMap);
                this.f125c = null;
                this.f127e = 0;
            } catch (Throwable th4) {
                SSDKLog.b().a(th4);
            }
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onCancel(Platform platform, int i) {
        try {
            a(2, i, platform, null);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
        PlatformActionListener platformActionListener = this.f125c;
        if (platformActionListener != null) {
            platformActionListener.onCancel(platform, i);
            this.f125c = null;
            this.f127e = 0;
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
        if (platform instanceof CustomPlatform) {
            PlatformActionListener platformActionListener = this.f125c;
            if (platformActionListener != null) {
                platformActionListener.onComplete(platform, i, hashMap);
                this.f125c = null;
                this.f127e = 0;
                return;
            }
            return;
        }
        if (i == 1) {
            a(platform, i, hashMap);
            return;
        }
        if (i != 9) {
            PlatformActionListener platformActionListener2 = this.f125c;
            if (platformActionListener2 != null) {
                platformActionListener2.onComplete(platform, i, hashMap);
                if (Wechat.NAME.equals(platform.getName())) {
                    return;
                }
                int i2 = this.f127e;
                if (i2 == 0 || i2 == i) {
                    this.f125c = null;
                    this.f127e = 0;
                    return;
                }
                return;
            }
            return;
        }
        b(platform, i, hashMap);
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onError(Platform platform, int i, Throwable th) {
        try {
            a(1, i, platform, th);
        } catch (Throwable th2) {
            SSDKLog.b().a(th2);
        }
        PlatformActionListener platformActionListener = this.f125c;
        if (platformActionListener != null) {
            platformActionListener.onError(platform, i, th);
            this.f125c = null;
            this.f127e = 0;
        }
    }

    public void a(PlatformActionListener platformActionListener) {
        this.f125c = platformActionListener;
    }

    public PlatformActionListener a() {
        return this.f125c;
    }

    public void a(Platform platform, Platform.ShareParams shareParams) {
        this.f126d.put(platform, shareParams);
    }

    private void a(int i, int i2, Platform platform, Throwable th) {
        cn.sharesdk.framework.a.b.j jVar;
        cn.sharesdk.framework.a.b.d dVar = null;
        cn.sharesdk.framework.a.b.j jVar2 = null;
        cn.sharesdk.framework.a.b.d dVar2 = null;
        if (i2 == 1) {
            if (i == 1) {
                dVar = new cn.sharesdk.framework.a.b.c();
            } else if (i == 2) {
                dVar = new cn.sharesdk.framework.a.b.b();
            }
            a(dVar, platform);
            dVar2 = dVar;
        } else if (i2 == 9) {
            if (i == 1) {
                jVar = new cn.sharesdk.framework.a.b.i();
            } else {
                if (i == 2) {
                    jVar = new cn.sharesdk.framework.a.b.h();
                }
                a(jVar2, platform);
                dVar2 = jVar2;
            }
            jVar2 = jVar;
            a(jVar2, platform);
            dVar2 = jVar2;
        }
        if (dVar2 == null || cn.sharesdk.framework.a.d.a() == null) {
            return;
        }
        if (th != null) {
            String th2 = TextUtils.isEmpty(th.getMessage()) ? th.toString() : th.getMessage();
            dVar2.m = a(th2);
            dVar2.n = b(th2);
        }
        cn.sharesdk.framework.a.d.a().a(dVar2);
    }

    private void a(cn.sharesdk.framework.a.b.d dVar, Platform platform) {
        try {
            dVar.a = platform.getPlatformId();
            dVar.b = "TencentWeibo".equals(platform.getName()) ? platform.getDb().get("name") : platform.getDb().getUserId();
            dVar.f96d = a(platform);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
    }

    private void a(cn.sharesdk.framework.a.b.j jVar, Platform platform) {
        try {
            String userId = platform.getDb().getUserId();
            if ((WechatMoments.NAME.equals(platform.getName()) || "WechatFavorite".equals(platform.getName())) && TextUtils.isEmpty(userId)) {
                try {
                    Platform platform2 = ShareSDK.getPlatform(Wechat.NAME);
                    if (platform2 != null) {
                        userId = platform2.getDb().getUserId();
                    }
                } catch (Throwable unused) {
                    SSDKLog.b().a("InnerPlatformActionListener wechat is null", new Object[0]);
                }
            } else if ("TencentWeibo".equals(platform.getName())) {
                userId = platform.getDb().get("name");
            }
            jVar.a = platform.getPlatformId();
            jVar.b = userId;
            jVar.o = b(platform);
            Platform.ShareParams remove = this.f126d.remove(platform);
            if (remove != null) {
                jVar.p = remove.getCustomFlag();
                String filterShareContent = platform.filterShareContent(remove);
                if (!TextUtils.isEmpty(filterShareContent)) {
                    try {
                        jVar.f103d = (j.a) HashonHelper.fromJson(filterShareContent, j.a.class);
                        return;
                    } catch (Throwable th) {
                        SSDKLog.b().a(th);
                        return;
                    }
                }
                j.a filterShareContent2 = platform.filterShareContent(remove, new HashMap<>());
                if (filterShareContent2 != null) {
                    jVar.f102c = filterShareContent2.a;
                    jVar.f103d = filterShareContent2;
                }
            }
        } catch (Throwable th2) {
            SSDKLog.b().a(th2);
        }
    }

    private String b(Platform platform) {
        Platform platform2;
        PlatformDb db = platform.getDb();
        if ((WechatMoments.NAME.equals(platform.getName()) || "WechatFavorite".equals(platform.getName())) && TextUtils.isEmpty(db.getUserGender())) {
            try {
                platform2 = ShareSDK.getPlatform(Wechat.NAME);
            } catch (Throwable th) {
                SSDKLog.b().a(th, "InnerPlatformActionListener getUserDataBrief catch ", new Object[0]);
                platform2 = null;
            }
            if (platform2 != null) {
                db = platform2.getDb();
            }
        }
        try {
            return a(db, new String[]{"gender", "birthday", "secretType", "educationJSONArrayStr", "workJSONArrayStr"});
        } catch (Throwable th2) {
            SSDKLog.b().b(th2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String b(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "errorDesc"
            java.lang.String r1 = "msg"
            java.lang.String r2 = "errStr"
            java.lang.String r3 = "errMsg"
            java.lang.String r4 = "errorMessage"
            java.lang.String r5 = "errorMsg"
            java.lang.String r6 = ""
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Exception -> L55
            r7.<init>(r10)     // Catch: java.lang.Exception -> L55
            boolean r8 = r7.has(r5)     // Catch: java.lang.Exception -> L55
            if (r8 == 0) goto L1e
            java.lang.String r6 = r7.optString(r5)     // Catch: java.lang.Exception -> L55
            goto L54
        L1e:
            boolean r5 = r7.has(r4)     // Catch: java.lang.Exception -> L55
            if (r5 == 0) goto L29
            java.lang.String r6 = r7.optString(r4)     // Catch: java.lang.Exception -> L55
            goto L54
        L29:
            boolean r4 = r7.has(r3)     // Catch: java.lang.Exception -> L55
            if (r4 == 0) goto L34
            java.lang.String r6 = r7.optString(r3)     // Catch: java.lang.Exception -> L55
            goto L54
        L34:
            boolean r3 = r7.has(r2)     // Catch: java.lang.Exception -> L55
            if (r3 == 0) goto L3f
            java.lang.String r6 = r7.optString(r2)     // Catch: java.lang.Exception -> L55
            goto L54
        L3f:
            boolean r2 = r7.has(r1)     // Catch: java.lang.Exception -> L55
            if (r2 == 0) goto L4a
            java.lang.String r6 = r7.optString(r1)     // Catch: java.lang.Exception -> L55
            goto L54
        L4a:
            boolean r1 = r7.has(r0)     // Catch: java.lang.Exception -> L55
            if (r1 == 0) goto L54
            java.lang.String r6 = r7.optString(r0)     // Catch: java.lang.Exception -> L55
        L54:
            return r6
        L55:
            java.util.regex.Pattern r0 = r9.b     // Catch: java.lang.Throwable -> L76
            java.util.regex.Matcher r0 = r0.matcher(r10)     // Catch: java.lang.Throwable -> L76
            boolean r1 = r0.find()     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L77
            r1 = 1
            java.lang.String r2 = r0.group(r1)     // Catch: java.lang.Throwable -> L76
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L76
            if (r2 != 0) goto L77
            java.lang.String r0 = r0.group(r1)     // Catch: java.lang.Throwable -> L76
            java.lang.String r0 = r0.trim()     // Catch: java.lang.Throwable -> L76
            r6 = r0
            goto L77
        L76:
        L77:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L7e
            goto L7f
        L7e:
            r10 = r6
        L7f:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.sharesdk.framework.e.b(java.lang.String):java.lang.String");
    }

    private void a(Platform platform, final int i, final HashMap<String, Object> hashMap) {
        final PlatformActionListener platformActionListener = this.f125c;
        this.f125c = new PlatformActionListener() { // from class: cn.sharesdk.framework.e.1
            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onCancel(Platform platform2, int i2) {
                e.this.f125c = platformActionListener;
                if (e.this.f125c != null) {
                    e.this.f125c.onComplete(platform2, i, hashMap);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onComplete(Platform platform2, int i2, HashMap<String, Object> hashMap2) {
                e.this.f125c = platformActionListener;
                if (e.this.f125c != null) {
                    e.this.f125c.onComplete(platform2, i, hashMap);
                }
                cn.sharesdk.framework.a.b.d dVar = new cn.sharesdk.framework.a.b.d();
                dVar.a = platform2.getPlatformId();
                dVar.b = "TencentWeibo".equals(platform2.getName()) ? platform2.getDb().get("name") : platform2.getDb().getUserId();
                dVar.f95c = new Hashon().fromHashMap(hashMap2);
                dVar.f96d = e.this.a(platform2);
                cn.sharesdk.framework.a.d a = cn.sharesdk.framework.a.d.a();
                if (a != null) {
                    a.a(dVar);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onError(Platform platform2, int i2, Throwable th) {
                SSDKLog.b().b(th);
                e.this.f125c = platformActionListener;
                if (e.this.f125c != null) {
                    e.this.f125c.onComplete(platform2, i, hashMap);
                }
            }
        };
        platform.innerShowUser(null);
    }

    public void a(Platform platform, final int i, final Object obj) {
        this.f127e = i;
        final PlatformActionListener platformActionListener = this.f125c;
        this.f125c = new PlatformActionListener() { // from class: cn.sharesdk.framework.e.2
            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onCancel(Platform platform2, int i2) {
                e.this.f125c = platformActionListener;
                if (e.this.f125c != null) {
                    e.this.f125c.onCancel(platform2, i);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onComplete(Platform platform2, int i2, HashMap<String, Object> hashMap) {
                e.this.f125c = platformActionListener;
                platform2.afterRegister(i, obj);
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onError(Platform platform2, int i2, Throwable th) {
                e.this.f125c = platformActionListener;
                if (e.this.f125c != null) {
                    e.this.f125c.onError(platform2, i2, th);
                }
            }
        };
        platform.doAuthorize(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Platform platform) {
        try {
            try {
                return a(platform.getDb(), new String[]{"nickname", "icon", "gender", "snsUserUrl", "resume", "secretType", "secret", "birthday", "followerCount", "favouriteCount", "shareCount", "snsregat", "snsUserLevel", "educationJSONArrayStr", "workJSONArrayStr"});
            } catch (Throwable th) {
                th = th;
                SSDKLog.b().b(th);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String a(PlatformDb platformDb, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            if (i > 0) {
                sb2.append('|');
                sb.append('|');
            }
            i++;
            String str2 = platformDb.get(str);
            if (!TextUtils.isEmpty(str2)) {
                sb.append(str2);
                sb2.append(Data.urlEncode(str2, "utf-8"));
            }
        }
        SSDKLog.b().b("======UserData: " + sb.toString());
        return sb2.toString();
    }

    private String a(String str) {
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("errorCode")) {
                    return jSONObject.optString("errorCode");
                }
                if (jSONObject.has("errCode")) {
                    return jSONObject.optString("errCode");
                }
                if (jSONObject.has("code")) {
                    return jSONObject.optString("code");
                }
                return jSONObject.has("error_code") ? jSONObject.optString("error_code") : BuildConfig.FLAVOR;
            } catch (Exception unused) {
                Matcher matcher = this.a.matcher(str);
                return (!matcher.find() || TextUtils.isEmpty(matcher.group(1))) ? BuildConfig.FLAVOR : matcher.group(1).trim();
            }
        } catch (Throwable unused2) {
            return BuildConfig.FLAVOR;
        }
    }
}
