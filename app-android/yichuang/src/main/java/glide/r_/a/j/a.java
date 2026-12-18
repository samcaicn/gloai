package glide.r_.a.j;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;

/* compiled from: PendantCommonSettingDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends Dialog implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {
    public TextView a;
    public EditText b;
    public RadioGroup c;
    public RadioGroup d;
    public RadioGroup e;

    /* renamed from: f, reason: collision with root package name */
    public RadioGroup f363f;
    public TextView g;
    public SeekBar h;
    public TextView i;
    public SeekBar j;
    public LinearLayout k;
    public LinearLayout l;
    public LinearLayout m;
    public TextView n;
    public SeekBar o;
    public String p;
    public PendantCustomEntity q;
    public f r;
    public String s;

    /* compiled from: PendantCommonSettingDialog.java */
    /* renamed from: glide.r_.a.j.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0192a implements RadioGroup.OnCheckedChangeListener {
        public C0192a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_play_type_1 /* 2131363751 */:
                        a.this.q.setPlayType(1);
                        return;
                    case R.id.rb_play_type_2 /* 2131363752 */:
                        a.this.q.setPlayType(2);
                        return;
                    case R.id.rb_play_type_3 /* 2131363753 */:
                        a.this.q.setPlayType(3);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* compiled from: PendantCommonSettingDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements RadioGroup.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_auto_play /* 2131363692 */:
                        a.this.q.setIsAutoPlay(true);
                        return;
                    case R.id.rb_auto_play_no /* 2131363693 */:
                        a.this.q.setIsAutoPlay(false);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* compiled from: PendantCommonSettingDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements RadioGroup.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_voice_off /* 2131363776 */:
                        a.this.q.setIsOpenVoice(false);
                        return;
                    case R.id.rb_voice_on /* 2131363777 */:
                        a.this.q.setIsOpenVoice(true);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* compiled from: PendantCommonSettingDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements RadioGroup.OnCheckedChangeListener {
        public d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_voice_off /* 2131363776 */:
                        a.this.q.setIsOpenVoice(false);
                        return;
                    case R.id.rb_voice_on /* 2131363777 */:
                        a.this.q.setIsOpenVoice(true);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* compiled from: PendantCommonSettingDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements RadioGroup.OnCheckedChangeListener {
        public e() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_kt_color_blue /* 2131363736 */:
                        a.this.q.setKtColorType(1);
                        break;
                    case R.id.rb_kt_color_green /* 2131363737 */:
                        a.this.q.setKtColorType(0);
                        break;
                    case R.id.rb_kt_color_red /* 2131363739 */:
                        a.this.q.setKtColorType(2);
                        break;
                }
                if (a.this.r != null) {
                    a.this.r.f(a.this.q.getKtColorType());
                }
            }
        }
    }

    /* compiled from: PendantCommonSettingDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a(int i);

        void b(int i);

        void c();

        void d();

        void e(int i);

        void f(int i);
    }

    public a(@NonNull Context context) {
        this(context, R.style.Dialog2);
    }

    public a(@NonNull Context context, int i) {
        super(context, i);
    }

    public final boolean c() {
        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(this.s, PendantCustomEntity.class);
        return (this.q.getPlayType() == pendantCustomEntity.getPlayType() && this.q.getIsAutoPlay() == pendantCustomEntity.getIsAutoPlay() && this.q.getIsOpenVoice() == pendantCustomEntity.getIsOpenVoice() && this.q.getStrength() == pendantCustomEntity.getStrength() && this.q.getKtColorType() == pendantCustomEntity.getKtColorType() && this.q.getVoiceNum().equals(pendantCustomEntity.getVoiceNum()) && this.q.getChromaticAberration() == pendantCustomEntity.getChromaticAberration()) ? false : true;
    }

    public final void d() {
        if (this.b.getVisibility() == 0) {
            String obj = this.b.getText().toString();
            this.p = obj;
            if (TextUtils.isEmpty(obj)) {
                glide.w_.a.m.b.f("请输入挂件名称");
                return;
            }
        }
        if (this.r != null) {
            PendantCustomEntity pendantCustomEntity = this.q;
            if (pendantCustomEntity == null || pendantCustomEntity.getCreateTime() == 0) {
                this.r.c();
            } else if (c()) {
                this.r.d();
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        d();
        super.dismiss();
    }

    public void e(PendantCustomEntity pendantCustomEntity) {
        this.q = pendantCustomEntity;
        this.k.setVisibility(8);
        this.m.setVisibility(8);
        boolean isVideo = this.q.getIsVideo();
        int i = R.id.rb_voice_on;
        if (isVideo) {
            this.k.setVisibility(0);
            this.m.setVisibility(0);
            this.n.setText(this.q.getVoiceNum() + "");
            this.o.setProgress(this.q.getVoiceNum().intValue());
            this.c.setOnCheckedChangeListener(new C0192a());
            if (this.q.getPlayType() == 1) {
                this.c.check(R.id.rb_play_type_1);
            } else if (this.q.getPlayType() == 2) {
                this.c.check(R.id.rb_play_type_2);
            } else if (this.q.getPlayType() == 3) {
                this.c.check(R.id.rb_play_type_3);
            }
            this.d.setOnCheckedChangeListener(new b());
            this.d.check(this.q.getIsAutoPlay() ? R.id.rb_auto_play : R.id.rb_auto_play_no);
            this.e.setOnCheckedChangeListener(new c());
            this.e.check(this.q.getIsOpenVoice() ? R.id.rb_voice_on : R.id.rb_voice_off);
        }
        this.e.setOnCheckedChangeListener(new d());
        RadioGroup radioGroup = this.e;
        if (!this.q.getIsOpenVoice()) {
            i = R.id.rb_voice_off;
        }
        radioGroup.check(i);
        if (this.q.getIsPickGreen()) {
            this.f363f.setOnCheckedChangeListener(new e());
            if (this.q.getKtColorType() == 0) {
                this.f363f.check(R.id.rb_kt_color_green);
            } else if (this.q.getKtColorType() == 1) {
                this.f363f.check(R.id.rb_kt_color_blue);
            } else if (this.q.getKtColorType() == 2) {
                this.f363f.check(R.id.rb_kt_color_red);
            }
        } else {
            this.l.setVisibility(8);
            this.f363f.setVisibility(8);
        }
        this.s = glide.w_.a.m.f.a(pendantCustomEntity);
        if (this.q.getCreateTime() != 0) {
            this.a.setText(this.q.getPendantName());
            this.b.setVisibility(8);
        } else {
            this.b.setVisibility(0);
            this.b.setText(pendantCustomEntity.getPendantName());
        }
        this.g.setText(pendantCustomEntity.getStrength() + "");
        this.h.setProgress(pendantCustomEntity.getStrength());
        this.i.setText(pendantCustomEntity.getChromaticAberration() + "");
        this.j.setProgress(pendantCustomEntity.getChromaticAberration() + (-20));
    }

    public void f(int i) {
        this.n.setText(i + "");
        this.o.setProgress(i);
    }

    public void g(f fVar) {
        this.r = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
            case 2131364299:
                dismiss();
                return;
            case 2131364579:
                PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(this.s, PendantCustomEntity.class);
                this.q.setPlayType(pendantCustomEntity.getPlayType());
                this.q.setIsAutoPlay(pendantCustomEntity.getIsAutoPlay());
                this.q.setIsOpenVoice(pendantCustomEntity.getIsOpenVoice());
                this.q.setStrength(pendantCustomEntity.getStrength());
                this.q.setChromaticAberration(pendantCustomEntity.getChromaticAberration());
                dismiss();
                return;
            case R.id.tv_setting_init /* 2131365355 */:
                this.q.setPlayType(1);
                this.q.setIsAutoPlay(true);
                this.q.setIsOpenVoice(true);
                this.q.setStrength(30);
                this.q.setChromaticAberration(70);
                this.c.check(R.id.rb_play_type_1);
                this.d.check(R.id.rb_auto_play);
                this.e.check(R.id.rb_voice_on);
                this.g.setText(this.q.getStrength() + "");
                this.h.setProgress(this.q.getStrength());
                f fVar = this.r;
                if (fVar != null) {
                    fVar.a(this.q.getStrength());
                }
                this.i.setText(this.q.getChromaticAberration() + "");
                this.j.setProgress(this.q.getChromaticAberration() + (-20));
                f fVar2 = this.r;
                if (fVar2 != null) {
                    fVar2.b(this.q.getChromaticAberration());
                }
                this.q.setKtColorType(0);
                if (this.q.getKtColorType() == 0) {
                    this.f363f.check(R.id.rb_kt_color_green);
                } else if (this.q.getKtColorType() == 1) {
                    this.f363f.check(R.id.rb_kt_color_blue);
                } else if (this.q.getKtColorType() == 2) {
                    this.f363f.check(R.id.rb_kt_color_red);
                }
                f fVar3 = this.r;
                if (fVar3 != null) {
                    fVar3.f(this.q.getKtColorType());
                }
                this.n.setText("100");
                this.o.setProgress(100);
                f fVar4 = this.r;
                if (fVar4 != null) {
                    fVar4.e(100);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(getContext(), R.layout.pop_pendant_common_setting, null);
        this.a = (TextView) inflate.findViewById(2131365529);
        this.b = (EditText) inflate.findViewById(R.id.edit_pendant_name);
        this.c = (RadioGroup) inflate.findViewById(R.id.rg_play_type);
        this.d = (RadioGroup) inflate.findViewById(R.id.rg_auto_play);
        this.e = (RadioGroup) inflate.findViewById(R.id.rg_voice);
        this.f363f = (RadioGroup) inflate.findViewById(R.id.rg_kt_color);
        this.g = (TextView) inflate.findViewById(R.id.tv_kt_strength_num);
        this.h = (SeekBar) inflate.findViewById(R.id.seek_bar_kt_strength);
        this.i = (TextView) inflate.findViewById(R.id.tv_lm_latitude);
        this.j = (SeekBar) inflate.findViewById(R.id.seek_bar_lm_latitude);
        this.k = (LinearLayout) inflate.findViewById(R.id.ll_video_setting);
        this.l = (LinearLayout) inflate.findViewById(R.id.ll_kt_setting);
        this.m = (LinearLayout) inflate.findViewById(R.id.ll_pendant_voice);
        this.n = (TextView) inflate.findViewById(R.id.tv_pendant_voice);
        this.o = (SeekBar) inflate.findViewById(R.id.seek_bar_pendant_voice);
        this.h.setOnSeekBarChangeListener(this);
        this.j.setOnSeekBarChangeListener(this);
        this.o.setOnSeekBarChangeListener(this);
        inflate.findViewById(2131364579).setOnClickListener(this);
        inflate.findViewById(2131364299).setOnClickListener(this);
        inflate.findViewById(R.id.tv_setting_init).setOnClickListener(this);
        inflate.findViewById(2131362404).setOnClickListener(this);
        setContentView(inflate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = glide.w_.a.m.c.y();
        attributes.gravity = 80;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(2131099961);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z && seekBar.isPressed()) {
            switch (seekBar.getId()) {
                case R.id.seek_bar_kt_strength /* 2131364098 */:
                    this.g.setText(i + "");
                    this.q.setStrength(i);
                    f fVar = this.r;
                    if (fVar != null) {
                        fVar.a(i);
                        return;
                    }
                    return;
                case R.id.seek_bar_lm_latitude /* 2131364099 */:
                    int i2 = i + 20;
                    this.i.setText(i2 + "");
                    this.q.setChromaticAberration(i2);
                    f fVar2 = this.r;
                    if (fVar2 != null) {
                        fVar2.b(i2);
                        return;
                    }
                    return;
                case R.id.seek_bar_locus_time /* 2131364100 */:
                default:
                    return;
                case R.id.seek_bar_pendant_voice /* 2131364101 */:
                    this.n.setText(i + "");
                    this.q.setVoiceNum(i);
                    f fVar3 = this.r;
                    if (fVar3 != null) {
                        fVar3.e(i);
                        return;
                    }
                    return;
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
