package WV;

import android.util.Log;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0267Kh {
    public static final Pattern b = Pattern.compile("^[^.]+-([^-,]+?)\\.");
    public static final Pattern c = Pattern.compile("\\.dmp([0-9]*)\\z");
    public static final Pattern d = Pattern.compile("\\.(dmp|forced)([0-9]*)(\\.try([0-9]+))\\z");
    public static final Pattern e = Pattern.compile("\\.(dmp)([0-9]*)(\\.try([0-9]+))\\z");
    public static final Pattern f = Pattern.compile("\\.up([0-9]*)(\\.try([0-9]+))\\z");
    public static final Pattern g = Pattern.compile("\\.forced([0-9]*)(\\.try([0-9]+))\\z");
    public static final Pattern h = Pattern.compile("\\.skipped([0-9]*)(\\.try([0-9]+))\\z");
    public static final Pattern i = Pattern.compile("\\.tmp\\z");
    public static final C0215Ih j = new Object();
    public final File a;

    public C0267Kh(File file) {
        if (file != null) {
            if (file.isDirectory()) {
                this.a = file;
                return;
            }
            throw new IllegalArgumentException(AbstractC1960u.a(file.getAbsolutePath(), " is not a directory."));
        }
        throw new NullPointerException("Specified context cannot be null.");
    }

    public static void b(File file) {
        if (!file.delete()) {
            AbstractC2269yp.a("Unable to delete ", file.getAbsolutePath(), "cr_CrashFileManager");
        }
    }

    public static String d(String str) {
        Matcher matcher = b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static int h(String str) {
        int lastIndexOf = str.lastIndexOf(".try");
        if (lastIndexOf >= 0) {
            String substring = str.substring(lastIndexOf + 4);
            try {
                int nextInt = new Scanner(substring).useDelimiter("[^0-9]+").nextInt();
                if (substring.indexOf(Integer.toString(nextInt)) == 0) {
                    return nextInt;
                }
            } catch (NoSuchElementException unused) {
            }
        }
        return -1;
    }

    public static void i(File file, String str) {
        if (!file.renameTo(new File(file.getPath().replace(".dmp", str).replace(".forced", str)))) {
            Log.w("cr_CrashFileManager", "Failed to rename ".concat(String.valueOf(file)));
            if (!file.delete()) {
                Log.w("cr_CrashFileManager", "Failed to delete ".concat(String.valueOf(file)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final File a(FileDescriptor fileDescriptor, File file, int i2) {
        boolean z;
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        int i3;
        File c2 = c();
        File c3 = c();
        if (!c3.mkdir() && !c3.isDirectory()) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (!z) {
            Log.e("cr_CrashFileManager", "Crash directory doesn't exist");
            return null;
        }
        if (!file.isDirectory() && !file.mkdir()) {
            Log.e("cr_CrashFileManager", "Couldn't create " + file.getAbsolutePath());
            return null;
        }
        if (!file.getCanonicalPath().equals(c2.getCanonicalPath())) {
            File[] g2 = g(d);
            ArrayList arrayList = new ArrayList();
            int length = g2.length;
            int i4 = 0;
            while (i4 < length) {
                File file2 = g2[i4];
                Object obj2 = obj;
                if (file2.getName().startsWith(i2 + "_")) {
                    arrayList.add(file2);
                }
                i4++;
                obj = obj2;
            }
            File file3 = obj;
            if (arrayList.size() >= 10) {
                File file4 = (File) arrayList.get(arrayList.size() - 1);
                if (!file4.delete()) {
                    AbstractC2269yp.a("Couldn't delete old minidump ", file4.getAbsolutePath(), "cr_CrashFileManager");
                }
            } else if (g2.length >= 20) {
                File file5 = g2[g2.length - 1];
                if (!file5.delete()) {
                    AbstractC2269yp.a("Couldn't delete old minidump ", file5.getAbsolutePath(), "cr_CrashFileManager");
                }
            }
            File createTempFile = File.createTempFile("webview_minidump", ".tmp", file);
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileDescriptor);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(createTempFile);
                    try {
                        byte[] bArr = new byte[4096];
                        int read = fileInputStream2.read(bArr);
                        int i5 = read;
                        while (true) {
                            if (read != -1) {
                                if (i5 < 1048576) {
                                    fileOutputStream2.write(bArr, 0, read);
                                    read = fileInputStream2.read(bArr);
                                    i5 += read;
                                } else {
                                    i3 = -1;
                                    break;
                                }
                            } else {
                                i3 = -1;
                                break;
                            }
                        }
                        if (read != i3) {
                            Log.w("cr_CrashFileManager", "Tried to copy a file of size > 1MB, deleting the file and bailing!");
                            if (!createTempFile.delete()) {
                                Log.w("cr_CrashFileManager", "Couldn't delete file " + createTempFile.getAbsolutePath());
                            }
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e2) {
                                Log.w("cr_CrashFileManager", "Couldn't close minidump output stream ", e2);
                            }
                            try {
                                fileInputStream2.close();
                            } catch (IOException e3) {
                                Log.w("cr_CrashFileManager", "Couldn't close minidump input stream ", e3);
                            }
                        } else {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e4) {
                                Log.w("cr_CrashFileManager", "Couldn't close minidump output stream ", e4);
                            }
                            try {
                                fileInputStream2.close();
                            } catch (IOException e5) {
                                Log.w("cr_CrashFileManager", "Couldn't close minidump input stream ", e5);
                            }
                            File file6 = new File(c2, i2 + "_" + String.valueOf(UUID.randomUUID()) + ".dmp.try0");
                            if (createTempFile.renameTo(file6)) {
                                return file6;
                            }
                        }
                        return file3;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e6) {
                                Log.w("cr_CrashFileManager", "Couldn't close minidump output stream ", e6);
                            }
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                Log.w("cr_CrashFileManager", "Couldn't close minidump input stream ", e7);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    fileInputStream = fileInputStream2;
                    fileOutputStream = file3;
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = file3;
                fileInputStream = file3;
            }
        } else {
            throw new RuntimeException("The tmp-dir and the crash dir can't have the same paths.");
        }
    }

    public final File c() {
        return new File(this.a, "Crash Reports");
    }

    public final File[] e() {
        File[] g2 = g(d);
        ArrayList arrayList = new ArrayList();
        for (File file : g2) {
            int h2 = h(file.getName());
            if (h2 < 0) {
                h2 = 0;
            }
            if (h2 < 3) {
                arrayList.add(file);
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    public final HashMap f() {
        File file = new File(this.a, "Crashpad");
        if (file.exists()) {
            File c2 = c();
            if (c2.mkdir() || c2.isDirectory()) {
                String[] strArr = (String[]) J.N.OOO(3, file.getAbsolutePath(), c().getAbsolutePath());
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                    String str = strArr[i2];
                    String str2 = strArr[i2 + 1];
                    if (str.equals("upload_file_minidump")) {
                        hashMap.put(str2, hashMap2);
                        hashMap2 = new HashMap();
                    } else {
                        hashMap2.put(str, str2);
                    }
                }
                return hashMap;
            }
            return null;
        }
        return null;
    }

    public final File[] g(Pattern pattern) {
        C0241Jh c0241Jh;
        File c2 = c();
        if (pattern != null) {
            c0241Jh = new C0241Jh(pattern);
        } else {
            c0241Jh = null;
        }
        File[] listFiles = c2.listFiles(c0241Jh);
        if (listFiles == null) {
            Log.w("cr_CrashFileManager", c2.getAbsolutePath() + " does not exist or is not a directory");
            return new File[0];
        }
        Arrays.sort(listFiles, j);
        return listFiles;
    }
}
