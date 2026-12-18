package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: AudienceResolutionPickerDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB@\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012#\b\u0002\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R,\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "dataList", "", "Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionItemInfo;", "selectedCallback", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "selectedItem", "", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getDataList", "()Ljava/util/List;", "getSelectedCallback", "()Lkotlin/jvm/functions/Function1;", "createAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog$ResolutionItemViewHolder;", "getLayoutId", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "ResolutionItemView", "ResolutionItemViewHolder", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudienceResolutionPickerDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    private final List<AudienceResolutionItemInfo> a;
    private final Function1<String, kotlin.ab> b;

    public final List<AudienceResolutionItemInfo> a() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AudienceResolutionPickerDialog(android.content.Context r3, java.util.List<com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionItemInfo> r4, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.ab> r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            java.util.List r4 = (java.util.List) r4
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataList"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "selectedCallback"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r3)
            r2.a = r4
            r2.b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog.<init>(android.content.Context, java.util.List, kotlin.jvm.functions.Function1):void");
    }

    public final Function1<String, kotlin.ab> b() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.mAudienceResolutionPickerRv, "id", "mAudienceResolutionPickerRv")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView, "mAudienceResolutionPickerRv");
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3, 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.mAudienceResolutionPickerRv, "id", "mAudienceResolutionPickerRv")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView2, "mAudienceResolutionPickerRv");
        recyclerView2.setAdapter(c());
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.mAudienceResolutionPickerTvTitle, "id", "mAudienceResolutionPickerTvTitle")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "mAudienceResolutionPickerTvTitle");
        TextPaint paint = textView.getPaint();
        kotlin.jvm.internal.l.b(paint, "mAudienceResolutionPickerTvTitle.paint");
        paint.setFakeBoldText(true);
    }

    /* compiled from: AudienceResolutionPickerDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog$createAdapter$1", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog$ResolutionItemViewHolder;", "getItemCount", "", "onBindViewHolder", "", "holder", "pos", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends RecyclerView.Adapter<b> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AudienceResolutionPickerDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "selectedItem", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.ui.e$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends kotlin.jvm.internal.m implements Function1<String, kotlin.ab> {
            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
                return kotlin.ab.a;
            }

            public final void a(String str) {
                kotlin.jvm.internal.l.d(str, "selectedItem");
                AudienceResolutionPickerDialog.this.b().invoke(str);
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(AudienceResolutionPickerDialog.this.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    AudienceResolutionItemInfo audienceResolutionItemInfo = (AudienceResolutionItemInfo) ZeusTransformUtils.preCheckCast(it.next(), AudienceResolutionItemInfo.class, "com.byted.broadcast.lite");
                    if ((!kotlin.jvm.internal.l.a(audienceResolutionItemInfo.getB(), str)) && (!kotlin.jvm.internal.l.a(audienceResolutionItemInfo.getC(), "disable"))) {
                        audienceResolutionItemInfo.a("unselected");
                    }
                }
                RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(AudienceResolutionPickerDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.mAudienceResolutionPickerRv, "id", "mAudienceResolutionPickerRv")), RecyclerView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(recyclerView, "mAudienceResolutionPickerRv");
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                AudienceResolutionPickerDialog.this.dismiss();
            }
        }

        c() {
        }

        public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a((b) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite"), i);
        }

        public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }

        public b a(ViewGroup viewGroup, int i) {
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AudienceResolutionPickerDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            return new b(new a(context, (Function1) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite")));
        }

        public int getItemCount() {
            return AudienceResolutionPickerDialog.this.a().size();
        }

        public void a(b bVar, int i) {
            kotlin.jvm.internal.l.d(bVar, "holder");
            bVar.a((AudienceResolutionItemInfo) ZeusTransformUtils.preCheckCast(AudienceResolutionPickerDialog.this.a().get(i), AudienceResolutionItemInfo.class, "com.byted.broadcast.lite"), i);
        }
    }

    private final RecyclerView.Adapter<b> c() {
        return (RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(new c(), RecyclerView.Adapter.class, "com.byted.broadcast.lite");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_audience_video_resolution_picker, "layout", "ttlive_dialog_audience_video_resolution_picker");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudienceResolutionPickerDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog$ResolutionItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "resolutionView", "Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog$ResolutionItemView;", "(Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog$ResolutionItemView;)V", "getResolutionView", "()Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog$ResolutionItemView;", "bindData", "", "audienceResolutionItemInfo", "Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionItemInfo;", "pos", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends RecyclerView.ViewHolder {
        private final a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super((View) ZeusTransformUtils.preCheckCast(aVar, View.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.d(aVar, "resolutionView");
            this.a = aVar;
        }

        public final void a(AudienceResolutionItemInfo audienceResolutionItemInfo, int i) {
            kotlin.jvm.internal.l.d(audienceResolutionItemInfo, "audienceResolutionItemInfo");
            this.a.a(audienceResolutionItemInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudienceResolutionPickerDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B2\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012#\b\u0002\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R,\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionPickerDialog$ResolutionItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "selectedCallback", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "selectedItem", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "getSelectedCallback", "()Lkotlin/jvm/functions/Function1;", "tv", "Landroid/widget/TextView;", "getTv", "()Landroid/widget/TextView;", "tv$delegate", "Lkotlin/Lazy;", "render", "resolutionInfo", "Lcom/bytedance/android/livesdk/chatroom/ui/AudienceResolutionItemInfo;", "renderColorAndBg", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends FrameLayout {
        private final kotlin.g a;
        private final Function1<String, kotlin.ab> b;

        private final TextView b() {
            return (TextView) ZeusTransformUtils.preCheckCast(this.a.a(), TextView.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.content.Context r4, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.ab> r5) {
            /*
                r3 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.d(r4, r0)
                java.lang.String r0 = "selectedCallback"
                kotlin.jvm.internal.l.d(r5, r0)
                r3.<init>(r4)
                r3.b = r5
                com.bytedance.android.livesdk.chatroom.ui.e$a$b r5 = new com.bytedance.android.livesdk.chatroom.ui.e$a$b
                r5.<init>(r4)
                java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
                kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
                kotlin.g r5 = kotlin.h.a(r5)
                r3.a = r5
                android.view.ViewGroup$MarginLayoutParams r5 = new android.view.ViewGroup$MarginLayoutParams
                r0 = 1107296256(0x42000000, float:32.0)
                float r0 = com.bytedance.android.uicomponent.b_.a(r4, r0)
                int r0 = (int) r0
                r2 = -1
                r5.<init>(r2, r0)
                r0 = 1097859072(0x41700000, float:15.0)
                float r0 = com.bytedance.android.uicomponent.b_.a(r4, r0)
                int r0 = (int) r0
                r5.bottomMargin = r0
                r0 = 1082130432(0x40800000, float:4.0)
                float r2 = com.bytedance.android.uicomponent.b_.a(r4, r0)
                int r2 = (int) r2
                r5.leftMargin = r2
                float r4 = com.bytedance.android.uicomponent.b_.a(r4, r0)
                int r4 = (int) r4
                r5.rightMargin = r4
                java.lang.Class<android.view.ViewGroup$LayoutParams> r4 = android.view.ViewGroup.LayoutParams.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r4, r1)
                android.view.ViewGroup$LayoutParams r4 = (android.view.ViewGroup.LayoutParams) r4
                r3.setLayoutParams(r4)
                android.widget.TextView r4 = r3.b()
                java.lang.Class<android.view.View> r5 = android.view.View.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
                android.view.View r4 = (android.view.View) r4
                r3.addView(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog.a.<init>(android.content.Context, kotlin.jvm.functions.Function1):void");
        }

        public final Function1<String, kotlin.ab> a() {
            return this.b;
        }

        /* compiled from: AudienceResolutionPickerDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.ui.e$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b extends kotlin.jvm.internal.m implements Function0<TextView> {
            final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context) {
                super(0);
                this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TextView invoke() {
                TextView textView = new TextView(this.a);
                textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                return textView;
            }
        }

        public final void a(AudienceResolutionItemInfo audienceResolutionItemInfo) {
            kotlin.jvm.internal.l.d(audienceResolutionItemInfo, "resolutionInfo");
            b().setText((CharSequence) ZeusTransformUtils.preCheckCast(audienceResolutionItemInfo.getB(), CharSequence.class, "com.byted.broadcast.lite"));
            b(audienceResolutionItemInfo);
            setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new ViewOnClickListenerC0073a(audienceResolutionItemInfo), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AudienceResolutionPickerDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.ui.e$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class ViewOnClickListenerC0073a implements View.OnClickListener {
            final /* synthetic */ AudienceResolutionItemInfo b;

            ViewOnClickListenerC0073a(AudienceResolutionItemInfo audienceResolutionItemInfo) {
                this.b = audienceResolutionItemInfo;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String c = this.b.getC();
                if (kotlin.jvm.internal.l.a(c, "disable")) {
                    com.bytedance.android.uicomponent.c.b bVar = com.bytedance.android.uicomponent.c.b.a;
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_audience_resolution_disable_tip, "string", "ttlive_audience_resolution_disable_tip"));
                    kotlin.jvm.internal.l.b(string, "context.getString(R.stri…e_resolution_disable_tip)");
                    com.bytedance.android.uicomponent.c.b.a(bVar, context, string, 0, false, 12, (Object) null);
                    return;
                }
                this.b.a(kotlin.jvm.internal.l.a(c, "selected") ? "unselected" : "selected");
                a.this.a().invoke(this.b.getB());
            }
        }

        private final void b(AudienceResolutionItemInfo audienceResolutionItemInfo) {
            setBackground((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            String c = audienceResolutionItemInfo.getC();
            int hashCode = c.hashCode();
            if (hashCode == -1577166796) {
                if (c.equals("unselected")) {
                    b().setTextColor(-1);
                    b().setAlpha(0.9f);
                    return;
                }
                return;
            }
            if (hashCode != 1191572123) {
                if (hashCode == 1671308008 && c.equals("disable")) {
                    b().setTextColor(Color.parseColor("#E6FFFFFF"));
                    b().setAlpha(0.5f);
                    return;
                }
                return;
            }
            if (c.equals("selected")) {
                b().setTextColor(Color.parseColor("#FE2C55"));
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                setBackground(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_resolution_item, "drawable", "ttlive_bg_resolution_item")));
            }
        }
    }
}
