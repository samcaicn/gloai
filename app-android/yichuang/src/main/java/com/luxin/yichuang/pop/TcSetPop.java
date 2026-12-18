package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TcColorAdapter;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.TcSetBean;
import com.luxin.yichuang.pop.VoiceTextModeDownPop;
import com.luxin.yichuang.view.tcq.VerticalScrollTextView;
import glide.w_.a.m.f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TcSetPop extends BasePopupWindow implements SeekBar.OnSeekBarChangeListener {
    public VerticalScrollTextView k;
    public TcSetBean l;

    @BindView(R.id.ll_root_view)
    public LinearLayout llRootView;

    @BindView(R.id.ll_speed)
    public LinearLayout llSpeed;
    public final TcColorAdapter m;
    public final TcColorAdapter n;
    public e o;
    public boolean p;
    public LiveTaibenBean q;

    @BindView(R.id.rg_tc_type)
    public RadioGroup rgTcType;

    @BindView(R.id.rv_bg_color)
    public RecyclerView rvBgColor;

    @BindView(R.id.rv_text_color)
    public RecyclerView rvTextColor;

    @BindView(R.id.sb_bg_alpha)
    public SeekBar sbBgAlpha;

    @BindView(R.id.sb_text_line_spacing)
    public SeekBar sbTextLineSpacing;

    @BindView(R.id.sb_text_size)
    public SeekBar sbTextSize;

    @BindView(R.id.sb_text_speed)
    public SeekBar sbTextSpeed;

    @BindView(R.id.tv_bg_alpha_num)
    public TextView tvBgAlphaNum;

    @BindView(R.id.tv_tc_title)
    public TextView tvTcTitle;

    @BindView(R.id.tv_text_line_spacing_num)
    public TextView tvTextLineSpacingNum;

    @BindView(R.id.tv_text_size_num)
    public TextView tvTextSizeNum;

    @BindView(R.id.tv_text_speed_num)
    public TextView tvTextSpeedNum;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements RadioGroup.OnCheckedChangeListener {
        public final /* synthetic */ Context a;

        /* renamed from: com.luxin.yichuang.pop.TcSetPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0012a implements VoiceTextModeDownPop.f {
            public C0012a() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void b() {
                TcSetPop.this.n0(1);
            }

            @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
            public void c() {
                TcSetPop.this.rgTcType.check(R.id.rb_tc_speed);
                TcSetPop.this.n0(0);
            }
        }

        public a(Context context) {
            this.a = context;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_tc_ai /* 2131363769 */:
                        if (TcSetPop.this.q == null) {
                            TcSetPop.this.rgTcType.check(R.id.rb_tc_speed);
                            return;
                        }
                        if (TcSetPop.this.q.getStatus() != 3 && !glide.w_.a.b.b.s()) {
                            glide.r_.a.g.e.f(glide.r_.a.g.e.T);
                            TcSetPop.this.rgTcType.check(R.id.rb_tc_speed);
                            return;
                        }
                        if (glide.w_.a.m.e.r(this.a.getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
                            TcSetPop.this.n0(0);
                            return;
                        }
                        VoiceTextModeDownPop voiceTextModeDownPop = new VoiceTextModeDownPop(TcSetPop.this.i());
                        voiceTextModeDownPop.q0(new C0012a());
                        voiceTextModeDownPop.a0();
                        TcSetPop.this.rgTcType.check(R.id.rb_tc_speed);
                        return;
                    case R.id.rb_tc_speed /* 2131363770 */:
                        TcSetPop.this.n0(1);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {
        public b() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            String str = (String) TcSetPop.this.m.getItem(i);
            if (TextUtils.equals(str, TcSetPop.this.m.b())) {
                return;
            }
            TcSetPop.this.l.setTcTextColor(str);
            TcSetPop.this.m.c(str);
            TcSetPop.this.k.setHighLightColor(Color.parseColor(str));
            TcSetPop.this.p0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            String str = (String) TcSetPop.this.n.getItem(i);
            if (TextUtils.equals(str, TcSetPop.this.n.b())) {
                return;
            }
            TcSetPop.this.l.setTcBgColor(str);
            TcSetPop.this.n.c(str);
            TcSetPop.this.k.setBackgroundColor(TcSetPop.this.m0(Color.parseColor(str), (100 - TcSetPop.this.l.getTcBgAlpha()) / 100.0f));
            TcSetPop.this.p0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<TcSetBean>> {
        public d(TcSetPop tcSetPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a();

        void b(int i);
    }

    public TcSetPop(Context context) {
        super(context);
        W(80);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099961));
        ArrayList arrayList = new ArrayList();
        arrayList.add("#FFFFFF");
        arrayList.add("#6F787B");
        arrayList.add("#000000");
        arrayList.add("#F7E460");
        arrayList.add("#FF6086");
        arrayList.add("#AB92FF");
        arrayList.add("#74F6F1");
        arrayList.add("#F2BEA2");
        arrayList.add("#94FFB3");
        arrayList.add("#FF9451");
        arrayList.add("#F76060");
        arrayList.add("#60F4FF");
        arrayList.add("#ED92FF");
        arrayList.add("#B1F674");
        arrayList.add("#33FF00");
        arrayList.add("#5D83FF");
        arrayList.add("#FF51DF");
        arrayList.add("#8551FF");
        arrayList.add("#5D51FF");
        arrayList.add("#E251FF");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("#FFFFFF");
        arrayList2.add("#42494C");
        arrayList2.add("#000000");
        arrayList2.add("#69633A");
        arrayList2.add("#E34E72");
        arrayList2.add("#392872");
        arrayList2.add("#008C86");
        arrayList2.add("#946449");
        arrayList2.add("#48985F");
        arrayList2.add("#AF6A3F");
        arrayList2.add("#9A3333");
        arrayList2.add("#2E9097");
        arrayList2.add("#9535A8");
        arrayList2.add("#5F9134");
        arrayList2.add("#2B8E12");
        arrayList2.add("#2F4DB1");
        arrayList2.add("#911D7B");
        arrayList2.add("#4E2C9C");
        arrayList2.add("#3D35A3");
        arrayList2.add("#A53DB9");
        this.sbTextSpeed.setOnSeekBarChangeListener(this);
        this.sbTextSize.setOnSeekBarChangeListener(this);
        this.sbTextLineSpacing.setOnSeekBarChangeListener(this);
        this.sbBgAlpha.setOnSeekBarChangeListener(this);
        this.rgTcType.setOnCheckedChangeListener(new a(context));
        this.rvTextColor.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        TcColorAdapter tcColorAdapter = new TcColorAdapter(arrayList);
        this.m = tcColorAdapter;
        tcColorAdapter.setOnItemClickListener(new b());
        this.rvTextColor.setAdapter(tcColorAdapter);
        this.rvBgColor.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        TcColorAdapter tcColorAdapter2 = new TcColorAdapter(arrayList2);
        this.n = tcColorAdapter2;
        tcColorAdapter2.setOnItemClickListener(new c());
        this.rvBgColor.setAdapter(tcColorAdapter2);
    }

    public void a0() {
        super.a0();
    }

    public View b() {
        View e2 = e(R.layout.pop_tc_set);
        ButterKnife.bind(this, e2);
        return e2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
    
        if (r0 > 100) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l0(boolean r4) {
        /*
            r3 = this;
            android.widget.SeekBar r0 = r3.sbTextSize
            int r0 = r0.getProgress()
            r1 = 100
            r2 = 1
            if (r4 == 0) goto L12
            if (r0 >= r1) goto Lf
            int r0 = r0 + 5
        Lf:
            if (r0 <= r1) goto L1a
            goto L1b
        L12:
            if (r0 <= r2) goto L16
            int r0 = r0 + (-5)
        L16:
            if (r0 >= r2) goto L1a
            r1 = 1
            goto L1b
        L1a:
            r1 = r0
        L1b:
            android.widget.SeekBar r4 = r3.sbTextSize
            r4.setProgress(r1)
            com.luxin.yichuang.bean.TcSetBean r4 = r3.l
            r4.setTcTextSize(r1)
            android.widget.TextView r4 = r3.tvTextSizeNum
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r4.setText(r0)
            r4 = 12
            float r0 = (float) r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            float r4 = (float) r4
            float r0 = r0 + r4
            com.luxin.yichuang.view.tcq.VerticalScrollTextView r4 = r3.k
            r4.setTextSize(r0)
            com.luxin.yichuang.pop.TcSetPop$e r4 = r3.o
            if (r4 == 0) goto L42
            r4.a()
        L42:
            r3.p0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.TcSetPop.l0(boolean):void");
    }

    public final int m0(int i, float f2) {
        return Color.argb(Math.round(Color.alpha(i) * f2), Color.red(i), Color.green(i), Color.blue(i));
    }

    public void n0(int i) {
        if (i == 0) {
            if (this.p) {
                return;
            }
            this.p = true;
            this.llSpeed.setVisibility(8);
            this.k.setScrollMode(VerticalScrollTextView.ScrollMode.SPEECH_RECOGNITION);
        } else {
            if (!this.p) {
                return;
            }
            this.p = false;
            this.llSpeed.setVisibility(0);
            this.k.setScrollMode(VerticalScrollTextView.ScrollMode.CONSTANT_SPEED);
        }
        this.l.setTcMode(i);
        this.k.l0();
        this.k.m0();
        e eVar = this.o;
        if (eVar != null) {
            eVar.b(i);
        }
    }

    public void o0(boolean z) {
        this.p = z;
        if (z) {
            this.rgTcType.check(R.id.rb_tc_ai);
            this.llSpeed.setVisibility(8);
        } else {
            this.rgTcType.check(R.id.rb_tc_speed);
            this.llSpeed.setVisibility(0);
        }
    }

    @OnClick({R.id.tv_close, R.id.iv_init_tc_set})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362550) {
            if (id != 2131364615) {
                return;
            }
            f();
            return;
        }
        TcSetBean tcSetBean = this.l;
        if (tcSetBean != null) {
            tcSetBean.setTcSpeed(30);
            this.l.setTcTextSize(30);
            this.l.setTcTextLineHeight(30);
            this.l.setTcTextColor("#FFFFFF");
            this.l.setTcBgColor("#392872");
            this.l.setTcBgAlpha(0);
            t0(this.k, this.l, "");
            p0();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar.isPressed()) {
            int id = seekBar.getId();
            if (id == 2131364055) {
                this.l.setTcBgAlpha(i);
                this.tvBgAlphaNum.setText(String.valueOf(i));
                this.k.setBackgroundColor(m0(Color.parseColor(this.l.getTcBgColor()), (100 - i) / 100.0f));
                return;
            }
            switch (id) {
                case R.id.sb_text_line_spacing /* 2131364059 */:
                    if (i == 0) {
                        i = 1;
                    }
                    this.l.setTcTextLineHeight(i);
                    this.tvTextLineSpacingNum.setText(String.valueOf(i));
                    this.k.setLineSpacing((i / 100.0f) + 1.0f);
                    e eVar = this.o;
                    if (eVar != null) {
                        eVar.a();
                        return;
                    }
                    return;
                case R.id.sb_text_size /* 2131364060 */:
                    if (i == 0) {
                        i = 1;
                    }
                    this.l.setTcTextSize(i);
                    this.tvTextSizeNum.setText(String.valueOf(i));
                    this.k.setTextSize((i / 2.0f) + 12);
                    e eVar2 = this.o;
                    if (eVar2 != null) {
                        eVar2.a();
                        return;
                    }
                    return;
                case R.id.sb_text_speed /* 2131364061 */:
                    if (i == 0) {
                        i = 1;
                    }
                    this.l.setTcSpeed(i);
                    this.tvTextSpeedNum.setText(String.valueOf(i));
                    this.k.setCharsPerSecond(i / 5.0f);
                    e eVar3 = this.o;
                    if (eVar3 != null) {
                        eVar3.a();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar.isPressed()) {
            p0();
        }
    }

    public final void p0() {
        String str = i().getExternalFilesDir("data_info") + File.separator + "tc_set.txt";
        String z = glide.w_.a.m.e.z(str);
        if (TextUtils.isEmpty(z)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.l);
            glide.w_.a.m.e.D(str, glide.a(arrayList));
            return;
        }
        List list = (List) glide.c().fromJson(z, new d(this).getType());
        TcSetBean tcSetBean = list.size() > 0 ? (TcSetBean) list.get(0) : null;
        if (tcSetBean != null) {
            list.remove(tcSetBean);
            list.add(0, this.l);
            glide.w_.a.m.e.D(str, glide.a(list));
        }
    }

    public void q0(int i) {
        if (i == 0) {
            this.llRootView.getLayoutParams().width = -1;
            this.llRootView.getLayoutParams().height = -1;
            this.llRootView.requestLayout();
        } else if (i == 1) {
            this.llRootView.getLayoutParams().width = glide.w_.a.m.c.y();
            this.llRootView.getLayoutParams().height = glide.w_.a.m.c.y();
            this.llRootView.requestLayout();
        }
    }

    public void r0(LiveTaibenBean liveTaibenBean) {
        this.q = liveTaibenBean;
    }

    public void s0(e eVar) {
        this.o = eVar;
    }

    public void t0(VerticalScrollTextView verticalScrollTextView, TcSetBean tcSetBean, String str) {
        this.k = verticalScrollTextView;
        if (!TextUtils.isEmpty(str)) {
            this.tvTcTitle.setText("标题：" + str);
        }
        this.l = tcSetBean;
        int tcSpeed = tcSetBean.getTcSpeed();
        this.tvTextSpeedNum.setText(String.valueOf(tcSpeed));
        this.sbTextSpeed.setProgress(tcSpeed);
        verticalScrollTextView.setCharsPerSecond(tcSpeed / 5.0f);
        int tcTextSize = tcSetBean.getTcTextSize();
        this.tvTextSizeNum.setText(String.valueOf(tcTextSize));
        this.sbTextSize.setProgress(tcTextSize);
        verticalScrollTextView.setTextSize((tcTextSize / 2.0f) + 12);
        int tcTextLineHeight = tcSetBean.getTcTextLineHeight();
        this.tvTextLineSpacingNum.setText(String.valueOf(tcTextLineHeight));
        this.sbTextLineSpacing.setProgress(tcTextLineHeight);
        verticalScrollTextView.setLineSpacing((tcTextLineHeight / 100.0f) + 1.0f);
        String tcTextColor = tcSetBean.getTcTextColor();
        verticalScrollTextView.setHighLightColor(Color.parseColor(tcTextColor));
        this.m.c(tcTextColor);
        int tcBgAlpha = tcSetBean.getTcBgAlpha();
        this.tvBgAlphaNum.setText(String.valueOf(tcBgAlpha));
        this.sbBgAlpha.setProgress(tcBgAlpha);
        String tcBgColor = tcSetBean.getTcBgColor();
        verticalScrollTextView.setBackgroundColor(m0(Color.parseColor(tcBgColor), (100 - tcBgAlpha) / 100.0f));
        this.n.c(tcBgColor);
    }
}
