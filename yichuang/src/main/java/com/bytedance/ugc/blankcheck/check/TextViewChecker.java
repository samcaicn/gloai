package com.bytedance.ugc.blankcheck.check;

import android.view.View;
import android.widget.TextView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import com.bytedance.ugc.glue.UGCTools;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TextViewChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/ugc/blankcheck/check/TextViewChecker;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$SimpleViewChecker;", "Landroid/widget/TextView;", "()V", "findMatchedView", "view", "Landroid/view/View;", "onCheck", "", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TextViewChecker extends UGCBlankViewCheck.e<TextView> {
    public static final TextViewChecker a = new TextViewChecker();

    private TextViewChecker() {
    }

    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.e
    public /* synthetic */ int a(TextView textView) {
        return a2((TextView) ZeusTransformUtils.preCheckCast(textView, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [android.widget.TextView, android.view.View] */
    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.e
    public /* synthetic */ TextView b(View view) {
        return (View) ZeusTransformUtils.preCheckCast(d(view), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public int a2(TextView textView) {
        l.d(textView, "view");
        CharSequence text = textView.getText();
        return !UGCTools.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(text != null ? text.toString() : null, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) ? 1 : 0;
    }

    public TextView d(View view) {
        l.d(view, "view");
        if (!ZeusTransformUtils.instanceOf(view, TextView.class)) {
            view = null;
        }
        return (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
