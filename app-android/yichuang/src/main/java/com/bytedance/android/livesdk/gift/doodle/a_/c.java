package com.bytedance.android.livesdk.gift.doodle.a_;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.gift.doodle.f;
import com.bytedance.android.livesdk.gift.doodle.h;
import com.bytedance.android.livesdk.gift.doodle.i;
import com.bytedance.android.livesdk.gift.model.DoodleTemplate;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DoodleTemplateAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends RecyclerView.Adapter<f> implements h {
    private Context a;
    private LayoutInflater b;
    private List<DoodleTemplate> c;
    private i d;
    private DoodleTemplate e;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((f) ZeusTransformUtils.preCheckCast(viewHolder, glide.class, "com.byted.broadcast.lite"), i);
    }

    public c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.b = LayoutInflater.from(context2);
        this.c = new ArrayList();
    }

    public void a(List<DoodleTemplate> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        this.c.clear();
        this.c.addAll(list2);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public f onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new f(ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_item_doodle_template, "layout", "ttlive_item_doodle_template"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    public void a(f fVar, int i) {
        DoodleTemplate doodleTemplate = (DoodleTemplate) ZeusTransformUtils.preCheckCast(this.c.get(i), DoodleTemplate.class, "com.byted.broadcast.lite");
        if (doodleTemplate.id == 0 || doodleTemplate.image == null || doodleTemplate.image.getUrls() == null || doodleTemplate.image.getUrls().isEmpty()) {
            return;
        }
        fVar.a(doodleTemplate);
        fVar.a(this);
        fVar.a(doodleTemplate.isSelected());
    }

    public int getItemCount() {
        return this.c.size();
    }

    public void a(i iVar) {
        this.d = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.doodle.h
    public void a(RecyclerView.ViewHolder viewHolder, Object obj) {
        if (ZeusTransformUtils.instanceOf(viewHolder, glide.class) && ZeusTransformUtils.instanceOf(obj, DoodleTemplate.class)) {
            a((DoodleTemplate) ZeusTransformUtils.preCheckCast(obj, DoodleTemplate.class, "com.byted.broadcast.lite"));
        }
    }

    private void a(DoodleTemplate doodleTemplate) {
        if (!doodleTemplate.isSelected()) {
            DoodleTemplate doodleTemplate2 = this.e;
            if (doodleTemplate2 != null) {
                this.d.a(doodleTemplate2, b.a.IDLE);
            }
            this.e = doodleTemplate;
            this.d.a(doodleTemplate, b.a.NORMAL_SELECTED);
        }
    }

    public int a(long j) {
        for (int i = 0; i < this.c.size(); i++) {
            if (this.c.get(i) != null && ((DoodleTemplate) ZeusTransformUtils.preCheckCast(this.c.get(i), DoodleTemplate.class, "com.byted.broadcast.lite")).getId() == j) {
                return i;
            }
        }
        return -1;
    }

    public void a() {
        DoodleTemplate doodleTemplate = this.e;
        if (doodleTemplate != null) {
            this.d.a(doodleTemplate, b.a.IDLE);
        }
        this.e = null;
    }

    public DoodleTemplate b() {
        return this.e;
    }
}
