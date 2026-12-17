package com.bytedance.android.uicomponent.modaldialog.viewbuilder;

import android.content.Context;
import android.view.View;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ActionViewBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/uicomponent/modaldialog/viewbuilder/ActionViewBuilder;", "", "buildActionView", "", "context", "Landroid/content/Context;", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "view", "Landroid/view/View;", "list", "", "Lcom/bytedance/android/uicomponent/modaldialog/Action;", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.uicomponent.modaldialog.Action.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ActionViewBuilder {
    void a(Context context, CommonAlertDialog commonAlertDialog, View view, List<Action> list);
}
