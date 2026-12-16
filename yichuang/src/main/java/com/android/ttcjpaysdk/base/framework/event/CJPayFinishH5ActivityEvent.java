package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayFinishH5ActivityEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayFinishH5ActivityEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "from", "", "(Ljava/lang/String;)V", "getFrom", "()Ljava/lang/String;", "isFromBullet", "", "isFromFaceH5", "isFromFaceNative", "isFromUploadId", "Companion", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayFinishH5ActivityEvent extends BaseEvent {
    public static final String ENTER_FROM_FACE_PLUS_CHECK_BULLET = "face_plus_from_bullet";
    public static final String ENTER_FROM_FACE_PLUS_CHECK_H5 = "face_plus_from_h5";
    public static final String ENTER_FROM_FACE_PLUS_CHECK_NATIVE = "face_plus_from_native";
    public static final String ENTER_FROM_PAY_NEW_CARD = "pay_new_card";
    private final String from;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayFinishH5ActivityEvent() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivityEvent.<init>():void");
    }

    public CJPayFinishH5ActivityEvent(String str) {
        l.d(str, "from");
        this.from = str;
    }

    public /* synthetic */ CJPayFinishH5ActivityEvent(String str, int i, g gVar) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getFrom() {
        return this.from;
    }

    public final boolean isFromUploadId() {
        return l.a(ENTER_FROM_PAY_NEW_CARD, this.from);
    }

    public final boolean isFromFaceH5() {
        return l.a(ENTER_FROM_FACE_PLUS_CHECK_H5, this.from);
    }

    public final boolean isFromFaceNative() {
        return l.a(ENTER_FROM_FACE_PLUS_CHECK_NATIVE, this.from);
    }

    public final boolean isFromBullet() {
        return l.a(ENTER_FROM_FACE_PLUS_CHECK_BULLET, this.from);
    }
}
