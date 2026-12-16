package org.apache.xml.serializer;

import org.apache.xalan.templates.Constants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public final class Version {
    public static String getVersion() {
        StringBuilder append;
        int maintenanceVersionNum;
        StringBuilder append2 = new StringBuilder().append(getProduct()).append(" ").append(getImplementationLanguage()).append(" ").append(getMajorVersionNum()).append(Constants.ATTRVAL_THIS).append(getReleaseVersionNum()).append(Constants.ATTRVAL_THIS);
        if (getDevelopmentVersionNum() > 0) {
            append = new StringBuilder().append("D");
            maintenanceVersionNum = getDevelopmentVersionNum();
        } else {
            append = new StringBuilder().append("");
            maintenanceVersionNum = getMaintenanceVersionNum();
        }
        return append2.append(append.append(maintenanceVersionNum).toString()).toString();
    }

    public static void main(String[] argv) {
        System.out.println(getVersion());
    }

    public static String getProduct() {
        return "Serializer";
    }

    public static String getImplementationLanguage() {
        return "Java";
    }

    public static int getMajorVersionNum() {
        return 2;
    }

    public static int getReleaseVersionNum() {
        return 7;
    }

    public static int getMaintenanceVersionNum() {
        return 1;
    }

    public static int getDevelopmentVersionNum() {
        try {
            if (new String("").length() == 0) {
                return 0;
            }
            return Integer.parseInt("");
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
