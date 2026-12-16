package com.faceunity.fulivedemo.entity;

import android.text.TextUtils;
import com.example.faceunitytest.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class MzTxMode {
    private Map<String, Float> mzStrengthMap = new LinkedHashMap();

    public List<MzTxBean> getJieMaoList() {
        MzTxBean mzTxBean;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("无", Integer.valueOf(R.drawable.demo_icon_cancel));
        linkedHashMap.put("暗黑睫毛", Integer.valueOf(R.drawable.icon_jiemao_anhei));
        linkedHashMap.put("精灵睫毛", Integer.valueOf(R.drawable.icon_jiemao_jingling));
        linkedHashMap.put("粉黛睫毛", Integer.valueOf(R.drawable.icon_jiemao_fendai));
        linkedHashMap.put("元气睫毛", Integer.valueOf(R.drawable.icon_jiemao_yuanqi));
        linkedHashMap.put("孔雀睫毛", Integer.valueOf(R.drawable.icon_jiemao_kongque));
        linkedHashMap.put("媚娘睫毛", Integer.valueOf(R.drawable.icon_jiemao_meiniang));
        linkedHashMap.put("英气睫毛", Integer.valueOf(R.drawable.icon_jiemao_yingqi));
        linkedHashMap.put("点痣睫毛", Integer.valueOf(R.drawable.icon_jiemao_dianzhi));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("暗黑睫毛", new String[]{"assets:/meishe/meizhuang/jiemao/15CEFADC-9517-44EB-BBCD-2D970ECA7E1F.2.makeup", "assets:/meishe/meizhuang/jiemao/15CEFADC-9517-44EB-BBCD-2D970ECA7E1F.lic"});
        linkedHashMap2.put("精灵睫毛", new String[]{"assets:/meishe/meizhuang/jiemao/05688764-F700-4A4A-873A-387E8BB21283.3.makeup", "assets:/meishe/meizhuang/jiemao/05688764-F700-4A4A-873A-387E8BB21283.lic"});
        linkedHashMap2.put("粉黛睫毛", new String[]{"assets:/meishe/meizhuang/jiemao/D3CE4CC7-8B88-4279-B467-5C09EE9EDEDE.1.makeup", "assets:/meishe/meizhuang/jiemao/D3CE4CC7-8B88-4279-B467-5C09EE9EDEDE.lic"});
        linkedHashMap2.put("元气睫毛", new String[]{"assets:/meishe/meizhuang/jiemao/191962C0-E6F1-487E-9E06-546237FE482A.9.makeup", "assets:/meishe/meizhuang/jiemao/191962C0-E6F1-487E-9E06-546237FE482A.lic"});
        linkedHashMap2.put("孔雀睫毛", new String[]{"assets:/meishe/meizhuang/jiemao/7EDB234B-FF1A-468F-A374-7CBCFB65BD7C.3.makeup", "assets:/meishe/meizhuang/jiemao/7EDB234B-FF1A-468F-A374-7CBCFB65BD7C.lic"});
        linkedHashMap2.put("媚娘睫毛", new String[]{"assets:/meishe/meizhuang/jiemao/1F9AF012-E0CF-4944-837F-F729716B46E1.3.makeup", "assets:/meishe/meizhuang/jiemao/1F9AF012-E0CF-4944-837F-F729716B46E1.lic"});
        linkedHashMap2.put("英气睫毛", new String[]{"assets:/meishe/meizhuang/jiemao/6AD5D141-AA0F-448E-B245-AB3668E16AC6.3.makeup", "assets:/meishe/meizhuang/jiemao/6AD5D141-AA0F-448E-B245-AB3668E16AC6.lic"});
        linkedHashMap2.put("点痣睫毛", new String[]{"assets:/meishe/meizhuang/jiemao/C8FE4F73-25FB-4C1B-8B75-DC9BB2A98A74.6.makeup", "assets:/meishe/meizhuang/jiemao/C8FE4F73-25FB-4C1B-8B75-DC9BB2A98A74.lic"});
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            String[] strArr = (String[]) linkedHashMap2.get(str);
            if (strArr != null) {
                mzTxBean = new MzTxBean(str, intValue, strArr[0], strArr[1]);
            } else {
                mzTxBean = new MzTxBean(str, intValue);
            }
            arrayList.add(mzTxBean);
        }
        return arrayList;
    }

    public List<MzTxBean> getKouHongList() {
        MzTxBean mzTxBean;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("无", Integer.valueOf(R.drawable.demo_icon_cancel));
        linkedHashMap.put("暗黑口红", Integer.valueOf(R.drawable.icon_kouhong_anhei));
        linkedHashMap.put("精灵口红", Integer.valueOf(R.drawable.icon_kouhong_jingling));
        linkedHashMap.put("粉黛口红", Integer.valueOf(R.drawable.icon_kouhong_fendai));
        linkedHashMap.put("元气口红", Integer.valueOf(R.drawable.icon_kouhong_yuanqi));
        linkedHashMap.put("孔雀口红", Integer.valueOf(R.drawable.icon_kouhong_kongque));
        linkedHashMap.put("媚娘口红", Integer.valueOf(R.drawable.icon_kouhong_meiniang));
        linkedHashMap.put("大眼口红", Integer.valueOf(R.drawable.icon_kouhong_dayan));
        linkedHashMap.put("烈焰口红", Integer.valueOf(R.drawable.icon_kouhong_lieyan));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("暗黑口红", new String[]{"assets:/meishe/meizhuang/kouhong/EA580D5B-AC87-4C12-BC0C-1068FF27BE3D.1.makeup", "assets:/meishe/meizhuang/kouhong/EA580D5B-AC87-4C12-BC0C-1068FF27BE3D.lic"});
        linkedHashMap2.put("精灵口红", new String[]{"assets:/meishe/meizhuang/kouhong/85E18442-6E33-40DB-8664-6DE35F152D2E.3.makeup", "assets:/meishe/meizhuang/kouhong/85E18442-6E33-40DB-8664-6DE35F152D2E.lic"});
        linkedHashMap2.put("粉黛口红", new String[]{"assets:/meishe/meizhuang/kouhong/08163375-19E9-48DD-857D-05B3444C0BB9.1.makeup", "assets:/meishe/meizhuang/kouhong/08163375-19E9-48DD-857D-05B3444C0BB9.lic"});
        linkedHashMap2.put("元气口红", new String[]{"assets:/meishe/meizhuang/kouhong/FD9E26AF-2392-42AA-8FC5-2E1ACA3ADB3A.5.makeup", "assets:/meishe/meizhuang/kouhong/FD9E26AF-2392-42AA-8FC5-2E1ACA3ADB3A.lic"});
        linkedHashMap2.put("孔雀口红", new String[]{"assets:/meishe/meizhuang/kouhong/1DA0EB34-24E1-43FC-878C-4255B7BB11F6.5.makeup", "assets:/meishe/meizhuang/kouhong/1DA0EB34-24E1-43FC-878C-4255B7BB11F6.lic"});
        linkedHashMap2.put("媚娘口红", new String[]{"assets:/meishe/meizhuang/kouhong/C7AF23FC-F4AF-4408-8716-91B812BAA57A.3.makeup", "assets:/meishe/meizhuang/kouhong/C7AF23FC-F4AF-4408-8716-91B812BAA57A.lic"});
        linkedHashMap2.put("大眼口红", new String[]{"assets:/meishe/meizhuang/kouhong/138B8B5A-1D0B-4B71-8127-7E4B8BB81FCF.1.makeup", "assets:/meishe/meizhuang/kouhong/138B8B5A-1D0B-4B71-8127-7E4B8BB81FCF.lic"});
        linkedHashMap2.put("烈焰口红", new String[]{"assets:/meishe/meizhuang/kouhong/FDFB2239-44D1-491D-85A1-7A537860118E.1.makeup", "assets:/meishe/meizhuang/kouhong/FDFB2239-44D1-491D-85A1-7A537860118E.lic"});
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            String[] strArr = (String[]) linkedHashMap2.get(str);
            if (strArr != null) {
                mzTxBean = new MzTxBean(str, intValue, strArr[0], strArr[1]);
            } else {
                mzTxBean = new MzTxBean(str, intValue);
            }
            arrayList.add(mzTxBean);
        }
        return arrayList;
    }

    public List<MzTxBean> getMeiMaoList() {
        MzTxBean mzTxBean;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("无", Integer.valueOf(R.drawable.demo_icon_cancel));
        linkedHashMap.put("暗黑眉毛", Integer.valueOf(R.drawable.icon_meimao_anhei));
        linkedHashMap.put("精灵眉毛", Integer.valueOf(R.drawable.icon_meimao_jingling));
        linkedHashMap.put("粉黛眉毛", Integer.valueOf(R.drawable.icon_meimao_fendai));
        linkedHashMap.put("大眼眉毛", Integer.valueOf(R.drawable.icon_meimao_dayan));
        linkedHashMap.put("烈焰眉毛", Integer.valueOf(R.drawable.icon_meimao_lieyan));
        linkedHashMap.put("星河眉毛", Integer.valueOf(R.drawable.icon_meimao_xinghe));
        linkedHashMap.put("英气眉毛", Integer.valueOf(R.drawable.icon_meimao_yingqi));
        linkedHashMap.put("烟熏眉毛", Integer.valueOf(R.drawable.icon_meimao_yanxun));
        linkedHashMap.put("白开水眉毛", Integer.valueOf(R.drawable.icon_meimao_baikaishui));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("暗黑眉毛", new String[]{"assets:/meishe/meizhuang/meimao/AC503607-7BF5-48BF-85D7-09A1E62384E4.2.makeup", "assets:/meishe/meizhuang/meimao/AC503607-7BF5-48BF-85D7-09A1E62384E4.lic"});
        linkedHashMap2.put("精灵眉毛", new String[]{"assets:/meishe/meizhuang/meimao/F6E71280-6F57-42FD-9C0E-3477473507C0.3.makeup", "assets:/meishe/meizhuang/meimao/F6E71280-6F57-42FD-9C0E-3477473507C0.lic"});
        linkedHashMap2.put("粉黛眉毛", new String[]{"assets:/meishe/meizhuang/meimao/CF4D291F-7B9E-4301-9C90-104F349825D3.1.makeup", "assets:/meishe/meizhuang/meimao/CF4D291F-7B9E-4301-9C90-104F349825D3.lic"});
        linkedHashMap2.put("大眼眉毛", new String[]{"assets:/meishe/meizhuang/meimao/C5C01487-676C-499C-B913-B5E8A95984F5.2.makeup", "assets:/meishe/meizhuang/meimao/C5C01487-676C-499C-B913-B5E8A95984F5.lic"});
        linkedHashMap2.put("烈焰眉毛", new String[]{"assets:/meishe/meizhuang/meimao/2D0E2902-3D77-4CA3-93FB-CA06A0EE71BF.2.makeup", "assets:/meishe/meizhuang/meimao/2D0E2902-3D77-4CA3-93FB-CA06A0EE71BF.lic"});
        linkedHashMap2.put("星河眉毛", new String[]{"assets:/meishe/meizhuang/meimao/7ABE2351-BAAC-4052-9E86-59251F2BF159.6.makeup", "assets:/meishe/meizhuang/meimao/7ABE2351-BAAC-4052-9E86-59251F2BF159.lic"});
        linkedHashMap2.put("英气眉毛", new String[]{"assets:/meishe/meizhuang/meimao/29CF8492-59F7-4475-973A-613522BCBB06.2.makeup", "assets:/meishe/meizhuang/meimao/29CF8492-59F7-4475-973A-613522BCBB06.lic"});
        linkedHashMap2.put("烟熏眉毛", new String[]{"assets:/meishe/meizhuang/meimao/5A460752-8278-406B-BACA-70232C8467DD.2.makeup", "assets:/meishe/meizhuang/meimao/5A460752-8278-406B-BACA-70232C8467DD.lic"});
        linkedHashMap2.put("白开水眉毛", new String[]{"assets:/meishe/meizhuang/meimao/56A052EA-CC4C-4232-A4DB-E5F9E0D8A475.6.makeup", "assets:/meishe/meizhuang/meimao/56A052EA-CC4C-4232-A4DB-E5F9E0D8A475.lic"});
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            String[] strArr = (String[]) linkedHashMap2.get(str);
            if (strArr != null) {
                mzTxBean = new MzTxBean(str, intValue, strArr[0], strArr[1]);
            } else {
                mzTxBean = new MzTxBean(str, intValue);
            }
            arrayList.add(mzTxBean);
        }
        return arrayList;
    }

    public MzTxBean getMzTxBean(List<MzTxBean> list, String str) {
        for (MzTxBean mzTxBean : list) {
            if (TextUtils.equals(mzTxBean.getName(), str)) {
                return mzTxBean;
            }
        }
        return new MzTxBean();
    }

    public List<MzTxBean> getSaiHongList() {
        MzTxBean mzTxBean;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("无", Integer.valueOf(R.drawable.demo_icon_cancel));
        linkedHashMap.put("烟熏腮红", Integer.valueOf(R.drawable.icon_saihong_yanxun));
        linkedHashMap.put("精灵腮红", Integer.valueOf(R.drawable.icon_saihong_jingling));
        linkedHashMap.put("粉黛腮红", Integer.valueOf(R.drawable.icon_saihong_fendai));
        linkedHashMap.put("元气腮红", Integer.valueOf(R.drawable.icon_saihong_yuanqi));
        linkedHashMap.put("媚娘腮红", Integer.valueOf(R.drawable.icon_saihong_meiniang));
        linkedHashMap.put("蜜桃腮红", Integer.valueOf(R.drawable.icon_saihong_mitao));
        linkedHashMap.put("点痣腮红", Integer.valueOf(R.drawable.icon_saihong_dianzhi));
        linkedHashMap.put("魅惑腮红", Integer.valueOf(R.drawable.icon_saihong_meihuo));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("烟熏腮红", new String[]{"assets:/meishe/meizhuang/saihong/B7EDC3D3-0BC5-451F-9F3B-923908721458.2.makeup", "assets:/meishe/meizhuang/saihong/B7EDC3D3-0BC5-451F-9F3B-923908721458.lic"});
        linkedHashMap2.put("精灵腮红", new String[]{"assets:/meishe/meizhuang/saihong/D0A184E5-DD87-468E-84B8-48DC10018EB4.2.makeup", "assets:/meishe/meizhuang/saihong/D0A184E5-DD87-468E-84B8-48DC10018EB4.lic"});
        linkedHashMap2.put("粉黛腮红", new String[]{"assets:/meishe/meizhuang/saihong/4B7A25B2-0FF3-4ADB-A35B-3A702CE03B2D.1.makeup", "assets:/meishe/meizhuang/saihong/4B7A25B2-0FF3-4ADB-A35B-3A702CE03B2D.lic"});
        linkedHashMap2.put("元气腮红", new String[]{"assets:/meishe/meizhuang/saihong/5B5CCD7C-DFD0-4528-A787-ABC5AF932FC5.3.makeup", "assets:/meishe/meizhuang/saihong/5B5CCD7C-DFD0-4528-A787-ABC5AF932FC5.lic"});
        linkedHashMap2.put("媚娘腮红", new String[]{"assets:/meishe/meizhuang/saihong/4D66936B-9D0A-435E-9175-8CCFEA272F5B.3.makeup", "assets:/meishe/meizhuang/saihong/4D66936B-9D0A-435E-9175-8CCFEA272F5B.lic"});
        linkedHashMap2.put("蜜桃腮红", new String[]{"assets:/meishe/meizhuang/saihong/D0E7ABBD-8778-4498-A9E5-DF32D9AA1439.5.makeup", "assets:/meishe/meizhuang/saihong/D0E7ABBD-8778-4498-A9E5-DF32D9AA1439.lic"});
        linkedHashMap2.put("点痣腮红", new String[]{"assets:/meishe/meizhuang/saihong/8D6109AC-5FD6-4BE6-AB97-53517B4DA5F6.3.makeup", "assets:/meishe/meizhuang/saihong/8D6109AC-5FD6-4BE6-AB97-53517B4DA5F6.lic"});
        linkedHashMap2.put("魅惑腮红", new String[]{"assets:/meishe/meizhuang/saihong/385AEA2D-5A4B-4A29-812D-218EDDEA1751.2.makeup", "assets:/meishe/meizhuang/saihong/385AEA2D-5A4B-4A29-812D-218EDDEA1751.lic"});
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            String[] strArr = (String[]) linkedHashMap2.get(str);
            if (strArr != null) {
                mzTxBean = new MzTxBean(str, intValue, strArr[0], strArr[1]);
            } else {
                mzTxBean = new MzTxBean(str, intValue);
            }
            arrayList.add(mzTxBean);
        }
        return arrayList;
    }

    public List<MzTxBean> getTxList() {
        MzTxBean mzTxBean;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("无", Integer.valueOf(R.drawable.demo_icon_cancel));
        linkedHashMap.put("花环", Integer.valueOf(R.drawable.icon_tx_hh));
        linkedHashMap.put("眼镜1", Integer.valueOf(R.drawable.icon_tx_hmj));
        linkedHashMap.put("眼镜2", Integer.valueOf(R.drawable.icon_tx_yj1));
        linkedHashMap.put("眼镜3", Integer.valueOf(R.drawable.icon_tx_gzyj2));
        linkedHashMap.put("粉口罩", Integer.valueOf(R.drawable.icon_tx_xiaoxiongkouzao));
        linkedHashMap.put("趴趴狗", Integer.valueOf(R.drawable.icon_tx_ppg));
        linkedHashMap.put("猫耳朵", Integer.valueOf(R.drawable.icon_tx_memz));
        linkedHashMap.put("珍珠纱", Integer.valueOf(R.drawable.icon_tx_zzmz));
        linkedHashMap.put("鳌拜", Integer.valueOf(R.drawable.icon_tx_ab));
        linkedHashMap.put("大发辫", Integer.valueOf(R.drawable.icon_tx_dfb));
        linkedHashMap.put("金玉冠", Integer.valueOf(R.drawable.icon_tx_dzts));
        linkedHashMap.put("皇冠", Integer.valueOf(R.drawable.icon_tx_wmhg));
        linkedHashMap.put("格子帽", Integer.valueOf(R.drawable.icon_tx_gzblm));
        ArrayList arrayList2 = arrayList;
        linkedHashMap.put("眨眼变", Integer.valueOf(R.drawable.icon_tx_yhts));
        linkedHashMap.put("黑蝴蝶", Integer.valueOf(R.drawable.icon_tx_hshdj));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("花环", new String[]{"http://ycxj.kaolamobi.com/yc/ar/1BB2C817-4CFA-4764-9637-B30F3FECC43E.2.arscene", "assets:/meishe/avt/1BB2C817-4CFA-4764-9637-B30F3FECC43E.lic"});
        linkedHashMap2.put("眼镜1", new String[]{"http://ycxj.kaolamobi.com/yc/ar/6A53B3AF-3B13-46C1-BAE4-47EC87FBCEBE.2.arscene", "assets:/meishe/avt/6A53B3AF-3B13-46C1-BAE4-47EC87FBCEBE.lic"});
        linkedHashMap2.put("眼镜2", new String[]{"http://ycxj.kaolamobi.com/yc/ar/73EA28A3-2201-4D4D-B43F-57C1C705D109.7.arscene", "assets:/meishe/avt/73EA28A3-2201-4D4D-B43F-57C1C705D109.lic"});
        linkedHashMap2.put("眼镜3", new String[]{"http://ycxj.kaolamobi.com/yc/ar/2DC757FB-83CC-4CC0-9714-C651619DB3BA.1.arscene", "assets:/meishe/avt/2DC757FB-83CC-4CC0-9714-C651619DB3BA.lic"});
        linkedHashMap2.put("粉口罩", new String[]{"http://ycxj.kaolamobi.com/yc/ar/17DC82C8-1B2D-435C-9215-9B4B526AD0D9.4.arscene", "assets:/meishe/avt/17DC82C8-1B2D-435C-9215-9B4B526AD0D9.lic"});
        linkedHashMap2.put("趴趴狗", new String[]{"http://ycxj.kaolamobi.com/yc/ar/75ACEECA-7A5E-4E26-A192-347B456359DF.9.arscene", "assets:/meishe/avt/75ACEECA-7A5E-4E26-A192-347B456359DF.lic"});
        linkedHashMap2.put("猫耳朵", new String[]{"http://ycxj.kaolamobi.com/yc/ar/041318A7-982D-4BF4-8766-F2C6AB9D87F6.9.arscene", "assets:/meishe/avt/041318A7-982D-4BF4-8766-F2C6AB9D87F6.lic"});
        linkedHashMap2.put("珍珠纱", new String[]{"http://ycxj.kaolamobi.com/yc/ar/3222D51B-5513-4F3E-9B1A-7FA01BA4CCA3.14.arscene", "assets:/meishe/avt/3222D51B-5513-4F3E-9B1A-7FA01BA4CCA3.lic"});
        linkedHashMap2.put("鳌拜", new String[]{"http://ycxj.kaolamobi.com/yc/ar/242AC8EC-2CC7-499B-8D0D-A4BCC60D3471.3.arscene", "assets:/meishe/avt/242AC8EC-2CC7-499B-8D0D-A4BCC60D3471.lic"});
        linkedHashMap2.put("大发辫", new String[]{"http://ycxj.kaolamobi.com/yc/ar/8996B899-F1B8-4E4A-A30F-F09A9271D1D7.13.arscene", "assets:/meishe/avt/8996B899-F1B8-4E4A-A30F-F09A9271D1D7.lic"});
        linkedHashMap2.put("金玉冠", new String[]{"http://ycxj.kaolamobi.com/yc/ar/45D6DA5B-E1AF-4DA8-9A49-F0BB73DD532F.1.arscene", "assets:/meishe/avt/45D6DA5B-E1AF-4DA8-9A49-F0BB73DD532F.lic"});
        linkedHashMap2.put("皇冠", new String[]{"http://ycxj.kaolamobi.com/yc/ar/3F580FB2-E596-4B70-BC95-0E6817F8FFF4.2.arscene", "assets:/meishe/avt/3F580FB2-E596-4B70-BC95-0E6817F8FFF4.lic"});
        linkedHashMap2.put("格子帽", new String[]{"http://ycxj.kaolamobi.com/yc/ar/7333A777-921E-4CE8-B695-92B3D6AAC7F6.19.arscene", "assets:/meishe/avt/7333A777-921E-4CE8-B695-92B3D6AAC7F6.lic"});
        linkedHashMap2.put("眨眼变", new String[]{"http://ycxj.kaolamobi.com/yc/ar/B8F4AD5E-F9F3-4533-B0E8-46D899CB0622.2.arscene", "assets:/meishe/avt/B8F4AD5E-F9F3-4533-B0E8-46D899CB0622.lic"});
        linkedHashMap2.put("黑蝴蝶", new String[]{"http://ycxj.kaolamobi.com/yc/ar/B63E2E75-A593-42C8-92A0-70E675FD16EE.22.arscene", "assets:/meishe/avt/B63E2E75-A593-42C8-92A0-70E675FD16EE.lic"});
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            String[] strArr = (String[]) linkedHashMap2.get(str);
            if (strArr != null) {
                mzTxBean = new MzTxBean(str, intValue, strArr[1]);
                mzTxBean.setDownUrl(strArr[0]);
            } else {
                mzTxBean = new MzTxBean(str, intValue);
            }
            ArrayList arrayList3 = arrayList2;
            arrayList3.add(mzTxBean);
            arrayList2 = arrayList3;
        }
        return arrayList2;
    }

    public List<MzTxBean> getYanXianList() {
        MzTxBean mzTxBean;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("无", Integer.valueOf(R.drawable.demo_icon_cancel));
        linkedHashMap.put("暗黑眼线", Integer.valueOf(R.drawable.icon_yanxian_heian));
        linkedHashMap.put("精灵眼线", Integer.valueOf(R.drawable.icon_yanxian_jingling));
        linkedHashMap.put("粉黛眼线", Integer.valueOf(R.drawable.icon_yanxian_fendai));
        linkedHashMap.put("孔雀眼线", Integer.valueOf(R.drawable.icon_yanxian_kongque));
        linkedHashMap.put("媚娘眼线", Integer.valueOf(R.drawable.icon_yanxian_meiniang));
        linkedHashMap.put("狐狸眼线", Integer.valueOf(R.drawable.icon_yanxian_huli));
        linkedHashMap.put("大眼眼线", Integer.valueOf(R.drawable.icon_yanxian_dayan));
        linkedHashMap.put("酷酷眼线", Integer.valueOf(R.drawable.icon_yanxian_kuku));
        linkedHashMap.put("魅惑眼线", Integer.valueOf(R.drawable.icon_yanxian_meihuo));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("暗黑眼线", new String[]{"assets:/meishe/meizhuang/yanxian/BB0086D2-5EEA-40F9-9635-C01960E7DA8C.2.makeup", "assets:/meishe/meizhuang/yanxian/BB0086D2-5EEA-40F9-9635-C01960E7DA8C.lic"});
        linkedHashMap2.put("精灵眼线", new String[]{"assets:/meishe/meizhuang/yanxian/106690B3-7EC3-4575-968C-68B311AABF7B.3.makeup", "assets:/meishe/meizhuang/yanxian/106690B3-7EC3-4575-968C-68B311AABF7B.lic"});
        linkedHashMap2.put("粉黛眼线", new String[]{"assets:/meishe/meizhuang/yanxian/B1486A8E-E99C-4607-8134-B01A21225D86.1.makeup", "assets:/meishe/meizhuang/yanxian/B1486A8E-E99C-4607-8134-B01A21225D86.lic"});
        linkedHashMap2.put("孔雀眼线", new String[]{"assets:/meishe/meizhuang/yanxian/898FFDA1-21CE-47E0-A285-DFD13A4F2056.4.makeup", "assets:/meishe/meizhuang/yanxian/898FFDA1-21CE-47E0-A285-DFD13A4F2056.lic"});
        linkedHashMap2.put("媚娘眼线", new String[]{"assets:/meishe/meizhuang/yanxian/43DEC4F2-0954-49F3-A2F9-6B85F3154418.7.makeup", "assets:/meishe/meizhuang/yanxian/43DEC4F2-0954-49F3-A2F9-6B85F3154418.lic"});
        linkedHashMap2.put("狐狸眼线", new String[]{"assets:/meishe/meizhuang/yanxian/4AB14B3B-A794-4F4E-A31E-B9034E808351.4.makeup", "assets:/meishe/meizhuang/yanxian/4AB14B3B-A794-4F4E-A31E-B9034E808351.lic"});
        linkedHashMap2.put("大眼眼线", new String[]{"assets:/meishe/meizhuang/yanxian/D9DA0AFE-39D0-452A-8810-8199E3771EB4.2.makeup", "assets:/meishe/meizhuang/yanxian/D9DA0AFE-39D0-452A-8810-8199E3771EB4.lic"});
        linkedHashMap2.put("酷酷眼线", new String[]{"assets:/meishe/meizhuang/yanxian/90C45139-1832-4E64-8D7E-5A6EB6B04C74.3.makeup", "assets:/meishe/meizhuang/yanxian/90C45139-1832-4E64-8D7E-5A6EB6B04C74.lic"});
        linkedHashMap2.put("魅惑眼线", new String[]{"assets:/meishe/meizhuang/yanxian/5933E458-4FD2-424F-9A33-B13BC04A1304.7.makeup", "assets:/meishe/meizhuang/yanxian/5933E458-4FD2-424F-9A33-B13BC04A1304.lic"});
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            String[] strArr = (String[]) linkedHashMap2.get(str);
            if (strArr != null) {
                mzTxBean = new MzTxBean(str, intValue, strArr[0], strArr[1]);
            } else {
                mzTxBean = new MzTxBean(str, intValue);
            }
            arrayList.add(mzTxBean);
        }
        return arrayList;
    }

    public List<MzTxBean> getYanYingList() {
        MzTxBean mzTxBean;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("无", Integer.valueOf(R.drawable.demo_icon_cancel));
        linkedHashMap.put("暗黑眼影", Integer.valueOf(R.drawable.icon_yanying_anhei));
        linkedHashMap.put("精灵眼影", Integer.valueOf(R.drawable.icon_yanying_jingling));
        linkedHashMap.put("粉黛眼影", Integer.valueOf(R.drawable.icon_yanying_fendai));
        linkedHashMap.put("元气眼影", Integer.valueOf(R.drawable.icon_yanying_yuanqi));
        linkedHashMap.put("孔雀眼影", Integer.valueOf(R.drawable.icon_yanying_kongque));
        linkedHashMap.put("媚娘眼影", Integer.valueOf(R.drawable.icon_yanying_meiniang));
        linkedHashMap.put("星河眼影", Integer.valueOf(R.drawable.icon_yanying_xinghe));
        linkedHashMap.put("画报眼影", Integer.valueOf(R.drawable.icon_yanying_huabao));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("暗黑眼影", new String[]{"assets:/meishe/meizhuang/yanying/E523EAAE-FCDE-468A-920F-7B2FDD3B2E95.2.makeup", "assets:/meishe/meizhuang/yanying/E523EAAE-FCDE-468A-920F-7B2FDD3B2E95.lic"});
        linkedHashMap2.put("精灵眼影", new String[]{"assets:/meishe/meizhuang/yanying/420B93F7-9A43-48C3-9206-70F5ED6658F1.3.makeup", "assets:/meishe/meizhuang/yanying/420B93F7-9A43-48C3-9206-70F5ED6658F1.lic"});
        linkedHashMap2.put("粉黛眼影", new String[]{"assets:/meishe/meizhuang/yanying/198ECA6B-94A5-44B2-8D23-0DD9C2C8FE83.1.makeup", "assets:/meishe/meizhuang/yanying/198ECA6B-94A5-44B2-8D23-0DD9C2C8FE83.lic"});
        linkedHashMap2.put("元气眼影", new String[]{"assets:/meishe/meizhuang/yanying/C3C2DFD8-5C67-431E-B4B7-257E63B4D7E1.6.makeup", "assets:/meishe/meizhuang/yanying/C3C2DFD8-5C67-431E-B4B7-257E63B4D7E1.lic"});
        linkedHashMap2.put("孔雀眼影", new String[]{"assets:/meishe/meizhuang/yanying/197DB06E-2802-437D-AF32-7FF0D6C5DBD1.3.makeup", "assets:/meishe/meizhuang/yanying/197DB06E-2802-437D-AF32-7FF0D6C5DBD1.lic"});
        linkedHashMap2.put("媚娘眼影", new String[]{"assets:/meishe/meizhuang/yanying/97018108-2543-4CE6-8760-A1B6E9077204.3.makeup", "assets:/meishe/meizhuang/yanying/97018108-2543-4CE6-8760-A1B6E9077204.lic"});
        linkedHashMap2.put("星河眼影", new String[]{"assets:/meishe/meizhuang/yanying/4E48B1E1-963F-42CA-8CC8-E6918B5F1E04.8.makeup", "assets:/meishe/meizhuang/yanying/4E48B1E1-963F-42CA-8CC8-E6918B5F1E04.lic"});
        linkedHashMap2.put("画报眼影", new String[]{"assets:/meishe/meizhuang/yanying/2E6AC269-EDE3-4CD1-A272-95D84AFF8981.4.makeup", "assets:/meishe/meizhuang/yanying/2E6AC269-EDE3-4CD1-A272-95D84AFF8981.lic"});
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            String[] strArr = (String[]) linkedHashMap2.get(str);
            if (strArr != null) {
                mzTxBean = new MzTxBean(str, intValue, strArr[0], strArr[1]);
            } else {
                mzTxBean = new MzTxBean(str, intValue);
            }
            arrayList.add(mzTxBean);
        }
        return arrayList;
    }
}
