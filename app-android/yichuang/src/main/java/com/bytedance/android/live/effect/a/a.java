package com.bytedance.android.live.effect.a;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.ttcjpaysdk.base.theme.CJPayColorConstants;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.h;
import com.bytedance.android.live.effect.model.FilterModel;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.effect.template.FilterTemplate;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LiveFilterAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends RecyclerView.Adapter<b> {

    /* renamed from: a, reason: collision with root package name */
    private final int f3771a;

    /* renamed from: b, reason: collision with root package name */
    private List<FilterModel> f3772b;

    /* renamed from: c, reason: collision with root package name */
    private Context f3773c;
    private int d;
    private InterfaceC0104a e;

    /* compiled from: LiveFilterAdapter.java */
    /* renamed from: com.bytedance.android.live.effect.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InterfaceC0104a {
        void onItemClick(int i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(b bVar, int i) {
        a((b) ZeusTransformUtils.preCheckCast(bVar, b.class, "com.byted.broadcast.lite"), i);
    }

    public a(Context context, List<FilterModel> list, InterfaceC0104a interfaceC0104a, FilterTemplate filterTemplate) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List<FilterModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        InterfaceC0104a interfaceC0104a2 = (InterfaceC0104a) ZeusTransformUtils.wrapperContextForParams(interfaceC0104a, InterfaceC0104a.class, "com.byted.broadcast.lite");
        this.f3773c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f3772b = list2 == null ? new ArrayList<>() : list2;
        this.d = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3844a.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.e = interfaceC0104a2;
        if (filterTemplate.getF4012a() == -1) {
            this.f3771a = ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_live_filter_c, "layout", "ttlive_effect_item_live_filter_c");
        } else {
            this.f3771a = filterTemplate.getF4012a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(ZeusTransformUtils.inflate(LayoutInflater.from(this.f3773c), this.f3771a, viewGroup, false, "com.byted.broadcast.lite"));
    }

    public void a(final b bVar, final int i) {
        FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3772b.get(i), FilterModel.class, "com.byted.broadcast.lite");
        boolean z = i == this.d;
        bVar.f3778b.setVisibility(z ? 0 : 4);
        if (z) {
            if (LiveComposerMonitor.b()) {
                bVar.d.setTextColor(Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
            } else {
                bVar.d.setTextColor(ZeusTransformUtils.getResources(this.f3773c, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_filter_selected, "color", "ttlive_effect_broadcast_beauty_filter_selected")));
            }
        } else if (LiveComposerMonitor.b()) {
            bVar.d.setTextColor(Color.parseColor("#FFFFFF"));
        } else {
            bVar.d.setTextColor(ZeusTransformUtils.getResources(this.f3773c, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_filter_unselected, "color", "ttlive_effect_broadcast_beauty_filter_unselected")));
        }
        int filterType = filterModel.getFilterType();
        if (filterType == 0) {
            if (!LiveComposerMonitor.b()) {
                if (((Integer) ZeusTransformUtils.preCheckCast(LiveEffectSettingKeys.START_LIVE_STYLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                    bVar.f3779c.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_ic_start_live_no_select, "drawable", "ttlive_effect_ic_start_live_no_select"));
                } else {
                    bVar.f3779c.setImageDrawable(an.c(filterModel.getLocalFilter().getCoverResId()));
                }
            } else {
                bVar.f3779c.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_ic_start_live_no_select_ns, "drawable", "ttlive_effect_ic_start_live_no_select_ns"));
            }
            bVar.d.setText(filterModel.getLocalFilter().getName());
            bVar.f3777a.setVisibility(8);
            bVar.a();
        } else if (filterType == 1) {
            bVar.f3779c.setImageDrawable(an.c(filterModel.getLocalFilter().getCoverResId()));
            bVar.d.setText(filterModel.getLocalFilter().getName());
            bVar.f3777a.setVisibility(8);
            bVar.a();
        } else if (filterType == 2) {
            x.a(bVar.f3779c, a(filterModel.getEffect().getIconUrl()));
            bVar.d.setText(filterModel.getEffect().getName());
            if (h.a().c(filterModel)) {
                bVar.f3777a.setVisibility(0);
            } else {
                bVar.f3777a.setVisibility(8);
            }
            if (filterModel.isNew()) {
                bVar.a(filterModel);
            } else {
                bVar.a();
            }
        }
        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.effect.a.-$$Lambda$a$9mpt-V0-_SyhaoJXUKFSm2sQCsg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(i, bVar, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, b bVar, View view) {
        if (this.e != null) {
            this.d = i;
            b(bVar, i);
            this.e.onItemClick(i);
            notifyDataSetChanged();
        }
    }

    private void b(b bVar, int i) {
        List<FilterModel> list = this.f3772b;
        if (list == null || list.size() <= i || ((FilterModel) ZeusTransformUtils.preCheckCast(this.f3772b.get(i), FilterModel.class, "com.byted.broadcast.lite")).getEffect() == null) {
            return;
        }
        if (bVar != null) {
            bVar.a();
        }
        ((FilterModel) ZeusTransformUtils.preCheckCast(this.f3772b.get(i), FilterModel.class, "com.byted.broadcast.lite")).setNew(false);
        h.a().a(((FilterModel) ZeusTransformUtils.preCheckCast(this.f3772b.get(i), FilterModel.class, "com.byted.broadcast.lite")).getEffect().getId(), false);
    }

    private static ImageModel a(UrlModel urlModel) {
        ImageModel imageModel = new ImageModel();
        imageModel.setUri(urlModel.getUri());
        imageModel.setUrls(urlModel.getUrlList());
        return imageModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f3772b.size();
    }

    public void a(int i) {
        int i2 = this.d;
        this.d = i;
        com.bytedance.android.live.effect.base.a.a.f3844a.setValue(Integer.valueOf(this.d));
        notifyItemChanged(i2);
        notifyItemChanged(this.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveFilterAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        private final View f3777a;

        /* renamed from: b, reason: collision with root package name */
        private View f3778b;

        /* renamed from: c, reason: collision with root package name */
        private SimpleDraweeView f3779c;
        private TextView d;
        private View e;

        b(View view) {
            super(view);
            this.f3778b = view.findViewById(ZeusTransformUtils.mapRes(R.id.border, "id", "border"));
            this.f3779c = (SimpleDraweeView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), SimpleDraweeView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
            this.f3777a = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading"));
            this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_filter_dot, "id", "item_filter_dot"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(FilterModel filterModel) {
            if (filterModel.getEffect() == null) {
                this.e.setVisibility(4);
            } else if (filterModel.isNew()) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(4);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.e.setVisibility(4);
        }
    }
}
