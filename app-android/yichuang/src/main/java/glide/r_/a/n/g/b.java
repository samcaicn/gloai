package glide.r_.a.n.g;

import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.ClockEntityDao;
import com.luxin.yichuang.template.db.entity.ClockEntity;
import java.util.List;

/* compiled from: ClockManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static volatile b a;

    public static b d() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    public int a(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1277552302:
                if (str.equals("电视机时钟")) {
                    c = 0;
                    break;
                }
                break;
            case -820052550:
                if (str.equals("橙色发光时钟")) {
                    c = 1;
                    break;
                }
                break;
            case -561659193:
                if (str.equals("无边框白字")) {
                    c = 2;
                    break;
                }
                break;
            case -561339149:
                if (str.equals("无边框黑字")) {
                    c = 3;
                    break;
                }
                break;
            case 642307021:
                if (str.equals("企鹅时钟")) {
                    c = 4;
                    break;
                }
                break;
            case 729991544:
                if (str.equals("屏显时钟")) {
                    c = 5;
                    break;
                }
                break;
            case 801110349:
                if (str.equals("时尚时钟")) {
                    c = 6;
                    break;
                }
                break;
            case 843998818:
                if (str.equals("橙色时钟")) {
                    c = 7;
                    break;
                }
                break;
            case 982705714:
                if (str.equals("粉色时钟")) {
                    c = '\b';
                    break;
                }
                break;
            case 1190117383:
                if (str.equals("音箱时钟")) {
                    c = '\t';
                    break;
                }
                break;
            case 1831160438:
                if (str.equals("灰色小时钟")) {
                    c = '\n';
                    break;
                }
                break;
            case 1852175990:
                if (str.equals("常规-白色")) {
                    c = 11;
                    break;
                }
                break;
            case 1852223978:
                if (str.equals("常规-粉色")) {
                    c = '\f';
                    break;
                }
                break;
            case 1852290070:
                if (str.equals("常规-蓝色")) {
                    c = '\r';
                    break;
                }
                break;
            case 1852383118:
                if (str.equals("常规-金属")) {
                    c = 14;
                    break;
                }
                break;
            case 1852495631:
                if (str.equals("常规-黄色")) {
                    c = 15;
                    break;
                }
                break;
            case 2047532471:
                if (str.equals("灰黑小时钟")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return R.drawable.bg_clock_d1;
            case 1:
                return R.drawable.bg_clock_g1;
            case 2:
            case 3:
                return 0;
            case 4:
                return R.drawable.bg_clock_b1;
            case 5:
                return R.drawable.bg_clock_c2;
            case 6:
                return R.drawable.bg_clock_f1;
            case 7:
                return R.drawable.bg_clock_a6;
            case '\b':
                return R.drawable.bg_clock_b3;
            case '\t':
                return R.drawable.bg_clock_c1;
            case '\n':
                return R.drawable.bg_clock_b2;
            case 11:
                return R.drawable.bg_clock_a1;
            case '\f':
                return R.drawable.bg_clock_a2;
            case '\r':
                return R.drawable.bg_clock_a3;
            case 14:
                return R.drawable.bg_clock_a4;
            case 15:
                return R.drawable.bg_clock_a5;
            case 16:
                return R.drawable.bg_clock_e1;
            default:
                return R.drawable.bg_clock_a1_ic;
        }
    }

    public int b(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1277552302:
                if (str.equals("电视机时钟")) {
                    c = 0;
                    break;
                }
                break;
            case -820052550:
                if (str.equals("橙色发光时钟")) {
                    c = 1;
                    break;
                }
                break;
            case -561659193:
                if (str.equals("无边框白字")) {
                    c = 2;
                    break;
                }
                break;
            case -561339149:
                if (str.equals("无边框黑字")) {
                    c = 3;
                    break;
                }
                break;
            case 642307021:
                if (str.equals("企鹅时钟")) {
                    c = 4;
                    break;
                }
                break;
            case 729991544:
                if (str.equals("屏显时钟")) {
                    c = 5;
                    break;
                }
                break;
            case 801110349:
                if (str.equals("时尚时钟")) {
                    c = 6;
                    break;
                }
                break;
            case 843998818:
                if (str.equals("橙色时钟")) {
                    c = 7;
                    break;
                }
                break;
            case 982705714:
                if (str.equals("粉色时钟")) {
                    c = '\b';
                    break;
                }
                break;
            case 1190117383:
                if (str.equals("音箱时钟")) {
                    c = '\t';
                    break;
                }
                break;
            case 1831160438:
                if (str.equals("灰色小时钟")) {
                    c = '\n';
                    break;
                }
                break;
            case 1852223978:
                if (str.equals("常规-粉色")) {
                    c = 11;
                    break;
                }
                break;
            case 1852290070:
                if (str.equals("常规-蓝色")) {
                    c = '\f';
                    break;
                }
                break;
            case 1852383118:
                if (str.equals("常规-金属")) {
                    c = '\r';
                    break;
                }
                break;
            case 1852495631:
                if (str.equals("常规-黄色")) {
                    c = 14;
                    break;
                }
                break;
            case 2047532471:
                if (str.equals("灰黑小时钟")) {
                    c = 15;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return R.drawable.bg_clock_d1_ic;
            case 1:
                return R.drawable.bg_clock_g1_ic;
            case 2:
                return R.drawable.bg_clock_white_ic;
            case 3:
                return R.drawable.bg_clock_black_ic;
            case 4:
                return R.drawable.bg_clock_b1_ic;
            case 5:
                return R.drawable.bg_clock_c2_ic;
            case 6:
                return R.drawable.bg_clock_f1_ic;
            case 7:
                return R.drawable.bg_clock_a6_ic;
            case '\b':
                return R.drawable.bg_clock_b3_ic;
            case '\t':
                return R.drawable.bg_clock_c1_ic;
            case '\n':
                return R.drawable.bg_clock_b2_ic;
            case 11:
                return R.drawable.bg_clock_a2_ic;
            case '\f':
                return R.drawable.bg_clock_a3_ic;
            case '\r':
                return R.drawable.bg_clock_a4_ic;
            case 14:
                return R.drawable.bg_clock_a5_ic;
            case 15:
                return R.drawable.bg_clock_e1_ic;
            default:
                return R.drawable.bg_clock_a1_ic;
        }
    }

    public int c(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1277552302:
                if (str.equals("电视机时钟")) {
                    c = 0;
                    break;
                }
                break;
            case -820052550:
                if (str.equals("橙色发光时钟")) {
                    c = 1;
                    break;
                }
                break;
            case -561659193:
                if (str.equals("无边框白字")) {
                    c = 2;
                    break;
                }
                break;
            case 729991544:
                if (str.equals("屏显时钟")) {
                    c = 3;
                    break;
                }
                break;
            case 801110349:
                if (str.equals("时尚时钟")) {
                    c = 4;
                    break;
                }
                break;
            case 843998818:
                if (str.equals("橙色时钟")) {
                    c = 5;
                    break;
                }
                break;
            case 982705714:
                if (str.equals("粉色时钟")) {
                    c = 6;
                    break;
                }
                break;
            case 1190117383:
                if (str.equals("音箱时钟")) {
                    c = 7;
                    break;
                }
                break;
            case 1852175990:
                if (str.equals("常规-白色")) {
                    c = '\b';
                    break;
                }
                break;
            case 1852223978:
                if (str.equals("常规-粉色")) {
                    c = '\t';
                    break;
                }
                break;
            case 1852290070:
                if (str.equals("常规-蓝色")) {
                    c = '\n';
                    break;
                }
                break;
            case 1852383118:
                if (str.equals("常规-金属")) {
                    c = 11;
                    break;
                }
                break;
            case 1852495631:
                if (str.equals("常规-黄色")) {
                    c = '\f';
                    break;
                }
                break;
            case 2047532471:
                if (str.equals("灰黑小时钟")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return 2131099969;
            case '\b':
                return 2131099833;
            case '\t':
                return 2131099835;
            case '\n':
                return 2131099834;
            case 11:
                return 2131099837;
            case '\f':
                return 2131099836;
            case '\r':
                return 2131099969;
            default:
                return 2131099696;
        }
    }

    public void e(ClockEntity clockEntity) {
        try {
            d.b().a().c().w(clockEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void f(List<ClockEntity> list) {
        try {
            d.b().a().c().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        r0.remove(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.luxin.yichuang.template.db.entity.ClockEntity> g() {
        /*
            r6 = this;
            glide.r_.a.n.g.d r0 = glide.r_.a.n.g.d.b()     // Catch: java.lang.Exception -> L52
            glide.r_.a.n.f.b r0 = r0.a()     // Catch: java.lang.Exception -> L52
            com.luxin.yichuang.template.db.ClockEntityDao r0 = r0.c()     // Catch: java.lang.Exception -> L52
            r0.m()     // Catch: java.lang.Exception -> L52
            q.a.b.j.f r0 = r0.I()     // Catch: java.lang.Exception -> L52
            r1 = 1
            q.a.b.f[] r1 = new q.a.b.f[r1]     // Catch: java.lang.Exception -> L52
            r2 = 0
            q.a.b.f r3 = com.luxin.yichuang.template.db.ClockEntityDao.Properties.Px     // Catch: java.lang.Exception -> L52
            r1[r2] = r3     // Catch: java.lang.Exception -> L52
            r0.l(r1)     // Catch: java.lang.Exception -> L52
            java.util.List r0 = r0.k()     // Catch: java.lang.Exception -> L52
            glide.r_.a.n.g.b r1 = d()     // Catch: java.lang.Exception -> L52
            java.lang.String r2 = "共用位置缩放大小"
            com.luxin.yichuang.template.db.entity.ClockEntity r1 = r1.h(r2)     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L51
            if (r1 == 0) goto L51
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L52
        L34:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L52
            if (r3 == 0) goto L51
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L52
            com.luxin.yichuang.template.db.entity.ClockEntity r3 = (com.luxin.yichuang.template.db.entity.ClockEntity) r3     // Catch: java.lang.Exception -> L52
            java.lang.String r4 = r3.getClockName()     // Catch: java.lang.Exception -> L52
            java.lang.String r5 = r1.getClockName()     // Catch: java.lang.Exception -> L52
            boolean r4 = android.text.TextUtils.equals(r4, r5)     // Catch: java.lang.Exception -> L52
            if (r4 == 0) goto L34
            r0.remove(r3)     // Catch: java.lang.Exception -> L52
        L51:
            return r0
        L52:
            r0 = move-exception
            r0.printStackTrace()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.n.g.b.g():java.util.List");
    }

    public ClockEntity h(String str) {
        try {
            q.a.b.j.f I = d.b().a().c().I();
            I.p(ClockEntityDao.Properties.ClockName.a(str), new q.a.b.j.h[0]);
            return (ClockEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void i(ClockEntity clockEntity) {
        try {
            d.b().a().c().L(clockEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
