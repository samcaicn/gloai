package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PhoneListAdapter;
import com.luxin.yichuang.adapter.PreviewAdapter;
import com.six.common.base.BaseActivity;
import com.six.common.photos.PhotoBean;
import glide.i_.a.a.a.g.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PreviewActivity extends BaseActivity {
    public PreviewAdapter g;
    public PhoneListAdapter h;
    public int i;

    @BindView(R.id.iv_photo_select)
    public ImageView ivPhotoSelect;
    public int j = 1;
    public int k;
    public String l;

    @BindView(R.id.ll_bottom)
    public LinearLayout llBottom;

    @BindView(2131363896)
    public RelativeLayout rlTitle;

    @BindView(R.id.rv_photo)
    public RecyclerView rvPhoto;

    @BindView(2131364737)
    public TextView tvDone;

    @BindView(2131364781)
    public TextView tvFileName;

    @BindView(R.id.view_pager)
    public ViewPager2 viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements PreviewAdapter.e {
        public a() {
        }

        @Override // com.luxin.yichuang.adapter.PreviewAdapter.e
        public void a() {
            if (!TextUtils.isEmpty(PreviewActivity.this.l)) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends ViewPager2.OnPageChangeCallback {
        public b() {
        }

        public void onPageSelected(int i) {
            super.onPageSelected(i);
            if (TextUtils.isEmpty(PreviewActivity.this.l)) {
                PhotoBean photoBean = (PhotoBean) PreviewActivity.this.g.getItem(i);
                PreviewActivity.this.e.setTitle((i + 1) + "/" + PreviewActivity.this.i);
                PreviewActivity.this.tvFileName.setText(photoBean.a);
                if (photoBean.i) {
                    PreviewActivity.this.ivPhotoSelect.setBackgroundResource(R.drawable.icon_photo_select_1);
                } else {
                    PreviewActivity.this.ivPhotoSelect.setBackgroundResource(R.drawable.icon_photo_select_0);
                }
                int indexOf = PreviewActivity.this.h.getData().indexOf(photoBean);
                if (indexOf != -1) {
                    PreviewActivity.this.rvPhoto.scrollToPosition(indexOf);
                }
                PreviewActivity.this.h.b(photoBean.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements d {
        public c() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            PhotoBean photoBean = (PhotoBean) PreviewActivity.this.h.getItem(i);
            PreviewActivity.this.h.b(photoBean.a);
            int indexOf = PreviewActivity.this.g.getData().indexOf(photoBean);
            if (indexOf == -1 || indexOf == PreviewActivity.this.viewPager.getCurrentItem()) {
                return;
            }
            PreviewActivity.this.viewPager.setCurrentItem(indexOf, false);
        }
    }

    public static void L(Activity activity, int i) {
        Intent intent = new Intent(activity, (Class<?>) PreviewActivity.class);
        intent.putExtra("skipIndex", i);
        activity.startActivityForResult(intent, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K() {
        if (glide.w_.a.h.d.c() <= 0) {
            this.tvDone.setText(getString(2131886266, new Object[]{Integer.valueOf(glide.w_.a.h.d.c()), Integer.valueOf(this.j)}));
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f);
            scaleAnimation.setDuration(210L);
            this.tvDone.startAnimation(scaleAnimation);
            this.tvDone.setVisibility(8);
            return;
        }
        this.tvDone.setText(getString(2131886266, new Object[]{Integer.valueOf(glide.w_.a.h.d.c()), Integer.valueOf(this.j)}));
        if (this.tvDone.getVisibility() == 8) {
            this.tvDone.setVisibility(0);
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
            scaleAnimation2.setDuration(210L);
            this.tvDone.startAnimation(scaleAnimation2);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_preview;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({2131364737, R.id.ll_photo_select})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131363310) {
            if (id != 2131364737) {
                return;
            }
            if (glide.w_.a.h.d.a_.size() == 0) {
                glide.w_.a.m.b.f("请先选择图片");
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("save", "save");
            setResult(5, intent);
            finish();
            return;
        }
        if (((PhotoBean) this.g.getItem(this.viewPager.getCurrentItem())).i) {
            glide.w_.a.h.d.g((PhotoBean) this.g.getItem(this.viewPager.getCurrentItem()));
            this.ivPhotoSelect.setBackgroundResource(R.drawable.icon_photo_select_0);
            if (glide.w_.a.h.d.d().size() == 0) {
                this.rvPhoto.setVisibility(8);
            }
        } else {
            this.rvPhoto.setVisibility(0);
            if (glide.w_.a.h.d.c() >= this.j) {
                return;
            }
            glide.w_.a.h.d.a((PhotoBean) this.g.getItem(this.viewPager.getCurrentItem()));
            this.ivPhotoSelect.setBackgroundResource(R.drawable.icon_photo_select_1);
            this.rvPhoto.scrollToPosition(glide.w_.a.h.d.d().size() - 1);
        }
        ((PhotoBean) this.g.getItem(this.viewPager.getCurrentItem())).i = !((PhotoBean) this.g.getItem(this.viewPager.getCurrentItem())).i;
        this.h.notifyDataSetChanged();
        K();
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
        this.j = glide.w_.a.h.c.d;
        this.viewPager.setUserInputEnabled(true);
        RecyclerView childAt = this.viewPager.getChildAt(0);
        childAt.getLayoutManager().setItemPrefetchEnabled(false);
        childAt.setItemViewCacheSize(0);
        A();
        glide.w_.a.h.b bVar = new glide.w_.a.h.b();
        if (TextUtils.isEmpty(this.l)) {
            arrayList = bVar.j();
            this.llBottom.setVisibility(8);
            this.tvDone.setVisibility(8);
            this.e.setIvBg(2131099961);
        } else {
            arrayList = new ArrayList<>();
            arrayList.add(new PhotoBean(this.l));
            this.e.setTitle("预览", 2131099969);
            this.llBottom.setVisibility(8);
            this.tvDone.setVisibility(8);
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
        PhoneListAdapter phoneListAdapter = new PhoneListAdapter(glide.w_.a.h.d.d());
        this.h = phoneListAdapter;
        phoneListAdapter.setOnItemClickListener(new c());
        this.rvPhoto.setAdapter(this.h);
        if (TextUtils.isEmpty(this.l)) {
            this.e.setTitle((this.k + 1) + "/" + this.i, 2131099969);
        }
        this.viewPager.setCurrentItem(this.k, false);
        if (glide.w_.a.h.d.d().size() == 0) {
            this.rvPhoto.setVisibility(8);
        }
        K();
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.k = intent.getIntExtra("skipIndex", 0);
        this.l = intent.getStringExtra("previewPath");
    }
}
