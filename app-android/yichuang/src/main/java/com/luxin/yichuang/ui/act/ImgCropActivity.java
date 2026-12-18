package com.luxin.yichuang.ui.act;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.net.requestBean.WechatBindRequest;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.theartofdev.edmodo.cropper.CropImageView;
import glide.g_.a.n.h.h;
import glide.w_.a.f.d_;
import glide.w_.a.f.e_;
import glide.w_.a.f.f_;
import java.io.File;
import o.c0;
import o.d0;
import o.h0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ImgCropActivity extends BaseActivity {

    @BindView(2131362021)
    public CropImageView cropImageView;
    public String g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends h<Bitmap> {
        public a() {
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable glide.g_.a.n.i.b<? super Bitmap> bVar) {
            ImgCropActivity.this.cropImageView.f();
            ImgCropActivity.this.cropImageView.setImageBitmap(bitmap);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements d.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ImgCropActivity.this.C("正在上传头像，当前进度：" + this.a);
            }
        }

        public b() {
        }

        @Override // glide.w_.a.f.d_.b
        public void onProgress(int i) {
            ImgCropActivity.this.m().post(new a(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<String>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ String d;

            public a(String str) {
                this.d = str;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                glide.w_.a.m.b.f("修改成功");
                UserBean j = glide.w_.a.b.b.j();
                j.setHeadImage(this.d);
                glide.w_.a.b.b.N(j);
                ImgCropActivity.this.finish();
            }
        }

        public c(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            String data = baseObjectResponse.getData();
            WechatBindRequest wechatBindRequest = new WechatBindRequest();
            wechatBindRequest.setHeadImage(data);
            wechatBindRequest.setId(Integer.parseInt(glide.w_.a.b.b.i()));
            glide.a(((glide.r_.a.h.d.a) e.a().b(glide.r_.a.h.d.a_.class)).B0(wechatBindRequest).f(ImgCropActivity.this.j()), new a(data));
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public final void F(String str) {
        File file = new File(str);
        if (file.exists()) {
            d dVar = new d(h0.c(c0.d("multipart/form-data"), file));
            dVar.l(new b());
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).H2(d0.b.c("file", file.getName(), dVar), 5, glide.w_.a.b.b.i()), new c(false));
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_img_crop;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({2131364299})
    public void onClick(View view) {
        if (view.getId() != 2131364299) {
            return;
        }
        String str = this.g.split("\\.")[r5.length - 1];
        String absolutePath = getExternalFilesDir("corp_temp").getAbsolutePath();
        glide.w_.a.m.e.e(absolutePath);
        String str2 = absolutePath + File.separator + System.currentTimeMillis() + "." + str;
        Bitmap croppedImage = this.cropImageView.getCroppedImage();
        if (croppedImage != null) {
            glide.w_.a.m.c.N(croppedImage, str2, str);
            F(str2);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        glide.g_.a.n.e Y = new glide.g_.a.n.e().Y(Integer.MIN_VALUE, Integer.MIN_VALUE);
        l();
        glide.g_.a.e i = glide.g_.a.b.w(this).i();
        i.G0(this.g);
        i.q0(Y).x0(new a());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("图片裁剪", 2131099969);
        this.e.setIvBg(2131099961);
        this.e.f(8);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("path");
    }
}
