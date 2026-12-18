package glide.w_.a.m;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.meicam.sdk.NvsARFaceContext;
import com.six.common.app.CommonApp;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;

/* compiled from: FileUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {

    /* compiled from: FileUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    /* compiled from: FileUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            c.e(this.a);
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(new File(this.a), false);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    fileOutputStream.write(this.b.getBytes());
                    glide.w_.a.m.a.b("aaat", "写入txt成功");
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    e.printStackTrace();
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    public static boolean A(String str, String str2) {
        boolean z = false;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                File file = new File(str);
                if (file.exists() && file.isFile()) {
                    File file2 = new File(str2);
                    if (!file2.exists()) {
                        int lastIndexOf = str2.lastIndexOf(File.separator);
                        if (lastIndexOf == -1) {
                            return false;
                        }
                        File file3 = new File(str2.substring(0, lastIndexOf + 1));
                        if (!file3.exists()) {
                            file3.mkdirs();
                        }
                        try {
                            if (!file2.createNewFile()) {
                                glide.t_.a.f.e("创建文件失败!", new Object[0]);
                                return false;
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    boolean renameTo = file.renameTo(file2);
                    try {
                        glide.t_.a.f.e("改名：" + renameTo, new Object[0]);
                        return renameTo;
                    } catch (Exception e2) {
                        z = renameTo;
                        e = e2;
                        e.printStackTrace();
                        return z;
                    }
                }
                glide.t_.a.f.e("无法改名", new Object[0]);
            }
            return false;
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return z;
        }
    }

    public static void B(Context context, String str) {
        MediaScannerConnection.scanFile(context, new String[]{str}, null, null);
    }

    public static void C(Bitmap bitmap, File file) {
        int height;
        if (bitmap == null || bitmap.getHeight() < 140 || (height = bitmap.getHeight() / 140) == 0) {
            return;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth() / height, bitmap.getHeight() / height, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, new Rect(0, 0, bitmap.getWidth() / height, bitmap.getHeight() / height), (Paint) null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void D(String str, String str2) {
        new b(str, str2).start();
    }

    public static String a(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (j == 0) {
            return "0B";
        }
        if (j < NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_SCISSOR) {
            return decimalFormat.format(j) + "B";
        }
        if (j < NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_FINGER_INDEX) {
            return decimalFormat.format(j / 1024.0d) + "KB";
        }
        if (j < 1073741824) {
            return decimalFormat.format(j / 1048576.0d) + "MB";
        }
        return decimalFormat.format(j / 1.073741824E9d) + "GB";
    }

    public static String b(Context context, String str, String str2) {
        try {
            if (!new File(str).exists()) {
                InputStream open = context.getAssets().open(str2);
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                byte[] bArr = new byte[7168];
                while (true) {
                    int read = open.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                open.close();
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String c(String str) {
        try {
            File externalFilesDir = CommonApp.e().getExternalFilesDir("default_sound_effect");
            String[] split = str.split("/");
            StringBuilder sb = new StringBuilder();
            sb.append(externalFilesDir.getAbsoluteFile());
            sb.append("/");
            sb.append(str.replace("/" + split[split.length - 1], ""));
            File file = new File(sb.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(externalFilesDir.getAbsoluteFile() + "/" + str);
            if (file2.exists()) {
                return file2.getAbsolutePath();
            }
            file2.createNewFile();
            InputStream open = CommonApp.e().getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    fileOutputStream.flush();
                    open.close();
                    fileOutputStream.close();
                    return file2.getAbsolutePath();
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009c A[Catch: Exception -> 0x0098, TRY_LEAVE, TryCatch #2 {Exception -> 0x0098, blocks: (B:47:0x0091, B:40:0x009c), top: B:46:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean d(java.io.File r3, java.lang.String r4) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            java.io.File r1 = r0.getParentFile()
            boolean r1 = r1.exists()
            if (r1 != 0) goto L16
            java.io.File r1 = r0.getParentFile()
            r1.mkdirs()
        L16:
            boolean r1 = r0.exists()
            if (r1 == 0) goto L1f
            r0.delete()
        L1f:
            r0 = 0
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            boolean r3 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            if (r3 != 0) goto L45
            java.lang.String r3 = "content"
            boolean r3 = r4.startsWith(r3)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            if (r3 == 0) goto L45
            android.content.Context r3 = com.six.common.app.CommonApp.e()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            java.io.OutputStream r3 = r3.openOutputStream(r4)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            goto L4a
        L45:
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            r3.<init>(r4)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
        L4a:
            r0 = r3
            r3 = 2048(0x800, float:2.87E-42)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
        L4f:
            int r4 = r2.read(r3)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            if (r4 <= 0) goto L59
            r0.write(r3, r1, r4)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            goto L4f
        L59:
            r0.flush()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            r0.close()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            r2.close()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L8e
            r1 = 1
            if (r0 == 0) goto L6e
            r0.flush()     // Catch: java.lang.Exception -> L6c
            r0.close()     // Catch: java.lang.Exception -> L6c
            goto L6e
        L6c:
            r3 = move-exception
            goto L72
        L6e:
            r2.close()     // Catch: java.lang.Exception -> L6c
            goto L8d
        L72:
            r3.printStackTrace()
            goto L8d
        L76:
            r3 = move-exception
            goto L7d
        L78:
            r3 = move-exception
            r2 = r0
            goto L8f
        L7b:
            r3 = move-exception
            r2 = r0
        L7d:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L88
            r0.flush()     // Catch: java.lang.Exception -> L6c
            r0.close()     // Catch: java.lang.Exception -> L6c
        L88:
            if (r2 == 0) goto L8d
            r2.close()     // Catch: java.lang.Exception -> L6c
        L8d:
            return r1
        L8e:
            r3 = move-exception
        L8f:
            if (r0 == 0) goto L9a
            r0.flush()     // Catch: java.lang.Exception -> L98
            r0.close()     // Catch: java.lang.Exception -> L98
            goto L9a
        L98:
            r4 = move-exception
            goto La0
        L9a:
            if (r2 == 0) goto La3
            r2.close()     // Catch: java.lang.Exception -> L98
            goto La3
        La0:
            r4.printStackTrace()
        La3:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.w_.a.m.e.d(java.io.File, java.lang.String):boolean");
    }

    public static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (file.exists()) {
            return file.isFile() ? g(str) : f(str);
        }
        return false;
    }

    public static boolean f(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = str + str2;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    g(file2.getAbsolutePath());
                } else if (file2.isDirectory()) {
                    f(file2.getAbsolutePath());
                }
            }
            if (file.delete()) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str) {
        File file = new File(str);
        return file.exists() && file.isFile() && file.delete();
    }

    public static String h() {
        PackageInfo packageArchiveInfo;
        String str = glide.w_.a.b.a.e;
        return (new File(str).exists() && (packageArchiveInfo = CommonApp.e().getPackageManager().getPackageArchiveInfo(str, 1)) != null && packageArchiveInfo.applicationInfo.packageName.equals(CommonApp.e().getPackageName())) ? packageArchiveInfo.versionName : "";
    }

    public static String i() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (!Build.BRAND.equalsIgnoreCase("vivo") || new File(str).exists()) {
            return str;
        }
        return Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
    }

    public static String j(String str) {
        return TextUtils.isEmpty(str) ? "" : new File(str).getName().split("\\.")[0];
    }

    public static String k(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "." + str.split("\\.")[r2.length - 1];
    }

    public static Uri l(Intent intent, Intent intent2) {
        Uri uri;
        if (intent != null) {
            uri = intent.getData();
            if (uri != null) {
                return uri;
            }
        } else {
            uri = null;
        }
        return intent2 != null ? intent2.getData() : uri;
    }

    public static String m() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str).exists()) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(c.m());
        sb.append(str2);
        sb.append("去水印");
        String sb2 = sb.toString();
        c.f(sb2);
        return sb2;
    }

    public static Uri n(String str) {
        File file = new File(str);
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        try {
            return FileProvider.getUriForFile(CommonApp.e(), CommonApp.e().getPackageName() + ".fileProvider", file);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String o() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str).exists()) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(c.m());
        sb.append(str2);
        sb.append("我的团队反馈");
        String sb2 = sb.toString();
        c.f(sb2);
        return sb2;
    }

    public static String p() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str).exists()) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(c.m());
        sb.append(str2);
        sb.append("易创作品");
        String sb2 = sb.toString();
        c.f(sb2);
        return sb2;
    }

    public static boolean q(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    public static boolean r(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        if (file.length() != 0) {
            return true;
        }
        e(str);
        return false;
    }

    public static boolean s(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        if (((float) file.length()) >= 5120.0f) {
            return true;
        }
        e(str);
        return false;
    }

    public static boolean t(String str) {
        File[] listFiles = new File(str).listFiles(new a());
        return listFiles != null && listFiles.length > 0;
    }

    public static boolean u(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
            String lowerCase = str.toLowerCase();
            String lowerCase2 = str2.toLowerCase();
            String[] split = lowerCase.split("\\.");
            String[] split2 = lowerCase2.split("\\.");
            if (TextUtils.equals(split[split.length - 1], split2[split2.length - 1])) {
                return true;
            }
        }
        return false;
    }

    public static boolean v(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.endsWith(".3gp") || lowerCase.endsWith(".asf") || lowerCase.endsWith(".avi") || lowerCase.endsWith(".m4u") || lowerCase.endsWith(".m4v") || lowerCase.endsWith(".mov") || lowerCase.endsWith(".mp4") || lowerCase.endsWith(".mpe") || lowerCase.endsWith(".mpeg") || lowerCase.endsWith(".mpg") || lowerCase.endsWith(".mpg4");
    }

    public static void w() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str).exists()) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(c.l());
        sb.append(str2);
        sb.append("我的作品");
        String sb2 = sb.toString();
        c.f(p());
        File[] listFiles = new File(sb2).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                String absolutePath = file.getAbsolutePath();
                String q = c.q(absolutePath);
                glide.w_.a.m.a.b("ddd", "fileName:" + q);
                String str3 = p() + File.separator + q;
                if (A(absolutePath, str3)) {
                    e(absolutePath);
                } else {
                    e(str3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc A[Catch: IOException -> 0x00b8, TryCatch #3 {IOException -> 0x00b8, blocks: (B:80:0x00b4, B:67:0x00bc, B:69:0x00c1, B:71:0x00c6), top: B:79:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1 A[Catch: IOException -> 0x00b8, TryCatch #3 {IOException -> 0x00b8, blocks: (B:80:0x00b4, B:67:0x00bc, B:69:0x00c1, B:71:0x00c6), top: B:79:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6 A[Catch: IOException -> 0x00b8, TRY_LEAVE, TryCatch #3 {IOException -> 0x00b8, blocks: (B:80:0x00b4, B:67:0x00bc, B:69:0x00c1, B:71:0x00c6), top: B:79:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean x(java.io.File r19, java.io.File r20) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.w_.a.m.e.x(java.io.File, java.io.File):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e A[Catch: IOException -> 0x0082, TRY_ENTER, TryCatch #8 {IOException -> 0x0082, blocks: (B:23:0x0042, B:25:0x0047, B:26:0x004a, B:28:0x004f, B:37:0x007e, B:39:0x0086, B:41:0x008b, B:43:0x0090), top: B:9:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[Catch: IOException -> 0x0082, TryCatch #8 {IOException -> 0x0082, blocks: (B:23:0x0042, B:25:0x0047, B:26:0x004a, B:28:0x004f, B:37:0x007e, B:39:0x0086, B:41:0x008b, B:43:0x0090), top: B:9:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008b A[Catch: IOException -> 0x0082, TryCatch #8 {IOException -> 0x0082, blocks: (B:23:0x0042, B:25:0x0047, B:26:0x004a, B:28:0x004f, B:37:0x007e, B:39:0x0086, B:41:0x008b, B:43:0x0090), top: B:9:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090 A[Catch: IOException -> 0x0082, TRY_LEAVE, TryCatch #8 {IOException -> 0x0082, blocks: (B:23:0x0042, B:25:0x0047, B:26:0x004a, B:28:0x004f, B:37:0x007e, B:39:0x0086, B:41:0x008b, B:43:0x0090), top: B:9:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3 A[Catch: IOException -> 0x009f, TryCatch #9 {IOException -> 0x009f, blocks: (B:61:0x009b, B:50:0x00a3, B:52:0x00a8, B:54:0x00ad), top: B:60:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a8 A[Catch: IOException -> 0x009f, TryCatch #9 {IOException -> 0x009f, blocks: (B:61:0x009b, B:50:0x00a3, B:52:0x00a8, B:54:0x00ad), top: B:60:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad A[Catch: IOException -> 0x009f, TRY_LEAVE, TryCatch #9 {IOException -> 0x009f, blocks: (B:61:0x009b, B:50:0x00a3, B:52:0x00a8, B:54:0x00ad), top: B:60:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void y(java.io.File r6, java.io.File r7) {
        /*
            java.io.File r0 = r7.getParentFile()
            boolean r0 = r0.exists()
            if (r0 != 0) goto L11
            java.io.File r0 = r7.getParentFile()
            r0.mkdirs()
        L11:
            boolean r0 = r7.exists()
            if (r0 == 0) goto L18
            return
        L18:
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L70 java.io.IOException -> L75
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L70 java.io.IOException -> L75
            java.nio.channels.FileChannel r6 = r1.getChannel()     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L6a
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L61
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L61
            java.nio.channels.FileChannel r0 = r2.getChannel()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L59
            r7 = 16384(0x4000, float:2.2959E-41)
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.allocate(r7)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L59
        L31:
            int r3 = r6.read(r7)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L59
            r4 = -1
            if (r3 == r4) goto L42
            r7.flip()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L59
            r0.write(r7)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L59
            r7.clear()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L59
            goto L31
        L42:
            r1.close()     // Catch: java.io.IOException -> L82
            if (r6 == 0) goto L4a
            r6.close()     // Catch: java.io.IOException -> L82
        L4a:
            r2.close()     // Catch: java.io.IOException -> L82
            if (r0 == 0) goto L97
            r0.close()     // Catch: java.io.IOException -> L82
            goto L97
        L54:
            r7 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L99
        L59:
            r7 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L79
        L5e:
            r7 = move-exception
            r2 = r0
            goto L67
        L61:
            r7 = move-exception
            r2 = r0
            goto L6d
        L64:
            r7 = move-exception
            r6 = r0
            r2 = r6
        L67:
            r0 = r1
            r1 = r2
            goto L99
        L6a:
            r7 = move-exception
            r6 = r0
            r2 = r6
        L6d:
            r0 = r1
            r1 = r2
            goto L79
        L70:
            r7 = move-exception
            r6 = r0
            r1 = r6
            r2 = r1
            goto L99
        L75:
            r7 = move-exception
            r6 = r0
            r1 = r6
            r2 = r1
        L79:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto L84
            r0.close()     // Catch: java.io.IOException -> L82
            goto L84
        L82:
            r6 = move-exception
            goto L94
        L84:
            if (r6 == 0) goto L89
            r6.close()     // Catch: java.io.IOException -> L82
        L89:
            if (r2 == 0) goto L8e
            r2.close()     // Catch: java.io.IOException -> L82
        L8e:
            if (r1 == 0) goto L97
            r1.close()     // Catch: java.io.IOException -> L82
            goto L97
        L94:
            r6.printStackTrace()
        L97:
            return
        L98:
            r7 = move-exception
        L99:
            if (r0 == 0) goto La1
            r0.close()     // Catch: java.io.IOException -> L9f
            goto La1
        L9f:
            r6 = move-exception
            goto Lb1
        La1:
            if (r6 == 0) goto La6
            r6.close()     // Catch: java.io.IOException -> L9f
        La6:
            if (r2 == 0) goto Lab
            r2.close()     // Catch: java.io.IOException -> L9f
        Lab:
            if (r1 == 0) goto Lb4
            r1.close()     // Catch: java.io.IOException -> L9f
            goto Lb4
        Lb1:
            r6.printStackTrace()
        Lb4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.w_.a.m.e.y(java.io.File, java.io.File):void");
    }

    public static String z(String str) {
        File file = new File(str);
        if (!file.exists() || file.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = str.startsWith("content") ? CommonApp.e().getContentResolver().openInputStream(Uri.parse(str)) : new FileInputStream(file);
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        sb.append(new String(bArr, 0, read));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return sb.toString();
    }
}
