package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.view.NiceImageView;
import glide.i_.a.a.a.g.d;
import glide.r_.a.d.j;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerAnimHomeCourseZbAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17f;
    public boolean g;
    public boolean h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public final /* synthetic */ TransitionsAdapter a;

        public a(TransitionsAdapter transitionsAdapter) {
            this.a = transitionsAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            if (ControllerAnimHomeCourseZbAdapter.this.a) {
                c.c().l(new j("动画效果已禁用，请打开再使用"));
                return;
            }
            String str = (String) this.a.getItem(i);
            String str2 = "1-1-P-0-" + str;
            if (str.equals("skip_location_1")) {
                ControllerAnimHomeCourseZbAdapter.this.e(214);
                return;
            }
            if (str.equals("skip_location_2")) {
                ControllerAnimHomeCourseZbAdapter.this.e(314);
                return;
            }
            ControllerAnimHomeCourseZbAdapter.this.f('A' + str2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements d {
        public final /* synthetic */ TransitionsAdapter a;
        public final /* synthetic */ PendantCustomEntity b;

        public b(TransitionsAdapter transitionsAdapter, PendantCustomEntity pendantCustomEntity) {
            this.a = transitionsAdapter;
            this.b = pendantCustomEntity;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            if (ControllerAnimHomeCourseZbAdapter.this.a) {
                c.c().l(new j("动画效果已禁用，请打开再使用"));
                return;
            }
            String str = "1-1-" + this.b.getTier() + "-" + this.b.getId() + "-" + ((String) this.a.getItem(i));
            ControllerAnimHomeCourseZbAdapter.this.f('A' + str);
        }
    }

    public ControllerAnimHomeCourseZbAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_controller_anim_home_course_zb, list);
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_no_pendant);
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_tier_resource);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tier_p);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tier_resource_name);
        RecyclerView view = baseViewHolder.getView(R.id.rv_anim);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_have_data);
        String tierName = pendantTierBean.getTierName();
        imageView.setVisibility(8);
        appCompatImageView.setVisibility(8);
        textView2.setVisibility(8);
        linearLayout.setVisibility(8);
        view.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        if (TextUtils.equals("P", tierName)) {
            textView.setText(d0.a(tierName) + "-人像");
            textView3.setVisibility(8);
            imageView.setVisibility(0);
            linearLayout.setVisibility(0);
            ArrayList arrayList = new ArrayList(Arrays.asList("skip_location_1", "skip_location_2", "alpha", "small_to_bigger", "big_to_smaller", "left_to_right", "right_to_left", "top_to_bottom", "bottom_to_top"));
            if (this.b) {
                arrayList.add(2, "use_locus_anim");
            }
            TransitionsAdapter transitionsAdapter = new TransitionsAdapter(arrayList, getContext(), R.layout.item_transitions_kzq);
            transitionsAdapter.setOnItemClickListener(new a(transitionsAdapter));
            view.setAdapter(transitionsAdapter);
            return;
        }
        textView.setText(d0.a(tierName));
        PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
        if (usePendantCustomEntity != null && usePendantCustomEntity.isSel()) {
            linearLayout.setVisibility(0);
            appCompatImageView.setVisibility(0);
            glide.g_.a.b.u(getContext()).t(usePendantCustomEntity.getThumbnailUrl()).A0(appCompatImageView);
            textView3.setText(usePendantCustomEntity.getPendantName());
            ArrayList arrayList2 = new ArrayList(Arrays.asList("alpha", "small_to_bigger", "big_to_smaller", "left_to_right", "right_to_left", "top_to_bottom", "bottom_to_top"));
            if (this.c && TextUtils.equals("A", usePendantCustomEntity.getTier())) {
                arrayList2.add(0, "use_locus_anim");
            }
            if (this.d && TextUtils.equals("B", usePendantCustomEntity.getTier())) {
                arrayList2.add(0, "use_locus_anim");
            }
            if (this.e && TextUtils.equals("C", usePendantCustomEntity.getTier())) {
                arrayList2.add(0, "use_locus_anim");
            }
            if (this.f17f && TextUtils.equals("U", usePendantCustomEntity.getTier())) {
                arrayList2.add(0, "use_locus_anim");
            }
            if (this.g && TextUtils.equals("V", usePendantCustomEntity.getTier())) {
                arrayList2.add(0, "use_locus_anim");
            }
            if (this.h && TextUtils.equals("W", usePendantCustomEntity.getTier())) {
                arrayList2.add(0, "use_locus_anim");
            }
            TransitionsAdapter transitionsAdapter2 = new TransitionsAdapter(arrayList2, getContext(), R.layout.item_transitions_kzq);
            transitionsAdapter2.setOnItemClickListener(new b(transitionsAdapter2, usePendantCustomEntity));
            view.setAdapter(transitionsAdapter2);
            return;
        }
        textView2.setVisibility(0);
    }

    public final void e(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void f(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public void g(boolean z) {
        this.a = z;
    }

    public void h(int i) {
    }

    public void i(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        boolean z9 = this.c;
        boolean z10 = true;
        if (z9 != z) {
            this.b = z;
            z8 = true;
        } else {
            z8 = false;
        }
        if (z9 != z2) {
            this.c = z2;
            z8 = true;
        }
        if (this.d != z3) {
            this.d = z3;
            z8 = true;
        }
        if (this.e != z4) {
            this.e = z4;
            z8 = true;
        }
        if (this.f17f != z5) {
            this.f17f = z5;
            z8 = true;
        }
        if (this.g != z6) {
            this.g = z6;
            z8 = true;
        }
        if (this.h != z7) {
            this.h = z7;
        } else {
            z10 = z8;
        }
        if (z10) {
            notifyDataSetChanged();
        }
    }
}
