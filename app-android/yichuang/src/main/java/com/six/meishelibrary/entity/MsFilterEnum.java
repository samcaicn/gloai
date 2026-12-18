package com.six.meishelibrary.entity;

import com.example.faceunitytest.R;
import glide.w_.b.b.b;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public enum MsFilterEnum {
    origin("原图", R.drawable.demo_icon_cancel, ""),
    ziran("自然1", R.drawable.ziran, "assets:/meishe/lut/ziran.mslut"),
    molandi03("自然2", R.drawable.molandi03, "assets:/meishe/lut/molandi03.mslut"),
    feiyan("霏颜", R.drawable.feiyan, "assets:/meishe/lut/feiyan.mslut"),
    baixi("白皙", R.drawable.baixi, "assets:/meishe/lut/baixi.mslut"),
    shuinen("水嫩", R.drawable.shuinen, "assets:/meishe/lut/shuinen.mslut"),
    mitao("蜜桃", R.drawable.mitao, "assets:/meishe/lut/mitao.mslut"),
    meishi06("水光", R.drawable.meishi06, "assets:/meishe/lut/meishi06.mslut"),
    yangguang("阳光", R.drawable.yangguang, "assets:/meishe/lut/yangguang.mslut"),
    bingqilin("冰淇淋", R.drawable.bingqilin, "assets:/meishe/lut/bingqilin.mslut"),
    molandi01("怀旧1", R.drawable.molandi01, "assets:/meishe/lut/molandi01.mslut"),
    gangfengdianying2("怀旧2", R.drawable.gangfengdianying2, "assets:/meishe/lut/gangfengdianying2.mslut"),
    qieerxi("怀旧3", R.drawable.qieerxi, "assets:/meishe/lut/qieerxi.mslut"),
    qingjiaopian01("怀旧4", R.drawable.qingjiaopian01, "assets:/meishe/lut/qingjiaopian01.mslut"),
    riza("怀旧5", R.drawable.riza, "assets:/meishe/lut/riza.mslut"),
    xiannuan("鲜暖", R.drawable.xiannuan, "assets:/meishe/lut/xiannuan.mslut"),
    yinse("银色", R.drawable.yinse, "assets:/meishe/lut/yinse.mslut"),
    dongman07("动漫", R.drawable.dongman07, "assets:/meishe/lut/dongman07.mslut"),
    zhudi("午后", R.drawable.zhudi, "assets:/meishe/lut/zhudi.mslut"),
    huidiao("灰调", R.drawable.huidiao, "assets:/meishe/lut/huidiao.mslut"),
    leiyesi("雷耶斯", R.drawable.leiyesi, "assets:/meishe/lut/leiyesi.mslut");

    private int iconId;
    private String lutPath;
    private String name;

    MsFilterEnum(String str, int i, String str2) {
        this.name = str;
        this.iconId = i;
        this.lutPath = str2;
    }

    public static ArrayList<b> getFiltersByFilterType() {
        MsFilterEnum[] values = values();
        ArrayList<b> arrayList = new ArrayList<>(values.length);
        for (MsFilterEnum msFilterEnum : values) {
            arrayList.add(msFilterEnum.create());
        }
        return arrayList;
    }

    public b create() {
        return new b(this.name, this.iconId, this.lutPath);
    }
}
