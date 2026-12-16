package com.android.ttcjpaysdk.base.mvp.mvp;

import com.android.ttcjpaysdk.base.network.ICJPayRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* compiled from: MvpModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\t\u001a\u00020\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "", "()V", "listOfRequest", "Ljava/util/ArrayList;", "Lcom/android/ttcjpaysdk/base/network/ICJPayRequest;", "addRequest", "", "request", "cancelRequest", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class MvpModel {
    private final ArrayList<ICJPayRequest> listOfRequest = new ArrayList<>();

    public final void addRequest(ICJPayRequest request) {
        ICJPayRequest iCJPayRequest = (ICJPayRequest) ZeusTransformUtils.wrapperContextForParams(request, ICJPayRequest.class, "com.byted.broadcast.lite");
        if (iCJPayRequest != null) {
            ArrayList<ICJPayRequest> arrayList = this.listOfRequest;
            (arrayList != null ? Boolean.valueOf(arrayList.add(iCJPayRequest)) : null).booleanValue();
        }
    }

    public final void cancelRequest() {
        ArrayList<ICJPayRequest> arrayList = this.listOfRequest;
        if (arrayList != null) {
            Iterator<ICJPayRequest> it = arrayList.iterator();
            while (it.hasNext()) {
                ICJPayRequest iCJPayRequest = (ICJPayRequest) ZeusTransformUtils.preCheckCast(it.next(), ICJPayRequest.class, "com.byted.broadcast.lite");
                if (iCJPayRequest != null) {
                    iCJPayRequest.cancel();
                }
            }
            this.listOfRequest.clear();
        }
    }
}
