package com.luxin.yichuang.adapter;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.luxin.yichuang.bean.MaterialHotListBean;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TabFragmentAdapter extends FragmentPagerAdapter {
    public final List<Fragment> a;
    public List<MaterialHotListBean.MaterialTypesBean> b;
    public String[] c;

    public TabFragmentAdapter(@NonNull FragmentManager fragmentManager, List<Fragment> list, List<MaterialHotListBean.MaterialTypesBean> list2) {
        super(fragmentManager, 1);
        this.a = list;
        this.b = list2;
    }

    public TabFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list, String[] strArr) {
        super(fragmentManager, 1);
        this.a = list;
        this.c = strArr;
    }

    public int getCount() {
        return this.a.size();
    }

    @NonNull
    public Fragment getItem(int i) {
        return this.a.get(i);
    }

    public CharSequence getPageTitle(int i) {
        List<MaterialHotListBean.MaterialTypesBean> list = this.b;
        if (list != null) {
            return list.get(i).getName();
        }
        String str = this.c[i];
        if (!TextUtils.equals("挂件使用俯视图", str)) {
            return str;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan(10, true), 4, 7, 33);
        return spannableString;
    }
}
