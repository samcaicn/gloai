package com.baidu.tiny.yu.Vb;

import android.os.Build;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class a {
    private static final String[] a;
    public static final String[] b;
    public static final String[] c;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            String[] strArr = Build.SUPPORTED_ABIS;
            if (strArr != null) {
                a = new String[strArr.length];
                String[] strArr2 = a;
                System.arraycopy(strArr, 0, strArr2, 0, strArr2.length);
            } else {
                a = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
        } else {
            a = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
        }
        if (Build.VERSION.SDK_INT >= 21) {
            String[] strArr3 = Build.SUPPORTED_32_BIT_ABIS;
            if (strArr3 != null) {
                b = new String[strArr3.length];
                String[] strArr4 = b;
                System.arraycopy(strArr3, 0, strArr4, 0, strArr4.length);
            } else {
                b = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
        } else {
            b = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
        }
        if (Build.VERSION.SDK_INT >= 21) {
            String[] strArr5 = Build.SUPPORTED_64_BIT_ABIS;
            if (strArr5 != null) {
                c = new String[strArr5.length];
                String[] strArr6 = c;
                System.arraycopy(strArr5, 0, strArr6, 0, strArr6.length);
                return;
            }
            c = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            return;
        }
        c = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }
}
