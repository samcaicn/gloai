package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: UserFeatureLabelListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class as extends RecyclerView.Adapter<a> {
    private List<ImageModel> a;
    private View.OnClickListener b;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) ZeusTransformUtils.preCheckCast(viewHolder, a.class, "com.byted.broadcast.lite"), i);
    }

    public void a(List<ImageModel> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (CollectionUtils.isEmpty(list2)) {
            return;
        }
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.clear();
        this.a.addAll(list2);
        notifyDataSetChanged();
    }

    public void a(View.OnClickListener onClickListener) {
        this.b = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_user_card_label_icon_layout, "layout", "ttlive_user_card_label_icon_layout"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    public void a(a aVar, int i) {
        if (CollectionUtils.isEmpty(this.a) || i >= this.a.size()) {
            return;
        }
        aVar.a((ImageModel) ZeusTransformUtils.preCheckCast(this.a.get(i), ImageModel.class, "com.byted.broadcast.lite"), this.b);
    }

    public int getItemCount() {
        List<ImageModel> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* compiled from: UserFeatureLabelListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a extends RecyclerView.ViewHolder {
        final int a;
        ImageView b;

        public a(View view) {
            super(view);
            this.b = (ImageView) ZeusTransformUtils.preCheckCast(this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_user_card_label_icon, "id", "ttlive_user_card_label_icon")), ImageView.class, "com.byted.broadcast.lite");
            this.a = com.bytedance.android.live.core.utils.an.a(16.0f);
        }

        public void a(ImageModel imageModel, View.OnClickListener onClickListener) {
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            if (imageModel == null) {
                return;
            }
            if (imageModel.getImageType() == 7 || imageModel.getImageType() == 5 || imageModel.getImageType() == 6) {
                UIUtils.setViewVisibility(this.b, 8);
                return;
            }
            com.bytedance.android.live.core.utils.z.a(this.b, imageModel, -1, -1, true, 0, new z.a() { // from class: com.bytedance.android.livesdk.chatroom.ui.as.a.1
                public void a(ImageModel imageModel2) {
                }

                public void a(ImageModel imageModel2, Exception exc) {
                }

                public void a(ImageModel imageModel2, int i, int i2, boolean z) {
                    if (i2 <= 0 || i <= 0) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = a.this.b.getLayoutParams();
                    int i3 = a.this.a;
                    layoutParams.height = i3;
                    layoutParams.width = (i * i3) / i2;
                    a.this.b.setLayoutParams(layoutParams);
                }
            });
            UIUtils.setClickListener(true, this.itemView, onClickListener2);
            this.itemView.setTag(imageModel);
        }
    }
}
