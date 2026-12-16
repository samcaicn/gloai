package com.luxin.yichuang.bean;

import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.template.db.entity.BgBean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SceneShootSearchBean {
    private BgBean bgBean;
    private MaterialHotListBean.HotListBean hotListBean;

    public BgBean getBgBean() {
        return this.bgBean;
    }

    public MaterialHotListBean.HotListBean getHotListBean() {
        return this.hotListBean;
    }

    public void setBgBean(BgBean bgBean) {
        this.bgBean = bgBean;
    }

    public void setHotListBean(MaterialHotListBean.HotListBean hotListBean) {
        this.hotListBean = hotListBean;
    }
}
