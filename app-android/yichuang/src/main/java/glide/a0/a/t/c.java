package glide.a0.a.t;

import android.text.TextUtils;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.plugin.PluginManager;
import glide.a0.a.h;
import glide.a0.a.z.j;
import java.io.File;
import java.io.FileFilter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c implements Runnable {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements FileFilter {
        public a(c cVar) {
        }

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            if (file == null) {
                return false;
            }
            if (!file.getName().endsWith(".apk") && !j.k(file) && !file.getName().endsWith(".7z.zip") && !file.getName().endsWith(".jar")) {
                if ((file.getAbsolutePath().endsWith(".temp") || file.getAbsolutePath().endsWith(".tp")) && System.currentTimeMillis() - file.lastModified() < 259200000) {
                    ZeusLogger.w(ZeusLogger.TAG_INIT, "ZeusScanRunnable installPluginDir find : ".concat(String.valueOf(file)));
                } else {
                    j.c(file);
                    ZeusLogger.w(ZeusLogger.TAG_INIT, "ZeusScanRunnable installPluginDir deleted : ".concat(String.valueOf(file)));
                }
                return false;
            }
            PluginManager.getInstance().asyncInstall(null, file);
            return true;
        }
    }

    public final void a(File file) {
        ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusScanRunnable listPluginDownloadDir, dir = ".concat(String.valueOf(file)));
        file.listFiles(new a(this));
    }

    @Override // java.lang.Runnable
    public final void run() {
        a(new File(h.d.a()));
        String h2 = h.d.h();
        if (TextUtils.isEmpty(h2)) {
            return;
        }
        a(new File(h2));
    }
}
