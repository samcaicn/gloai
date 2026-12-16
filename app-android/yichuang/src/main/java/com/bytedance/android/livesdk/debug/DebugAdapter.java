package com.bytedance.android.livesdk.debug;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.debug.DebugItem;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ae;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DebugAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\bH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/debug/DebugAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/debug/DebugAdapter$DebugViewHolder;", "mItems", "", "Lcom/bytedance/android/livesdk/debug/DebugItem;", "(Ljava/util/List;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "optString", "", "value", "defaultValue", "DebugViewHolder", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.n.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DebugAdapter extends RecyclerView.Adapter<a> {
    private final List<DebugItem> a;

    public DebugAdapter(List<DebugItem> list) {
        List<DebugItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "mItems");
        this.a = list2;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) ZeusTransformUtils.preCheckCast(viewHolder, a.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public int getItemCount() {
        return this.a.size();
    }

    public a a(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "viewGroup");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_debug_setting_item, "layout", "ttlive_debug_setting_item"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "view");
        return new a(inflate);
    }

    public void a(a aVar, int i) {
        l.d(aVar, "holder");
        DebugItem debugItem = (DebugItem) ZeusTransformUtils.preCheckCast(this.a.get(i), DebugItem.class, "com.byted.broadcast.lite");
        if (debugItem.getA() != null) {
            aVar.getB().setVisibility(0);
            aVar.getA().setVisibility(0);
            aVar.getB().setText((CharSequence) ZeusTransformUtils.preCheckCast(debugItem.getA(), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            aVar.getB().setVisibility(8);
            aVar.getA().setVisibility(8);
        }
        if (debugItem.getB() != null) {
            aVar.getC().setVisibility(0);
            aVar.getC().setText((CharSequence) ZeusTransformUtils.preCheckCast(debugItem.getB(), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            aVar.getC().setVisibility(8);
        }
        if (debugItem.getG() != null) {
            aVar.getD().setVisibility(8);
            aVar.getE().setVisibility(0);
            aVar.getF().setText((CharSequence) ZeusTransformUtils.preCheckCast(a(debugItem.getD(), ""), CharSequence.class, "com.byted.broadcast.lite"));
            aVar.getF().setHint((CharSequence) ZeusTransformUtils.preCheckCast(a(debugItem.getE(), ""), CharSequence.class, "com.byted.broadcast.lite"));
            aVar.getG().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(aVar, debugItem), View.OnClickListener.class, "com.byted.broadcast.lite"));
            aVar.itemView.setOnClickListener(null);
            View view = aVar.itemView;
            l.b(view, "holder.itemView");
            view.setClickable(false);
            return;
        }
        aVar.getE().setVisibility(8);
        if (debugItem.getF() != null) {
            aVar.getD().setVisibility(0);
            aVar.getD().setChecked(debugItem.getC());
            aVar.getD().setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            aVar.getD().setOnCheckedChangeListener(debugItem.getF());
        } else {
            aVar.getD().setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            aVar.getD().setVisibility(8);
        }
        aVar.itemView.setOnClickListener(debugItem.getH());
        View view2 = aVar.itemView;
        l.b(view2, "holder.itemView");
        view2.setClickable(debugItem.getH() != null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DebugAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.n.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ a a;
        final /* synthetic */ DebugItem b;

        b(a aVar, DebugItem debugItem) {
            this.a = aVar;
            this.b = debugItem;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ae.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getF().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a.getF());
            DebugItem.a g = this.b.getG();
            if (g != null) {
                g.a(this.a.getF().getText().toString());
            }
        }
    }

    private final String a(String str, String str2) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return str2;
        }
        if (str != null) {
            return str;
        }
        l.a();
        return str;
    }

    /* compiled from: DebugAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/debug/DebugAdapter$DebugViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "divider", "getDivider", "()Landroid/view/View;", "editLayout", "getEditLayout", "editText", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "ok", "Landroid/widget/TextView;", "getOk", "()Landroid/widget/TextView;", "switcher", "Landroidx/appcompat/widget/SwitchCompat;", "getSwitcher", "()Landroid/support/v7/widget/SwitchCompat;", "text", "getText", IHostAction.BUNDLE_TITLE, "getTitle", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.n.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends RecyclerView.ViewHolder {
        private final View a;
        private final TextView b;
        private final TextView c;
        private final SwitchCompat d;
        private final View e;
        private final EditText f;
        private final TextView g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            l.d(view, "itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
            l.b(findViewById, "itemView.findViewById(R.id.divider)");
            this.a = findViewById;
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE));
            l.b(findViewById2, "itemView.findViewById(R.id.title)");
            this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text"));
            l.b(findViewById3, "itemView.findViewById(R.id.text)");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.switcher, "id", "switcher"));
            l.b(findViewById4, "itemView.findViewById(R.id.switcher)");
            this.d = (SwitchCompat) ZeusTransformUtils.preCheckCast(findViewById4, SwitchCompat.class, "com.byted.broadcast.lite");
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.edit_layout, "id", "edit_layout"));
            l.b(findViewById5, "itemView.findViewById(R.id.edit_layout)");
            this.e = findViewById5;
            View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.edit_text, "id", "edit_text"));
            l.b(findViewById6, "itemView.findViewById(R.id.edit_text)");
            this.f = (EditText) ZeusTransformUtils.preCheckCast(findViewById6, EditText.class, "com.byted.broadcast.lite");
            View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.ok, "id", "ok"));
            l.b(findViewById7, "itemView.findViewById(R.id.ok)");
            this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById7, TextView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final View getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final TextView getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final TextView getC() {
            return this.c;
        }

        /* renamed from: d, reason: from getter */
        public final SwitchCompat getD() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final View getE() {
            return this.e;
        }

        /* renamed from: f, reason: from getter */
        public final EditText getF() {
            return this.f;
        }

        /* renamed from: g, reason: from getter */
        public final TextView getG() {
            return this.g;
        }
    }
}
