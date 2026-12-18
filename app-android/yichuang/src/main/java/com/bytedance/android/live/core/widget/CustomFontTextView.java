package com.bytedance.android.live.core.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CustomFontTextView extends LiveTextView {

    /* renamed from: c, reason: collision with root package name */
    private Disposable f3738c;

    public CustomFontTextView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.f3738c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private void a() {
        try {
            if (f3742a != null) {
                this.f3738c = f3742a.b().subscribe(new Consumer() { // from class: com.bytedance.android.live.core.widget.-$$Lambda$ztsLSSibbAumgr13sW5hCHrxHZw
                    public final void accept(Object obj) {
                        CustomFontTextView.this.setTypeface((Typeface) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.live.core.widget.-$$Lambda$CustomFontTextView$uSoY8H89PfA_U7z62G7hkZ-1s0c
                    public final void accept(Object obj) {
                        com.bytedance.android.live.core.b_.a.b("CustomFontTextView", (Throwable) obj);
                    }
                });
            }
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.b("font_text_view", th);
        }
    }
}
