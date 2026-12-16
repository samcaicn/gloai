package com.bytedance.android.livesdk.chatroom.ui;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: LandscapeSwitchVideoQualityDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J1\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\u0007\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00060\nJ\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u0006¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LandscapeVideoQualityViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bindData", "", "name", "", "onSelectListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "select", "unselect", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.s, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeVideoQualityViewHolder extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeVideoQualityViewHolder(View view) {
        super(view);
        kotlin.jvm.internal.l.d(view, "itemView");
    }

    public final void a(String str, Function1<? super String, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(function12, "onSelectListener");
        View view = this.itemView;
        kotlin.jvm.internal.l.b(view, "itemView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_video_quality, "id", "tv_video_quality")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "itemView.tv_video_quality");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        this.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(this, function12, str), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LandscapeSwitchVideoQualityDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.s$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        final /* synthetic */ LandscapeVideoQualityViewHolder a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ String c;

        a(LandscapeVideoQualityViewHolder landscapeVideoQualityViewHolder, Function1 function1, String str) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = landscapeVideoQualityViewHolder;
            this.b = function12;
            this.c = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.a();
            this.b.invoke(this.c);
        }
    }

    public final void a() {
        View view = this.itemView;
        kotlin.jvm.internal.l.b(view, "itemView");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.dot_selected, "id", "dot_selected"));
        kotlin.jvm.internal.l.b(findViewById, "itemView.dot_selected");
        findViewById.setVisibility(0);
        View view2 = this.itemView;
        kotlin.jvm.internal.l.b(view2, "itemView");
        ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_video_quality, "id", "tv_video_quality")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#FECB00"));
    }

    public final void b() {
        View view = this.itemView;
        kotlin.jvm.internal.l.b(view, "itemView");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.dot_selected, "id", "dot_selected"));
        kotlin.jvm.internal.l.b(findViewById, "itemView.dot_selected");
        findViewById.setVisibility(8);
        View view2 = this.itemView;
        kotlin.jvm.internal.l.b(view2, "itemView");
        ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_video_quality, "id", "tv_video_quality")), TextView.class, "com.byted.broadcast.lite")).setTextColor(com.bytedance.android.live.core.utils.an.b(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white")));
    }
}
