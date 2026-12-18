package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AllSoundEffectAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.SoundEffectSelEvent;
import com.luxin.yichuang.pop.SelSoundEffectLyricPop;
import com.luxin.yichuang.pop.SelSoundEffectResourcePop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.luxin.yichuang.ui.act.LocationSoundEffectActivity;
import com.luxin.yichuang.ui.act.PhotosActivity;
import com.luxin.yichuang.ui.act.SetGcActivity;
import com.luxin.yichuang.ui.act.SoundEffectActivity;
import com.luxin.yichuang.ui.act.SoundEffectMaterialCenterActivity;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.r_.a.d.c1;
import glide.r_.a.d.d1;
import glide.r_.a.d.e0;
import glide.r_.a.d.m0;
import glide.r_.a.d.p;
import glide.r_.a.d.r;
import glide.r_.a.d.x0;
import glide.r_.a.n.g.q;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectPlayPop extends BasePopupWindow {

    @BindView(R.id.tv_close2)
    public TextView ivClose2;

    @BindView(R.id.iv_loop_state)
    public ImageView ivLoopState;

    @BindView(R.id.iv_show_gc)
    public ImageView ivShowGc;

    @BindView(R.id.iv_yx_line)
    public ImageView ivYxLine;

    @BindView(R.id.iv_yy_line)
    public ImageView ivYyLine;
    public final AllSoundEffectAdapter k;
    public final List<SoundEffectEntity> l;

    @BindView(R.id.ll_no_yy)
    public LinearLayout llNoYy;

    @BindView(R.id.ll_sel_yy_play_set)
    public LinearLayout llSelYyPlaySet;
    public final List<SoundEffectEntity> m;
    public int n;
    public j o;
    public final List<SoundEffectEntity> p;
    public final List<SoundEffectEntity> q;
    public final Handler r;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.rl_root_view)
    public RelativeLayout rlRootView;
    public SoundEffectSetGcPop s;
    public int t;

    @BindView(R.id.tv_add)
    public TextView tvAdd;

    @BindView(R.id.tv_loop_state)
    public TextView tvLoopState;

    @BindView(R.id.tv_manage)
    public TextView tvManage;

    @BindView(R.id.tv_show_gc)
    public TextView tvShowGc;

    @BindView(R.id.tv_ty)
    public TextView tvTy;

    @BindView(R.id.tv_yx)
    public TextView tvYx;

    @BindView(R.id.tv_yx_num)
    public TextView tvYxNum;

    @BindView(R.id.tv_yy)
    public TextView tvYy;

    @BindView(R.id.tv_yy_num)
    public TextView tvYyNum;
    public String u;

    @BindView(R.id.view_no_permission)
    public View viewNoPermission;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.pop.SoundEffectPlayPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0011a implements Runnable {
            public final /* synthetic */ SoundEffectEntity a;

            public RunnableC0011a(SoundEffectEntity soundEffectEntity) {
                this.a = soundEffectEntity;
            }

            @Override // java.lang.Runnable
            public void run() {
                SoundEffectPlayPop.this.u0(this.a);
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            SoundEffectEntity soundEffectEntity = (SoundEffectEntity) SoundEffectPlayPop.this.k.getItem(i);
            switch (view.getId()) {
                case R.id.iv_play_or_stop /* 2131362650 */:
                case R.id.rl_root /* 2131363884 */:
                case R.id.tv_play_or_stop /* 2131365184 */:
                    SoundEffectPlayPop.this.u0(soundEffectEntity);
                    return;
                case R.id.iv_refresh /* 2131362689 */:
                    m0 m0Var = new m0();
                    m0Var.b(true);
                    q.a.a.c.c().l(m0Var);
                    SoundEffectPlayPop.this.r.postDelayed(new RunnableC0011a(soundEffectEntity), 60L);
                    return;
                case R.id.iv_yy_gc_have2 /* 2131362900 */:
                    SoundEffectPlayPop.this.z0(soundEffectEntity);
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BasePopupWindow.d {
        public b() {
        }

        public void onDismiss() {
            SoundEffectPlayPop.this.rlRootView.setVisibility(0);
            SoundEffectPlayPop.this.q0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ SoundEffectEntity a;

        public c(SoundEffectEntity soundEffectEntity) {
            this.a = soundEffectEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoundEffectPlayPop.this.recyclerView == null) {
                return;
            }
            e0 e0Var = new e0(this.a.getSoundEffectPath());
            e0Var.e(this.a.getSoundEffectLyricPath());
            e0Var.g(this.a.getSoundEffectType());
            e0Var.f(this.a.getId().longValue());
            q.a.a.c.c().l(e0Var);
            SoundEffectPlayPop.this.k.b(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public final /* synthetic */ SoundEffectEntity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements SelSoundEffectLyricPop.a {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.SelSoundEffectLyricPop.a
            public void a(int i) {
                SetGcActivity.N(SoundEffectPlayPop.this.i(), i, d.this.a);
            }
        }

        public d(SoundEffectEntity soundEffectEntity) {
            this.a = soundEffectEntity;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            SetGcActivity.J(SoundEffectPlayPop.this.i(), 2, this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            SelSoundEffectLyricPop selSoundEffectLyricPop = new SelSoundEffectLyricPop(SoundEffectPlayPop.this.i());
            selSoundEffectLyricPop.e0(new a());
            selSoundEffectLyricPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements SelSoundEffectLyricPop.a {
        public final /* synthetic */ SoundEffectEntity a;

        public e(SoundEffectEntity soundEffectEntity) {
            this.a = soundEffectEntity;
        }

        @Override // com.luxin.yichuang.pop.SelSoundEffectLyricPop.a
        public void a(int i) {
            SetGcActivity.N(SoundEffectPlayPop.this.i(), i, this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements SelSoundEffectResourcePop.a {
        public f() {
        }

        @Override // com.luxin.yichuang.pop.SelSoundEffectResourcePop.a
        public void a(int i) {
            if (i == 1) {
                SoundEffectMaterialCenterActivity.P(SoundEffectPlayPop.this.i());
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                LocationSoundEffectActivity.Q(SoundEffectPlayPop.this.i(), SoundEffectPlayPop.this.n);
            } else {
                glide.w_.a.h.c.c(true, false, false);
                glide.w_.a.h.c.b(100, 0);
                glide.w_.a.h.c.g = true;
                glide.w_.a.h.c.h = true;
                PhotosActivity.I(SoundEffectPlayPop.this.i(), SoundEffectActivity.class.getName());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public final /* synthetic */ SoundEffectEntity a;

        public g(SoundEffectEntity soundEffectEntity) {
            this.a = soundEffectEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoundEffectPlayPop.this.recyclerView == null) {
                return;
            }
            e0 e0Var = new e0(this.a.getSoundEffectPath());
            e0Var.e(this.a.getSoundEffectLyricPath());
            e0Var.g(this.a.getSoundEffectType());
            e0Var.f(this.a.getId().longValue());
            q.a.a.c.c().l(e0Var);
            SoundEffectPlayPop.this.k.b(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public final /* synthetic */ SoundEffectEntity a;

        public h(SoundEffectEntity soundEffectEntity) {
            this.a = soundEffectEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoundEffectPlayPop.this.recyclerView == null) {
                return;
            }
            e0 e0Var = new e0(this.a.getSoundEffectPath());
            e0Var.e(this.a.getSoundEffectLyricPath());
            e0Var.g(this.a.getSoundEffectType());
            e0Var.f(this.a.getId().longValue());
            q.a.a.c.c().l(e0Var);
            SoundEffectPlayPop.this.k.b(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public final /* synthetic */ String[] a;

        public i(String[] strArr) {
            this.a = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            long parseLong = Long.parseLong(this.a[1]);
            for (int i = 0; i < SoundEffectPlayPop.this.p.size(); i++) {
                SoundEffectEntity soundEffectEntity = (SoundEffectEntity) SoundEffectPlayPop.this.p.get(i);
                if (parseLong == -1) {
                    SoundEffectPlayPop.this.u0(soundEffectEntity);
                    return;
                } else {
                    if (soundEffectEntity.getId().longValue() == parseLong) {
                        SoundEffectPlayPop.this.u0(soundEffectEntity);
                        return;
                    }
                    if (i == SoundEffectPlayPop.this.p.size() - 1) {
                        SoundEffectPlayPop soundEffectPlayPop = SoundEffectPlayPop.this;
                        soundEffectPlayPop.u0((SoundEffectEntity) soundEffectPlayPop.p.get(0));
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface j {
        void a();

        void b();

        void c(int i);
    }

    public SoundEffectPlayPop(Context context) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        this.m = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.t = 1;
        this.u = "自定义音效" + this.t;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        this.recyclerView.setLayoutManager(new LinearLayoutManager(i()));
        AllSoundEffectAdapter allSoundEffectAdapter = new AllSoundEffectAdapter(arrayList);
        this.k = allSoundEffectAdapter;
        allSoundEffectAdapter.d(1);
        allSoundEffectAdapter.c(true);
        allSoundEffectAdapter.addChildClickViewIds(new int[]{R.id.tv_play_or_stop, R.id.iv_play_or_stop, R.id.rl_root, R.id.iv_refresh, R.id.tv_set, R.id.iv_set, R.id.iv_yy_gc_have2});
        allSoundEffectAdapter.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(allSoundEffectAdapter);
        int i2 = glide.r_.a.n.e.c;
        if (i2 == 2) {
            this.ivLoopState.setImageResource(R.drawable.icon_loop_yes);
            this.tvLoopState.setText("单曲循环");
        } else if (i2 == 0) {
            this.ivLoopState.setImageResource(R.drawable.icon_loop_no);
            this.tvLoopState.setText("列表循环");
        } else if (i2 == 1) {
            this.ivLoopState.setImageResource(R.drawable.icon_loop_sj);
            this.tvLoopState.setText("随机播放");
        }
        if (glide.r_.a.n.e.b) {
            this.ivShowGc.setImageResource(R.drawable.icon_checkbox_check);
        } else {
            this.ivShowGc.setImageResource(R.drawable.icon_checkbox_check_un);
        }
        this.r = new Handler(Looper.myLooper());
        if (!q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        if (this.s == null) {
            SoundEffectSetGcPop soundEffectSetGcPop = new SoundEffectSetGcPop(i());
            this.s = soundEffectSetGcPop;
            soundEffectSetGcPop.S(new b());
        }
        o0();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void VoicePlayFinsh(x0 x0Var) {
        this.k.b(null);
    }

    public void a0() {
        super.a0();
        this.viewNoPermission.setVisibility(8);
        this.tvTy.setVisibility(8);
        this.ivClose2.setVisibility(8);
        if (!glide.w_.a.b.b.x()) {
            if (glide.w_.a.b.b.f416f) {
                this.tvTy.setVisibility(0);
                this.tvTy.setText("SVIP功能，限时体验中");
            } else {
                this.tvTy.setVisibility(0);
                this.tvTy.setText("SVIP功能，限时体验已到期");
                this.viewNoPermission.setVisibility(0);
                this.ivClose2.setVisibility(0);
            }
        }
        o0();
    }

    public View b() {
        View e2 = e(R.layout.pop_sound_effect_play);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        super.f();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void gcChange(r rVar) {
        j jVar = this.o;
        if (jVar != null) {
            jVar.a();
        }
    }

    public final void k0() {
        this.u = "自定义音效" + this.t;
        if (this.n == 0) {
            this.u = "自定义音乐" + this.t;
        }
        if (p0(this.u)) {
            this.t++;
            k0();
        }
    }

    public void l0() {
        q.a.a.c.c().r(this);
    }

    public final void m0(boolean z) {
        glide.r_.a.n.e.b = z;
        if (z) {
            this.ivShowGc.setImageResource(R.drawable.icon_checkbox_check);
        } else {
            this.ivShowGc.setImageResource(R.drawable.icon_checkbox_check_un);
        }
        j jVar = this.o;
        if (jVar != null) {
            jVar.a();
        }
        v0("H2_" + glide.r_.a.n.e.e());
    }

    public final SoundEffectEntity n0(long j2, List<SoundEffectEntity> list) {
        if (list.size() == 0) {
            return null;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        SoundEffectEntity soundEffectEntity = list.get(new Random().nextInt(list.size()));
        return soundEffectEntity.getId().longValue() == j2 ? n0(j2, list) : soundEffectEntity;
    }

    public final void o0() {
        this.llNoYy.setVisibility(8);
        int i2 = this.n;
        if (i2 == 0) {
            this.tvYy.setTextColor(glide.w_.a.m.c.p(2131099969));
            this.tvYx.setTextColor(glide.w_.a.m.c.p(2131099815));
            this.ivYyLine.setVisibility(0);
            this.ivYxLine.setVisibility(8);
            this.tvManage.setText("歌单管理");
            this.tvAdd.setText("添加音乐");
            this.llSelYyPlaySet.setVisibility(0);
        } else if (i2 == 1) {
            this.tvYy.setTextColor(glide.w_.a.m.c.p(2131099815));
            this.tvYx.setTextColor(glide.w_.a.m.c.p(2131099969));
            this.ivYyLine.setVisibility(8);
            this.ivYxLine.setVisibility(0);
            this.tvManage.setText("音效管理");
            this.tvAdd.setText("添加音效");
            this.llSelYyPlaySet.setVisibility(8);
            this.tvShowGc.setVisibility(8);
            this.ivShowGc.setVisibility(8);
        }
        List<SoundEffectEntity> e2 = q.b().e();
        for (int size = e2.size() - 1; size >= 0; size--) {
            if (!new File(e2.get(size).getSoundEffectPath()).exists()) {
                q.b().a(e2.get(size));
                e2.remove(size);
            }
        }
        this.m.clear();
        this.m.addAll(e2);
        this.l.clear();
        this.p.clear();
        this.q.clear();
        for (SoundEffectEntity soundEffectEntity : this.m) {
            if (soundEffectEntity.getSoundEffectType() == 1) {
                this.p.add(soundEffectEntity);
            } else {
                this.q.add(soundEffectEntity);
            }
        }
        this.tvYyNum.setText(this.p.size() + "");
        this.tvYxNum.setText(this.q.size() + "");
        int i3 = this.n;
        if (i3 == 0) {
            this.l.addAll(this.p);
            if (this.p.size() == 0) {
                this.llNoYy.setVisibility(0);
            }
        } else if (i3 == 1) {
            this.l.addAll(this.q);
        }
        this.k.notifyDataSetChanged();
    }

    @OnClick({R.id.rl_yy, R.id.rl_yx, 2131362404, R.id.tv_close2, R.id.iv_loop_state, R.id.tv_loop_state, R.id.iv_show_gc, R.id.tv_show_gc, R.id.tv_add, R.id.tv_manage, R.id.view_no_permission, R.id.iv_help, R.id.tv_yy_set})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
            case R.id.tv_close2 /* 2131364616 */:
                f();
                return;
            case R.id.iv_help /* 2131362526 */:
                glide.r_.a.h.c.a(glide.r_.a.h.c.f358f);
                return;
            case R.id.iv_loop_state /* 2131362581 */:
            case R.id.tv_loop_state /* 2131365022 */:
                int i2 = glide.r_.a.n.e.c;
                glide.r_.a.n.e.c = i2 < 2 ? i2 + 1 : 0;
                q0();
                return;
            case R.id.iv_show_gc /* 2131362739 */:
            case R.id.tv_show_gc /* 2131365370 */:
                m0(!glide.r_.a.n.e.b);
                return;
            case R.id.rl_yx /* 2131363908 */:
                this.n = 1;
                o0();
                return;
            case R.id.rl_yy /* 2131363909 */:
                this.n = 0;
                o0();
                return;
            case R.id.tv_add /* 2131364289 */:
                if (this.n == 0 && !glide.w_.a.b.b.x() && this.p.size() >= 1) {
                    glide.r_.a.g.e.o();
                    return;
                }
                SelSoundEffectResourcePop selSoundEffectResourcePop = new SelSoundEffectResourcePop(i(), this.n);
                selSoundEffectResourcePop.e0(new f());
                selSoundEffectResourcePop.a0();
                return;
            case R.id.tv_manage /* 2131365031 */:
                SoundEffectActivity.Y(i(), this.n);
                return;
            case R.id.tv_yy_set /* 2131365691 */:
                this.rlRootView.setVisibility(8);
                this.s.a0();
                return;
            case R.id.view_no_permission /* 2131365783 */:
                glide.r_.a.g.e.o();
                return;
            default:
                return;
        }
    }

    public final boolean p0(String str) {
        Iterator<SoundEffectEntity> it = this.m.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getSoundEffectName())) {
                return true;
            }
        }
        return false;
    }

    public final void q0() {
        int i2 = glide.r_.a.n.e.c;
        if (i2 == 2) {
            this.ivLoopState.setImageResource(R.drawable.icon_loop_yes);
            this.tvLoopState.setText("单曲循环");
        } else if (i2 == 0) {
            this.ivLoopState.setImageResource(R.drawable.icon_loop_no);
            this.tvLoopState.setText("列表循环");
        } else if (i2 == 1) {
            this.ivLoopState.setImageResource(R.drawable.icon_loop_sj);
            this.tvLoopState.setText("随机播放");
        }
        j jVar = this.o;
        if (jVar != null) {
            jVar.b();
        }
        v0("H5_" + glide.r_.a.n.e.c());
    }

    public void r0(int i2, long j2) {
        ArrayList arrayList = new ArrayList();
        if (i2 == 0) {
            arrayList.addAll(this.p);
        } else if (i2 == 1) {
            arrayList.addAll(this.q);
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            SoundEffectEntity soundEffectEntity = (SoundEffectEntity) arrayList.get(i3);
            SoundEffectEntity soundEffectEntity2 = j2 == -1 ? soundEffectEntity : null;
            if (j2 == soundEffectEntity.getId().longValue()) {
                soundEffectEntity2 = i3 == 0 ? (SoundEffectEntity) arrayList.get(arrayList.size() - 1) : (SoundEffectEntity) arrayList.get(i3 - 1);
            }
            if (i3 == arrayList.size() - 1) {
                soundEffectEntity2 = (SoundEffectEntity) arrayList.get(0);
            }
            if (soundEffectEntity2 != null) {
                q.a.a.c.c().l(new m0());
                this.r.postDelayed(new h(soundEffectEntity2), 100L);
                return;
            }
            i3++;
        }
    }

    public void s0(int i2, long j2) {
        ArrayList arrayList = new ArrayList();
        if (i2 == 0) {
            arrayList.addAll(this.p);
        } else if (i2 == 1) {
            arrayList.addAll(this.q);
        }
        SoundEffectEntity soundEffectEntity = null;
        if (glide.r_.a.n.e.c == 0) {
            int i3 = 0;
            while (i3 < arrayList.size()) {
                SoundEffectEntity soundEffectEntity2 = arrayList.get(i3);
                if (j2 == -1) {
                    soundEffectEntity = soundEffectEntity2;
                }
                if (j2 == soundEffectEntity2.getId().longValue()) {
                    soundEffectEntity = i3 == arrayList.size() - 1 ? arrayList.get(0) : arrayList.get(i3 + 1);
                }
                if (i3 == arrayList.size() - 1) {
                    soundEffectEntity = arrayList.get(0);
                }
                if (soundEffectEntity != null) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            soundEffectEntity = n0(j2, arrayList);
        }
        if (soundEffectEntity != null) {
            q.a.a.c.c().l(new m0());
            this.r.postDelayed(new g(soundEffectEntity), 100L);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void selSoundEffect(SoundEffectSelEvent soundEffectSelEvent) {
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            if (this.m.get(i2).getId().equals(soundEffectSelEvent.getSelId())) {
                this.k.b(this.m.get(i2));
                return;
            }
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void soundEffectDbRefresh(p pVar) {
        if (pVar.a().equals("sound_effect_refresh")) {
            o0();
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public void t0(int i2, int i3, @Nullable Intent intent) {
        if (i2 != 2 || intent == null) {
            return;
        }
        for (AddBgBean addBgBean : glide.r_.a.n.c.l) {
            SoundEffectEntity soundEffectEntity = new SoundEffectEntity();
            soundEffectEntity.setSoundEffectPath(addBgBean.getAddBgOrQgLocalPath());
            this.t = this.l.size() + 1;
            k0();
            soundEffectEntity.setSoundEffectName(this.u);
            soundEffectEntity.setCreateTime(System.currentTimeMillis());
            soundEffectEntity.setOrderTime(System.currentTimeMillis());
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(soundEffectEntity.getSoundEffectPath());
                mediaPlayer.prepare();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            long duration = mediaPlayer.getDuration();
            mediaPlayer.release();
            soundEffectEntity.setSoundEffectDuration(duration);
            if (this.n == 0) {
                soundEffectEntity.setSoundEffectType(1);
            }
            this.l.add(0, soundEffectEntity);
            q.b().c(soundEffectEntity);
            this.m.add(0, soundEffectEntity);
        }
        this.k.b(null);
        this.k.notifyDataSetChanged();
        v0('s' + new Gson().toJson(q.b().e()));
    }

    public void u0(SoundEffectEntity soundEffectEntity) {
        if (soundEffectEntity == null) {
            return;
        }
        boolean z = false;
        if (glide.r_.a.n.e.a().equals(soundEffectEntity.getId()) && glide.r_.a.n.e.a.isPlay()) {
            q.a.a.c.c().l(new m0());
        } else {
            z = true;
        }
        if (z) {
            q.a.a.c.c().l(new m0());
            this.r.postDelayed(new c(soundEffectEntity), 100L);
        }
    }

    public synchronized void v0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void w0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length >= 2) {
            String str2 = split[0];
            String str3 = split[1];
            str2.hashCode();
            char c2 = 65535;
            switch (str2.hashCode()) {
                case 49:
                    if (str2.equals("1")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str2.equals("2")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str2.equals("3")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 52:
                    if (str2.equals("4")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 53:
                    if (str2.equals("5")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 54:
                    if (str2.equals("6")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 55:
                    if (str2.equals("7")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 56:
                    if (str2.equals("8")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 57:
                    if (str2.equals("9")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1567:
                    if (str2.equals("10")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 1568:
                    if (str2.equals("11")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 1569:
                    if (str2.equals("12")) {
                        c2 = 11;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    j jVar = this.o;
                    if (jVar != null) {
                        jVar.c(Integer.parseInt(str3));
                        this.s.r0(Integer.parseInt(str3));
                        return;
                    }
                    return;
                case 1:
                    if (TextUtils.equals(str3, "0")) {
                        m0(false);
                    } else if (TextUtils.equals(str3, "1")) {
                        m0(true);
                    }
                    this.s.l0();
                    return;
                case 2:
                    if (split.length == 4) {
                        long parseLong = Long.parseLong(split[2]);
                        int parseInt = Integer.parseInt(split[3]);
                        if (TextUtils.equals(str3, "0")) {
                            r0(parseInt, parseLong);
                            return;
                        } else {
                            if (TextUtils.equals(str3, "1")) {
                                s0(parseInt, parseLong);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                case 3:
                    if (split.length == 3) {
                        long parseLong2 = Long.parseLong(split[1]);
                        int parseInt2 = Integer.parseInt(split[2]);
                        if (parseInt2 == 0) {
                            for (int i2 = 0; i2 < this.p.size(); i2++) {
                                SoundEffectEntity soundEffectEntity = this.p.get(i2);
                                if (parseLong2 == -1) {
                                    u0(soundEffectEntity);
                                    return;
                                } else if (soundEffectEntity.getId().longValue() == parseLong2) {
                                    u0(soundEffectEntity);
                                    return;
                                } else {
                                    if (i2 == this.p.size() - 1) {
                                        u0(this.p.get(0));
                                    }
                                }
                            }
                            return;
                        }
                        if (parseInt2 == 1) {
                            for (int i3 = 0; i3 < this.q.size(); i3++) {
                                SoundEffectEntity soundEffectEntity2 = this.q.get(i3);
                                if (parseLong2 == -1) {
                                    u0(soundEffectEntity2);
                                    return;
                                } else if (soundEffectEntity2.getId().longValue() == parseLong2) {
                                    u0(soundEffectEntity2);
                                    return;
                                } else {
                                    if (i3 == this.q.size() - 1) {
                                        u0(this.q.get(0));
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 4:
                    if (TextUtils.equals(str3, "0")) {
                        glide.r_.a.n.e.c = 0;
                    } else if (TextUtils.equals(str3, "1")) {
                        glide.r_.a.n.e.c = 1;
                    } else if (TextUtils.equals(str3, "2")) {
                        glide.r_.a.n.e.c = 2;
                    }
                    q0();
                    this.s.p0();
                    return;
                case 5:
                    m0 m0Var = new m0();
                    m0Var.b(true);
                    q.a.a.c.c().l(m0Var);
                    this.r.postDelayed(new i(split), 60L);
                    return;
                case 6:
                    m0 m0Var2 = new m0();
                    m0Var2.b(true);
                    q.a.a.c.c().l(m0Var2);
                    v0("H4_-1_0");
                    return;
                case 7:
                    this.s.m0(Integer.parseInt(str3));
                    return;
                case '\b':
                    this.s.n0(Integer.parseInt(str3));
                    return;
                case '\t':
                    this.s.k0(Integer.parseInt(str3));
                    return;
                case '\n':
                    this.s.o0(str3);
                    return;
                case 11:
                    this.s.q0(Integer.parseInt(str3));
                    return;
                default:
                    return;
            }
        }
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }

    public void x0(j jVar) {
        this.o = jVar;
    }

    public void y0(int i2) {
        this.s.r0(i2);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void yyDeleteEvent(c1 c1Var) {
        o0();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void yyPlayOrStopRefresh(d1 d1Var) {
        AllSoundEffectAdapter allSoundEffectAdapter = this.k;
        if (allSoundEffectAdapter != null) {
            allSoundEffectAdapter.notifyDataSetChanged();
        }
    }

    public final void z0(SoundEffectEntity soundEffectEntity) {
        if (!new File(soundEffectEntity.getSoundEffectLyricPath()).exists()) {
            SelSoundEffectLyricPop selSoundEffectLyricPop = new SelSoundEffectLyricPop(i());
            selSoundEffectLyricPop.e0(new e(soundEffectEntity));
            selSoundEffectLyricPop.a0();
            return;
        }
        TipPop tipPop = new TipPop(i());
        tipPop.s0();
        tipPop.l0("是否要调整音乐歌词？");
        tipPop.i0("编辑");
        tipPop.j0("更换");
        tipPop.p0(new d(soundEffectEntity));
        tipPop.a0();
    }
}
