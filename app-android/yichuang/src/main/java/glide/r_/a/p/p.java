package glide.r_.a.p;

import android.app.Application;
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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TcColorAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.TcSetBean;
import com.luxin.yichuang.pop.VoiceTextModeDownPop;
import com.luxin.yichuang.ui.act.MainActivity;
import com.luxin.yichuang.ui.act.TaibenEditActivity;
import com.luxin.yichuang.view.FloatTaibenView;
import com.luxin.yichuang.view.tcq.VerticalScrollTextView;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FloatContrulTaibenManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class p implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    public static p x;
    public LinearLayout a;
    public TextView b;
    public RadioGroup c;
    public LinearLayout d;
    public TextView e;

    /* renamed from: f, reason: collision with root package name */
    public SeekBar f380f;
    public TextView g;
    public SeekBar h;
    public TextView i;
    public SeekBar j;
    public RecyclerView k;
    public RecyclerView l;
    public TextView m;
    public SeekBar n;
    public LinearLayout o;
    public FloatTaibenView p;
    public VerticalScrollTextView q;
    public TcSetBean r;
    public TcColorAdapter s;
    public TcColorAdapter t;
    public glide.o_.b.d u;
    public View v;
    public int w;

    /* compiled from: FloatContrulTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements RadioGroup.OnCheckedChangeListener {

        /* compiled from: FloatContrulTaibenManager.java */
        /* renamed from: glide.r_.a.p.p$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0202a implements Runnable {

            /* compiled from: FloatContrulTaibenManager.java */
            /* renamed from: glide.r_.a.p.p$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0203a implements VoiceTextModeDownPop.f {
                public C0203a(RunnableC0202a runnableC0202a) {
                }

                @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
                public void a() {
                }

                @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
                public void b() {
                }

                @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
                public void c() {
                    r.s().q(0, true);
                }
            }

            public RunnableC0202a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                VoiceTextModeDownPop voiceTextModeDownPop = new VoiceTextModeDownPop(p.this.l());
                voiceTextModeDownPop.q0(new C0203a(this));
                voiceTextModeDownPop.a0();
                p.this.s();
            }
        }

        public a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_tc_ai /* 2131363769 */:
                        LiveTaibenBean t = r.s().t();
                        if (t == null) {
                            return;
                        }
                        if (t.getStatus() != 3 && !glide.w_.a.b.b.s()) {
                            r.s().Q("开通SVIP可用非示例提词的智能提词模式");
                            p.this.c.check(R.id.rb_tc_speed);
                            return;
                        }
                        if (glide.w_.a.m.e.r(p.this.l().getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
                            r.s().q(0, false);
                            p.this.d.setVisibility(8);
                            return;
                        }
                        long j = 100;
                        if (glide.w_.a.b.c.k(CommonApp.e())) {
                            if (glide.w_.a.b.c.i().h(MainActivity.class) != null) {
                                MainActivity.C1(p.this.l());
                            }
                            j = 1000;
                        }
                        p.this.b.postDelayed(new RunnableC0202a(), j);
                        return;
                    case R.id.rb_tc_speed /* 2131363770 */:
                        r.s().q(1, false);
                        p.this.d.setVisibility(0);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* compiled from: FloatContrulTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {
        public b() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            String str = (String) p.this.s.getItem(i);
            if (TextUtils.equals(str, p.this.s.b())) {
                return;
            }
            p.this.r.setTcTextColor(str);
            p.this.s.c(str);
            p.this.q.setHighLightColor(Color.parseColor(str));
            p.this.t();
        }
    }

    /* compiled from: FloatContrulTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            String str = (String) p.this.t.getItem(i);
            if (TextUtils.equals(str, p.this.t.b())) {
                return;
            }
            p.this.r.setTcBgColor(str);
            p.this.t.c(str);
            p.this.q.setBackgroundColor(p.this.k(Color.parseColor(str), (100 - p.this.r.getTcBgAlpha()) / 100.0f));
            p.this.t();
        }
    }

    /* compiled from: FloatContrulTaibenManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<TcSetBean>> {
        public d(p pVar) {
        }
    }

    public static p m() {
        if (x == null) {
            x = new p();
        }
        return x;
    }

    public void A() {
        glide.o_.b.d dVar = this.u;
        if (dVar != null && dVar.g()) {
            this.v.setVisibility(0);
            int i = this.w;
            if (i == 0) {
                this.a.setVisibility(0);
                this.o.setVisibility(8);
                return;
            } else {
                if (i == 1) {
                    this.a.setVisibility(8);
                    this.o.setVisibility(0);
                    return;
                }
                return;
            }
        }
        glide.o_.b.d dVar2 = new glide.o_.b.d((Application) MyApp.q());
        dVar2.r(R.layout.float_live_contrul_taiben);
        dVar2.m(80);
        this.u = dVar2;
        this.v = dVar2.c();
        this.u.k(R.style.bottom_sheet_anime);
        this.u.y();
        n();
        int i2 = this.w;
        if (i2 == 0) {
            this.a.setVisibility(0);
            this.o.setVisibility(8);
        } else if (i2 == 1) {
            this.a.setVisibility(8);
            this.o.setVisibility(0);
        }
    }

    public final int k(int i, float f2) {
        return Color.argb(Math.round(Color.alpha(i) * f2), Color.red(i), Color.green(i), Color.blue(i));
    }

    public final BaseActivity l() {
        BaseActivity baseActivity = (BaseActivity) glide.w_.a.b.c.i().j();
        return baseActivity == null ? (BaseActivity) glide.w_.a.b.c.i().h(MainActivity.class) : baseActivity;
    }

    public final void n() {
        this.a = (LinearLayout) this.v.findViewById(R.id.ll_tc_set);
        this.v.findViewById(R.id.iv_init_tc_set).setOnClickListener(this);
        this.v.findViewById(R.id.tv_close_tc_set).setOnClickListener(this);
        this.b = (TextView) this.v.findViewById(R.id.tv_tc_title);
        this.c = (RadioGroup) this.v.findViewById(R.id.rg_tc_type);
        this.d = (LinearLayout) this.v.findViewById(R.id.ll_speed);
        this.e = (TextView) this.v.findViewById(R.id.tv_text_speed_num);
        this.f380f = (SeekBar) this.v.findViewById(R.id.sb_text_speed);
        this.g = (TextView) this.v.findViewById(R.id.tv_text_size_num);
        this.h = (SeekBar) this.v.findViewById(R.id.sb_text_size);
        this.i = (TextView) this.v.findViewById(R.id.tv_text_line_spacing_num);
        this.j = (SeekBar) this.v.findViewById(R.id.sb_text_line_spacing);
        this.k = this.v.findViewById(R.id.rv_text_color);
        this.l = this.v.findViewById(R.id.rv_bg_color);
        this.m = (TextView) this.v.findViewById(R.id.tv_bg_alpha_num);
        this.n = (SeekBar) this.v.findViewById(R.id.sb_bg_alpha);
        this.o = (LinearLayout) this.v.findViewById(R.id.ll_tc_info);
        this.p = (FloatTaibenView) this.v.findViewById(R.id.floatTaibenView);
        this.v.findViewById(R.id.tv_close_tc_sel).setOnClickListener(this);
        this.v.findViewById(R.id.tv_close_tc_set).setOnClickListener(this);
        this.v.findViewById(R.id.ll_add_tb).setOnClickListener(this);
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
        this.f380f.setOnSeekBarChangeListener(this);
        this.h.setOnSeekBarChangeListener(this);
        this.j.setOnSeekBarChangeListener(this);
        this.n.setOnSeekBarChangeListener(this);
        this.c.setOnCheckedChangeListener(new a());
        this.k.setLayoutManager(new LinearLayoutManager(l(), 0, false));
        TcColorAdapter tcColorAdapter = new TcColorAdapter(arrayList);
        this.s = tcColorAdapter;
        tcColorAdapter.setOnItemClickListener(new b());
        this.k.setAdapter(this.s);
        this.l.setLayoutManager(new LinearLayoutManager(l(), 0, false));
        TcColorAdapter tcColorAdapter2 = new TcColorAdapter(arrayList2);
        this.t = tcColorAdapter2;
        tcColorAdapter2.setOnItemClickListener(new c());
        this.l.setAdapter(this.t);
    }

    public boolean o() {
        glide.o_.b.d dVar = this.u;
        if (dVar != null) {
            return dVar.g();
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_init_tc_set /* 2131362550 */:
                TcSetBean tcSetBean = this.r;
                if (tcSetBean != null) {
                    tcSetBean.setTcSpeed(30);
                    this.r.setTcTextSize(30);
                    this.r.setTcTextLineHeight(30);
                    this.r.setTcTextColor("#FFFFFF");
                    this.r.setTcBgColor("#392872");
                    this.r.setTcBgAlpha(0);
                    z(this.q, this.r, "");
                    t();
                    return;
                }
                return;
            case R.id.ll_add_tb /* 2131362948 */:
                m().s();
                r.s().I();
                TaibenEditActivity.P(l(), 1, 0, null);
                return;
            case R.id.tv_close_tc_sel /* 2131364623 */:
            case R.id.tv_close_tc_set /* 2131364624 */:
                s();
                return;
            default:
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar.isPressed()) {
            int id = seekBar.getId();
            if (id == 2131364055) {
                this.r.setTcBgAlpha(i);
                this.m.setText(String.valueOf(i));
                this.q.setBackgroundColor(k(Color.parseColor(this.r.getTcBgColor()), (100 - i) / 100.0f));
                return;
            }
            switch (id) {
                case R.id.sb_text_line_spacing /* 2131364059 */:
                    if (i == 0) {
                        i = 1;
                    }
                    this.r.setTcTextLineHeight(i);
                    this.i.setText(String.valueOf(i));
                    this.q.setLineSpacing((i / 100.0f) + 1.0f);
                    r.s().E();
                    return;
                case R.id.sb_text_size /* 2131364060 */:
                    if (i == 0) {
                        i = 1;
                    }
                    this.r.setTcTextSize(i);
                    this.g.setText(String.valueOf(i));
                    this.q.setTextSize((i / 2.0f) + 12);
                    r.s().E();
                    return;
                case R.id.sb_text_speed /* 2131364061 */:
                    if (i == 0) {
                        i = 1;
                    }
                    this.r.setTcSpeed(i);
                    this.e.setText(String.valueOf(i));
                    this.q.setCharsPerSecond(i / 5.0f);
                    r.s().E();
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
            t();
        }
    }

    public boolean p() {
        return this.w == 0;
    }

    public boolean q() {
        return this.w == 1;
    }

    public void r() {
        FloatTaibenView floatTaibenView = this.p;
        if (floatTaibenView != null) {
            floatTaibenView.l();
        }
    }

    public void s() {
        glide.o_.b.d dVar = this.u;
        if (dVar != null) {
            dVar.a();
            this.u.j();
        }
        if (x != null) {
            x = null;
        }
    }

    public final void t() {
        String str = l().getExternalFilesDir("data_info") + File.separator + "tc_set.txt";
        String z = glide.w_.a.m.e.z(str);
        if (TextUtils.isEmpty(z)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.r);
            glide.w_.a.m.e.D(str, glide.w_.a.m.f.a(arrayList));
            return;
        }
        List list = (List) glide.w_.a.m.f.c().fromJson(z, new d(this).getType());
        TcSetBean tcSetBean = list.size() > 0 ? (TcSetBean) list.get(0) : null;
        if (tcSetBean != null) {
            list.remove(tcSetBean);
            list.add(0, this.r);
            glide.w_.a.m.e.D(str, glide.w_.a.m.f.a(list));
        }
    }

    public void u(boolean z) {
        if (o()) {
            if (z) {
                this.c.check(R.id.rb_tc_ai);
                this.d.setVisibility(8);
            } else {
                this.c.check(R.id.rb_tc_speed);
                this.d.setVisibility(0);
            }
        }
    }

    public void v(int i, int i2) {
    }

    public void w(int i) {
        FloatTaibenView floatTaibenView = this.p;
        if (floatTaibenView != null) {
            floatTaibenView.setSelTcId(i);
        }
    }

    public void x(int i) {
        this.w = i;
        if (o()) {
            if (i == 0) {
                this.a.setVisibility(0);
                this.o.setVisibility(8);
            } else if (i == 1) {
                this.a.setVisibility(8);
                this.o.setVisibility(0);
            }
        }
    }

    public void y(VerticalScrollTextView verticalScrollTextView, TcSetBean tcSetBean) {
        this.q = verticalScrollTextView;
        this.r = tcSetBean;
        verticalScrollTextView.setCharsPerSecond(tcSetBean.getTcSpeed() / 5.0f);
        verticalScrollTextView.setTextSize((tcSetBean.getTcTextSize() / 2.0f) + 12);
        verticalScrollTextView.setLineSpacing((tcSetBean.getTcTextLineHeight() / 100.0f) + 1.0f);
        verticalScrollTextView.setHighLightColor(Color.parseColor(tcSetBean.getTcTextColor()));
        verticalScrollTextView.setBackgroundColor(k(Color.parseColor(tcSetBean.getTcBgColor()), (100 - tcSetBean.getTcBgAlpha()) / 100.0f));
    }

    public void z(VerticalScrollTextView verticalScrollTextView, TcSetBean tcSetBean, String str) {
        this.q = verticalScrollTextView;
        this.r = tcSetBean;
        if (o()) {
            if (!TextUtils.isEmpty(str)) {
                this.b.setText("标题：" + str);
            }
            int tcSpeed = tcSetBean.getTcSpeed();
            this.e.setText(String.valueOf(tcSpeed));
            this.f380f.setProgress(tcSpeed);
            verticalScrollTextView.setCharsPerSecond(tcSpeed / 5.0f);
            int tcTextSize = tcSetBean.getTcTextSize();
            this.g.setText(String.valueOf(tcTextSize));
            this.h.setProgress(tcTextSize);
            verticalScrollTextView.setTextSize((tcTextSize / 2.0f) + 12);
            int tcTextLineHeight = tcSetBean.getTcTextLineHeight();
            this.i.setText(String.valueOf(tcTextLineHeight));
            this.j.setProgress(tcTextLineHeight);
            verticalScrollTextView.setLineSpacing((tcTextLineHeight / 100.0f) + 1.0f);
            String tcTextColor = tcSetBean.getTcTextColor();
            verticalScrollTextView.setHighLightColor(Color.parseColor(tcTextColor));
            this.s.c(tcTextColor);
            int tcBgAlpha = tcSetBean.getTcBgAlpha();
            this.m.setText(String.valueOf(tcBgAlpha));
            this.n.setProgress(tcBgAlpha);
            String tcBgColor = tcSetBean.getTcBgColor();
            verticalScrollTextView.setBackgroundColor(k(Color.parseColor(tcBgColor), (100 - tcBgAlpha) / 100.0f));
            this.t.c(tcBgColor);
        }
    }
}
