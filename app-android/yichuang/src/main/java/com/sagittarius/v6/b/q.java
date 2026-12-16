package com.sagittarius.v6.b;

import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Field;
import java.util.List;
import java.util.ListIterator;
import java.util.zip.ZipFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class q {
    private static final String[] a = null;

    static {
        a();
    }

    private static String a(String str, String str2) {
        byte[] a2 = com.sagittarius.v6.a.a.a(str);
        StringBuilder sb = new StringBuilder();
        char[] charArray = str2.toCharArray();
        int i = 0;
        for (byte b : a2) {
            sb.append((char) (b ^ charArray[i % charArray.length]));
            i++;
        }
        return sb.toString();
    }

    private static void a() {
        String[] strArr = new String[6];
        a = strArr;
        strArr[0] = a("JQwHOw==", "UmsSW");
        a[1] = a("fxEXCA==", "Qurph");
        a[2] = a("PxcrBzAh", "RGJsX");
        a[3] = a("LzI7HwEx", "BtRsd");
        a[4] = a("HDszOxo=", "qaZKi");
        a[5] = a("ABEEDwE=", "mUawr");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(ClassLoader classLoader, List list) {
        int size = list.size();
        Field a2 = s.a(classLoader, a[0]);
        StringBuilder sb = new StringBuilder((String) a2.get(classLoader));
        String[] strArr = new String[size];
        File[] fileArr = new File[size];
        ZipFile[] zipFileArr = new ZipFile[size];
        DexFile[] dexFileArr = new DexFile[size];
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            File file = (File) listIterator.next();
            String absolutePath = file.getAbsolutePath();
            sb.append(':');
            sb.append(absolutePath);
            int previousIndex = listIterator.previousIndex();
            strArr[previousIndex] = absolutePath;
            fileArr[previousIndex] = file;
            zipFileArr[previousIndex] = new ZipFile(file);
            dexFileArr[previousIndex] = DexFile.loadDex(absolutePath, absolutePath + a[1], 0);
        }
        a2.set(classLoader, sb.toString());
        h.a(classLoader, a[2], strArr);
        h.a(classLoader, a[3], fileArr);
        h.a(classLoader, a[4], zipFileArr);
        h.a(classLoader, a[5], dexFileArr);
        h.a(dexFileArr);
    }
}
