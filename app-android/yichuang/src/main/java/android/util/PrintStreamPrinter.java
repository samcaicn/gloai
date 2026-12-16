package android.util;

import java.io.PrintStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class PrintStreamPrinter implements Printer {
    private final PrintStream mPS;

    public PrintStreamPrinter(PrintStream pw) {
        this.mPS = pw;
    }

    @Override // android.util.Printer
    public void println(String x) {
        this.mPS.println(x);
    }
}
