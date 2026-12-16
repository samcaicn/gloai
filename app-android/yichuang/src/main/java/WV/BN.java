package WV;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.ui.base.SelectFileDialog;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BN extends AbstractC1455m4 {
    public final String[] g;
    public final ContentResolver h;
    public final /* synthetic */ SelectFileDialog i;

    public BN(SelectFileDialog selectFileDialog, ContentResolver contentResolver, String[] strArr) {
        this.i = selectFileDialog;
        this.h = contentResolver;
        this.g = strArr;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        int lastIndexOf;
        Integer num;
        int columnIndex;
        String string;
        for (String str : this.g) {
            Uri parse = Uri.parse(str);
            ContentResolver contentResolver = this.h;
            String[] strArr = SelectFileDialog.l;
            this.i.getClass();
            int i = 13;
            int i2 = 7;
            if (parse != null) {
                String[] strArr2 = {"mime_type"};
                try {
                    Cursor query = contentResolver.query(parse, strArr2, null, null, null);
                    if (query != null) {
                        if (query.moveToFirst() && (columnIndex = query.getColumnIndex(strArr2[0])) != -1 && (string = query.getString(columnIndex)) != null) {
                            if (string.startsWith("image/")) {
                                num = 7;
                            } else if (string.startsWith("video/")) {
                                num = 8;
                            } else {
                                num = 9;
                            }
                        } else {
                            num = null;
                        }
                        query.close();
                        if (num != null) {
                            i = num.intValue();
                        }
                    }
                    String path = parse.getPath();
                    if (path != null && (lastIndexOf = path.lastIndexOf(".")) > -1) {
                        String substring = path.substring(lastIndexOf);
                        String[] strArr3 = SelectFileDialog.l;
                        int length = strArr3.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                if (substring.equalsIgnoreCase(strArr3[i3])) {
                                    i = 10;
                                } else {
                                    i3++;
                                }
                            } else {
                                String[] strArr4 = SelectFileDialog.m;
                                int length2 = strArr4.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 < length2) {
                                        if (substring.equalsIgnoreCase(strArr4[i4])) {
                                            i = 11;
                                        } else {
                                            i4++;
                                        }
                                    } else {
                                        i = 12;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    Log.w("cr_SelectFileDialog", "Failed to use ContentResolver", e);
                }
            }
            AbstractC1663pK.h(i, 14, "Android.SelectFileDialogContentSelected");
            switch (i) {
                case 0:
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    i2 = 0;
                    break;
                case 1:
                case 4:
                    i2 = 1;
                    break;
                case 2:
                case 5:
                    i2 = 2;
                    break;
                case 6:
                default:
                    i2 = 3;
                    break;
                case 7:
                case 10:
                    i2 = 4;
                    break;
                case 8:
                case 11:
                    i2 = 5;
                    break;
                case 9:
                case 12:
                    i2 = 6;
                    break;
                case 13:
                    break;
            }
            AbstractC1663pK.h(i2, 8, "Android.SelectFileDialogUploadMethods");
        }
        return Boolean.TRUE;
    }

    @Override // WV.AbstractC1455m4
    public final /* bridge */ /* synthetic */ void g(Object obj) {
    }
}
