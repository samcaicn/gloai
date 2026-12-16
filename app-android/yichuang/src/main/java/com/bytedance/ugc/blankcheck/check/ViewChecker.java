package com.bytedance.ugc.blankcheck.check;

import android.view.View;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ViewChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/ugc/blankcheck/check/ViewChecker;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$SimpleViewChecker;", "Landroid/view/View;", "()V", "findMatchedView", "view", "onCheck", "", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ViewChecker extends UGCBlankViewCheck.e<View> {
    public static final ViewChecker a = new ViewChecker();

    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.e
    public int a(View view) {
        l.d(view, "view");
        return 0;
    }

    private ViewChecker() {
    }

    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.e
    public View b(View view) {
        l.d(view, "view");
        if (view.getClass().isAssignableFrom(View.class)) {
            return view;
        }
        return null;
    }
}
