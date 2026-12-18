package glide.a0.a.t;

import android.os.SystemClock;
import com.volcengine.zeus.ZeusPluginStateListener;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.plugin.Plugin;
import com.volcengine.zeus.plugin.PluginManager;
import glide.a0.a.g;
import glide.a0.a.m$b.d;
import glide.a0.a.m$b.e;
import glide.a0.a.z.j;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a implements Runnable {
    public File a;
    public final String b;

    public a(String str, File file) {
        this.a = file;
        this.b = str;
    }

    public static File a(File file) {
        if (file.exists() || file.getParent() == null) {
            return file;
        }
        File[] listFiles = new File(file.getParent()).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return null;
        }
        for (File file2 : listFiles) {
            if (file2.exists() && file2.getName().endsWith(".apk")) {
                return file2;
            }
        }
        return file;
    }

    public final boolean b() {
        e a = d.a(this.a);
        if (a == null) {
            ZeusPluginStateListener.postStateChange(this.b, 7, " read local file package info failed !!! pluginPkg = " + this.b + " mApkFile.exists = " + this.a.exists());
            StringBuilder sb = new StringBuilder("PluginInstallRunnable read local file package info failed !!! pluginPkg = ");
            sb.append(this.b);
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, sb.toString());
            return false;
        }
        Plugin plugin = PluginManager.getInstance().getPlugin(a.a);
        if (plugin == null) {
            ZeusPluginStateListener.postStateChange(this.b, 7, " plugin == null !!! pluginPkg = " + this.b);
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstallRunnable cannot query valid plugin !!! packageName = " + a.a);
            return false;
        }
        boolean install = plugin.install(this.a, a);
        if (install) {
            ZeusPluginStateListener.postStateChange(a.a, 6, new Object[0]);
        } else {
            ZeusPluginStateListener.postStateChange(a.a, 7, "Internal error.");
        }
        return install;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (j.k(this.a)) {
            ZeusLogger.d("Plugin install : start unZip file ~~~~");
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int i2 = 3;
            while (i2 > 0) {
                i2--;
                try {
                    File file = new File(this.a.getAbsolutePath() + "_unzip");
                    if (file.exists()) {
                        file.delete();
                        file.mkdirs();
                    }
                    j.j(this.a.getAbsolutePath(), file.getAbsolutePath());
                    File[] listFiles = file.listFiles();
                    File file2 = this.a;
                    if (listFiles != null && listFiles.length > 0) {
                        file2 = listFiles[0];
                    }
                    File a = a(file2);
                    if (a != null && a.exists() && a.isFile()) {
                        this.a = a;
                        ZeusLogger.d("Plugin install : unZip count : " + (3 - i2));
                        break;
                    }
                } catch (Exception e) {
                    ZeusLogger.errReport(ZeusLogger.TAG_INIT, "Plugin install : unZip file failed !!!", e);
                    e.printStackTrace();
                }
            }
            String str = g.c.f21h;
            int i3 = g.c.a.A;
            String str2 = this.b;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject.putOpt("status_code", glide.a0.a.s.b.a(Integer.valueOf(i3)));
                jSONObject.putOpt("plugin_package_name", glide.a0.a.s.b.a(str2));
                jSONObject.putOpt("version_code", glide.a0.a.s.b.a(0));
                jSONObject3.putOpt("duration", Integer.valueOf(glide.a0.a.s.b.c(Long.valueOf(elapsedRealtime2))));
                jSONObject2.putOpt("message", glide.a0.a.s.b.a(""));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            g.c.a().b(str, jSONObject, jSONObject3, jSONObject2);
            ZeusLogger.d("Plugin install : start install from unZip ~~~~");
        } else {
            ZeusLogger.d("Plugin install : start install without unZip ~~~~");
        }
        b();
    }
}
