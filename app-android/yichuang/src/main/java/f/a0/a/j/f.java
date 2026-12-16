package f.a0.a.j;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.ZeusPluginStateListener;
import com.volcengine.zeus.download.IDownloader;
import com.volcengine.zeus.download.IDownloaderProvider;
import com.volcengine.zeus.download.IZeusDownloadInterceptor;
import com.volcengine.zeus.download.IZeusDownloadListener;
import com.volcengine.zeus.download.PluginDownloadBean;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.plugin.Plugin;
import com.volcengine.zeus.plugin.PluginManager;
import f.a0.a.g;
import f.a0.a.h;
import f.a0.a.z.i;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f {
    public static volatile f b;
    public IDownloader a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements IZeusDownloadListener {
        public final /* synthetic */ PluginDownloadBean a;
        public final /* synthetic */ c b;

        public a(f fVar, PluginDownloadBean pluginDownloadBean, c cVar) {
            this.a = pluginDownloadBean;
            this.b = cVar;
        }

        @Override // com.volcengine.zeus.download.IZeusDownloadListener
        public final void onFailed(Throwable th, int i2, String str) {
            ZeusLogger.w(ZeusLogger.TAG_DOWNLOAD, "download onFailed : " + this.a.mPackageName + " : " + this.a.mVersionCode, th);
            String str2 = g.c.e;
            int a = f.a(i2);
            PluginDownloadBean pluginDownloadBean = this.a;
            f.e(str2, a, pluginDownloadBean.mPackageName, pluginDownloadBean.mVersionCode, -1L);
            ZeusPluginStateListener.postStateChange(this.a.mPackageName, 4, str);
            this.b.c.countDown();
        }

        @Override // com.volcengine.zeus.download.IZeusDownloadListener
        public final void onProgress(long j2, long j3) {
            ZeusPluginStateListener.postStateChange(this.a.mPackageName, 2, Float.valueOf((((float) j2) * 1.0f) / ((float) j3)));
        }

        @Override // com.volcengine.zeus.download.IZeusDownloadListener
        public final void onStart() {
            ZeusLogger.d(ZeusLogger.TAG_DOWNLOAD, "download start : " + this.a.mPackageName + " : " + this.a.mVersionCode);
            String str = g.c.d;
            int i2 = g.c.a.f28i;
            PluginDownloadBean pluginDownloadBean = this.a;
            f.e(str, i2, pluginDownloadBean.mPackageName, pluginDownloadBean.mVersionCode, -1L);
            ZeusPluginStateListener.postStateChange(this.a.mPackageName, 1, new Object[0]);
        }

        @Override // com.volcengine.zeus.download.IZeusDownloadListener
        public final void onSuccess(String str, String str2, long j2) {
            ZeusLogger.d(ZeusLogger.TAG_DOWNLOAD, "download onSuccessed : " + this.a.mPackageName + " : " + this.a.mVersionCode);
            f.f(str, str2, j2, this.a);
            this.b.c.countDown();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements IZeusDownloadInterceptor {
        public final /* synthetic */ PluginDownloadBean a;
        public final /* synthetic */ c b;

        public b(f fVar, PluginDownloadBean pluginDownloadBean, c cVar) {
            this.a = pluginDownloadBean;
            this.b = cVar;
        }

        @Override // com.volcengine.zeus.download.IZeusDownloadInterceptor
        public final boolean intercept() {
            int b = f.b(this.a.mPackageName);
            PluginDownloadBean pluginDownloadBean = this.a;
            int i2 = pluginDownloadBean.mVersionCode;
            if (i2 > b && !f.h(pluginDownloadBean.mPackageName, i2)) {
                return false;
            }
            ZeusLogger.i(ZeusLogger.TAG_DOWNLOAD, "download intercept : " + this.a.mPackageName + " : " + this.a.mVersionCode);
            PluginDownloadBean pluginDownloadBean2 = this.a;
            String str = pluginDownloadBean2.mPackageName;
            Object[] objArr = new Object[1];
            objArr[0] = pluginDownloadBean2.mVersionCode <= b ? "EVENT_INTERCEPT_ALREADY_INSTALL" : "EVENT_INTERCEPT_DOWNLOAD_FILE_EXISTS";
            ZeusPluginStateListener.postStateChange(str, 4, objArr);
            this.b.c.countDown();
            return true;
        }
    }

    public f() {
        IDownloaderProvider downloaderProvider = GlobalParam.getInstance().getDownloaderProvider();
        if (downloaderProvider != null) {
            this.a = downloaderProvider.getDownloader();
        }
        if (this.a == null) {
            this.a = new f.a0.a.j.b();
        }
    }

    public static /* synthetic */ int a(int i2) {
        return (g.c.a.f30k - 1000) + 100 + i2;
    }

    public static /* synthetic */ int b(String str) {
        Plugin plugin = Zeus.getPlugin(str);
        if (plugin != null) {
            return plugin.getVersion();
        }
        return 0;
    }

    public static f c() {
        if (b == null) {
            synchronized (f.class) {
                if (b == null) {
                    b = new f();
                }
            }
        }
        return b;
    }

    public static void e(String str, int i2, String str2, int i3, long j2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", f.a0.a.s.b.a(Integer.valueOf(i2)));
            jSONObject.putOpt("plugin_package_name", f.a0.a.s.b.a(str2));
            jSONObject.putOpt("version_code", f.a0.a.s.b.a(Integer.valueOf(i3)));
            jSONObject2.putOpt("duration", Integer.valueOf(f.a0.a.s.b.c(Long.valueOf(j2))));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        g.c.a().b(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static /* synthetic */ void f(String str, String str2, long j2, PluginDownloadBean pluginDownloadBean) {
        String str3;
        int i2;
        File file = new File(str, str2);
        String a2 = i.a(file);
        if (a2 != null) {
            a2 = a2.toLowerCase();
        }
        boolean z = !TextUtils.isEmpty(a2) && TextUtils.equals(a2, pluginDownloadBean.mMd5);
        boolean booleanValue = h.c.a(file).a.booleanValue();
        if (z && booleanValue) {
            e(g.c.e, g.c.a.f29j, pluginDownloadBean.mPackageName, pluginDownloadBean.mVersionCode, j2);
            ZeusPluginStateListener.postStateChange(pluginDownloadBean.mPackageName, 3, new Object[0]);
            ZeusPluginStateListener.postStateChange(pluginDownloadBean.mPackageName, 5, new Object[0]);
            PluginManager.getInstance().syncInstall(pluginDownloadBean.mPackageName, file);
            return;
        }
        if (booleanValue) {
            str3 = "Check md5 failed. " + a2 + " != " + pluginDownloadBean.mMd5;
            i2 = g.c.a.f31l;
        } else {
            str3 = "PluginAbi not match hostAbi[" + h.c.b() + "] md5[" + pluginDownloadBean.mMd5 + "]";
            i2 = g.c.a.f32m;
        }
        e(g.c.e, i2, pluginDownloadBean.mPackageName, pluginDownloadBean.mVersionCode, j2);
        file.delete();
        ZeusPluginStateListener.postStateChange(pluginDownloadBean.mPackageName, 4, str3);
    }

    public static boolean h(@NonNull String str, int i2) {
        try {
            File[] listFiles = new File(h.d.a()).listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    if (file.getName().contains(str)) {
                        PackageInfo packageInfo = Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 0);
                        if (TextUtils.equals(packageInfo.packageName, str) && packageInfo.versionCode == i2) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e) {
            ZeusLogger.w(ZeusLogger.TAG_DOWNLOAD, "isPluginDownloaded failed.", e);
        }
        return false;
    }
}
