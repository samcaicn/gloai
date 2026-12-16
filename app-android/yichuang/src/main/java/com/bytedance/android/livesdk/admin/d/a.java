package com.bytedance.android.livesdk.admin.d;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.admin.b.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AdminListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends RecyclerView.Adapter<com.bytedance.android.livesdk.common.a> {
    private Context a;
    private List<com.bytedance.android.livesdk.admin.b.b> b;
    private c c;
    private String d;
    private long e;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((com.bytedance.android.livesdk.common.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.livesdk.common.a.class, "com.byted.broadcast.lite"), i);
    }

    public a(Context context, String str, long j) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = new ArrayList();
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.d = str;
        this.e = j;
    }

    public void a(c cVar) {
        List<com.bytedance.android.livesdk.admin.b.b> a;
        this.c = cVar;
        if (cVar == null || (a = cVar.a()) == null || a.size() <= 0) {
            return;
        }
        this.b.clear();
        this.b.addAll(a);
        notifyDataSetChanged();
    }

    public void a(String str) {
        User user;
        for (int size = this.b.size() - 1; size >= 0; size--) {
            com.bytedance.android.livesdk.admin.b.b bVar = (com.bytedance.android.livesdk.admin.b.b) ZeusTransformUtils.preCheckCast(this.b.get(size), com.bytedance.android.livesdk.admin.b.b.class, "com.byted.broadcast.lite");
            if (bVar != null && (user = bVar.a) != null && TextUtils.equals(user.getId(), str)) {
                this.b.remove(size);
                notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.livesdk.common.a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this.a, ZeusTransformUtils.inflate(LayoutInflater.from(this.a), ZeusTransformUtils.mapRes(R.layout.ttlive_item_banned_list, "layout", "ttlive_item_banned_list"), viewGroup, false, "com.byted.broadcast.lite"), this.d, this.e);
    }

    public void a(com.bytedance.android.livesdk.common.a aVar, int i) {
        aVar.a((com.bytedance.android.livesdk.admin.b.b) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.admin.b.b.class, "com.byted.broadcast.lite"));
    }

    public int getItemCount() {
        return this.b.size();
    }
}
