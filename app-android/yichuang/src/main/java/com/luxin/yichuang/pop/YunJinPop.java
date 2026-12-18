package com.luxin.yichuang.pop;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.YunJinAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.pop.YunJinAddPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import com.luxin.yichuang.ui.act.YunJinGlActivity;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.luxin.yichuang.zb.view.DoubleClickViewGroup;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import glide.r_.a.g.e;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.v;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinPop extends BasePopupWindow {
    public final List<YunJinEntity> k;
    public final YunJinAddPop l;

    @BindView(R.id.ll_root_view)
    public LinearLayout llRootView;
    public final YunJinAdapter m;
    public BgBean n;
    public YunJinEntity o;
    public YunJinEntity p;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            YunJinPop yunJinPop = YunJinPop.this;
            yunJinPop.o = (YunJinEntity) yunJinPop.m.getItem(i);
            int id = view.getId();
            if (id == 2131362896) {
                YunJinPop.this.llRootView.setVisibility(8);
                YunJinPop.this.l.H0(YunJinPop.this.o);
                YunJinPop.this.l.a0();
                return;
            }
            if (id != 2131363540) {
                return;
            }
            if (TextUtils.equals(YunJinPop.this.o.getYunJinName(), v.e().f())) {
                YunJinPop.this.n0(null);
                return;
            }
            boolean z = true;
            if (!glide.w_.a.b.b.s() && (!TextUtils.equals(v.e().c(), YunJinPop.this.o.getYunJinName()) || !glide.w_.a.b.b.f416f)) {
                z = false;
            }
            if (!z) {
                e.d(e.j0);
                return;
            }
            if (YunJinPop.this.o.getId() != null) {
                YunJinPop yunJinPop2 = YunJinPop.this;
                yunJinPop2.n0(yunJinPop2.o);
            } else if (TextUtils.equals(v.e().b(), YunJinPop.this.o.getYunJinName())) {
                YunJinPop.this.llRootView.setVisibility(8);
                YunJinPop.this.l.H0(null);
                YunJinPop.this.l.a0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements YunJinAddPop.t {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                YunJinPop.this.m.c(YunJinPop.this.p);
                if (YunJinPop.this.p == null) {
                    YunJinPop.this.o0("O");
                } else {
                    YunJinPop.this.o0('O' + glide.a(YunJinPop.this.p));
                }
                YunJinPop.this.m.notifyDataSetChanged();
            }
        }

        public b() {
        }

        @Override // com.luxin.yichuang.pop.YunJinAddPop.t
        public void a(YunJinEntity yunJinEntity) {
            YunJinPop.this.p = yunJinEntity;
            BaseActivity baseActivity = (BaseActivity) YunJinPop.this.i();
            if (baseActivity != null) {
                baseActivity.m().post(new a());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BasePopupWindow.d {
        public c() {
        }

        public void onDismiss() {
            YunJinPop.this.k.clear();
            YunJinEntity yunJinEntity = null;
            YunJinPop.this.l.D0(null);
            YunJinPop.this.l.z0();
            YunJinEntity yunJinEntity2 = new YunJinEntity();
            yunJinEntity2.setYunJinName(v.e().b());
            YunJinPop.this.k.add(yunJinEntity2);
            YunJinEntity yunJinEntity3 = new YunJinEntity();
            yunJinEntity3.setYunJinName(v.e().f());
            YunJinPop.this.k.add(yunJinEntity3);
            YunJinPop.this.k.addAll(v.e().i());
            YunJinPop.this.m.notifyDataSetChanged();
            YunJinPop.this.llRootView.setVisibility(0);
            if (YunJinPop.this.o != null && YunJinPop.this.n != null && !TextUtils.isEmpty(YunJinPop.this.n.getYunJinEntityJson())) {
                YunJinEntity yunJinEntity4 = (YunJinEntity) glide.c().fromJson(YunJinPop.this.n.getYunJinEntityJson(), YunJinEntity.class);
                if (YunJinPop.this.o.getCreateTime() == yunJinEntity4.getCreateTime() && YunJinPop.this.o.getId().equals(yunJinEntity4.getId())) {
                    yunJinEntity = YunJinPop.this.o;
                }
                if (yunJinEntity != null && (!TextUtils.equals(yunJinEntity4.getYunJinListJson(), yunJinEntity.getYunJinListJson()) || !TextUtils.equals(yunJinEntity4.getYunJinSelListJson(), yunJinEntity.getYunJinSelListJson()) || !TextUtils.equals(yunJinEntity4.getYunJinName(), yunJinEntity.getYunJinName()) || yunJinEntity4.getIsOpenLoop() != yunJinEntity.getIsOpenLoop())) {
                    YunJinPop.this.n.setYunJinEntityJson(glide.a(yunJinEntity));
                    s.i().F(YunJinPop.this.n);
                }
            }
            YunJinPop yunJinPop = YunJinPop.this;
            yunJinPop.p0(yunJinPop.n);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0144, code lost:
    
        if (r0 == 2) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public YunJinPop(android.content.Context r27) {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.YunJinPop.<init>(android.content.Context):void");
    }

    public View b() {
        View e = e(R.layout.pop_yun_jin);
        ButterKnife.bind(this, e);
        return e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0064, code lost:
    
        if (r15 == 2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r15 == 8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fb, code lost:
    
        if (r0 == 2) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
    
        if (r0 == 8) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.luxin.yichuang.template.db.entity.YunJinEntity m0(int r18) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.YunJinPop.m0(int):com.luxin.yichuang.template.db.entity.YunJinEntity");
    }

    public void n0(YunJinEntity yunJinEntity) {
        this.l.D0(yunJinEntity);
    }

    public synchronized void o0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    @OnClick({R.id.tv_yun_jin_gl, R.id.tv_fold, R.id.tv_help})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364787) {
            f();
        } else if (id == 2131364870) {
            glide.r_.a.h.c.a(glide.r_.a.h.c.h);
        } else {
            if (id != 2131365682) {
                return;
            }
            YunJinGlActivity.H(i());
        }
    }

    public void p0(BgBean bgBean) {
        this.n = bgBean;
        this.l.G0(bgBean);
        List<YunJinEntity> i = v.e().i();
        ArrayList arrayList = new ArrayList();
        if (bgBean != null && !TextUtils.isEmpty(bgBean.getYunJinEntityJson())) {
            YunJinEntity yunJinEntity = (YunJinEntity) glide.c().fromJson(bgBean.getYunJinEntityJson(), YunJinEntity.class);
            YunJinEntity yunJinEntity2 = null;
            Iterator<YunJinEntity> it = i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                YunJinEntity next = it.next();
                if (next.getCreateTime() == yunJinEntity.getCreateTime() && yunJinEntity.getId().equals(next.getId())) {
                    yunJinEntity2 = next;
                    break;
                }
            }
            if (yunJinEntity2 == null) {
                arrayList.add(0, yunJinEntity);
            }
        }
        arrayList.addAll(i);
        o0('N' + glide.a(arrayList));
        if (this.p == null) {
            o0("O");
            return;
        }
        o0('O' + glide.a(this.p));
    }

    public void q0(DoubleClickViewGroup doubleClickViewGroup) {
        this.l.I0(doubleClickViewGroup);
    }

    public void r0(LSOSegmentLiveTest lSOSegmentLiveTest) {
        YunJinAddPop yunJinAddPop = this.l;
        if (yunJinAddPop != null) {
            yunJinAddPop.L0(lSOSegmentLiveTest);
        }
    }

    public void s0() {
        this.k.clear();
        YunJinEntity yunJinEntity = new YunJinEntity();
        yunJinEntity.setYunJinName(v.e().b());
        this.k.add(yunJinEntity);
        YunJinEntity yunJinEntity2 = new YunJinEntity();
        yunJinEntity2.setYunJinName(v.e().f());
        this.k.add(yunJinEntity2);
        this.k.addAll(v.e().i());
        this.m.notifyDataSetChanged();
        p0(this.n);
    }
}
