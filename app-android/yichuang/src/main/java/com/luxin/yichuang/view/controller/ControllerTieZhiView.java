package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TieZhiAdapter;
import com.luxin.yichuang.adapter.TzClassAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.r_.a.d.j;
import glide.r_.a.d.w;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerTieZhiView extends LinearLayout {
    public final TzClassAdapter a;
    public int b;
    public final List<PendantClassifyEntity> c;
    public final TieZhiAdapter d;
    public BgBean.RelevancePendantBean e;

    /* renamed from: f, reason: collision with root package name */
    public final List<BgBean.RelevancePendantBean> f221f;

    @BindView(R.id.iv_btn_pendant_sound)
    public ImageView ivBtnPendantSound;

    @BindView(R.id.rg_tz_rx_up_down)
    public RadioGroup rgTzRxUpDown;

    @BindView(R.id.rv_tie_zhi)
    public RecyclerView rvTieZhi;

    @BindView(R.id.rv_tz_classify)
    public RecyclerView rvTzClassify;

    @BindView(R.id.tv_btn_pendant_hide)
    public TextView tvBtnPendantHide;

    @BindView(R.id.tv_btn_pendant_pause_play)
    public TextView tvBtnPendantPausePlay;

    @BindView(R.id.tv_show_loop_des)
    public TextView tvShowLoopDes;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            ControllerTieZhiView.this.b = i;
            if (ControllerTieZhiView.this.a.b() != i) {
                ControllerTieZhiView.this.a.c(i);
                ControllerTieZhiView.this.a.notifyDataSetChanged();
                ControllerTieZhiView.this.setClassifyData();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {
        public b() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            n.W().A0((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a((BgBean.RelevancePendantBean) ControllerTieZhiView.this.d.getItem(i)), PendantCustomEntity.class));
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
                    case R.id.rb_tz_rx_down /* 2131363774 */:
                        ControllerTieZhiView.this.e(625);
                        return;
                    case R.id.rb_tz_rx_up /* 2131363775 */:
                        ControllerTieZhiView.this.e(624);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<Long>> {
        public d(ControllerTieZhiView controllerTieZhiView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerTieZhiView.this.e(620);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerTieZhiView.this.e(621);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<BgBean.RelevancePendantBean>> {
        public g(ControllerTieZhiView controllerTieZhiView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<PendantClassifyEntity>> {
        public h(ControllerTieZhiView controllerTieZhiView) {
        }
    }

    public ControllerTieZhiView(@NonNull Context context) {
        this(context, null);
    }

    public final void e(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void f(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @OnClick({R.id.fl_btn_pendant_sound, R.id.tv_btn_pendant_hide, R.id.tv_btn_pendant_pause_play, R.id.tv_btn_change_pendant})
    public void onClick(View view) {
        e0.a(getContext(), 90);
        switch (view.getId()) {
            case R.id.fl_btn_pendant_sound /* 2131362159 */:
                if (this.e == null) {
                    q.a.a.c.c().l(new j("没有使用中的贴纸"));
                    return;
                }
                f(6 + glide.w_.a.m.f.a(this.e));
                this.ivBtnPendantSound.postDelayed(new e(), 120L);
                return;
            case R.id.tv_btn_change_pendant /* 2131364431 */:
                BgBean.RelevancePendantBean relevancePendantBean = this.e;
                if (relevancePendantBean != null) {
                    String a2 = glide.w_.a.m.f.a(relevancePendantBean);
                    f(6 + a2);
                    PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(a2, PendantCustomEntity.class);
                    n.W().I0();
                    n.W().V().B(null, pendantCustomEntity, 0);
                    return;
                }
                q.a.a.c.c().l(new j("没有使用中的贴纸"));
                return;
            case R.id.tv_btn_pendant_hide /* 2131364496 */:
                BgBean.RelevancePendantBean relevancePendantBean2 = this.e;
                if (relevancePendantBean2 == null) {
                    q.a.a.c.c().l(new j("没有使用中的贴纸"));
                    return;
                } else {
                    if (relevancePendantBean2 != null) {
                        n.W().A0((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(relevancePendantBean2), PendantCustomEntity.class));
                        return;
                    }
                    return;
                }
            case R.id.tv_btn_pendant_pause_play /* 2131364502 */:
                BgBean.RelevancePendantBean relevancePendantBean3 = this.e;
                if (relevancePendantBean3 == null) {
                    q.a.a.c.c().l(new j("没有使用中的贴纸"));
                    return;
                }
                if (!glide.w_.a.m.e.v(relevancePendantBean3.getPendantBgPath())) {
                    n.W().W0("当前贴纸是图片，不可播放/暂停");
                    return;
                }
                f(6 + glide.w_.a.m.f.a(this.e));
                this.ivBtnPendantSound.postDelayed(new f(), 120L);
                return;
            default:
                return;
        }
    }

    public void setClassifyData() {
        ArrayList arrayList = new ArrayList();
        if (this.b == 0) {
            arrayList.addAll(this.f221f);
        } else {
            int size = this.c.size();
            int i = this.b;
            PendantClassifyEntity pendantClassifyEntity = size > i ? this.c.get(i) : null;
            if (pendantClassifyEntity != null && !TextUtils.isEmpty(pendantClassifyEntity.getPendantClassifyListIdsJson())) {
                for (Long l : new ArrayList((List) glide.w_.a.m.f.c().fromJson(pendantClassifyEntity.getPendantClassifyListIdsJson(), new d(this).getType()))) {
                    Iterator<BgBean.RelevancePendantBean> it = this.f221f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            BgBean.RelevancePendantBean next = it.next();
                            if (l != null && l.equals(Long.valueOf(next.getId()))) {
                                arrayList.add(next);
                                break;
                            }
                        }
                    }
                }
            }
        }
        TieZhiAdapter tieZhiAdapter = this.d;
        if (tieZhiAdapter != null) {
            tieZhiAdapter.setList(arrayList);
        }
    }

    public void setLiveCmdEvent(w wVar) {
        String str;
        String c2 = wVar.c();
        boolean z = false;
        if (wVar.d() == 19 && !TextUtils.isEmpty(c2)) {
            this.e = null;
            List list = (List) glide.w_.a.m.f.c().fromJson(c2, new g(this).getType());
            if (list == null) {
                list = new ArrayList();
            }
            this.f221f.clear();
            this.f221f.addAll(list);
            setClassifyData();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) it.next();
                if (relevancePendantBean.isSel()) {
                    this.e = relevancePendantBean;
                    this.ivBtnPendantSound.setImageResource(relevancePendantBean.isOpenVoice() ? R.drawable.ic_float_layers_sound_no_bg : R.drawable.icon_float_soud_off);
                    this.tvBtnPendantPausePlay.setText(this.e.isPlay() ? "暂停" : "播放");
                    PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.e), PendantCustomEntity.class);
                    if (pendantCustomEntity != null) {
                        n.W().V().G(pendantCustomEntity);
                    }
                    z = true;
                }
            }
            if (z) {
                return;
            }
            n.W().V().w();
            return;
        }
        if (wVar.d() == 12 && !TextUtils.isEmpty(c2)) {
            List<PendantClassifyEntity> list2 = (List) glide.w_.a.m.f.c().fromJson(c2, new h(this).getType());
            if (list2 == null) {
                list2 = new ArrayList();
            }
            PendantClassifyEntity pendantClassifyEntity = new PendantClassifyEntity();
            pendantClassifyEntity.setPendantClassifyName("全部贴纸");
            this.c.clear();
            this.c.add(pendantClassifyEntity);
            for (PendantClassifyEntity pendantClassifyEntity2 : list2) {
                if (pendantClassifyEntity2.getType() == 1) {
                    this.c.add(pendantClassifyEntity2);
                }
            }
            if (this.c.size() <= this.b) {
                this.b = 0;
            }
            TzClassAdapter tzClassAdapter = this.a;
            if (tzClassAdapter != null) {
                tzClassAdapter.c(this.b);
                this.a.notifyDataSetChanged();
            }
            setClassifyData();
            return;
        }
        if (wVar.d() != 20 || TextUtils.isEmpty(c2)) {
            return;
        }
        String[] split = c2.split("_");
        if (split.length >= 2) {
            int parseInt = Integer.parseInt(split[0]);
            int parseInt2 = Integer.parseInt(split[1]);
            n.W().V().setTzShowRxTopOrBottom(parseInt2);
            if (parseInt2 == 0) {
                this.rgTzRxUpDown.check(R.id.rb_tz_rx_up);
                str = "显示在人前/";
            } else if (parseInt2 != 1) {
                str = "";
            } else {
                this.rgTzRxUpDown.check(R.id.rb_tz_rx_down);
                str = "显示在人后/";
            }
            if (parseInt == 0) {
                str = str + "手动切换";
            } else if (parseInt == 1) {
                str = str + "顺序轮播";
            } else if (parseInt == 2) {
                str = str + "随机轮播";
            }
            this.tvShowLoopDes.setText(str);
        }
    }

    public ControllerTieZhiView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerTieZhiView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.f221f = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_tie_zhi, (ViewGroup) this, true));
        this.rvTzClassify.setLayoutManager(new LinearLayoutManager(context));
        TzClassAdapter tzClassAdapter = new TzClassAdapter(arrayList);
        this.a = tzClassAdapter;
        tzClassAdapter.c(0);
        this.b = 0;
        tzClassAdapter.setOnItemClickListener(new a());
        this.rvTzClassify.setAdapter(tzClassAdapter);
        this.rvTieZhi.setLayoutManager(new GridLayoutManager(getContext(), 3));
        TieZhiAdapter tieZhiAdapter = new TieZhiAdapter(new ArrayList());
        this.d = tieZhiAdapter;
        tieZhiAdapter.setOnItemClickListener(new b());
        this.rvTieZhi.setAdapter(tieZhiAdapter);
        this.rgTzRxUpDown.check(R.id.rb_tz_rx_up);
        this.rgTzRxUpDown.setOnCheckedChangeListener(new c());
    }
}
