package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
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
import glide.r_.a.d.j;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerAnimHomeCourseEditAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public String a;
    public String b;
    public boolean c;
    public boolean d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ TransitionsAdapter a;

        public a(TransitionsAdapter transitionsAdapter) {
            this.a = transitionsAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            if (ControllerAnimHomeCourseEditAdapter.this.c) {
                q.a.a.c.c().l(new j("动画效果已禁用，请打开再使用"));
                return;
            }
            String str = "1-2-P-0-" + ((String) this.a.getItem(i));
            ControllerAnimHomeCourseEditAdapter.this.d('A' + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ RecyclerView a;
        public final /* synthetic */ int b;

        public b(ControllerAnimHomeCourseEditAdapter controllerAnimHomeCourseEditAdapter, RecyclerView recyclerView, int i) {
            this.a = recyclerView;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = this.a;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(this.b);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ TransitionsAdapter a;
        public final /* synthetic */ PendantCustomEntity b;

        public c(TransitionsAdapter transitionsAdapter, PendantCustomEntity pendantCustomEntity) {
            this.a = transitionsAdapter;
            this.b = pendantCustomEntity;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            if (ControllerAnimHomeCourseEditAdapter.this.c) {
                q.a.a.c.c().l(new j("动画效果已禁用，请打开再使用"));
                return;
            }
            String str = "1-2-" + this.b.getTier() + "-" + this.b.getId() + "-" + ((String) this.a.getItem(i));
            ControllerAnimHomeCourseEditAdapter.this.d('A' + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ RecyclerView a;
        public final /* synthetic */ int b;

        public d(ControllerAnimHomeCourseEditAdapter controllerAnimHomeCourseEditAdapter, RecyclerView recyclerView, int i) {
            this.a = recyclerView;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = this.a;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(this.b);
            }
        }
    }

    public ControllerAnimHomeCourseEditAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_controller_anim_home_course_edit, list);
        this.a = "no_animation";
        this.b = "no_animation";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [boolean, int] */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        Object r11;
        int i;
        int i2;
        boolean z;
        int i3;
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_no_pendant);
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_tier_resource);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tier_resource_name);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_skip_location);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_skip_location_2);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_anim_all_or_current);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_anim_type);
        RecyclerView view = baseViewHolder.getView(R.id.rv_anim);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_have_data);
        TextView textView8 = (TextView) baseViewHolder.getView(R.id.tv_rx_use_all);
        String tierName = pendantTierBean.getTierName();
        textView2.setVisibility(8);
        linearLayout.setVisibility(8);
        appCompatImageView.setVisibility(8);
        textView3.setVisibility(8);
        textView4.setVisibility(8);
        textView5.setVisibility(8);
        view.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        String str = "use_all_transitions";
        if (TextUtils.equals("P", tierName)) {
            textView.setText(d0.a(tierName) + "-人像");
            textView3.setVisibility(8);
            linearLayout.setVisibility(0);
            textView4.setVisibility(0);
            textView5.setVisibility(0);
            String[] strArr = {"use_all_transitions", "move_and_scale", "alpha", "small_to_bigger", "big_to_smaller", "left_to_right", "right_to_left", "top_to_bottom", "bottom_to_top"};
            ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
            if (this.d) {
                z = true;
                arrayList.add(1, "use_locus_anim");
            } else {
                z = true;
            }
            TransitionsAdapter transitionsAdapter = new TransitionsAdapter(arrayList, getContext(), R.layout.item_transitions_kzq);
            transitionsAdapter.d(z);
            transitionsAdapter.a = pendantTierBean.getPortraitAnim();
            String portraitAnim = pendantTierBean.getPortraitAnim();
            textView6.setText("本场");
            textView7.setText(glide.r_.a.b.b.a(pendantTierBean.getPortraitAnim()));
            if (TextUtils.equals(pendantTierBean.getPortraitAnim(), "no_animation")) {
                transitionsAdapter.a = "use_all_transitions";
                textView6.setText("全局");
                textView7.setText(glide.r_.a.b.b.a(this.a));
                if (this.a.equals("no_animation")) {
                    textView8.setVisibility(8);
                } else {
                    textView8.setText("人像全局动画效果已生效:" + glide.r_.a.b.b.a(this.a));
                    textView8.setVisibility(0);
                }
            } else {
                textView8.setVisibility(8);
                str = portraitAnim;
            }
            transitionsAdapter.c = this.a;
            int i4 = 0;
            while (true) {
                if (i4 >= 9) {
                    i3 = 0;
                    break;
                } else {
                    if (str.equals(strArr[i4])) {
                        i3 = i4;
                        break;
                    }
                    i4++;
                }
            }
            transitionsAdapter.setOnItemClickListener(new a(transitionsAdapter));
            view.setAdapter(transitionsAdapter);
            view.postDelayed(new b(this, view, i3), 30L);
            return;
        }
        textView.setText(d0.a(tierName));
        PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
        if (usePendantCustomEntity != null && usePendantCustomEntity.isSel()) {
            appCompatImageView.setVisibility(0);
            textView3.setVisibility(0);
            linearLayout.setVisibility(0);
            glide.g_.a.b.u(getContext()).t(usePendantCustomEntity.getThumbnailUrl()).A0(appCompatImageView);
            textView3.setText(usePendantCustomEntity.getPendantName());
            String[] strArr2 = {"use_all_transitions", "alpha", "small_to_bigger", "big_to_smaller", "left_to_right", "right_to_left", "top_to_bottom", "bottom_to_top"};
            ArrayList arrayList2 = new ArrayList(Arrays.asList(strArr2));
            if (this.e && TextUtils.equals("A", usePendantCustomEntity.getTier())) {
                r11 = 1;
                arrayList2.add(1, "use_locus_anim");
            } else {
                r11 = 1;
            }
            if (this.f16f && TextUtils.equals("B", usePendantCustomEntity.getTier())) {
                arrayList2.add(r11, "use_locus_anim");
            }
            if (this.g && TextUtils.equals("C", usePendantCustomEntity.getTier())) {
                arrayList2.add(r11, "use_locus_anim");
            }
            if (this.h && TextUtils.equals("U", usePendantCustomEntity.getTier())) {
                arrayList2.add(r11, "use_locus_anim");
            }
            if (this.i && TextUtils.equals("V", usePendantCustomEntity.getTier())) {
                arrayList2.add(r11, "use_locus_anim");
            }
            if (this.j && TextUtils.equals("W", usePendantCustomEntity.getTier())) {
                arrayList2.add(r11, "use_locus_anim");
            }
            TransitionsAdapter transitionsAdapter2 = new TransitionsAdapter(arrayList2, getContext(), R.layout.item_transitions_kzq);
            transitionsAdapter2.d(r11);
            transitionsAdapter2.a = usePendantCustomEntity.getTransitionsSel();
            String transitionsSel = usePendantCustomEntity.getTransitionsSel();
            textView6.setText("本场");
            textView7.setText(glide.r_.a.b.b.a(usePendantCustomEntity.getTransitionsSel()));
            if (TextUtils.equals(usePendantCustomEntity.getTransitionsSel(), "no_animation")) {
                transitionsAdapter2.a = "use_all_transitions";
                textView6.setText("全局");
                textView7.setText(glide.r_.a.b.b.a(this.b));
                if (this.b.equals("no_animation")) {
                    textView8.setVisibility(8);
                } else {
                    textView8.setText("挂件全局动画效果已生效:" + glide.r_.a.b.b.a(this.b));
                    textView8.setVisibility(0);
                }
                i = 8;
            } else {
                i = 8;
                textView8.setVisibility(8);
                str = transitionsSel;
            }
            transitionsAdapter2.c = this.b;
            int i5 = 0;
            while (true) {
                if (i5 >= i) {
                    i2 = 0;
                    break;
                } else {
                    if (str.equals(strArr2[i5])) {
                        i2 = i5;
                        break;
                    }
                    i5++;
                }
            }
            transitionsAdapter2.setOnItemClickListener(new c(transitionsAdapter2, usePendantCustomEntity));
            view.setAdapter(transitionsAdapter2);
            view.postDelayed(new d(this, view, i2), 30L);
            return;
        }
        textView2.setVisibility(0);
    }

    public final void d(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public void e(String str, String str2) {
        this.a = str;
        this.b = str2;
        notifyDataSetChanged();
    }

    public void f(boolean z) {
        this.c = z;
    }

    public void g(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        boolean z9 = this.e;
        boolean z10 = true;
        if (z9 != z) {
            this.d = z;
            z8 = true;
        } else {
            z8 = false;
        }
        if (z9 != z2) {
            this.e = z2;
            z8 = true;
        }
        if (this.f16f != z3) {
            this.f16f = z3;
            z8 = true;
        }
        if (this.g != z4) {
            this.g = z4;
            z8 = true;
        }
        if (this.h != z5) {
            this.h = z5;
            z8 = true;
        }
        if (this.i != z6) {
            this.i = z6;
            z8 = true;
        }
        if (this.j != z7) {
            this.j = z7;
        } else {
            z10 = z8;
        }
        if (z10) {
            notifyDataSetChanged();
        }
    }
}
