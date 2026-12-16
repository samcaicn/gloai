package com.android.ttcjpaysdk.base.utils;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayKeepDialogHelpUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/base/utils/CJPayKeepDialogHelpUtils;", "", "()V", "isSameTradeNo", "", "hashedTradeNo", "", "updateTradeNoInSp", "", "base-context_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayKeepDialogHelpUtils {
    public static final CJPayKeepDialogHelpUtils INSTANCE = new CJPayKeepDialogHelpUtils();

    private CJPayKeepDialogHelpUtils() {
    }

    public final boolean isSameTradeNo(String hashedTradeNo) {
        l.d(hashedTradeNo, "hashedTradeNo");
        return (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(hashedTradeNo, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(hashedTradeNo, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(CJPaySharedPrefUtils.getStr(CJPayConstant.CJ_PAY_SP_KEY_KEEP_DIALOG_SHOWED_WITH_TRADE_NO, ""), CharSequence.class, "com.byted.broadcast.lite"))) ? false : true;
    }

    public final void updateTradeNoInSp(String hashedTradeNo) {
        l.d(hashedTradeNo, "hashedTradeNo");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(hashedTradeNo, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        CJPaySharedPrefUtils.singlePutStr(CJPayConstant.CJ_PAY_SP_KEY_KEEP_DIALOG_SHOWED_WITH_TRADE_NO, hashedTradeNo);
    }
}
