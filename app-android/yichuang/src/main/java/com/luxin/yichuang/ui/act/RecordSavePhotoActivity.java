package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.github.chrisbanes.photoview.PhotoView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.pop.SaveTemplatePop;
import com.luxin.yichuang.ui.fragment.RecordWorksFragment;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.g_.a.j.k.h;
import glide.w_.a.b.c;
import glide.w_.a.m.e;
import glide.w_.a.m.j;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordSavePhotoActivity extends BaseActivity {
    public String g;
    public boolean h;

    @BindView(R.id.ll_save)
    public LinearLayout llSave;

    @BindView(R.id.photoView)
    public PhotoView photoView;

    @BindView(R.id.tv_anew)
    public TextView tvAnew;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public a() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            RecordSavePhotoActivity.this.J(false);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            RecordSavePhotoActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {
        public final /* synthetic */ SaveTemplatePop a;
        public final /* synthetic */ boolean b;

        public b(SaveTemplatePop saveTemplatePop, boolean z) {
            this.a = saveTemplatePop;
            this.b = z;
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.RecordSavePhotoActivity] */
        /* JADX WARN: Type inference failed for: r1v8, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.RecordSavePhotoActivity] */
        @Override // glide.w_.a.i.b.a
        public void affirm() {
            String f0 = this.a.f0();
            if (TextUtils.isEmpty(f0)) {
                glide.w_.a.m.b.f("作品名不能为空");
                return;
            }
            String str = e.p() + File.separator + f0 + ".jpg";
            if (RecordSavePhotoActivity.this.I(new File(str).getName())) {
                if (!e.A(RecordSavePhotoActivity.this.g, str)) {
                    glide.w_.a.m.b.f("保存失败");
                    return;
                }
                var r1 = RecordSavePhotoActivity.this;
                r1.l();
                e.B(r1, str);
                glide.w_.a.m.b.f("保存成功");
                if (this.b) {
                    RecordWorksFragment.l = str;
                }
                this.a.f();
                var r0 = RecordSavePhotoActivity.this;
                r0.l();
                RecordWorksActivity.G(r0);
                c.i().e(LmZbActivity.class);
                RecordSavePhotoActivity.this.finish();
            }
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void K(Context context, String str, boolean z) {
        Intent intent = new Intent(context, (Class<?>) RecordSavePhotoActivity.class);
        intent.putExtra("imgPath", str);
        intent.putExtra("isSave", z);
        context.startActivity(intent);
    }

    public final boolean I(String str) {
        File[] listFiles = new File(e.p()).listFiles();
        if (listFiles == null) {
            return true;
        }
        for (File file : listFiles) {
            if (file.getName().equals(str)) {
                glide.w_.a.m.b.f("该作品名已存在");
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(boolean z) {
        l();
        SaveTemplatePop saveTemplatePop = new SaveTemplatePop(this);
        String f2 = j.f(System.currentTimeMillis());
        saveTemplatePop.g0(25);
        saveTemplatePop.j0("保存作品");
        saveTemplatePop.i0(f2);
        saveTemplatePop.h0(new b(saveTemplatePop, z));
        saveTemplatePop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_record_save_photo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_save, R.id.iv_finish, R.id.tv_anew, R.id.tv_share})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_finish /* 2131362479 */:
                if (!this.h) {
                    finish();
                    return;
                }
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.l0("您拍摄的作品还没保存哦，是否要保存呢？");
                tipPop.j0("不要了");
                tipPop.i0("保存作品");
                tipPop.p0(new a());
                tipPop.a0();
                return;
            case R.id.tv_anew /* 2131364331 */:
                finish();
                return;
            case R.id.tv_save /* 2131365280 */:
                J(false);
                return;
            case R.id.tv_share /* 2131365359 */:
                J(true);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        if (this.h) {
            e.e(this.g);
        }
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        RecordWorksFragment.l = "";
        if (this.h) {
            l();
            glide.g_.a.b.w(this).t(this.g).i0(true).g(h.b).A0(this.photoView);
        } else {
            l();
            glide.g_.a.b.w(this).t(this.g).A0(this.photoView);
            this.llSave.setVisibility(8);
            this.tvAnew.setVisibility(8);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("imgPath");
        this.h = intent.getBooleanExtra("isSave", false);
    }
}
