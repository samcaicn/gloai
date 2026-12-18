package com.mob.tools;

import android.text.TextUtils;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.commons.v;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ResHelper;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    private static final Object a = new Object();
    private static final Object b = new Object();
    private volatile HashSet<String> c = new HashSet<>();
    private File d;
    private int e;

    /* renamed from: f, reason: collision with root package name */
    private String f284f;

    /* renamed from: com.mob.tools.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface InterfaceC0155a {
        void a(String str);

        boolean a(DH.DHResponse dHResponse);
    }

    public a(String str, String str2, int i) {
        this.e = i;
        if (str2 == null) {
            str2 = "null";
        } else if (TextUtils.isDigitsOnly(str2)) {
            str2 = str + str2;
        }
        this.f284f = str2;
        File dataCacheFile = ResHelper.getDataCacheFile(MobSDK.getContextSafely(), str);
        this.d = dataCacheFile;
        if (dataCacheFile.isDirectory()) {
            return;
        }
        this.d.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        synchronized (this.c) {
            this.c.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        synchronized (this.c) {
            if (this.c.contains(str)) {
                return true;
            }
            this.c.add(str);
            return false;
        }
    }

    public void a(String str) {
        a(str, false);
    }

    public void a(String str, boolean z) {
        FileWriter fileWriter;
        String name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String encodeToString = Base64.encodeToString(str.getBytes("utf-8"), 2);
        if (TextUtils.isEmpty(encodeToString)) {
            return;
        }
        synchronized (a) {
            File a2 = a(z);
            BufferedWriter bufferedWriter = null;
            try {
                fileWriter = new FileWriter(a2, true);
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(encodeToString);
                        v.a(bufferedWriter2, fileWriter);
                        name = a2.getName();
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        try {
                            MobLog.getInstance().d(th);
                            v.a(bufferedWriter, fileWriter);
                            name = a2.getName();
                            c(name);
                        } catch (Throwable th2) {
                            v.a(bufferedWriter, fileWriter);
                            c(a2.getName());
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                fileWriter = null;
            }
            c(name);
        }
    }

    private File a(boolean z) {
        File file;
        File[] listFiles = this.d.listFiles();
        int i = 5;
        int i2 = 3;
        char c = 2;
        if (listFiles != null && listFiles.length > 0) {
            int length = listFiles.length;
            int i3 = 0;
            int i4 = 1;
            while (i3 < length) {
                File file2 = listFiles[i3];
                String name = file2.getName();
                if (name.startsWith(this.f284f)) {
                    String[] split = name.split("_");
                    if (!z && split.length == i2) {
                        try {
                            int parseInt = Integer.parseInt(split[c]);
                            if (parseInt < this.e && !b(name)) {
                                File file3 = this.d;
                                Object[] objArr = new Object[i];
                                objArr[0] = this.f284f;
                                objArr[1] = "_";
                                objArr[2] = Integer.valueOf(i4);
                                objArr[3] = "_";
                                objArr[4] = Integer.valueOf(parseInt + 1);
                                File file4 = new File(file3, a(objArr));
                                return file2.renameTo(file4) ? file4 : file2;
                            }
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                        }
                    }
                    if (split.length > 1) {
                        try {
                            if (Integer.parseInt(split[1]) == i4) {
                                i4++;
                            }
                        } catch (Throwable th2) {
                            MobLog.getInstance().d(th2);
                        }
                    }
                }
                i3++;
                i = 5;
                i2 = 3;
                c = 2;
            }
            file = new File(this.d, a(this.f284f, "_", Integer.valueOf(i4), "_", 0));
        } else {
            file = new File(this.d, a(this.f284f, "_", 1, "_", 0));
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
        return file;
    }

    public void a(final InterfaceC0155a interfaceC0155a) {
        if (interfaceC0155a == null) {
            return;
        }
        synchronized (b) {
            final File[] listFiles = this.d.listFiles(new FilenameFilter() { // from class: com.mob.tools.a_.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return !TextUtils.isEmpty(str) && str.startsWith(a.this.f284f);
                }
            });
            if (listFiles != null && listFiles.length > 0) {
                DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().getAppName().getDeviceKey().getODH().request(new DH.DHResponder() { // from class: com.mob.tools.a_.2
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        BufferedReader bufferedReader;
                        for (File file : listFiles) {
                            String name = file.getName();
                            if (!a.this.b(name)) {
                                FileReader fileReader = null;
                                try {
                                    FileReader fileReader2 = new FileReader(file);
                                    try {
                                        bufferedReader = new BufferedReader(fileReader2);
                                        while (true) {
                                            try {
                                                String readLine = bufferedReader.readLine();
                                                if (readLine == null) {
                                                    break;
                                                } else {
                                                    interfaceC0155a.a(new String(Base64.decode(readLine, 2), "utf-8"));
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                fileReader = fileReader2;
                                                try {
                                                    MobLog.getInstance().d(th);
                                                    v.a(bufferedReader, fileReader);
                                                    a.this.c(name);
                                                } catch (Throwable th2) {
                                                    v.a(bufferedReader, fileReader);
                                                    a.this.c(name);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        if (interfaceC0155a.a(dHResponse)) {
                                            MobLog.getInstance().d("[LGSM] D l", new Object[0]);
                                            file.delete();
                                        }
                                        v.a(bufferedReader, fileReader2);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bufferedReader = null;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    bufferedReader = null;
                                }
                                a.this.c(name);
                            }
                        }
                    }
                });
            }
        }
    }

    public void a(long j) {
        synchronized (b) {
            File[] listFiles = this.d.listFiles(new FilenameFilter() { // from class: com.mob.tools.a_.3
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return !TextUtils.isEmpty(str) && str.startsWith(a.this.f284f);
                }
            });
            if (listFiles != null && listFiles.length > 0) {
                long j2 = 0;
                for (File file : listFiles) {
                    j2 += file.length();
                }
                if (j2 >= j) {
                    for (File file2 : listFiles) {
                        file2.delete();
                    }
                }
            }
        }
    }

    private static String a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb.toString();
    }
}
