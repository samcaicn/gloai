package com.luxin.yichuang.bean;

import com.luxin.yichuang.template.db.entity.BgBean;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatPendantLayersBean {
    private boolean isShowMore = false;
    public String layers;
    public List<BgBean.RelevancePendantBean> relevancePendantBeanList;

    public String getLayers() {
        return this.layers;
    }

    public List<BgBean.RelevancePendantBean> getRelevancePendantBeanList() {
        return this.relevancePendantBeanList;
    }

    public boolean isShowMore() {
        return this.isShowMore;
    }

    public void setLayers(String str) {
        this.layers = str;
    }

    public void setRelevancePendantBeanList(List<BgBean.RelevancePendantBean> list) {
        this.relevancePendantBeanList = list;
    }

    public void setShowMore(boolean z) {
        this.isShowMore = z;
    }
}
