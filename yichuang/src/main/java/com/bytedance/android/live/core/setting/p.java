package com.bytedance.android.live.core.setting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: SimpleRecycleAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class p<T> extends RecyclerView.Adapter {

    /* renamed from: a, reason: collision with root package name */
    private List<T> f3587a;

    /* renamed from: b, reason: collision with root package name */
    protected Context f3588b;

    /* renamed from: c, reason: collision with root package name */
    private LayoutInflater f3589c;
    private View.OnClickListener d;
    private View.OnLongClickListener e;

    public abstract int a(int i);

    public void a(com.bytedance.android.live.core.widget.b_.a aVar, T t, int i) {
    }

    public abstract void b(com.bytedance.android.live.core.widget.b_.a aVar, T t, int i);

    public void c(com.bytedance.android.live.core.widget.b_.a aVar, T t, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
    }

    public p(Context context, List<T> list) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List<T> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.d = new View.OnClickListener() { // from class: com.bytedance.android.live.core.setting.p.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getTag() == null || !ZeusTransformUtils.instanceOf(view.getTag(), com.bytedance.android.live.core.widget.b_.a.class)) {
                    return;
                }
                com.bytedance.android.live.core.widget.b_.a aVar = (com.bytedance.android.live.core.widget.b_.a) ZeusTransformUtils.preCheckCast(view.getTag(), com.bytedance.android.live.core.widget.b_.a.class, "com.byted.broadcast.lite");
                p pVar = p.this;
                pVar.a(aVar, pVar.b(aVar.getPosition()), aVar.getPosition());
            }
        };
        this.e = new View.OnLongClickListener() { // from class: com.bytedance.android.live.core.setting.p.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (view.getTag() == null || !ZeusTransformUtils.instanceOf(view.getTag(), com.bytedance.android.live.core.widget.b_.a.class)) {
                    return false;
                }
                com.bytedance.android.live.core.widget.b_.a aVar = (com.bytedance.android.live.core.widget.b_.a) ZeusTransformUtils.preCheckCast(view.getTag(), com.bytedance.android.live.core.widget.b_.a.class, "com.byted.broadcast.lite");
                p pVar = p.this;
                pVar.c(aVar, pVar.b(aVar.getPosition()), aVar.getPosition());
                return false;
            }
        };
        this.f3587a = list2;
        this.f3589c = LayoutInflater.from(context2);
        this.f3588b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = ZeusTransformUtils.inflate(this.f3589c, a(i), viewGroup, false, "com.byted.broadcast.lite");
        inflate.setOnClickListener(this.d);
        inflate.setOnLongClickListener(this.e);
        final com.bytedance.android.live.core.widget.b_.a aVar = new com.bytedance.android.live.core.widget.b_.a(inflate);
        inflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.live.core.setting.p.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                int adapterPosition = aVar.getAdapterPosition();
                if (adapterPosition < 0) {
                    return;
                }
                Object b2 = p.this.b(adapterPosition);
                aVar.b(b2);
                aVar.c();
                p.this.b(aVar, b2, adapterPosition);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                aVar.d();
                aVar.a();
            }
        });
        return aVar;
    }

    public T b(int i) {
        if (i < 0 || i >= this.f3587a.size()) {
            return null;
        }
        return this.f3587a.get(i);
    }

    public void a(List<T> list) {
        this.f3587a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.f3587a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
