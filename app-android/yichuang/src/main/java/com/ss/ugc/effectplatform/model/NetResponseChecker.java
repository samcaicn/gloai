package com.ss.ugc.effectplatform.model;

import kotlin.Metadata;

/* compiled from: NetResponseChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u000f\u0010\u0007\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\bJ\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/ss/ugc/effectplatform/model/NetResponseChecker;", "T", "", "()V", "checkStatusCode", "", "checkValue", "getResponseData", "()Ljava/lang/Object;", "getResponseMessage", "", "getStatusCode", "", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.model.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class NetResponseChecker<T> {
    public abstract T getResponseData();

    public abstract String getResponseMessage();

    public abstract int getStatusCode();

    public boolean checkValue() {
        return getResponseData() != null;
    }

    public final boolean checkStatusCode() {
        return getStatusCode() == 0;
    }
}
