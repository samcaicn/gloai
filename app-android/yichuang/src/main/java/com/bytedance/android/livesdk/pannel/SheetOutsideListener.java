package com.bytedance.android.livesdk.pannel;

import kotlin.Metadata;

/* compiled from: SheetSlideProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/SheetOutsideListener;", "", "onOutsideClick", "", "canDismiss", "", "onOutsideClickWithCloseType", "closeType", "Lcom/bytedance/android/livesdk/pannel/CloseType;", "panel_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.pannel.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface SheetOutsideListener {
    void a(boolean z);

    void a(boolean z, CloseType closeType);
}
