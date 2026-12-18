package glide.r_.a.n.g;

import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.template.db.PendantClassifyEntityDao;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PendantClassifyManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class m {
    public static volatile m a;

    /* compiled from: PendantClassifyManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public a(m mVar) {
        }
    }

    /* compiled from: PendantClassifyManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<Long>> {
        public b(m mVar) {
        }
    }

    /* compiled from: PendantClassifyManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<Long>> {
        public c(m mVar) {
        }
    }

    public static m b() {
        if (a == null) {
            synchronized (m.class) {
                if (a == null) {
                    a = new m();
                }
            }
        }
        return a;
    }

    public void a(PendantClassifyEntity pendantClassifyEntity) {
        try {
            d.b().a().k().g(pendantClassifyEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void c(PendantClassifyEntity pendantClassifyEntity) {
        try {
            d.b().a().k().w(pendantClassifyEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public PendantClassifyEntity d(String str, int i) {
        try {
            PendantClassifyEntityDao k = d.b().a().k();
            k.m();
            q.a.b.j.f I = k.I();
            I.p(PendantClassifyEntityDao.Properties.Type.a(Integer.valueOf(i)), new q.a.b.j.h[0]);
            I.p(PendantClassifyEntityDao.Properties.PendantClassifyName.a(str), new q.a.b.j.h[0]);
            return (PendantClassifyEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PendantClassifyEntity> e() {
        try {
            PendantClassifyEntityDao k = d.b().a().k();
            k.m();
            q.a.b.j.f I = k.I();
            I.l(new q.a.b.f[]{PendantClassifyEntityDao.Properties.OrderTime});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PendantClassifyEntity> f() {
        return g(glide.r_.a.n.d.e ? 1 : 0);
    }

    public List<PendantClassifyEntity> g(int i) {
        try {
            PendantClassifyEntityDao k = d.b().a().k();
            k.m();
            q.a.b.j.f I = k.I();
            I.p(PendantClassifyEntityDao.Properties.Type.a(Integer.valueOf(i)), new q.a.b.j.h[0]);
            I.l(new q.a.b.f[]{PendantClassifyEntityDao.Properties.OrderTime});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Long> h() {
        ArrayList arrayList = new ArrayList();
        if (glide.r_.a.n.d.e) {
            List<BgBean.RelevancePendantBean> list = (List) glide.w_.a.m.f.c().fromJson(u.a().c().getPendantListJson(), new a(this).getType());
            if (list == null) {
                list = new ArrayList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (BgBean.RelevancePendantBean relevancePendantBean : list) {
                arrayList2.add(Long.valueOf(relevancePendantBean.getId()));
                arrayList.add(Long.valueOf(relevancePendantBean.getId()));
            }
            for (PendantClassifyEntity pendantClassifyEntity : b().f()) {
                List list2 = (List) glide.w_.a.m.f.c().fromJson(pendantClassifyEntity.getPendantClassifyListIdsJson(), new b(this).getType());
                if (list2 != null) {
                    boolean z = false;
                    for (int size = list2.size() - 1; size >= 0; size--) {
                        arrayList.remove(list2.get(size));
                        if (!arrayList2.contains(list2.get(size))) {
                            list2.remove(size);
                            z = true;
                        }
                    }
                    if (z) {
                        pendantClassifyEntity.setPendantClassifyListIdsJson(glide.w_.a.m.f.a(list2));
                        b().i(pendantClassifyEntity);
                    }
                }
            }
        } else {
            List<PendantCustomEntity> f2 = n.c().f();
            ArrayList arrayList3 = new ArrayList();
            for (PendantCustomEntity pendantCustomEntity : f2) {
                arrayList3.add(pendantCustomEntity.getId());
                arrayList.add(pendantCustomEntity.getId());
            }
            for (PendantClassifyEntity pendantClassifyEntity2 : b().f()) {
                List list3 = (List) glide.w_.a.m.f.c().fromJson(pendantClassifyEntity2.getPendantClassifyListIdsJson(), new c(this).getType());
                if (list3 != null) {
                    boolean z2 = false;
                    for (int size2 = list3.size() - 1; size2 >= 0; size2--) {
                        arrayList.remove(list3.get(size2));
                        if (!arrayList3.contains(list3.get(size2))) {
                            list3.remove(size2);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        pendantClassifyEntity2.setPendantClassifyListIdsJson(glide.w_.a.m.f.a(list3));
                        b().i(pendantClassifyEntity2);
                    }
                }
            }
        }
        return arrayList;
    }

    public void i(PendantClassifyEntity pendantClassifyEntity) {
        try {
            d.b().a().k().L(pendantClassifyEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
