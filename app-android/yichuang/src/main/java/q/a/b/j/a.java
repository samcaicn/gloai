package q.a.b.j;

import org.greenrobot.greendao.DaoException;

/* compiled from: AbstractQuery.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class a<T> {
    public final q.a.b.a<T, ?> a;
    public final q.a.b.e<T> b;
    public final String c;
    public final String[] d;
    public final Thread e = Thread.currentThread();

    public a(q.a.b.a<T, ?> aVar, String str, String[] strArr) {
        this.a = aVar;
        this.b = new q.a.b.e<>(aVar);
        this.c = str;
        this.d = strArr;
    }

    public static String[] b(Object[] objArr) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = objArr[i2];
            if (obj != null) {
                strArr[i2] = obj.toString();
            } else {
                strArr[i2] = null;
            }
        }
        return strArr;
    }

    public void a() {
        if (Thread.currentThread() != this.e) {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
    }
}
