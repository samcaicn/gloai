package com.bytedance.ies.xelement.input.mentionspan;

import android.text.Selection;
import android.text.SpanWatcher;
import android.text.Spannable;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.c;
import kotlin.collections.j;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.l;

/* compiled from: SelectionSpanWatcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J,\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J<\u0010\u0011\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0016J,\u0010\u0016\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/ies/xelement/input/mentionspan/SelectionSpanWatcher;", "T", "", "Landroid/text/SpanWatcher;", "kClass", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)V", "selectEnd", "", "selectStart", "onSpanAdded", "", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "Landroid/text/Spannable;", "what", "start", "end", "onSpanChanged", "ostart", "oend", "nstart", "nend", "onSpanRemoved", "x-element-input_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.input.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SelectionSpanWatcher<T> implements SpanWatcher {
    private int a;
    private int b;
    private final c<T> c;

    @Override // android.text.SpanWatcher
    public void onSpanAdded(Spannable text, Object what, int start, int end) {
    }

    @Override // android.text.SpanWatcher
    public void onSpanRemoved(Spannable text, Object what, int start, int end) {
    }

    public SelectionSpanWatcher(c<T> cVar) {
        c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(cVar2, "kClass");
        this.c = cVar2;
    }

    @Override // android.text.SpanWatcher
    public void onSpanChanged(Spannable text, Object what, int ostart, int oend, int nstart, int nend) {
        Object[] spans;
        Object d;
        Object[] spans2;
        Object d2;
        Spannable spannable = (Spannable) ZeusTransformUtils.wrapperContextForParams(text, Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (l.a(what, Selection.SELECTION_END) && this.b != nstart) {
            this.b = nstart;
            if (spannable != null && (spans2 = spannable.getSpans(nstart, nend, JvmClassMappingKt.getJavaClass(this.c))) != null && (d2 = j.d(spans2)) != null) {
                int spanStart = spannable.getSpanStart(d2);
                int spanEnd = spannable.getSpanEnd(d2);
                if (Math.abs(this.b - spanEnd) <= Math.abs(this.b - spanStart)) {
                    spanStart = spanEnd;
                }
                Selection.setSelection(spannable, Selection.getSelectionStart((CharSequence) ZeusTransformUtils.preCheckCast(spannable, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), spanStart);
            }
        }
        if (what != Selection.SELECTION_START || this.a == nstart) {
            return;
        }
        this.a = nstart;
        if (spannable == null || (spans = spannable.getSpans(nstart, nend, JvmClassMappingKt.getJavaClass(this.c))) == null || (d = j.d(spans)) == null) {
            return;
        }
        int spanStart2 = spannable.getSpanStart(d);
        int spanEnd2 = spannable.getSpanEnd(d);
        if (Math.abs(this.a - spanEnd2) <= Math.abs(this.a - spanStart2)) {
            spanStart2 = spanEnd2;
        }
        Selection.setSelection(spannable, spanStart2, Selection.getSelectionEnd((CharSequence) ZeusTransformUtils.preCheckCast(spannable, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }
}
