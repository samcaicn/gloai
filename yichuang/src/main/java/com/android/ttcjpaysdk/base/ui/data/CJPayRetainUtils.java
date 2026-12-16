package com.android.ttcjpaysdk.base.ui.data;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.utils.CJPaySharedPrefUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: RetainInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ \u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/data/CJPayRetainUtils;", "", "()V", "retainFromList", "", "", "getRetainFromList", "()Ljava/util/List;", "setRetainFromList", "(Ljava/util/List;)V", "retainTypeList", "getRetainTypeList", "getRetainType", "retainType", "", "saveRetainInfoToSp", "", "hashedTradeNo", "retainFrom", "retainTypeStr", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayRetainUtils {
    public static final CJPayRetainUtils INSTANCE = new CJPayRetainUtils();
    private static final List<String> retainTypeList = s.b(new String[]{"retain_type_default", "retain_type_text", "retain_type_bonus"});
    private static List<String> retainFromList = s.b(new String[]{"home_page", "verify_page"});

    private CJPayRetainUtils() {
    }

    public final List<String> getRetainTypeList() {
        return retainTypeList;
    }

    public final List<String> getRetainFromList() {
        return retainFromList;
    }

    public final void setRetainFromList(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        retainFromList = list2;
    }

    public final String getRetainType(int retainType) {
        if (retainType < 0) {
            return "";
        }
        List<String> list = retainTypeList;
        return retainType < list.size() ? (String) ZeusTransformUtils.preCheckCast(list.get(retainType), String.class, "com.byted.broadcast.lite") : "";
    }

    public final void saveRetainInfoToSp(String hashedTradeNo, String retainFrom, String retainTypeStr) {
        l.d(retainFrom, "retainFrom");
        l.d(retainTypeStr, "retainTypeStr");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(hashedTradeNo, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if (hashedTradeNo == null) {
            l.a();
        }
        CJPaySharedPrefUtils.singlePutStr(CJPayConstant.CJ_PAY_SP_KEY_KEEP_DIALOG_RETAIN_INFO_SP, String.valueOf(CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(new RetainInfoSp(hashedTradeNo, retainTypeStr, retainFrom), CJPayObject.class, "com.byted.broadcast.lite"))));
    }
}
