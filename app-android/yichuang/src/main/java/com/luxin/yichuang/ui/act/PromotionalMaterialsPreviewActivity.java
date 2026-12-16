package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PreviewAdapter;
import com.six.common.base.BaseActivity;
import com.six.common.photos.PhotoBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromotionalMaterialsPreviewActivity extends BaseActivity {
    public List<PhotoBean> g;
    public int h;

    @BindView(R.id.tv_right)
    public TextView tvRight;

    @BindView(R.id.view_pager)
    public ViewPager2 viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends ViewPager2.OnPageChangeCallback {
        public a() {
        }

        public void onPageSelected(int i) {
            super.onPageSelected(i);
            PromotionalMaterialsPreviewActivity.this.tvRight.setText((i + 1) + "/" + PromotionalMaterialsPreviewActivity.this.g.size());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PromotionalMaterialsPreviewActivity promotionalMaterialsPreviewActivity = PromotionalMaterialsPreviewActivity.this;
            promotionalMaterialsPreviewActivity.viewPager.setCurrentItem(promotionalMaterialsPreviewActivity.h, false);
        }
    }

    public static void H(Context context, ArrayList<PhotoBean> arrayList, int i) {
        Intent intent = new Intent(context, (Class<?>) PromotionalMaterialsPreviewActivity.class);
        intent.putParcelableArrayListExtra("photoBeanList", arrayList);
        intent.putExtra("index", i);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_promotionnal_materials_preview;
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
        this.e.setTitle("返回");
        this.viewPager.setUserInputEnabled(true);
        RecyclerView childAt = this.viewPager.getChildAt(0);
        childAt.getLayoutManager().setItemPrefetchEnabled(false);
        childAt.setItemViewCacheSize(0);
        this.viewPager.setAdapter(new PreviewAdapter(this.g));
        this.viewPager.registerOnPageChangeCallback(new a());
        if (this.h != 0) {
            m().post(new b());
        }
        this.tvRight.setText((this.h + 1) + "/" + this.g.size());
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getParcelableArrayListExtra("photoBeanList");
        this.h = intent.getIntExtra("index", 0);
    }
}
