package com.bytedance.android.live.browser;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.debug.HybridDebugTool;
import com.bytedance.android.livesdk.r.d;
import com.bytedance.android.uicomponent.compoundbutton.TranslucentSwitch;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: HybridDebugDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/browser/HybridDebugDialog;", "Landroid/app/Dialog;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "allResource", "", "Lcom/bytedance/android/livesdk/gecko/WebOfflineDebugInfo$InterceptInfo;", "isJustShowMain", "", "mAdapter", "Lcom/bytedance/android/live/browser/HybridDebugDialog$DebugInfoAdapter;", "mainResource", "createMainResource", "", "getLayoutId", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "DebugInfoAdapter", "DebugInfoViewHolder", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridDebugDialog extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3109a;

    /* renamed from: b, reason: collision with root package name */
    private a f3110b;

    /* renamed from: c, reason: collision with root package name */
    private List<d.a> f3111c;
    private List<d.a> d;
    private Activity e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HybridDebugDialog(android.app.Activity r6) {
        /*
            r5 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.app.Activity r6 = (android.app.Activity) r6
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            android.content.Context r0 = (android.content.Context) r0
            int r2 = com.byted.broadcast.lite.R.style.ttlive_common_right_dialog
            java.lang.String r3 = "style"
            java.lang.String r4 = "ttlive_common_right_dialog"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            r5.<init>(r0, r2)
            android.app.Activity r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r6, r1)
            r5.e = r6
            r6 = 1
            r5.f3109a = r6
            com.bytedance.android.live.browser.k$a r6 = new com.bytedance.android.live.browser.k$a
            r6.<init>()
            r5.f3110b = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            java.util.List r6 = (java.util.List) r6
            r5.f3111c = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.HybridDebugDialog.<init>(android.app.Activity):void");
    }

    /* renamed from: getActivity, reason: from getter */
    public final Activity getE() {
        return this.e;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), a(), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        if (!com.bytedance.android.livesdk.utils.k.a()) {
            dismiss();
            return;
        }
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.back, "id", "back"));
        if (findViewById != null) {
            findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intercept_info_rv, "id", "intercept_info_rv")), RecyclerView.class, "com.byted.broadcast.lite");
        if (recyclerView != null) {
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
            recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.f3110b, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.r.d a2 = com.bytedance.android.livesdk.r.b.a.a();
        List a3 = a2 != null ? a2.a() : null;
        if (a3 != null) {
            this.d = a3.subList(Math.min(HybridDebugTool.f2434a.a(), a3.size()), a3.size());
            HybridDebugTool.f2434a.a(a3.size());
        }
        if (this.d != null) {
            b();
            if (this.f3109a) {
                this.f3110b.a(this.f3111c);
            } else {
                this.f3110b.a(this.d);
            }
        }
        ((TranslucentSwitch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.show_main_switch, "id", "show_main_switch")), TranslucentSwitch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new d(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: HybridDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            HybridDebugDialog.this.dismiss();
        }
    }

    /* compiled from: HybridDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements CompoundButton.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HybridDebugDialog.this.f3109a = z;
            if (HybridDebugDialog.this.f3109a) {
                HybridDebugDialog.this.f3110b.a(HybridDebugDialog.this.f3111c);
            } else {
                HybridDebugDialog.this.f3110b.a(HybridDebugDialog.this.d);
            }
        }
    }

    private final int a() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_hybrid_offline_info, "layout", "ttlive_fragment_hybrid_offline_info");
    }

    private final void b() {
        List<d.a> list = this.d;
        if (list != null) {
            Iterator<d.a> it = list.iterator();
            while (it.hasNext()) {
                d.a aVar = (d.a) ZeusTransformUtils.preCheckCast(it.next(), d.a.class, "com.byted.broadcast.lite");
                String path = new URL(aVar.b()).getPath();
                if (path != null && (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(path, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("template.js", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(path, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("html", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null))) {
                    this.f3111c.add(aVar);
                }
            }
        }
    }

    /* compiled from: HybridDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0016\u0010\u0013\u001a\u00020\u000e2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/browser/HybridDebugDialog$DebugInfoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/browser/HybridDebugDialog$DebugInfoViewHolder;", "()V", "list", "", "Lcom/bytedance/android/livesdk/gecko/WebOfflineDebugInfo$InterceptInfo;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getItemCount", "", "onBindViewHolder", "", "p0", "p1", "onCreateViewHolder", "Landroid/view/ViewGroup;", "setData", "data", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends RecyclerView.Adapter<b> {

        /* renamed from: a, reason: collision with root package name */
        private List<d.a> f3112a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* synthetic */ void onBindViewHolder(b bVar, int i) {
            a((b) ZeusTransformUtils.preCheckCast(bVar, b.class, "com.byted.broadcast.lite"), i);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.bytedance.android.live.browser.k$b] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* synthetic */ b onCreateViewHolder(ViewGroup viewGroup, int i) {
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }

        public final void a(List<d.a> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.f3112a.clear();
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    d.a aVar = (d.a) ZeusTransformUtils.preCheckCast(it.next(), d.a.class, "com.byted.broadcast.lite");
                    boolean z = false;
                    Iterator<d.a> it2 = this.f3112a.iterator();
                    while (it2.hasNext()) {
                        d.a aVar2 = (d.a) ZeusTransformUtils.preCheckCast(it2.next(), d.a.class, "com.byted.broadcast.lite");
                        if (kotlin.jvm.internal.l.a(new URL(aVar.b()).getPath(), new URL(aVar2.b()).getPath())) {
                            z = true;
                        }
                    }
                    if (!z) {
                        this.f3112a.add(aVar);
                    }
                }
            }
            notifyDataSetChanged();
        }

        public b a(ViewGroup viewGroup, int i) {
            kotlin.jvm.internal.l.d(viewGroup, "p0");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_hybrid_debug_info, "layout", "ttlive_item_hybrid_debug_info"), viewGroup, false, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(inflate, "inflater.inflate(R.layou…id_debug_info, p0, false)");
            return new b(inflate);
        }

        public void a(b bVar, int i) {
            kotlin.jvm.internal.l.d(bVar, "p0");
            d.a aVar = (d.a) ZeusTransformUtils.preCheckCast(this.f3112a.get(i), d.a.class, "com.byted.broadcast.lite");
            bVar.getF3114b().setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(aVar.d()), CharSequence.class, "com.byted.broadcast.lite"));
            bVar.getF3113a().setText((CharSequence) ZeusTransformUtils.preCheckCast(new URL(aVar.b()).getPath(), CharSequence.class, "com.byted.broadcast.lite"));
            bVar.getF3115c().setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(aVar.a()), CharSequence.class, "com.byted.broadcast.lite"));
            bVar.getD().setText((CharSequence) ZeusTransformUtils.preCheckCast(aVar.c(), CharSequence.class, "com.byted.broadcast.lite"));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f3112a.size();
        }
    }

    /* compiled from: HybridDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/browser/HybridDebugDialog$DebugInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "isMatchTV", "Landroid/widget/TextView;", "()Landroid/widget/TextView;", "setMatchTV", "(Landroid/widget/TextView;)V", "otherTV", "getOtherTV", "setOtherTV", "urlTV", "getUrlTV", "setUrlTV", "versionTV", "getVersionTV", "setVersionTV", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        private TextView f3113a;

        /* renamed from: b, reason: collision with root package name */
        private TextView f3114b;

        /* renamed from: c, reason: collision with root package name */
        private TextView f3115c;
        private TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            kotlin.jvm.internal.l.d(view, "view");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.debug_info_url, "id", "debug_info_url"));
            kotlin.jvm.internal.l.b(findViewById, "view.findViewById(R.id.debug_info_url)");
            this.f3113a = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.debug_info_version, "id", "debug_info_version"));
            kotlin.jvm.internal.l.b(findViewById2, "view.findViewById(R.id.debug_info_version)");
            this.f3114b = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.debug_info_offline, "id", "debug_info_offline"));
            kotlin.jvm.internal.l.b(findViewById3, "view.findViewById(R.id.debug_info_offline)");
            this.f3115c = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.debug_info_others, "id", "debug_info_others"));
            kotlin.jvm.internal.l.b(findViewById4, "view.findViewById(R.id.debug_info_others)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final TextView getF3113a() {
            return this.f3113a;
        }

        /* renamed from: b, reason: from getter */
        public final TextView getF3114b() {
            return this.f3114b;
        }

        /* renamed from: c, reason: from getter */
        public final TextView getF3115c() {
            return this.f3115c;
        }

        /* renamed from: d, reason: from getter */
        public final TextView getD() {
            return this.d;
        }
    }
}
