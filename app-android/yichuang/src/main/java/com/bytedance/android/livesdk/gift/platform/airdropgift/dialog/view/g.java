package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseLiveAirdropGiftViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class g<T extends com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> extends RecyclerView.ViewHolder {
    private boolean a;
    protected a<T> i;

    /* compiled from: BaseLiveAirdropGiftViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a<T> {
        void a(T t);
    }

    public abstract void a(T t);

    public g(View view) {
        super(view);
    }

    public void k() {
        this.a = false;
    }

    public void l() {
        this.a = true;
    }

    public void a(a<T> aVar) {
        this.i = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }
}
