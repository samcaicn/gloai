package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.geckox.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseResponseWrapper.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0000R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/BaseResponseWrapper;", "", "()V", "prompts", "", "getPrompts", "()Ljava/lang/String;", "setPrompts", "(Ljava/lang/String;)V", "statusCode", "", "getStatusCode", "()I", "setStatusCode", "(I)V", "copyFrom", "", "from", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BaseResponseWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.BaseResponse";
    private String prompts;
    private int statusCode;

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final String getPrompts() {
        return this.prompts;
    }

    public final void setPrompts(String str) {
        this.prompts = str;
    }

    public final void copyFrom(BaseResponseWrapper from) {
        l.e(from, "from");
        this.statusCode = from.statusCode;
        this.prompts = from.prompts;
    }
}
