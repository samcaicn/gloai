package com.android.ttcjpaysdk.base.network;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayNetworkPresenter {
    private static final int maxCount = 30;
    protected ArrayList<ICJPayRequest> requestList = new ArrayList<>();

    public void addRequest(ICJPayRequest iCJPayRequest) {
        ICJPayRequest iCJPayRequest2 = (ICJPayRequest) ZeusTransformUtils.wrapperContextForParams(iCJPayRequest, ICJPayRequest.class, "com.byted.broadcast.lite");
        ArrayList<ICJPayRequest> arrayList = this.requestList;
        if (arrayList != null) {
            if (arrayList.size() > 30) {
                ((ICJPayRequest) ZeusTransformUtils.preCheckCast(this.requestList.get(0), ICJPayRequest.class, "com.byted.broadcast.lite")).cancel();
                this.requestList.remove(0);
            }
            this.requestList.add(iCJPayRequest2);
        }
    }

    public void cancelRequest() {
        ArrayList<ICJPayRequest> arrayList = this.requestList;
        if (arrayList != null) {
            Iterator<ICJPayRequest> it = arrayList.iterator();
            while (it.hasNext()) {
                ICJPayRequest iCJPayRequest = (ICJPayRequest) ZeusTransformUtils.preCheckCast(it.next(), ICJPayRequest.class, "com.byted.broadcast.lite");
                if (iCJPayRequest != null) {
                    iCJPayRequest.cancel();
                }
            }
            this.requestList.clear();
        }
    }
}
