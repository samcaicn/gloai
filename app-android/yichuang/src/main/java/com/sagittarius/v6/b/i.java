package com.sagittarius.v6.b;

import dalvik.system.DexFile;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class i {
    private static final String[] b = null;
    private final j a;

    static {
        a();
    }

    private i() {
        j mVar;
        Class<?> cls = Class.forName(b[0]);
        try {
            mVar = new k(cls);
        } catch (NoSuchMethodException e) {
            try {
                mVar = new l(cls);
            } catch (NoSuchMethodException e2) {
                mVar = new m(cls);
            }
        }
        this.a = mVar;
    }

    private static String a(String str, String str2) {
        byte[] a = com.sagittarius.v6.a.a.a(str);
        StringBuilder sb = new StringBuilder();
        char[] charArray = str2.toCharArray();
        int i = 0;
        for (byte b2 : a) {
            sb.append((char) (b2 ^ charArray[i % charArray.length]));
            i++;
        }
        return sb.toString();
    }

    private static void a() {
        String[] strArr = new String[4];
        b = strArr;
        strArr[0] = a("Fg4UID4ZQQsvJAYKFXgTFxcoNyMaIxElI1YqFDM6FwEM", "roxVW");
        b[1] = a("BAM5BhUdETk=", "tbMnY");
        b[2] = a("MzAUCgIyOAkhGiQ=", "WUlOn");
        b[3] = a("IRgSBSk9HAsIAiUK", "Qyfml");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(ClassLoader classLoader, List list) {
        int i;
        Object obj = s.a(classLoader, b[1]).get(classLoader);
        i iVar = new i();
        Object[] objArr = new Object[list.size()];
        for (int i2 = 0; i2 < objArr.length; i2++) {
            File file = (File) list.get(i2);
            j jVar = iVar.a;
            String path = file.getPath();
            File parentFile = file.getParentFile();
            String name = file.getName();
            StringBuilder sb = new StringBuilder();
            int length = name.length();
            i = h.e;
            sb.append(name.substring(0, length - i));
            sb.append(h.a);
            objArr[i2] = jVar.a(file, DexFile.loadDex(path, new File(parentFile, sb.toString()).getPath(), 0));
        }
        try {
            h.a(obj, b[2], objArr);
        } catch (NoSuchFieldException e) {
            h.a(obj, b[3], objArr);
        }
        h.a(objArr);
    }
}
