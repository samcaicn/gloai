package com.faceunity.fulivedemo.entity;

import com.example.faceunitytest.R;
import com.faceunity.entity.Filter;
import com.faceunity.param.BeautificationParam;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public enum FilterEnum {
    origin(BeautificationParam.ORIGIN, R.drawable.demo_icon_cancel, R.string.origin),
    ziran_1(BeautificationParam.ZIRAN_1, R.drawable.demo_icon_natural_1, R.string.ziran_1),
    mitao_7(BeautificationParam.MITAO_7, R.drawable.demo_icon_peach7, R.string.mitao_7),
    bailiang_5(BeautificationParam.BAILIANG_5, R.drawable.demo_icon_bailiang5, R.string.bailiang_5),
    fennen_7(BeautificationParam.FENNEN_7, R.drawable.demo_icon_fennen7, R.string.fennen_7),
    fennen_8(BeautificationParam.FENNEN_8, R.drawable.demo_icon_fennen8, R.string.fennen_8),
    lengsediao_1(BeautificationParam.LENGSEDIAO_1, R.drawable.demo_icon_lengsediao1, R.string.lengsediao_1),
    nuansediao_1(BeautificationParam.NUANSEDIAO_1, R.drawable.demo_icon_nuansediao1, R.string.nuansediao_1),
    nuansediao_2(BeautificationParam.NUANSEDIAO_2, R.drawable.demo_icon_nuansediao2, R.string.nuansediao_2),
    gexing_3(BeautificationParam.GEXING_3, R.drawable.demo_icon_gexing3, R.string.gexing_3),
    gexing_7(BeautificationParam.GEXING_7, R.drawable.demo_icon_gexing7, R.string.gexing_7);

    private int iconId;
    private String name;
    private int nameId;

    FilterEnum(String str, int i, int i2) {
        this.name = str;
        this.iconId = i;
        this.nameId = i2;
    }

    public static ArrayList<Filter> getFiltersByFilterType() {
        FilterEnum[] values = values();
        ArrayList<Filter> arrayList = new ArrayList<>(values.length);
        for (FilterEnum filterEnum : values) {
            arrayList.add(filterEnum.create());
        }
        return arrayList;
    }

    public Filter create() {
        return new Filter(this.name, this.iconId, this.nameId);
    }
}
