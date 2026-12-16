package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PromotionalMaterialsBean;
import com.luxin.yichuang.ui.act.PromotionalMaterialsPreviewActivity;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.photos.PhotoBean;
import f.i.a.a.a.g.d;
import f.w.a.m.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromotionalMaterialsMainAdapter extends BaseRecyclerAdapter<PromotionalMaterialsBean.ListMain> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public final /* synthetic */ PromotionalMaterialsSonAdapter a;

        public a(PromotionalMaterialsSonAdapter promotionalMaterialsSonAdapter) {
            this.a = promotionalMaterialsSonAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.a.getData().iterator();
            while (it.hasNext()) {
                arrayList.add(new PhotoBean(((PromotionalMaterialsBean.ListMain.ListSon) it.next()).getUrl()));
            }
            PromotionalMaterialsPreviewActivity.H(PromotionalMaterialsMainAdapter.this.getContext(), arrayList, i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
    }

    public PromotionalMaterialsMainAdapter(@Nullable List<PromotionalMaterialsBean.ListMain> list) {
        super(R.layout.item_promotional_materials_main, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PromotionalMaterialsBean.ListMain listMain) {
        f.w.a.m.a.b("aaac", "convert_" + baseViewHolder.getAdapterPosition());
        TextView textView = (TextView) baseViewHolder.findView(R.id.tv_text);
        TextView textView2 = (TextView) baseViewHolder.findView(2131365518);
        RecyclerView findView = baseViewHolder.findView(R.id.recycler_view_content);
        CardView findView2 = baseViewHolder.findView(R.id.card_video);
        ImageView imageView = (ImageView) baseViewHolder.findView(R.id.iv_video_cover);
        TextView textView3 = (TextView) baseViewHolder.findView(R.id.tv_play_video);
        textView.setText(listMain.getWenan());
        textView2.setText(j.h(listMain.getCreateDate()));
        findView.setVisibility(8);
        findView2.setVisibility(8);
        textView3.setVisibility(8);
        if (listMain.getList().size() >= 1) {
            PromotionalMaterialsBean.ListMain.ListSon listSon = listMain.getList().get(0);
            if (listSon.getType() == 2) {
                findView2.setVisibility(0);
                if (!TextUtils.isEmpty(listSon.getFengmianUrl()) && imageView != null) {
                    f.g.a.b.u(getContext()).t(listSon.getFengmianUrl()).A0(imageView);
                }
                if (listMain.isPlay()) {
                    textView3.setText("暂停视频");
                } else {
                    textView3.setText("播放视频");
                }
                f.w.a.m.a.b("aaac", " cardVideo.addView(videoPlayView3)_" + baseViewHolder.getAdapterPosition());
                return;
            }
            findView.setVisibility(0);
            findView.setLayoutManager(new GridLayoutManager(getContext(), 3));
            PromotionalMaterialsSonAdapter promotionalMaterialsSonAdapter = new PromotionalMaterialsSonAdapter(listMain.getList());
            promotionalMaterialsSonAdapter.setOnItemClickListener(new a(promotionalMaterialsSonAdapter));
            findView.setAdapter(promotionalMaterialsSonAdapter);
        }
    }

    public void c(b bVar) {
    }
}
