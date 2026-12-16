package jxl.write.biff;

import jxl.biff.Fonts;
import jxl.write.WritableFont;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class WritableFonts extends Fonts {
    public WritableFonts(WritableWorkbookImpl writableWorkbookImpl) {
        addFont(writableWorkbookImpl.getStyles().getArial10Pt());
        WritableFont.FontName fontName = WritableFont.ARIAL;
        addFont(new WritableFont(fontName));
        addFont(new WritableFont(fontName));
        addFont(new WritableFont(fontName));
    }
}
