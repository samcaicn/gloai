package com.bytedance.android.live.core.rxutils.autodispose.a;

import android.view.View;
import com.bytedance.android.live.core.rxutils.autodispose.ab;
import io.reactivex.CompletableSource;
import java.util.Objects;

/* compiled from: ViewScopeProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c implements ab {

    /* renamed from: a, reason: collision with root package name */
    private final View f3422a;

    public static ab a(View view) {
        Objects.requireNonNull(view, "view == null");
        return new c(view);
    }

    private c(View view) {
        this.f3422a = view;
    }

    @Override // com.bytedance.android.live.core.rxutils.autodispose.ab
    public CompletableSource requestScope() {
        return new b(this.f3422a);
    }
}
