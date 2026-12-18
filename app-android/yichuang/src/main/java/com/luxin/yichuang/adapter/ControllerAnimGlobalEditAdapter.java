package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.d.j;
import glide.r_.a.p.e0;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerAnimGlobalEditAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public String a;
    public String b;
    public boolean c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ TransitionsAdapter a;

        public a(TransitionsAdapter transitionsAdapter) {
            this.a = transitionsAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            if (ControllerAnimGlobalEditAdapter.this.c) {
                q.a.a.c.c().l(new j("动画效果已禁用，请打开再使用"));
                return;
            }
            String str = "2-2-P-0-" + ((String) this.a.getItem(i));
            ControllerAnimGlobalEditAdapter.this.d('A' + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ RecyclerView a;
        public final /* synthetic */ int b;

        public b(ControllerAnimGlobalEditAdapter controllerAnimGlobalEditAdapter, RecyclerView recyclerView, int i) {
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

        public c(TransitionsAdapter transitionsAdapter) {
            this.a = transitionsAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            if (ControllerAnimGlobalEditAdapter.this.c) {
                q.a.a.c.c().l(new j("动画效果已禁用，请打开再使用"));
                return;
            }
            String str = "2-2-A-0-" + ((String) this.a.getItem(i));
            ControllerAnimGlobalEditAdapter.this.d('A' + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ RecyclerView a;
        public final /* synthetic */ int b;

        public d(ControllerAnimGlobalEditAdapter controllerAnimGlobalEditAdapter, RecyclerView recyclerView, int i) {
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

    public ControllerAnimGlobalEditAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_controller_anim_global_edit, list);
        this.a = "no_animation";
        this.b = "no_animation";
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_name);
        RecyclerView view = baseViewHolder.getView(R.id.rv_anim);
        String tierName = pendantTierBean.getTierName();
        textView.setText(tierName);
        int i = 0;
        view.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        if (tierName.contains("人像")) {
            String[] strArr = {"no_animation", "move_and_scale", "alpha", "small_to_bigger", "big_to_smaller", "left_to_right", "right_to_left", "top_to_bottom", "bottom_to_top"};
            TransitionsAdapter transitionsAdapter = new TransitionsAdapter((List<String>) Arrays.asList(strArr), getContext(), R.layout.item_transitions_kzq);
            transitionsAdapter.a = this.a;
            transitionsAdapter.setOnItemClickListener(new a(transitionsAdapter));
            int i2 = 0;
            while (true) {
                if (i2 >= 9) {
                    break;
                }
                if (this.a.equals(strArr[i2])) {
                    i = i2;
                    break;
                }
                i2++;
            }
            view.setAdapter(transitionsAdapter);
            view.postDelayed(new b(this, view, i), 30L);
            return;
        }
        String[] strArr2 = {"no_animation", "alpha", "small_to_bigger", "big_to_smaller", "left_to_right", "right_to_left", "top_to_bottom", "bottom_to_top"};
        TransitionsAdapter transitionsAdapter2 = new TransitionsAdapter((List<String>) Arrays.asList(strArr2), getContext(), R.layout.item_transitions_kzq);
        transitionsAdapter2.a = this.b;
        transitionsAdapter2.setOnItemClickListener(new c(transitionsAdapter2));
        int i3 = 0;
        while (true) {
            if (i3 >= 8) {
                break;
            }
            if (this.b.equals(strArr2[i3])) {
                i = i3;
                break;
            }
            i3++;
        }
        view.setAdapter(transitionsAdapter2);
        view.postDelayed(new d(this, view, i), 30L);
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
}
