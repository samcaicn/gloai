package com.bytedance.ies.xbridge.model.idl;

import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import kotlin.Deprecated;
import kotlin.Metadata;

/* compiled from: CompletionBlock.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bg\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J+\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00018\u0000H'¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\b\b\u0002\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ies/xbridge/model/idl/CompletionBlock;", "S", "Lcom/bytedance/ies/xbridge/model/idl/XBaseResultModel;", "", "onFailure", "", "code", "", "msg", "", "data", "(ILjava/lang/String;Lcom/bytedance/ies/xbridge/model/idl/XBaseResultModel;)V", "onRawSuccess", "(Lcom/bytedance/ies/xbridge/model/idl/XBaseResultModel;)V", "onSuccess", "result", "(Lcom/bytedance/ies/xbridge/model/idl/XBaseResultModel;Ljava/lang/String;)V", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface CompletionBlock<S extends XBaseResultModel> {
    void onFailure(int code, String msg, S data);

    @Deprecated(level = kotlin.a.WARNING, message = "just for compatibility with old bridge")
    void onRawSuccess(S data);

    void onSuccess(S result, String msg);
}
