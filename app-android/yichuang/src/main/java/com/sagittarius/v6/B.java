package com.sagittarius.v6;

import com.sagittarius.v6.a.a;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class B {
    private static final String[] lllll = null;

    static {
        llIll();
    }

    private static String IlIll(String str, String str2) {
        byte[] a = a.a(str);
        StringBuilder sb = new StringBuilder();
        char[] charArray = str2.toCharArray();
        int i = 0;
        for (byte b : a) {
            sb.append((char) (b ^ charArray[i % charArray.length]));
            i++;
        }
        return sb.toString();
    }

    public static void a1(String str) {
        String format = String.format(lllll[0], AppInfo.DATAPATH, AppInfo.h, str);
        if (new File(format).exists()) {
            System.load(format);
        } else {
            System.loadLibrary(str);
        }
    }

    private static void llIll() {
        lllll = r0;
        String[] strArr = {IlIll("QwVGe38VWQU8OEkaADd/FVgaOg==", "fviUZ")};
    }
}
