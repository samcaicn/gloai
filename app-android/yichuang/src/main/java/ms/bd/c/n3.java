package ms.bd.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class n3 {
    private static volatile n3 a;
    private int b = 0;
    private Throwable c = null;

    private n3() {
    }

    public static n3 a() {
        if (a == null) {
            synchronized (n3.class) {
                if (a == null) {
                    a = new n3();
                }
            }
        }
        return a;
    }

    public synchronized void b() {
        if (this.c == null) {
            int i = this.b;
            this.b = i + 1;
            if (i >= 30) {
                this.b = 0;
                this.c = new Throwable();
            }
        }
    }

    public synchronized Throwable c() {
        return this.c;
    }
}
