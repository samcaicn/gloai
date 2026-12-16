package com.bytedance.android.live.liveinteract.widget.widget;

import android.view.View;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LinkDistributeSettingDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001a\u0010\u001a\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/ItemData;", "", "builder", "Lcom/bytedance/android/live/liveinteract/widget/widget/ItemData$Builder;", "(Lcom/bytedance/android/live/liveinteract/widget/widget/ItemData$Builder;)V", "dec", "", "getDec", "()Ljava/lang/String;", "setDec", "(Ljava/lang/String;)V", "itemOnClickListener", "Landroid/view/View$OnClickListener;", "getItemOnClickListener", "()Landroid/view/View$OnClickListener;", "setItemOnClickListener", "(Landroid/view/View$OnClickListener;)V", "itemValue", "", "getItemValue", "()I", "setItemValue", "(I)V", IHostAction.BUNDLE_TITLE, "getTitle", "setTitle", "viewId", "getViewId", "setViewId", "Builder", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ItemData {
    private String a;
    private String b;
    private int c;
    private int d;
    private View.OnClickListener e;

    public ItemData(a aVar) {
        kotlin.jvm.internal.l.d(aVar, "builder");
        this.a = "";
        this.b = "";
        this.d = -1;
        this.a = aVar.getA();
        this.b = aVar.getB();
        this.c = aVar.getC();
        this.d = aVar.getD();
        this.e = aVar.getE();
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final View.OnClickListener getE() {
        return this.e;
    }

    /* compiled from: LinkDistributeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/ItemData$Builder;", "", "()V", "dec", "", "getDec", "()Ljava/lang/String;", "setDec", "(Ljava/lang/String;)V", "itemOnClickListener", "Landroid/view/View$OnClickListener;", "getItemOnClickListener", "()Landroid/view/View$OnClickListener;", "setItemOnClickListener", "(Landroid/view/View$OnClickListener;)V", "itemValue", "", "getItemValue", "()I", "setItemValue", "(I)V", IHostAction.BUNDLE_TITLE, "getTitle", "setTitle", "viewId", "getViewId", "setViewId", "build", "Lcom/bytedance/android/live/liveinteract/widget/widget/ItemData;", "withDec", "withItemOnClickListener", "listener", "withItemValue", "withTitle", "withViewId", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        private int c;
        private View.OnClickListener e;
        private String a = "";
        private String b = "";
        private int d = -1;

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final int getC() {
            return this.c;
        }

        /* renamed from: d, reason: from getter */
        public final int getD() {
            return this.d;
        }

        /* renamed from: e, reason: from getter */
        public final View.OnClickListener getE() {
            return this.e;
        }

        public final a a(int i) {
            this.c = i;
            return this;
        }

        public final a a(String str) {
            kotlin.jvm.internal.l.d(str, IHostAction.BUNDLE_TITLE);
            this.b = str;
            return this;
        }

        public final a b(String str) {
            kotlin.jvm.internal.l.d(str, "dec");
            this.a = str;
            return this;
        }

        public final a b(int i) {
            this.d = i;
            return this;
        }

        public final a a(View.OnClickListener onClickListener) {
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(onClickListener2, "listener");
            this.e = onClickListener2;
            return this;
        }

        public final ItemData f() {
            return new ItemData(this);
        }
    }
}
