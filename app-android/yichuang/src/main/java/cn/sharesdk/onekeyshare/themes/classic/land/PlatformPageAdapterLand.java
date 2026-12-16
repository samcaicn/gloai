package cn.sharesdk.onekeyshare.themes.classic.land;

import android.content.Context;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPage;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import com.mob.tools.utils.ResHelper;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class PlatformPageAdapterLand extends PlatformPageAdapter {
    private static final int DESIGN_CELL_WIDTH_L = 160;
    private static final int DESIGN_LOGO_HEIGHT = 76;
    private static final int DESIGN_PADDING_TOP = 20;
    private static final int DESIGN_SCREEN_WIDTH_L = 1280;
    private static final int DESIGN_SEP_LINE_WIDTH = 1;

    public PlatformPageAdapterLand(PlatformPage platformPage, ArrayList<Object> arrayList) {
        super(platformPage, arrayList);
    }

    @Override // cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter
    public void calculateSize(Context context, ArrayList<Object> arrayList) {
        int screenWidth = ResHelper.getScreenWidth(context);
        float f2 = screenWidth / 1280.0f;
        int i = screenWidth / ((int) (160.0f * f2));
        this.lineSize = i;
        int i2 = (int) (1.0f * f2);
        this.sepLineWidth = i2;
        if (i2 < 1) {
            i2 = 1;
        }
        this.sepLineWidth = i2;
        this.logoHeight = (int) (76.0f * f2);
        this.paddingTop = (int) (20.0f * f2);
        this.bottomHeight = (int) (f2 * 52.0f);
        int i3 = (screenWidth - (i2 * 3)) / (i - 1);
        this.cellHeight = i3;
        this.panelHeight = i3 + i2;
    }

    @Override // cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter
    public void collectCells(ArrayList<Object> arrayList) {
        int size = arrayList.size();
        int i = this.lineSize;
        if (size < i) {
            int i2 = size / i;
            if (size % i != 0) {
                i2++;
            }
            this.cells = (Object[][]) Array.newInstance((Class<?>) Object.class, 1, i2 * i);
        } else {
            int i3 = size / i;
            if (size % i != 0) {
                i3++;
            }
            this.cells = (Object[][]) Array.newInstance((Class<?>) Object.class, i3, i);
        }
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = this.lineSize;
            int i6 = i4 / i5;
            this.cells[i6][i4 - (i5 * i6)] = arrayList.get(i4);
        }
    }
}
