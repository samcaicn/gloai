package com.luxin.yichuang.ui.fragment;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantControlAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseFragment;
import glide.r_.a.d.b0;
import glide.r_.a.d.c0;
import glide.r_.a.p.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantControlFragment extends BaseFragment {
    public BgBean g;
    public PendantControlAdapter i;
    public String j;
    public j n;
    public long o;
    public boolean p;
    public TemplateEntity q;
    public int r;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;
    public boolean s;
    public String t;

    @BindView(R.id.tv_current_bg_name)
    public TextView tvCurrentBgName;
    public final List<BgBean> h = new ArrayList();
    public final List<BgBean.RelevancePendantBean> k = new ArrayList();
    public final List<String> l = new ArrayList();
    public final List<PendantTierBean> m = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PendantTierBean pendantTierBean = (PendantTierBean) PendantControlFragment.this.i.getItem(i);
            PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
            String tierName = pendantTierBean.getTierName();
            switch (view.getId()) {
                case R.id.tv_pendant_add /* 2131365138 */:
                    glide.r_.a.n.c.r(PendantControlFragment.this.k);
                    if (PendantControlFragment.this.n != null) {
                        PendantControlFragment.this.n.b(PendantControlFragment.this.m, tierName, null);
                        return;
                    }
                    return;
                case R.id.tv_pendant_replace /* 2131365158 */:
                    glide.r_.a.n.c.r(PendantControlFragment.this.k);
                    if (PendantControlFragment.this.n != null) {
                        PendantControlFragment.this.n.b(PendantControlFragment.this.m, tierName, usePendantCustomEntity);
                        return;
                    }
                    return;
                case R.id.tv_pendant_setting /* 2131365163 */:
                    q.a.a.c.c().l(new c0(tierName));
                    return;
                case R.id.view_no_permission /* 2131365783 */:
                    glide.r_.a.g.e.n("多层体验");
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(PendantControlFragment pendantControlFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean>> {
        public c(PendantControlFragment pendantControlFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public d(PendantControlFragment pendantControlFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PendantControlFragment.this.i.setList(PendantControlFragment.this.m);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<BgBean>> {
        public f(PendantControlFragment pendantControlFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public g(PendantControlFragment pendantControlFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PendantControlFragment.this.i != null) {
                PendantControlFragment.this.i.notifyDataSetChanged();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TypeToken<List<BgBean>> {
        public i(PendantControlFragment pendantControlFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface j {
        void a(String str);

        void b(List<PendantTierBean> list, String str, PendantCustomEntity pendantCustomEntity);

        void c(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2);
    }

    public static PendantControlFragment t() {
        return new PendantControlFragment();
    }

    public synchronized void A(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null) {
            s.D(str);
            glide.w_.a.m.a.a("sendMessageToClient_message:" + str);
        }
    }

    public void B(TemplateEntity templateEntity, int i2) {
        if (this.i == null) {
            return;
        }
        this.r = i2;
        List list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new i(this).getType());
        this.h.clear();
        this.h.addAll(list);
        BgBean bgBean = this.h.get(i2);
        this.g = bgBean;
        this.t = bgBean.getFollowInfo();
        C("P", 1);
    }

    public void C(String str, int i2) {
        if (this.i == null) {
            return;
        }
        if (!this.p) {
            this.p = true;
            str = "P";
        }
        ArrayList<PendantTierBean> arrayList = new ArrayList(this.m);
        String str2 = "";
        for (PendantTierBean pendantTierBean : arrayList) {
            pendantTierBean.setBgPath(this.g.getBgPath());
            pendantTierBean.setRefreshTier(str);
            pendantTierBean.setRefreshType(i2);
            if (TextUtils.equals(pendantTierBean.getTierName(), "A")) {
                pendantTierBean.setTierFollow(glide.r_.a.n.d.k);
            }
            if (TextUtils.equals(pendantTierBean.getTierName(), "B")) {
                pendantTierBean.setTierFollow(glide.r_.a.n.d.l);
            }
            if (TextUtils.equals(pendantTierBean.getTierName(), "C")) {
                pendantTierBean.setTierFollow(glide.r_.a.n.d.m);
            }
            if (TextUtils.equals(pendantTierBean.getTierName(), "U")) {
                pendantTierBean.setTierFollow(glide.r_.a.n.d.n);
            }
            if (TextUtils.equals(pendantTierBean.getTierName(), "V")) {
                pendantTierBean.setTierFollow(glide.r_.a.n.d.o);
            }
            if (TextUtils.equals(pendantTierBean.getTierName(), "W")) {
                pendantTierBean.setTierFollow(glide.r_.a.n.d.p);
            }
            str2 = str2 + pendantTierBean.getTierName();
            PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
            if (usePendantCustomEntity != null) {
                Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    PendantCustomEntity next = it.next();
                    if (usePendantCustomEntity.getId().equals(next.getId())) {
                        usePendantCustomEntity.setTransitionsSel(next.getTransitionsSel());
                        break;
                    }
                }
            }
            Iterator<BgBean.RelevancePendantBean> it2 = pendantTierBean.getRelevancePedantList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next2 = it2.next();
                next2.setSel(false);
                Iterator<PendantCustomEntity> it3 = glide.r_.a.n.d.g().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (next2.getId() == it3.next().getId().longValue()) {
                        next2.setSel(true);
                        break;
                    }
                }
                if (!next2.isSel()) {
                    next2.setPlay(next2.isAutoPlay());
                }
            }
            pendantTierBean.setPortraitAnim(this.g.getrXtransitionsSel());
            int l = glide.r_.a.n.d.l(pendantTierBean.getTierName());
            if (l != -1) {
                pendantTierBean.setShowGjLayer(l == 1);
            } else {
                pendantTierBean.setShowGjLayer(glide.r_.a.n.d.k(this.g.getPendantTierShowHideInfo(), pendantTierBean.getTierName()));
            }
        }
        glide.w_.a.m.a.b("ddd", "直播端发送的层级" + str2);
        String a2 = glide.w_.a.m.f.a(arrayList);
        A('g' + a2);
        glide.t_.a.f.f("ddd").f(a2);
    }

    public synchronized void D(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.G(str);
        }
    }

    public final void E(String str, List<PendantTierBean> list, List<BgBean.RelevancePendantBean> list2) {
        glide.w_.a.m.a.b("aatt", "setPendantTierData");
        for (PendantTierBean pendantTierBean : list) {
            if (TextUtils.equals(pendantTierBean.getTierName(), str)) {
                if (this.q.getFinalIsYanBo()) {
                    pendantTierBean.setRelevancePedantList(list2);
                }
                if (!this.q.getFinalIsYanBo() || glide.r_.a.n.d.g) {
                    pendantTierBean.setUsePendantCustomEntity(null);
                    for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.g()) {
                        if (TextUtils.equals(pendantCustomEntity.getTier(), pendantTierBean.getTierName())) {
                            pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity);
                            return;
                        }
                    }
                    return;
                }
                if (list2.size() > 0) {
                    PendantCustomEntity pendantCustomEntity2 = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(list2.get(0)), PendantCustomEntity.class);
                    pendantCustomEntity2.setRelevance(true);
                    pendantCustomEntity2.setSel(false);
                    pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity2);
                } else {
                    pendantTierBean.setUsePendantCustomEntity(null);
                }
                for (PendantCustomEntity pendantCustomEntity3 : glide.r_.a.n.d.g()) {
                    if (TextUtils.equals(pendantCustomEntity3.getTier(), pendantTierBean.getTierName())) {
                        pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity3);
                        return;
                    }
                }
                return;
            }
        }
    }

    public final void F(String str, List<PendantTierBean> list, List<BgBean.RelevancePendantBean> list2) {
        for (PendantTierBean pendantTierBean : list) {
            if (TextUtils.equals(pendantTierBean.getTierName(), str)) {
                if (this.q.getFinalIsYanBo()) {
                    pendantTierBean.setRelevancePedantList(list2);
                }
                if (!this.q.getFinalIsYanBo() || glide.r_.a.n.d.g) {
                    for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.g()) {
                        if (TextUtils.equals(pendantCustomEntity.getTier(), pendantTierBean.getTierName())) {
                            pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity);
                            return;
                        }
                    }
                    return;
                }
                if (list2.size() > 0) {
                    PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
                    boolean z = false;
                    for (BgBean.RelevancePendantBean relevancePendantBean : list2) {
                        if (usePendantCustomEntity != null && relevancePendantBean.getId() == usePendantCustomEntity.getId().longValue()) {
                            z = true;
                        }
                    }
                    if (!z) {
                        PendantCustomEntity pendantCustomEntity2 = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(list2.get(0)), PendantCustomEntity.class);
                        pendantCustomEntity2.setRelevance(true);
                        pendantCustomEntity2.setSel(false);
                        pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity2);
                    }
                } else {
                    pendantTierBean.setUsePendantCustomEntity(null);
                }
                for (PendantCustomEntity pendantCustomEntity3 : glide.r_.a.n.d.g()) {
                    if (TextUtils.equals(pendantCustomEntity3.getTier(), pendantTierBean.getTierName())) {
                        pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity3);
                        return;
                    }
                }
                return;
            }
        }
    }

    public void G(TemplateEntity templateEntity, int i2, boolean z) {
        String str;
        String str2;
        if (this.i == null) {
            return;
        }
        List list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new c(this).getType());
        this.h.clear();
        this.h.addAll(list);
        if (this.h.size() <= i2) {
            return;
        }
        BgBean bgBean = this.h.get(i2);
        this.g = bgBean;
        this.t = bgBean.getFollowInfo();
        this.j = this.g.getTierRelation();
        this.q = templateEntity;
        this.r = i2;
        if (glide.r_.a.n.d.g) {
            this.j = glide.r_.a.n.d.b;
        }
        this.l.clear();
        this.l.addAll(d0.d(this.j));
        Collections.reverse(this.l);
        this.m.clear();
        Iterator<String> it = this.l.iterator();
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            str = "P";
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            PendantTierBean pendantTierBean = new PendantTierBean();
            pendantTierBean.setTierName(next);
            if (!TextUtils.equals(next, "P")) {
                if (i3 == 0) {
                    pendantTierBean.setPendantOneTier(true);
                }
                i3++;
            }
            this.m.add(pendantTierBean);
        }
        Gson c2 = glide.w_.a.m.f.c();
        List list2 = (List) c2.fromJson(c2.toJson(this.g.getRelevancePendantBeanList()), new d(this).getType());
        this.k.clear();
        this.k.addAll(list2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it2 = this.k.iterator();
        while (true) {
            str2 = str;
            if (!it2.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean next2 = it2.next();
            Iterator<BgBean.RelevancePendantBean> it3 = it2;
            String tier = next2.getTier();
            if (TextUtils.equals(tier, "A")) {
                arrayList.add(next2);
            } else if (TextUtils.equals(tier, "B")) {
                arrayList2.add(next2);
            } else if (TextUtils.equals(tier, "C")) {
                arrayList3.add(next2);
            } else if (TextUtils.equals(tier, "U")) {
                arrayList4.add(next2);
            } else if (TextUtils.equals(tier, "V")) {
                arrayList5.add(next2);
            } else if (TextUtils.equals(tier, "W")) {
                arrayList6.add(next2);
            }
            if (glide.r_.a.n.d.k(this.g.getPendantTierShowHideInfo(), tier)) {
                z2 = true;
            }
            str = str2;
            it2 = it3;
        }
        glide.w_.a.m.a.b("aatt", "setRelevancePendantList.size():" + this.l.size());
        E("A", this.m, arrayList);
        E("B", this.m, arrayList2);
        E("C", this.m, arrayList3);
        E("U", this.m, arrayList4);
        E("V", this.m, arrayList5);
        E("W", this.m, arrayList6);
        c().post(new e());
        if (z2) {
            return;
        }
        C(str2, 1);
    }

    public void H(j jVar) {
        this.n = jVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0199, code lost:
    
        if (r1.equals("W") == false) goto L72;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:121:0x028c. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:77:0x01e1. Please report as an issue. */
    @q.a.a.l(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void controllerCmdEvent(glide.r_.a.d.k r28) {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.PendantControlFragment.controllerCmdEvent(glide.r_.a.d.k):void");
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_pendant_control;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(e()));
        this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        PendantControlAdapter pendantControlAdapter = new PendantControlAdapter(this.m);
        this.i = pendantControlAdapter;
        pendantControlAdapter.addChildClickViewIds(new int[]{R.id.tv_portrait_back, R.id.tv_portrait_forward, R.id.iv_pendant_back, R.id.iv_pendant_forward, R.id.fl_pendant, R.id.tv_pendant_show_hide, R.id.tv_pendant_replace, R.id.tv_pendant_clean, R.id.tv_pendant_add, R.id.tv_pendant_setting, R.id.tv_pendant_last, R.id.tv_pendant_next, R.id.view_no_permission});
        this.i.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(this.i);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void pendantRefreshEvent(b0 b0Var) {
        PendantCustomEntity a2;
        if (this.i == null) {
            return;
        }
        if (b0Var.b() == 4) {
            PendantCustomEntity a3 = b0Var.a();
            if (a3 == null || TextUtils.equals("T1", a3.getTier())) {
                return;
            }
            for (PendantTierBean pendantTierBean : this.m) {
                PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
                if (usePendantCustomEntity != null && usePendantCustomEntity.getId().equals(a3.getId())) {
                    usePendantCustomEntity.setPlay(a3.isPlay());
                    pendantTierBean.setRefreshTier(pendantTierBean.getTierName());
                    pendantTierBean.setRefreshType(2);
                    C(usePendantCustomEntity.getTier(), 2);
                    return;
                }
            }
            return;
        }
        if (b0Var.b() != 5 || (a2 = b0Var.a()) == null || TextUtils.equals("T1", a2.getTier())) {
            return;
        }
        for (PendantTierBean pendantTierBean2 : this.m) {
            PendantCustomEntity usePendantCustomEntity2 = pendantTierBean2.getUsePendantCustomEntity();
            if (usePendantCustomEntity2 != null && usePendantCustomEntity2.getId().equals(a2.getId())) {
                usePendantCustomEntity2.setIsOpenVoice(a2.getIsOpenVoice());
                usePendantCustomEntity2.setVoiceNum(a2.getVoiceNum());
                pendantTierBean2.setRefreshTier(pendantTierBean2.getTierName());
                pendantTierBean2.setRefreshType(2);
                C(usePendantCustomEntity2.getTier(), 2);
                return;
            }
        }
    }

    public final boolean s() {
        if (System.currentTimeMillis() - this.o < 500) {
            return true;
        }
        this.o = System.currentTimeMillis();
        return false;
    }

    public void u(List<PendantCustomEntity> list, boolean z) {
        Iterator<PendantTierBean> it = this.m.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                this.s = false;
                this.i.notifyDataSetChanged();
                C("P", 1);
                return;
            }
            PendantTierBean next = it.next();
            PendantCustomEntity usePendantCustomEntity = next.getUsePendantCustomEntity();
            if (usePendantCustomEntity != null) {
                next.setUsePendantCustomEntity(null);
                if (!this.q.getFinalIsYanBo() || glide.r_.a.n.d.g) {
                    if (z && !this.s) {
                        next.setUsePendantCustomEntity(null);
                        z2 = false;
                    }
                    if (z2) {
                        Iterator<PendantCustomEntity> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                PendantCustomEntity next2 = it2.next();
                                if (next2.getId().equals(usePendantCustomEntity.getId())) {
                                    next2.setTier(usePendantCustomEntity.getTier());
                                    next.setUsePendantCustomEntity(next2);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    BgBean.RelevancePendantBean relevancePendantBean = next.getRelevancePedantList().size() > 0 ? next.getRelevancePedantList().get(0) : null;
                    if (relevancePendantBean != null) {
                        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(relevancePendantBean), PendantCustomEntity.class);
                        pendantCustomEntity.setSel(false);
                        pendantCustomEntity.setRelevance(true);
                        next.setUsePendantCustomEntity(pendantCustomEntity);
                    }
                }
            }
        }
    }

    public void v(PendantCustomEntity pendantCustomEntity) {
        if (this.q.getFinalIsYanBo()) {
            return;
        }
        for (PendantTierBean pendantTierBean : this.m) {
            PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
            if (usePendantCustomEntity != null && pendantCustomEntity.getId().equals(usePendantCustomEntity.getId())) {
                pendantTierBean.setUsePendantCustomEntity(null);
                this.i.notifyDataSetChanged();
                C(pendantTierBean.getTierName(), 1);
                return;
            }
        }
    }

    public synchronized void w(BgBean.RelevancePendantBean relevancePendantBean, PendantCustomEntity pendantCustomEntity) {
        PendantCustomEntity i2;
        if (this.i == null) {
            return;
        }
        if (pendantCustomEntity != null) {
            for (PendantTierBean pendantTierBean : this.m) {
                String tierName = pendantTierBean.getTierName();
                PendantCustomEntity pendantCustomEntity2 = null;
                if (TextUtils.equals(pendantCustomEntity.getTier(), tierName)) {
                    PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
                    if (!pendantCustomEntity.isSel() && (i2 = glide.r_.a.n.d.i(pendantCustomEntity.getTier())) != null && usePendantCustomEntity != null && Objects.equals(i2.getId(), usePendantCustomEntity.getId())) {
                        break;
                    }
                    if (usePendantCustomEntity != null || pendantCustomEntity.isSel()) {
                        if (!this.q.getFinalIsYanBo() || glide.r_.a.n.d.g) {
                            pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity);
                        } else if (pendantCustomEntity.isRelevance()) {
                            Iterator<BgBean.RelevancePendantBean> it = pendantTierBean.getRelevancePedantList().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                BgBean.RelevancePendantBean next = it.next();
                                if (next.getId() == pendantCustomEntity.getId().longValue()) {
                                    if (pendantCustomEntity.isSel()) {
                                        pendantCustomEntity2 = pendantCustomEntity;
                                    } else {
                                        pendantCustomEntity2 = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(next), PendantCustomEntity.class);
                                        pendantCustomEntity2.setRelevance(true);
                                        pendantCustomEntity2.setSel(false);
                                    }
                                }
                            }
                            if (pendantCustomEntity2 == null && pendantTierBean.getRelevancePedantList().size() > 0) {
                                pendantCustomEntity2 = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(pendantTierBean.getRelevancePedantList().get(0)), PendantCustomEntity.class);
                            }
                            pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity2);
                        } else {
                            pendantTierBean.setUsePendantCustomEntity(pendantCustomEntity);
                        }
                    }
                } else {
                    PendantCustomEntity usePendantCustomEntity2 = pendantTierBean.getUsePendantCustomEntity();
                    if (usePendantCustomEntity2 != null && pendantCustomEntity.isSel() && usePendantCustomEntity2.getId().equals(pendantCustomEntity.getId())) {
                        pendantTierBean.setUsePendantCustomEntity(null);
                        j jVar = this.n;
                        if (jVar != null) {
                            jVar.a(tierName);
                        }
                    }
                }
            }
            this.i.notifyDataSetChanged();
            C("P", 1);
        }
    }

    public void x(TemplateEntity templateEntity, int i2, boolean z) {
        if (this.i == null) {
            return;
        }
        List list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new f(this).getType());
        this.h.clear();
        this.h.addAll(list);
        this.r = i2;
        if (this.h.size() <= i2) {
            return;
        }
        BgBean bgBean = this.h.get(i2);
        this.g = bgBean;
        this.t = bgBean.getFollowInfo();
        this.tvCurrentBgName.setText("绿幕墙  1层-背景：" + this.g.getBgName());
        this.q = templateEntity;
        Gson c2 = glide.w_.a.m.f.c();
        List list2 = (List) c2.fromJson(c2.toJson(this.g.getRelevancePendantBeanList()), new g(this).getType());
        this.k.clear();
        this.k.addAll(list2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (BgBean.RelevancePendantBean relevancePendantBean : this.k) {
            String tier = relevancePendantBean.getTier();
            if (TextUtils.equals(tier, "A")) {
                arrayList.add(relevancePendantBean);
            } else if (TextUtils.equals(tier, "B")) {
                arrayList2.add(relevancePendantBean);
            } else if (TextUtils.equals(tier, "C")) {
                arrayList3.add(relevancePendantBean);
            } else if (TextUtils.equals(tier, "U")) {
                arrayList4.add(relevancePendantBean);
            } else if (TextUtils.equals(tier, "V")) {
                arrayList5.add(relevancePendantBean);
            } else if (TextUtils.equals(tier, "W")) {
                arrayList6.add(relevancePendantBean);
            }
        }
        F("A", this.m, arrayList);
        F("B", this.m, arrayList2);
        F("C", this.m, arrayList3);
        F("U", this.m, arrayList4);
        F("V", this.m, arrayList5);
        F("W", this.m, arrayList6);
        c().post(new h());
        if (z) {
            C("P", 1);
        }
    }

    public void y(TemplateEntity templateEntity, int i2) {
        List list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new b(this).getType());
        this.h.clear();
        this.h.addAll(list);
        if (this.h.size() <= i2) {
            return;
        }
        BgBean bgBean = this.h.get(i2);
        this.g = bgBean;
        this.t = bgBean.getFollowInfo();
        this.j = this.g.getTierRelation();
        this.q = templateEntity;
        this.r = i2;
    }

    public void z() {
        for (PendantTierBean pendantTierBean : this.m) {
            PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
            if (usePendantCustomEntity != null) {
                usePendantCustomEntity.setSel(false);
            }
            Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(pendantTierBean.getTierName(), it.next().getTier())) {
                    pendantTierBean.setUsePendantCustomEntity(usePendantCustomEntity);
                }
            }
        }
        PendantControlAdapter pendantControlAdapter = this.i;
        if (pendantControlAdapter != null) {
            pendantControlAdapter.notifyDataSetChanged();
        }
    }
}
