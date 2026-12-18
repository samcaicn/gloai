package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.RecordCountDownAdapter;
import glide.i_.a.a.a.g.d;
import java.util.ArrayList;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordCountDownPop extends BasePopupWindow {
    public b k;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public final /* synthetic */ RecordCountDownAdapter a;
        public final /* synthetic */ List b;

        public a(RecordCountDownAdapter recordCountDownAdapter, List list) {
            this.a = recordCountDownAdapter;
            this.b = list;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            this.a.b(i);
            this.a.notifyDataSetChanged();
            if (RecordCountDownPop.this.k != null) {
                RecordCountDownPop.this.k.a((String) this.b.get(i));
            }
            RecordCountDownPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(String str);
    }

    public RecordCountDownPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099930));
        this.recyclerView.setLayoutManager(new LinearLayoutManager(i()));
        ArrayList arrayList = new ArrayList();
        arrayList.add("关闭");
        arrayList.add("3秒");
        arrayList.add("5秒");
        arrayList.add("10秒");
        RecordCountDownAdapter recordCountDownAdapter = new RecordCountDownAdapter(arrayList);
        recordCountDownAdapter.setOnItemClickListener(new a(recordCountDownAdapter, arrayList));
        this.recyclerView.setAdapter(recordCountDownAdapter);
    }

    public View b() {
        View e = e(R.layout.pop_record_count_down);
        ButterKnife.bind(this, e);
        return e;
    }

    public void f0(b bVar) {
        this.k = bVar;
    }
}
