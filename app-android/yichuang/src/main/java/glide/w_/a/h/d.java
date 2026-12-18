package glide.w_.a.h;

import com.six.common.photos.PhotoBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Result.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static ArrayList<PhotoBean> f81511a = new ArrayList<>();

    public static int a(PhotoBean photoBean) {
        f81511a.add(photoBean);
        return 0;
    }

    public static void b() {
        Iterator<PhotoBean> iterator2 = f81511a.iterator2();
        while (iterator2.getHasNext()) {
            iterator2.next().f64513i = false;
        }
        f81511a.clear();
    }

    public static int c() {
        return f81511a.size();
    }

    public static List<PhotoBean> d() {
        return f81511a;
    }

    public static String e(PhotoBean photoBean) {
        return String.valueOf(f81511a.indexOf(photoBean) + 1);
    }

    public static boolean f() {
        return f81511a.isEmpty();
    }

    public static void g(PhotoBean photoBean) {
        f81511a.remove(photoBean);
    }
}
