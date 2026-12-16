package android.util;

import java.io.PrintWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface Dumpable {
    void dump(PrintWriter printWriter, String[] strArr);

    default String getDumpableName() {
        return getClass().getName();
    }
}
