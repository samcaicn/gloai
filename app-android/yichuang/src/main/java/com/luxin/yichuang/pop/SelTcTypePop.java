package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.pop.VoiceTextModeDownPop;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.TaibenTcActivity;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.p.f0;
import glide.r_.a.p.p;
import glide.r_.a.p.r;
import java.io.File;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelTcTypePop extends BasePopupWindow {
    public LiveTaibenBean k;
    public boolean l;
    public boolean m;
    public e n;

    @BindView(R.id.rl_root_view)
    public RelativeLayout rlRootView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements VoiceTextModeDownPop.f {
        public final /* synthetic */ int a;
        public final /* synthetic */ BaseActivity b;

        public a(int i, BaseActivity baseActivity) {
            this.a = i;
            this.b = baseActivity;
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void a() {
            SelTcTypePop.this.f();
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void b() {
        }

        @Override // com.luxin.yichuang.pop.VoiceTextModeDownPop.f
        public void c() {
            SelTcTypePop.this.f();
            SelTcTypePop.this.k0(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends glide.w_.a.g.e {
        public final /* synthetic */ int a;
        public final /* synthetic */ BaseActivity b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements f0.d {
            public a() {
            }

            @Override // glide.r_.a.p.f0.d
            public void a() {
                r.s().P();
                r.s().L(true);
                r.s().M(SelTcTypePop.this.k, false);
            }
        }

        /* renamed from: com.luxin.yichuang.pop.SelTcTypePop$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0010b implements f0.d {

            /* renamed from: com.luxin.yichuang.pop.SelTcTypePop$b$b$a */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a extends glide.w_.a.g.e {
                public a() {
                }

                @Override // glide.w_.a.g.d
                public void c() {
                    r.s().I();
                    p.m().s();
                    b bVar = b.this;
                    LmZbActivity.p6(bVar.b, SelTcTypePop.this.k.getId());
                }
            }

            public C0010b() {
            }

            @Override // glide.r_.a.p.f0.d
            public void a() {
                new glide.w_.a.g.c(b.this.b).b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
            }
        }

        public b(int i, BaseActivity baseActivity) {
            this.a = i;
            this.b = baseActivity;
        }

        @Override // glide.w_.a.g.d
        public void c() {
            int i = this.a;
            if (i == 1) {
                TaibenTcActivity.n0(SelTcTypePop.this.i(), SelTcTypePop.this.k, true);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                f0 c = f0.c();
                c.e(new C0010b());
                c.g(this.b);
                return;
            }
            r.s().I();
            p.m().s();
            if (r.s().C()) {
                return;
            }
            f0 c2 = f0.c();
            c2.e(new a());
            c2.g(this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements f0.d {
        public c() {
        }

        @Override // glide.r_.a.p.f0.d
        public void a() {
            r.s().P();
            r.s().L(false);
            r.s().M(SelTcTypePop.this.k, false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements f0.d {
        public final /* synthetic */ BaseActivity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public a() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                r.s().I();
                p.m().s();
                d dVar = d.this;
                LmZbActivity.p6(dVar.a, SelTcTypePop.this.k.getId());
            }
        }

        public d(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // glide.r_.a.p.f0.d
        public void a() {
            new glide.w_.a.g.c(this.a).b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a(int i);
    }

    public SelTcTypePop(Context context) {
        super(context);
        W(80);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public void a0() {
        super.a0();
    }

    public View b() {
        View e2 = e(R.layout.pop_sel_tc_type);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        super.f();
    }

    public void g0(LiveTaibenBean liveTaibenBean) {
        this.k = liveTaibenBean;
    }

    public void h0(e eVar) {
        this.n = eVar;
    }

    public void i0(boolean z) {
        this.m = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, android.app.Activity] */
    public final void j0(int i) {
        if (this.m) {
            e eVar = this.n;
            if (eVar != null) {
                eVar.a(i);
            }
            f();
            return;
        }
        this.l = true;
        if (this.k.getStatus() != 3 && !glide.w_.a.b.b.s()) {
            this.l = false;
        }
        var r0 = (BaseActivity) i();
        if (!this.l) {
            k0(i, r0);
            return;
        }
        if (glide.w_.a.m.e.r(r0.getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
            f();
            k0(i, r0);
        } else {
            VoiceTextModeDownPop voiceTextModeDownPop = new VoiceTextModeDownPop(r0);
            voiceTextModeDownPop.q0(new a(i, r0));
            voiceTextModeDownPop.a0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(int i, BaseActivity baseActivity) {
        if (this.l) {
            new glide.w_.a.g.c(baseActivity).b(new b(i, baseActivity), "android.permission.RECORD_AUDIO");
            return;
        }
        if (i == 1) {
            TaibenTcActivity.n0(i(), this.k, false);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            f0 c2 = f0.c();
            c2.e(new d(baseActivity));
            c2.g(baseActivity);
            return;
        }
        r.s().I();
        p.m().s();
        if (r.s().C()) {
            return;
        }
        f0 c3 = f0.c();
        c3.e(new c());
        c3.g(baseActivity);
    }

    @OnClick({R.id.ll_tc_qp, R.id.ll_tc_xf, R.id.ll_tc_ps, R.id.iv_xf, R.id.iv_qp, R.id.iv_ps, R.id.iv_close_pop, R.id.fl_xf_sm})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_xf_sm /* 2131362299 */:
                TipPop tipPop = new TipPop(i());
                tipPop.q0("关于直播悬浮提词的 特别提示");
                tipPop.l0("1-直播悬浮提词功能 不适用于易创相机的直播提词和其他app的录屏直播提词，因为提词内容会展示在直播间。\n\n2-此直播悬浮提词功能 适用于 各主流平台 直接视频开播方式的直播提词。\n\n3-以上为 直播悬浮提词的使用场景说明，同时作为免责声明。");
                tipPop.g0();
                tipPop.r0();
                tipPop.a0();
                return;
            case R.id.iv_close_pop /* 2131362406 */:
                f();
                return;
            case R.id.iv_ps /* 2131362673 */:
            case R.id.ll_tc_ps /* 2131363475 */:
                j0(3);
                return;
            case R.id.iv_qp /* 2131362678 */:
            case R.id.ll_tc_qp /* 2131363476 */:
                j0(1);
                return;
            case R.id.iv_xf /* 2131362885 */:
            case R.id.ll_tc_xf /* 2131363482 */:
                j0(2);
                return;
            default:
                return;
        }
    }
}
