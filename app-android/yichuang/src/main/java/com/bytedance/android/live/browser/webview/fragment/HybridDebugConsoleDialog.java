package com.bytedance.android.live.browser.webview.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.debug.HybridInfo;
import com.bytedance.android.live.browser.debug.HybridJsbTools;
import com.bytedance.android.livesdk.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HybridDebugConsoleDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/HybridDebugConsoleDialog;", "Landroid/app/Dialog;", "activity", "Landroid/app/Activity;", "url", "", "isLynx", "", "(Landroid/app/Activity;Ljava/lang/String;Z)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "currentUrl", "getLayoutId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "HybridDebugConsoleAdapter", "HybridDebugConsoleViewHolder", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.b.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridDebugConsoleDialog extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    private final String f3174a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f3175b;

    /* renamed from: c, reason: collision with root package name */
    private Activity f3176c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HybridDebugConsoleDialog(android.app.Activity r6, java.lang.String r7, boolean r8) {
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
            r5.f3176c = r6
            r5.f3174a = r7
            r5.f3175b = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.webview.fragment.HybridDebugConsoleDialog.<init>(android.app.Activity, java.lang.String, boolean):void");
    }

    /* renamed from: getActivity, reason: from getter */
    public final Activity getF3176c() {
        return this.f3176c;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), a(), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        if (!k.a()) {
            dismiss();
            return;
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.hybrid_debug_console_info_rv, "id", "hybrid_debug_console_info_rv")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView, "hybrid_debug_console_info_rv");
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        a aVar = new a();
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.hybrid_debug_console_info_rv, "id", "hybrid_debug_console_info_rv")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView2, "hybrid_debug_console_info_rv");
        recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(aVar, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        List<DebugConsoleJsbMsg> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        List<HybridJsbTools.DebugJsbInfo> a2 = HybridInfo.a(this.f3175b);
        if (a2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                HybridJsbTools.DebugJsbInfo debugJsbInfo = (HybridJsbTools.DebugJsbInfo) ZeusTransformUtils.preCheckCast(it.next(), HybridJsbTools.DebugJsbInfo.class, "com.byted.broadcast.lite");
                list.add(new DebugConsoleJsbMsg(debugJsbInfo.getJsbMethodName(), null, "输入输出信息(<<点击查看详情>>)：", debugJsbInfo.getJsbRequestParam(), debugJsbInfo.getJsbCallBackInfo(), 2, null));
            }
        }
        aVar.a(list);
    }

    private final int a() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_hybrid_debug_console, "layout", "ttlive_fragment_hybrid_debug_console");
    }

    /* compiled from: HybridDebugConsoleDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0014\u0010\u0015\u001a\u00020\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/HybridDebugConsoleDialog$HybridDebugConsoleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/browser/webview/fragment/HybridDebugConsoleDialog$HybridDebugConsoleViewHolder;", "()V", "LINE_SEPARATOR", "", "list", "", "Lcom/bytedance/android/live/browser/webview/fragment/DebugConsoleJsbMsg;", "mOpened", "", "convertJsonToUiFormation", "headString", "jsonMsg", "getItemCount", "onBindViewHolder", "", "p0", "p1", "onCreateViewHolder", "Landroid/view/ViewGroup;", "setList", "debugList", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends RecyclerView.Adapter<b> {

        /* renamed from: a, reason: collision with root package name */
        private int f3177a = -1;

        /* renamed from: b, reason: collision with root package name */
        private List<DebugConsoleJsbMsg> f3178b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

        /* renamed from: c, reason: collision with root package name */
        private final String f3179c;

        public a() {
            String property = System.getProperty("line.separator");
            l.b(property, "System.getProperty(\"line.separator\")");
            this.f3179c = property;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* synthetic */ void onBindViewHolder(b bVar, int i) {
            a((b) ZeusTransformUtils.preCheckCast(bVar, b.class, "com.byted.broadcast.lite"), i);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.bytedance.android.live.browser.webview.b.h$b] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* synthetic */ b onCreateViewHolder(ViewGroup viewGroup, int i) {
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }

        public b a(ViewGroup viewGroup, int i) {
            l.d(viewGroup, "p0");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_hybrid_debug_console, "layout", "ttlive_item_hybrid_debug_console"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "view");
            b bVar = new b(inflate);
            bVar.getF().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new ViewOnClickListenerC0097a(bVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HybridDebugConsoleDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.webview.b.h$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class ViewOnClickListenerC0097a implements View.OnClickListener {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f3181b;

            ViewOnClickListenerC0097a(b bVar) {
                this.f3181b = bVar;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (a.this.f3177a == this.f3181b.getAdapterPosition()) {
                    a.this.f3177a = -1;
                    a.this.notifyItemChanged(this.f3181b.getAdapterPosition());
                    return;
                }
                a aVar = a.this;
                aVar.notifyItemChanged(aVar.f3177a);
                a.this.f3177a = this.f3181b.getAdapterPosition();
                a aVar2 = a.this;
                aVar2.notifyItemChanged(aVar2.f3177a);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0191  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x01e3  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x01eb  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(com.bytedance.android.live.browser.webview.fragment.HybridDebugConsoleDialog.b r9, int r10) {
            /*
                Method dump skipped, instructions count: 499
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.webview.fragment.HybridDebugConsoleDialog.a.a(com.bytedance.android.live.browser.webview.b.h$b, int):void");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f3178b.size();
        }

        public final void a(List<DebugConsoleJsbMsg> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "debugList");
            this.f3178b.clear();
            this.f3178b.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
            notifyDataSetChanged();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002f A[Catch: JSONException -> 0x003a, TRY_LEAVE, TryCatch #0 {JSONException -> 0x003a, blocks: (B:19:0x0013, B:5:0x0021, B:8:0x002b, B:10:0x002f), top: B:18:0x0013 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.lang.String a(java.lang.String r7, java.lang.String r8) {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r7)
                java.lang.String r7 = r6.f3179c
                r0.append(r7)
                r7 = 0
                r1 = 2
                r2 = 1
                r3 = 0
                if (r8 == 0) goto L1e
                java.lang.String r4 = "{"
                boolean r4 = kotlin.e.n.b(r8, r4, r3, r1, r7)     // Catch: org.json.JSONException -> L3a
                if (r4 != r2) goto L1e
                r4 = 1
                goto L1f
            L1e:
                r4 = 0
            L1f:
                if (r8 == 0) goto L2a
                java.lang.String r5 = "["
                boolean r7 = kotlin.e.n.b(r8, r5, r3, r1, r7)     // Catch: org.json.JSONException -> L3a
                if (r7 != r2) goto L2a
                goto L2b
            L2a:
                r2 = 0
            L2b:
                r7 = r4 | r2
                if (r7 == 0) goto L3a
                org.json.JSONObject r7 = new org.json.JSONObject     // Catch: org.json.JSONException -> L3a
                r7.<init>(r8)     // Catch: org.json.JSONException -> L3a
                r1 = 4
                java.lang.String r7 = r7.toString(r1)     // Catch: org.json.JSONException -> L3a
                r8 = r7
            L3a:
                r0.append(r8)
                java.lang.String r7 = r0.toString()
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.webview.fragment.HybridDebugConsoleDialog.a.a(java.lang.String, java.lang.String):java.lang.String");
        }
    }

    /* compiled from: HybridDebugConsoleDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR\u001a\u0010\u001d\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR\u001a\u0010 \u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\n¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/HybridDebugConsoleDialog$HybridDebugConsoleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "msgContent1", "Landroid/widget/TextView;", "getMsgContent1", "()Landroid/widget/TextView;", "setMsgContent1", "(Landroid/widget/TextView;)V", "msgContent2", "getMsgContent2", "setMsgContent2", "msgLl", "Landroid/widget/LinearLayout;", "getMsgLl", "()Landroid/widget/LinearLayout;", "setMsgLl", "(Landroid/widget/LinearLayout;)V", "msgRl", "Landroid/widget/RelativeLayout;", "getMsgRl", "()Landroid/widget/RelativeLayout;", "setMsgRl", "(Landroid/widget/RelativeLayout;)V", "msgSubTitle", "getMsgSubTitle", "setMsgSubTitle", "msgTime", "getMsgTime", "setMsgTime", "msgTitle", "getMsgTitle", "setMsgTitle", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        private TextView f3182a;

        /* renamed from: b, reason: collision with root package name */
        private TextView f3183b;

        /* renamed from: c, reason: collision with root package name */
        private TextView f3184c;
        private TextView d;
        private TextView e;
        private RelativeLayout f;
        private LinearLayout g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            l.d(view, "view");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.msg_time, "id", "msg_time"));
            l.b(findViewById, "view.findViewById(R.id.msg_time)");
            this.f3182a = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.msg_title, "id", "msg_title"));
            l.b(findViewById2, "view.findViewById(R.id.msg_title)");
            this.f3183b = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.msg_subTitle, "id", "msg_subTitle"));
            l.b(findViewById3, "view.findViewById(R.id.msg_subTitle)");
            this.f3184c = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.msg_content1, "id", "msg_content1"));
            l.b(findViewById4, "view.findViewById(R.id.msg_content1)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.msg_content2, "id", "msg_content2"));
            l.b(findViewById5, "view.findViewById(R.id.msg_content2)");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
            View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.msg_rl, "id", "msg_rl"));
            l.b(findViewById6, "view.findViewById(R.id.msg_rl)");
            this.f = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById6, RelativeLayout.class, "com.byted.broadcast.lite");
            View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.msg_ll, "id", "msg_ll"));
            l.b(findViewById7, "view.findViewById(R.id.msg_ll)");
            this.g = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById7, LinearLayout.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final TextView getF3182a() {
            return this.f3182a;
        }

        /* renamed from: b, reason: from getter */
        public final TextView getF3183b() {
            return this.f3183b;
        }

        /* renamed from: c, reason: from getter */
        public final TextView getF3184c() {
            return this.f3184c;
        }

        /* renamed from: d, reason: from getter */
        public final TextView getD() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final TextView getE() {
            return this.e;
        }

        /* renamed from: f, reason: from getter */
        public final RelativeLayout getF() {
            return this.f;
        }

        /* renamed from: g, reason: from getter */
        public final LinearLayout getG() {
            return this.g;
        }
    }
}
