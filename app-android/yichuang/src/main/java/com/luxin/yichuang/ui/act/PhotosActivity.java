package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.faceunity.fulivedemo.utils.OnMultiClickListener;
import com.luxin.yichuang.ui.fragment.AddBgPhotoFragment;
import com.six.common.base.BaseActivity;
import glide.r_.a.n.c;
import glide.w_.a.h.d;
import glide.w_.a.m.b;
import glide.w_.a.m.e;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhotosActivity extends BaseActivity {
    public int g;
    public String h;
    public boolean i;
    public TextView j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends OnMultiClickListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.PhotosActivity] */
        public void onMultiClick(View view) {
            if (c.l.size() == 0) {
                b.f("请先选择图片或者视频");
                return;
            }
            if (PhotosActivity.this.g == 0) {
                PhotosActivity.this.setResult(-1, new Intent());
            } else if (PhotosActivity.this.g == 1) {
                try {
                    if (glide.w_.a.h.c.f418f && e.v(d.a_.get(0).b)) {
                        PhotosActivity.this.setResult(-1, new Intent());
                    } else {
                        var r0 = PhotosActivity.this;
                        r0.l();
                        Intent intent = new Intent((Context) r0, Class.forName(PhotosActivity.this.h));
                        intent.putExtra("is_prospect", PhotosActivity.this.i);
                        intent.putExtra("path", c.l.get(0).getAddBgOrQgLocalPath());
                        PhotosActivity.this.startActivity(intent);
                    }
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
            PhotosActivity.this.finish();
        }
    }

    public static void I(AppCompatActivity appCompatActivity, String str) {
        Intent intent = new Intent((Context) appCompatActivity, (Class<?>) PhotosActivity.class);
        intent.putExtra("class_name", str);
        appCompatActivity.startActivityForResult(intent, 2);
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        glide.w_.a.h.c.a();
        super.finish();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return 2131558473;
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        c.c();
        d.b();
        this.e.f(0);
        if (glide.w_.a.h.c.c || glide.w_.a.h.c.b) {
            this.e.setTitle("选择照片");
        }
        if (glide.w_.a.h.c.a) {
            this.e.setTitle("选择视频");
        }
        if ((glide.w_.a.h.c.c || glide.w_.a.h.c.b) && glide.w_.a.h.c.a) {
            this.e.setTitle("选择照片或者视频");
        }
        getSupportFragmentManager().beginTransaction().add(2131362137, AddBgPhotoFragment.m0(0)).commit();
        this.j = (TextView) findViewById(2131364737);
        this.j.setText("0 / " + glide.w_.a.h.c.d + " 确认");
        this.j.setOnClickListener(new a());
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshSelThemeEvent(glide.r_.a.d.b bVar) {
        if (bVar.a() == 2) {
            this.j.setText(c.l.size() + " / " + glide.w_.a.h.c.d + " 确认");
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = glide.w_.a.h.c.e;
        int i = glide.w_.a.h.c.d;
        this.h = intent.getStringExtra("class_name");
        this.i = intent.getBooleanExtra("is_prospect", false);
    }
}
