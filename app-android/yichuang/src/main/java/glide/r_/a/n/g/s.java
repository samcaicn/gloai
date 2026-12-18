package glide.r_.a.n.g;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.template.db.TemplateEntityDao;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: TemplateManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class s {
    public static volatile s b;
    public int a;

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Comparator<BgBean> {
        public b(s sVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(BgBean bgBean, BgBean bgBean2) {
            long recentlyUsedTime = bgBean.getRecentlyUsedTime();
            long recentlyUsedTime2 = bgBean2.getRecentlyUsedTime();
            if (recentlyUsedTime > recentlyUsedTime2) {
                return -1;
            }
            return recentlyUsedTime == recentlyUsedTime2 ? 0 : 1;
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean>> {
        public c(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Comparator<BgBean.ProductBean> {
        public d(s sVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(BgBean.ProductBean productBean, BgBean.ProductBean productBean2) {
            long recentlyUsedTime = productBean.getRecentlyUsedTime();
            long recentlyUsedTime2 = productBean2.getRecentlyUsedTime();
            if (recentlyUsedTime > recentlyUsedTime2) {
                return -1;
            }
            return recentlyUsedTime == recentlyUsedTime2 ? 0 : 1;
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<BgBean>> {
        public e(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<BgBean>> {
        public f(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<BgBean>> {
        public g(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<BgBean>> {
        public h(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TypeToken<List<BgBean>> {
        public i(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TypeToken<List<BgBean>> {
        public j(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements Comparator<TemplateEntity> {
        public k(s sVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TemplateEntity templateEntity, TemplateEntity templateEntity2) {
            int templateOrder = templateEntity.getTemplateOrder();
            long templateOrder2 = templateEntity2.getTemplateOrder();
            long j = templateOrder;
            if (j > templateOrder2) {
                return 1;
            }
            return j == templateOrder2 ? 0 : -1;
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends TypeToken<List<BgBean>> {
        public l(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends TypeToken<List<BgBean>> {
        public m(s sVar) {
        }
    }

    /* compiled from: TemplateManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface n {
        void a(TemplateEntity templateEntity, BgBean bgBean);
    }

    public static s i() {
        if (b == null) {
            synchronized (s.class) {
                if (b == null) {
                    b = new s();
                }
            }
        }
        return b;
    }

    public static int j(List<TemplateEntity> list, TemplateEntity templateEntity, boolean z) {
        int indexOf = list.indexOf(templateEntity);
        int size = z ? indexOf >= list.size() + (-1) ? 0 : indexOf + 1 : indexOf <= 0 ? list.size() - 1 : indexOf - 1;
        return list.get(size).getIsHide() ? j(list, list.get(size), z) : size;
    }

    public TemplateEntity A(long j2) {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            return (TemplateEntity) q.A(Long.valueOf(j2));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public TemplateEntity B(Long l2) {
        if (l2 == null) {
            return null;
        }
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.p(TemplateEntityDao.Properties.Id.a(l2), new q.a.b.j.h[0]);
            List k2 = I.k();
            if (k2 == null || k2.size() <= 0) {
                return null;
            }
            return (TemplateEntity) k2.get(0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public TemplateEntity C(String str, long j2) {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.p(TemplateEntityDao.Properties.ServiceId.a(Long.valueOf(j2)), new q.a.b.j.h[0]);
            List k2 = I.k();
            if (k2 == null || k2.size() <= 0) {
                return null;
            }
            return (TemplateEntity) k2.get(0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public TemplateEntity D(Long l2) {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.p(TemplateEntityDao.Properties.ServiceId.a(l2), new q.a.b.j.h[0]);
            List k2 = I.k();
            if (k2 == null || k2.size() <= 0) {
                return null;
            }
            return (TemplateEntity) k2.get(0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void E() {
        TemplateEntity w = w();
        if (glide.w_.a.m.i.a("is_shoot_change_theme") || w == null || w.getIsShootScene()) {
            return;
        }
        glide.w_.a.m.i.j("is_shoot_change_theme", true);
        String str = w.getId() + "-" + glide.w_.a.m.i.d("template_quit_sel_bg_index", 0);
        glide.w_.a.m.a.b("aaae", "zbThemeInfo：" + str);
        glide.w_.a.m.i.m("shoot_change_theme_zb_theme", str);
    }

    public TemplateEntity F(BgBean bgBean) {
        try {
            TemplateEntity B = B(Long.valueOf(bgBean.getThemeId()));
            List list = (List) new Gson().fromJson(B.getBgBeanJson(), new l(this).getType());
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (((BgBean) list.get(i2)).getCreteTime() == bgBean.getCreteTime() && ((BgBean) list.get(i2)).getBgName().equals(bgBean.getBgName()) && ((BgBean) list.get(i2)).getBgPath().equals(bgBean.getBgPath())) {
                    list.set(i2, bgBean);
                    B.setBgBeanJson(glide.w_.a.m.f.a(list));
                    glide.r_.a.n.g.d.b().a().q().L(B);
                    glide.w_.a.m.a.b("aaae", "upDateBgBean完成_bgBean.getBgName()" + bgBean.getBgName());
                    return B;
                }
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void G(BgBean.ProductBean productBean) {
        boolean isSel = productBean.isSel();
        try {
            for (TemplateEntity templateEntity : m()) {
                List<BgBean> list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new m(this).getType());
                for (BgBean bgBean : list) {
                    if (bgBean.getProductBeanList().size() > 0) {
                        for (int i2 = 0; i2 < bgBean.getProductBeanList().size(); i2++) {
                            if (bgBean.getProductBeanList().get(i2).getName().equals(productBean.getName()) && bgBean.getProductBeanList().get(i2).getCreteTime() == productBean.getCreteTime() && bgBean.getProductBeanList().get(i2).getForegroundThumbnailUrl().equals(productBean.getForegroundThumbnailUrl())) {
                                bgBean.getProductBeanList().set(i2, productBean);
                                templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list));
                                glide.r_.a.n.g.d.b().a().q().L(templateEntity);
                            } else if (isSel) {
                                bgBean.getProductBeanList().get(i2).setSel(false);
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void H(TemplateEntity templateEntity) {
        try {
            glide.w_.a.m.a.b("aacc", "update_getTemplateName:" + templateEntity.getTemplateName());
            glide.w_.a.m.a.b("aacc", "update_getTemplateIsSel:" + templateEntity.getTemplateIsSel());
            glide.r_.a.n.g.d.b().a().q().L(templateEntity);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public TemplateEntity I(TemplateEntity templateEntity, int i2, String str) {
        if (templateEntity == null) {
            return null;
        }
        TemplateEntity B = i().B(templateEntity.getId());
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new e(this).getType());
        if (list.size() > i2) {
            ((BgBean) list.get(i2)).setTierRelation(str);
            B.setBgBeanJson(glide.w_.a.m.f.a(list));
            i().H(B);
        }
        return B;
    }

    public void a(TemplateEntity templateEntity, int i2, PendantCustomEntity pendantCustomEntity, n nVar) {
        if (templateEntity == null) {
            nVar.a(null, null);
            return;
        }
        if (TextUtils.isEmpty(pendantCustomEntity.getTier())) {
            nVar.a(null, null);
            return;
        }
        TemplateEntity B = i().B(templateEntity.getId());
        BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(pendantCustomEntity), BgBean.RelevancePendantBean.class);
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new f(this).getType());
        if (list.size() > i2) {
            BgBean bgBean = (BgBean) list.get(i2);
            List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
            if (relevancePendantBeanList.contains(relevancePendantBean)) {
                return;
            }
            relevancePendantBeanList.add(relevancePendantBean);
            glide.w_.a.m.a.b("aacc", "relevancePendantBeanList.size():" + relevancePendantBeanList.size());
            B.setBgBeanJson(glide.w_.a.m.f.a(list));
            nVar.a(B, bgBean);
            i().H(B);
        }
    }

    public void b(TemplateEntity templateEntity, int i2, String str, PendantCustomEntity pendantCustomEntity, n nVar, boolean z) {
        if (templateEntity == null) {
            nVar.a(null, null);
            return;
        }
        if (TextUtils.isEmpty(pendantCustomEntity.getTier())) {
            nVar.a(null, null);
            return;
        }
        TemplateEntity B = i().B(templateEntity.getId());
        BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(pendantCustomEntity), BgBean.RelevancePendantBean.class);
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new g(this).getType());
        BgBean bgBean = (BgBean) list.get(i2);
        if (!TextUtils.isEmpty(str)) {
            bgBean.setTierRelation(str);
        }
        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
        if (relevancePendantBeanList.contains(relevancePendantBean)) {
            return;
        }
        if (z) {
            relevancePendantBeanList.add(0, relevancePendantBean);
        } else {
            relevancePendantBeanList.add(relevancePendantBean);
        }
        glide.w_.a.m.a.b("aacc", "relevancePendantBeanList.size():" + relevancePendantBeanList.size());
        bgBean.setPendantTierShowHideInfo(glide.r_.a.n.d.r(bgBean.getPendantTierShowHideInfo(), pendantCustomEntity.getTier(), true));
        B.setBgBeanJson(glide.w_.a.m.f.a(list));
        nVar.a(B, bgBean);
        i().H(B);
    }

    public String c(int i2) {
        boolean z;
        int i3 = i2 + 1;
        String str = "新建场景组" + i3;
        Iterator<TemplateEntity> it = i().m().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (TextUtils.equals(str, it.next().getTemplateName())) {
                z = true;
                break;
            }
        }
        return z ? c(i3 + 1) : str;
    }

    public void d() {
        glide.w_.a.m.a.b("aaae", "clearZbThemeInfo：");
        glide.w_.a.m.i.m("shoot_change_theme_zb_theme", "");
        glide.w_.a.m.i.j("is_shoot_change_theme", false);
    }

    public synchronized long e() {
        int i2 = this.a;
        if (i2 > 0) {
            return i2;
        }
        try {
            q.a.b.j.f I = glide.r_.a.n.g.d.b().a().q().I();
            I.l(new q.a.b.f[]{TemplateEntityDao.Properties.TemplateOrder});
            for (TemplateEntity templateEntity : I.k()) {
                if (!TextUtils.isEmpty(templateEntity.getBgBeanJson()) && templateEntity.getServiceId() <= 100000) {
                    this.a++;
                }
            }
            glide.w_.a.m.a.b("aaae", "count_templateEntityCount:" + this.a);
            return this.a;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public void f(TemplateEntity templateEntity, int i2, PendantCustomEntity pendantCustomEntity, n nVar) {
        if (templateEntity == null) {
            nVar.a(null, null);
            return;
        }
        if (TextUtils.isEmpty(pendantCustomEntity.getTier())) {
            nVar.a(null, null);
            return;
        }
        TemplateEntity B = i().B(templateEntity.getId());
        BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(pendantCustomEntity), BgBean.RelevancePendantBean.class);
        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new h(this).getType());
        BgBean bgBean = (BgBean) list.get(i2);
        pendantCustomEntity.getTier();
        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
        relevancePendantBeanList.remove(relevancePendantBean);
        glide.r_.a.n.c.r(relevancePendantBeanList);
        bgBean.setRelevancePendantBeanList(relevancePendantBeanList);
        B.setBgBeanJson(glide.w_.a.m.f.a(list));
        nVar.a(B, bgBean);
        i().H(B);
    }

    public void g(TemplateEntity templateEntity) {
        try {
            glide.r_.a.n.g.d.b().a().q().g(templateEntity);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void h(List<TemplateEntity> list) {
        try {
            glide.r_.a.n.g.d.b().a().q().k(list);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void k(TemplateEntity templateEntity) {
        try {
            glide.r_.a.n.g.d.b().a().q().w(templateEntity);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public synchronized void l(List<TemplateEntity> list) {
        try {
            glide.r_.a.n.g.d.b().a().q().x(list);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x011c, code lost:
    
        y();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.List<com.luxin.yichuang.template.db.entity.TemplateEntity> m() {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.n.g.s.m():java.util.List");
    }

    public List<TemplateEntity> n(boolean z) {
        try {
            List<TemplateEntity> m2 = m();
            ArrayList arrayList = new ArrayList();
            for (TemplateEntity templateEntity : m2) {
                if (z) {
                    if (templateEntity.getIsShootScene()) {
                        arrayList.add(templateEntity);
                    }
                } else if (!templateEntity.getIsShootScene()) {
                    arrayList.add(templateEntity);
                }
            }
            return arrayList;
        } catch (Exception e2) {
            e2.printStackTrace();
            return new ArrayList();
        }
    }

    public synchronized List<TemplateEntity> o() {
        List<TemplateEntity> list;
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.l(new q.a.b.f[]{TemplateEntityDao.Properties.TemplateOrder});
            list = I.k();
        } catch (Exception e2) {
            e2.printStackTrace();
            list = null;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        return list;
    }

    public int p(String str) {
        int i2 = 0;
        for (TemplateEntity templateEntity : m()) {
            if (!TextUtils.equals(templateEntity.getTemplateName(), str) && templateEntity.getServiceId() <= 100000) {
                i2 += ((List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new i(this).getType())).size();
            }
        }
        return i2;
    }

    public int q() {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.p(TemplateEntityDao.Properties.ServiceId.a(99999), new q.a.b.j.h[0]);
            List k2 = I.k();
            if (k2 == null || k2.size() <= 0) {
                return 0;
            }
            return k2.size();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public TemplateEntity r() {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.p(TemplateEntityDao.Properties.TemplateIsDefault.a(Boolean.TRUE), new q.a.b.j.h[0]);
            List k2 = I.k();
            if (k2 == null || k2.size() <= 0) {
                return null;
            }
            return (TemplateEntity) k2.get(0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public TemplateEntity s(long j2, boolean z) {
        k kVar = new k(this);
        List<TemplateEntity> m2 = m();
        Collections.sort(m2, kVar);
        TemplateEntity templateEntity = null;
        for (TemplateEntity templateEntity2 : m2) {
            if (templateEntity2.getId().longValue() == j2) {
                templateEntity = templateEntity2;
            }
        }
        return templateEntity == null ? templateEntity : m2.get(j(m2, templateEntity, z));
    }

    public List<BgBean> t() {
        ArrayList arrayList = new ArrayList();
        for (TemplateEntity templateEntity : m()) {
            for (BgBean bgBean : (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new a(this).getType())) {
                if (bgBean.getRecentlyUsedTime() != -1) {
                    bgBean.setThemeId(templateEntity.getId().longValue());
                    bgBean.setThemeName(templateEntity.getTemplateName());
                    arrayList.add(bgBean);
                }
            }
        }
        Collections.sort(arrayList, new b(this));
        if (arrayList.size() > 10) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size <= 9) {
                    break;
                }
                BgBean bgBean2 = (BgBean) arrayList.get(size);
                bgBean2.setRecentlyUsedTime(-1L);
                i().F(bgBean2);
                arrayList.remove(size);
            }
        }
        return arrayList;
    }

    public List<BgBean.ProductBean> u() {
        ArrayList arrayList = new ArrayList();
        Iterator<TemplateEntity> it = m().iterator();
        while (it.hasNext()) {
            for (BgBean bgBean : (List) new Gson().fromJson(it.next().getBgBeanJson(), new c(this).getType())) {
                if (bgBean.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                        if (productBean.getRecentlyUsedTime() != -1) {
                            arrayList.add(productBean);
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList, new d(this));
        if (arrayList.size() > 10) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size <= 9) {
                    break;
                }
                BgBean.ProductBean productBean2 = (BgBean.ProductBean) arrayList.get(size);
                productBean2.setRecentlyUsedTime(-1L);
                G(productBean2);
                arrayList.remove(size);
            }
        }
        return arrayList;
    }

    public List<TemplateEntity> v() {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            q.a.b.f fVar = TemplateEntityDao.Properties.RecentlyUsedTime;
            I.p(fVar.b(-1), new q.a.b.j.h[0]);
            I.n(new q.a.b.f[]{fVar});
            List<TemplateEntity> k2 = I.k();
            if (k2 != null && k2.size() > 0) {
                for (int size = k2.size() - 1; size > 9; size--) {
                    k2.get(size).setRecentlyUsedTime(-1L);
                    H(k2.get(size));
                    k2.remove(size);
                }
            }
            return k2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public TemplateEntity w() {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.p(TemplateEntityDao.Properties.TemplateIsSel.a(Boolean.TRUE), new q.a.b.j.h[0]);
            List k2 = I.k();
            if (k2 == null || k2.size() <= 0) {
                return null;
            }
            return (TemplateEntity) k2.get(0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public List<TemplateEntity> x() {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.p(TemplateEntityDao.Properties.TemplateIsSel.a(Boolean.TRUE), new q.a.b.j.h[0]);
            List<TemplateEntity> k2 = I.k();
            return (k2 == null || k2.size() <= 0) ? new ArrayList() : k2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return new ArrayList();
        }
    }

    public TemplateEntity y() {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            int i2 = 0;
            I.p(TemplateEntityDao.Properties.IsShootScene.a(Boolean.TRUE), new q.a.b.j.h[0]);
            List k2 = I.k();
            if (k2 != null && k2.size() > 0) {
                TemplateEntity templateEntity = (TemplateEntity) k2.get(0);
                if (TextUtils.isEmpty(templateEntity.getBgBeanJson())) {
                    templateEntity.setBgBeanJson(glide.w_.a.m.f.a(new ArrayList()));
                }
                return templateEntity;
            }
            q.m();
            q.a.b.j.f I2 = q.I();
            I2.l(new q.a.b.f[]{TemplateEntityDao.Properties.TemplateOrder});
            List<TemplateEntity> k3 = I2.k();
            TemplateEntity templateEntity2 = new TemplateEntity();
            templateEntity2.setCreateTime(System.currentTimeMillis());
            templateEntity2.setUserId(glide.w_.a.b.b.i());
            templateEntity2.setTemplateName("魔拍专用场景组");
            templateEntity2.setIsYanBo(true);
            templateEntity2.setIsShootScene(true);
            templateEntity2.setBgBeanJson(glide.w_.a.m.f.a(new ArrayList()));
            k3.add(templateEntity2);
            while (i2 < k3.size()) {
                int i3 = i2 + 1;
                k3.get(i2).setTemplateOrder(i3);
                i2 = i3;
            }
            i().l(k3);
            return templateEntity2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public TemplateEntity z(long j2) {
        try {
            TemplateEntityDao q = glide.r_.a.n.g.d.b().a().q();
            q.m();
            q.a.b.j.f I = q.I();
            I.p(TemplateEntityDao.Properties.CreateTime.a(Long.valueOf(j2)), new q.a.b.j.h[0]);
            List k2 = I.k();
            if (k2 == null || k2.size() <= 0) {
                return null;
            }
            return (TemplateEntity) k2.get(0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
