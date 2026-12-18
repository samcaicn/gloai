package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TieZhiLoopAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.pop.LocusSetTimeDialog;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TieZhiEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import glide.r_.a.d.h;
import glide.r_.a.d.v0;
import glide.r_.a.n.g.u;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TieZhiLoopActivity extends BaseActivity {
    public TieZhiEntity g;
    public List<BgBean.RelevancePendantBean> h;
    public TieZhiLoopAdapter i;

    @BindView(R.id.rg_tz_loop_mode)
    public RadioGroup rgTzLoopMode;

    @BindView(R.id.rg_tz_rx_up_down)
    public RadioGroup rgTzRxUpDown;

    @BindView(R.id.rv_tie_zhi)
    public RecyclerView rvTieZhi;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public a(TieZhiLoopActivity tieZhiLoopActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ BgBean.RelevancePendantBean b;
            public final /* synthetic */ int c;

            public a(InputMarqueeDialog inputMarqueeDialog, BgBean.RelevancePendantBean relevancePendantBean, int i) {
                this.a = inputMarqueeDialog;
                this.b = relevancePendantBean;
                this.c = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String a = this.a.a();
                if (TextUtils.isEmpty(a)) {
                    glide.w_.a.m.b.f("挂件名不能为空");
                    return;
                }
                boolean z = !a.equals(this.b.getPendantName());
                boolean z2 = this.c != this.a.c();
                if (!z && !z2) {
                    glide.w_.a.m.b.f("挂件名和挂件位置都未修改");
                    return;
                }
                if (!z) {
                    TieZhiLoopActivity.this.h.remove(this.b);
                    TieZhiLoopActivity.this.h.add(this.a.c(), this.b);
                    TieZhiLoopActivity.this.i.notifyDataSetChanged();
                    TieZhiLoopActivity.this.g.setPendantListJson(glide.a(TieZhiLoopActivity.this.h));
                    u.a().d(TieZhiLoopActivity.this.g);
                } else {
                    if (TieZhiLoopActivity.this.J(a)) {
                        glide.w_.a.m.b.f("该挂件名已经存在");
                        return;
                    }
                    this.b.setPendantName(a);
                    if (z2) {
                        TieZhiLoopActivity.this.h.remove(this.b);
                        TieZhiLoopActivity.this.h.add(this.a.c(), this.b);
                    }
                    TieZhiLoopActivity.this.i.notifyDataSetChanged();
                    TieZhiLoopActivity.this.g.setPendantListJson(glide.a(TieZhiLoopActivity.this.h));
                    u.a().d(TieZhiLoopActivity.this.g);
                }
                this.a.dismiss();
            }
        }

        /* renamed from: com.luxin.yichuang.ui.act.TieZhiLoopActivity$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class ViewOnClickListenerC0085b implements View.OnClickListener {
            public final /* synthetic */ BgBean.RelevancePendantBean a;
            public final /* synthetic */ int b;

            public ViewOnClickListenerC0085b(BgBean.RelevancePendantBean relevancePendantBean, int i) {
                this.a = relevancePendantBean;
                this.b = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str = (String) view.getTag();
                if (TextUtils.isEmpty(str)) {
                    glide.w_.a.m.b.f("请输入时长");
                    return;
                }
                this.a.setLoopTime((int) (Float.parseFloat(str) * 1000.0f));
                TieZhiLoopActivity.this.g.setPendantListJson(glide.a(TieZhiLoopActivity.this.h));
                u.a().d(TieZhiLoopActivity.this.g);
                TieZhiLoopActivity.this.i.notifyItemChanged(this.b);
            }
        }

        public b() {
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TieZhiLoopActivity] */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TieZhiLoopActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) TieZhiLoopActivity.this.i.getItem(i);
            int id = view.getId();
            if (id == 2131364592) {
                var r0 = TieZhiLoopActivity.this;
                r0.l();
                LocusSetTimeDialog locusSetTimeDialog = new LocusSetTimeDialog(r0);
                locusSetTimeDialog.h(1);
                locusSetTimeDialog.g(new ViewOnClickListenerC0085b(relevancePendantBean, i));
                locusSetTimeDialog.show();
                locusSetTimeDialog.m(String.valueOf(relevancePendantBean.getLoopTime() / 1000));
                locusSetTimeDialog.n("贴纸切换时长修改");
                locusSetTimeDialog.i("请输入贴纸切换时长");
                return;
            }
            if (id != 2131364595) {
                return;
            }
            var r02 = TieZhiLoopActivity.this;
            r02.l();
            InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(r02);
            inputMarqueeDialog.h(new a(inputMarqueeDialog, relevancePendantBean, i));
            inputMarqueeDialog.show();
            inputMarqueeDialog.s("改名字");
            inputMarqueeDialog.m(relevancePendantBean.getPendantName());
            inputMarqueeDialog.k("请输入贴纸名称");
            inputMarqueeDialog.j();
            inputMarqueeDialog.q("T1", i, TieZhiLoopActivity.this.i.getItemCount());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements RadioGroup.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_tz_loop_order /* 2131363771 */:
                        TieZhiLoopActivity.this.g.setLoopMode(1);
                        break;
                    case R.id.rb_tz_loop_random /* 2131363772 */:
                        TieZhiLoopActivity.this.g.setLoopMode(2);
                        break;
                    case R.id.rb_tz_loop_sd /* 2131363773 */:
                        TieZhiLoopActivity.this.g.setLoopMode(0);
                        break;
                }
                TieZhiLoopActivity.this.i.b(TieZhiLoopActivity.this.g.getLoopMode());
                u.a().d(TieZhiLoopActivity.this.g);
                TieZhiLoopActivity.this.L();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements RadioGroup.OnCheckedChangeListener {
        public d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_tz_rx_down /* 2131363774 */:
                        TieZhiLoopActivity.this.g.setRxUpDown(1);
                        break;
                    case R.id.rb_tz_rx_up /* 2131363775 */:
                        TieZhiLoopActivity.this.g.setRxUpDown(0);
                        break;
                }
                u.a().d(TieZhiLoopActivity.this.g);
                q.a.a.c.c().l(new h(null, 6));
                TieZhiLoopActivity.this.L();
            }
        }
    }

    public static void N(Context context) {
        context.startActivity(new Intent(context, (Class<?>) TieZhiLoopActivity.class));
    }

    public final boolean J(String str) {
        Iterator<BgBean.RelevancePendantBean> it = this.h.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getPendantName())) {
                return true;
            }
        }
        return false;
    }

    public synchronized void K(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void L() {
        if (this.g != null) {
            K('L' + (this.g.getLoopMode() + "_" + this.g.getRxUpDown()));
        }
    }

    public void M(int i) {
        TieZhiEntity tieZhiEntity = this.g;
        if (tieZhiEntity != null) {
            tieZhiEntity.setRxUpDown(i);
            if (i == 0) {
                this.rgTzRxUpDown.check(R.id.rb_tz_rx_up);
            } else if (i == 1) {
                this.rgTzRxUpDown.check(R.id.rb_tz_rx_down);
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        super.finish();
        q.a.a.c.c().l(new v0(7));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_tie_zhi_loop;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.g = u.a().c();
        List<BgBean.RelevancePendantBean> list = (List) glide.c().fromJson(this.g.getPendantListJson(), new a(this).getType());
        this.h = list;
        if (list == null) {
            this.h = new ArrayList();
        }
        TieZhiLoopAdapter tieZhiLoopAdapter = new TieZhiLoopAdapter(this.h);
        this.i = tieZhiLoopAdapter;
        tieZhiLoopAdapter.addChildClickViewIds(new int[]{R.id.tv_change_name_order, R.id.tv_change_loop_time});
        this.i.setOnItemChildClickListener(new b());
        RecyclerView recyclerView = this.rvTieZhi;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.rvTieZhi.setAdapter(this.i);
        this.rgTzLoopMode.check(R.id.rb_tz_loop_sd);
        if (this.g.getLoopMode() == 1) {
            this.rgTzLoopMode.check(R.id.rb_tz_loop_order);
        } else if (this.g.getLoopMode() == 2) {
            this.rgTzLoopMode.check(R.id.rb_tz_loop_random);
        }
        this.i.b(this.g.getLoopMode());
        this.rgTzLoopMode.setOnCheckedChangeListener(new c());
        this.rgTzRxUpDown.check(R.id.rb_tz_rx_up);
        if (this.g.getRxUpDown() == 0) {
            this.rgTzRxUpDown.check(R.id.rb_tz_rx_up);
        } else if (this.g.getRxUpDown() == 1) {
            this.rgTzRxUpDown.check(R.id.rb_tz_rx_down);
        }
        this.rgTzRxUpDown.setOnCheckedChangeListener(new d());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("贴纸层设置", 2131099696);
        this.e.setIvBg(2131099961);
        this.e.f(8);
    }
}
