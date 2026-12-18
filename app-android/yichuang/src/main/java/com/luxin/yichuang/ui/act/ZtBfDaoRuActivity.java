package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ZtMyBfAdapter;
import com.luxin.yichuang.bean.FilePathBean;
import com.luxin.yichuang.pop.ZtDaoRuTypeSelPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.n.g.m;
import glide.r_.a.n.g.n;
import glide.r_.a.n.g.s;
import glide.r_.a.p.c0;
import glide.r_.a.p.z;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfDaoRuActivity extends BaseActivity {
    public ZtMyBfAdapter g;
    public List<FilePathBean> h;
    public String i;
    public String j;
    public long k;
    public long l;
    public String m = "";
    public String n = "";
    public String o = "";
    public String p = "";
    public final List<String> q = new ArrayList();
    public long r;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;
    public Timer s;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements FileFilter {
        public a(ZtBfDaoRuActivity ztBfDaoRuActivity) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends Thread {
        public b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            glide.w_.a.m.e.e(ZtBfDaoRuActivity.this.j);
            ZtBfDaoRuActivity.this.o();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Comparator<FilePathBean> {
        public c(ZtBfDaoRuActivity ztBfDaoRuActivity) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(FilePathBean filePathBean, FilePathBean filePathBean2) {
            long time = filePathBean.getTime();
            long time2 = filePathBean2.getTime();
            if (time > time2) {
                return -1;
            }
            return time == time2 ? 0 : 1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements FileFilter {
        public d(ZtBfDaoRuActivity ztBfDaoRuActivity) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements ZtDaoRuTypeSelPop.a {
        public final /* synthetic */ FilePathBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                e eVar = e.this;
                ZtBfDaoRuActivity.this.Y(this.a, eVar.a);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public e(FilePathBean filePathBean) {
            this.a = filePathBean;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.luxin.yichuang.ui.act.ZtBfDaoRuActivity, android.content.Context, com.six.common.base.BaseActivity] */
        @Override // com.luxin.yichuang.pop.ZtDaoRuTypeSelPop.a
        public void a(int i) {
            if (i == 1) {
                var r1 = ZtBfDaoRuActivity.this;
                r1.l();
                TipPop tipPop = new TipPop(r1);
                tipPop.l0("选择此方式会删除历史场景，您确认要继续此操作吗？");
                tipPop.p0(new a(i));
                tipPop.a0();
                return;
            }
            ZtBfDaoRuActivity.this.Y(i, this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public final /* synthetic */ FilePathBean a;
        public final /* synthetic */ int b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(f fVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends TypeToken<List<BgBean>> {
            public b(f fVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c extends TimerTask {
            public c() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int i = (int) ((((float) ZtBfDaoRuActivity.this.l) / (((float) ZtBfDaoRuActivity.this.k) * 1.0f)) * 100.0f);
                ZtBfDaoRuActivity.this.C("正在复制主题备份压缩包，当前进度：" + i + "%");
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class d extends TimerTask {
            public final /* synthetic */ n.a.a.a.c a;

            public d(n.a.a.a.c cVar) {
                this.a = cVar;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int d = this.a.h().d();
                ZtBfDaoRuActivity.this.C("正在解压主题备份压缩包，当前进度：" + d + "%");
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class e implements Runnable {
            public e() {
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [com.luxin.yichuang.ui.act.ZtBfDaoRuActivity, android.content.Context, com.six.common.base.BaseActivity] */
            @Override // java.lang.Runnable
            public void run() {
                var r1 = ZtBfDaoRuActivity.this;
                r1.l();
                TipPop tipPop = new TipPop(r1);
                tipPop.l0("导出数据的账号跟导入数据的账号不是同一个，导入失败");
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("我知道了");
                tipPop.a0();
                ZtBfDaoRuActivity.this.o();
            }
        }

        /* renamed from: com.luxin.yichuang.ui.act.ZtBfDaoRuActivity$f$f, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0096f extends TimerTask {
            public final /* synthetic */ long a;

            public C0096f(long j) {
                this.a = j;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                glide.w_.a.m.a.b("aaae", "yetCopyFileSize:" + ZtBfDaoRuActivity.this.r);
                glide.w_.a.m.a.b("aaae", "copyFileLength:" + this.a);
                int i = (int) ((((float) ZtBfDaoRuActivity.this.r) / (((float) this.a) * 1.0f)) * 100.0f);
                ZtBfDaoRuActivity.this.C("正在同步备份数据，当前进度：" + i + "%");
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class g extends TypeToken<List<PendantCustomEntity>> {
            public g(f fVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class h extends TypeToken<List<PendantClassifyEntity>> {
            public h(f fVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class i extends TypeToken<List<Long>> {
            public i(f fVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class j extends TypeToken<List<Long>> {
            public j(f fVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class k extends TypeToken<List<TemplateEntity>> {
            public k(f fVar) {
            }
        }

        public f(FilePathBean filePathBean, int i2) {
            this.a = filePathBean;
            this.b = i2;
        }

        @Override // java.lang.Runnable
        @RequiresApi(api = 24)
        public void run() {
            File file;
            int i2;
            HashMap hashMap;
            List<PendantClassifyEntity> list;
            Iterator it;
            boolean z;
            PendantCustomEntity h2;
            try {
                List<TemplateEntity> o = s.i().o();
                List<PendantCustomEntity> f2 = n.c().f();
                glide.w_.a.m.e.e(ZtBfDaoRuActivity.this.j);
                String str = ZtBfDaoRuActivity.this.j + "/bf.zip";
                String str2 = ZtBfDaoRuActivity.this.j + "/bf";
                ZtBfDaoRuActivity.this.C("正在复制主题备份压缩包，当前进度：0%");
                ZtBfDaoRuActivity.this.X();
                ZtBfDaoRuActivity.this.s = new Timer();
                ZtBfDaoRuActivity.this.s.schedule(new c(), 0L, 1000L);
                ZtBfDaoRuActivity.this.c0(this.a.getFile(), new File(str));
                glide.w_.a.m.b.f("复制压缩包成功");
                ZtBfDaoRuActivity.this.X();
                long length = new File(str).length();
                ZtBfDaoRuActivity.this.C("正在解压主题备份压缩包，当前进度：0%");
                glide.w_.a.m.c.f(str2);
                n.a.a.a.c cVar = new n.a.a.a.c(str);
                cVar.j("UTF-8");
                cVar.k(c0.c());
                ZtBfDaoRuActivity.this.s = new Timer();
                ZtBfDaoRuActivity.this.s.schedule(new d(cVar), 0L, 1000L);
                cVar.f(str2);
                ZtBfDaoRuActivity.this.X();
                glide.w_.a.m.e.e(str);
                glide.w_.a.m.b.f("解压完成");
                File[] listFiles = new File(str2).listFiles();
                Long l = null;
                if (listFiles != null) {
                    int length2 = listFiles.length;
                    for (int i3 = 0; i3 < length2; i3++) {
                        file = listFiles[i3];
                        if (file.isDirectory()) {
                            ZtBfDaoRuActivity.this.i = file.getName();
                            break;
                        }
                    }
                }
                file = null;
                if (file == null) {
                    glide.w_.a.m.e.e(ZtBfDaoRuActivity.this.j);
                    glide.w_.a.m.b.f("导入失败~");
                    return;
                }
                ZtBfDaoRuActivity.this.a0(file);
                if (!TextUtils.isEmpty(ZtBfDaoRuActivity.this.p) && !TextUtils.equals(ZtBfDaoRuActivity.this.p, glide.w_.a.b.b.i())) {
                    glide.w_.a.m.e.e(ZtBfDaoRuActivity.this.j);
                    ZtBfDaoRuActivity.this.runOnUiThread(new e());
                    return;
                }
                ZtBfDaoRuActivity.this.C("正在同步备份数据，当前进度：0%");
                ZtBfDaoRuActivity.this.s = new Timer();
                ZtBfDaoRuActivity.this.s.schedule(new C0096f(length), 0L, 1000L);
                ZtBfDaoRuActivity.this.f0(file);
                glide.w_.a.m.a.b("aaae", "获取到账号信息为：" + ZtBfDaoRuActivity.this.p);
                HashMap hashMap2 = new HashMap();
                if (!TextUtils.isEmpty(ZtBfDaoRuActivity.this.n)) {
                    if (ZtBfDaoRuActivity.this.n.contains("com.weiyuchen.livebox")) {
                        ZtBfDaoRuActivity ztBfDaoRuActivity = ZtBfDaoRuActivity.this;
                        ztBfDaoRuActivity.n = ztBfDaoRuActivity.n.replace("com.weiyuchen.livebox", ZtBfDaoRuActivity.this.getPackageName());
                    }
                    List<PendantCustomEntity> list2 = (List) glide.w_.a.m.f.c().fromJson(ZtBfDaoRuActivity.this.n, new g(this).getType());
                    ArrayList<PendantCustomEntity> arrayList = new ArrayList();
                    for (PendantCustomEntity pendantCustomEntity : list2) {
                        if (!arrayList.contains(pendantCustomEntity)) {
                            arrayList.add(pendantCustomEntity);
                        }
                    }
                    int size = n.c().f().size();
                    for (PendantCustomEntity pendantCustomEntity2 : arrayList) {
                        if (this.b != 2 || (h2 = n.c().h(pendantCustomEntity2.getCreateTime())) == null) {
                            size++;
                            long longValue = pendantCustomEntity2.getId().longValue();
                            pendantCustomEntity2.setId(l);
                            pendantCustomEntity2.setPendantOrder(size);
                            n.c().d(pendantCustomEntity2);
                            HashMap hashMap3 = hashMap2;
                            pendantCustomEntity2.setServiceId(0L);
                            n.c().d(pendantCustomEntity2);
                            hashMap3.put(Long.valueOf(longValue), pendantCustomEntity2.getId());
                            glide.w_.a.m.a.b("aaae", "导入挂件：" + pendantCustomEntity2.getPendantName() + ",原有ID：" + longValue + ",现有ID:" + pendantCustomEntity2.getId());
                            hashMap2 = hashMap3;
                            l = null;
                        } else if (new File(h2.getPendantBgPath()).length() == new File(pendantCustomEntity2.getPendantBgPath()).length()) {
                            glide.w_.a.m.a.b("aaae", "数据库已经有相同的挂件：" + pendantCustomEntity2.getPendantName());
                            hashMap2.put(pendantCustomEntity2.getId(), h2.getId());
                        }
                    }
                }
                HashMap hashMap4 = hashMap2;
                List<PendantClassifyEntity> e2 = m.b().e();
                int i4 = 1;
                if (this.b == 1) {
                    Iterator<PendantClassifyEntity> it2 = e2.iterator();
                    while (it2.hasNext()) {
                        m.b().a(it2.next());
                    }
                    e2.clear();
                }
                if (!TextUtils.isEmpty(ZtBfDaoRuActivity.this.o)) {
                    Iterator it3 = ((List) glide.w_.a.m.f.c().fromJson(ZtBfDaoRuActivity.this.o, new h(this).getType())).iterator();
                    int i5 = 0;
                    while (it3.hasNext()) {
                        PendantClassifyEntity pendantClassifyEntity = (PendantClassifyEntity) it3.next();
                        i5++;
                        Gson c2 = glide.w_.a.m.f.c();
                        List list3 = (List) c2.fromJson(pendantClassifyEntity.getPendantClassifyListIdsJson(), new i(this).getType());
                        if (list3 == null) {
                            list3 = new ArrayList();
                        }
                        ArrayList<Long> arrayList2 = new ArrayList();
                        Iterator it4 = list3.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add((Long) hashMap4.get((Long) it4.next()));
                        }
                        PendantClassifyEntity b0 = ZtBfDaoRuActivity.this.b0(e2, pendantClassifyEntity.getPendantClassifyName());
                        if (b0 != null) {
                            List list4 = (List) c2.fromJson(b0.getPendantClassifyListIdsJson(), new j(this).getType());
                            if (list4 == null) {
                                list4 = new ArrayList();
                            }
                            for (Long l2 : arrayList2) {
                                Iterator it5 = list4.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        if (l2.longValue() == ((Long) it5.next()).longValue()) {
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        z = false;
                                        break;
                                    }
                                }
                                if (!z) {
                                    list4.add(l2);
                                }
                            }
                            b0.setPendantClassifyListIdsJson(glide.w_.a.m.f.a(list4));
                            m.b().i(b0);
                            list = e2;
                            it = it3;
                        } else {
                            pendantClassifyEntity.setId(null);
                            pendantClassifyEntity.setPendantClassifyListIdsJson(glide.w_.a.m.f.a(arrayList2));
                            list = e2;
                            it = it3;
                            pendantClassifyEntity.setOrderTime(System.currentTimeMillis() + i5);
                            m.b().c(pendantClassifyEntity);
                        }
                        e2 = list;
                        it3 = it;
                    }
                }
                if (!TextUtils.isEmpty(ZtBfDaoRuActivity.this.m)) {
                    if (ZtBfDaoRuActivity.this.m.contains("com.weiyuchen.livebox")) {
                        ZtBfDaoRuActivity ztBfDaoRuActivity2 = ZtBfDaoRuActivity.this;
                        ztBfDaoRuActivity2.m = ztBfDaoRuActivity2.m.replace("com.weiyuchen.livebox", ZtBfDaoRuActivity.this.getPackageName());
                    }
                    List list5 = (List) glide.w_.a.m.f.c().fromJson(ZtBfDaoRuActivity.this.m, new k(this).getType());
                    List<TemplateEntity> n = s.i().n(true);
                    List<TemplateEntity> n2 = s.i().n(false);
                    int size2 = n.size();
                    int size3 = n2.size();
                    Iterator it6 = list5.iterator();
                    int i6 = 1;
                    while (it6.hasNext()) {
                        TemplateEntity templateEntity = (TemplateEntity) it6.next();
                        int i7 = i6 + i4;
                        templateEntity.setId(null);
                        List<PendantCustomEntity> list6 = f2;
                        Iterator it7 = it6;
                        templateEntity.setCreateTime(System.currentTimeMillis() + i7);
                        templateEntity.setTemplateIsSel(false);
                        templateEntity.setServiceId(0L);
                        if (templateEntity.getIsShootScene()) {
                            size2++;
                            templateEntity.setTemplateOrder(size2);
                        } else {
                            size3++;
                            templateEntity.setTemplateOrder(size3);
                        }
                        List list7 = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
                        Iterator it8 = list7.iterator();
                        while (it8.hasNext()) {
                            for (BgBean.RelevancePendantBean relevancePendantBean : ((BgBean) it8.next()).getRelevancePendantBeanList()) {
                                Long l3 = (Long) hashMap4.get(Long.valueOf(relevancePendantBean.getId()));
                                if (l3 != null) {
                                    i2 = i7;
                                    relevancePendantBean.setId(l3.longValue());
                                    hashMap = hashMap4;
                                    PendantCustomEntity i8 = n.c().i(l3.longValue());
                                    if (i8 != null && !TextUtils.equals(i8.getPendantBgPath(), relevancePendantBean.getPendantBgPath())) {
                                        i8.setPendantBgPath(relevancePendantBean.getPendantBgPath());
                                        glide.w_.a.m.a.b("aaae", "重新设置我的挂件的路径：" + i8.getPendantBgPath());
                                        n.c().l(i8);
                                    }
                                    glide.w_.a.m.a.b("aaae", "重新设置关联挂件的Id：" + l3);
                                } else {
                                    i2 = i7;
                                    hashMap = hashMap4;
                                    PendantCustomEntity pendantCustomEntity3 = new PendantCustomEntity();
                                    n.c().d(pendantCustomEntity3);
                                    glide.w_.a.m.a.b("aaae", "当前未获取到这个挂件id，先插入，在删除，插入id：" + pendantCustomEntity3.getId());
                                    relevancePendantBean.setId(pendantCustomEntity3.getId().longValue());
                                    n.c().a(pendantCustomEntity3);
                                }
                                hashMap4 = hashMap;
                                i7 = i2;
                            }
                        }
                        templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list7));
                        ZtBfDaoRuActivity.this.W(templateEntity);
                        s.i().k(templateEntity);
                        z.h(templateEntity);
                        glide.w_.a.m.a.b("aaae", "导入主题：" + templateEntity.getTemplateName());
                        hashMap4 = hashMap4;
                        i6 = i7;
                        f2 = list6;
                        it6 = it7;
                        i4 = 1;
                    }
                }
                List<PendantCustomEntity> list8 = f2;
                ZtBfDaoRuActivity.this.X();
                if (this.b == 1) {
                    ZtBfDaoRuActivity.this.C("正在删除原有数据，请稍后...");
                    String str3 = "Android/data/" + ZtBfDaoRuActivity.this.getPackageName();
                    for (TemplateEntity templateEntity2 : o) {
                        if (!TextUtils.isEmpty(templateEntity2.getBgBeanJson())) {
                            for (BgBean bgBean : (List) glide.w_.a.m.f.c().fromJson(templateEntity2.getBgBeanJson(), new b(this).getType())) {
                                String bgPath = bgBean.getBgPath();
                                if (bgPath.contains(str3) && !ZtBfDaoRuActivity.this.q.contains(bgPath)) {
                                    glide.w_.a.m.e.e(bgPath);
                                }
                                Iterator<BgBean.ProductBean> it9 = bgBean.getProductBeanList().iterator();
                                while (it9.hasNext()) {
                                    String productPath = it9.next().getProductPath();
                                    if (productPath.contains(str3) && !ZtBfDaoRuActivity.this.q.contains(productPath)) {
                                        glide.w_.a.m.e.e(productPath);
                                    }
                                }
                                Iterator<BgBean.RelevancePendantBean> it10 = bgBean.getRelevancePendantBeanList().iterator();
                                while (it10.hasNext()) {
                                    String pendantBgPath = it10.next().getPendantBgPath();
                                    if (pendantBgPath.contains(str3) && !ZtBfDaoRuActivity.this.q.contains(pendantBgPath)) {
                                        glide.w_.a.m.e.e(pendantBgPath);
                                    }
                                }
                            }
                        }
                    }
                    s.i().h(o);
                    Iterator<PendantCustomEntity> it11 = list8.iterator();
                    while (it11.hasNext()) {
                        String pendantBgPath2 = it11.next().getPendantBgPath();
                        if (pendantBgPath2.contains(str3) && !ZtBfDaoRuActivity.this.q.contains(pendantBgPath2)) {
                            glide.w_.a.m.e.e(pendantBgPath2);
                        }
                    }
                    n.c().b(list8);
                    String absolutePath = CommonApp.e().getExternalFilesDir("bg_file").getAbsolutePath();
                    String absolutePath2 = CommonApp.e().getExternalFilesDir("product_file").getAbsolutePath();
                    String absolutePath3 = CommonApp.e().getExternalFilesDir("pendant").getAbsolutePath();
                    String absolutePath4 = CommonApp.e().getExternalFilesDir("live_theme").getAbsolutePath();
                    String absolutePath5 = CommonApp.e().getExternalFilesDir("material").getAbsolutePath();
                    ZtBfDaoRuActivity.this.Z(new File(absolutePath));
                    ZtBfDaoRuActivity.this.Z(new File(absolutePath2));
                    ZtBfDaoRuActivity.this.Z(new File(absolutePath3));
                    ZtBfDaoRuActivity.this.Z(new File(absolutePath4));
                    ZtBfDaoRuActivity.this.Z(new File(absolutePath5));
                    ZtBfDaoRuActivity.this.F(new File(absolutePath4));
                    glide.w_.a.m.b.f("原有数据删除完成");
                }
                ZtBfDaoRuActivity.this.C("正在删除解压的中转数据，请稍后...");
                glide.w_.a.m.e.e(ZtBfDaoRuActivity.this.j);
                ZtBfDaoRuActivity.this.o();
                glide.w_.a.m.b.f("数据导入完成");
            } catch (Exception e3) {
                e3.printStackTrace();
                ZtBfDaoRuActivity.this.X();
                ZtBfDaoRuActivity.this.o();
                glide.w_.a.m.b.f("数据导入失败");
                glide.w_.a.m.a.b("aaae", "数据导入失败：e.getMessage():" + e3.getMessage());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<BgBean>> {
        public g(ZtBfDaoRuActivity ztBfDaoRuActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements FileFilter {
        public h(ZtBfDaoRuActivity ztBfDaoRuActivity) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements FileFilter {
        public i(ZtBfDaoRuActivity ztBfDaoRuActivity) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements FileFilter {
        public j(ZtBfDaoRuActivity ztBfDaoRuActivity) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    public static void e0(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) ZtBfDaoRuActivity.class));
    }

    public void F(File file) {
        File[] listFiles = file.listFiles(new h(this));
        String absolutePath = CommonApp.e().getExternalFilesDir("live_theme").getAbsolutePath();
        String absolutePath2 = file.getAbsolutePath();
        if (listFiles != null) {
            if (listFiles.length == 0 && !TextUtils.equals(absolutePath2, absolutePath)) {
                glide.w_.a.m.e.e(absolutePath2);
            }
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    F(file2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006c A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.luxin.yichuang.template.db.entity.TemplateEntity W(com.luxin.yichuang.template.db.entity.TemplateEntity r22) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ZtBfDaoRuActivity.W(com.luxin.yichuang.template.db.entity.TemplateEntity):com.luxin.yichuang.template.db.entity.TemplateEntity");
    }

    public final void X() {
        Timer timer = this.s;
        if (timer != null) {
            timer.cancel();
            this.s = null;
        }
    }

    public final void Y(int i2, FilePathBean filePathBean) {
        new Thread(new f(filePathBean, i2)).start();
    }

    public void Z(File file) {
        File[] listFiles = file.listFiles(new i(this));
        if (listFiles != null) {
            for (File file2 : listFiles) {
                String absolutePath = file2.getAbsolutePath();
                if (file2.isFile()) {
                    if (!this.q.contains(absolutePath)) {
                        glide.w_.a.m.e.e(absolutePath);
                    }
                } else {
                    Z(file2);
                }
            }
        }
    }

    public void a0(File file) {
        File[] listFiles = file.listFiles(new j(this));
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isFile() && file2.getAbsolutePath().endsWith(".txt")) {
                    String j2 = glide.w_.a.m.e.j(file2.getName());
                    if (j2.length() <= 8) {
                        this.p = j2;
                        return;
                    }
                    return;
                }
            }
        }
    }

    public PendantClassifyEntity b0(List<PendantClassifyEntity> list, String str) {
        for (PendantClassifyEntity pendantClassifyEntity : list) {
            if (TextUtils.equals(pendantClassifyEntity.getPendantClassifyName(), str)) {
                return pendantClassifyEntity;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e A[Catch: IOException -> 0x0092, TRY_ENTER, TryCatch #8 {IOException -> 0x0092, blocks: (B:23:0x0052, B:25:0x0057, B:26:0x005a, B:28:0x005f, B:37:0x008e, B:39:0x0096, B:41:0x009b, B:43:0x00a0), top: B:9:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096 A[Catch: IOException -> 0x0092, TryCatch #8 {IOException -> 0x0092, blocks: (B:23:0x0052, B:25:0x0057, B:26:0x005a, B:28:0x005f, B:37:0x008e, B:39:0x0096, B:41:0x009b, B:43:0x00a0), top: B:9:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b A[Catch: IOException -> 0x0092, TryCatch #8 {IOException -> 0x0092, blocks: (B:23:0x0052, B:25:0x0057, B:26:0x005a, B:28:0x005f, B:37:0x008e, B:39:0x0096, B:41:0x009b, B:43:0x00a0), top: B:9:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0 A[Catch: IOException -> 0x0092, TRY_LEAVE, TryCatch #8 {IOException -> 0x0092, blocks: (B:23:0x0052, B:25:0x0057, B:26:0x005a, B:28:0x005f, B:37:0x008e, B:39:0x0096, B:41:0x009b, B:43:0x00a0), top: B:9:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3 A[Catch: IOException -> 0x00af, TryCatch #9 {IOException -> 0x00af, blocks: (B:61:0x00ab, B:50:0x00b3, B:52:0x00b8, B:54:0x00bd), top: B:60:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8 A[Catch: IOException -> 0x00af, TryCatch #9 {IOException -> 0x00af, blocks: (B:61:0x00ab, B:50:0x00b3, B:52:0x00b8, B:54:0x00bd), top: B:60:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd A[Catch: IOException -> 0x00af, TRY_LEAVE, TryCatch #9 {IOException -> 0x00af, blocks: (B:61:0x00ab, B:50:0x00b3, B:52:0x00b8, B:54:0x00bd), top: B:60:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c0(java.io.File r10, java.io.File r11) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ZtBfDaoRuActivity.c0(java.io.File, java.io.File):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0() {
        if (this.g == null) {
            return;
        }
        this.h.clear();
        c cVar = new c(this);
        File[] listFiles = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download/直播魔盒/备份导入").listFiles(new d(this));
        if (listFiles != null) {
            for (File file : listFiles) {
                String absolutePath = file.getAbsolutePath();
                if (file.length() == 0) {
                    glide.w_.a.m.e.e(absolutePath);
                } else if (file.getAbsolutePath().endsWith("zip")) {
                    FilePathBean filePathBean = new FilePathBean();
                    filePathBean.setFile(file);
                    filePathBean.setFilePath(file.getAbsolutePath());
                    filePathBean.setFilePathName(file.getName());
                    filePathBean.setTime(file.lastModified());
                    this.h.add(filePathBean);
                }
            }
            Collections.sort(this.h, cVar);
            this.g.notifyDataSetChanged();
            l();
            NoDataView noDataView = new NoDataView(this);
            noDataView.setHint("还没有备份的主题压缩包~");
            this.g.setEmptyView(noDataView);
        }
    }

    public void f0(File file) {
        File[] listFiles = file.listFiles(new a(this));
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    String str = "/ztbf/bf/" + this.i;
                    String absolutePath = file2.getAbsolutePath();
                    if (absolutePath.endsWith("templateEntityJson.txt")) {
                        this.m = glide.w_.a.m.e.z(absolutePath);
                    } else if (absolutePath.endsWith("pendantCustomJson.txt")) {
                        this.n = glide.w_.a.m.e.z(absolutePath);
                    } else if (absolutePath.endsWith("pendantClassifyJson.txt")) {
                        this.o = glide.w_.a.m.e.z(absolutePath);
                    } else {
                        String replace = absolutePath.replace(str, "");
                        File file3 = new File(replace);
                        this.q.add(replace);
                        if (!file3.exists()) {
                            glide.w_.a.m.e.y(file2, file3);
                        }
                        this.r += file3.length();
                    }
                } else {
                    f0(file2);
                }
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.zt_bf_dao_ru_activity;
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_start_bf})
    public void onViewClicked(View view) {
        if (view.getId() != 2131365410) {
            return;
        }
        this.q.clear();
        FilePathBean c2 = this.g.c();
        if (c2 == null) {
            glide.w_.a.m.b.f("请先选择需要导入的主题备份zip文件");
            return;
        }
        l();
        ZtDaoRuTypeSelPop ztDaoRuTypeSelPop = new ZtDaoRuTypeSelPop(this);
        ztDaoRuTypeSelPop.e0(new e(c2));
        ztDaoRuTypeSelPop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        d0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        getWindow().addFlags(128);
        this.e.setTitle("请选择想要导入的文件");
        this.e.a();
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.h = new ArrayList();
        ZtMyBfAdapter ztMyBfAdapter = new ZtMyBfAdapter(this.h);
        this.g = ztMyBfAdapter;
        ztMyBfAdapter.d(true);
        this.recyclerView.setAdapter(this.g);
        l();
        this.j = getExternalFilesDir("ztbf").getAbsolutePath();
        y(200);
        C("正在删除中转数据，请稍后...");
        new b().start();
    }
}
