package com.ss.ugc.effectplatform.model.net;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.model.NetResponseChecker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: SearchEffectResponseV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0000H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/ss/ugc/effectplatform/model/net/SearchEffectResponseV2;", "Lcom/ss/ugc/effectplatform/model/NetResponseChecker;", "data", "Lcom/ss/ugc/effectplatform/model/net/SearchEffectModel;", MonitorConstants.STATUS_CODE, "", "message", "", "(Lcom/ss/ugc/effectplatform/model/net/SearchEffectModel;ILjava/lang/String;)V", "getData", "()Lcom/ss/ugc/effectplatform/model/net/SearchEffectModel;", "setData", "(Lcom/ss/ugc/effectplatform/model/net/SearchEffectModel;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getStatus_code", "()I", "setStatus_code", "(I)V", "checkValue", "", "getResponseData", "getResponseMessage", "getStatusCode", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SearchEffectResponseV2 extends NetResponseChecker<SearchEffectResponseV2> {
    private SearchEffectModel data;
    private String message;
    private int status_code;

    public SearchEffectResponseV2() {
        this(null, 0, null, 7, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public SearchEffectResponseV2 getResponseData() {
        return this;
    }

    public /* synthetic */ SearchEffectResponseV2(SearchEffectModel searchEffectModel, int i, String str, int i2, g gVar) {
        this((i2 & 1) != 0 ? (SearchEffectModel) ZeusTransformUtils.preCheckCast(null, SearchEffectModel.class, "com.byted.broadcast.lite") : searchEffectModel, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str);
    }

    public final SearchEffectModel getData() {
        return this.data;
    }

    public final void setData(SearchEffectModel searchEffectModel) {
        this.data = searchEffectModel;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public SearchEffectResponseV2(SearchEffectModel searchEffectModel, int i, String str) {
        this.data = searchEffectModel;
        this.status_code = i;
        this.message = str;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public String getResponseMessage() {
        return this.message;
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    /* renamed from: getStatusCode, reason: from getter */
    public int getStatus_code() {
        return this.status_code;
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public boolean checkValue() {
        return this.data != null;
    }
}
