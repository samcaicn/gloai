package com.bytedance.android.dy.saas.a.a;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: LiveInitMaterialManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f1944a = false;

    /* renamed from: b, reason: collision with root package name */
    private String f1945b = "";

    /* renamed from: c, reason: collision with root package name */
    private Map<String, String> f1946c = null;
    private Map<String, String> d = null;

    static /* synthetic */ a a(c cVar, b bVar) {
        return cVar.a((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    public void a(String str, Application application, String str2, b bVar) {
        a(str, (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), str2, (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"), true);
    }

    public void a(String str, Application application, String str2, b bVar, boolean z) {
        String str3;
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        this.f1945b = str2;
        d a2 = a(str, application2, bVar2);
        if (a2 == null) {
            e.b("live init : material task res package null error");
            return;
        }
        if (!a2.a()) {
            e.b("live init : material task res package null error");
            if (bVar2 != null) {
                bVar2.materialGetFailed("material task res package illegal error, logid = " + a2.e);
                return;
            }
            return;
        }
        long j = 0;
        a a3 = a((b) null);
        if (a3 != null) {
            a3.j = a2.d;
            j = a3.e;
            str3 = String.valueOf(a3.f1941a);
        } else {
            str3 = str;
        }
        if (str3.equals(str) && a2.f1951b <= j) {
            if (bVar2 != null) {
                bVar2.onMaterialGet(a3);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(a2.f1950a)) {
            e.b("live init : material task res download url empty error");
            if (bVar2 != null) {
                bVar2.materialGetFailed("material task res download url empty error， logid = " + a2.e);
                return;
            }
            return;
        }
        glide.a(new File(this.f1945b));
        File file = new File(this.f1945b);
        if (!file.exists()) {
            file.mkdirs();
        }
        e.a("live init : start download material res, async=" + z);
        if (z) {
            a(application2, a2, this.f1945b, "material", bVar2);
        } else {
            a(a2, this.f1945b, "material", bVar2);
        }
    }

    public void a(Map<String, String> map) {
        this.f1946c = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    private d a(String str, Application application, b bVar) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || application2 == null) {
            if (bVar2 != null) {
                bVar2.materialGetFailed("startCheckLiveInitMaterial params error, appId is null or applications is null");
            }
            return null;
        }
        com.bytedance.android.dy.saas.a.b.d a2 = com.bytedance.android.dy.saas.a.b.c.a().a(false, "https://webcast-open.douyin.com/webcast/openapi/pangle/setting/?app_id=" + str + "&package_name=" + application2.getPackageName() + "&device_platform=android" + a(), null, this.f1946c);
        if (a2 == null) {
            if (bVar2 != null) {
                bVar2.materialGetFailed("startCheckLiveInitMaterial response is null, appid = " + str + " packageName = " + application2.getPackageName());
            }
            return null;
        }
        if (TextUtils.isEmpty(a2.f1961a)) {
            if (bVar2 != null) {
                bVar2.materialGetFailed("startCheckLiveInitMaterial net error, response is null or empty, logid = " + a2.f1962b + " errorMsg = " + a2.f1963c + " appId = " + str + " packageName = " + application2.getPackageName());
            }
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a2.f1961a);
            d dVar = new d();
            dVar.f1952c = jSONObject.optLong("status_code");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            dVar.f1950a = optJSONObject.optString("setting_url");
            dVar.f1951b = optJSONObject.optLong(CJOuterPayManager.KEY_VERSION);
            dVar.d = optJSONObject.optJSONObject("extra_settings");
            dVar.e = a2.f1962b;
            return dVar;
        } catch (Throwable th) {
            if (bVar2 != null) {
                bVar2.materialGetFailed("startCheckLiveInitMaterial response json parse error, logid = " + a2.f1962b + "errorMsg = " + th.toString() + "\n" + Log.getStackTraceString(th));
            }
            return null;
        }
    }

    private String a() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        try {
            Map<String, String> map = this.d;
            if (map != null && !map.isEmpty()) {
                Iterator<String> it = this.d.keySet().iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    sb.append("&");
                    sb.append(str);
                    sb.append("=");
                    sb.append(Uri.encode((String) ZeusTransformUtils.preCheckCast(this.d.get(str), String.class, "com.byted.broadcast.lite")));
                }
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    private void a(StringBuilder sb) {
        if (sb == null) {
            return;
        }
        sb.append("&osv=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append("&model=");
        sb.append(Uri.encode(Build.MODEL));
    }

    private void a(Context context, d dVar, String str, String str2, b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (this.f1944a) {
            e.a("LiveInitMaterialManager", "live init : Downloading...");
            return;
        }
        this.f1944a = true;
        try {
            Downloader.with(context2).url(dVar.f1950a).savePath(str).name(str2).retryCount(3).needRetryDelay(false).subThreadListener(new AbsDownloadListener(this, bVar2, dVar) { // from class: com.bytedance.android.dy.saas.a.a.c.1

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ b f1947a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ d f1948b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ c f1949c;

                {
                    b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(bVar2, b.class, "com.byted.broadcast.lite");
                    this.f1949c = this;
                    this.f1947a = bVar3;
                    this.f1948b = dVar;
                }

                public void onSuccessed(DownloadInfo downloadInfo) {
                    try {
                        glide.a(new File(downloadInfo.getSavePath(), downloadInfo.getName()).getAbsolutePath(), downloadInfo.getSavePath());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    a a2 = c.a(this.f1949c, this.f1947a);
                    if (a2 != null) {
                        a2.j = this.f1948b.d;
                        b bVar3 = this.f1947a;
                        if (bVar3 != null) {
                            bVar3.onMaterialGet(a2);
                        }
                    }
                    e.a("LiveInitMaterialManager", "live init : Download end.");
                    this.f1949c.f1944a = false;
                }

                public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    e.b("LiveInitMaterialManager", "live init : Download failed. " + baseException);
                    this.f1949c.f1944a = false;
                    b bVar3 = this.f1947a;
                    if (bVar3 != null) {
                        bVar3.materialGetFailed(" Download failed. " + baseException);
                    }
                }

                public void onCanceled(DownloadInfo downloadInfo) {
                    e.a("LiveInitMaterialManager", "live init : Download task canceled.");
                    this.f1949c.f1944a = false;
                }
            }).download();
            e.a("LiveInitMaterialManager", "live init : Download start.");
        } catch (Throwable th) {
            e.b("LiveInitMaterialManager", "live init : Download file error: " + th);
            this.f1944a = false;
            if (bVar2 != null) {
                bVar2.materialGetFailed("Download file error: " + th.toString() + "\n" + Log.getStackTraceString(th));
            }
        }
    }

    private void a(d dVar, String str, String str2, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (this.f1944a) {
            e.a("LiveInitMaterialManager", "live init : Downloading...");
            return;
        }
        this.f1944a = true;
        try {
            e.a("LiveInitMaterialManager", "live init : Download start.");
            boolean z = false;
            for (int i = 0; i < 3 && !(z = com.bytedance.android.dy.saas.a.b.c.a().a(dVar.f1950a, str, str2)); i++) {
            }
            if (z) {
                try {
                    glide.a(new File(str, str2).getAbsolutePath(), str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                a a2 = a(bVar2);
                if (a2 != null) {
                    a2.j = dVar.d;
                    if (bVar2 != null) {
                        bVar2.onMaterialGet(a2);
                    }
                }
                e.a("LiveInitMaterialManager", "live init : Download end.");
                this.f1944a = false;
                return;
            }
            e.b("LiveInitMaterialManager", "live init : Download failed.");
            this.f1944a = false;
            if (bVar2 != null) {
                bVar2.materialGetFailed(" Download failed.");
            }
        } catch (Throwable th) {
            e.b("LiveInitMaterialManager", "live init : Download file error: " + th);
            this.f1944a = false;
            if (bVar2 != null) {
                bVar2.materialGetFailed("Download file error: " + th + "\n" + Log.getStackTraceString(th));
            }
        }
    }

    private a a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        File file = new File(this.f1945b);
        if (!file.exists()) {
            if (bVar2 != null) {
                bVar2.materialGetFailed("rootFile not exists, root path = " + this.f1945b);
            }
            return null;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length <= 0) {
            if (bVar2 != null) {
                bVar2.materialGetFailed("no file in rootFile, root path = " + this.f1945b);
            }
            return null;
        }
        boolean z = false;
        File file2 = null;
        File file3 = null;
        File file4 = null;
        for (File file5 : listFiles) {
            if (file5.isFile() && file5.getName().contains("_config")) {
                file2 = file5;
            }
            if (file5.isFile() && file5.getAbsolutePath().endsWith(".lic")) {
                file3 = file5;
            }
            if (file5.isFile() && file5.getAbsolutePath().endsWith(".msext")) {
                file4 = file5;
            }
        }
        if (file2 == null) {
            if (bVar2 == null) {
                return null;
            }
            bVar2.materialGetFailed("jsonConfigFile is null");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(glide.b(file2));
            a aVar = new a();
            aVar.f1941a = jSONObject.optLong("appid");
            aVar.f1942b = jSONObject.optLong("webcast_appid");
            aVar.f1943c = jSONObject.optLong("ttsdk_appid");
            aVar.d = jSONObject.optString("client_key");
            aVar.e = jSONObject.optLong(CJOuterPayManager.KEY_VERSION);
            if (file3 != null) {
                aVar.f = file3.getAbsolutePath();
            }
            if (file4 != null) {
                aVar.g = file4.getAbsolutePath();
            }
            if (file4 != null && file4.exists() && file4.length() > 0 && file3 != null && file3.exists() && file2.exists() && aVar.f1941a != 0 && aVar.f1942b != 0 && aVar.f1943c != 0 && !TextUtils.isEmpty(aVar.d)) {
                z = true;
            }
            aVar.i = z;
            return aVar;
        } catch (Throwable th) {
            if (bVar2 != null) {
                bVar2.materialGetFailed("getLocalConfigParams json parse error, errorMsg = " + th.toString() + "\n" + Log.getStackTraceString(th));
            }
            e.b("LiveInitMaterialManager", "live init : parse local file error : " + th);
            th.printStackTrace();
            return null;
        }
    }
}
