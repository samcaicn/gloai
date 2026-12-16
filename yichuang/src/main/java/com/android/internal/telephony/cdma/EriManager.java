package com.android.internal.telephony.cdma;

import android.compat.annotation.UnsupportedAppUsage;
import android.content.Context;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.telephony.Rlog;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class EriManager {
    public static final int ERI_FROM_XML = 0;
    private Context mContext;
    private EriFile mEriFile = new EriFile();
    private int mEriFileSource;
    private boolean mIsEriFileLoaded;
    private final Phone mPhone;

    private void loadEriFileFromFileSystem() {
    }

    private void loadEriFileFromModem() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class EriFile {
        int mVersionNumber = -1;
        int mNumberOfEriEntries = 0;
        int mEriFileType = -1;
        String[] mCallPromptId = {PhoneConfigurationManager.SSSS, PhoneConfigurationManager.SSSS, PhoneConfigurationManager.SSSS};
        HashMap<Integer, EriInfo> mRoamIndTable = new HashMap<>();

        EriFile() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class EriDisplayInformation {
        int mEriIconIndex;
        int mEriIconMode;

        @UnsupportedAppUsage
        String mEriIconText;

        EriDisplayInformation(int i, int i2, String str) {
            this.mEriIconIndex = i;
            this.mEriIconMode = i2;
            this.mEriIconText = str;
        }

        public String toString() {
            return "EriDisplayInformation: { IconIndex: " + this.mEriIconIndex + " EriIconMode: " + this.mEriIconMode + " EriIconText: " + this.mEriIconText + " }";
        }
    }

    public EriManager(Phone phone, int i) {
        this.mEriFileSource = 0;
        this.mPhone = phone;
        this.mContext = phone.getContext();
        this.mEriFileSource = i;
    }

    public void dispose() {
        this.mEriFile = new EriFile();
        this.mIsEriFileLoaded = false;
    }

    public void loadEriFile() {
        int i = this.mEriFileSource;
        if (i == 1) {
            loadEriFileFromFileSystem();
        } else if (i == 2) {
            loadEriFileFromModem();
        } else {
            loadEriFileFromXml();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(3:5|6|7)|25|26|(2:27|(1:51)(3:29|(3:39|40|(2:45|46)(3:47|48|49))(3:31|32|(3:34|35|36)(1:38))|37))|52|(1:54)|55|56|(1:58)|(1:60)|61|62|(2:(0)|(1:63))) */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0119, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e7, code lost:
    
        com.android.telephony.Rlog.e("EriManager", "Got exception while loading ERI file.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ee, code lost:
    
        if ((r5 instanceof android.content.res.XmlResourceParser) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01f0, code lost:
    
        ((android.content.res.XmlResourceParser) r5).close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01f5, code lost:
    
        if (r6 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0153 A[Catch: all -> 0x0116, Exception -> 0x0119, TRY_ENTER, TryCatch #5 {Exception -> 0x0119, blocks: (B:26:0x00b1, B:27:0x00e1, B:52:0x00ea, B:54:0x00f0, B:55:0x011c, B:29:0x0153, B:40:0x0159, B:48:0x016e, B:45:0x0176, B:32:0x0191, B:35:0x0199), top: B:25:0x00b1, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ea A[EDGE_INSN: B:51:0x00ea->B:52:0x00ea BREAK  A[LOOP:0: B:27:0x00e1->B:37:0x00e1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0 A[Catch: all -> 0x0116, Exception -> 0x0119, TryCatch #5 {Exception -> 0x0119, blocks: (B:26:0x00b1, B:27:0x00e1, B:52:0x00ea, B:54:0x00f0, B:55:0x011c, B:29:0x0153, B:40:0x0159, B:48:0x016e, B:45:0x0176, B:32:0x0191, B:35:0x0199), top: B:25:0x00b1, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadEriFileFromXml() {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.cdma.EriManager.loadEriFileFromXml():void");
    }

    public int getEriFileVersion() {
        return this.mEriFile.mVersionNumber;
    }

    public int getEriNumberOfEntries() {
        return this.mEriFile.mNumberOfEriEntries;
    }

    public int getEriFileType() {
        return this.mEriFile.mEriFileType;
    }

    public boolean isEriFileLoaded() {
        return this.mIsEriFileLoaded;
    }

    private EriInfo getEriInfo(int i) {
        if (this.mEriFile.mRoamIndTable.containsKey(Integer.valueOf(i))) {
            return this.mEriFile.mRoamIndTable.get(Integer.valueOf(i));
        }
        return null;
    }

    @UnsupportedAppUsage
    private EriDisplayInformation getEriDisplayInformation(int i, int i2) {
        EriDisplayInformation eriDisplayInformation;
        EriInfo eriInfo;
        if (this.mIsEriFileLoaded && (eriInfo = getEriInfo(i)) != null) {
            return new EriDisplayInformation(eriInfo.iconIndex, eriInfo.iconMode, eriInfo.eriText);
        }
        switch (i) {
            case 0:
                return new EriDisplayInformation(0, 0, this.mContext.getText(17041690).toString());
            case 1:
                return new EriDisplayInformation(1, 0, this.mContext.getText(17041691).toString());
            case 2:
                return new EriDisplayInformation(2, 1, this.mContext.getText(17041695).toString());
            case 3:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041696).toString());
                break;
            case 4:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041697).toString());
                break;
            case 5:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041698).toString());
                break;
            case 6:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041699).toString());
                break;
            case 7:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041700).toString());
                break;
            case 8:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041701).toString());
                break;
            case 9:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041702).toString());
                break;
            case 10:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041692).toString());
                break;
            case 11:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041693).toString());
                break;
            case 12:
                eriDisplayInformation = new EriDisplayInformation(i, 0, this.mContext.getText(17041694).toString());
                break;
            default:
                if (!this.mIsEriFileLoaded) {
                    Rlog.d("EriManager", "ERI File not loaded");
                    if (i2 > 2) {
                        return new EriDisplayInformation(2, 1, this.mContext.getText(17041695).toString());
                    }
                    if (i2 == 0) {
                        return new EriDisplayInformation(0, 0, this.mContext.getText(17041690).toString());
                    }
                    if (i2 == 1) {
                        return new EriDisplayInformation(1, 0, this.mContext.getText(17041691).toString());
                    }
                    if (i2 == 2) {
                        return new EriDisplayInformation(2, 1, this.mContext.getText(17041695).toString());
                    }
                    return new EriDisplayInformation(-1, -1, "ERI text");
                }
                EriInfo eriInfo2 = getEriInfo(i);
                EriInfo eriInfo3 = getEriInfo(i2);
                if (eriInfo2 != null) {
                    eriDisplayInformation = new EriDisplayInformation(eriInfo2.iconIndex, eriInfo2.iconMode, eriInfo2.eriText);
                    break;
                } else {
                    if (eriInfo3 == null) {
                        Rlog.e("EriManager", "ERI defRoamInd " + i2 + " not found in ERI file ...on");
                        return new EriDisplayInformation(0, 0, this.mContext.getText(17041690).toString());
                    }
                    return new EriDisplayInformation(eriInfo3.iconIndex, eriInfo3.iconMode, eriInfo3.eriText);
                }
        }
        return eriDisplayInformation;
    }

    public int getCdmaEriIconIndex(int i, int i2) {
        return getEriDisplayInformation(i, i2).mEriIconIndex;
    }

    public int getCdmaEriIconMode(int i, int i2) {
        return getEriDisplayInformation(i, i2).mEriIconMode;
    }

    public String getCdmaEriText(int i, int i2) {
        return getEriDisplayInformation(i, i2).mEriIconText;
    }
}
