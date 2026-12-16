package com.bytedance.android.livesdkapi.sti.framework;

import android.view.View;
import kotlin.Metadata;

/* compiled from: IconTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\b\u0010\u0013\u001a\u00020\u0014H&J\u0012\u0010\u0015\u001a\u00020\u000e2\b\b\u0001\u0010\u0016\u001a\u00020\u0005H&J\b\u0010\u0017\u001a\u00020\u0014H&R\u0018\u0010\u0004\u001a\u00020\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/framework/ITiltedIconTemplate;", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "Lcom/bytedance/android/livesdkapi/sti/framework/ICommonTemplateFeature;", "Lcom/bytedance/android/livesdkapi/sti/framework/Instantiable;", "contentRightMargin", "", "getContentRightMargin", "()I", "setContentRightMargin", "(I)V", "contentTopMargin", "getContentTopMargin", "setContentTopMargin", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "clearAnimators", "", "inflateContentView", "resId", "shake", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ITiltedIconTemplate extends ICommonTemplateFeature, IconTemplate, Instantiable {
    void clearAnimators();

    int getContentRightMargin();

    int getContentTopMargin();

    View getContentView();

    View inflateContentView(int resId);

    void setContentRightMargin(int i);

    void setContentTopMargin(int i);

    void setContentView(View view);

    void shake();
}
