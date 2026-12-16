package f.a.a;

import android.content.Context;
import android.util.Log;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.LanSongSDK.box.LSOFastMattingAPI;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static String f383d = "LanSongSDK";

    /* renamed from: e, reason: collision with root package name */
    public static String f384e;

    /* renamed from: f, reason: collision with root package name */
    public static String f385f;
    public static boolean g;
    public static Context h;
    public static String i = f();
    public int a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f386c = false;

    public static void a(Context context, String str, String str2) {
        h = context;
        f384e = str2;
        f385f = str;
        String str3 = h.getFilesDir().getAbsolutePath() + "lansongsdk" + File.separator + "eg";
        File file = new File(str3);
        if (!file.exists() && !file.mkdirs()) {
            Log.e("LanSongSDK", "please check write permission!");
        }
        String str4 = i;
        if (str4 == null || str4.equals(BuildConfig.FLAVOR)) {
            i = "none";
        }
        try {
            g = LSOFastMattingAPI.b(str3, f385f, f384e) > 0;
        } catch (Exception unused) {
            g = false;
        }
        Log.i(f383d, "AIMModelFast::load fast model support GPU is : " + g);
    }

    public static byte[] c(byte[] bArr) {
        try {
            return LSOFastMattingAPI.d(bArr);
        } catch (Exception unused) {
            return new byte[518400];
        }
    }

    public static String f() {
        String str;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            str = BuildConfig.FLAVOR;
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (readLine.contains("Hardware")) {
                        String[] split = readLine.split(":");
                        if (split.length < 2) {
                            str = "none";
                        }
                        String str2 = split[1];
                        int length = str2.length();
                        int i2 = 0;
                        for (int i3 = 0; i3 < str2.length() && str2.charAt(i3) == ' '; i3++) {
                            i2++;
                        }
                        for (int i4 = length - 1; i4 >= i2 && str2.charAt(i4) == ' '; i4--) {
                            length--;
                        }
                        if (i2 != length) {
                            str = str2.substring(i2, length);
                        }
                    }
                } catch (IOException unused) {
                }
            }
            bufferedReader.close();
        } catch (IOException unused2) {
            str = BuildConfig.FLAVOR;
        }
        return BuildConfig.FLAVOR.equals(str) ? "none" : str;
    }

    public final boolean b() {
        d();
        if (this.f386c) {
            return true;
        }
        try {
            String str = h.getFilesDir().getAbsolutePath() + "tenLine" + File.separator + "modelFile";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            String str2 = i;
            if (str2 == null || str2.equals(BuildConfig.FLAVOR)) {
                i = "none";
            }
            LSOFastMattingAPI.c(i, str, f385f, f384e);
            this.a = LSOFastMattingAPI.a();
            int e2 = LSOFastMattingAPI.e();
            this.b = e2;
            int i2 = this.a;
            LSOFastMattingAPI.mattingOneFrame(new byte[(i2 * e2) << 2], new int[(i2 * e2) << 2]);
        } catch (Exception unused) {
            Log.e(f383d, "use fast mode sync is error. ");
        }
        this.f386c = true;
        return true;
    }

    public final void d() {
        try {
            LSOFastMattingAPI.f();
            Log.i(f383d, "FastMatting release...");
        } catch (UnsatisfiedLinkError e2) {
            e2.printStackTrace();
        }
        this.f386c = false;
    }

    public final int e() {
        if (this.f386c) {
            return LSOFastMattingAPI.a();
        }
        return 0;
    }
}
