package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: LandscapeTopMoreAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BF\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\u0010\u000fJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LandscapeTopMoreAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LandscapeTopMoreHolder;", "context", "Landroid/content/Context;", "buttons", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "onClickListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "(Landroid/content/Context;Ljava/util/List;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lkotlin/jvm/functions/Function1;)V", "isAnchor", "", "toolbarManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarManager;", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.v, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeTopMoreAdapter extends RecyclerView.Adapter<LandscapeTopMoreHolder> {
    private final boolean a;
    private final ak b;
    private final Context c;
    private final List<ToolbarButton> d;
    private final com.bytedance.ies.sdk.widgets.a e;
    private final Function1<ToolbarButton, kotlin.ab> f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeTopMoreAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", com.bytedance.android.livesdk.chatroom.ui.v.a, "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.v$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends kotlin.jvm.internal.m implements Function1<View, kotlin.ab> {
        final /* synthetic */ ToolbarButton b;
        final /* synthetic */ ExtendedToolbarButton.LocalIcon c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ToolbarButton toolbarButton, ExtendedToolbarButton.LocalIcon localIcon) {
            super(1);
            this.b = toolbarButton;
            this.c = localIcon;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(View view) {
            kotlin.jvm.internal.l.d(view, com.bytedance.android.livesdk.chatroom.ui.v.a);
            n.b c = LandscapeTopMoreAdapter.this.b.c(this.b);
            if (c != null) {
                c.onClick(view);
                am.a().b(this.c.a());
                LandscapeTopMoreAdapter.this.f.invoke(this.b);
            }
        }
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((LandscapeTopMoreHolder) ZeusTransformUtils.preCheckCast(viewHolder, LandscapeTopMoreHolder.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public LandscapeTopMoreAdapter(Context context, List<? extends ToolbarButton> list, com.bytedance.ies.sdk.widgets.a aVar, Function1<? super ToolbarButton, kotlin.ab> function1) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List<ToolbarButton> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Function1<ToolbarButton, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(list2, "buttons");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        kotlin.jvm.internal.l.d(function12, "onClickListener");
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.d = list2;
        this.e = aVar;
        this.f = function12;
        Object b = aVar.b("data_is_anchor", false);
        kotlin.jvm.internal.l.b(b, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
        this.a = ((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        n c = al.c();
        if (c == null) {
            throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        }
        this.b = (ak) ZeusTransformUtils.preCheckCast(c, ak.class, "com.byted.broadcast.lite");
    }

    public LandscapeTopMoreHolder a(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.c), ZeusTransformUtils.mapRes(R.layout.ttlive_view_landscape_more_action_item, "layout", "ttlive_view_landscape_more_action_item"), viewGroup, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(cont…tion_item, parent, false)");
        return new LandscapeTopMoreHolder(inflate);
    }

    public int getItemCount() {
        return this.d.size();
    }

    public void a(LandscapeTopMoreHolder landscapeTopMoreHolder, int i) {
        kotlin.jvm.internal.l.d(landscapeTopMoreHolder, "holder");
        ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(this.d.get(i), ToolbarButton.class, "com.byted.broadcast.lite");
        ExtendedToolbarButton.LocalIcon localIcon = new ExtendedToolbarButton.LocalIcon(toolbarButton);
        boolean a2 = am.a().a((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(localIcon, ExtendedToolbarButton.class, "com.byted.broadcast.lite"), this.e, this.a);
        this.b.f((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(localIcon, ExtendedToolbarButton.class, "com.byted.broadcast.lite"));
        View view = (View) ZeusTransformUtils.preCheckCast(this.b.c().get(localIcon), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            this.b.b((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(localIcon, ExtendedToolbarButton.class, "com.byted.broadcast.lite"), view);
        }
        Map<ExtendedToolbarButton, View> c = this.b.c();
        kotlin.jvm.internal.l.b(c, "toolbarManager.viewMap");
        c.put(localIcon, landscapeTopMoreHolder.itemView);
        landscapeTopMoreHolder.a(toolbarButton, a2);
        this.b.a((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(localIcon, ExtendedToolbarButton.class, "com.byted.broadcast.lite"), landscapeTopMoreHolder.itemView);
        landscapeTopMoreHolder.a((Function1) ZeusTransformUtils.preCheckCast(new a(toolbarButton, localIcon), Function1.class, "com.byted.broadcast.lite"));
    }
}
