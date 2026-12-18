package glide.r_.a.p;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.io.File;

/* compiled from: FileManagerUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class m {

    /* compiled from: FileManagerUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements glide.g_.a.n.d<File> {
        public final /* synthetic */ b a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Context c;

        public a(b bVar, String str, Context context) {
            this.a = bVar;
            this.b = str;
            this.c = context;
        }

        public boolean a(@Nullable GlideException glideException, Object obj, glide.g_.a.n.h.j<File> jVar, boolean z) {
            this.a.a(false);
            return false;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean b(File file, Object obj, glide.g_.a.n.h.j<File> jVar, DataSource dataSource, boolean z) {
            boolean d = glide.w_.a.m.e.d(file, this.b);
            glide.w_.a.m.e.B(this.c, this.b);
            this.a.a(d);
            return false;
        }
    }

    /* compiled from: FileManagerUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(boolean z);
    }

    public static String a() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str).exists()) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        if (Build.VERSION.SDK_INT < 30) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String str2 = File.separator;
            sb.append(str2);
            sb.append(glide.w_.a.m.c.m());
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(glide.w_.a.m.c.m());
        sb2.append(str3);
        sb2.append(System.currentTimeMillis());
        sb2.append("_");
        return sb2.toString();
    }

    public static void b(Context context) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.tencent.mm");
            launchIntentForPackage.putExtra("LauncherUI.From.Scaner.Shortcut", true);
            context.startActivity(launchIntentForPackage);
        } catch (Exception unused) {
        }
    }

    public static void c(Context context, String str, String str2, b bVar) {
        glide.g_.a.e m = glide.g_.a.b.u(context).m();
        m.G0(str);
        m.C0(new a(bVar, str2, context));
        m.J0();
    }
}
