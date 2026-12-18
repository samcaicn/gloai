package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AllSoundEffectAdapter;
import com.luxin.yichuang.adapter.FloatSoundEffectAdapter;
import com.luxin.yichuang.adapter.GcTTFAdapter2;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.luxin.yichuang.view.ColorBarView;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatSoundEffectView extends FrameLayout {
    public final GcTTFAdapter2 a;
    public final Context b;
    public List<SoundEffectEntity> c;

    @BindView(R.id.colorBarView)
    public ColorBarView colorBarView;
    public final List<SoundEffectEntity> d;
    public FloatSoundEffectAdapter e;

    @BindView(R.id.et_search)
    public EditText etSearch;

    /* renamed from: f, reason: collision with root package name */
    public AllSoundEffectAdapter f180f;

    @BindView(R.id.fl_btn_dound_sub)
    public FrameLayout flBtnDoundSub;

    @BindView(R.id.fl_btn_sound_add)
    public FrameLayout flBtnSoundAdd;

    @BindView(R.id.fl_btn_stop_play)
    public FrameLayout flBtnStopPlay;
    public final List<SoundEffectEntity> g;
    public final List<SoundEffectEntity> h;
    public int i;

    @BindView(R.id.iv_gc_show_hide)
    public ImageView ivGcShowHide;

    @BindView(R.id.iv_loop_no_or_yes)
    public ImageView ivLoopNoOrYes;

    @BindView(R.id.iv_play_or_stop)
    public ImageView ivPlayOrStop;
    public boolean j;
    public int k;
    public boolean l;

    @BindView(R.id.ll_gc_set)
    public LinearLayout llGcSet;

    @BindView(R.id.ll_gc_show_hide)
    public LinearLayout llGcShowHide;

    @BindView(R.id.ll_loop_no_or_yes)
    public LinearLayout llLoopNoOrYes;

    @BindView(R.id.ll_no_yy)
    public LinearLayout llNoYy;

    @BindView(R.id.ll_play_or_stop)
    public LinearLayout llPlayOrStop;

    @BindView(R.id.ll_yx)
    public LinearLayout llYx;

    @BindView(R.id.ll_yy)
    public LinearLayout llYy;

    @BindView(R.id.ll_yy_last)
    public LinearLayout llYyLast;

    @BindView(R.id.ll_yy_next)
    public LinearLayout llYyNext;

    @BindView(R.id.ll_yy_set)
    public LinearLayout llYySet;
    public long m;
    public long n;
    public int o;
    public String p;
    public int q;

    @BindView(R.id.rg_gc_line)
    public RadioGroup rgGcLine;

    @BindView(R.id.rg_gc_show_type)
    public RadioGroup rgGcShowType;

    @BindView(R.id.rg_loop_sel)
    public RadioGroup rgLoopSel;

    @BindView(R.id.rv_gc_text_type)
    public RecyclerView rvGcTextType;

    @BindView(R.id.rv_sound_effect)
    public RecyclerView rvSoundEffect;

    @BindView(R.id.rv_yy)
    public RecyclerView rvYy;

    @BindView(R.id.seek_bar_gc_size)
    public SeekBar seekBarGcSize;

    @BindView(R.id.seek_bar_voice)
    public SeekBar seekBarVoice;

    @BindView(R.id.switch_gc)
    public Switch switchGc;

    @BindView(R.id.tv_btn_release)
    public TextView tvBtnRelease;

    @BindView(R.id.tv_gc_show_hide)
    public TextView tvGcShowHide;

    @BindView(R.id.tv_gc_size)
    public TextView tvGcSize;

    @BindView(R.id.tv_loop_no_or_yes)
    public TextView tvLoopNoOrYes;

    @BindView(R.id.tv_play_or_stop)
    public TextView tvPlayOrStop;

    @BindView(R.id.tv_sel_yx)
    public TextView tvSelYx;

    @BindView(R.id.tv_sel_yy)
    public TextView tvSelYy;

    @BindView(R.id.tv_ty)
    public TextView tvTy;

    @BindView(R.id.tv_voice_num)
    public TextView tvVoiceNum;

    @BindView(R.id.tv_volume_desc)
    public TextView tvVolumeDesc;

    @BindView(R.id.view_no_permission)
    public View viewNoPermission;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131365057) {
                return;
            }
            e0.a(view.getContext(), 90);
            FloatSoundEffectView.this.v("w" + ((SoundEffectEntity) FloatSoundEffectView.this.c.get(i)).getId());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {
        public b() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            SoundEffectEntity soundEffectEntity = (SoundEffectEntity) FloatSoundEffectView.this.f180f.getItem(i);
            switch (view.getId()) {
                case R.id.iv_play_or_stop /* 2131362650 */:
                case R.id.rl_root /* 2131363884 */:
                case R.id.tv_play_or_stop /* 2131365184 */:
                    if (FloatSoundEffectView.this.i != 0) {
                        if (FloatSoundEffectView.this.i == 1) {
                            FloatSoundEffectView.this.v("I4_" + soundEffectEntity.getId() + "_1");
                            return;
                        }
                        return;
                    }
                    FloatSoundEffectView.this.v("I4_" + soundEffectEntity.getId() + "_0");
                    return;
                case R.id.iv_release /* 2131362690 */:
                    FloatSoundEffectView.this.v("I7_" + soundEffectEntity.getId());
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<SoundEffectEntity>> {
        public c(FloatSoundEffectView floatSoundEffectView) {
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
                    case R.id.rb_loop_one /* 2131363748 */:
                        FloatSoundEffectView.this.k = 2;
                        break;
                    case R.id.rb_loop_order /* 2131363749 */:
                        FloatSoundEffectView.this.k = 0;
                        break;
                    case R.id.rb_loop_random /* 2131363750 */:
                        FloatSoundEffectView.this.k = 1;
                        break;
                }
                FloatSoundEffectView.this.q();
                FloatSoundEffectView.this.v("I5_" + FloatSoundEffectView.this.k);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements CompoundButton.OnCheckedChangeListener {
        public e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton != null && compoundButton.isPressed()) {
                FloatSoundEffectView.this.j = z;
                FloatSoundEffectView.this.s();
                FloatSoundEffectView.this.v("I2_" + (FloatSoundEffectView.this.j ? 1 : 0));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements RadioGroup.OnCheckedChangeListener {
        public f() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_gc_line_double /* 2131363717 */:
                        FloatSoundEffectView.this.o = 1;
                        break;
                    case R.id.rb_gc_line_one /* 2131363718 */:
                        FloatSoundEffectView.this.o = 0;
                        break;
                }
                FloatSoundEffectView.this.v("I8_" + FloatSoundEffectView.this.o);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements RadioGroup.OnCheckedChangeListener {
        public g() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_gc_show_h /* 2131363719 */:
                        FloatSoundEffectView.this.q = 0;
                        break;
                    case R.id.rb_gc_show_z /* 2131363720 */:
                        FloatSoundEffectView.this.q = 1;
                        break;
                }
                FloatSoundEffectView.this.v("I12_" + FloatSoundEffectView.this.q);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements SeekBar.OnSeekBarChangeListener {
        public h() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                FloatSoundEffectView.this.tvGcSize.setText(i + "");
                FloatSoundEffectView.this.v("I9_" + i);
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
    public class i implements ColorBarView.a {
        public i() {
        }

        @Override // com.luxin.yichuang.view.ColorBarView.a
        public void a(int i) {
            FloatSoundEffectView.this.v("I10_" + i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ List a;

        public j(List list) {
            this.a = list;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            String str = (String) this.a.get(i);
            FloatSoundEffectView.this.v("I11_" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements TextWatcher {
        public k() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            FloatSoundEffectView.this.t();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements SeekBar.OnSeekBarChangeListener {
        public l() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            FloatSoundEffectView.this.tvVolumeDesc.setText("音效\n音量\n" + progress);
            FloatSoundEffectView.this.tvVoiceNum.setText("音量 " + progress);
            FloatSoundEffectView.this.v("I1_" + progress);
        }
    }

    public FloatSoundEffectView(@NonNull Context context) {
        super(context);
        this.d = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.m = -1L;
        this.n = -1L;
        this.b = context;
        p();
        this.llGcSet.setVisibility(8);
        this.rgLoopSel.setOnCheckedChangeListener(new d());
        this.switchGc.setOnCheckedChangeListener(new e());
        this.rgGcLine.setOnCheckedChangeListener(new f());
        this.rgGcShowType.setOnCheckedChangeListener(new g());
        this.seekBarGcSize.setOnSeekBarChangeListener(new h());
        this.colorBarView.setOnColorChangerListener(new i());
        this.rvGcTextType.setLayoutManager(new GridLayoutManager(getContext(), 3));
        ArrayList arrayList = new ArrayList();
        arrayList.add("默认字体");
        arrayList.add("站酷黄油体");
        arrayList.add("仓耳渔阳体");
        arrayList.add("站酷快乐体");
        arrayList.add("幼圆字体");
        arrayList.add("优设标题黑");
        GcTTFAdapter2 gcTTFAdapter2 = new GcTTFAdapter2(arrayList);
        this.a = gcTTFAdapter2;
        gcTTFAdapter2.setOnItemClickListener(new j(arrayList));
        this.rvGcTextType.setAdapter(gcTTFAdapter2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x00c8, code lost:
    
        if (r3.equals("11") == false) goto L29;
     */
    @q.a.a.l(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LiveCmdEvent(glide.r_.a.d.w r14) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.FloatSoundEffectView.LiveCmdEvent(glide.r_.a.d.w):void");
    }

    public final void o() {
        this.rvSoundEffect.setLayoutManager(new GridLayoutManager(this.b, 3));
        this.c = new ArrayList();
        FloatSoundEffectAdapter floatSoundEffectAdapter = new FloatSoundEffectAdapter(this.c);
        this.e = floatSoundEffectAdapter;
        floatSoundEffectAdapter.addChildClickViewIds(new int[]{2131365057});
        this.e.setOnItemChildClickListener(new a());
        this.rvSoundEffect.setAdapter(this.e);
        this.rvYy.setLayoutManager(new LinearLayoutManager(this.b));
        AllSoundEffectAdapter allSoundEffectAdapter = new AllSoundEffectAdapter(new ArrayList());
        this.f180f = allSoundEffectAdapter;
        allSoundEffectAdapter.d(2);
        this.f180f.addChildClickViewIds(new int[]{R.id.iv_release, R.id.tv_play_or_stop, R.id.iv_play_or_stop, R.id.rl_root});
        this.f180f.setOnItemChildClickListener(new b());
        this.rvYy.setAdapter(this.f180f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @OnClick({R.id.fl_btn_stop_play, R.id.fl_btn_sound_add, R.id.fl_btn_dound_sub, R.id.tv_change_bg, R.id.tv_pendant_adjust, R.id.tv_sel_yy, R.id.tv_sel_yx, R.id.iv_voice_sub, R.id.iv_voice_add, R.id.ll_gc_show_hide, R.id.ll_yy_last, R.id.ll_play_or_stop, R.id.ll_yy_next, R.id.ll_loop_no_or_yes, R.id.tv_btn_release, R.id.view_no_permission, R.id.tv_yy_set, R.id.tv_close_back})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        switch (view.getId()) {
            case R.id.fl_btn_dound_sub /* 2131362156 */:
            case R.id.iv_voice_sub /* 2131362882 */:
                u(231);
                return;
            case R.id.fl_btn_sound_add /* 2131362162 */:
            case R.id.iv_voice_add /* 2131362879 */:
                u(230);
                return;
            case R.id.fl_btn_stop_play /* 2131362163 */:
            case R.id.ll_play_or_stop /* 2131363312 */:
                int i2 = this.i;
                if (i2 == 0) {
                    if (this.m == -1 && this.g.size() > 0) {
                        this.m = this.g.get(0).getId().longValue();
                    }
                    if (this.m == -1) {
                        q.a.a.c.c().l(new glide.r_.a.d.j("请先添加音乐"));
                        return;
                    }
                    v("I4_" + this.m + "_0");
                    return;
                }
                if (i2 == 1) {
                    if (this.n == -1 && this.h.size() > 0) {
                        this.n = this.h.get(0).getId().longValue();
                    }
                    if (this.n == -1) {
                        q.a.a.c.c().l(new glide.r_.a.d.j("请先添加音效"));
                        return;
                    }
                    v("I4_" + this.n + "_1");
                    return;
                }
                return;
            case R.id.ll_gc_show_hide /* 2131363145 */:
                if (this.i == 1) {
                    return;
                }
                this.j = !this.j;
                v("I2_" + (this.j ? 1 : 0));
                return;
            case R.id.ll_loop_no_or_yes /* 2131363223 */:
                if (this.i == 1) {
                    return;
                }
                int i3 = this.k;
                if (i3 >= 2) {
                    this.k = 0;
                } else {
                    this.k = i3 + 1;
                }
                q();
                v("I5_" + this.k);
                return;
            case R.id.ll_yy_last /* 2131363544 */:
                int i4 = this.i;
                if (i4 == 0) {
                    v("I3_0_" + this.m + "_0");
                    return;
                }
                if (i4 == 1) {
                    v("I3_0_" + this.n + "_1");
                    return;
                }
                return;
            case R.id.ll_yy_next /* 2131363545 */:
                int i5 = this.i;
                if (i5 == 0) {
                    v("I3_1_" + this.m + "_0");
                    return;
                }
                if (i5 == 1) {
                    v("I3_1_" + this.n + "_1");
                    return;
                }
                return;
            case R.id.tv_btn_release /* 2131364518 */:
                v("I6_" + this.m);
                return;
            case R.id.tv_change_bg /* 2131364584 */:
                n.W().V0("换场景");
                return;
            case R.id.tv_close_back /* 2131364617 */:
                this.llGcSet.setVisibility(8);
                return;
            case R.id.tv_pendant_adjust /* 2131365139 */:
                n.W().V0("场景\n调整");
                return;
            case R.id.tv_sel_yx /* 2131365332 */:
                this.i = 1;
                x();
                return;
            case R.id.tv_sel_yy /* 2131365333 */:
                this.i = 0;
                y();
                return;
            case R.id.tv_yy_set /* 2131365691 */:
                this.llGcSet.setVisibility(0);
                return;
            case R.id.view_no_permission /* 2131365783 */:
                q.a.a.c.c().l(new glide.r_.a.d.j("氛围音效功能体验期已过，需要直播端账号开通SVIP才可以继续使用！"));
                return;
            default:
                return;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.a.a.c.c().r(this);
    }

    public final void p() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_sound_effect_view, (ViewGroup) this, true));
        o();
        this.etSearch.addTextChangedListener(new k());
        this.seekBarVoice.setOnSeekBarChangeListener(new l());
        y();
        s();
        r();
        q();
    }

    public final void q() {
        int i2 = this.k;
        if (i2 == 0) {
            this.rgLoopSel.check(R.id.rb_loop_order);
            this.ivLoopNoOrYes.setImageResource(R.drawable.icon_loop_no);
            this.tvLoopNoOrYes.setText("列表循环");
        } else if (i2 == 1) {
            this.rgLoopSel.check(R.id.rb_loop_random);
            this.ivLoopNoOrYes.setImageResource(R.drawable.icon_loop_sj);
            this.tvLoopNoOrYes.setText("随机播放");
        } else if (i2 == 2) {
            this.rgLoopSel.check(R.id.rb_loop_one);
            this.ivLoopNoOrYes.setImageResource(R.drawable.icon_loop_yes);
            this.tvLoopNoOrYes.setText("单曲循环");
        }
    }

    public final void r() {
        if (this.l) {
            this.ivPlayOrStop.setImageResource(R.drawable.icon_yy_kzq_play);
            this.tvPlayOrStop.setText("暂停");
        } else {
            this.ivPlayOrStop.setImageResource(R.drawable.icon_yy_kzq_stop);
            this.tvPlayOrStop.setText("播放");
        }
    }

    public final void s() {
        if (this.j) {
            this.ivGcShowHide.setColorFilter(Color.parseColor("#349EFD"));
            this.tvGcShowHide.setTextColor(Color.parseColor("#349EFD"));
            this.tvGcShowHide.setText("歌词显示");
            this.switchGc.setChecked(true);
            return;
        }
        this.ivGcShowHide.setColorFilter(glide.w_.a.m.c.p(2131099969));
        this.tvGcShowHide.setTextColor(glide.w_.a.m.c.p(2131099969));
        this.tvGcShowHide.setText("歌词隐藏");
        this.switchGc.setChecked(false);
    }

    public void t() {
        this.c.clear();
        this.g.clear();
        this.h.clear();
        for (SoundEffectEntity soundEffectEntity : this.d) {
            if (soundEffectEntity.getSoundEffectType() == 1) {
                this.g.add(soundEffectEntity);
            } else {
                this.h.add(soundEffectEntity);
            }
        }
        this.f180f.setList(this.g);
        this.llNoYy.setVisibility(8);
        if (this.g.size() == 0) {
            this.llNoYy.setVisibility(0);
        }
        if (TextUtils.isEmpty(this.etSearch.getText())) {
            this.c.addAll(this.h);
        } else {
            String obj = this.etSearch.getText().toString();
            for (SoundEffectEntity soundEffectEntity2 : this.h) {
                if (soundEffectEntity2.getSoundEffectName().contains(obj)) {
                    this.c.add(soundEffectEntity2);
                }
            }
        }
        this.e.notifyDataSetChanged();
    }

    public final void u(int i2) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i2);
        }
    }

    public final void v(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public void w() {
        this.viewNoPermission.setVisibility(8);
        this.tvTy.setVisibility(8);
        if (glide.w_.a.b.b.a || glide.w_.a.b.b.c) {
            return;
        }
        if (glide.w_.a.b.b.f416f) {
            this.tvTy.setVisibility(0);
            this.tvTy.setText("SVIP功能，限时体验中");
        } else {
            this.tvTy.setVisibility(0);
            this.tvTy.setText("SVIP功能，限时体验已到期");
            this.viewNoPermission.setVisibility(0);
        }
    }

    public final void x() {
        this.tvBtnRelease.setVisibility(8);
        this.llYy.setVisibility(8);
        this.tvSelYy.setBackgroundResource(0);
        this.tvSelYy.setTextColor(Color.parseColor("#707492"));
        this.tvSelYx.setBackgroundResource(R.drawable.shape_yy_yx_sel);
        this.tvSelYx.setTextColor(glide.w_.a.m.c.p(2131099969));
        this.llYx.setVisibility(0);
        this.llGcShowHide.setVisibility(4);
        this.llLoopNoOrYes.setVisibility(4);
        t();
    }

    public final void y() {
        this.tvBtnRelease.setVisibility(0);
        this.llYy.setVisibility(0);
        this.tvSelYy.setBackgroundResource(R.drawable.shape_yy_yx_sel);
        this.tvSelYy.setTextColor(glide.w_.a.m.c.p(2131099969));
        this.tvSelYx.setBackgroundResource(0);
        this.tvSelYx.setTextColor(Color.parseColor("#707492"));
        this.llYx.setVisibility(8);
        this.llGcShowHide.setVisibility(0);
        this.llLoopNoOrYes.setVisibility(0);
        t();
    }
}
