package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseLiveGiftViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b<T extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> extends RecyclerView.ViewHolder {
    private boolean a;
    protected int i;
    protected a<T> j;

    /* compiled from: BaseLiveGiftViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a<T> {
        void a(T t);

        void b(T t);
    }

    public abstract void a(T t);

    public b(View view) {
        super(view);
    }

    public void a(T t, int i) {
        this.i = i;
        a((b<T>) t);
    }

    public void a() {
        this.a = false;
    }

    public void b() {
        this.a = true;
    }

    public void a(a<T> aVar) {
        this.j = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }
}
