package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PreviewAdapter;
import com.luxin.yichuang.adapter.PreviewBottomAdapter;
import com.six.common.base.BaseActivity;
import com.six.common.photos.PhotoBean;
import glide.r_.a.p.a0;
import glide.t_.a.f;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PreviewActivity2 extends BaseActivity {
    public PreviewAdapter g;
    public PreviewBottomAdapter h;
    public int i;

    @BindView(R.id.iv_save)
    public ImageView ivSave;
    public int j;
    public String k;
    public String l;

    @BindView(R.id.ll_bottom)
    public LinearLayout llBottom;
    public int m;

    @BindView(R.id.rv_photo)
    public RecyclerView rvPhoto;

    @BindView(R.id.view_pager)
    public ViewPager2 viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements PreviewAdapter.e {
        public a() {
        }

        @Override // com.luxin.yichuang.adapter.PreviewAdapter.e
        public void a() {
            if (!TextUtils.isEmpty(PreviewActivity2.this.k)) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends ViewPager2.OnPageChangeCallback {
        public b() {
        }

        public void onPageSelected(int i) {
            super.onPageSelected(i);
            if (TextUtils.isEmpty(PreviewActivity2.this.k)) {
                PreviewActivity2.this.e.setTitle((i + 1) + "/" + PreviewActivity2.this.i);
                PreviewActivity2.this.m = i;
                if (i != PreviewActivity2.this.h.b()) {
                    PreviewActivity2.this.h.c(i);
                    PreviewActivity2.this.rvPhoto.scrollToPosition(i);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            PreviewActivity2.this.m = i;
            if (i != PreviewActivity2.this.h.b()) {
                PreviewActivity2.this.h.c(i);
                PreviewActivity2.this.viewPager.setCurrentItem(i, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends glide.w_.a.g.e {
        public d() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            PreviewActivity2.this.y(200);
            PreviewActivity2 previewActivity2 = PreviewActivity2.this;
            previewActivity2.N(((PhotoBean) previewActivity2.h.getItem(PreviewActivity2.this.m)).b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends l {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public e(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [com.luxin.yichuang.ui.act.PreviewActivity2, android.content.Context, com.six.common.base.BaseActivity] */
        public void onComplete() {
            if (PreviewActivity2.this.viewPager == null) {
                return;
            }
            glide.w_.a.m.e.A(this.a, this.b);
            var r0 = PreviewActivity2.this;
            r0.l();
            glide.w_.a.m.e.B(r0, this.b);
            PreviewActivity2.this.o();
            glide.w_.a.m.b.f("保存相册成功");
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [com.luxin.yichuang.ui.act.PreviewActivity2, android.content.Context, com.six.common.base.BaseActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.b);
            PreviewActivity2 previewActivity2 = PreviewActivity2.this;
            if (previewActivity2.viewPager == null) {
                return;
            }
            previewActivity2.o();
            glide.b("onFail:" + th);
            var r3 = PreviewActivity2.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (PreviewActivity2.this.viewPager == null || eVar.c() <= 0) {
                return;
            }
            PreviewActivity2 previewActivity2 = PreviewActivity2.this;
            previewActivity2.C("正在下载素材\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%");
        }
    }

    public static void O(Activity activity, int i, String str) {
        Intent intent = new Intent(activity, (Class<?>) PreviewActivity2.class);
        intent.putExtra("skipIndex", i);
        intent.putExtra("name", str);
        activity.startActivityForResult(intent, 5);
    }

    public final synchronized void N(String str) {
        String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str2).exists()) {
            str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        String[] split = str.split("\\.");
        if (split.length >= 2) {
            int i = this.m + 1;
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            String str3 = File.separator;
            sb.append(str3);
            sb.append(glide.w_.a.m.c.m());
            sb.append(str3);
            sb.append("易创使用场景案例");
            sb.append(str3);
            sb.append(this.l);
            sb.append(i);
            sb.append(".");
            sb.append(split[split.length - 1]);
            String sb2 = sb.toString();
            if (glide.w_.a.m.e.q(sb2)) {
                o();
                glide.w_.a.m.b.f("保存相册成功");
                return;
            }
            String str4 = str2 + str3 + glide.w_.a.m.c.m() + str3 + "易创使用场景案例" + str3 + this.l + (this.m + 1) + ".tif";
            glide.w_.a.m.c.e(str4);
            m.j().s(new File(str4));
            m.j().r(str, new e(str4, sb2));
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_preview2;
    }

    @OnClick({R.id.iv_save})
    public void onClick(View view) {
        if (view.getId() != 2131362715) {
            return;
        }
        l();
        new glide.w_.a.g.c(this).b(new d(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        PreviewAdapter previewAdapter = this.g;
        if (previewAdapter != null) {
            previewAdapter.c();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        List<PhotoBean> arrayList;
        this.viewPager.setUserInputEnabled(true);
        RecyclerView childAt = this.viewPager.getChildAt(0);
        childAt.getLayoutManager().setItemPrefetchEnabled(false);
        childAt.setItemViewCacheSize(0);
        A();
        glide.w_.a.h.b bVar = new glide.w_.a.h.b();
        if (TextUtils.isEmpty(this.k)) {
            arrayList = bVar.j();
            this.e.setIvBg(2131099961);
        } else {
            arrayList = new ArrayList<>();
            arrayList.add(new PhotoBean(this.k));
            this.e.setTitle("预览", 2131099969);
            this.e.setIvBg(2131099961);
        }
        this.e.f(8);
        PreviewAdapter previewAdapter = new PreviewAdapter(arrayList);
        this.g = previewAdapter;
        previewAdapter.d(new a());
        this.i = bVar.j().size();
        this.viewPager.setAdapter(this.g);
        this.viewPager.registerOnPageChangeCallback(new b());
        this.rvPhoto.setLayoutManager(new LinearLayoutManager(this, 0, false));
        PreviewBottomAdapter previewBottomAdapter = new PreviewBottomAdapter(arrayList);
        this.h = previewBottomAdapter;
        previewBottomAdapter.setOnItemClickListener(new c());
        this.rvPhoto.setAdapter(this.h);
        if (TextUtils.isEmpty(this.k)) {
            this.e.setTitle((this.j + 1) + "/" + this.i, 2131099969);
        }
        this.viewPager.setCurrentItem(this.j, false);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.j = intent.getIntExtra("skipIndex", 0);
        this.k = intent.getStringExtra("previewPath");
        this.l = intent.getStringExtra("name");
        this.m = this.j;
    }
}
