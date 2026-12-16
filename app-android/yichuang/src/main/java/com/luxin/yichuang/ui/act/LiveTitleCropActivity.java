package com.luxin.yichuang.ui.act;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.meicam.sdk.NvsARFaceContext;
import com.six.common.base.BaseActivity;
import com.six.common.view.TitleBar;
import com.theartofdev.edmodo.cropper.CropImageView;
import f.g.a.e;
import f.g.a.n.h.h;
import f.r.a.d.v;
import java.io.File;
import t.a.a.c;
import t.a.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveTitleCropActivity extends BaseActivity {

    @BindView(2131362021)
    public CropImageView cropImageView;

    @BindView(2131363896)
    public RelativeLayout rlTitle;

    @BindView(R.id.tv_btn_save)
    public TextView tvBtnSave;

    @BindView(2131365531)
    public TitleBar tvTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TitleBar.a {
        public a() {
        }

        @Override // com.six.common.view.TitleBar.a
        public void a() {
            LiveTitleCropActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends h<Bitmap> {
        public b(int i, int i2) {
            super(i, i2);
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable f.g.a.n.i.b<? super Bitmap> bVar) {
            LiveTitleCropActivity.this.cropImageView.setImageBitmap(LiveTitleCropActivity.this.F(bitmap));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements d {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        public void a(File file) {
            LiveTitleCropActivity.this.D("保存成功");
            q.a.a.c.c().l(new v(this.a));
            LiveTitleCropActivity.this.finish();
        }

        public void onError(Throwable th) {
        }

        public void onStart() {
        }
    }

    public Bitmap F(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width >= 720 && height >= 1280) {
            return bitmap;
        }
        if (width - 720 < height - 1280) {
            if (width < 720) {
                float width2 = 720.0f / bitmap.getWidth();
                Matrix matrix = new Matrix();
                matrix.setScale(width2, width2);
                bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2.getHeight() >= 1280) {
                return bitmap2;
            }
            float height2 = 1280.0f / bitmap2.getHeight();
            Matrix matrix2 = new Matrix();
            matrix2.setScale(height2, height2);
            return Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), matrix2, true);
        }
        if (bitmap.getHeight() < 1280) {
            float height3 = 1280.0f / bitmap.getHeight();
            Matrix matrix3 = new Matrix();
            matrix3.setScale(height3, height3);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix3, true);
        }
        Bitmap bitmap3 = bitmap;
        if (width >= 720) {
            return bitmap3;
        }
        float width3 = 720.0f / bitmap3.getWidth();
        Matrix matrix4 = new Matrix();
        matrix4.setScale(width3, width3);
        return Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), bitmap3.getHeight(), matrix4, true);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_live_title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_btn_save})
    public void onClick(View view) {
        if (view.getId() != 2131364531) {
            return;
        }
        Bitmap croppedImage = this.cropImageView.getCroppedImage();
        String str = getCacheDir().getAbsolutePath() + System.currentTimeMillis() + ".jpg";
        if (!f.w.a.m.c.M(croppedImage, str)) {
            D("保存失败,请重试");
            return;
        }
        if (new File(str).length() > NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_FIST) {
            c.b i = t.a.a.c.i(this);
            i.h(str);
            i.f(100);
            i.j(str);
            i.i(new c(str));
            i.g();
            return;
        }
        D("保存成功");
        q.a.a.c.c().l(new v(str));
        finish();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.tvTitle.setTitle("编辑图片");
        this.tvTitle.setOnBackListener(new a());
        this.cropImageView.setAutoZoomEnabled(false);
        this.cropImageView.setAspectRatio(720, 1280);
        this.cropImageView.setMaxCropResultSize(720, 1280);
        this.cropImageView.setMinCropResultSize(720, 1280);
        String addBgOrQgLocalPath = f.r.a.n.c.l.size() > 0 ? f.r.a.n.c.l.get(0).getAddBgOrQgLocalPath() : "";
        if (TextUtils.isEmpty(addBgOrQgLocalPath)) {
            return;
        }
        e i = f.g.a.b.w(this).i();
        i.G0(addBgOrQgLocalPath);
        i.x0(new b(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }
}
