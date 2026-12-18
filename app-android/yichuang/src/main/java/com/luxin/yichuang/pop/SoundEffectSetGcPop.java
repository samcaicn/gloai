package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.GcTTFAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.GcSetBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.view.ColorBarView;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import glide.r_.a.d.s;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectSetGcPop extends BasePopupWindow {

    @BindView(R.id.colorBarView)
    public ColorBarView colorBarView;
    public final String k;
    public final GcSetBean l;
    public final GcTTFAdapter m;
    public int n;
    public boolean o;

    @BindView(R.id.rg_gc_line)
    public RadioGroup rgGcLine;

    @BindView(R.id.rg_gc_show_type)
    public RadioGroup rgGcShowType;

    @BindView(R.id.rg_loop_sel)
    public RadioGroup rgLoopSel;

    @BindView(R.id.rv_gc_text_type)
    public RecyclerView rvGcTextType;

    @BindView(R.id.seek_bar_gc_size)
    public SeekBar seekBarGcSize;

    @BindView(R.id.seek_bar_sound_effec_volume)
    public SeekBar seekBarSoundEffecVolume;

    @BindView(R.id.switch_gc)
    public Switch switchGc;

    @BindView(R.id.tv_gc_size)
    public TextView tvGcSize;

    @BindView(R.id.tv_sound_effec_volume_num)
    public TextView tvSoundEffecVolumeNum;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                SoundEffectSetGcPop.this.n = i;
                SoundEffectSetGcPop.this.l.setGcTextSize(SoundEffectSetGcPop.this.n);
                s sVar = new s();
                sVar.n(SoundEffectSetGcPop.this.n);
                sVar.m(7);
                q.a.a.c.c().l(sVar);
                SoundEffectSetGcPop.this.tvSoundEffecVolumeNum.setText(SoundEffectSetGcPop.this.n + "");
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements RadioGroup.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_loop_one /* 2131363748 */:
                        glide.r_.a.n.e.c = 2;
                        break;
                    case R.id.rb_loop_order /* 2131363749 */:
                        glide.r_.a.n.e.c = 0;
                        break;
                    case R.id.rb_loop_random /* 2131363750 */:
                        glide.r_.a.n.e.c = 1;
                        break;
                }
                s sVar = new s();
                sVar.m(1);
                q.a.a.c.c().l(sVar);
                SoundEffectSetGcPop.this.j0("H5_" + glide.r_.a.n.e.c());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton != null && compoundButton.isPressed()) {
                glide.r_.a.n.e.b = z;
                s sVar = new s();
                sVar.m(2);
                q.a.a.c.c().l(sVar);
                SoundEffectSetGcPop.this.j0("H2_" + glide.r_.a.n.e.e());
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
                    case R.id.rb_gc_line_double /* 2131363717 */:
                        SoundEffectSetGcPop.this.l.setGcLineType(1);
                        break;
                    case R.id.rb_gc_line_one /* 2131363718 */:
                        SoundEffectSetGcPop.this.l.setGcLineType(0);
                        break;
                }
                s sVar = new s();
                sVar.i(SoundEffectSetGcPop.this.l.getGcLineType());
                sVar.m(3);
                q.a.a.c.c().l(sVar);
                SoundEffectSetGcPop.this.j0("H12_" + SoundEffectSetGcPop.this.l.getGcLineType());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements RadioGroup.OnCheckedChangeListener {
        public e() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_gc_show_h /* 2131363719 */:
                        SoundEffectSetGcPop.this.l.setGcShowType(0);
                        break;
                    case R.id.rb_gc_show_z /* 2131363720 */:
                        SoundEffectSetGcPop.this.l.setGcShowType(1);
                        break;
                }
                s sVar = new s();
                sVar.j(SoundEffectSetGcPop.this.l.getGcShowType());
                sVar.m(8);
                q.a.a.c.c().l(sVar);
                SoundEffectSetGcPop.this.j0("H11_" + SoundEffectSetGcPop.this.l.getGcShowType());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements SeekBar.OnSeekBarChangeListener {
        public f() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                SoundEffectSetGcPop.this.l.setGcTextSize(i);
                s sVar = new s();
                sVar.k(i);
                sVar.m(4);
                q.a.a.c.c().l(sVar);
                SoundEffectSetGcPop.this.tvGcSize.setText(i + "");
                SoundEffectSetGcPop.this.j0("H9_" + SoundEffectSetGcPop.this.l.getGcTextSize());
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements ColorBarView.a {
        public g() {
        }

        @Override // com.luxin.yichuang.view.ColorBarView.a
        public void a(int i) {
            SoundEffectSetGcPop.this.l.setGcColor(i);
            s sVar = new s();
            sVar.m(5);
            sVar.h(i);
            q.a.a.c.c().l(sVar);
            SoundEffectSetGcPop.this.j0("H10_" + SoundEffectSetGcPop.this.l.getGcColor());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ List a;

        public h(List list) {
            this.a = list;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            SoundEffectSetGcPop.this.o0((String) this.a.get(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends l {
        public final /* synthetic */ BaseActivity a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String e;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.a.C("正在下载，当前进度：" + this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.a.o();
                SoundEffectSetGcPop.this.m.c(i.this.e);
                s sVar = new s();
                sVar.m(6);
                sVar.l(i.this.e);
                q.a.a.c.c().l(sVar);
                SoundEffectSetGcPop.this.l.setGcTextType(i.this.e);
                SoundEffectSetGcPop.this.j0("H11_" + SoundEffectSetGcPop.this.l.getGcTextType());
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.a.o();
                glide.w_.a.m.b.f("下载失败！");
            }
        }

        public i(BaseActivity baseActivity, String str, String str2, String str3) {
            this.a = baseActivity;
            this.b = str;
            this.c = str2;
            this.e = str3;
        }

        public void onComplete() {
            SoundEffectSetGcPop soundEffectSetGcPop = SoundEffectSetGcPop.this;
            if (soundEffectSetGcPop.rvGcTextType == null) {
                return;
            }
            soundEffectSetGcPop.o = false;
            glide.w_.a.m.e.A(this.b, this.c);
            this.a.m().post(new b());
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            SoundEffectSetGcPop soundEffectSetGcPop = SoundEffectSetGcPop.this;
            if (soundEffectSetGcPop.rvGcTextType == null) {
                return;
            }
            soundEffectSetGcPop.o = false;
            this.a.m().post(new c());
            glide.t_.a.f.b("onFail:" + th);
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (SoundEffectSetGcPop.this.rvGcTextType == null || eVar.c() <= 0) {
                return;
            }
            this.a.m().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    public SoundEffectSetGcPop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        String str = i().getExternalFilesDir("data_info") + File.separator + "gc_config.txt";
        this.k = str;
        String z = glide.w_.a.m.e.z(str);
        if (!TextUtils.isEmpty(z)) {
            this.l = (GcSetBean) glide.w_.a.m.f.c().fromJson(z, GcSetBean.class);
        } else {
            this.l = new GcSetBean();
        }
        this.seekBarSoundEffecVolume.setOnSeekBarChangeListener(new a());
        this.rgLoopSel.setOnCheckedChangeListener(new b());
        this.switchGc.setOnCheckedChangeListener(new c());
        this.rgGcLine.setOnCheckedChangeListener(new d());
        this.rgGcShowType.setOnCheckedChangeListener(new e());
        this.seekBarGcSize.setOnSeekBarChangeListener(new f());
        this.colorBarView.setOnColorChangerListener(new g());
        this.rvGcTextType.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        ArrayList arrayList = new ArrayList();
        arrayList.add("默认字体");
        arrayList.add("站酷黄油体");
        arrayList.add("仓耳渔阳体");
        arrayList.add("站酷快乐体");
        arrayList.add("幼圆字体");
        arrayList.add("优设标题黑");
        GcTTFAdapter gcTTFAdapter = new GcTTFAdapter(arrayList);
        this.m = gcTTFAdapter;
        gcTTFAdapter.setOnItemClickListener(new h(arrayList));
        this.rvGcTextType.setAdapter(gcTTFAdapter);
        gcTTFAdapter.c(this.l.getGcTextType());
    }

    public void a0() {
        super.a0();
        l0();
        p0();
        if (this.l.getGcLineType() == 0) {
            this.rgGcLine.check(R.id.rb_gc_line_one);
        } else if (this.l.getGcLineType() == 1) {
            this.rgGcLine.check(R.id.rb_gc_line_double);
        }
        if (this.l.getGcShowType() == 0) {
            this.rgGcShowType.check(R.id.rb_gc_show_h);
        } else if (this.l.getGcShowType() == 1) {
            this.rgGcShowType.check(R.id.rb_gc_show_z);
        }
        this.tvGcSize.setText(this.l.getGcTextSize() + "");
        this.seekBarGcSize.setProgress(this.l.getGcTextSize());
        this.colorBarView.setCurrentColor(this.l.getGcColor());
    }

    public View b() {
        View e2 = e(R.layout.pop_sound_effect_set_gc);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public synchronized void j0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void k0(int i2) {
        if (i2 > 0) {
            i2 = Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
        }
        this.l.setGcColor(i2);
        this.colorBarView.setCurrentColor(this.l.getGcColor());
        s sVar = new s();
        sVar.m(5);
        sVar.h(i2);
        q.a.a.c.c().l(sVar);
    }

    public void l0() {
        this.switchGc.setChecked(glide.r_.a.n.e.b);
    }

    public void m0(int i2) {
        if (i2 == 0) {
            this.rgGcLine.check(R.id.rb_gc_line_one);
        } else if (i2 == 1) {
            this.rgGcLine.check(R.id.rb_gc_line_double);
        }
        this.l.setGcLineType(i2);
        s sVar = new s();
        sVar.i(this.l.getGcLineType());
        sVar.m(3);
        q.a.a.c.c().l(sVar);
    }

    public void n0(int i2) {
        this.l.setGcTextSize(i2);
        this.tvGcSize.setText(this.l.getGcTextSize() + "");
        this.seekBarGcSize.setProgress(this.l.getGcTextSize());
        s sVar = new s();
        sVar.k(i2);
        sVar.m(4);
        q.a.a.c.c().l(sVar);
    }

    public void o0(String str) {
        if (this.o || TextUtils.equals(str, this.m.b())) {
            return;
        }
        if (TextUtils.equals(str, "默认字体")) {
            this.m.c(str);
            s sVar = new s();
            sVar.m(6);
            sVar.l(str);
            q.a.a.c.c().l(sVar);
            this.l.setGcTextType(str);
            j0("H11_" + this.l.getGcTextType());
            return;
        }
        String tTFPath = this.l.getTTFPath(i(), str);
        String str2 = tTFPath + ".temp";
        String tTFDownloadUrl = this.l.getTTFDownloadUrl(str);
        BaseActivity baseActivity = (BaseActivity) glide.w_.a.b.c.i().j();
        if (!glide.w_.a.m.e.r(tTFPath)) {
            this.o = true;
            baseActivity.C("正在下载，请稍后...");
            m.j().f();
            glide.w_.a.m.c.e(str2);
            m.j().s(new File(str2));
            m.j().r(tTFDownloadUrl, new i(baseActivity, str2, tTFPath, str));
            return;
        }
        this.m.c(str);
        s sVar2 = new s();
        sVar2.m(6);
        sVar2.l(str);
        q.a.a.c.c().l(sVar2);
        this.l.setGcTextType(str);
        j0("H11_" + this.l.getGcTextType());
    }

    @OnClick({R.id.tv_close, R.id.iv_sound_effect_sub, R.id.iv_sound_effect_add})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_sound_effect_add /* 2131362752 */:
                int i2 = this.n;
                if (i2 < 100) {
                    this.n = i2 + 1;
                    this.tvSoundEffecVolumeNum.setText(this.n + "");
                    this.seekBarSoundEffecVolume.setProgress(this.n);
                    s sVar = new s();
                    sVar.n(this.n);
                    sVar.m(7);
                    q.a.a.c.c().l(sVar);
                    return;
                }
                return;
            case R.id.iv_sound_effect_sub /* 2131362753 */:
                int i3 = this.n;
                if (i3 > 0) {
                    this.n = i3 - 1;
                    this.tvSoundEffecVolumeNum.setText(this.n + "");
                    this.seekBarSoundEffecVolume.setProgress(this.n);
                    s sVar2 = new s();
                    sVar2.n(this.n);
                    sVar2.m(7);
                    q.a.a.c.c().l(sVar2);
                    return;
                }
                return;
            case R.id.tv_close /* 2131364615 */:
                f();
                return;
            default:
                return;
        }
    }

    public void onDismiss() {
        super.onDismiss();
        glide.w_.a.m.e.D(this.k, glide.w_.a.m.f.a(this.l));
    }

    public void p0() {
        int i2 = glide.r_.a.n.e.c;
        if (i2 == 2) {
            this.rgLoopSel.check(R.id.rb_loop_one);
        } else if (i2 == 0) {
            this.rgLoopSel.check(R.id.rb_loop_order);
        } else if (i2 == 1) {
            this.rgLoopSel.check(R.id.rb_loop_random);
        }
    }

    public void q0(int i2) {
        if (i2 == 0) {
            this.rgGcShowType.check(R.id.rb_gc_show_h);
        } else if (i2 == 1) {
            this.rgGcShowType.check(R.id.rb_gc_show_z);
        }
        this.l.setGcShowType(i2);
        s sVar = new s();
        sVar.j(this.l.getGcShowType());
        sVar.m(8);
        q.a.a.c.c().l(sVar);
    }

    public void r0(int i2) {
        this.seekBarSoundEffecVolume.setProgress(i2);
        this.tvSoundEffecVolumeNum.setText(i2 + "");
        this.n = i2;
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
