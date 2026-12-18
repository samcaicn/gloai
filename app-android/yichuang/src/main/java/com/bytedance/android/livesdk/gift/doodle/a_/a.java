package com.bytedance.android.livesdk.gift.doodle.a_;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.gift.doodle.e;
import com.bytedance.android.livesdk.gift.doodle.h;
import com.bytedance.android.livesdk.gift.doodle.i;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: DoodleGiftAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends RecyclerView.Adapter<e> implements h {
    private Context a;
    private LayoutInflater b;
    private List<f> c;
    private i d;
    private f e;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((e) ZeusTransformUtils.preCheckCast(viewHolder, e.class, "com.byted.broadcast.lite"), i);
    }

    public a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.b = LayoutInflater.from(context2);
        this.c = new ArrayList();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new e(ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_item_doodle_gift, "layout", "ttlive_item_doodle_gift"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    public void a(e eVar, int i) {
        f fVar = (f) ZeusTransformUtils.preCheckCast(this.c.get(i), glide.class, "com.byted.broadcast.lite");
        if (fVar == null || !fVar.f()) {
            return;
        }
        eVar.a(fVar);
        eVar.a(this);
        eVar.a(fVar.w());
    }

    public void a(List<f> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int size = list2.size() % 4;
        if (size > 0) {
            for (int i = 0; i < 4 - size; i++) {
                com.bytedance.android.livesdk.gift.model.c cVar = new com.bytedance.android.livesdk.gift.model.c();
                cVar.a(true);
                cVar.a(-1L);
                list2.add(new f(cVar));
            }
        }
        this.c.clear();
        this.c.addAll(list2);
    }

    public int getItemCount() {
        return this.c.size();
    }

    public f a(long j) {
        Iterator<f> it = this.c.iterator();
        while (it.hasNext()) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, "com.byted.broadcast.lite");
            if (fVar != null && fVar.s() == j) {
                return fVar;
            }
        }
        return null;
    }

    public int b(long j) {
        for (int i = 0; i < this.c.size(); i++) {
            if (this.c.get(i) != null && ((f) ZeusTransformUtils.preCheckCast(this.c.get(i), glide.class, "com.byted.broadcast.lite")).s() == j) {
                return i;
            }
        }
        return -1;
    }

    public void a(i iVar) {
        this.d = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.doodle.h
    public void a(RecyclerView.ViewHolder viewHolder, Object obj) {
        if (ZeusTransformUtils.instanceOf(viewHolder, e.class) && ZeusTransformUtils.instanceOf(obj, glide.class)) {
            b((f) ZeusTransformUtils.preCheckCast(obj, glide.class, "com.byted.broadcast.lite"));
        }
    }

    private void b(f fVar) {
        if (!fVar.w()) {
            f fVar2 = this.e;
            if (fVar2 != null) {
                this.d.a(fVar2, b.a.IDLE);
            }
            this.e = fVar;
            this.d.a(fVar, b.a.NORMAL_SELECTED);
        }
    }

    public void a(f fVar) {
        if (fVar == null) {
            return;
        }
        b(fVar);
    }
}
