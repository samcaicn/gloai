package com.bytedance.android.livesdk.preview.video;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BasePreviewViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/preview/video/BasePreviewViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bind", "", PlayerMonitorEvent.LEVEL_INFO, "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BasePreviewViewHolder extends RecyclerView.ViewHolder {
    public abstract void a(d dVar);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePreviewViewHolder(View view) {
        super(view);
        l.d(view, "itemView");
    }
}
