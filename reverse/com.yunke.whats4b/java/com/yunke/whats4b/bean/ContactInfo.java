package com.yunke.whats4b.bean;
public class ContactInfo {
    public static final String MOBILENUMBER_EX = "^1(3[4-9]|4[7]|5[012789]|8[23478]|7[8])\\d{8}$";
    public static final String MOBILENUMBER_EX_2 = "^1(3[4-9]|4[7]|5[012789]|8[23478]|7[8])\\d*$";
    public static final String TELECOMNUMBER_EX = "^1(3[3]|5[3]|8[019]|9[8])\\d{8}$";
    public static final String UNICOMNUMBER_EX = "^1(3[012]|4[5]|5[56]|8[56])\\d{8}$";
    private static final long serialVersionUID = 9796095241040756809;
    private String mId;
    private String mName;
    private String mNameLetter;
    private int mOperatorType;
    private String mPhoneNumber;

    public ContactInfo()
    {
        return;
    }

    public static boolean ex(String p0, String p1)
    {
        return java.util.regex.Pattern.compile(p1).matcher(p0).matches();
    }

    public static boolean isMobileNumber(String p1)
    {
        return com.yunke.whats4b.bean.ContactInfo.ex(p1, "^1(3[4-9]|4[7]|5[012789]|8[23478]|7[8])\\d{8}$");
    }

    public static boolean isTelecomNumber(String p1)
    {
        return com.yunke.whats4b.bean.ContactInfo.ex(p1, "^1(3[3]|5[3]|8[019]|9[8])\\d{8}$");
    }

    public static boolean isUnicomNumber(String p1)
    {
        return com.yunke.whats4b.bean.ContactInfo.ex(p1, "^1(3[012]|4[5]|5[56]|8[56])\\d{8}$");
    }

    public String getId()
    {
        return this.mId;
    }

    public String getLetter()
    {
        return this.mNameLetter;
    }

    public String getName()
    {
        String v0 = this.mName;
        if (v0 == null) {
            v0 = "";
        }
        return v0;
    }

    public String getPhoneNumber()
    {
        return this.mPhoneNumber;
    }

    public int getmOperatorType()
    {
        return this.mOperatorType;
    }

    public void setId(String p1)
    {
        this.mId = p1;
        return;
    }

    public void setLetter(String p1)
    {
        this.mNameLetter = p1;
        return;
    }

    public void setName(String p1)
    {
        this.mName = p1;
        return;
    }

    public void setPhoneNumber(String p2)
    {
        this.mPhoneNumber = p2;
        if ((!com.yunke.whats4b.bean.ContactInfo.isMobileNumber(p2)) && (!com.yunke.whats4b.bean.ContactInfo.isUnicomNumber(p2))) {
            this.setmOperatorType(1);
        } else {
            this.setmOperatorType(0);
        }
        return;
    }

    public void setmOperatorType(int p1)
    {
        this.mOperatorType = p1;
        return;
    }
}
